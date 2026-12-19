package com.yy.hiyo.channel.module.recommend;

import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends com.yy.framework.core.l {

    @Nullable
    private com.yy.hiyo.bbs.base.h a;

    @Nullable
    private DefaultWindow b;

    public a(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void tO(int r5) {
        DefaultWindow r0 = new DefaultWindow(this.mContext, this, "BbsChannelMix");
        r0.setBackgroundColor(-1);
        this.mWindowMgr.r(r0, true);
        FragmentActivity r2 = getActivity();
        Intrinsics.checkNotNullExpressionValue(r2, "activity");
        com.yy.hiyo.channel.module.recommend.mixmodule.a r1 = new com.yy.hiyo.channel.module.recommend.mixmodule.a(r2, r5);
        this.a = r1;
        FragmentActivity r6 = getActivity();
        Intrinsics.checkNotNullExpressionValue(r6, "activity");
        Object r7 = r1.getView(r6);
        if (r7 == null) goto L5;
        ViewGroup r3 = r0.getBaseLayer();
        Intrinsics.f(r7, "null cannot be cast to non-null type android.view.View");
        View r8 = (View) r7;
        r3.addView(r8);
        StatusBarManager.INSTANCE.offsetView(getActivity(), r8);
    L5:
        DefaultWindow r9 = this.b;
        if (r9 == null) goto L8;
        this.mWindowMgr.p(false, r9);
    L8:
        this.b = r0;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r4);
        int r0 = r4.what;
        if (r0 != com.yy.appbase.a.t.a) goto L14;
        if (this.a != null) goto L7;
        tO(r4.arg1);
    L11:
        if (r4.arg1 != (-1)) goto L19;
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent(ThirdTrackEvent.i));
        return;
    L19:
        return;
    L7:
        DefaultWindow r1 = this.b;
        if (r1 == null) goto L11;
        this.mWindowMgr.n(r1, true);
        goto L11
    L14:
        if (r0 != com.yy.appbase.a.t.b) goto L21;
        DefaultWindow r5 = this.b;
        if (r5 == null) goto L22;
        this.mWindowMgr.p(true, r5);
        return;
    L22:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        com.yy.hiyo.bbs.base.h r2 = this.a;
        if (r2 == null) goto L5;
        r2.onDestroy();
    L5:
        this.a = null;
        this.b = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(@Nullable AbstractWindow r1) {
        super.onWindowHidden(r1);
        com.yy.hiyo.bbs.base.h r2 = this.a;
        if (r2 == null) goto L6;
        r2.onHide();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r1) {
        super.onWindowShown(r1);
        com.yy.hiyo.bbs.base.h r2 = this.a;
        if (r2 == null) goto L6;
        r2.onShow();
        return;
    }
}
