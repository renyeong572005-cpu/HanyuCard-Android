# HanyuCard: Học Tiếng Trung Kiểu RPG

**HanyuCard: Học Tiếng Trung Kiểu RPG** là ứng dụng học từ vựng tiếng Trung offline trên Android, xây dựng bằng **Kotlin**, **Jetpack Compose (Material Design 3)** và kiến trúc **MVVM**.

## 1. Tính năng nổi bật

- **Linh vật gấu trúc Bào Bào (Compose Canvas)**: Thay đổi cảm xúc theo chuỗi ngày học và thao tác: *Buồn ngủ* khi hôm nay chưa ôn bài, *Vui vẻ* khi trả lời đúng, *Cổ vũ* khi chọn sai và *Bình thường* khi đã ôn bài.
- **Hệ thống EXP, Cấp độ & Streak**: Nhận EXP khi lật thẻ học từ mới (+2 EXP), đánh dấu đã thuộc (+10 EXP) và thắng mini-game. Thăng cấp qua 3 bậc: **Tân thủ HSK1** (0 EXP) → **Học viên HSK2** (150 EXP) → **Cao thủ HSK3** (400 EXP).
- **Flashcard 3D tô màu 4 thanh điệu**: Pinyin được tô màu phân biệt tự động (**Thanh 1: Đỏ**, **Thanh 2: Xanh lá**, **Thanh 3: Xanh dương**, **Thanh 4: Tím**) kèm ví dụ giao tiếp song ngữ.
- **Phát âm TTS 2 tốc độ (zh-CN)**: Hỗ trợ đọc chậm **0.75x** và đọc bình thường **1.0x** hoàn toàn offline qua Android `TextToSpeech`.
- **Đấu Trường Phản Xạ**:
  - *Trắc nghiệm đếm ngược 10 giây* có tính chuỗi **Combo x2** (từ 3 câu đúng) và **Combo x3** (từ 5 câu đúng).
  - *Ghép cặp Hán tự – Nghĩa tiếng Việt* (4×2) kèm phát âm trực tiếp và thưởng +10 EXP khi chiến thắng.
- **Lưu trữ offline (`SharedPreferences`)**: Lưu EXP, cấp độ, streak, trạng thái đã ôn hôm nay, từ yêu thích, từ đã thuộc và từ người dùng tự thêm.

## 2. Cấu hình kỹ thuật

- AGP `8.7.2` · Kotlin `2.0.21` · Compose BOM `2024.10.01`
- `compileSdk = 35` · `targetSdk = 35` · `minSdk = 24` · Java `17`
- Kiến trúc MVVM: `model/`, `data/`, `util/` (`TtsManager`, `PinyinTones`), `ui/` (`HanyuCardViewModel`, `components/`, `screens/`, `theme/`).

## 3. Hướng dẫn mở trên Android Studio

1. Mở **Android Studio** phiên bản mới nhất → **File → Open** thư mục `HanyuCard`.
2. Đợi **Gradle Sync** hoàn tất.
3. Chạy trên thiết bị thật hoặc máy ảo Android API 24+ (**Run ▶**).

## 4. Thông tin tác giả

- **Họ và tên**: Trần Hoàng Xuân Vũ
- **Mã sinh viên**: K235480106080
- **Lớp**: K59KTP.K01
