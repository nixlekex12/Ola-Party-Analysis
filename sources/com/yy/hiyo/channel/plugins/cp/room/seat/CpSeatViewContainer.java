package com.yy.hiyo.channel.plugins.cp.room.seat;

import android.animation.AnimatorSet;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.cp.room.panel.CpPanelPresenter;
import com.yy.hiyo.cp.base.bean.CpModuleData;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CpSeatViewContainer extends YYConstraintLayout {

    @NotNull
    public static final a n = null;

    @NotNull
    private final h d;

    @NotNull
    private final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> f;

    @NotNull
    private final com.yy.hiyo.channel.plugins.cp.databinding.c g;
    private boolean h;
    private int i;

    @NotNull
    private final com.yy.base.event.kvo.helper.a j;

    @NotNull
    private final j k;

    @NotNull
    private final j l;

    @NotNull
    private final j m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        n = new a(null);
    }

    public CpSeatViewContainer(@NotNull Context r5, @NotNull h r6, @NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "callback");
        Intrinsics.checkNotNullParameter(r7, "mvpContext");
        super(r5);
        this.d = r6;
        this.f = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.cp.databinding.c r10 = com.yy.hiyo.channel.plugins.cp.databinding.c.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…SeatViewBinding::inflate)");
        this.g = r10;
        this.i = w0.d(100);
        com.yy.base.event.kvo.helper.a r11 = new com.yy.base.event.kvo.helper.a(this);
        this.j = r11;
        this.k = k.b(new CpSeatViewContainer$becomeCpAnim$2(this));
        this.l = k.b(new CpSeatViewContainer$showAnim$2(this));
        this.m = k.b(new CpSeatViewContainer$unCpAnim$2(this));
        setClipChildren(false);
        setClipToPadding(false);
        r10.g.setMRoomPageContext(this.f);
        r10.h.setMRoomPageContext(this.f);
        this.i = (int) (((double) a1.f().m()) * 0.162d);
        YYTextView r12 = r10.f;
        FontUtils.FontType r0 = FontUtils.FontType.ROBOTO_BOLD;
        FontUtils.d(r12, FontUtils.b(r0));
        FontUtils.d(r10.i, FontUtils.b(r0));
        r11.d(((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).Iq());
        r10.i.setOnClickListener(new f(this));
        CpSeatItemView r13 = r10.g;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r14 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r10 = com.yy.hiyo.channel.plugins.cp.databinding.c.b(r14, this);
        goto L7
    }

    private final void B3() {
        if (this.f.isDestroy() == false) goto L5;
        return;
    L5:
        YYConstraintLayout r0 = this.g.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.inviteBg");
        com.yy.weight.extensions.k.J(r0);
        if (this.h == false) goto L8;
        return;
    L8:
        this.h = true;
        getBecomeCpAnim().start();
        m.l("CpSeatViewContainer", "startCpAnim", new Object[0]);
    }

    private final void D3() {
        if (this.f.isDestroy() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.cp.base.bean.a r0 = ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).Iq().getCpInfo();
        if (r0 == null) goto L22;
        com.yy.hiyo.channel.base.service.j r1 = this.d.getChannel();
        if (r1 == null) goto L24;
        h1 r2 = r1.T2();
        if (r2 == null) goto L25;
        List<Long> r3 = r2.d6();
        if (r3 != null) goto L14;
        return;
    L14:
        if (r0.e() <= 0) goto L22;
        if (r0.k() <= 0) goto L22;
        if (r3.contains(Long.valueOf(r0.e())) == false) goto L22;
        if (r3.contains(Long.valueOf(r0.k())) == false) goto L22;
        B3();
        return;
    L25:
        return;
    L24:
        return;
    L22:
        y3();
    }

    private final AnimatorSet getBecomeCpAnim() {
        return (AnimatorSet) this.k.getValue();
    }

    private final AnimatorSet getShowAnim() {
        return (AnimatorSet) this.l.getValue();
    }

    private final AnimatorSet getUnCpAnim() {
        return (AnimatorSet) this.m.getValue();
    }

    public static /* synthetic */ void r3(CpSeatViewContainer r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(CpSeatViewContainer r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.z3();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.cp.databinding.c t3(CpSeatViewContainer r0) {
        return r0.g;
    }

    public static final /* synthetic */ int u3(CpSeatViewContainer r0) {
        return r0.i;
    }

    public static final /* synthetic */ void v3(CpSeatViewContainer r0, int r1) {
        r0.i = r1;
    }

    private final void y3() {
        if (this.f.isDestroy() == false) goto L5;
        return;
    L5:
        ((CpPanelPresenter) this.f.getPresenter(CpPanelPresenter.class)).kf();
        if (this.g.h.getUid() <= 0) goto L21;
        if (this.g.g.getUid() <= 0) goto L21;
        if (com.yy.appbase.account.b.n() != this.g.h.getUid()) goto L12;
    L13:
        long r0 = com.yy.appbase.account.b.n();
        long r5 = this.g.h.getUid();
        YYView r1 = this.g.b;
        if (r0 != r5) goto L16;
        r1.setRotationY(180.0f);
    L17:
        this.g.f.setText(x0.k(R.string.short_tips_send_cp_gift_guide));
        YYTextView r2 = this.g.i;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.sendTv");
        com.yy.weight.extensions.k.Y(r2);
        if (this.g.d.getVisibility() == 0) goto L33;
    L30:
        YYConstraintLayout r3 = this.g.d;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.inviteBg");
        com.yy.weight.extensions.k.Y(r3);
        getShowAnim().start();
        return;
    L33:
        return;
    L16:
        r1.setRotationY(0.0f);
        goto L17
    L12:
        if (com.yy.appbase.account.b.n() == this.g.g.getUid()) goto L13;
    L21:
        if (this.f.getChannel().t3().O(com.yy.appbase.account.b.n()) == true) goto L27;
        if (this.f.getChannel().t3().N() == true) goto L27;
        if (this.f.getChannel().t3().J() == true) goto L27;
    L31:
        YYConstraintLayout r4 = this.g.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.inviteBg");
        com.yy.weight.extensions.k.J(r4);
        return;
    L27:
        if (this.g.h.getUid() > 0) goto L31;
        this.g.f.setText(x0.k(R.string.short_tips_invite_cp));
        this.g.b.setRotationY(0.0f);
        YYTextView r6 = this.g.i;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.sendTv");
        com.yy.weight.extensions.k.E(r6);
        if (this.g.d.getVisibility() != 0) goto L30;
    }

    private final void z3() {
        if (this.g.h.getUid() > 0) goto L5;
        return;
    L5:
        if (this.g.g.getUid() <= 0) goto L21;
        ShowGiftPanelParam r0 = new ShowGiftPanelParam(29);
        List<Integer> r1 = ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).Iq().getCpGiftList();
        if (r1 == null) goto L13;
        Integer r2 = (Integer) r.j0(r1);
        if (r2 == null) goto L13;
        r0.setPropId(r2.intValue());
    L13:
        if (this.g.h.getUid() != com.yy.appbase.account.b.n()) goto L16;
        r0.setSelectedUid(r.r(new Long[]{Long.valueOf(this.g.g.getUid())}));
    L16:
        if (this.g.g.getUid() != com.yy.appbase.account.b.n()) goto L18;
        r0.setSelectedUid(r.r(new Long[]{Long.valueOf(this.g.h.getUid())}));
    L18:
        ((IRevenueToolsModulePresenter) this.f.getPresenter(IRevenueToolsModulePresenter.class)).zf(r0);
        return;
    }

    public final void C3() {
        if (this.f.isDestroy() == false) goto L6;
        return;
    L6:
        if (this.h == true) goto L8;
        return;
    L8:
        this.h = false;
        getUnCpAnim().start();
        m.l("CpSeatViewContainer", "startUnCpAnim", new Object[0]);
    }

    public final void W7(int r2, @NotNull SeatItem r3) {
        Intrinsics.checkNotNullParameter(r3, "seatItem");
        CpSeatItemView r4 = w3(r2);
        if (r4 == null) goto L6;
        r4.setData(r3);
        return;
    }

    public final void destroy() {
        this.g.h.destroy();
        this.g.g.destroy();
        this.j.a();
    }

    @NotNull
    public final h getCallback() {
        return this.d;
    }

    @NotNull
    public final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> getMvpContext() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void la(@Nullable List<? extends SeatItem> r4) {
        if (r4 == null) goto L10;
        int r0 = 0;
        Iterator<T> r5 = r4.iterator();
    L5:
        if (r5.hasNext() == false) goto L10;
        Object r1 = r5.next();
        int r2 = r0 + 1;
        if (r0 >= 0) goto L9;
        r.v();
    L9:
        W7(r0, (SeatItem) r1);
        r0 = r2;
    L10:
        D3();
    }

    @KvoMethodAnnotation(name = "kvo_cp_info", sourceClass = CpModuleData.class)
    public final void onCpInfoUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        D3();
    }

    public final void setOnSeatItemListener(@NotNull com.yy.hiyo.channel.component.seat.k.a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.g.g.setOnSeatItemListener(r2);
        this.g.h.setOnSeatItemListener(r2);
    }

    @Nullable
    public final CpSeatItemView w3(int r2) {
        if (r2 != 0) goto L6;
        return this.g.g;
    L6:
        if (r2 == 1) goto L8;
        return null;
    L8:
        return this.g.h;
    }
}
