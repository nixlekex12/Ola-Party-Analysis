package com.yy.im.module.room.refactor.viewmodel;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.g1;
import com.yy.base.utils.x0;
import com.yy.im.chatim.IMViewModel;
import com.yy.im.module.room.SubscribeView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImSubscribeVM extends IMViewModel implements com.yy.im.module.room.refactor.callback.d {

    @Nullable
    private SubscribeView f;

    public ImSubscribeVM() {
    }

    private final void bf() {
        UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(Ye());
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IUserInfoServ… .getUserInfo(mTargetUid)");
        String r1 = r0.nick;
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        getMvpContext().D().Ef(x0.l(R.string.im_subscribe_tip, new Object[]{r1}));
    }

    private final boolean cf() {
        return g1.a.e(Xe(), "im_subscribe" + Ye(), 0).getBoolean("ShowSubscribe", true);
    }

    private final void df() {
        getMvpContext().D().Ff(0.0f);
        SubscribeView r0 = this.f;
        if (r0 == null) goto L6;
        r0.lc();
        return;
    }

    private final void ff() {
        if (cf() == false) goto L8;
        getMvpContext().D().Ff(60.0f);
        getMvpContext().r().mg();
        SubscribeView r0 = this.f;
        if (r0 == null) goto L9;
        r0.uc();
        return;
    L9:
        return;
    }

    @Override // com.yy.im.module.room.refactor.callback.d
    public void L3() {
    }

    @Override // com.yy.im.module.room.refactor.callback.d
    public void Q4(boolean r2) {
        df();
        bf();
        getMvpContext().r().Rf();
        if (r2 == false) goto L6;
        com.yy.hiyo.im.session.base.report.a.a.a();
        return;
    }

    public final void ef(@Nullable String r3) {
        if (r3 == null) goto L7;
        SubscribeView r0 = this.f;
        if (r0 == null) goto L7;
        r0.setSubscribeDescText(r3);
    L7:
        if (((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(Ye()).isFollow() == true) goto L12;
        getMvpContext().D().Ff(60.0f);
        getMvpContext().r().mg();
        SubscribeView r4 = this.f;
        if (r4 == null) goto L11;
        r4.uc();
    L11:
        com.yy.hiyo.im.session.base.report.a.a.c();
        return;
    L12:
        df();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        SubscribeView r0 = this.f;
        if (r0 == null) goto L6;
        r0.onDestroy();
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        SubscribeView r0 = this.f;
        if (r0 == null) goto L6;
        r0.qc();
        return;
    }

    @Override // com.yy.im.module.room.refactor.callback.d
    public void x3(@NotNull RelationInfo r6) {
        Intrinsics.checkNotNullParameter(r6, "status");
        if (r6.getUid() == Ye()) goto L5;
        return;
    L5:
        if (r6.isFollow() == true) goto L7;
        ff();
        return;
    L7:
        df();
    }
}
