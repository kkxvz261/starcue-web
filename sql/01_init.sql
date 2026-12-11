-- StarCue 초기 도메인 스키마 및 샘플 데이터 (MySQL 8.0)
USE starcue_dev;

-- 기존 테이블이 있을 경우 초기화 (개발 초기 재실행 편의용)
DROP TABLE IF EXISTS spots;

-- 별 관측 포인트 테이블
CREATE TABLE spots (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '관측 포인트 고유 ID',
    name VARCHAR(100) NOT NULL COMMENT '장소명',
    region VARCHAR(50) NOT NULL COMMENT '지역 (시/도 및 시/군/구)',
    address VARCHAR(255) NULL COMMENT '상세 주소 또는 진입 랜드마크',
    latitude DECIMAL(10, 7) NOT NULL COMMENT '위도',
    longitude DECIMAL(10, 7) NOT NULL COMMENT '경도',
    bortle_scale TINYINT UNSIGNED NOT NULL COMMENT '광공해 등급 (1~9등급, 낮을수록 어두움)',
    is_parking_available BOOLEAN NOT NULL DEFAULT FALSE COMMENT '주차 가능 여부',
    is_car_camping_available BOOLEAN NOT NULL DEFAULT FALSE COMMENT '차박 가능 여부',
    memo TEXT NULL COMMENT '시야 방해물, 화장실 유무, 노면 상태 등 현장 메모',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '등록일시',
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '수정일시',
    CONSTRAINT chk_bortle_scale CHECK (bortle_scale BETWEEN 1 AND 9),
    INDEX idx_spots_region (region),
    INDEX idx_spots_bortle (bortle_scale)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='별 관측 포인트';

-- 샘플 데이터 2건 삽입
INSERT INTO spots (
    name,
    region,
    address,
    latitude,
    longitude,
    bortle_scale,
    is_parking_available,
    is_car_camping_available,
    memo
) VALUES
(
    '새별오름 주차장',
    '제주 제주시 애월읍',
    '제주특별자치도 제주시 애월읍 봉성리 산59-8',
    33.3662100,
    126.3575800,
    4,
    TRUE,
    TRUE,
    '주차 공간이 넓고 남쪽~서쪽 시야가 트여 은하수 촬영에 유리함. 야간 바람이 강해 방한 및 삼각대 무게추 필수.'
),
(
    '화순 곶자왈 인근 공터',
    '제주 서귀포시 안덕면',
    '제주특별자치도 서귀포시 안덕면 서광리 산39',
    33.2845200,
    126.3389100,
    3,
    TRUE,
    FALSE,
    '주변 가로등이 적어 광공해 등급이 낮음. 진입로가 좁아 야간 서행 필요하며 취사 및 장기 차박은 제한됨.'
);

-- 반영 결과 검증 조회
SELECT
    id,
    name,
    region,
    latitude,
    longitude,
    bortle_scale,
    is_parking_available,
    is_car_camping_available,
    created_at
FROM spots;