package com.yy.appbase.media;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class GameMediaExtInfo {

    @NotNull
    public static final a Companion = null;
    private int rand;
    private int state;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a(boolean r1, boolean r2) {
            if (r2 == true) goto L4;
            return r1 ? 1 : 0;
        L4:
            return (r1 ? 1 : 0) | 2;
        }
    }

    static {
        Companion = new a(null);
    }

    public GameMediaExtInfo(int r1, int r2) {
        this.rand = r1;
        this.state = r2;
    }

    public /* synthetic */ GameMediaExtInfo(int r1, int r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = 0;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ GameMediaExtInfo copy$default(GameMediaExtInfo r0, int r1, int r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.rand;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.state;
    L9:
        return r0.copy(r1, r2);
    }

    public final int bgm() {
        if ((this.state & 2) <= 0) goto L5;
        return 1;
    L5:
        return 0;
    }

    public final int component1() {
        return this.rand;
    }

    public final int component2() {
        return this.state;
    }

    @NotNull
    public final GameMediaExtInfo copy(int r2, int r3) {
        return new GameMediaExtInfo(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameMediaExtInfo) == true) goto L8;
        return false;
    L8:
        GameMediaExtInfo r6 = (GameMediaExtInfo) r5;
        if (this.rand == r6.rand) goto L12;
        return false;
    L12:
        if (this.state == r6.state) goto L14;
        return false;
    L14:
        return true;
    }

    public final int getRand() {
        return this.rand;
    }

    public final int getState() {
        return this.state;
    }

    public int hashCode() {
        return (this.rand * 31) + this.state;
    }

    public final void setRand(int r1) {
        this.rand = r1;
    }

    public final void setState(int r1) {
        this.state = r1;
    }

    public final int speaking() {
        if ((this.state & 1) > 0) goto L7;
        return 0;
    L7:
        return 1;
    }

    @NotNull
    public String toString() {
        return "GameMediaExtInfo(rand=" + this.rand + ", state=" + this.state + ')';
    }
}
