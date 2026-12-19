package com.appsflyer;

import android.security.keystore.KeyGenParameterSpec$Builder;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b {
    public static /* bridge */ /* synthetic */ KeyGenParameterSpec$Builder a(KeyGenParameterSpec$Builder r0, BigInteger r1) {
        return r0.setCertificateSerialNumber(r1);
    }
}
