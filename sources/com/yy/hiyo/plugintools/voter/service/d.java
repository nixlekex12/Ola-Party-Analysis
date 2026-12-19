package com.yy.hiyo.plugintools.voter.service;

import com.yy.hiyo.channel.base.service.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends com.yy.hiyo.channel.service.a implements com.yy.hiyo.plugintools.base.voter.b {

    @Nullable
    private com.yy.hiyo.plugintools.base.voter.a d;

    public d(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
    }

    @Override // com.yy.hiyo.plugintools.base.voter.b
    public void Yd() {
        com.yy.hiyo.plugintools.base.voter.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.J0();
        return;
    }

    @Override // com.yy.hiyo.plugintools.base.voter.b
    public void w0(@Nullable com.yy.hiyo.plugintools.base.voter.a r1) {
        this.d = r1;
    }
}
