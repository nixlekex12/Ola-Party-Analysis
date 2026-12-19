package com.huawei.hms.hatool;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class i0 implements n0 {
    public byte[] a;
    public String b;
    public String c;
    public String d;
    public String e;
    public List<q> f;

    public i0(byte[] r1, String r2, String r3, String r4, String r5, List<q> r6) {
        this.a = (byte[]) r1.clone();
        this.b = r2;
        this.c = r3;
        this.e = r4;
        this.d = r5;
        this.f = r6;
    }

    public final b0 a(Map<String, String> r3) {
        return a0.a(this.b, this.a, r3);
    }

    public final Map<String, String> a() {
        return d1.b(this.c, this.e, this.d);
    }

    public final void b() {
        l0 r0 = new l0(this.f, this.c, this.d, this.e);
        o0.c().a(r0);
    }

    @Override // java.lang.Runnable
    public void run() {
        y.c("hmsSdk", "send data running");
        int r1 = a(a()).b();
        if (r1 == 200) goto L5;
        b();
        return;
    L5:
        y.b("hmsSdk", "events PostRequest sendevent TYPE : %s, TAG : %s, resultCode: %d ,reqID:" + this.d, new Object[]{this.e, this.c, Integer.valueOf(r1)});
    }
}
