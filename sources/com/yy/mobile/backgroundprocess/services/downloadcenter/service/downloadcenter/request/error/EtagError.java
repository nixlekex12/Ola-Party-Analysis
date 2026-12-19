package com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.error;

import com.yy.mobile.http.ServerError;

/* JADX INFO: loaded from: classes10.dex */
public class EtagError extends ServerError {
    private String mDeatilMessage;

    public EtagError(String r1, int r2, int r3) {
        super(r1, r2, r3);
        this.mDeatilMessage = r1;
    }

    @Override // java.lang.Throwable
    public String toString() {
        String r0 = this.mDeatilMessage;
        if (r0 != null) goto L5;
        return "EtagError";
    L5:
        return "EtagError: " + r0;
    }
}
