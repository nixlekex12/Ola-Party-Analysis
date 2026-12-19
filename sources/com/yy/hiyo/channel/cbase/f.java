package com.yy.hiyo.channel.cbase;

import com.yy.base.logger.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements i {
    public f() {
        m.d("EmptyPageCallBack", "存在不合理的Window调用，请检查是否MvpContext是否已经销毁", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.cbase.i
    @NotNull
    public String e() {
        return "";
    }
}
