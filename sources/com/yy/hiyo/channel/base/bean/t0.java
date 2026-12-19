package com.yy.hiyo.channel.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class t0 {
    private int a;

    @NotNull
    private String b;

    @Nullable
    private a c;

    public static final class a {
        private int a;
        private int b;
        private int c;
        private int d;

        public a() {
        }

        public final void a(int r1) {
            this.b = r1;
        }

        public final void b(int r1) {
            this.a = r1;
        }

        public final void c(int r1) {
            this.c = r1;
        }

        public final void d(int r1) {
            this.d = r1;
        }

        @NotNull
        public String toString() {
            return "MediaInfo(fps=" + this.a + ", bitrate=" + this.b + ", videoHeight=" + this.c + ", videoWidth=" + this.d + ')';
        }
    }

    public t0() {
        this.b = "";
    }

    public final int a() {
        return this.a;
    }

    public final void b(int r1) {
        this.a = r1;
    }

    public final void c(@Nullable a r1) {
        this.c = r1;
    }

    public final void d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    @NotNull
    public String toString() {
        return "LiveCodeRate(codeRate=" + this.a + ", streamId='" + this.b + "', mediaInfo=" + this.c + ')';
    }
}
