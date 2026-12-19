package com.yy.hiyo.search.ui.newui;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class o extends com.yy.framework.core.k {

    @Nullable
    private NSearchWindow a;

    public o(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r7);
        if (r7.what != com.yy.framework.core.d.OPEN_N_HOME_SEARCH_RESULT_WINDOW) goto L9;
        NSearchWindow r0 = this.a;
        if (r0 == null) goto L7;
        this.mWindowMgr.u(r0, false);
    L7:
        Context r1 = getEnvironment().getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "environment.context");
        String r3 = r7.getData().getString("key_search_content", "");
        Intrinsics.checkNotNullExpressionValue(r3, "msg.data.getString(HomeS…r.KEY_SEARCH_CONTENT, \"\")");
        NSearchWindow r2 = new NSearchWindow(r1, this, r3);
        this.a = r2;
        this.mWindowMgr.r(r2, true);
    L9:
        if (r7.what != com.yy.framework.core.d.CLOSE_N_HOME_SEARCH_RESULT_WINDOW) goto L12;
        this.mWindowMgr.p(true, this.a);
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@NotNull AbstractWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "abstractWindow");
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.a, r2) == false) goto L6;
        ((com.yy.hiyo.search.base.b) ServiceManagerProxy.getService(com.yy.hiyo.search.base.b.class)).resetData();
        this.a = null;
        return;
    }
}
