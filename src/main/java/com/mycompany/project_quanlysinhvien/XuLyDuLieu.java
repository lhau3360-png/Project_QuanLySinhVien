/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project_quanlysinhvien;

/**
 *
 * @author LENOVO
 */
import com.google.gson.Gson;
import com.google.gson.GsonBuilder; 
import com.google.gson.reflect.TypeToken; 
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializer;
import java.io.*;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class XuLyDuLieu{
    
    // Khởi tạo Gson và đăng ký cả hai Type Adapter
    private final Gson gson = new GsonBuilder()
                                .setPrettyPrinting() 
                                // Đăng ký Adapter cho LocalDate (Ngày)
                                .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                                // Đăng ký Adapter cho LocalDateTime (Ngày và Giờ)
                                .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter()) 
                                .create(); 

    // -------------------------------------------------------------------
    // 1. PHƯƠNG THỨC LƯU DỮ LIỆU (Serialization)
    // -------------------------------------------------------------------


    public boolean luuDuLieu(List<?> danhSach, String tenFile) {
        String fileName = tenFile + ".json";
        try (Writer writer = new FileWriter(fileName)) {
            gson.toJson(danhSach, writer);
            return true;
        } catch (IOException e) {
            System.err.println("Loi ghi file " + fileName + ": " + e.getMessage());
            return false;
        }
    }

    // -------------------------------------------------------------------
    // 2. PHƯƠNG THỨC ĐỌC DỮ LIỆU (Deserialization)
    // -------------------------------------------------------------------


    public List<?> docDuLieu(String tenFile, Class<?> kieuDuLieu) {
        String fileName = tenFile + ".json";
        File file = new File(fileName);

        // KIỂM TRA: Xử lý file rỗng hoặc không tồn tại (Giải quyết lỗi EOFException)
        if (!file.exists() || file.length() == 0) { 
            return new ArrayList<>(); 
        }
        
        try (Reader reader = new FileReader(file)) {
            Type listType = TypeToken.getParameterized(List.class, kieuDuLieu).getType();
            List<?> danhSach = gson.fromJson(reader, listType);
            
            return danhSach != null ? danhSach : new ArrayList<>();

        } catch (IOException e) {
            System.err.println("Loi doc/khoi phuc file " + fileName + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    // -------------------------------------------------------------------
    // 3. CUSTOM TYPE ADAPTERS
    // -------------------------------------------------------------------
    
    /**
     * Adapter cho LocalDate (Ngày sinh, Ngày cấp)
     */
    private static class LocalDateAdapter implements JsonSerializer<LocalDate>, JsonDeserializer<LocalDate> {
        // Định dạng ngày chuẩn ISO: YYYY-MM-DD
        private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        @Override
        public com.google.gson.JsonElement serialize(LocalDate date, java.lang.reflect.Type typeOfSrc, com.google.gson.JsonSerializationContext context) {
            return new com.google.gson.JsonPrimitive(date.format(FORMATTER));
        }

        @Override
        public LocalDate deserialize(com.google.gson.JsonElement json, java.lang.reflect.Type typeOfT, com.google.gson.JsonDeserializationContext context) throws com.google.gson.JsonParseException {
            return LocalDate.parse(json.getAsString(), FORMATTER);
        }
    }

    /**
     * Adapter cho LocalDateTime (Thời gian giao dịch)
     */
    private static class LocalDateTimeAdapter implements JsonSerializer<LocalDateTime>, JsonDeserializer<LocalDateTime> {
        // Định dạng ngày giờ chuẩn ISO
        private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

        @Override
        public com.google.gson.JsonElement serialize(LocalDateTime dateTime, java.lang.reflect.Type typeOfSrc, com.google.gson.JsonSerializationContext context) {
            return new com.google.gson.JsonPrimitive(dateTime.format(FORMATTER));
        }

        @Override
        public LocalDateTime deserialize(com.google.gson.JsonElement json, java.lang.reflect.Type typeOfT, com.google.gson.JsonDeserializationContext context) throws com.google.gson.JsonParseException {
            return LocalDateTime.parse(json.getAsString(), FORMATTER);
        }
    }
}