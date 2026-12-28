# HanyuCard – Học Tiếng Trung Thú Vị

**HanyuCard** là ứng dụng học từ vựng tiếng Trung offline trên nền tảng Android, được xây dựng hoàn toàn bằng **Kotlin** và **Jetpack Compose (Material Design 3)**.

---

## 1. Ý tưởng & Phong cách thiết kế

- **Phong cách Á Đông hiện đại**: Lấy cảm hứng từ giấy xuyến chỉ (nền kem sáng `#FAF7F2`), dấu triện đỏ son (`#C44133`) và sắc vàng ấm (`#C78A1B`).
- **Hỗ trợ đầy đủ Dark Mode**: Giao diện tối dịu mắt (`#161210`) giúp học ban đêm thoải mái.
- **100% Offline, không cần API key**: Tất cả từ vựng, giọng đọc phát âm (Android `TextToSpeech` với `Locale.CHINESE`) và lưu trữ tiến độ (`SharedPreferences`) đều chạy trực tiếp trên thiết bị.

---

## 2. Các tính năng nổi bật

1. **Màn hình chính (Home Dashboard)**
   - Thẻ hồ sơ học tập gọn gàng: Chuỗi ngày học (Streak), Tổng điểm XP, Cấp độ (*Tân binh → Nhập môn → Sơ cấp → Trung cấp → Thông thạo → Bậc thầy*) và thanh tiến độ tổng thể.
   - 6 chủ đề từ vựng chuẩn (42 từ kèm Chữ Hán, Pinyin có dấu thanh, Nghĩa tiếng Việt, câu ví dụ song ngữ): **Chào hỏi, Số đếm, Mua sắm, Ăn uống, Sinh hoạt, Du lịch & Giao thông**.
   - Truy cập nhanh **Từ vựng yêu thích** và **Ôn tập từ chưa thuộc**.
   - Tìm kiếm nhanh theo chữ Hán, Pinyin hoặc nghĩa tiếng Việt và nút **(+)** để tự thêm từ vựng mới.

2. **Học Flashcard 3D thông minh**
   - Thẻ từ vựng lớn có hiệu ứng lật 3D mượt mà (`graphicsLayer` với `rotationY`).
   - **Mặt trước**: Chữ Hán cỡ lớn, nút nghe phát âm chuẩn (`TextToSpeech`), nút **Ẩn/Hiện Pinyin** để tự kiểm tra trí nhớ.
   - **Mặt sau**: Nghĩa tiếng Việt, Pinyin, câu ví dụ song ngữ (có nghe phát âm câu ví dụ) và nút đánh dấu **Yêu thích**.
   - Hai nút thao tác nhanh: **Chưa thuộc** (đánh dấu ôn lại) và **Đã thuộc** (**+10 XP**, tự động chuyển thẻ).

3. **Trò chơi & Kiểm tra (2 chế độ)**
   - **Trắc nghiệm nhanh (Quiz)**: 10 câu ngẫu nhiên 4 đáp án (kết hợp Chữ Hán → Nghĩa và Nghĩa → Chữ Hán), đếm thời gian, phản hồi rung (`HapticFeedback`), cộng XP và bảng tổng kết điểm.
   - **Ghép cặp từ (Matching Game)**: 4 thẻ Chữ Hán và 4 thẻ Nghĩa tiếng Việt xáo trộn; chạm ghép đúng để làm biến mất thẻ, có đếm số lượt sai và thời gian hoàn thành.

4. **Lưu trữ bền vững**
   - Dùng `SharedPreferences` (kết hợp `org.json` có sẵn trong Android SDK) để lưu XP, Streak, từ đã thuộc/chưa thuộc, danh sách yêu thích, chế độ Dark Mode và các từ người dùng tự thêm.

---

## 3. Cấu trúc dự án

```text
HanyuCard/
├── settings.gradle.kts
├── build.gradle.kts
├── gradle.properties
├── gradle/libs.versions.toml
├── README.md
└── app/
    ├── build.gradle.kts
    ├── proguard-rules.pro
    └── src/main/
        ├── AndroidManifest.xml
        ├── res/
        │   ├── drawable/
        │   ├── mipmap-anydpi-v26/
        │   └── values/
        └── java/com/example/hanyucard/
            ├── MainActivity.kt
            ├── model/VocabModels.kt
            ├── data/
            │   ├── DefaultVocabulary.kt
            │   └── ProgressRepository.kt
            ├── util/TtsManager.kt
            └── ui/
                ├── HanyuCardViewModel.kt
                ├── theme/Theme.kt
                ├── components/AddWordDialog.kt
                └── screens/
                    ├── HomeScreen.kt
                    ├── FlashcardScreen.kt
                    └── GamesScreen.kt
```

---

## 4. Hướng dẫn build & chạy trên Android Studio

1. Mở **Android Studio** phiên bản mới nhất (Ladybug 2024.2 trở lên).
2. Chọn **File → Open** và trỏ tới thư mục `HanyuCard` (chứa file `settings.gradle.kts`).
3. Đợi Android Studio đồng bộ Gradle (**Sync Project with Gradle Files**).
4. Kết nối thiết bị thật hoặc bật máy ảo Android (**API 24+**, khuyến nghị **API 34/35**).
5. Nhấn **Run ▶** để cài đặt và trải nghiệm ứng dụng.

> **Lưu ý phát âm offline**: Trên một số máy ảo chưa cài gói giọng tiếng Trung, hãy vào **Settings → System → Languages & input → Text-to-speech output → Google Speech Services → Install voice data → Chinese (China)** để giọng đọc phát âm mượt mà nhất.

---

## 5. Thông tin tác giả

- **Họ và tên**: Trần Hoàng Xuân Vũ
- **Mã sinh viên**: K235480106080
- **Lớp**: K59KTP.K01
