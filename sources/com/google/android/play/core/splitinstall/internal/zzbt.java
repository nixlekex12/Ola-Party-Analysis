package com.google.android.play.core.splitinstall.internal;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbt {
    public static String zza(byte[] r1) {
        MessageDigest r0 = MessageDigest.getInstance("SHA-256");     // Catch: NoSuchAlgorithmException -> L5
        r0.update(r1);
        return Base64.encodeToString(r0.digest(), 11);
    L5:
        return "";
    }
}
