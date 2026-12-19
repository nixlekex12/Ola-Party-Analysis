package com.yy.hiyo.bbs.bussiness.suggest;

import android.os.Message;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.mvp.base.r;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends r implements a {

    @Nullable
    private SuggestUserPageWindow b;

    @Nullable
    private b c;

    public h(@Nullable m r1) {
        super(r1);
    }

    public static /* synthetic */ void AO(h r0, Boolean r1) {
        GO(r0, r1);
    }

    public static /* synthetic */ void BO(SuggestUserPageWindow r0, List r1) {
        DO(r0, r1);
    }

    private static final void CO(h r1, final List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        final SuggestUserPageWindow r3 = r1.b;
        if (r3 == null) goto L7;
        if (r2 == null) goto L8;
        u.X(new g(r3, r2), 200);
        return;
    L8:
        return;
    }

    private static final void DO(SuggestUserPageWindow r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "$this_run");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.setData(r2);
    }

    private static final void EO(h r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        SuggestUserPageWindow r3 = r1.b;
        if (r3 == null) goto L7;
        if (r2 == null) goto L8;
        r3.Jc(r2);
        return;
    L8:
        return;
    }

    private static final void FO(h r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        boolean r3 = r2.booleanValue();
        SuggestUserPageWindow r4 = r1.b;
        if (r3 == false) goto L6;
        if (r4 == null) goto L9;
        r4.Jc(kotlin.collections.r.m());
        return;
    L9:
        return;
    L6:
        if (r4 == null) goto L11;
        r4.showError();
        return;
    }

    private static final void GO(h r0, Boolean r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        SuggestUserPageWindow r2 = r0.b;
        if (r2 == null) goto L6;
        r2.Ec();
        return;
    }

    public static /* synthetic */ void xO(h r0, Boolean r1) {
        FO(r0, r1);
    }

    public static /* synthetic */ void yO(h r0, List r1) {
        CO(r0, r1);
    }

    public static /* synthetic */ void zO(h r0, List r1) {
        EO(r0, r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.suggest.a
    public void I2(long r5) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r5));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
        r0.setSource(0);
        v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r0);
        b1.a.Q0(r5);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r10) {
        super.handleMessage(r10);
        if (r10 != null) goto L5;
    L7:
        boolean r11 = false;
    L8:
        if (r11 == false) goto L14;
        SuggestUserPageWindow r12 = this.b;
        if (r12 == null) goto L12;
        this.mWindowMgr.p(false, r12);
    L12:
        this.b = new SuggestUserPageWindow(this.mContext, this, null, 4, null);
        b r13 = new b();
        r13.e().j(vO().G2(), new c(this));
        r13.h().j(vO().G2(), new d(this));
        r13.f().j(vO().G2(), new e(this));
        r13.g().j(vO().G2(), new f(this));
        this.c = r13;
        r13.j();
        this.mWindowMgr.r(this.b, true);
        b1.a.P0();
        return;
    L14:
        return;
    L5:
        if (r10.what != com.yy.hiyo.bbs.base.c.b) goto L7;
        r11 = true;
        goto L8
    }

    @Override // com.yy.hiyo.bbs.bussiness.suggest.a
    public void loadMore() {
        b r0 = this.c;
        if (r0 == null) goto L6;
        r0.i();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.suggest.a
    public void onBack() {
        this.mWindowMgr.p(true, this.b);
        this.b = null;
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        this.b = null;
    }

    @Override // com.yy.hiyo.bbs.bussiness.suggest.a
    public void refresh() {
        b r0 = this.c;
        if (r0 == null) goto L6;
        r0.j();
        return;
    }
}
