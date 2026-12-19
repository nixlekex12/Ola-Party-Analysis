package com.yy.hiyo.voice.base.bean;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public final class BgMusicState {

    @NotNull
    public static final a Companion = null;
    private final int state;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public BgMusicState(int r1) {
        this.state = r1;
    }

    public static /* synthetic */ BgMusicState copy$default(BgMusicState r0, int r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.state;
    L6:
        return r0.copy(r1);
    }

    public final int component1() {
        return this.state;
    }

    @NotNull
    public final BgMusicState copy(int r2) {
        return new BgMusicState(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof BgMusicState) == true) goto L9;
        return false;
    L9:
        if (this.state == ((BgMusicState) r4).state) goto L11;
        return false;
    L11:
        return true;
    }

    public final int getState() {
        return this.state;
    }

    public int hashCode() {
        return this.state;
    }

    @NotNull
    public String toString() {
        return "BgMusicState(state=" + this.state + ')';
    }
}
