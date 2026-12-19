package com.google.firebase;

import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class FirebaseError {
    private int errorCode;

    public FirebaseError(int r1) {
        this.errorCode = r1;
    }

    public int getErrorCode() {
        return this.errorCode;
    }
}
