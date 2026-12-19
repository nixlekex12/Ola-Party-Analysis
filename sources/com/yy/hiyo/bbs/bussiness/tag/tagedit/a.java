package com.yy.hiyo.bbs.bussiness.tag.tagedit;

import android.os.Message;
import com.yy.hiyo.mvp.base.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends r {

    @Nullable
    private TagEditWindow b;

    public a(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "e");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r6) {
        super.handleMessage(r6);
        if (r6 == null) goto L5;
        Integer r1 = Integer.valueOf(r6.what);
    L6:
        int r2 = com.yy.appbase.a.s.i;
        if (r1 != null) goto L10;
    L15:
        int r7 = com.yy.appbase.a.s.j;
        if (r1 != null) goto L19;
        return;
    L19:
        if (r1.intValue() != r7) goto L25;
        TagEditWindow r8 = this.b;
        if (r8 == null) goto L26;
        this.mWindowMgr.p(false, r8);
        this.b = null;
        return;
    L26:
        return;
    L25:
        return;
    L10:
        if (r1.intValue() != r2) goto L15;
        Object r9 = r6.obj;
        Intrinsics.f(r9, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.tagedit.TagEditControllerParam");
        b r10 = (b) r9;
        TagEditWindow r3 = this.b;
        if (r3 == null) goto L14;
        this.mWindowMgr.p(false, r3);
        this.b = null;
    L14:
        com.yy.hiyo.mvp.base.h r4 = vO();
        Intrinsics.checkNotNullExpressionValue(r4, "mvpContext");
        TagEditWindow r0 = new TagEditWindow(r4, this, r10);
        this.b = r0;
        this.mWindowMgr.r(r0, true);
        return;
    L5:
        r1 = null;
        goto L6
    }
}
