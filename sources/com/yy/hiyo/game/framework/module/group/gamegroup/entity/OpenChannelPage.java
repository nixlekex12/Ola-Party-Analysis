package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class OpenChannelPage {
    private final int entry;

    public OpenChannelPage() {
        this(0, 1, null);
    }

    public OpenChannelPage(int r1) {
        this.entry = r1;
    }

    public /* synthetic */ OpenChannelPage(int r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 0;
    L5:
        this(r1);
    }

    public static /* synthetic */ OpenChannelPage copy$default(OpenChannelPage r0, int r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.entry;
    L6:
        return r0.copy(r1);
    }

    public final int component1() {
        return this.entry;
    }

    @NotNull
    public final OpenChannelPage copy(int r2) {
        return new OpenChannelPage(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof OpenChannelPage) == true) goto L9;
        return false;
    L9:
        if (this.entry == ((OpenChannelPage) r4).entry) goto L11;
        return false;
    L11:
        return true;
    }

    public final int getEntry() {
        return this.entry;
    }

    public int hashCode() {
        return this.entry;
    }

    @NotNull
    public String toString() {
        return "OpenChannelPage(entry=" + this.entry + ')';
    }
}
