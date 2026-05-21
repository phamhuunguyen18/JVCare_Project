package com.jvcare.controller;

import com.jvcare.dao.PatientDAO;
import com.jvcare.dao.AppointmentDAO;
// import com.jvcare.dao.DoctorDAO; // Mở ra nếu bạn đã có DoctorDAO
import com.jvcare.model.Patient;
import com.jvcare.model.Appointment;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {
    
    private PatientDAO patientDAO = new PatientDAO();
    private AppointmentDAO appointmentDAO = new AppointmentDAO();
    // private DoctorDAO doctorDAO = new DoctorDAO(); // Mở ra nếu có
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Lấy từ khóa tìm kiếm (q) và loại tìm kiếm (type) từ giao diện gửi lên
        String query = request.getParameter("q");
        String type = request.getParameter("type"); // patient, doctor, appointment
        
        if (query == null || query.trim().isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        
        Map<String, Object> results = new HashMap<>();
        
        // Phân loại tìm kiếm theo yêu cầu đề bài
        if ("patient".equals(type)) {
            results.put("patients", searchPatients(query));
        } else if ("appointment".equals(type)) {
            results.put("appointments", searchAppointments(query));
        } else if ("doctor".equals(type)) {
            results.put("doctors", searchDoctors(query));
        } else {
            // Nếu không chọn type, tìm kiếm global (tất cả)
            results.put("patients", searchPatients(query));
            results.put("appointments", searchAppointments(query));
            results.put("doctors", searchDoctors(query));
        }
        
        // Trả về kết quả dạng JSON để làm tính năng AJAX Autocomplete (Gợi ý khi gõ)
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        Gson gson = new Gson();
        PrintWriter out = response.getWriter();
        out.print(gson.toJson(results));
        out.flush();
    }
    
    // 1. Hàm tìm kiếm bệnh nhân (Tên, Mã bệnh nhân, SĐT)
    private List<Map<String, String>> searchPatients(String query) {
        List<Map<String, String>> results = new ArrayList<>();
        List<Patient> patients = patientDAO.getAllPatients(); 
        
        String q = query.toLowerCase();
        for (Patient p : patients) {
            if ((p.getFullName() != null && p.getFullName().toLowerCase().contains(q)) ||
                (p.getPatientCode() != null && p.getPatientCode().toLowerCase().contains(q)) ||
                (p.getPhone() != null && p.getPhone().contains(q))) {
                
                Map<String, String> item = new HashMap<>();
                item.put("id", String.valueOf(p.getPatientId()));
                item.put("name", p.getFullName());
                item.put("code", p.getPatientCode());
                item.put("phone", p.getPhone());
                results.add(item);
                
                if (results.size() >= 10) break; // Giới hạn tối đa 10 kết quả hiển thị
            }
        }
        return results;
    }
    
    // 2. Hàm tìm kiếm lịch hẹn (Mã, Ngày, Bệnh nhân)
    private List<Map<String, String>> searchAppointments(String query) {
        List<Map<String, String>> results = new ArrayList<>();
        // Giả sử bạn có hàm lấy tất cả lịch hẹn trong AppointmentDAO
        // List<Appointment> appointments = appointmentDAO.getAllAppointments();
        
        // Bạn có thể viết logic lập vòng lặp tương tự như tìm kiếm bệnh nhân ở đây
        return results;
    }

    // 3. Hàm tìm kiếm bác sĩ (Tên, Chuyên khoa)
    private List<Map<String, String>> searchDoctors(String query) {
        List<Map<String, String>> results = new ArrayList<>();
        // Logic lọc bác sĩ theo tên hoặc chuyên khoa tương tự bệnh nhân
        return results;
    }
}