package com.yy.hiyo.channel.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class HatEffectData {
    private long a;
    private int b;
    private int c;
    private int d;
    private long e;

    @NotNull
    private HatState f;

    public static final enum HatState extends Enum<HatState> {
        private static final /* synthetic */ HatState[] $VALUES = null;
        public static final HatState DEFAULT = null;
        public static final HatState OBTAIN_HAT = null;
        public static final HatState SHOW_HAT = null;
        public static final HatState UPGRADE_HAT = null;
        private final int state;

        private static final /* synthetic */ HatState[] $values() {
            return new HatState[]{DEFAULT, OBTAIN_HAT, UPGRADE_HAT, SHOW_HAT};
        }

        static {
            DEFAULT = new HatState("DEFAULT", 0, 0);
            OBTAIN_HAT = new HatState("OBTAIN_HAT", 1, 1);
            UPGRADE_HAT = new HatState("UPGRADE_HAT", 2, 2);
            SHOW_HAT = new HatState("SHOW_HAT", 3, 3);
            $VALUES = $values();
        }

        private HatState(String r1, int r2, int r3) {
            super(r1, r2);
            this.state = r3;
        }

        public static HatState valueOf(String r1) {
            return (HatState) Enum.valueOf(HatState.class, r1);
        }

        public static HatState[] values() {
            return (HatState[]) $VALUES.clone();
        }

        public final int getState() {
            return this.state;
        }
    }

    public HatEffectData() {
        this.e = 1000;
        this.f = HatState.DEFAULT;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.d;
    }

    public final int c() {
        return this.c;
    }

    @NotNull
    public final HatState d() {
        return this.f;
    }

    public final long e() {
        return this.e;
    }

    public final long f() {
        return this.a;
    }

    public final void g(int r1) {
        this.b = r1;
    }

    public final void h(int r1) {
        this.d = r1;
    }

    public final void i(int r1) {
        this.c = r1;
    }

    public final void j(@NotNull HatState r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void k(long r1) {
        this.e = r1;
    }

    public final void l(long r1) {
        this.a = r1;
    }
}
