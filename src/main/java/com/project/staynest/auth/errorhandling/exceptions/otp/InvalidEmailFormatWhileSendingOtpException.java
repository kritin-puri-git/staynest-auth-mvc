package com.project.staynest.auth.errorhandling.exceptions.otp;

import com.project.staynest.auth.errorhandling.ErrorCode;
import com.project.staynest.auth.errorhandling.exceptions.base.BaseIllegalStateException;
import org.springframework.http.HttpStatus;

public class InvalidEmailFormatWhileSendingOtpException extends BaseIllegalStateException {

    public InvalidEmailFormatWhileSendingOtpException(String reason, Exception exception){
        super(reason, exception);
    }
    public InvalidEmailFormatWhileSendingOtpException(String reason){
        super(reason);
    }

    @Override
    public ErrorCode getErrorCode(){
        return ErrorCode.UNEXPECTED_ERROR;
    }

    @Override
    public String getClientMessage(){
        return "Invalid email format. Try entering valid email.";
    }

    @Override
    public HttpStatus getHttpStatus(){
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }

}
