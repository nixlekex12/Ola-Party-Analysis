package com.yy.hiyo.channel.plugins.family.home;

import android.content.Context;
import android.os.Message;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.plugins.family.base.s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends k implements com.yy.hiyo.channel.plugins.family.base.component.c {

    @Nullable
    private FamilyInfoWindow a;

    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.component.c
    public void Zs() {
        FamilyInfoWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(false, r0);
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        if (r4 == null) goto L5;
        Integer r0 = Integer.valueOf(r4.what);
    L6:
        int r1 = com.yy.hiyo.channel.b.I;
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0.intValue() == r1) goto L12;
        return;
    L12:
        if (this.a != null) goto L14;
        Object r5 = r4.obj;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.family.base.OpenInfoPageParam");
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        this.a = new FamilyInfoWindow((s) r5, r2, this, this);
    L14:
        this.mWindowMgr.r(this.a, true);
        return;
    L5:
        r0 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.family.base.component.c
    public void onBack() {
        FamilyInfoWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(r2, this.a) == false) goto L6;
        this.a = null;
        return;
    }
}
