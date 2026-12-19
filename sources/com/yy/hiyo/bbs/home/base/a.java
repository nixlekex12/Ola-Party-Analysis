package com.yy.hiyo.bbs.home.base;

import com.yy.base.logger.m;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(@Nullable String r6, int r7) {
        if (r6 == null) goto L5;
        TagBean r1 = TagBean.Companion.a().q0(r6).h();
    L6:
        m.l("FTChannelNewListCommonHandler", "openPostPublish topid:" + r6 + ", tag:" + r1, new Object[0]);
        v.r().d(com.yy.appbase.a.v, 2, -1, r1);
        com.yy.hiyo.bbs.base.a.v(com.yy.hiyo.bbs.base.a.a, d.a.b(r7), null, 2, null);
        return;
    L5:
        r1 = null;
        goto L6
    }
}
