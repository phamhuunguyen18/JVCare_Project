/**
 * Form validation utilities - JVCare Client-side Validation
 */

// Kiểm tra định dạng Email chuẩn
function validateEmail(email) {
  const re = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
  return re.test(email);
}

// Kiểm tra số điện thoại (Định dạng Việt Nam)
function validatePhone(phone) {
  const re = /^(0|\+84)[0-9]{9}$/;
  return re.test(phone);
}

// Kiểm tra các trường bắt buộc không được để trống
function validateRequired(value) {
  return value !== null && value.trim() !== "";
}

// Tự động gán bộ kiểm tra dữ liệu vào Form bằng ID
function addFormValidation(formId) {
  const form = document.getElementById(formId);
  if (!form) return;

  form.addEventListener("submit", function (e) {
    let isValid = true;
    const inputs = form.querySelectorAll(
      "input[required], select[required], textarea[required]",
    );

    inputs.forEach((input) => {
      if (!validateRequired(input.value)) {
        isValid = false;
        input.classList.add("is-invalid");
        showValidationError(
          input,
          "Trường này là bắt buộc không được bỏ trống",
        );
      } else {
        input.classList.remove("is-invalid");
        hideValidationError(input);
      }

      // Nếu là ô nhập email, kiểm tra định dạng email
      if (
        input.type === "email" &&
        input.value &&
        !validateEmail(input.value)
      ) {
        isValid = false;
        input.classList.add("is-invalid");
        showValidationError(input, "Địa chỉ Email không hợp lệ");
      }

      // Nếu là ô nhập số điện thoại, kiểm tra định dạng sđt
      if (input.type === "tel" && input.value && !validatePhone(input.value)) {
        isValid = false;
        input.classList.add("is-invalid");
        showValidationError(
          input,
          "Số điện thoại không hợp lệ (Phải có 10 số)",
        );
      }
    });

    // Nếu có bất kỳ ô nào lỗi, chặn không cho gửi dữ liệu lên server
    if (!isValid) {
      e.preventDefault();
    }
  });
}

function showValidationError(input, message) {
  let errorDiv = input.nextElementSibling;
  if (!errorDiv || !errorDiv.classList.contains("invalid-feedback")) {
    errorDiv = document.createElement("div");
    errorDiv.className = "invalid-feedback";
    input.parentNode.insertBefore(errorDiv, input.nextSibling);
  }
  errorDiv.textContent = message;
}

function hideValidationError(input) {
  const errorDiv = input.nextElementSibling;
  if (errorDiv && errorDiv.classList.contains("invalid-feedback")) {
    errorDiv.remove();
  }
}
