package com.huawei.hms.hatool;

import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;

/* JADX INFO: loaded from: classes4.dex */
public class x {
    public static x b;
    public a a;

    public class a {
        public String a;
        public String b;
        public long c;
        public final /* synthetic */ x d;

        public a(x r3) {
            this.d = r3;
            this.c = 0;
        }

        public void a(long r2) {
            x.a(this.d).c = r2;
        }

        public void a(String r2) {
            x.a(this.d).b = r2;
        }

        public void b(String r2) {
            x.a(this.d).a = r2;
        }
    }

    static {
        b = new x();
    }

    public x() {
        this.a = new a(this);
    }

    public static /* synthetic */ a a(x r0) {
        return r0.a;
    }

    public static x d() {
        return b;
    }

    public String a() {
        return this.a.b;
    }

    public void a(String r8, String r9) {
        long r0 = b();
        String r10 = r0.b(r8, r9);
        if (r10 != null) goto L5;
    L15:
        y.e("WorkKeyHandler", "get rsa pubkey config error");
        return;
    L5:
        if (r10.isEmpty() == true) goto L15;
        if (r0 != 0) goto L12;
        r0 = System.currentTimeMillis();
    L10:
        String r11 = EncryptUtil.generateSecureRandomStr(16);
        String r12 = e.a(r10, r11);
        this.a.a(r0);
        this.a.b(r11);
        this.a.a(r12);
        return;
    L12:
        if ((System.currentTimeMillis() - r0) > 43200000) goto L10;
    }

    public long b() {
        return this.a.c;
    }

    public String c() {
        return this.a.a;
    }
}
