package com.yy.im.module.room.refactor.viewmodel;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.IMViewModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ImOfficialVM extends IMViewModel {

    @NotNull
    public static final a f = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.service.callback.d {
        final /* synthetic */ ImOfficialVM a;

        b(ImOfficialVM r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r1) {
            if (r1 == false) goto L5;
            ImOfficialVM.bf(this.a);
            return;
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
        }
    }

    static {
        f = new a(null);
    }

    public ImOfficialVM() {
    }

    public static final /* synthetic */ void bf(ImOfficialVM r0) {
        r0.df();
    }

    private final void df() {
        com.yy.im.model.a r0 = com.yy.im.module.room.utils.b.g(Ye());
        Intrinsics.checkNotNullExpressionValue(r0, "generateHagoOfficialTipData(mTargetUid)");
        getMvpContext().A().nf(r0, false);
    }

    private final void ef(long r3) {
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).Qt(r3, new b(this));
    }

    public void cf(@NotNull IMContext r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.onInit(r3);
        com.yy.base.logger.m.l("ImOfficialVM", "onInit", new Object[0]);
        ef(Ye());
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        cf((IMContext) r1);
    }
}
