package com.yy.hiyo.channel.module.secretcall.secretmini;

import android.content.Context;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.module.mini.MiniView;
import com.yy.hiyo.channel.module.mini.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends MiniView {
    public c(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    @Override // com.yy.hiyo.channel.module.mini.MiniView
    public void c0() {
        m r0 = this.a;
        if (r0 == null) goto L6;
        r0.pB();
        return;
    }

    @Override // com.yy.hiyo.channel.module.mini.MiniView
    protected void d0() {
        m r0 = this.a;
        if (r0 == null) goto L6;
        r0.P();
        return;
    }

    @Override // com.yy.hiyo.channel.module.mini.MiniView, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
