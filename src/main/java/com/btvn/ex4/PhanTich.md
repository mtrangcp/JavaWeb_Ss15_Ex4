1. Input / Output
   Input từ Controller xuống Service
      String categoryName
      Double discountPercentage
   Output mong đợi
      Thông báo thành công / thất bại
      Số lượng sản phẩm đã cập nhật

Ví dụ:
Giảm giá thành công 12.500 sản phẩm
hoặc
Không tìm thấy sản phẩm nào để cập nhật

2. Hai giải pháp Spring Data JPA
   Giải pháp 1: Load 50.000 entity lên RAM rồi saveAll()
   Ưu điểm
      Dễ hiểu
      Dễ debug
      Có xử lý từng object
   Nhược điểm
      Load 50.000 object vào RAM
      Tốn memory
      Chậm
      Có thể sinh 50.000 UPDATE

   Giải pháp 2: UPDATE trực tiếp DB bằng JPQL
   Ưu điểm
      Nhanh
      1 câu SQL duy nhất
      Không load entity
   Nhược điểm
      Không có object trong memory
      Cần clear persistence context


   Phần B: So sánh
   Tiêu chí	            Giải pháp 1	                  Giải pháp 2
   RAM	                Rất cao	                      Thấp
   Tốc độ	            Chậm	                      Rất nhanh
   SQL sinh ra	        Rất nhiều	                  1 câu
   Dirty Checking	    Có	                          Không cần
   Rủi ro cache	        Thấp	                      Có nếu không clear
   Phù hợp 	            Không	                      Phù hợp
  
   --> Giải pháp 2 - UPDATE trực tiếp DB bằng JPQL

Vì:
50.000 record là dữ liệu lớn
Cần nhanh
Ít RAM
Ít SQL

- luồng xử lý
  Nhận categoryName, discountPercentage
  Kiểm tra discount <0 hoặc >100 ?
  => lỗi
  Gọi repository update
  Nếu rowsAffected = 0
  => Không tìm thấy sản phẩm
  Else thành công
