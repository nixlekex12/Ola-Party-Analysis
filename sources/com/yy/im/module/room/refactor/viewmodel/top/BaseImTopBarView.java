package com.yy.im.module.room.refactor.viewmodel.top;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a0;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.im.n;
import com.yy.hiyo.im.q;
import com.yy.hiyo.im.r;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.IMViewModel;
import com.yy.im.module.room.SingleUserIMTitleLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class BaseImTopBarView extends IMViewModel {

    @NotNull
    public static final a g = null;

    @Nullable
    private SingleUserIMTitleLayout f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public BaseImTopBarView() {
    }

    public static /* synthetic */ void bf(BaseImTopBarView r0, View r1) {
        nf(r0, r1);
    }

    public static /* synthetic */ void cf() {
        jf();
    }

    public static /* synthetic */ void df(BaseImTopBarView r0, SingleUserIMTitleLayout r1, View r2) {
        lf(r0, r1, r2);
    }

    public static /* synthetic */ void ef(BaseImTopBarView r0) {
        wf(r0);
    }

    public static /* synthetic */ void ff(BaseImTopBarView r0, View r1) {
        pf(r0, r1);
    }

    public static /* synthetic */ void gf(BaseImTopBarView r0, View r1) {
        mf(r0, r1);
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private final void m824if() {
        getMvpContext().Y().ff(new com.yy.im.module.room.refactor.viewmodel.top.a());
        com.yy.im.chatim.ui.c.a.a(getMvpContext().i(), false, 1, null);
        if (getMvpContext().Q().B() == false) goto L6;
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.MSG_IM_RETURN_TO_WEMMEET;
        r0.obj = "pop_ups";
        v.r().v(r0);
        getMvpContext().Q().g0(false);
        return;
    }

    private static final void jf() {
    }

    private static final void lf(BaseImTopBarView r0, SingleUserIMTitleLayout r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$this_apply");
        r0.getMvpContext().y().Af();
        Context r3 = r1.getContext();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.app.Activity");
        a0.a((Activity) r3);
        if (r0.getMvpContext().p().tg() == true) goto L6;
        r0.uf();
        return;
    }

    private static final void mf(BaseImTopBarView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.getMvpContext().u().D(r2.Ye(), 7);
    }

    private static final void nf(BaseImTopBarView r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.getMvpContext().u().D(r2.Ye(), 7);
    }

    private static final void pf(BaseImTopBarView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.getMvpContext().Y().qf();
    }

    private static final void wf(BaseImTopBarView r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.hiyo.im.base.m r0 = n.a.u(r4.Ye(), false);
        ((r) r4.getServiceManager().U(r.class)).wx().a(r0, null);
    }

    @Nullable
    public SingleUserIMTitleLayout hf() {
        return this.f;
    }

    public void kf(@Nullable final SingleUserIMTitleLayout r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        xf(r2);
        r2.setImContext(getMvpContext());
        r2.setOnBackButtonClickListener(new c(this, r2));
        r2.setOnTargetUserAvatarClickListener(new d(this));
        r2.setOnTargetUserNameClickListener(new e(this));
        r2.setSettingClickListener(new f(this));
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        vf((IMContext) r1);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onLeaveRoom() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        z.i().l(y.b(q.h, Long.valueOf(Ye())));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        z.i().l(y.b(q.g, Long.valueOf(Ye())));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onWindowDestroy() {
    }

    public final void qf() {
        com.yy.base.logger.m.l("BaseImTopBarView", "leaveRoomByBack", new Object[0]);
        m824if();
    }

    public void rf() {
        qf();
    }

    public void sf() {
    }

    public final void tf() {
        rf();
    }

    public final void uf() {
        getMvpContext().u().G0();
        rf();
    }

    public void vf(@NotNull IMContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
        u.q(new b(this));
    }

    public void xf(@Nullable SingleUserIMTitleLayout r1) {
        this.f = r1;
    }

    public final void yf(@Nullable String r2) {
        if (r2 == null) goto L7;
        SingleUserIMTitleLayout r0 = hf();
        if (r0 == null) goto L8;
        r0.f4(r2);
        return;
    L8:
        return;
    }

    public final void zf(@NotNull UserInfoKS r2) {
        Intrinsics.checkNotNullParameter(r2, "mTargetUserInfo");
        SingleUserIMTitleLayout r0 = hf();
        if (r0 == null) goto L6;
        r0.j4(r2);
        return;
    }
}
