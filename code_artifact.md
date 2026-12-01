# 디지털 자산 관리 시스템 (DAM) 개발 설계서

## 1. 프로젝트 목표
* **주제:** 객체지향 프로그래밍(OOP) 기반 디지털 자산 관리 시스템(Digital Asset Management System) 개발
* **언어:** Java
* **핵심 설계 방향:**
  * **상태 패턴(State Pattern):** 자산의 라이프사이클(초안 ➔ 검토 ➔ 배포 ➔ 보관)에 따른 행위와 전이 규칙을 캡슐화
  * **다형성(Polymorphism):** 이미지, 영상, 문서 등 다양한 디지털 자산 유형을 추상 클래스와 상속으로 유연하게 확장
  * **단일 책임 원칙(SRP):** 메타데이터, 버전 이력, 사용자 권한, 비즈니스 로직을 명확히 분리

---

## 2. 클래스 다이어그램 (Class Diagram)

```mermaid
classDiagram
    direction TB

    %% 1. 상태 패턴 (State Pattern) - 상태별 행위 캡슐화
    class AssetState {
        <<interface>>
        + submitForReview(DigitalAsset asset) void
        + approve(DigitalAsset asset) void
        + reject(DigitalAsset asset) void
        + archive(DigitalAsset asset) void
        + getStateName() String
    }

    class DraftState {
        + submitForReview(DigitalAsset asset) void
        + approve(DigitalAsset asset) void
        + reject(DigitalAsset asset) void
        + archive(DigitalAsset asset) void
        + getStateName() String
    }

    class InReviewState {
        + submitForReview(DigitalAsset asset) void
        + approve(DigitalAsset asset) void
        + reject(DigitalAsset asset) void
        + archive(DigitalAsset asset) void
        + getStateName() String
    }

    class PublishedState {
        + submitForReview(DigitalAsset asset) void
        + approve(DigitalAsset asset) void
        + reject(DigitalAsset asset) void
        + archive(DigitalAsset asset) void
        + getStateName() String
    }

    class ArchivedState {
        + submitForReview(DigitalAsset asset) void
        + approve(DigitalAsset asset) void
        + reject(DigitalAsset asset) void
        + archive(DigitalAsset asset) void
        + getStateName() String
    }

    %% 2. 디지털 자산 추상 클래스 및 상속 구조 (다형성)
    class DigitalAsset {
        <<abstract>>
        - String assetId
        - String title
        - String filePath
        - long fileSize
        - AssetState currentState
        - AssetMetadata metadata
        - List~AssetVersion~ versions
        + changeState(AssetState newState) void
        + requestReview() void
        + publish() void
        + archive() void
        + addVersion(AssetVersion version) void
        + getPreview()* String
    }

    class ImageAsset {
        - int width
        - int height
        - String colorSpace
        + getPreview() String
    }

    class VideoAsset {
        - int durationSeconds
        - String codec
        - String resolution
        + getPreview() String
    }

    class DocumentAsset {
        - int pageCount
        - String fileFormat
        + getPreview() String
    }

    %% 3. 메타데이터 및 버전 관리 (구성 관계)
    class AssetMetadata {
        - List~String~ tags
        - String copyrightInfo
        - LocalDateTime expirationDate
        - String creatorId
        + addTag(String tag) void
        + isExpired() boolean
    }

    class AssetVersion {
        - int versionNumber
        - String filePath
        - String changeLog
        - LocalDateTime createdAt
        - String updatedBy
    }

    %% 4. 사용자 및 권한
    class Role {
        <<enumeration>>
        ADMIN
        EDITOR
        VIEWER
    }

    class User {
        - String userId
        - String name
        - Role role
        + canApprove() boolean
        + canEdit() boolean
    }

    %% 5. 시스템 매니저 (Service)
    class DigitalAssetManager {
        - Map~String, DigitalAsset~ repository
        + uploadAsset(DigitalAsset asset, User user) void
        + approveAsset(String assetId, User approver) void
        + searchByTag(String tag) List~DigitalAsset~
        + getAssetsByState(String stateName) List~DigitalAsset~
    }

    %% 관계 정의
    AssetState <|.. DraftState
    AssetState <|.. InReviewState
    AssetState <|.. PublishedState
    AssetState <|.. ArchivedState

    DigitalAsset <|-- ImageAsset
    DigitalAsset <|-- VideoAsset
    DigitalAsset <|-- DocumentAsset

    DigitalAsset "1" --> "1" AssetState : 현재 상태 위임
    DigitalAsset "1" *-- "1" AssetMetadata : 메타데이터 포함
    DigitalAsset "1" *-- "1..*" AssetVersion : 버전 이력 보유

    User "1" --> "1" Role : 권한 보유
    DigitalAssetManager "1" o-- "many" DigitalAsset : 자산 관리
    DigitalAssetManager ..> User : 권한 검증
```

---

## 3. 상태 전이 다이어그램 (State Diagram)

```mermaid
stateDiagram-v2
    [*] --> DraftState : 자산 최초 등록
    DraftState --> InReviewState : submitForReview() [검토 요청]
    InReviewState --> PublishedState : approve() [승인]
    InReviewState --> DraftState : reject() [반려]
    PublishedState --> ArchivedState : archive() [보관/만료]
    DraftState --> ArchivedState : archive() [폐기/보관]
    ArchivedState --> [*]
```

---

## 4. 구현 체크리스트 (To-Do)

### Step 1. 패키지 구조 잡기
- [ ] `domain.asset` : `DigitalAsset`, `ImageAsset`, `VideoAsset`, `DocumentAsset`
- [ ] `domain.state` : `AssetState`, `DraftState`, `InReviewState`, `PublishedState`, `ArchivedState`
- [ ] `domain.meta` : `AssetMetadata`, `AssetVersion`
- [ ] `domain.user` : `User`, `Role`
- [ ] `service` : `DigitalAssetManager`

### Step 2. 상태 패턴(State Pattern) 구현
- [ ] `AssetState` 인터페이스 정의
- [ ] 각 상태별 허용되지 않은 전이 시 `IllegalStateException` 예외 처리 구현
- [ ] 상태 객체의 불필요한 생성을 막기 위해 싱글톤(Singleton) 또는 상수 인스턴스 적용 고려

### Step 3. 도메인 모델 및 비즈니스 로직 구현
- [ ] `DigitalAsset` 추상 클래스 및 하위 자산 클래스별 `getPreview()` 오버라이딩
- [ ] `AssetMetadata` 만료 여부(`isExpired()`) 및 태그 검색 기능 구현
- [ ] `DigitalAssetManager`에서 `User`의 `Role`에 따른 권한 검증 로직 추가

### Step 4. 테스트 및 검증
- [ ] 정상적인 상태 전이 흐름 테스트 (Draft ➔ InReview ➔ Published ➔ Archived)
- [ ] 비정상적인 상태 전이 차단 테스트 (예: Draft 상태에서 바로 Published 시도 시 예외 발생 확인)
- [ ] 권한 없는 사용자(`VIEWER`)의 승인/수정 시도 차단 테스트