# 아키텍처 및 클래스 명세서

## 1. 구조와 책임의 경계

사용 요청은 `DigitalAssetManager`를 거친다. 매니저는 `User`로 권한을 확인하고 ID로 자산을 찾는다. 실제 상태·메타데이터 변경은 `DigitalAsset`이 담당한다. 호출부에서 상태 필드를 직접 바꾸지 않는다. 유형별 요약은 부모 타입을 통해 호출하되, 실제 표시할 내용은 자산의 하위 클래스가 결정한다.

| 객체 | 기억하는 상태 | 책임과 행동 |
| --- | --- | --- |
| `DigitalAsset` (추상) | ID·제목·경로·현재 상태·메타데이터 | 초안 편집 및 태그 추가의 가능 여부를 판단하고, 각 상태 전이 메서드에서 허용 출발 상태를 검사한다. 제목·태그 검색 조건을 평가한다. |
| `ImageAsset` | 가로·세로 크기 | 이미지 고유 값을 보관하며, 공통 자산에 이미지 크기를 포함한 요약을 제공한다. |
| `DocumentAsset` | 문서 형식·페이지 수 | 문서 고유 값을 보관하며, 형식과 페이지 수를 포함한 요약을 제공한다. |
| `AssetMetadata` | 정규화된 태그 집합 | 중복 태그를 막고 태그 검색을 수행한다. 자산마다 하나를 보유한다. |
| `User` | ID·이름·역할 | `canEdit`, `canReview`, `canView`로 역할과 자산 상태에 따른 권한을 판단한다. |
| `DigitalAssetManager` | ID와 자산의 매핑 | 등록·검색과 변경 요청의 진입점이다. 권한을 검사하고, ID가 존재하는지 확인한 후 도메인 메서드에 위임한다. |
| `AssetStatus`, `Role` | 미리 정한 값 | 자유 문자열 대신 제한된 값으로 상태와 사용자 역할을 표현한다. |

## 2. 설계 결정

- 이미지와 문서는 등록·검색·상태 전이 규칙을 공유하므로 공통 부모를 둔다. 타입별로 다른 정보는 `getSummary()`에 한정한다.
- 상태가 네 개로 고정된 범위에서는 상태별 클래스를 따로 만들지 않고 열거형과 자산 메서드로 전이를 관리한다.
- 검색은 권한으로 결과를 먼저 제한한 다음 제목·태그를 대소문자 무시로 비교한다. 둘 다 맞더라도 한 자산은 한 번만 반환한다.

## 3. 클래스 다이어그램

```mermaid
classDiagram
    direction TB
    class DigitalAsset {
        <<abstract>>
        -String assetId
        -String title
        -String filePath
        -AssetStatus status
        -AssetMetadata metadata
        +getAssetId() String
        +getStatus() AssetStatus
        +matches(String keyword) boolean
        +editDraft(String title, String filePath) void
        +addTag(String tag) void
        +requestReview() void
        +approve() void
        +reject() void
        +archive() void
        +getSummary()* String
    }
    class ImageAsset {
        -int width
        -int height
        +getSummary() String
    }
    class DocumentAsset {
        -String format
        -int pageCount
        +getSummary() String
    }
    class AssetMetadata {
        -Set~String~ tags
        +addTag(String tag) void
        +matchesTag(String keyword) boolean
    }
    class User {
        -String userId
        -String name
        -Role role
        +canEdit() boolean
        +canReview() boolean
        +canView(AssetStatus status) boolean
    }
    class DigitalAssetManager {
        -Map~String, DigitalAsset~ assets
        +register(DigitalAsset asset, User actor) void
        +updateDraft(String assetId, String title, String filePath, User actor) void
        +addTag(String assetId, String tag, User actor) void
        +search(String keyword, User actor) List~DigitalAsset~
        +requestReview(String assetId, User actor) void
        +approveAsset(String assetId, User actor) void
        +rejectAsset(String assetId, User actor) void
        +archiveAsset(String assetId, User actor) void
    }
    class AssetStatus {
        <<enumeration>>
        DRAFT
        IN_REVIEW
        PUBLISHED
        ARCHIVED
    }
    class Role {
        <<enumeration>>
        ADMIN
        EDITOR
        VIEWER
    }

    DigitalAsset <|-- ImageAsset
    DigitalAsset <|-- DocumentAsset
    DigitalAsset "1" *-- "1" AssetMetadata
    DigitalAsset --> AssetStatus
    User --> Role
    DigitalAssetManager "1" o-- "0..*" DigitalAsset
    DigitalAssetManager ..> User : 권한 확인
```

## 4. 순차 다이어그램 | 검토 요청 후 승인·반려

전제: 편집자가 등록한 초안이 이미 있고, 편집자와 관리자는 각자 해당 권한을 보유한다. 다이어그램의 상태 표기는 화면에 보일 처리 결과이며, 변경 메서드가 상태값을 직접 반환한다는 뜻은 아니다. 권한 또는 시작 상태가 잘못된 경우는 테스트 명세에서 따로 정의한다.

```mermaid
sequenceDiagram
    actor E as 편집자
    actor A as 관리자
    participant M as DigitalAssetManager
    participant U as User
    participant D as DigitalAsset

    E->>M: requestReview(assetId, editor)
    M->>U: canEdit() / 편집자
    U-->>M: 허용
    M->>D: requestReview()
    Note over D: DRAFT에서 IN_REVIEW로 변경
    D-->>M: 검토 요청 완료
    M-->>E: IN_REVIEW

    alt 승인
        A->>M: approveAsset(assetId, admin)
        M->>U: canReview() / 관리자
        U-->>M: 허용
        M->>D: approve()
        Note over D: IN_REVIEW에서 PUBLISHED로 변경
        D-->>M: 승인 완료
        M-->>A: PUBLISHED
    else 반려
        A->>M: rejectAsset(assetId, admin)
        M->>U: canReview() / 관리자
        U-->>M: 허용
        M->>D: reject()
        Note over D: IN_REVIEW에서 DRAFT로 변경
        D-->>M: 반려 완료
        M-->>A: DRAFT
    end
```
