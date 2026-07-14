package com.anil.anilozogluozmaraton4.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
@Getter
public enum ErrorType {
    INTERNAL_SERVER_ERROR(500,"SUNUCUDA BEKLENMEYEN HATA.",HttpStatus.INTERNAL_SERVER_ERROR),
    VALIDATION_ERROR(400,"Girilen parametreler hatalıdır. Kontrol ediniz.",HttpStatus.BAD_REQUEST),
    JSON_CONVERT_ERROR(300,"Girilen parametreler hatalıdır. Json Dönüşüm Hatası.",HttpStatus.BAD_REQUEST),
    BAD_REQUEST_ERROR(4000, "Parametre hatası", HttpStatus.BAD_REQUEST),
    PASSWORD_MISMATCH_ERROR(4001, "Passwordler uyuşmuyor.", HttpStatus.BAD_REQUEST),
    DUPLICATE_KEY(3000,"Benzersiz alan hatası.", HttpStatus.BAD_REQUEST),
    DATA_INTEGRITY_ERROR(3001,"Veri bütünlüğü hatası", HttpStatus.BAD_REQUEST),

    ResourceNotFoundException(4201, "Resource bulunamadı", HttpStatus.NOT_FOUND),
    ODA_MUSAIT_DEGIL(4202, "Oda belirtilen tarih aralığında müsait değil", HttpStatus.BAD_REQUEST),
    GECERSIZ_TARIH_ARALIGI(4203, "Geçersiz tarih aralığı. Başlangıç tarihi bitiş tarihinden önce olmalıdır",
            HttpStatus.BAD_REQUEST),

    ODA_NOT_FOUND(4101, "Oda bulunamadı", HttpStatus.NOT_FOUND),
    ODA_ALREADY_EXISTS(4102, "Bu oda numarası ile kayıtlı oda zaten mevcut", HttpStatus.BAD_REQUEST);
    int code;
    String message;
    HttpStatus httpStatus;
//https://developers.hepsiburada.com/hepsiburada/reference/katalog-onemli-bilgiler
}
