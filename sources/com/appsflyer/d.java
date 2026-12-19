package com.appsflyer;

import android.security.keystore.KeyGenParameterSpec$Builder;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d {
    public static /* bridge */ /* synthetic */ KeyGenParameterSpec$Builder a(KeyGenParameterSpec$Builder r0, Date r1) {
        return r0.setCertificateNotAfter(r1);
    }
}
