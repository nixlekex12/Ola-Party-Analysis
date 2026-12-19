package com.yy.hiyo.channel.component.setting.data;

import com.yy.hiyo.channel.component.setting.callback.IGroupItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements IGroupItem<String> {

    @NotNull
    private final String a;
    private boolean b;

    public a(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "title");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ a(String r1, boolean r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        this(r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.IGroupItem
    public /* bridge */ /* synthetic */ String a() {
        return b();
    }

    @NotNull
    public String b() {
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
        return 11;
    }
}
