# ForgeTazAI 0.1

Bản thử nghiệm auto-click Android (minSdk 26 / Android 8.0+), dự kiến chạy trên Android 8.1.

## Chức năng hiện có
- Cài đặt tọa độ X/Y theo pixel.
- Cài đặt khoảng cách chạm (ms, tối thiểu 100 ms).
- Dùng AccessibilityService để gửi thao tác chạm.

## Giới hạn
- Chưa nhận diện giao diện ForgeTaz.
- Chưa tự dùng Vảy rồng rạn, Dây cốt ân hận hoặc Mảnh sao nguội.
- Chưa có nút nổi trên màn hình game.
- Tọa độ cần được thử và điều chỉnh theo độ phân giải điện thoại.

## Build
GitHub Actions chạy workflow `Build ForgeTazAI APK`. APK được xuất thành artifact `ForgeTazAI-debug`.
