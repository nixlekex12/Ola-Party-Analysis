package com.appsflyer;

import android.security.keystore.KeyGenParameterSpec$Builder;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c {
    public static /* bridge */ /* synthetic */ KeyGenParameterSpec$Builder a(KeyGenParameterSpec$Builder r0, Date r1) {
        return r0.setCertificateNotBefore(r1);
    }
}
