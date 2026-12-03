package com.project.staynest.auth.errorhandling.exceptions.business;

import com.project.staynest.auth.errorhandling.ErrorCode;
import com.project.staynest.auth.errorhandling.exceptions.base.BaseIllegalStateException;
import org.springframework.http.HttpStatus;

public class RateLimitExceededException extends BaseIllegalStateException {

    public RateLimitExceededException(String reason, Exception exception){
        super(reason, exception);
    }
    public RateLimitExceededException(String reason){
        super(reason);
    }

    @Override
    public ErrorCode getErrorCode(){
        return ErrorCode.TOO_MANY_ATTEMPTS;
    }

    @Override
    public String getClientMessage(){
        return "Too many attempts detected. Please try again after a while.";
    }

    @Override
    public HttpStatus getHttpStatus(){
        return HttpStatus.TOO_MANY_REQUESTS;
    }

}
