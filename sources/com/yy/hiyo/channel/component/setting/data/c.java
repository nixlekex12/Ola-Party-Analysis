package com.yy.hiyo.channel.component.setting.data;

import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.component.setting.callback.IGroupItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements IGroupItem<ThemeItemBean> {

    @NotNull
    private final ThemeItemBean a;
    private boolean b;

    public c(@NotNull ThemeItemBean r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "themeBean");
        this.a = r2;
        this.b = r3;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.IGroupItem
    public /* bridge */ /* synthetic */ ThemeItemBean a() {
        return b();
    }

    @NotNull
    public ThemeItemBean b() {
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
        return 13;
    }
}
