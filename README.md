# 디지털 자산 관리 시스템 (DAM)

자바프로그래밍2 03분반 텀프로젝트. 이미지·문서의 파일 경로와 메타데이터를 등록하고, 태그나 제목으로 찾고, 검토를 거쳐 배포하는 관리 시스템을 설계한다. 아래 내용은 **구현 계획**이며, 실제 코드 완성이나 테스트 통과를 뜻하지 않는다.

## 핵심 기능

- **등록과 수정:** 이미지와 문서를 고유 ID로 등록한다. 초안에서만 제목·경로를 수정하거나 태그를 추가한다.
- **검색:** 제목 또는 태그의 부분 일치로 찾는다. 열람자는 배포된 자산만 볼 수 있다.
- **검토와 배포:** 편집자가 검토를 요청한다. 관리자가 승인하면 배포되고 반려하면 초안으로 돌아간다.
- **보관:** 관리자가 배포된 자산을 보관할 수 있다. 보관은 삭제가 아니며, 관리 기록은 남는다.

## 설계 요약

`DigitalAsset`이 공통 필드와 상태 변경 규칙을 갖고, `ImageAsset`과 `DocumentAsset`이 유형별 요약을 제공한다. `AssetMetadata`는 태그, `User`는 역할별 권한, `DigitalAssetManager`는 등록·검색과 사용 요청의 진입점을 담당한다. 권한 확인은 매니저에서, 상태 전이 검증은 자산 객체 안에서 처리한다.

## 문서 구조

| 파일 | 내용 |
| --- | --- |
| [TODO.md](TODO.md) | 단계별 구현·검증 체크리스트 |
| [srs.md](srs.md) | 기능 범위, 사용자 역할, 요구사항 |
| [architecture.md](architecture.md) | 객체 역할, 클래스 관계, 클래스·순차 다이어그램 |
| [test_plan.md](test_plan.md) | 주요 처리 규칙, 예외 및 테스트 명세 |
| [class-diagram.mmd](class-diagram.mmd) | 클래스 다이어그램 Mermaid 원본 |
| [sequence-diagram.mmd](sequence-diagram.mmd) | 순차 다이어그램 Mermaid 원본 |

Notion에서는 `architecture.md`의 설명을 붙여 넣고, 다이어그램은 `mermaid` 코드 블록에 `.mmd` 파일의 본문을 붙여 넣는다. 이 개정안은 문서만 다루며 기존 저장소의 Java 소스, Git 이력, 제출 상태는 변경하지 않는다.

[과제 공지](https://build-to-protect.notion.site/Term-Project-v1-0-41b4e837b6f7809eade1f6830b468a71)
