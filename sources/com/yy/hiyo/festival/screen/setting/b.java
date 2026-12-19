package com.yy.hiyo.festival.screen.setting;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends k implements a {

    @Nullable
    private ScreenSettingWindow a;

    public b(@Nullable m r1) {
        super(r1);
    }

    @Override // com.yy.hiyo.festival.screen.setting.a
    public void h5() {
        ScreenSettingWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r3);
        if (r3.what == com.yy.appbase.a.k.a) goto L5;
        return;
    L5:
        if (this.a != null) goto L7;
        Object r4 = r3.obj;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.festival.base.OpenSettingParam");
        this.a = new ScreenSettingWindow((com.yy.hiyo.festival.base.b) r4, this.mContext, this);
    L7:
        f r5 = this.mWindowMgr;
        ScreenSettingWindow r0 = this.a;
        Intrinsics.e(r0);
        r5.r(r0, true);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.a, r2) == false) goto L6;
        this.a = null;
        return;
    }
}
