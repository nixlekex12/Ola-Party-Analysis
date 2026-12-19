package com.yy.hiyo.gamelist.desktopredpoint;

import com.yy.base.utils.DontProguardClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class ServerUnreadBean {
    private final int count;
    private final int max;
    private final int type;

    public ServerUnreadBean(int r1, int r2, int r3) {
        this.type = r1;
        this.count = r2;
        this.max = r3;
    }

    public static /* synthetic */ ServerUnreadBean copy$default(ServerUnreadBean r0, int r1, int r2, int r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.type;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.count;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.max;
    L12:
        return r0.copy(r1, r2, r3);
    }

    public final int component1() {
        return this.type;
    }

    public final int component2() {
        return this.count;
    }

    public final int component3() {
        return this.max;
    }

    @NotNull
    public final ServerUnreadBean copy(int r2, int r3, int r4) {
        return new ServerUnreadBean(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ServerUnreadBean) == true) goto L8;
        return false;
    L8:
        ServerUnreadBean r6 = (ServerUnreadBean) r5;
        if (this.type == r6.type) goto L12;
        return false;
    L12:
        if (this.count == r6.count) goto L15;
        return false;
    L15:
        if (this.max == r6.max) goto L17;
        return false;
    L17:
        return true;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getMax() {
        return this.max;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.type * 31) + this.count) * 31) + this.max;
    }

    @NotNull
    public String toString() {
        return "ServerUnreadBean(type=" + this.type + ", count=" + this.count + ", max=" + this.max + ')';
    }
}
