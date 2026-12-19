package com.yy.hiyo.channel.listentogether;

import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.m;
import com.yy.hiyo.mvp.base.r;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends r {
    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        if (r5 == null) goto L5;
        Integer r0 = Integer.valueOf(r5.what);
    L6:
        int r1 = com.yy.hiyo.channel.b.s;
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0.intValue() != r1) goto L16;
        com.yy.hiyo.mvp.base.h r2 = vO();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext");
        ListenTogetherWindow r3 = new ListenTogetherWindow(r2, this);
        Bundle r6 = r5.getData();
        if (r6.containsKey(RemoteMessageConst.FROM) == false) goto L14;
        HashMap<String, Object> r4 = vO().yr();
        String r7 = r6.getString(RemoteMessageConst.FROM, "");
        Intrinsics.checkNotNullExpressionValue(r7, "data.getString(\"from\", \"\")");
        r4.put(RemoteMessageConst.FROM, r7);
    L14:
        this.mWindowMgr.r(r3, true);
        return;
    L16:
        return;
    L5:
        r0 = null;
        goto L6
    }
}
