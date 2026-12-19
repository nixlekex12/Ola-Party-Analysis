package com.yy.hiyo.module.guide;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends com.yy.framework.core.k {

    @Nullable
    private UserGuideWindow a;

    public f(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r5);
        if (r5.what != com.yy.framework.core.d.OPEN_USER_GUIDE_PAGE) goto L9;
        UserGuideWindow r0 = this.a;
        if (r0 == null) goto L7;
        this.mWindowMgr.u(r0, false);
    L7:
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        UserGuideWindow r2 = new UserGuideWindow(r1, this);
        this.a = r2;
        this.mWindowMgr.r(r2, false);
    L9:
        if (r5.what != com.yy.framework.core.d.CLOSE_USER_GUIDE_PAGE) goto L12;
        this.mWindowMgr.p(false, this.a);
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@NotNull AbstractWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "abstractWindow");
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.a, r2) == false) goto L6;
        this.a = null;
        return;
    }
}
