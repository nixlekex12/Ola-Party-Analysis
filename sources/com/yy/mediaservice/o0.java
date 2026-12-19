package com.yy.mediaservice;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.voice.base.mediav1.bean.From;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class o0 {

    @NotNull
    private final String a;

    @NotNull
    private String b;

    @NotNull
    private PlaybackQuality c;

    @NotNull
    private String d;
    private boolean e;
    private boolean f;
    private int g;

    @NotNull
    private From h;

    public static final class a {

        @NotNull
        private final String a;

        @NotNull
        private final o0 b;

        public a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            this.a = r3;
            this.b = new o0(r3, null);
        }

        @NotNull
        public final o0 a() {
            return this.b;
        }

        @NotNull
        public final a b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "codecType");
            o0.a(this.b, r2);
            return this;
        }

        @NotNull
        public final a c(@NotNull From r2) {
            Intrinsics.checkNotNullParameter(r2, UserInfoKS.kvo_scene);
            o0.b(this.b, r2);
            return this;
        }

        @NotNull
        public final a d(int r2) {
            o0.c(this.b, r2);
            return this;
        }

        @NotNull
        public final a e(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "stream");
            o0.d(this.b, r2);
            return this;
        }

        @NotNull
        public final a f(boolean r2) {
            o0.e(this.b, r2);
            return this;
        }
    }

    private o0(String r1) {
        this.a = r1;
        this.b = "";
        this.c = PlaybackQuality.SD;
        this.d = "unknown";
        this.f = true;
        this.h = From.NORMAL;
    }

    public /* synthetic */ o0(String r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static final /* synthetic */ void a(o0 r0, String r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void b(o0 r0, From r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void c(o0 r0, int r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void d(o0 r0, String r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void e(o0 r0, boolean r1) {
        r0.e = r1;
    }

    @NotNull
    public final String f() {
        return this.a;
    }

    @NotNull
    public final String g() {
        return this.d;
    }

    public final boolean h() {
        return this.f;
    }

    @NotNull
    public final PlaybackQuality i() {
        return this.c;
    }

    @NotNull
    public final From j() {
        return this.h;
    }

    public final int k() {
        return this.g;
    }

    @NotNull
    public final String l() {
        return this.b;
    }

    public final boolean m() {
        return this.e;
    }

    @NotNull
    public String toString() {
        return "PreviewOptions(cid='" + this.a + "', stream='" + this.b + "', quality=" + this.c + ", useTextureView=" + this.e + ", muted=" + this.f + ", sceneId=" + this.g + ", scene=" + this.h + ')';
    }
}
