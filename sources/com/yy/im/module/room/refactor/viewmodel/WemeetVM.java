package com.yy.im.module.room.refactor.viewmodel;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.WeMeetMatchesDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.IMViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class WemeetVM extends IMViewModel {

    @Nullable
    private com.yy.im.model.a f;

    public static final class a implements com.yy.im.chatim.d {
        final /* synthetic */ WemeetVM a;

        a(WemeetVM r1) {
            this.a = r1;
        }

        @Override // com.yy.im.chatim.d
        public void a(@NotNull List<com.yy.hiyo.im.base.data.c> r1, @NotNull com.yy.hiyo.im.base.data.c r2) {
            com.yy.im.chatim.d.a.a(this, r1, r2);
        }

        @Override // com.yy.im.chatim.d
        public void b(@NotNull List<com.yy.hiyo.im.base.data.c> r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r3, "imList");
            if (r4 == false) goto L5;
            WemeetVM r5 = this.a;
            r5.ff(r5.Ye(), r3);
        L5:
            com.yy.im.model.a r6 = WemeetVM.cf(this.a);
            if (r6 == null) goto L9;
            this.a.df(r6, r3);
            return;
        }
    }

    public WemeetVM() {
    }

    public static /* synthetic */ void bf(long r0, WemeetVM r2, List r3, ArrayList r4) {
        gf(r0, r2, r3, r4);
    }

    public static final /* synthetic */ com.yy.im.model.a cf(WemeetVM r0) {
        return r0.f;
    }

    private static final void gf(long r8, WemeetVM r10, List r11, ArrayList r12) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Intrinsics.checkNotNullParameter(r11, "$imList");
        if (r12 == null) goto L10;
        if (r12.isEmpty() == true) goto L10;
        Object r13 = r12.get(0);
        if ((r13 instanceof WeMeetMatchesDBBean) == false) goto L16;
        WeMeetMatchesDBBean r14 = (WeMeetMatchesDBBean) r13;
        ImMessageDBBean r9 = com.yy.im.module.room.utils.b.n(com.yy.appbase.account.b.n(), r8, r14.getNick(), r14.getTime());
        r10.f = new com.yy.im.model.a(r9);
        com.yy.im.model.a r15 = new com.yy.im.model.a(r9);
    L14:
        r10.df(r15, r11);
        return;
    L16:
        return;
    L10:
        if (r10.getMvpContext().Q().y() == false) goto L17;
        UserInfoKS r16 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r10.Ye());
        if (r16 == null) goto L18;
        ImMessageDBBean r17 = com.yy.im.module.room.utils.b.m(com.yy.appbase.account.b.n(), r8, r16.nick);
        r10.f = new com.yy.im.model.a(r17);
        r15 = new com.yy.im.model.a(r17);
        goto L14
    L18:
        return;
    }

    public final void df(@NotNull com.yy.im.model.a r2, @NotNull List<com.yy.hiyo.im.base.data.c> r3) {
        Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r3, "imList");
        if (r3.isEmpty() == false) goto L5;
        return;
    L5:
        r3.add(1, r2);
    }

    public void ef(@NotNull IMContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
        r2.A().sf(new a(this));
    }

    public final void ff(final long r4, @NotNull final List<com.yy.hiyo.im.base.data.c> r6) {
        Intrinsics.checkNotNullParameter(r6, "imList");
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) getServiceManager().U(com.yy.appbase.service.o.class)).Pk(WeMeetMatchesDBBean.class);
        if (r0 == null) goto L6;
        r0.H(Long.valueOf(r4), new u0(r4, this, r6));
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        ef((IMContext) r1);
    }
}
