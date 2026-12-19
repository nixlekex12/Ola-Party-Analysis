package com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class TagRankController extends com.yy.framework.core.k {
    public TagRankController(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    public static final /* synthetic */ Context tO(TagRankController r0) {
        return r0.mContext;
    }

    private final void uO(final k r4) {
        final Context r0 = this.mContext;
        final AbstractWindow.WindowLayerType r1 = AbstractWindow.WindowLayerType.ONLY_USE_BASE_LAYER;
        DefaultWindow r2 = new TagRankController$showNewWindow$window$1(this, r4, r0, r1);
        this.mWindowMgr.r(r2, true);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r3);
        if (r3.what != com.yy.appbase.a.C0726a.i) goto L11;
        Object r4 = r3.obj;
        if ((r4 instanceof k) == false) goto L7;
        k r5 = (k) r4;
    L8:
        if (r5 == null) goto L12;
        uO(r5);
        return;
    L12:
        return;
    L7:
        r5 = null;
        goto L8
    }
}
