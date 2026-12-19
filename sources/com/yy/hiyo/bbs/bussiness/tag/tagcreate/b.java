package com.yy.hiyo.bbs.bussiness.tag.tagcreate;

import android.os.Message;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends com.yy.hiyo.mvp.base.r {

    @Nullable
    private TagCreateWindow b;

    public b(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "e");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r6) {
        super.handleMessage(r6);
        c r0 = null;
        if (r6 == null) goto L5;
        Integer r1 = Integer.valueOf(r6.what);
    L6:
        int r2 = com.yy.appbase.a.s.g;
        if (r1 != null) goto L10;
    L18:
        int r7 = com.yy.appbase.a.s.h;
        if (r1 != null) goto L22;
        return;
    L22:
        if (r1.intValue() != r7) goto L28;
        TagCreateWindow r8 = this.b;
        if (r8 == null) goto L29;
        this.mWindowMgr.p(false, r8);
        this.b = null;
        return;
    L29:
        return;
    L28:
        return;
    L10:
        if (r1.intValue() != r2) goto L18;
        TagCreateWindow r3 = this.b;
        if (r3 == null) goto L14;
        this.mWindowMgr.p(false, r3);
        this.b = null;
    L14:
        Object r9 = r6.obj;
        if ((r9 instanceof c) == false) goto L17;
        r0 = (c) r9;
    L17:
        com.yy.hiyo.mvp.base.h r4 = vO();
        Intrinsics.checkNotNullExpressionValue(r4, "mvpContext");
        TagCreateWindow r10 = new TagCreateWindow(r4, this, r0);
        this.b = r10;
        this.mWindowMgr.r(r10, true);
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(r2, this.b) == false) goto L6;
        this.b = null;
        return;
    }
}
