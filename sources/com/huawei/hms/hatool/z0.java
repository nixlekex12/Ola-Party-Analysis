package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.huawei.secure.android.common.encrypt.hash.SHA;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class z0 {
    public static z0 b;
    public Context a;

    public static class a extends a1 {
        public String a;
        public String b;

        public a(String r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.huawei.hms.hatool.a1
        public String a() {
            return com.huawei.hms.hatool.a.d(this.a, this.b);
        }

        @Override // com.huawei.hms.hatool.a1
        public String a(String r1) {
            return SHA.sha256Encrypt(r1);
        }

        @Override // com.huawei.hms.hatool.a1
        public String b() {
            return com.huawei.hms.hatool.a.g(this.a, this.b);
        }

        @Override // com.huawei.hms.hatool.a1
        public String c() {
            return com.huawei.hms.hatool.a.j(this.a, this.b);
        }

        @Override // com.huawei.hms.hatool.a1
        public int d() {
            int r1 = 0;
            if (com.huawei.hms.hatool.a.k(this.a, this.b) == false) goto L5;
            int r0 = 4;
        L6:
            int r2 = r0 | 0;
            if (com.huawei.hms.hatool.a.e(this.a, this.b) == false) goto L10;
            r1 = 2;
        L10:
            return (r2 | r1) | (com.huawei.hms.hatool.a.h(this.a, this.b) ? 1 : 0);
        L5:
            r0 = 0;
            goto L6
        }
    }

    public z0() {
    }

    public static z0 a() {
        monitor-enter(z0.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (b != null) goto L7;
        b = new z0();     // Catch: Throwable -> L10
    L7:
        z0 r1 = b;     // Catch: Throwable -> L10
        monitor-exit(z0.class);     // Catch: Throwable -> L10
        return r1;
    }

    public String a(String r2, String r3) {
        return g.a(this.a, r2, r3);
    }

    public String a(boolean r5) {
        if (r5 == true) goto L5;
        return "";
    L5:
        String r6 = b.e();
        if (TextUtils.isEmpty(r6) == false) goto L11;
        r6 = g0.a(this.a, "global_v2", "uuid", "");
        if (TextUtils.isEmpty(r6) == false) goto L10;
        r6 = UUID.randomUUID().toString().replace("-", "");
        g0.b(this.a, "global_v2", "uuid", r6);
    L10:
        b.h(r6);
    L11:
        return r6;
    }

    public void a(Context r2) {
        if (this.a != null) goto L6;
        this.a = r2;
        return;
    }

    public String b(String r2, String r3) {
        return g.b(this.a, r2, r3);
    }

    public x0 c(String r2, String r3) {
        return new a(r2, r3).a(this.a);
    }

    public String d(String r1, String r2) {
        return c1.b(r1, r2);
    }

    public Pair<String, String> e(String r2, String r3) {
        if (com.huawei.hms.hatool.a.f(r2, r3) == false) goto L14;
        String r4 = i.c().b().p();
        String r5 = i.c().b().q();
        if (TextUtils.isEmpty(r4) == false) goto L7;
    L11:
        Pair<String, String> r6 = b1.e(this.a);
        i.c().b().k((String) r6.first);
        i.c().b().l((String) r6.second);
        return r6;
    L7:
        if (TextUtils.isEmpty(r5) == true) goto L11;
        return new Pair(r4, r5);
    L14:
        return new Pair("", "");
    }

    public String f(String r1, String r2) {
        return c1.a(r1, r2);
    }
}
