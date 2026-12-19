package com.yy.hiyo.bbs.bussiness.notice;

import android.content.Context;
import android.os.Message;
import com.yy.appbase.data.BbsNoticeDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends k implements BbsLikeListWindow.a {

    @Nullable
    private ArrayList<Long> a;
    private BbsNoticeDBBean b;

    @Nullable
    private BbsLikeListWindow c;

    public static final class a implements a0 {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @Nullable String r2, @Nullable String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r1, @Nullable List<UserInfoKS> r2) {
            if (c.tO(this.a) == null) goto L9;
            if (r2 == null) goto L10;
            BbsLikeListWindow r3 = c.tO(this.a);
            if (r3 == null) goto L11;
            r3.Bc(r2);
            return;
        L11:
            return;
        L10:
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    public c(@Nullable m r1) {
        super(r1);
        this.a = new ArrayList();
    }

    private final void hideWindow() {
        BbsLikeListWindow r0 = this.c;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(true, r0);
    L5:
        this.c = null;
    }

    private final void showWindow() {
        if (this.c != null) goto L5;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        BbsLikeListWindow r0 = new BbsLikeListWindow(r1, this, "BbsLikeList");
        this.c = r0;
        r0.setListener(this);
    L5:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "notice_agg_pg_show"));
        this.mWindowMgr.r(this.c, true);
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(this.a, new a(this));
    }

    public static final /* synthetic */ BbsLikeListWindow tO(c r0) {
        return r0.c;
    }

    @Override // com.yy.hiyo.bbs.bussiness.notice.BbsLikeListWindow.a
    public void d() {
        hideWindow();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L13;
        Object r5 = r4.obj;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.appbase.data.BbsNoticeDBBean");
        BbsNoticeDBBean r6 = (BbsNoticeDBBean) r5;
        this.b = r6;
        if (r6 != null) goto L11;
        Intrinsics.x("mData");
        r6 = null;
    L11:
        this.a = r6.p();
        showWindow();
        return;
    L13:
        return;
    L5:
        if (r4.what != com.yy.appbase.a.C0726a.d) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.bbs.bussiness.notice.BbsLikeListWindow.a
    public void jx(@Nullable Long r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.longValue() <= 0) goto L8;
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
        r0.setUid(r6);
        r0.setSource(14);
        com.yy.framework.core.z.i().l(y.b(com.yy.framework.core.a0.R, r0));
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.c, r2) == false) goto L6;
        this.c = null;
        return;
    }
}
