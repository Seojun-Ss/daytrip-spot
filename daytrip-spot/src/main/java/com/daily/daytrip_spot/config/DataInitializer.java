package com.daily.daytrip_spot.config;

import com.daily.daytrip_spot.domain.TransportType;
import com.daily.daytrip_spot.domain.TravelPost;
import com.daily.daytrip_spot.repository.TravelPostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final TravelPostRepository travelPostRepository;

    @Override
    public void run(String... args) {
        if (travelPostRepository.count() == 0) {
            travelPostRepository.saveAll(List.of(
                    // ==================== 드라이브 코스 (10곳) ====================
                    TravelPost.builder()
                            .title("서울 북악스카이웨이 & 팔각정 야경 드라이브")
                            .region("서울 종로구 북악팔각정")
                            .transportType(TransportType.DRIVE)
                            .content("서울 도심 한복판에서 굽이치는 산길과 N서울타워·시내 야경을 한눈에 담을 수 있는 대표 서울 드라이브 코스입니다. 초보 운전자도 무리 없이 다녀오기 좋습니다.")
                            .build(),
                    TravelPost.builder()
                            .title("서울 남산 소월길 & 한강 잠원지구 야간 드라이브")
                            .region("서울 용산구 소월로")
                            .transportType(TransportType.DRIVE)
                            .content("남산 자락을 따라 이어지는 가로수길인 소월길을 달린 뒤 반포대교·잠원한강공원으로 내려가 야경과 편의점 라면을 즐기는 서울 시내 감성 드라이브 코스입니다.")
                            .build(),
                    TravelPost.builder()
                            .title("강릉 헌화로 해안 드라이브")
                            .region("강원 강릉시 헌화로")
                            .transportType(TransportType.DRIVE)
                            .content("심곡항에서 금진해변까지 바다 바로 옆을 달리는 당일치기 최고 해안 드라이브 코스입니다. 노을 질 무렵 창문을 열고 달리면 동해 파도가 눈앞에 펼쳐집니다.")
                            .build(),
                    TravelPost.builder()
                            .title("담양 메타세쿼이아길 & 관방제림 드라이브")
                            .region("전남 담양군 메타세쿼이아길")
                            .transportType(TransportType.DRIVE)
                            .content("울창한 메타세쿼이아 가로수길 드라이브 후 관방제림 산책과 국수거리에서 점심을 먹는 여유로운 힐링 코스입니다.")
                            .build(),
                    TravelPost.builder()
                            .title("남해 물미해안도로 & 독일마을 드라이브")
                            .region("경남 남해군 물미해안도로")
                            .transportType(TransportType.DRIVE)
                            .content("다도해 절경을 따라 굽이굽이 이어지는 물미해안도로를 달린 뒤 이국적인 남해 독일마을에서 수제 소시지와 맥주를 즐기는 드라이브 코스입니다.")
                            .build(),
                    TravelPost.builder()
                            .title("태안 안면도 꽃지해수욕장 서해 드라이브")
                            .region("충남 태안군 꽃지해수욕장")
                            .transportType(TransportType.DRIVE)
                            .content("서해안 고속도로를 타고 안면도로 내려가 할미·할아비 바위 낙조를 감상하고 대하구이·게국지를 맛보는 당일치기 드라이브 코스입니다.")
                            .build(),
                    TravelPost.builder()
                            .title("양평 두물머리 & 북한강변 드라이브")
                            .region("경기 양평군 두물머리")
                            .transportType(TransportType.DRIVE)
                            .content("서울 근교에서 가볍게 떠나 북한강 물안개와 느티나무 풍경을 감상하고, 연핫도그와 팔당댐 뷰 카페를 들르는 주말 대표 드라이브 코스입니다.")
                            .build(),
                    TravelPost.builder()
                            .title("영광 백수해안도로 노을 드라이브")
                            .region("전남 영광군 백수해안도로")
                            .transportType(TransportType.DRIVE)
                            .content("한국의 아름다운 길 100선에 선정된 16.8km 해안도로로, 기암괴석과 서해 갯벌, 붉은 일몰이 어우러진 드라이브 명소입니다.")
                            .build(),
                    TravelPost.builder()
                            .title("단양 보발재 구불길 & 도담삼봉 드라이브")
                            .region("충북 단양군 보발재")
                            .transportType(TransportType.DRIVE)
                            .content("S자로 굽이치는 산악 와인딩 도로를 달리며 탁 트인 소백산 능선을 감상하고 도담삼봉과 구경시장 마늘만두까지 즐기는 코스입니다.")
                            .build(),
                    TravelPost.builder()
                            .title("거제 바람의언덕 & 학동흑진주몽돌해변 드라이브")
                            .region("경남 거제시 바람의언덕")
                            .transportType(TransportType.DRIVE)
                            .content("에메랄드빛 남해 바다를 끼고 해안 일주도로를 달리며 바람의언덕 풍차와 몽돌 파도 소리를 만끽하는 남해안 대표 드라이브 코스입니다.")
                            .build(),

                    // ==================== 기차여행 코스 (9곳) ====================
                    TravelPost.builder()
                            .title("순천만국가정원 & 순천만습지 KTX 당일치기")
                            .region("전남 순천시 순천만국가정원")
                            .transportType(TransportType.TRAIN)
                            .content("순천역에서 시내버스나 스카이큐브로 바로 연결되는 대표 생태 기차여행 코스입니다. 사계절 정원 산책 후 순천만습지 갈대밭과 꼬막정식까지 하루에 즐길 수 있습니다.")
                            .build(),
                    TravelPost.builder()
                            .title("전주 한옥마을 & 객리단길 KTX 당일치기")
                            .region("전북 전주시 완산구 전주한옥마을")
                            .transportType(TransportType.TRAIN)
                            .content("전주역 도착 후 한옥마을 산책과 경기전, 객리단길 맛집, 남부시장 야시장까지 하루 만에 알차게 즐기는 뚜벅이 기차여행 코스입니다.")
                            .build(),
                    TravelPost.builder()
                            .title("춘천 ITX-청춘 소양강 스카이워크 코스")
                            .region("강원 춘천시 소양강스카이워크")
                            .transportType(TransportType.TRAIN)
                            .content("용산역에서 ITX-청춘을 타고 1시간 만에 도착해 소양강 스카이워크와 명동 닭갈비 골목, 구봉산 카페거리를 도는 당일치기 코스입니다.")
                            .build(),
                    TravelPost.builder()
                            .title("경주 황리단길 & 첨성대 KTX 뚜벅이 여행")
                            .region("경북 경주시 황리단길")
                            .transportType(TransportType.TRAIN)
                            .content("경주역에서 버스나 택시로 이동해 황리단길 감성 카페와 대릉원, 첨성대, 동궁과 월지 야경까지 하루 만에 완주하는 기차여행입니다.")
                            .build(),
                    TravelPost.builder()
                            .title("여수 오동도 & 해상케이블카 KTX 당일치기")
                            .region("전남 여수시 오동도")
                            .transportType(TransportType.TRAIN)
                            .content("여수엑스포역에서 도보로 이동해 오동도 동백숲 산책 후 해상케이블카를 타고 돌산공원 야경까지 즐기는 인기 기차여행 코스입니다.")
                            .build(),
                    TravelPost.builder()
                            .title("강릉 안목해변 카페거리 KTX 당일치기")
                            .region("강원 강릉시 안목해변")
                            .transportType(TransportType.TRAIN)
                            .content("강릉역에서 버스로 15분이면 닿는 안목해변 커피거리에서 오션뷰 커피를 즐기고 중앙시장 닭강정과 초당순두부를 맛보는 코스입니다.")
                            .build(),
                    TravelPost.builder()
                            .title("군산 시간여행마을 & 초원사진관 기차여행")
                            .region("전북 군산시 초원사진관")
                            .transportType(TransportType.TRAIN)
                            .content("군산역에서 내려 신흥동 일본식 가옥, 초원사진관, 경암동 철길마을까지 걸어서 둘러보며 이성당 단팥빵을 챙기는 레트로 감성 여행입니다.")
                            .build(),
                    TravelPost.builder()
                            .title("부산 해운대 블루라인파크 & 광안리 KTX 여행")
                            .region("부산 해운대구 해운대블루라인파크")
                            .transportType(TransportType.TRAIN)
                            .content("부산역 도착 후 지하철로 해운대로 이동해 해변열차를 타고 청사포를 둘러본 뒤 광안대교 야경까지 보고 돌아오는 알찬 KTX 코스입니다.")
                            .build(),
                    TravelPost.builder()
                            .title("수원 화성 행궁동 & 방화수류정 1호선 기차여행")
                            .region("경기 수원시 팔달구 방화수류정")
                            .transportType(TransportType.TRAIN)
                            .content("수원역에서 도보·버스로 10분이면 도착해 수원화성 성곽길과 방화수류정 피크닉, 행리단길 골목 카페와 통닭거리를 즐기는 가성비 기차여행입니다.")
                            .build()
            ));
        }
    }
}