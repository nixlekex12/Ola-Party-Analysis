package com.yy.hiyo.app.web.preload.config.download;

import com.yy.base.utils.DontProguardClass;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class BaseResponseBeanTwo<T> {
    public int code;
    public T data;
    public String msg;

    public BaseResponseBeanTwo() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <D> BaseResponseBeanTwo<D> buildSuccessResp(@NotNull D r2) {
        BaseResponseBeanTwo<D> r0 = new BaseResponseBeanTwo();
        r0.code = 1;
        r0.data = r2;
        return r0;
    }

    public boolean isSuccess() {
        if (this.code == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public String toString() {
        return "BaseResponseBean{code=" + this.code + ", message='" + this.msg + "', data=" + this.data + '}';
    }
}
