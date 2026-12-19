package com.yy.hiyo.camera.album.gestures;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    @NotNull
    public static final a i = null;
    private int a;
    private int b;
    private float c;
    private float d;
    private float e;
    private float f;
    private boolean g;
    private boolean h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public i() {
        this.e = 5.0f;
        this.f = 3.0f;
        this.g = true;
    }

    public final float a() {
        return this.f;
    }

    public final float b() {
        return this.d;
    }

    public final float c() {
        return this.c;
    }

    public final boolean d() {
        if (this.g == false) goto L5;
    L8:
        return true;
    L5:
        if (this.h == true) goto L8;
        return false;
    }

    public final float e() {
        return this.e;
    }

    public final int f() {
        return this.b;
    }

    public final int g() {
        return this.a;
    }

    public final boolean h() {
        if (this.c != 0.0f) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
    L13:
        return false;
    L8:
        if (this.d != 0.0f) goto L10;
        boolean r1 = true;
    L11:
        if (r1 == true) goto L13;
        return true;
    L10:
        r1 = false;
        goto L11
    L5:
        r0 = false;
        goto L6
    }

    public final boolean i() {
        if (this.a != 0) goto L5;
    L7:
        return false;
    L5:
        if (this.b == 0) goto L7;
        return true;
    }

    public final boolean j() {
        return this.g;
    }

    public final boolean k() {
        return this.h;
    }

    public final boolean l() {
        return this.g;
    }

    public final void m(float r1, float r2) {
        this.c = r1;
        this.d = r2;
    }

    public final void n(int r1, int r2) {
        this.a = r1;
        this.b = r2;
    }

    public final void o(boolean r1) {
        this.g = r1;
    }
}
