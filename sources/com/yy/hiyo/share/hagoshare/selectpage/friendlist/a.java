package com.yy.hiyo.share.hagoshare.selectpage.friendlist;

import android.content.Context;
import android.os.Message;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.SelectFriendsWindow;
import com.yy.hiyo.share.t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends l {
    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        com.yy.hiyo.share.hagoshare.data.a r0 = null;
        if (r4 == null) goto L5;
        Integer r1 = Integer.valueOf(r4.what);
    L6:
        int r2 = t.b;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() == r2) goto L12;
        return;
    L12:
        if ((this.mWindowMgr.d() instanceof SelectFriendsWindow) == false) goto L14;
        return;
    L14:
        Object r5 = r4.obj;
        if ((r5 instanceof com.yy.hiyo.share.hagoshare.data.a) == false) goto L17;
        r0 = (com.yy.hiyo.share.hagoshare.data.a) r5;
    L17:
        if (r0 != null) goto L19;
        return;
    L19:
        Context r3 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r3, "mContext");
        this.mWindowMgr.r(new SelectFriendsWindow(r3, this, r0), true);
        return;
    L5:
        r1 = null;
        goto L6
    }
}
