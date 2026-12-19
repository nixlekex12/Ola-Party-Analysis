package com.yy.hiyo.gamelist.home.roogamematch;

import android.os.Message;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends com.yy.hiyo.mvp.base.r {

    public static final class a {
        public a() {
        }
    }

    public f(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        if (r4 == null) goto L5;
        Integer r0 = Integer.valueOf(r4.what);
    L6:
        int r1 = com.yy.appbase.a.m.e;
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0.intValue() != r1) goto L13;
        Object r5 = r4.obj;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.gamelist.home.roogamematch.RoomGameMatchController.Param");
        com.yy.hiyo.mvp.base.h r2 = vO();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext");
        RoomGameMatchWindow r3 = new RoomGameMatchWindow(r2, this, (a) r5);
        this.mWindowMgr.r(r3, true);
        return;
    L13:
        return;
    L5:
        r0 = null;
        goto L6
    }
}
