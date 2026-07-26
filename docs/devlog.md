# This is my private development diary
## All things will be written in Korean

## 2026-07-16

### 한일
- Fabric 1.21.1 프로젝트 생성
- IntelliJ에서 runClient 성공
- GitHub repo 연결
- 데스크탑/노트북 개발 흐름 테스트

### 배운것
- git clone, add, commit, push, pull 등 개발 환경을 git을 이용해 저장하는 법

## 2026-07-26

### 한일
- `bucketeverything:null_item` 아이템 등록 및 이름 표시, 모델 연결, 아이콘 표시, Creative Tab에 추가 성공
- `EntityBucketItem`, `BucketItem` 등 바닐라 양동이 관련 클래스 확인
- 픽셀 아이콘 제작 도구와 작업 방식 확정

### 배운것
- `ModItems.java`는 Fabric이 요구하는 필수 클래스가 아니라, 아이템 등록 코드를 분리하기 위한 개발자 관례라는 것
- Fabric이 직접 호출하는 시작점은 `BucketEverything.onInitialize()`이고, 그 안에서 `ModItems.registerModItems()`를 호출해야 한다는 것
- `new Item(...)`으로 객체를 만들고, `Registry.register(...)`를 통해 Minecraft가 인식할 수 있는 아이템으로 등록한다는 것
- `public static final Item NULL_ITEM`은 등록된 아이템 객체를 참조하는 공용 상수처럼 쓰인다는 것
- 아이템이 제대로 보이려면 Java 코드뿐 아니라 `lang`, `model`, `texture` 리소스가 함께 필요하다는 것
- Fabric 공식문서를 통해 아이템 등록, 크리에이티브 탭 추가, 리소스 구조 같은 정보를 찾을 수 있다는 것
- 공식문서는 버전별로 내용이 달라질 수 있으므로, 현재 프로젝트 버전인 1.21.1 기준 문서를 확인해야 한다는 것
- IntelliJ에서 `Ctrl + B`를 사용하면 클래스나 메서드의 정의로 이동할 수 있어, 바닐라 코드 구조를 확인하는 데 유용하다는 것
- `Ctrl + N`을 두 번 누르거나 non-project items까지 포함하면 Minecraft 내부 클래스도 검색할 수 있다는 것
- `EntityBucketItem`은 엔티티가 담긴 양동이의 동작을 참고하기 좋은 바닐라 클래스라는 것