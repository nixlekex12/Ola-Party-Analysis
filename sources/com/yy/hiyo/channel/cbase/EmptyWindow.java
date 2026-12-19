package com.yy.hiyo.channel.cbase;

import android.content.Context;
import com.yy.base.logger.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class EmptyWindow extends AbsChannelWindow {
    public EmptyWindow(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, new g(), "EmptyChannelWindow");
        m.d("EmptyWindow", "存在不合理的Window调用，请检查是否MvpContext是否已经销毁", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.cbase.AbsChannelWindow
    public void setMainPage(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "absPage");
    }

    @Override // com.yy.hiyo.channel.cbase.AbsChannelWindow
    public void uc() {
    }
}
