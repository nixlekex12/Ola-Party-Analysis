package com.yy.mobile.http;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public abstract class RequestError extends Exception {
    public Map<String, Object> extendMsg;
    public String mNetworkLibType;
    public String mRealRequestHost;
    public final x responseData;

    public RequestError() {
        this.extendMsg = new HashMap();
        this.responseData = null;
    }

    public RequestError(x r2) {
        this.extendMsg = new HashMap();
        this.responseData = r2;
    }

    public RequestError(String r1) {
        super(r1);
        this.extendMsg = new HashMap();
        this.responseData = null;
    }

    public RequestError(String r1, Throwable r2) {
        super(r1, r2);
        this.extendMsg = new HashMap();
        this.responseData = null;
    }

    public RequestError(Throwable r1) {
        super(r1);
        this.extendMsg = new HashMap();
        this.responseData = null;
    }

    public abstract int code();

    public abstract int httpCode();

    public RequestError networkLibType(String r1) {
        this.mNetworkLibType = r1;
        return this;
    }

    public RequestError realRequestHost(String r1) {
        this.mRealRequestHost = r1;
        return this;
    }
}
