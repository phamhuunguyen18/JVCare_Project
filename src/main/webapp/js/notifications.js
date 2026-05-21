/**
 * Toast notifications using SweetAlert2 - Giao diện thông báo xịn sò cho JVCare
 * Yêu cầu import thư viện trong file JSP: <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
 */

// Hiển thị thông báo thành công màu xanh lá
function showSuccess(message) {
  Swal.fire({
    icon: "success",
    title: "Thành công!",
    text: message,
    timer: 3000,
    showConfirmButton: false,
    toast: true,
    position: "top-end",
  });
}

// Hiển thị thông báo lỗi màu đỏ
function showError(message) {
  Swal.fire({
    icon: "error",
    title: "Lỗi hệ thống!",
    text: message,
    timer: 3000,
    showConfirmButton: false,
    toast: true,
    position: "top-end",
  });
}

// Hiển thị hộp thoại hỏi "Có chắc chắn muốn xóa không?" trước khi hành động
function confirmDelete(message, callback) {
  Swal.fire({
    title: "Xác nhận xóa dữ liệu?",
    text:
      message ||
      "Bạn có chắc chắn muốn xóa? Hành động này không thể hoàn tác dữ liệu!",
    icon: "warning",
    showCancelButton: true,
    confirmButtonColor: "#d33",
    cancelButtonColor: "#3085d6",
    confirmButtonText: "Đồng ý xóa",
    cancelButtonText: "Hủy bỏ",
  }).then((result) => {
    if (result.isConfirmed && callback) {
      callback(); // Chạy hàm xóa nếu người dùng bấm đồng ý
    }
  });
}

// Hiển thị màn hình chờ xoay xoay khi hệ thống đang xử lý dữ liệu nặng
function showLoading(message) {
  Swal.fire({
    title: message || "Đang xử lý dữ liệu. Vui lòng đợi...",
    allowOutsideClick: false,
    didOpen: () => {
      Swal.showLoading();
    },
  });
}

// Tắt màn hình chờ xoay xoay
function hideLoading() {
  Swal.close();
}
