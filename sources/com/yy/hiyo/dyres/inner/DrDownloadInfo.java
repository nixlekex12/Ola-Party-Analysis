package com.yy.hiyo.dyres.inner;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class DrDownloadInfo {

    @NotNull
    private final d a;

    @NotNull
    private final String b;

    @NotNull
    private volatile State c;

    @Nullable
    private Boolean d;

    public static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State COMPLETE = null;
        public static final State DOWNLOADING = null;
        public static final State FAIL = null;
        public static final State NONE = null;
        public static final State TIMEOUT = null;

        private static final /* synthetic */ State[] $values() {
            return new State[]{NONE, DOWNLOADING, COMPLETE, FAIL, TIMEOUT};
        }

        static {
            NONE = new State("NONE", 0);
            DOWNLOADING = new State("DOWNLOADING", 1);
            COMPLETE = new State("COMPLETE", 2);
            FAIL = new State("FAIL", 3);
            TIMEOUT = new State("TIMEOUT", 4);
            $VALUES = $values();
        }

        private State(String r1, int r2) {
            super(r1, r2);
        }

        public static State valueOf(String r1) {
            return (State) Enum.valueOf(State.class, r1);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    public DrDownloadInfo(@NotNull d r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "dr");
        Intrinsics.checkNotNullParameter(r3, "filePath");
        this.a = r2;
        this.b = r3;
        this.c = State.NONE;
    }

    @NotNull
    public final d a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    public final boolean c() {
        return Intrinsics.c(this.d, Boolean.TRUE);
    }

    public final boolean d() {
        if (this.c != State.COMPLETE) goto L5;
    L7:
        return false;
    L5:
        if (this.c == State.DOWNLOADING) goto L7;
        return true;
    }

    public final void e(@Nullable Boolean r1) {
        this.d = r1;
    }

    public final void f(@NotNull State r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }
}
