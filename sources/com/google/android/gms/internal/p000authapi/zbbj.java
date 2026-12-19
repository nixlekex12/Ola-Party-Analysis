package com.google.android.gms.internal.p000authapi;

import android.util.Base64;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes3.dex */
public final class zbbj {
    private static final SecureRandom zba = null;

    static {
        zba = new SecureRandom();
    }

    public static String zba() {
        byte[] r0 = new byte[16];
        zba.nextBytes(r0);
        return Base64.encodeToString(r0, 11);
    }
}
