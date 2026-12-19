package com.yy.hiyo.emotion.base.customemoji.edit;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.im.srv.emoji.FavorItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    private final FavorItem a;
    private int b;

    public b(@NotNull FavorItem r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "entity");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final FavorItem a() {
        return this.a;
    }

    public final boolean b() {
        if (this.b == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public final boolean c() {
        if (this.b != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public final void d(int r1) {
        this.b = r1;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof b) == true) goto L8;
        return false;
    L8:
        b r6 = (b) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    @NotNull
    public String toString() {
        return "CustomEmojiEditEntity(entity=" + this.a + ", state=" + this.b + ')';
    }
}
