package com.yy.hiyo.camera.album.gestures;

import android.view.MotionEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    @NotNull
    public static final a i = null;

    @NotNull
    private final b a;
    private float b;
    private float c;
    private float d;
    private boolean e;
    private boolean f;
    private float g;
    private float h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a(@NotNull g r1);

        boolean b(@NotNull g r1);

        boolean c(@NotNull g r1);
    }

    static {
        i = new a(null);
    }

    public g(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a = r2;
    }

    private final void a() {
        if (this.e == true) goto L5;
        return;
    L5:
        this.e = false;
        if (this.f == false) goto L9;
        this.a.a(this);
        this.f = false;
        return;
    }

    private final float b(MotionEvent r6) {
        return (float) Math.toDegrees(Math.atan2(r6.getY(1) - r6.getY(0), r6.getX(1) - r6.getX(0)));
    }

    private final boolean g() {
        if (this.e == true) goto L5;
    L9:
        return false;
    L5:
        if (this.f == false) goto L9;
        if (this.a.c(this) == false) goto L9;
        return true;
    }

    private final void h() {
        if (this.e == false) goto L5;
        return;
    L5:
        if (Math.abs(this.b - this.c) < 5.0f) goto L10;
        this.e = true;
        this.f = this.a.b(this);
        return;
    }

    public final float c() {
        return this.g;
    }

    public final float d() {
        return this.h;
    }

    public final float e() {
        return this.c - this.d;
    }

    public final boolean f(@NotNull MotionEvent r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        int r0 = r5.getActionMasked();
        if (r0 == 0) goto L33;
        if (r0 == 1) goto L33;
        if (r0 == 2) goto L21;
        if (r0 == 3) goto L33;
        if (r0 == 5) goto L18;
        if (r0 == 6) goto L15;
    L34:
        return true;
    L15:
        if (r5.getPointerCount() != 2) goto L34;
    L18:
        if (r5.getPointerCount() != 2) goto L34;
        float r6 = b(r5);
        this.c = r6;
        this.d = r6;
        this.b = r6;
        goto L34
    L21:
        if (r5.getPointerCount() < 2) goto L34;
        if (this.e == true) goto L25;
    L26:
        this.c = b(r5);
        boolean r2 = false;
        this.g = (r5.getX(1) + r5.getX(0)) * 0.5f;
        this.h = (r5.getY(1) + r5.getY(0)) * 0.5f;
        boolean r7 = this.e;
        h();
        if (r7 == true) goto L29;
    L30:
        r2 = true;
    L31:
        if (r2 == false) goto L34;
        this.d = this.c;
        goto L34
    L29:
        if (g() == false) goto L31;
    L25:
        if (this.f == false) goto L34;
    L33:
        a();
        goto L34
    }
}
