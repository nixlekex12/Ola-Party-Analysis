package com.yy.hiyo.channel.plugins.radio.cloudgame.service;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class RadioCloudGameData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "startInfo")
    @NotNull
    private b startInfo;

    @KvoFieldAnnotation(name = "streamInfo")
    @NotNull
    private c streamInfo;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b {

        @NotNull
        private final String a;
        private final long b;

        public b() {
            this(null, 0, 3, null);
        }

        public b(@NotNull String r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "gid");
            this.a = r2;
            this.b = r3;
        }

        public /* synthetic */ b(String r1, long r2, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 1) == 0) goto L6;
            r1 = "";
        L6:
            if ((r4 & 2) == 0) goto L8;
            r2 = 0;
        L8:
            this(r1, r2);
        }

        public final long a() {
            return this.b;
        }

        @NotNull
        public final String b() {
            return this.a;
        }

        public boolean equals(@Nullable Object r6) {
            if (r6 != null) goto L5;
            return false;
        L5:
            if ((r6 instanceof b) == false) goto L16;
            b r7 = (b) r6;
            if (Intrinsics.c(r7.a, this.a) == true) goto L10;
            return false;
        L10:
            if (r7.b != this.b) goto L15;
            return true;
        L15:
            return false;
        L16:
            return false;
        }

        public int hashCode() {
            return (this.a + '_' + this.b).hashCode();
        }

        @NotNull
        public String toString() {
            return "RadioCloudGameInfo(gid='" + this.a + "', anchorUid='" + this.b + "')";
        }
    }

    public static final class c {
        private final long a;
        private final long b;

        public c() {
            this(0, 0, 3, null);
        }

        public c(long r1, long r3) {
            this.a = r1;
            this.b = r3;
        }

        public /* synthetic */ c(long r3, long r5, int r7, DefaultConstructorMarker r8) {
            if ((r7 & 1) == 0) goto L6;
            r3 = 0;
        L6:
            if ((r7 & 2) == 0) goto L8;
            r5 = 0;
        L8:
            this(r3, r5);
        }

        public final long a() {
            return this.a;
        }

        public boolean equals(@Nullable Object r7) {
            if (r7 != null) goto L5;
            return false;
        L5:
            if ((r7 instanceof c) == false) goto L16;
            c r8 = (c) r7;
            if (r8.a == this.a) goto L10;
            return false;
        L10:
            if (r8.b != this.b) goto L15;
            return true;
        L15:
            return false;
        L16:
            return false;
        }

        public int hashCode() {
            return ("mixStreamUid_" + this.a + "_gameStreamUid_" + this.b).hashCode();
        }

        @NotNull
        public String toString() {
            return "RadioCloudGameStreamInfo(mixStreamUid=" + this.a + ", gameStreamUid=" + this.b + ')';
        }
    }

    static {
        Companion = new a(null);
    }

    public RadioCloudGameData() {
        this.startInfo = new b(null, 0, 3, null);
        this.streamInfo = new c(0, 0, 3, null);
    }

    @NotNull
    public final b getStartInfo() {
        return this.startInfo;
    }

    @NotNull
    public final c getStreamInfo() {
        return this.streamInfo;
    }

    public final void reset() {
        setStartInfo(new b(null, 0, 3, null));
        setStreamInfo(new c(0, 0, 3, null));
    }

    public final void setStartInfo(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("startInfo", r2);
    }

    public final void setStreamInfo(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("streamInfo", r2);
    }

    @NotNull
    public String toString() {
        return "RadioCloudGameData(startInfo=" + this.startInfo + ", streamInfo=" + this.streamInfo + ')';
    }
}
