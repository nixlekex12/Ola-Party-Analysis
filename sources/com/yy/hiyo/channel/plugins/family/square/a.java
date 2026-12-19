package com.yy.hiyo.channel.plugins.family.square;

import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.m;
import com.yy.hiyo.mvp.base.PageMvpContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends com.yy.framework.core.k {
    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r5);
        if (r5.what != com.yy.hiyo.channel.b.H) goto L6;
        PageMvpContext.b r0 = PageMvpContext.k;
        FragmentActivity r1 = getActivity();
        Intrinsics.checkNotNullExpressionValue(r1, "activity");
        FamilySquareWindow r6 = new FamilySquareWindow(PageMvpContext.b.d(r0, r1, null, 2, null), this);
        this.mWindowMgr.r(r6, true);
        return;
    }
}
