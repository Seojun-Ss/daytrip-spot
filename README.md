# 🚄🚗 하루여행 (Daytrip Spot)
> **국내 당일치기 기차여행 & 드라이브 명소 추천 및 후기 큐레이션 웹 애플리케이션**

## 1. 프로젝트 개요
짧은 주말이나 공강 시간에 가볍게 다녀올 수 있는 **국내 당일치기 여행 코스**를 이동 수단(`기차여행` / `드라이브`)별로 추천하고, **Kakao Maps API**를 통해 위치 확인 및 길찾기, 방문자 별점·한줄 후기 공유까지 한 번에 제공하는 풀스택 웹 서비스입니다.

## 2. 기술 스택
* **Backend:** Java 21, Spring Boot 4.2.0, Spring WebMVC, Spring Data JPA, Lombok
* **Database:** H2 Database (In-Memory)
* **Frontend:** HTML5, CSS3, Vanilla JavaScript (Fetch API), Bootstrap 5.3
* **External API:** Kakao Maps JavaScript SDK (`Places` 키워드 검색, `Geocoder` 주소 변환, 길찾기 링크 연동)

## 3. 핵심 기능
1. **이동 수단별 큐레이션 및 실시간 검색**
    * `전체 / 기차여행(TRAIN) / 드라이브(DRIVE)` 카테고리 필터링 및 지역명·코스 제목 실시간 검색
    * 서버 구동 시 `DataInitializer`를 통한 국내 대표 당일치기 명소 19곳(서울 도심 드라이브, 전국 해안도로, KTX/ITX 기차여행) 자동 초기화
2. **Kakao Maps 실시간 위치 시각화 & 길찾기 연동**
    * 명소 카드 선택 시 `Places` 키워드 검색 및 `Geocoder` 2단계 좌표 변환으로 지도 자동 이동(`panTo`) 및 커스텀 인포윈도우 표시
    * 카카오맵 목적지 길찾기 새 탭 바로가기 지원
3. **명소 CRUD 및 1:N 방문자 후기·평점 시스템**
    * 모달 UI 기반 새 명소 등록(`POST`), 정보 수정(`PUT`), 삭제(`DELETE`)
    * 명소별 별점(1~5점) 및 한줄 후기 작성·삭제 시 **평균 별점과 후기 개수 실시간 자동 집계**
    * 부모 명소 삭제 시 연관된 하위 후기 자동 삭제(`CascadeType.REMOVE` / `OnDeleteAction.CASCADE`)

## 4. 데이터베이스 구조 (1:N 연관관계)
* **`TravelPost` (1)** : `id`, `title`, `region`, `transport_type (TRAIN | DRIVE)`, `content`, `created_at`
* **`Review` (N)** : `id`, `rating (1~5)`, `comment`, `travel_post_id (FK)`, `created_at`

## 5. REST API 명세

| 기능 | Method | Endpoint | 비고 |
| :--- | :---: | :--- | :--- |
| 명소 전체 / 유형별 조회 | `GET` | `/api/posts?type={TRAIN\|DRIVE}` | 평균 평점 및 후기 수 포함 |
| 명소 단건 상세 조회 | `GET` | `/api/posts/{id}` | |
| 새 명소 등록 | `POST` | `/api/posts` | JSON Body |
| 명소 정보 수정 | `PUT` | `/api/posts/{id}` | JSON Body |
| 명소 삭제 | `DELETE` | `/api/posts/{id}` | 연관 후기 Cascade 삭제 |
| 특정 명소 후기 등록 | `POST` | `/api/posts/{postId}/reviews` | JSON Body (`rating`, `comment`) |
| 특정 명소 후기 목록 조회 | `GET` | `/api/posts/{postId}/reviews` | 최신순 정렬 |
| 후기 삭제 | `DELETE` | `/api/reviews/{reviewId}` | |

## 6. 실행 방법
1. `src/main/resources/static/index.html` 하단 카카오맵 SDK 스크립트의 `appkey`에 발급받은 JavaScript 키를 입력합니다.
2. `DaytripSpotApplication`을 실행한 후 브라우저에서 `http://localhost:8081`로 접속합니다.