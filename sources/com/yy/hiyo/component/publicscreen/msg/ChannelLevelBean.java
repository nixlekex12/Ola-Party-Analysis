package com.yy.hiyo.component.publicscreen.msg;

import com.yy.base.utils.DontProguardClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class ChannelLevelBean {
    private final int level;

    public ChannelLevelBean(int r1) {
        this.level = r1;
    }

    public static /* synthetic */ ChannelLevelBean copy$default(ChannelLevelBean r0, int r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.level;
    L6:
        return r0.copy(r1);
    }

    public final int component1() {
        return this.level;
    }

    @NotNull
    public final ChannelLevelBean copy(int r2) {
        return new ChannelLevelBean(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof ChannelLevelBean) == true) goto L9;
        return false;
    L9:
        if (this.level == ((ChannelLevelBean) r4).level) goto L11;
        return false;
    L11:
        return true;
    }

    public final int getLevel() {
        return this.level;
    }

    public int hashCode() {
        return this.level;
    }

    @NotNull
    public String toString() {
        return "ChannelLevelBean(level=" + this.level + ')';
    }
}
