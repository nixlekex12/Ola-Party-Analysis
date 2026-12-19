package com.yy.hiyo.bbs.bussiness.tag.search;

import android.os.Message;
import com.yy.hiyo.bbs.base.bean.y0;
import com.yy.hiyo.mvp.base.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends r {
    public e(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "e");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r8) {
        super.handleMessage(r8);
        y0 r0 = null;
        if (r8 == null) goto L5;
        Integer r1 = Integer.valueOf(r8.what);
    L6:
        int r2 = com.yy.appbase.a.s.k;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() != r2) goto L18;
        Object r9 = r8.obj;
        if ((r9 instanceof y0) == false) goto L14;
        r0 = (y0) r9;
    L14:
        if (r0 != null) goto L16;
        r0 = new y0(true, null, null, 6, null);
    L16:
        com.yy.hiyo.mvp.base.h r3 = vO();
        Intrinsics.checkNotNullExpressionValue(r3, "mvpContext");
        this.mWindowMgr.r(new TagSearchWindow(r3, this, r0), true);
        return;
    L18:
        return;
    L5:
        r1 = null;
        goto L6
    }
}
