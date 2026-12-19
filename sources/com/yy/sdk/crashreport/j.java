package com.yy.sdk.crashreport;

import android.util.Log;

/* JADX INFO: loaded from: classes10.dex */
class j implements e {
    j() {
    }

    @Override // com.yy.sdk.crashreport.e
    public void a(String r1, String r2, Throwable r3) {
        Log.i(r1, r2, r3);
    }

    @Override // com.yy.sdk.crashreport.e
    public void d(String r1, String r2) {
    }

    @Override // com.yy.sdk.crashreport.e
    public void e(String r1, String r2) {
        Log.e(r1, r2);
    }

    @Override // com.yy.sdk.crashreport.e
    public void e(String r1, String r2, Throwable r3) {
        Log.e(r1, r2, r3);
    }

    @Override // com.yy.sdk.crashreport.e
    public void i(String r1, String r2) {
        Log.i(r1, r2);
    }

    @Override // com.yy.sdk.crashreport.e
    public void w(String r1, String r2) {
        Log.w(r1, r2);
    }

    @Override // com.yy.sdk.crashreport.e
    public void w(String r1, String r2, Throwable r3) {
        Log.w(r1, r2, r3);
    }
}
