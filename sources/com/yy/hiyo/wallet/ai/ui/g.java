package com.yy.hiyo.wallet.ai.ui;

import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class g extends k {
    public g(@Nullable m r1) {
        super(r1);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.MSG);
        if (r9.what != com.yy.appbase.a.Y) goto L9;
        Bundle r10 = r9.getData();
        if (r10 == null) goto L7;
        String r0 = r10.getString("aiState", "");
        String r3 = r10.getString("targetUid", "");
        String r5 = r10.getString("remainNum", "");
        String r11 = r10.getString("source", "");
        com.yy.hiyo.wallet.ai.a r1 = com.yy.hiyo.wallet.ai.a.a;
        Intrinsics.checkNotNullExpressionValue(r0, "aiStatus");
        Intrinsics.checkNotNullExpressionValue(r3, "targetUid");
        Intrinsics.checkNotNullExpressionValue(r5, "remainNum");
        Intrinsics.checkNotNullExpressionValue(r11, "source");
        r1.c(r0, r3, r5, r11);
    L7:
        this.mWindowMgr.r(new AiRuleWindow(this.mContext, this), true);
        return;
    }
}
