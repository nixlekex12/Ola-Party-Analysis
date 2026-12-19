package com.yy.hiyo.channel.plugins.multivideo.business.bottom;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.permission.helper.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.toast.h;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.component.bottombar.InputDialog;
import com.yy.hiyo.channel.component.bottombar.f;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.multivideo.MultiVideoPresenter;
import com.yy.hiyo.channel.plugins.multivideo.bottombar.g;
import com.yy.hiyo.channel.plugins.multivideo.business.seat.MultiVideoSeatPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.VoiceRoomBottomPresenter;
import com.yy.hiyo.mvp.base.callback.n;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MultiVideoBottomPresenter extends VoiceRoomBottomPresenter implements InputDialog.a {

    @Nullable
    private g O;
    private boolean P;

    @NotNull
    private final Runnable Q;

    public static final class a implements l.e {
        final /* synthetic */ MultiVideoBottomPresenter a;

        a(MultiVideoBottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void a(int r2, @Nullable String r3, @Nullable Exception r4) {
            m.d("BottomPresenter", "initCloseVideoBtnView onError errorCode:" + r2 + " errorTips:" + r3 + " 读取本地数据", new Object[0]);
            f r5 = MultiVideoBottomPresenter.tj(this.a);
            if ((r5 instanceof com.yy.hiyo.channel.plugins.multivideo.bottombar.f) == false) goto L5;
            com.yy.hiyo.channel.plugins.multivideo.bottombar.f r6 = (com.yy.hiyo.channel.plugins.multivideo.bottombar.f) r5;
        L6:
            if (r6 == null) goto L9;
            r6.setCloseVideoBtnVisible(new com.yy.hiyo.channel.plugins.multivideo.g(null).e());
            return;
        L9:
            return;
        L5:
            r6 = null;
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void b(@Nullable MyChannelControlConfig r5) {
            com.yy.hiyo.channel.plugins.multivideo.bottombar.f r2 = null;
            if (r5 == null) goto L9;
            m.l("BottomPresenter", "initCloseVideoBtnView onSuccess", new Object[0]);
            f r0 = MultiVideoBottomPresenter.tj(this.a);
            if ((r0 instanceof com.yy.hiyo.channel.plugins.multivideo.bottombar.f) == false) goto L7;
            r2 = (com.yy.hiyo.channel.plugins.multivideo.bottombar.f) r0;
        L7:
            if (r2 == null) goto L16;
            r2.setCloseVideoBtnVisible(r5.lowEndDevice);
            return;
        L16:
            return;
        L9:
            m.d("BottomPresenter", "initCloseVideoBtnView controlConfig is null 读取本地数据", new Object[0]);
            f r6 = MultiVideoBottomPresenter.tj(this.a);
            if ((r6 instanceof com.yy.hiyo.channel.plugins.multivideo.bottombar.f) == false) goto L12;
            com.yy.hiyo.channel.plugins.multivideo.bottombar.f r7 = (com.yy.hiyo.channel.plugins.multivideo.bottombar.f) r6;
        L13:
            if (r7 == null) goto L18;
            r7.setCloseVideoBtnVisible(new com.yy.hiyo.channel.plugins.multivideo.g(null).e());
            return;
        L18:
            return;
        L12:
            r7 = null;
            goto L13
        }
    }

    public MultiVideoBottomPresenter() {
        this.Q = new com.yy.hiyo.channel.plugins.multivideo.business.bottom.a(this);
    }

    private final boolean Aj() {
        return e0.h(getChannel().T2().H(com.yy.appbase.account.b.n()));
    }

    private final boolean Bj() {
        return e0.i(getChannel().T2().H(com.yy.appbase.account.b.n()));
    }

    private final void Ej(boolean r9) {
        ((MultiVideoPresenter) getPresenter(MultiVideoPresenter.class)).Cf(getChannel().T2().Eb(com.yy.appbase.account.b.n()), com.yy.appbase.account.b.n(), r9, true, null);
    }

    private static final void Ij(MultiVideoBottomPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Cj();
    }

    private final void Jj() {
        h.j(x0.k(R.string.teenager_age_limit_open_camera_tip), x0.b(R.color.error_toast_bg), 4000, 20, 0.0f, false);
    }

    private final void Kj() {
        ((MultiVideoPresenter) getPresenter(MultiVideoPresenter.class)).Af();
    }

    private final void Mj() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).isDestroy() == true) goto L30;
        f r0 = xg();
        if (r0 == null) goto L25;
        r0.j1(true);
        String r2 = x0.k(R.string.join_multi_video_room_tip);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.join_multi_video_room_tip)");
        r0.U4(r2);
        if (O8() == true) goto L18;
        r0.e5(true);
        if (((MultiVideoSeatPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(MultiVideoSeatPresenter.class)).nh() == true) goto L14;
    L16:
        r0.j1(true);
        return;
    L14:
        if (getChannel().getOwnerUid() == com.yy.appbase.account.b.n()) goto L16;
        r0.j1(false);
        return;
    L18:
        if (Bj() == false) goto L20;
        r0.e5(false);
        return;
    L20:
        String r3 = x0.k(R.string.btn_open);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.btn_open)");
        r0.U4(r3);
        f r1 = xg();
        if (r1 == null) goto L29;
        r1.e5(true);
        return;
    L29:
        return;
    L25:
        return;
    }

    private final boolean O8() {
        return th(com.yy.appbase.account.b.n());
    }

    private static final void Pj(MultiVideoBottomPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Mj();
    }

    public static /* synthetic */ void pj(Function0 r0, Boolean r1) {
        xj(r0, r1);
    }

    public static /* synthetic */ void qj(MultiVideoBottomPresenter r0) {
        Ij(r0);
    }

    public static /* synthetic */ void rj(MultiVideoBottomPresenter r0, Boolean r1) {
        zj(r0, r1);
    }

    public static /* synthetic */ void sj(MultiVideoBottomPresenter r0) {
        Pj(r0);
    }

    public static final /* synthetic */ f tj(MultiVideoBottomPresenter r0) {
        return r0.xg();
    }

    public static final /* synthetic */ void uj(MultiVideoBottomPresenter r0, boolean r1) {
        r0.Ej(r1);
    }

    public static final /* synthetic */ void vj(MultiVideoBottomPresenter r0) {
        r0.Kj();
    }

    private final void wj(final Function0<Unit> r3) {
        ((MultiVideoPresenter) getPresenter(MultiVideoPresenter.class)).gg(new d(r3));
    }

    private static final void xj(Function0 r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "$next");
        if (r2 == null) goto L8;
        r2.booleanValue();
        if (r2.booleanValue() == false) goto L9;
        r1.invoke();
        return;
    L9:
        return;
    }

    private static final void zj(final MultiVideoBottomPresenter r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L8;
        r2.booleanValue();
        if (r2.booleanValue() == false) goto L9;
        r1.wj(new MultiVideoBottomPresenter$handleClickJoin$2$1$1(r1));
        return;
    L9:
        return;
    }

    public final void Cj() {
        long r0 = System.currentTimeMillis();
        if ((r0 - d1.n("key_multi_video_close_video_tip", 0)) >= 86400000) goto L6;
        return;
    L6:
        if (isDestroyed() == true) goto L28;
        f r3 = xg();
        com.yy.hiyo.channel.plugins.multivideo.bottombar.f r5 = null;
        if ((r3 instanceof com.yy.hiyo.channel.plugins.multivideo.bottombar.f) == false) goto L10;
        com.yy.hiyo.channel.plugins.multivideo.bottombar.f r4 = (com.yy.hiyo.channel.plugins.multivideo.bottombar.f) r3;
    L11:
        boolean r6 = true;
        if (r4 != null) goto L14;
    L19:
        r6 = false;
    L20:
        if (r6 == false) goto L28;
        f r7 = xg();
        if ((r7 instanceof com.yy.hiyo.channel.plugins.multivideo.bottombar.f) == false) goto L24;
        r5 = (com.yy.hiyo.channel.plugins.multivideo.bottombar.f) r7;
    L24:
        if (r5 == null) goto L26;
        r5.v3();
    L26:
        d1.x("key_multi_video_close_video_tip", r0);
        return;
    L14:
        if (r4.getVisibility() != 0) goto L16;
        boolean r8 = true;
    L17:
        if (r8 != true) goto L19;
    L16:
        r8 = false;
        goto L17
    L10:
        r4 = null;
    L28:
        if (isDestroyed() == true) goto L32;
        u.X(this.Q, 1000);
        return;
    }

    public final void Dj(boolean r3) {
        com.yy.hiyo.channel.plugins.multivideo.bottombar.f r0 = null;
        if (r3 == false) goto L9;
        f r4 = xg();
        if ((r4 instanceof com.yy.hiyo.channel.plugins.multivideo.bottombar.f) == false) goto L7;
        r0 = (com.yy.hiyo.channel.plugins.multivideo.bottombar.f) r4;
    L7:
        if (r0 == null) goto L15;
        k.Y(r0);
        return;
    L15:
        return;
    L9:
        f r5 = xg();
        if ((r5 instanceof com.yy.hiyo.channel.plugins.multivideo.bottombar.f) == false) goto L12;
        r0 = (com.yy.hiyo.channel.plugins.multivideo.bottombar.f) r5;
    L12:
        if (r0 == null) goto L17;
        k.J(r0);
        return;
    }

    public final void Fj() {
        if (isDestroyed() == true) goto L11;
        f r0 = xg();
        if ((r0 instanceof com.yy.hiyo.channel.plugins.multivideo.bottombar.f) == false) goto L7;
        com.yy.hiyo.channel.plugins.multivideo.bottombar.f r1 = (com.yy.hiyo.channel.plugins.multivideo.bottombar.f) r0;
    L8:
        if (r1 == null) goto L12;
        r1.t3();
        return;
    L12:
        return;
    L7:
        r1 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Gg() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045525").p("function_id", "close_videoin_click"));
        Hj();
    }

    public final void Gj() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        l r1 = (l) r0.U(l.class);
        if (r1 == null) goto L9;
        r1.SJ(new a(this));
        return;
    L9:
        return;
    }

    public final void Hj() {
        LiveData<List<SeatItem>> r1 = ((MultiVideoSeatPresenter) getPresenter(MultiVideoSeatPresenter.class)).yh();
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.f() == null) goto L9;
        FragmentActivity r3 = getContext();
        List<SeatItem> r2 = r1.f();
        Intrinsics.e(r2);
        List r4 = r.U0(r2);
        List<Long> r0 = ((MultiVideoSeatPresenter) getPresenter(MultiVideoSeatPresenter.class)).lh();
        Intrinsics.checkNotNullExpressionValue(r0, "getPresenter(MultiVideoS…lass.java).videoMutedList");
        g r5 = new g(r3, r4, r0);
        this.O = r5;
        Intrinsics.e(r5);
        r5.setOnDialogListener(this);
        g r6 = this.O;
        Intrinsics.e(r6);
        r6.a0(ef());
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Ig() {
        gi();
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20045047").p("function_id", "guest_special_expression_click");
        if (C8() == true) goto L15;
        com.yy.hiyo.channel.base.service.e0 r1 = getChannel();
        boolean r2 = true;
        if (r1 == null) goto L11;
        com.yy.hiyo.channel.base.service.d1 r3 = r1.t3();
        if (r3 == null) goto L11;
        if (r3.N() != true) goto L11;
    L12:
        if (r2 == true) goto L15;
        String r4 = "2";
    L16:
        i.O(r0.p("clickers_role", r4));
        return;
    L11:
        r2 = false;
    L15:
        r4 = "1";
        goto L16
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Ih(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        if ((r2 instanceof com.yy.hiyo.channel.plugins.multivideo.bottombar.f) == false) goto L6;
        ci((f) r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Ji() {
        if (O8() == true) goto L7;
        f r0 = xg();
        if (r0 == null) goto L12;
        int r1 = 1;
    L10:
        r0.setInputView(r1);
        return;
    L12:
        return;
    L7:
        r0 = xg();
        if (r0 == null) goto L13;
        r1 = 0;
        goto L10
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.VoiceRoomBottomPresenter, com.yy.hiyo.channel.component.bottombar.BottomPresenter
    public void Kh(@Nullable FaceDbBean r4) {
        super.Kh(r4);
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20045047").p("function_id", "special_effect_expression_click");
        if (r4 == null) goto L5;
        String r5 = r4.getSvgaurl();
    L6:
        com.yy.yylite.commonbase.hiido.a r6 = r0.p(RemoteMessageConst.Notification.URL, r5);
        if (e0.i(getChannel().T2().H(com.yy.appbase.account.b.n())) == false) goto L9;
        String r1 = "1";
    L10:
        i.O(r6.p("mode", r1));
        return;
    L9:
        r1 = "0";
        goto L10
    L5:
        r5 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public boolean Le() {
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == true) goto L5;
        return false;
    L5:
        if (e0.i(getChannel().T2().H(com.yy.appbase.account.b.n())) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public void Lj() {
        f r0 = xg();
        if (r0 == null) goto L5;
        r0.setBgColor(R.drawable.bg_bottom_transparent);
    L5:
        f r1 = xg();
        if (r1 == null) goto L9;
        r1.q3(R.drawable.bg_4d000000_circle, false);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.VoiceRoomBottomPresenter, com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public boolean Na() {
        return false;
    }

    public final void Nj(@NotNull List<? extends SeatItem> r5) {
        Intrinsics.checkNotNullParameter(r5, "datas");
        f r0 = xg();
        if ((r0 instanceof com.yy.hiyo.channel.plugins.multivideo.bottombar.f) == false) goto L5;
        com.yy.hiyo.channel.plugins.multivideo.bottombar.f r1 = (com.yy.hiyo.channel.plugins.multivideo.bottombar.f) r0;
    L6:
        boolean r2 = true;
        if (r1 != null) goto L9;
    L11:
        r2 = false;
    L12:
        if (r2 == true) goto L14;
        return;
    L14:
        ArrayList r3 = new ArrayList();
        Iterator<T> r6 = r5.iterator();
    L16:
        if (r6.hasNext() == false) goto L21;
        SeatItem r4 = (SeatItem) r6.next();
        if (e0.i(r4.statusFlag) == false) goto L16;
        r3.add(r4);
        goto L16
    L21:
        if (r3.size() >= 4) goto L23;
        return;
    L23:
        u.X(this.Q, 1000);
        return;
    L9:
        if (r1.u3() != true) goto L11;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Og() {
        super.Og();
        com.yy.hiyo.channel.cbase.channelhiido.c r0 = com.yy.hiyo.channel.cbase.channelhiido.c.a;
        boolean r2 = false;
        if (C8() == true) goto L13;
        com.yy.hiyo.channel.base.service.e0 r1 = getChannel();
        if (r1 == null) goto L11;
        com.yy.hiyo.channel.base.service.d1 r3 = r1.t3();
        if (r3 == null) goto L11;
        if (r3.N() != true) goto L11;
        boolean r4 = true;
    L12:
        if (r4 == true) goto L13;
    L14:
        r0.n(r2);
        return;
    L11:
        r4 = false;
    L13:
        r2 = true;
        goto L14
    }

    public final void Oj(@NotNull List<? extends SeatItem> r2, @NotNull List<Long> r3) {
        Intrinsics.checkNotNullParameter(r2, "datas");
        Intrinsics.checkNotNullParameter(r3, "mutedDatas");
        g r0 = this.O;
        if (r0 == null) goto L6;
        r0.s3(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Pg() {
        if (O8() == false) goto L16;
        if (Bj() == false) goto L7;
        return;
    L7:
        if (getChannel().t().baseInfo.forbidAge == false) goto L11;
        Jj();
        return;
    L11:
        if (Aj() == false) goto L13;
        ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), x0.k(R.string.tips_open_video_forbid), 0);
    L14:
        com.yy.hiyo.channel.cbase.channelhiido.c.a.E();
        return;
    L13:
        wj(new MultiVideoBottomPresenter$handleClickJoin$1(this));
        goto L14
    L16:
        if (getChannel().t().dynamicInfo.mIsAllSeatLock == false) goto L22;
        if (getChannel().getOwnerUid() == com.yy.appbase.account.b.n()) goto L22;
        ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.string.tips_seat_had_locked);
        return;
    L22:
        if (((MultiVideoSeatPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(MultiVideoSeatPresenter.class)).nh() == false) goto L28;
        if (getChannel().getOwnerUid() == com.yy.appbase.account.b.n()) goto L28;
        m.d("BottomPresenter", "join isSeatFullWithLock", new Object[0]);
        ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), R.string.short_tips_seat_full);
        com.yy.hiyo.channel.cbase.channelhiido.c.a.d();
        return;
    L28:
        if (e.z(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()) == true) goto L30;
    L32:
        ((MultiVideoPresenter) getPresenter(MultiVideoPresenter.class)).hg(new c(this));
    L33:
        com.yy.hiyo.channel.cbase.channelhiido.c.a.d();
        return;
    L30:
        if (e.q(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()) == false) goto L32;
        Kj();
        goto L33
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Ui() {
        super.Ui();
        u.X(n.f(this, new b(this)), 100);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.VoiceRoomBottomPresenter, com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void initView() {
        super.initView();
        Lj();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void lh(@NotNull YYPlaceHolderView r3) {
        Intrinsics.checkNotNullParameter(r3, "container");
        f r0 = xg();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.multivideo.bottombar.MultiVideoBottomView");
        r3.c((com.yy.hiyo.channel.plugins.multivideo.bottombar.f) r0);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    @NotNull
    protected f oh() {
        return new com.yy.hiyo.channel.plugins.multivideo.bottombar.f(getContext());
    }

    @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.a
    public void r8(int r4, @NotNull SeatItem r5) {
        Intrinsics.checkNotNullParameter(r5, "item");
        boolean r0 = ((MultiVideoSeatPresenter) getPresenter(MultiVideoSeatPresenter.class)).lh().contains(Long.valueOf(r5.uid));
        MultiVideoSeatPresenter r6 = (MultiVideoSeatPresenter) getPresenter(MultiVideoSeatPresenter.class);
        if (r0 == false) goto L5;
        r6.zh(r5.uid);
    L6:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045525").p("function_id", "close_videopage_click"));
        return;
    L5:
        r6.th(r5.uid);
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        super.ta(r2);
        if (this.P == false) goto L6;
        Gj();
        return;
    }

    public final void yj() {
        this.P = true;
        Gj();
    }
}
