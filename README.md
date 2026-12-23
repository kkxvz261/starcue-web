Markdown

# StarCue
지역별 별 관측 포인트 및 기상, 광공해 조건 안내 웹/앱 프로젝트

## 개발 환경
- DB Server : 노트북 MySQL ('starcue_dev')
- Dev Tools : VS Code, Git/GitHub, DBeaver Community, Bruno

## 환경 변수 ('.env')
'.env.example'을 복사해 '.env'를 생성하고 아래 키 값을 설정합니다.

'''env
APP_ENV=development
APP_HOST=0.0.0.0
APP_PORT=8000

DB_HOST=192.168.19.123
DB_PORT=3306
DB_NAME=starcue_dev
DB_USER=starcue_user
DB_PASSWORD=your_password

## API Endpoints
| Method | Path | Query | Path Param | Status | Description |
| :--- | :--- | :--- | :--- | :--- | :--- |
| GET | '/health' | - | - | '200 OK' | 서버 및 DB 연결 상태 확인 |
| GET | '/api/spots/' | - | - | '200 OK' | 전체 스팟 목록 조회 |
| GET | '/api/spots/' | 'region' (optional) - | '200 OK' | 지역명 부분 일치 필터링 조회 (예 : 'region=안덕면') |
| GET | '/api/spots/{id}' | - | 'id' (path) | '200 OK' | 단건 스팟 조회 |
| GET | '/api/spots/{id}' | - | 'id' (path) | '404 Not Found' | 존재하지 않는 ID 조회 시 예외 응답 |