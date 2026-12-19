package com.yy.hiyo.bbs.bussiness.liked;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class MyLikedPostController extends l {
    public MyLikedPostController(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void tO(final Context r3) {
        this.mWindowMgr.r(new MyLikedPostController$showWindow$1(r3, this), true);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r2);
        if (r2.what != com.yy.appbase.a.C0726a.e) goto L6;
        Context r3 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r3, "mContext");
        tO(r3);
        return;
    }
}
