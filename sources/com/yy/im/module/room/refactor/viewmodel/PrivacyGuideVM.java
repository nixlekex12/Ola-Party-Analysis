package com.yy.im.module.room.refactor.viewmodel;

import com.yy.appbase.data.ImMessageDBBean;
import com.yy.base.utils.d1;
import com.yy.im.chatim.IMViewModel;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class PrivacyGuideVM extends IMViewModel {

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.jvm.functions.n<com.yy.hiyo.im.base.m, ImMessageDBBean, com.yy.hiyo.im.base.d<com.yy.hiyo.im.base.s>, Boolean> g;

    public PrivacyGuideVM() {
        this.f = kotlin.k.b(PrivacyGuideVM$sendService$2.INSTANCE);
        kotlin.jvm.functions.n<com.yy.hiyo.im.base.m, ImMessageDBBean, com.yy.hiyo.im.base.d<com.yy.hiyo.im.base.s>, Boolean> r0 = new PrivacyGuideVM$interceptor$1(this);
        this.g = r0;
        ff().e(r0);
    }

    public static final /* synthetic */ boolean bf(PrivacyGuideVM r0, long r1) {
        return r0.gf(r1);
    }

    public static final /* synthetic */ void cf(PrivacyGuideVM r0, ImMessageDBBean r1, com.yy.hiyo.im.base.d r2) {
        r0.hf(r1, r2);
    }

    public static final /* synthetic */ void df(PrivacyGuideVM r0, long r1) {
        r0.m822if(r1);
    }

    private final ImMessageDBBean ef(long r7, CharSequence r9, int r10) {
        String r0 = com.yy.hiyo.im.v.e(r7, com.yy.appbase.account.b.n());
        long r1 = System.currentTimeMillis();
        ImMessageDBBean r8 = com.yy.hiyo.im.base.data.f.F().K0(com.yy.appbase.account.b.n()).y0(true).B0(r0).i(1).E0(0).E(96).k(r9.toString()).m(r9).l(r10).I0(r7).j(r1).z0(r1).g();
        Intrinsics.checkNotNullExpressionValue(r8, "newInstance().uid(Accoun…dTime(sendTime).builder()");
        return r8;
    }

    private final com.yy.hiyo.im.l ff() {
        return (com.yy.hiyo.im.l) this.f.getValue();
    }

    private final boolean gf(long r7) {
        long r8 = d1.n("SHOW_PRIVACY_GUIDE_AT_" + r7, 0);
        long r0 = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis());
        com.yy.base.logger.m.l("IMViewModel", "PrivacyGuideVM hasShowGuideToday: showAt " + r8 + ", today " + r0, new Object[0]);
        if (r8 != r0) goto L6;
        return true;
    L6:
        return false;
    }

    private final void hf(ImMessageDBBean r4, com.yy.hiyo.im.base.d<com.yy.hiyo.im.base.s> r5) {
        if (r4 == null) goto L4;
        r4.setStatus(1);
        getMvpContext().A().nf(new com.yy.im.model.a(r4), true);
    L4:
        if (r5 == null) goto L7;
        r5.a(-1, "privacy disabled");
        return;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private final void m822if(long r5) {
        com.yy.base.logger.m.l("IMViewModel", "PrivacyGuideVM sendPrivacyGuideMsgLocal: toUid " + r5, new Object[0]);
        getMvpContext().A().nf(new com.yy.im.model.a(ef(Ye(), "", 1)), true);
        d1.x("SHOW_PRIVACY_GUIDE_AT_" + r5, TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis()));
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ff().d(this.g);
    }
}
