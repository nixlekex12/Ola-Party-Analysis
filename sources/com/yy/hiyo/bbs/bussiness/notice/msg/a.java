package com.yy.hiyo.bbs.bussiness.notice.msg;

import com.live.party.R;
import com.yy.appbase.data.BbsNoticeDBBean;
import com.yy.base.utils.x0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    @NotNull
    public final BbsNoticeDBBean a() {
        BbsNoticeDBBean r0 = new BbsNoticeDBBean();
        r0.H0(10);
        r0.o0(x0.k(R.string.hago));
        r0.d0(x0.k(R.string.short_tips_unlock_post));
        r0.F0(System.currentTimeMillis());
        r0.G0(-1);
        r0.h0(1);
        return r0;
    }
}
