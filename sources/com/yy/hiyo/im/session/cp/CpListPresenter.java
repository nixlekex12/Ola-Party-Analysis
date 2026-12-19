package com.yy.hiyo.im.session.cp;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.n;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class CpListPresenter implements j {
    private boolean a;
    private boolean b;

    @NotNull
    private final kotlin.j c;

    public CpListPresenter(@NotNull final Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.c = k.b(new CpListPresenter$page$2(r2, this));
    }

    public static /* synthetic */ void b(CpListPresenter r0, n r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void c(CpListPresenter r0, n r1) {
        h(r0, r1);
    }

    private static final void h(CpListPresenter r1, n r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.b == false) goto L5;
        return;
    L5:
        r1.f().wc();
        if (r2 == null) goto L9;
        r1.f().pc(r2.e());
        return;
    }

    private static final void i(CpListPresenter r1, n r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.b == false) goto L5;
        return;
    L5:
        r1.f().qc();
        if (r2 == null) goto L9;
        r1.f().pc(r2.e());
        return;
    }

    @Override // com.yy.hiyo.im.session.cp.j
    public void a(@NotNull com.yy.hiyo.cp.base.bean.f r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        Message r0 = Message.obtain();
        ProfileReportBean r1 = new ProfileReportBean();
        UserInfo r4 = r3.a().cp_user;
        if (r4 == null) goto L5;
        Long r5 = r4.uid;
    L6:
        r1.setUid(r5);
        r1.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.g()));
        r1.setSource(29);
        r0.what = com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW;
        r0.arg1 = 13;
        r0.arg2 = -1;
        r0.obj = r1;
        r0.setData(new Bundle());
        v.r().v(r0);
        return;
    L5:
        r5 = null;
        goto L6
    }

    public final void d() {
        this.b = false;
    }

    public final void e() {
        this.b = true;
    }

    @NotNull
    public final c f() {
        return (c) this.c.getValue();
    }

    public final void g() {
        request();
    }

    @Override // com.yy.hiyo.im.session.cp.j
    public void loadMore() {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.network_error), 0);
        return;
    L6:
        ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).cu(true, new d(this));
    }

    @Override // com.yy.hiyo.im.session.cp.j
    public void request() {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L5;
        ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).cu(false, new e(this));
        return;
    L5:
        if (this.a == false) goto L7;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.network_error), 0);
        return;
    L7:
        f().Ac();
    }
}
