package com.yy.pushsvc.util;

/* JADX INFO: loaded from: classes10.dex */
public class TokenUploadState {
    boolean isUploaded;
    String token;

    public TokenUploadState(String r1, boolean r2) {
        this.token = r1;
        this.isUploaded = r2;
    }

    public boolean getIsUploaded() {
        return this.isUploaded;
    }

    public String getToken() {
        return this.token;
    }
}
