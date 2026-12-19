package com.yy.appbase.push;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class t {
    private long a;

    @Nullable
    private String b;

    @Nullable
    private String c;

    @Nullable
    private String d;

    @Nullable
    private String e;

    @Nullable
    private String f;

    @Nullable
    private String g;
    private long h;

    @Nullable
    private String i;
    private int j;

    @Nullable
    private Boolean k;

    @Nullable
    private Boolean l;

    public t() {
    }

    @NotNull
    public final PushNotificationData a() {
        long r1 = this.a;
        String r0 = this.b;
        if (r0 != null) goto L5;
        r0 = "256";
    L5:
        PushNotificationData r6 = new PushNotificationData(r1, r0, this.c, this.d);
        String r2 = this.e;
        boolean r3 = false;
        boolean r4 = true;
        if (r2 != null) goto L8;
    L11:
        boolean r5 = true;
    L12:
        if (r5 == true) goto L14;
        r6.a0(this.e);
    L14:
        String r7 = this.f;
        if (r7 != null) goto L17;
    L20:
        boolean r8 = true;
    L21:
        if (r8 == true) goto L23;
        r6.S(this.f);
    L23:
        String r9 = this.g;
        if (r9 != null) goto L26;
    L29:
        boolean r10 = true;
    L30:
        if (r10 == true) goto L32;
        r6.P(this.g);
    L32:
        long r11 = this.h;
        if (r11 <= 0) goto L35;
        r6.h0(r11);
    L35:
        String r12 = this.i;
        if (r12 != null) goto L38;
    L41:
        boolean r13 = true;
    L42:
        if (r13 == true) goto L47;
        String r14 = this.i;
        if (r14 != null) goto L46;
        r14 = "";
    L46:
        r6.e0(r14);
    L47:
        int r15 = this.j;
        if (r15 <= 0) goto L50;
        r6.g0(r15);
    L50:
        Boolean r16 = this.k;
        if (r16 == null) goto L55;
        if (r16 == null) goto L54;
        r4 = r16.booleanValue();
    L54:
        r6.T(r4);
    L55:
        Boolean r17 = this.l;
        if (r17 == null) goto L60;
        if (r17 == null) goto L59;
        r3 = r17.booleanValue();
    L59:
        r6.X(r3);
    L60:
        return r6;
    L38:
        if (r12.length() == 0) goto L41;
        r13 = false;
        goto L42
    L26:
        if (r9.length() == 0) goto L29;
        r10 = false;
        goto L30
    L17:
        if (r7.length() == 0) goto L20;
        r8 = false;
        goto L21
    L8:
        if (r2.length() == 0) goto L11;
        r5 = false;
        goto L12
    }

    public final void b(@Nullable String r1) {
        this.g = r1;
    }

    public final void c(@Nullable String r1) {
        this.f = r1;
    }

    public final void d(@Nullable Boolean r1) {
        this.k = r1;
    }

    public final void e(@Nullable String r1) {
        this.b = r1;
    }

    public final void f(@Nullable String r1) {
        this.i = r1;
    }

    public final void g(@Nullable Boolean r1) {
        this.l = r1;
    }

    public final void h(@Nullable String r1) {
        this.d = r1;
    }

    public final void i(long r1) {
        this.a = r1;
    }

    public final void j(@Nullable String r1) {
        this.c = r1;
    }

    public final void k(int r1) {
        this.j = r1;
    }

    public final void l(@Nullable String r1) {
        this.e = r1;
    }

    public final void m(long r1) {
        this.h = r1;
    }
}
