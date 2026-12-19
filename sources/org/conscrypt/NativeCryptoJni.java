package org.conscrypt;

/* JADX INFO: loaded from: classes12.dex */
class NativeCryptoJni {
    private NativeCryptoJni() {
    }

    public static void init() {
        if ("com.google.android.gms.org.conscrypt".equals(NativeCrypto.class.getPackage().getName()) == false) goto L5;
        String r0 = "conscrypt_gmscore_jni";
    L6:
        com.yy.hiyo.aab.aop.a.d(r0);
        return;
    L5:
        r0 = "conscrypt_jni";
        goto L6
    }
}
