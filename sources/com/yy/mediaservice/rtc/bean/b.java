package com.yy.mediaservice.rtc.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    @NotNull
    private final String a;

    @NotNull
    private PreviewQuality b;

    @NotNull
    private PreviewMode c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private int h;
    private boolean i;

    public static final class a {

        @NotNull
        private final String a;

        @NotNull
        private final b b;

        public a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            this.a = r3;
            this.b = new b(r3, null);
        }

        @NotNull
        public final b a() {
            return this.b;
        }

        @NotNull
        public final a b(boolean r2) {
            b.a(this.b, r2);
            return this;
        }

        @NotNull
        public final a c(int r2) {
            b.b(this.b, r2);
            return this;
        }

        @NotNull
        public final a d(boolean r2) {
            b.c(this.b, r2);
            return this;
        }

        @NotNull
        public final a e(@NotNull PreviewMode r2) {
            Intrinsics.checkNotNullParameter(r2, "mode");
            b.d(this.b, r2);
            return this;
        }

        @NotNull
        public final a f(boolean r2) {
            b.e(this.b, r2);
            return this;
        }

        @NotNull
        public final a g(@NotNull PreviewQuality r2) {
            Intrinsics.checkNotNullParameter(r2, "quality");
            b.f(this.b, r2);
            return this;
        }

        @NotNull
        public final a h(boolean r2) {
            b.g(this.b, r2);
            return this;
        }

        @NotNull
        public final a i(boolean r2) {
            b.h(this.b, r2);
            return this;
        }
    }

    private b(String r1) {
        this.a = r1;
        this.b = PreviewQuality.HIGH;
        this.c = PreviewMode.NORMAL;
        this.d = true;
    }

    public /* synthetic */ b(String r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static final /* synthetic */ void a(b r0, boolean r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void b(b r0, int r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void c(b r0, boolean r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void d(b r0, PreviewMode r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void e(b r0, boolean r1) {
        r0.e = r1;
    }

    public static final /* synthetic */ void f(b r0, PreviewQuality r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void g(b r0, boolean r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void h(b r0, boolean r1) {
        r0.d = r1;
    }

    public final boolean i() {
        return this.f;
    }

    public final int j() {
        return this.h;
    }

    public final boolean k() {
        return this.i;
    }

    @NotNull
    public final PreviewMode l() {
        return this.c;
    }

    public final boolean m() {
        return this.e;
    }

    @NotNull
    public final PreviewQuality n() {
        return this.b;
    }

    @NotNull
    public final String o() {
        return this.a;
    }

    public final boolean p() {
        return this.g;
    }

    public final boolean q() {
        return this.d;
    }

    @NotNull
    public String toString() {
        return "VideoPreviewOptions(roomId='" + this.a + "', quality=" + this.b + ", mode=" + this.c + ", useFrontCam=" + this.d + ", publish=" + this.e + ", cdnEnable=" + this.f + ", surfaceOnTop=" + this.g + ", from=" + this.h + ", mediaOverlay=" + this.i + ')';
    }
}
