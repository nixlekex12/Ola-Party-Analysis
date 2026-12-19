package com.huawei.hms.hatool;

import android.os.Build;
import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.keystore.aes.AesGcmKS;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;

/* JADX INFO: loaded from: classes4.dex */
public class d0 {
    public static d0 c;
    public String a;
    public String b;

    public d0() {
    }

    public static d0 f() {
        if (c != null) goto L6;
        g();
    L6:
        return c;
    }

    public static synchronized void g() {
        monitor-enter(d0.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (c != null) goto L7;
        c = new d0();     // Catch: Throwable -> L9
    L7:
        monitor-exit(d0.class);
    }

    public String a() {
        if (TextUtils.isEmpty(this.a) == false) goto L6;
        this.a = c();
    L6:
        return this.a;
    }

    public final String a(String r3) {
        if (e() == false) goto L5;
        String r0 = AesGcmKS.decrypt("analytics_keystore", r3);
    L7:
        if (TextUtils.isEmpty(r0) == false) goto L16;
        y.c("hmsSdk", "deCrypt work key first");
        r0 = d.a(r3, d());
        if (TextUtils.isEmpty(r0) == false) goto L14;
        r0 = EncryptUtil.generateSecureRandomStr(16);
        c(b(r0));
        if (e() == false) goto L16;
    L12:
        c0.d();
        goto L16
    L14:
        if (e() == false) goto L16;
        c(b(r0));
    L16:
        return r0;
    L5:
        r0 = "";
        goto L7
    }

    public final String b(String r2) {
        if (e() == false) goto L7;
        return AesGcmKS.encrypt("analytics_keystore", r2);
    L7:
        return d.b(r2, d());
    }

    public void b() {
        String r0 = EncryptUtil.generateSecureRandomStr(16);
        if (c(b(r0)) == false) goto L6;
        this.a = r0;
        return;
    }

    public final String c() {
        String r0 = g0.a(b.i(), "Privacy_MY", "PrivacyData", "");
        if (TextUtils.isEmpty(r0) == false) goto L7;
        String r1 = EncryptUtil.generateSecureRandomStr(16);
        c(b(r1));
        return r1;
    L7:
        return a(r0);
    }

    public final boolean c(String r5) {
        y.c("hmsSdk", "refresh sp aes key");
        if (TextUtils.isEmpty(r5) == false) goto L6;
        y.c("hmsSdk", "refreshLocalKey(): encrypted key is empty");
        return false;
    L6:
        g0.b(b.i(), "Privacy_MY", "PrivacyData", r5);
        g0.b(b.i(), "Privacy_MY", "flashKeyTime", System.currentTimeMillis());
        return true;
    }

    public final String d() {
        if (TextUtils.isEmpty(this.b) == false) goto L6;
        this.b = new c0().a();
    L6:
        return this.b;
    }

    public final boolean e() {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        return true;
    L5:
        return false;
    }
}
