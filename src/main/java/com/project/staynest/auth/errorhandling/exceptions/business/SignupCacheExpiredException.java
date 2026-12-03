package com.project.staynest.auth.errorhandling.exceptions.business;

import com.project.staynest.auth.errorhandling.ErrorCode;
import com.project.staynest.auth.errorhandling.exceptions.base.BaseIllegalStateException;
import org.springframework.http.HttpStatus;

public class SignupCacheExpiredException extends BaseIllegalStateException {

    public SignupCacheExpiredException(String reason, Exception exception){
        super(reason, exception);
    }
    public SignupCacheExpiredException(String reason){
        super(reason);
    }

    @Override
    public ErrorCode getErrorCode(){
        return ErrorCode.UNEXPECTED_ERROR;
    }

    @Override
    public String getClientMessage(){
        return "Signup session expired. Please signup again.";
    }

    @Override
    public HttpStatus getHttpStatus(){
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }

}
