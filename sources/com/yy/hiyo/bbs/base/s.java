package com.yy.hiyo.bbs.base;

import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class s {

    @NotNull
    public static final s a = null;

    static {
        a = new s();
    }

    private s() {
    }

    public final int a(@Nullable BasePostInfo r3) {
        if (r3 != null) goto L4;
    L6:
        int r0 = 0;
    L7:
        if (r3 != null) goto L9;
    L11:
        if (r3 != null) goto L13;
    L15:
        if (r3 != null) goto L17;
    L19:
        if (r3 == null) goto L26;
        BasePostInfo.e r4 = r3.getSharedChannel();
        if (r4 != null) goto L23;
        return r0;
    L23:
        if (r4.c() != 0) goto L25;
        return r0;
    L25:
        return r0 | 32;
    L26:
        return r0;
    L17:
        if (com.yy.hiyo.bbs.base.bean.sectioninfo.o.e(r3) == null) goto L19;
        r0 = r0 | 16;
        goto L19
    L13:
        if (com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r3) == null) goto L15;
        r0 = r0 | 4;
        goto L15
    L9:
        if (com.yy.hiyo.bbs.base.bean.sectioninfo.o.d(r3) == null) goto L11;
        r0 = r0 | 2;
        goto L11
    L4:
        if (com.yy.hiyo.bbs.base.bean.sectioninfo.o.h(r3) == null) goto L6;
        r0 = 1;
        goto L7
    }
}
