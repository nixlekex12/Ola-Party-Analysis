package com.yy.socialplatformbase.data;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes10.dex */
public class LoginErrorResult {
    public int a;
    public Exception b;
    public String c;
    public String d;
    public boolean e;
    public int f;

    public LoginErrorResult() {
    }

    @NonNull
    @Keep
    public String toString() {
        return "errorCode = " + this.a + ", exception = " + this.b + ", des = " + this.c;
    }
}
