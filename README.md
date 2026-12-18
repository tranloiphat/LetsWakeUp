# LetsWakeUp

Ứng dụng báo thức chống ngủ nướng cho **Android & iOS**: khi báo thức reo, màn hình tự động quay **vòng quay 6 món đồ quanh khu vực đánh răng/rửa mặt** (*Bàn chải đánh răng, Kem đánh răng, Gương, Khăn mặt, Bồn rửa mặt, Sữa rửa mặt*). Ngay sau khi dừng, camera tự động mở — người dùng phải vào nhà vệ sinh chụp đúng món đồ đó để tắt chuông.

## Công nghệ sử dụng

- **Mobile:** React Native (Expo + TypeScript)
- **Backend:** Java 21, Spring Boot 3, Maven, Spring Data JPA, Flyway, Swagger/OpenAPI
- **Database:** MySQL 8 (chạy qua Docker Compose)
- **AI Vision (Phase 2):** Gemini Vision API *(không lưu ảnh chụp vĩnh viễn để bảo vệ riêng tư)*

## Cấu trúc thư mục

```text
LetsWakeUp/
├── backend/    # Spring Boot REST API + Docker Compose (MySQL 8)
└── mobile/     # React Native (Expo + TypeScript) app
```

## Chạy Database cục bộ (MySQL 8 bằng Docker)

```bash
cd backend
cp .env.example .env
docker compose up -d
```
