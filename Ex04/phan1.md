Phần 1 – Phân tích
Input: username, password, confirmPassword
Output: hợp lệ hoặc lỗi “mật khẩu không khớp”
Giải pháp:
if-else trong Controller → đơn giản nhưng không clean
Custom Validator (class-level) → tách logic, chuẩn hơn
Phần 2 – So sánh
Tiêu chí	if-else	Custom Validator
Code	Nhiều	Ít
Tái sử dụng	x	v
Clean Code	x	v