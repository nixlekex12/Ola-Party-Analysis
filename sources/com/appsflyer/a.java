package com.appsflyer;

import android.security.keystore.KeyGenParameterSpec$Builder;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ KeyGenParameterSpec$Builder a(KeyGenParameterSpec$Builder r0, X500Principal r1) {
        return r0.setCertificateSubject(r1);
    }
}
