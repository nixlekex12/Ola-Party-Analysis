package com.yy.grace;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
class HttpCodeException extends IOException {
    int code;

    public HttpCodeException(int r1, String r2) {
        super(r2);
        this.code = r1;
    }
}
