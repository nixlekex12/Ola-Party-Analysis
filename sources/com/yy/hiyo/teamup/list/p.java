package com.yy.hiyo.teamup.list;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class p extends com.yy.framework.core.k implements f {

    @Nullable
    private TeamUpRoomListWindow a;

    public p(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void tO() {
        if (this.a != null) goto L6;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        TeamUpRoomListWindow r0 = new TeamUpRoomListWindow(r1, this);
        this.a = r0;
        this.mWindowMgr.r(r0, true);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        if (r2.what != com.yy.appbase.a.r.b) goto L6;
        tO();
        return;
    }

    @Override // com.yy.hiyo.teamup.list.f
    public void onBack() {
        TeamUpRoomListWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
    }
}
