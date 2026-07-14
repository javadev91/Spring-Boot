package com.anil.anilozogluozmaraton4.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class ErrorMessage {
    int code;
    String message;
    boolean success;
    List<String> details;//validasyon hatalarını listeleyabilmek için


}
