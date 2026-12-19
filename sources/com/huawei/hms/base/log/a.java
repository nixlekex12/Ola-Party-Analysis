package com.huawei.hms.base.log;

import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public int a;
    public String b;
    public b c;

    public a() {
        this.a = 4;
        this.c = new e();
    }

    public b a() {
        return this.c;
    }

    public final c a(int r4, String r5, String r6, Throwable r7) {
        c r0 = new c(8, this.b, r4, r5);
        r0.a(r6);
        r0.a(r7);
        return r0;
    }

    public void a(int r4, String r5, String r6) {
        if (a(r4) == false) goto L6;
        c r0 = a(r4, r5, r6, null);
        this.c.a(r0.c() + r0.a(), r4, r5, r6);
        return;
    }

    public void a(Context r1, int r2, String r3) {
        this.a = r2;
        this.b = r3;
        this.c.a(r1, "HMSCore");
    }

    public void a(b r1) {
        this.c = r1;
    }

    public void a(String r5, String r6) {
        c r1 = a(4, r5, r6, null);
        this.c.a(r1.c() + '\n' + r1.a(), 4, r5, r6);
    }

    public boolean a(int r2) {
        if (r2 < this.a) goto L5;
        return true;
    L5:
        return false;
    }

    public void b(int r4, String r5, String r6, Throwable r7) {
        if (a(r4) == false) goto L6;
        c r0 = a(r4, r5, r6, r7);
        String r1 = r0.c() + r0.a();
        this.c.a(r1, r4, r5, r6 + '\n' + Log.getStackTraceString(r7));
        return;
    }
}
