package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class en extends xl implements b4.e {
    private final com.applovin.impl.sdk.network.a h;
    private final b4.e i;
    private sm.b j;
    private oj k;
    private oj l;
    protected b4.b m;

    class a implements b4.e {
        final /* synthetic */ com.applovin.impl.sdk.k a;
        final /* synthetic */ en b;

        a(en r1, com.applovin.impl.sdk.k r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.b4.e
        public void a(String r6, int r7, String r8, Object r9) {
            boolean r10 = false;
            if (r7 >= 200) goto L5;
        L8:
            boolean r1 = true;
        L10:
            if (r7 != 429) goto L12;
            boolean r2 = true;
        L14:
            if (r7 == (-1009)) goto L17;
        L18:
            boolean r3 = true;
        L21:
            if (r7 != (-900)) goto L23;
        L25:
            boolean r4 = false;
        L26:
            if (r3 == false) goto L67;
            if (r4 == false) goto L67;
            if (r1 == true) goto L32;
            if (r2 == true) goto L32;
            if (en.a(this.b).p() == false) goto L67;
        L32:
            String r5 = en.a(this.b).a();
            if (en.a(this.b).j() <= 0) goto L61;
            com.applovin.impl.sdk.t r11 = this.b.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L37;
            en r12 = this.b;
            r12.c.k(r12.b, "Unable to send request due to server failure (code " + r7 + "). " + en.a(this.b).j() + " attempts left, retrying in " + TimeUnit.MILLISECONDS.toSeconds(en.a(this.b).k()) + " seconds...");
        L37:
            int r13 = en.a(this.b).j() - 1;
            en.a(this.b).a(r13);
            boolean r14 = en.a(this.b).f().endsWith("4.0/ad");
            if (((Boolean) this.a.a(oj.F)).booleanValue() == false) goto L41;
            if (r14 == false) goto L41;
            boolean r15 = true;
        L42:
            if (r15 == true) goto L44;
            if (r13 == 0) goto L44;
        L53:
            if (((Boolean) this.a.a(oj.p3)).booleanValue() == false) goto L57;
            if (r10 == false) goto L57;
            long r16 = 0;
        L60:
            sm r17 = this.a.l0();
            en r18 = this.b;
            r17.a(r18, en.c(r18), r16);
            return;
        L57:
            if (en.a(this.b).n() == false) goto L59;
            r16 = TimeUnit.SECONDS.toMillis((long) Math.pow(2.0d, en.a(this.b).c()));
            goto L60
        L59:
            r16 = en.a(this.b).k();
        L44:
            en r19 = this.b;
            en.a(r19, en.b(r19));
            if (StringUtils.isValidString(r5) == false) goto L53;
            if (r5.length() < 4) goto L53;
            com.applovin.impl.sdk.t r20 = this.b.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L51;
            en r21 = this.b;
            r21.c.d(r21.b, "Switching to backup endpoint " + r5);
        L51:
            en.a(this.b).a(r5);
            r10 = true;
        L41:
            r15 = false;
            goto L42
        L61:
            if (r5 != null) goto L63;
        L65:
            en r22 = this.b;
            oj r0 = en.b(r22);
        L66:
            en.a(r22, r0);
            goto L67
        L63:
            if (r5.equals(en.a(this.b).f()) == false) goto L65;
            r22 = this.b;
            r0 = en.d(r22);
        L67:
            en r23 = this.b;
            r23.a(en.a(r23).f(), r7, r8, r9);
            return;
        L23:
            if (r7 == (-1000)) goto L25;
            r4 = true;
            goto L26
        L17:
            if (en.a(this.b).q() == true) goto L18;
            r3 = false;
            goto L21
        L12:
            r2 = false;
            goto L14
        L5:
            if (r7 >= 500) goto L8;
            r1 = false;
            goto L10
        }

        @Override // com.applovin.impl.b4.e
        public void a(String r3, Object r4, int r5) {
            en.a(this.b).a(0);
            this.b.a(r3, r4, r5);
        }
    }

    public en(com.applovin.impl.sdk.network.a r2, com.applovin.impl.sdk.k r3) {
        this(r2, r3, false);
    }

    public en(com.applovin.impl.sdk.network.a r2, com.applovin.impl.sdk.k r3, boolean r4) {
        super("TaskRepeatRequest", r3, r4);
        this.j = sm.b.f;
        this.k = null;
        this.l = null;
        if (r2 == null) goto L7;
        a(r2.f());
        this.h = r2;
        this.m = new b4.b();
        this.i = new a(this, r3);
        return;
    L7:
        throw new IllegalArgumentException("No request specified");
    }

    static /* synthetic */ com.applovin.impl.sdk.network.a a(en r0) {
        return r0.h;
    }

    static /* synthetic */ void a(en r0, oj r1) {
        r0.a(r1);
    }

    private void a(oj r3) {
        if (r3 == null) goto L5;
        b().h0().a(r3, r3.a());
        return;
    }

    static /* synthetic */ oj b(en r0) {
        return r0.k;
    }

    static /* synthetic */ sm.b c(en r0) {
        return r0.j;
    }

    static /* synthetic */ oj d(en r0) {
        return r0.l;
    }

    public void a(sm.b r1) {
        this.j = r1;
    }

    public abstract void a(String r1, int r2, String r3, Object r4);

    public abstract void a(String r1, Object r2, int r3);

    public void b(oj r1) {
        this.l = r1;
    }

    public void c(oj r1) {
        this.k = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        b4 r0 = b().r();
        if (b().A0() == true) goto L10;
        if (b().y0() == true) goto L10;
        com.applovin.impl.sdk.t.h("AppLovinSdk", "AppLovin SDK is disabled");
        String r1 = this.h.f();
        int r2 = -22;
    L8:
        a(r1, r2, null, null);
        return;
    L10:
        if (StringUtils.isValidString(this.h.f()) == false) goto L22;
        if (this.h.f().length() < 4) goto L22;
        if (TextUtils.isEmpty(this.h.h()) == true) goto L16;
    L20:
        r0.a(this.h, this.m, this.i);
        return;
    L16:
        if (this.h.b() == null) goto L18;
        String r3 = "POST";
    L19:
        this.h.b(r3);
        goto L20
    L18:
        r3 = "GET";
    L22:
        if (com.applovin.impl.sdk.t.a() == false) goto L24;
        this.c.b(this.b, "Task has an invalid or null request endpoint.");
    L24:
        r1 = this.h.f();
        r2 = -900;
        goto L8
    }
}
