package com.yy.hiyo.channel.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ihago.room.api.calculator.EPlayType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    @NotNull
    public static final a o = null;
    private long a;
    private long b;
    private long c;
    private long d;
    private long e;
    private boolean f;
    private boolean g;
    private boolean h;
    private int i;
    private boolean j;
    private boolean k;
    private long l;
    private boolean m;

    @Nullable
    private HatEffectData n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final long a(int r1, boolean r2) {
            if (r2 == true) goto L6;
            return 1;
        L6:
            if (r1 != EPlayType.PlayTypeSendUsers.getValue()) goto L10;
            return 4;
        L10:
            if (r1 != EPlayType.PlayTypeSpinAge.getValue()) goto L13;
            return 8;
        L13:
            return 2;
        }
    }

    static {
        o = new a(null);
    }

    public g() {
        this.c = 1;
    }

    public g(long r1, long r3, long r5, long r7, int r9, boolean r10, long r11, long r13) {
        this();
        this.b = r1;
        this.d = r3;
        this.e = r5;
        this.a = r7;
        if (r5 <= 0) goto L5;
        boolean r2 = true;
    L6:
        this.g = r2;
        this.i = r9;
        this.j = r10;
        this.l = r11;
        return;
    L5:
        r2 = false;
        goto L6
    }

    public final long a() {
        return this.d;
    }

    public final long b() {
        return this.c;
    }

    @Nullable
    public final HatEffectData c() {
        return this.n;
    }

    public final int d() {
        return this.i;
    }

    public final long e() {
        return this.b;
    }

    public final long f() {
        return this.l;
    }

    public final boolean g() {
        return this.g;
    }

    public final boolean h() {
        return this.f;
    }

    public final boolean i() {
        return this.m;
    }

    public final boolean j() {
        return this.k;
    }

    public final boolean k() {
        return this.h;
    }

    public final boolean l() {
        return this.j;
    }

    public final void m() {
        this.a = 0;
        this.b = 0;
        this.c = 1;
        this.d = 0;
        this.e = 0;
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = 0;
        this.j = false;
    }

    public final void n(long r1) {
        this.d = r1;
    }

    public final void o(boolean r1) {
        this.f = r1;
    }

    public final void p(boolean r1) {
        this.m = r1;
    }

    public final void q(boolean r1) {
        this.k = r1;
    }

    public final void r(long r1) {
        this.c = r1;
    }

    public final void s(@Nullable HatEffectData r1) {
        this.n = r1;
    }

    public final void t(boolean r1) {
        this.h = r1;
    }

    public final void u(boolean r1) {
        this.j = r1;
    }
}
