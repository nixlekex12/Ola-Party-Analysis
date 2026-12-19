package com.duowan.hago.virtualscene.list.module.preview;

import android.content.Context;
import android.os.Message;
import com.duowan.hago.virtualscenelist.base.bean.ThemeInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends k implements VirtualPreviewWindow.a {

    @NotNull
    private final m a;

    @Nullable
    private VirtualPreviewWindow b;

    @Nullable
    private com.duowan.hago.virtualscenelist.base.a c;

    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = r2;
    }

    @Override // com.duowan.hago.virtualscene.list.module.preview.VirtualPreviewWindow.a
    public void Kp(@NotNull String r2, @NotNull Function0<Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "themeId");
        Intrinsics.checkNotNullParameter(r3, "onConfirm");
        com.duowan.hago.virtualscenelist.base.a r0 = this.c;
        if (r0 == null) goto L6;
        r0.g0(r2, r3);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r5);
        if (r5.what != com.yy.framework.core.d.SHOW_VIRTUAL_SCENE_PREVIEW) goto L13;
        VirtualPreviewWindow r0 = this.b;
        if (r0 == null) goto L7;
        this.mWindowMgr.p(false, r0);
    L7:
        Object r1 = r5.obj;
        Intrinsics.f(r1, "null cannot be cast to non-null type com.duowan.hago.virtualscenelist.base.IScenePreviewCallback");
        com.duowan.hago.virtualscenelist.base.a r2 = (com.duowan.hago.virtualscenelist.base.a) r1;
        this.c = r2;
        int r6 = r5.arg1;
        if (r2 == null) goto L14;
        ThemeInfo r3 = r2.f0();
        if (r3 == null) goto L15;
        Context r4 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "env.context");
        VirtualPreviewWindow r7 = new VirtualPreviewWindow(r4, this, r3, r6);
        this.b = r7;
        this.mWindowMgr.r(r7, true);
        return;
    L15:
        return;
    L14:
        return;
    }

    @Override // com.duowan.hago.virtualscene.list.module.preview.VirtualPreviewWindow.a
    public void onBack() {
        if (this.b == null) goto L6;
        this.mWindowMgr.o(false);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.b, r2) == false) goto L6;
        this.b = null;
        this.c = null;
        return;
    }
}
