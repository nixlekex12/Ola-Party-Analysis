package com.yy.hiyo.channel.module.roomrecordpage;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.m;
import com.yy.hiyo.mvp.base.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends r {
    public h(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r4);
        if (r4.what != com.yy.hiyo.channel.b.C) goto L10;
        com.yy.hiyo.mvp.base.h r1 = vO();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext");
        if (r4.arg1 != 0) goto L7;
        boolean r5 = true;
    L8:
        RoomRecordPageWindow r0 = new RoomRecordPageWindow(r1, this, r5);
        this.mWindowMgr.r(r0, true);
        return;
    L7:
        r5 = false;
        goto L8
    }
}
