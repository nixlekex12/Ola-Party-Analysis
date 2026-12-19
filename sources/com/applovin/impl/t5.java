package com.applovin.impl;

import android.content.Context;
import android.net.Uri;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class t5 implements g5 {
    private final Context a;
    private final List b;
    private final g5 c;
    private g5 d;
    private g5 e;
    private g5 f;
    private g5 g;
    private g5 h;
    private g5 i;
    private g5 j;
    private g5 k;

    public static final class a implements g5.a {
        private final Context a;
        private final g5.a b;
        private yo c;

        public a(Context r2) {
            this(r2, new b6.b());
        }

        public a(Context r1, g5.a r2) {
            this.a = r1.getApplicationContext();
            this.b = r2;
        }

        @Override // com.applovin.impl.g5.a
        public /* bridge */ /* synthetic */ g5 a() {
            return b();
        }

        public t5 b() {
            t5 r0 = new t5(this.a, this.b.a());
            yo r1 = this.c;
            if (r1 == null) goto L5;
            r0.a(r1);
        L5:
            return r0;
        }
    }

    public t5(Context r1, g5 r2) {
        this.a = r1.getApplicationContext();
        this.c = (g5) a1.a(r2);
        this.b = new ArrayList();
    }

    private void a(g5 r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.b.size()) goto L6;
        r3.a((yo) this.b.get(r0));
        r0 = r0 + 1;
        goto L4
    }

    private void a(g5 r1, yo r2) {
        if (r1 == null) goto L5;
        r1.a(r2);
        return;
    }

    private g5 g() {
        if (this.e != null) goto L6;
        b1 r0 = new b1(this.a);
        this.e = r0;
        a(r0);
    L6:
        return this.e;
    }

    private g5 h() {
        if (this.f != null) goto L6;
        q4 r0 = new q4(this.a);
        this.f = r0;
        a(r0);
    L6:
        return this.f;
    }

    private g5 i() {
        if (this.i != null) goto L6;
        f5 r0 = new f5();
        this.i = r0;
        a(r0);
    L6:
        return this.i;
    }

    private g5 j() {
        if (this.d != null) goto L6;
        n8 r0 = new n8();
        this.d = r0;
        a(r0);
    L6:
        return this.d;
    }

    private g5 k() {
        if (this.j != null) goto L6;
        hi r0 = new hi(this.a);
        this.j = r0;
        a(r0);
    L6:
        return this.j;
    }

    private g5 l() {
        if (this.g != null) goto L14;
        g5 r0 = (g5) Class.forName("com.applovin.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L6 ClassNotFoundException -> L9
        this.g = r0;     // Catch: Exception -> L6 ClassNotFoundException -> L9
        a(r0);     // Catch: Exception -> L6 ClassNotFoundException -> L9
    L11:
        if (this.g != null) goto L14;
        this.g = this.c;
    L9:
        kc.d("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
    L6:
        e = move-exception;
        throw new RuntimeException("Error instantiating RTMP extension", e);
    L14:
        return this.g;
    }

    private g5 m() {
        if (this.h != null) goto L6;
        op r0 = new op();
        this.h = r0;
        a(r0);
    L6:
        return this.h;
    }

    @Override // com.applovin.impl.e5
    public int a(byte[] r2, int r3, int r4) {
        return ((g5) a1.a(this.k)).a(r2, r3, r4);
    }

    @Override // com.applovin.impl.g5
    public long a(j5 r3) {
        if (this.k != null) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        String r1 = r3.a.getScheme();
        if (yp.a(r3.a) == false) goto L15;
        String r2 = r3.a.getPath();
        if (r2 != null) goto L11;
    L13:
        g5 r4 = j();
    L17:
        this.k = r4;
        return this.k.a(r3);
    L11:
        if (r2.startsWith("/android_asset/") == false) goto L13;
    L16:
        r4 = g();
        goto L17
    L15:
        if ("asset".equals(r1) == true) goto L16;
        if (RemoteMessageConst.Notification.CONTENT.equals(r1) == false) goto L22;
        r4 = h();
        goto L17
    L22:
        if ("rtmp".equals(r1) == false) goto L25;
        r4 = l();
        goto L17
    L25:
        if ("udp".equals(r1) == false) goto L28;
        r4 = m();
        goto L17
    L28:
        if (RemoteMessageConst.DATA.equals(r1) == false) goto L31;
        r4 = i();
        goto L17
    L31:
        if ("rawresource".equals(r1) == false) goto L33;
    L36:
        r4 = k();
        goto L17
    L33:
        if ("android.resource".equals(r1) == true) goto L36;
        r4 = this.c;
        goto L17
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.applovin.impl.g5
    public void a(yo r2) {
        a1.a(r2);
        this.c.a(r2);
        this.b.add(r2);
        a(this.d, r2);
        a(this.e, r2);
        a(this.f, r2);
        a(this.g, r2);
        a(this.h, r2);
        a(this.i, r2);
        a(this.j, r2);
    }

    @Override // com.applovin.impl.g5
    public Uri c() {
        g5 r0 = this.k;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.c();
    }

    @Override // com.applovin.impl.g5
    public void close() {
        g5 r0 = this.k;
        if (r0 != null) goto L11;
        return;
    L11:
        r0.close();     // Catch: Throwable -> L7
        this.k = null;
        return;
    L7:
        th = move-exception;
        this.k = null;
        throw th;
    }

    @Override // com.applovin.impl.g5
    public Map e() {
        g5 r0 = this.k;
        if (r0 != null) goto L6;
        return Collections.emptyMap();
    L6:
        return r0.e();
    }
}
