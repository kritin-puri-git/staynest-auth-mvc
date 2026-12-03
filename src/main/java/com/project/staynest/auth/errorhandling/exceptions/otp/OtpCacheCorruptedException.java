package com.project.staynest.auth.errorhandling.exceptions.otp;

import com.project.staynest.auth.errorhandling.ErrorCode;
import com.project.staynest.auth.errorhandling.exceptions.base.BaseIllegalStateException;
import org.springframework.http.HttpStatus;

public class OtpCacheCorruptedException extends BaseIllegalStateException {

    public OtpCacheCorruptedException(String reason, Exception exception){
        super(reason, exception);
    }
    public OtpCacheCorruptedException(String reason){
        super(reason);
    }

    @Override
    public ErrorCode getErrorCode(){
        return ErrorCode.UNEXPECTED_ERROR;
    }

    @Override
    public String getClientMessage(){
        return "Something went Wrong. Try sending OTP again.";
    }

    @Override
    public HttpStatus getHttpStatus(){
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }

}
