package com.yy.hiyo.channel.component.action;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.ActionItemData;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.service.s1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.base.revenue.ad.AdModuleData;
import com.yy.hiyo.wallet.base.revenue.ad.Motion3dExpandData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import net.ihago.money.api.dressup.EUri;
import net.ihago.money.api.dressup.NotifyUserDressing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class VirtualGameActionPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements c {

    @NotNull
    public static final a m = null;

    @Nullable
    private h h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;

    @NotNull
    private final List<d> j;

    @Nullable
    private ActionItemData k;

    @NotNull
    private final com.yy.hiyo.proto.callback.f<NotifyUserDressing> l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.proto.callback.f<NotifyUserDressing> {
        final /* synthetic */ VirtualGameActionPresenter a;

        b(VirtualGameActionPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull NotifyUserDressing r8) {
            Intrinsics.checkNotNullParameter(r8, "notify");
            if (r8.uri != EUri.URI_KTV_MOTION) goto L9;
            m.l("VirtualGameActionPresenter", "mActionNotify uid:" + r8.motion.from_uid.uid + " id:" + r8.motion.item.id, new Object[0]);
            if (this.a.isDestroyed() == false) goto L7;
            return;
        L7:
            IGamePlayPresenter r1 = (IGamePlayPresenter) ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getPresenter(IGamePlayPresenter.class);
            Long r0 = r8.motion.from_uid.uid;
            Intrinsics.checkNotNullExpressionValue(r0, "notify.motion.from_uid.uid");
            long r2 = r0.longValue();
            Long r3 = r8.motion.item.id;
            Intrinsics.checkNotNullExpressionValue(r3, "notify.motion.item.id");
            long r4 = r3.longValue();
            Integer r9 = r8.motion.item.category;
            Intrinsics.checkNotNullExpressionValue(r9, "notify.motion.item.category");
            r1.playAction(r2, r4, r9.intValue());
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.dressup";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((NotifyUserDressing) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        m = new a(null);
    }

    public VirtualGameActionPresenter() {
        this.i = new com.yy.base.event.kvo.helper.a(this);
        this.j = new ArrayList();
        b r0 = new b(this);
        this.l = r0;
        r.o().B(r0);
    }

    public static /* synthetic */ void jf(VirtualGameActionPresenter r0, Boolean r1) {
        pf(r0, r1);
    }

    public static /* synthetic */ void kf(VirtualGameActionPresenter r0, ActionItemData r1, ActionItemData r2, Boolean r3) {
        mf(r0, r1, r2, r3);
    }

    private static final void mf(VirtualGameActionPresenter r5, ActionItemData r6, ActionItemData r7, Boolean r8) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$this_apply");
        if (r5.isDestroyed() == false) goto L5;
        return;
    L5:
        m.l("VirtualGameActionPresenter", "onClickItem:" + r6.getId() + " select:" + r6.getSelect(), new Object[0]);
        Iterator<T> r9 = r5.getChannel().M2().Hc().iterator();
    L7:
        if (r9.hasNext() == false) goto L13;
        ActionItemData r10 = (ActionItemData) r9.next();
        if (r7.getId() != r10.getId()) goto L11;
        int r0 = 1;
    L12:
        r10.setSelect(r0);
        goto L7
    L11:
        r0 = 0;
        goto L12
    L13:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.g4(String.valueOf(r7.getId()));
    }

    private final void nf(boolean r7) {
        m.l("VirtualGameActionPresenter", "doRandomAction", new Object[0]);
        if ((!getChannel().M2().j8().isEmpty()) == false) goto L8;
        int r1 = Random.Default.nextInt(getChannel().M2().j8().size());
        if (r1 >= getChannel().M2().j8().size()) goto L7;
        ActionItemData r2 = getChannel().M2().j8().get(r1);
        m.l("VirtualGameActionPresenter", "doRandomAction id:" + r2.getId(), new Object[0]);
        getChannel().M2().v1(r2, r7, new j(this));
        return;
    L7:
        m.d("VirtualGameActionPresenter", "do random action randomIndex error:" + r1, new Object[0]);
        return;
    L8:
        m.d("VirtualGameActionPresenter", "no random action", new Object[0]);
    }

    private static final void pf(VirtualGameActionPresenter r5, Boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.hiyo.channel.cbase.channelhiido.a.a.T4();
        Iterator<T> r7 = r5.getChannel().M2().Hc().iterator();
    L4:
        if (r7.hasNext() == false) goto L10;
        ActionItemData r8 = (ActionItemData) r7.next();
        if (r8.getId() != (-1)) goto L8;
        int r0 = 1;
    L9:
        r8.setSelect(r0);
        goto L4
    L8:
        r0 = 0;
        goto L9
    }

    private final void rf(String r4, String r5) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gesture_click").p("gesture_id", r4).p("room_id", r5));
    }

    private final void tf() {
        if ((!getChannel().M2().Hc().isEmpty()) == false) goto L34;
        List<Motion3dExpandData> r0 = ((com.yy.hiyo.wallet.base.revenue.ad.c) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.revenue.ad.c.class)).getData().getMotions();
        List<ActionItemData> r2 = getChannel().M2().Hc();
        Iterator<T> r3 = r2.iterator();
    L6:
        if (r3.hasNext() == false) goto L20;
        ActionItemData r4 = (ActionItemData) r3.next();
        Iterator<T> r5 = r0.iterator();
    L9:
        if (r5.hasNext() == false) goto L16;
        Object r6 = r5.next();
        if (r4.getId() != ((Motion3dExpandData) r6).getReward().reward_id.intValue()) goto L13;
        boolean r7 = true;
    L14:
        if (r7 == false) goto L9;
    L17:
        Motion3dExpandData r8 = (Motion3dExpandData) r6;
        if (r8 == null) goto L6;
        r4.setMotionAdExpand(r8);
        goto L6
    L13:
        r7 = false;
        goto L14
    L16:
        r6 = null;
        goto L17
    L20:
        h r1 = this.h;
        if (r1 == null) goto L35;
        r1.setListData(r2);
        return;
    L35:
        return;
    }

    @Override // com.yy.hiyo.channel.component.action.c
    @Nullable
    public ActionItemData Ec() {
        return this.k;
    }

    @Override // com.yy.hiyo.channel.component.action.c
    public void P8(@Nullable final ActionItemData r8) {
        h r0 = this.h;
        if (r0 == null) goto L5;
        r0.d0(r8);
    L5:
        this.k = r8;
        boolean r1 = m1(r8);
        if (r1 == false) goto L11;
        if (r8 == null) goto L9;
        Long r2 = Long.valueOf(r8.getId());
    L10:
        rf(String.valueOf(r2), e());
        goto L11
    L9:
        r2 = null;
    L11:
        boolean r3 = false;
        if (r8 != null) goto L14;
    L16:
        if (r3 == false) goto L18;
        nf(r1);
        return;
    L18:
        if (r8 == null) goto L22;
        getChannel().M2().v1(r8, r1, new i(this, r8, r8));
        return;
    L22:
        return;
    L14:
        if (r8.getId() != (-1)) goto L16;
        r3 = true;
        goto L16
    }

    public final void lf(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        if (this.j.contains(r2) == true) goto L6;
        this.j.add(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.action.c
    public void loadAd() {
        ActionItemData r0 = this.k;
        Long r1 = null;
        if (r0 == null) goto L7;
        Motion3dExpandData r2 = r0.getMotionAdExpand();
        if (r2 == null) goto L7;
        com.yy.hiyo.wallet.base.revenue.ad.a r3 = r2.getAd();
    L8:
        if (r3 == null) goto L10;
        com.yy.hiyo.wallet.base.revenue.ad.c.a.c((com.yy.hiyo.wallet.base.revenue.ad.c) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.revenue.ad.c.class), r3, null, 2, null);
        return;
    L10:
        StringBuilder r4 = new StringBuilder();
        r4.append("loadAd error id:");
        ActionItemData r5 = this.k;
        if (r5 == null) goto L13;
        r1 = Long.valueOf(r5.getId());
    L13:
        r4.append(r1);
        r4.append(' ');
        m.l("VirtualGameActionPresenter", r4.toString(), new Object[0]);
        return;
    L7:
        r3 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.action.c
    public boolean m1(@Nullable ActionItemData r2) {
        s1 r0 = getChannel().M2();
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.m1(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.h = null;
        this.i.a();
        this.j.clear();
        r.o().S(this.l);
    }

    public final void qf(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        if (this.j.contains(r2) == false) goto L6;
        this.j.remove(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.action.c
    public void s4() {
        this.h = null;
        this.i.a();
        Iterator<T> r0 = getChannel().M2().Hc().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((ActionItemData) r0.next()).setSelect(0);
        goto L4
    L6:
        Iterator<T> r1 = this.j.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        ((d) r1.next()).onHide();
        goto L8
    }

    public final void sf() {
        if (this.h != null) goto L5;
        this.h = new h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), this);
    L5:
        h r1 = this.h;
        if (r1 == null) goto L8;
        r1.b0(ef(), (com.yy.hiyo.channel.cbase.context.c) getMvpContext());
    L8:
        this.i.d(getChannel().M2().a());
        this.i.d(((com.yy.hiyo.wallet.base.revenue.ad.c) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.revenue.ad.c.class)).getData());
        com.yy.hiyo.wallet.base.revenue.ad.c.a.a((com.yy.hiyo.wallet.base.revenue.ad.c) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.revenue.ad.c.class), e(), null, 2, null);
        getChannel().M2().n5();
    }

    @KvoMethodAnnotation(name = "key_ad_3d_revenue_motion", sourceClass = AdModuleData.class)
    public final void updateAdList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        tf();
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_action_list", sourceClass = Party3dData.class)
    public final void updateList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        tf();
    }
}
