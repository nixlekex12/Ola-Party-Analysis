package com.yy.hiyo.plugintools.common.ui;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.bean.l0;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a implements com.yy.hiyo.channel.cbase.plugintools.a {

    @NotNull
    private final com.yy.hiyo.plugintools.common.callback.a a;

    @Nullable
    private l0 b;

    @Nullable
    private YYPlaceHolderView c;

    @Nullable
    private com.yy.hiyo.channel.cbase.plugintools.b d;

    public a(@NotNull com.yy.hiyo.plugintools.common.callback.a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    @Override // com.yy.hiyo.channel.cbase.plugintools.a
    @Nullable
    public YYPlaceHolderView X() {
        return this.c;
    }

    public final void a(@Nullable YYPlaceHolderView r1) {
        this.c = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.plugintools.a
    public void b0(@NotNull com.yy.hiyo.channel.cbase.plugintools.b r3) {
        Intrinsics.checkNotNullParameter(r3, "view");
        this.d = r3;
        if ((r3 instanceof View) == false) goto L7;
        YYPlaceHolderView r0 = this.c;
        if (r0 == null) goto L7;
        r0.c((View) r3);
    L7:
        l0 r1 = this.b;
        if (r1 == null) goto L11;
        r3.c(r1);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.plugintools.b
    public void c(@NotNull l0 r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.b = r2;
        com.yy.hiyo.channel.cbase.plugintools.b r0 = this.d;
        if (r0 == null) goto L6;
        r0.c(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.plugintools.b
    public void destroy() {
        com.yy.hiyo.channel.cbase.plugintools.b r0 = this.d;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        this.a.R5(this);
        this.d = null;
        this.b = null;
        this.c = null;
    }
}
