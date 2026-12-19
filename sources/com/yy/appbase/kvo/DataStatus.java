package com.yy.appbase.kvo;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public class DataStatus extends e {

    @KvoFieldAnnotation(name = "status")
    public int status;

    @Retention(RetentionPolicy.SOURCE)
    @interface Status {
    }

    public DataStatus() {
    }

    public void fail() {
        setValue("status", 2);
    }

    public boolean isSuccess() {
        if (this.status == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public void reset() {
        setValue("status", 0);
    }

    public void success() {
        setValue("status", 1);
    }
}
