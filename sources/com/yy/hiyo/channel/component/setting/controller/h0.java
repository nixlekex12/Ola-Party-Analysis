package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.os.Build;
import android.os.Message;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.component.setting.window.GroupBgPreviewWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class h0 extends com.yy.framework.core.k implements com.yy.hiyo.channel.component.setting.callback.p {

    @Nullable
    private GroupBgPreviewWindow a;

    @Nullable
    private String b;

    public h0(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.p
    @Nullable
    public String D() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.p
    public void Lh() {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.b.q;
        r0.obj = this.b;
        sendMessage(r0);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r3) {
        if (r3 == null) goto L4;
        Integer r0 = Integer.valueOf(r3.what);
    L5:
        int r1 = com.yy.hiyo.channel.b.r;
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.intValue() != r1) goto L12;
        this.b = r3.getData().getString("bgPath");
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        GroupBgPreviewWindow r4 = new GroupBgPreviewWindow(r2, this);
        this.a = r4;
        this.mWindowMgr.r(r4, true);
        return;
    L12:
        return;
    L4:
        r0 = null;
        goto L5
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r3) {
        super.onWindowShown(r3);
        if (Build.VERSION.SDK_INT < 23) goto L6;
        StatusBarManager.INSTANCE.setTransparentState(getActivity(), false);
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.p
    public void xk() {
        GroupBgPreviewWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }
}
