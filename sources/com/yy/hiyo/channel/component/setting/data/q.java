package com.yy.hiyo.channel.component.setting.data;

import com.yy.hiyo.channel.component.setting.callback.IGroupItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements IGroupItem<o> {

    @NotNull
    private final o a;

    public q(@NotNull o r2) {
        Intrinsics.checkNotNullParameter(r2, "mData");
        this.a = r2;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.IGroupItem
    public /* bridge */ /* synthetic */ o a() {
        return b();
    }

    @NotNull
    public o b() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.IGroupItem
    public int type() {
        return 12;
    }
}
