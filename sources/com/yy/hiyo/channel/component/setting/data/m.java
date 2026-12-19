package com.yy.hiyo.channel.component.setting.data;

import com.yy.hiyo.channel.component.setting.callback.IGroupItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements IGroupItem<l> {

    @NotNull
    private final l a;
    private boolean b;
    private boolean c;

    public m(@NotNull l r2, boolean r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "mData");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ m(l r2, boolean r3, boolean r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = false;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r4 = false;
    L8:
        this(r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.IGroupItem
    public /* bridge */ /* synthetic */ l a() {
        return b();
    }

    @NotNull
    public l b() {
        return this.a;
    }

    public final boolean c() {
        return this.b;
    }

    public final void d(boolean r1) {
        this.b = r1;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.IGroupItem
    public int type() {
        if (this.c == false) goto L6;
        return 14;
    L6:
        return 5;
    }
}
