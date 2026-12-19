package com.yy.hiyo.channel.component.familygroup.panel;

import android.view.View;
import androidx.lifecycle.LiveData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.w;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.z;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.f0;
import com.yy.hiyo.channel.base.service.familypartyactivity.FamilyPartyModuleData;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.familygroup.FamilyNoticeType;
import com.yy.hiyo.channel.component.familygroup.views.FamilyLuckyBagToastLayout;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.family.FamilyCallStart;
import net.ihago.money.api.familyparty.Act;
import net.ihago.money.api.familyparty.ActStatus;
import net.ihago.money.api.familyparty.FamilyInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FamilyEntrancePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a m = null;

    @Nullable
    private YYPlaceHolderView h;

    @Nullable
    private FamilyEntranceLayout i;

    @Nullable
    private FamilyLuckyBagToastLayout j;

    @Nullable
    private MyJoinChannelItem k;

    @NotNull
    private final kotlin.j l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements y.c {
        final /* synthetic */ FamilyEntrancePresenter a;

        b(FamilyEntrancePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r2, @Nullable ChannelDetailInfo r3) {
            if (this.a.isDestroyed() == false) goto L6;
            com.yy.base.logger.m.d("FamilyEntrancePresenter", "on destroy when resp back!!!!", new Object[0]);
            return;
        L6:
            FamilyEntrancePresenter.pf(this.a);
        }
    }

    public static final class c implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ FamilyEntrancePresenter a;

        c(FamilyEntrancePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1.booleanValue(), r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.base.logger.m.l("FamilyEntrancePresenter", "entry", new Object[0]);
        }

        public void a(boolean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (this.a.isDestroyed() == false) goto L6;
            com.yy.base.logger.m.d("FamilyEntrancePresenter", "fetchCommonConfig back when has destroy!!!", new Object[0]);
            return;
        L6:
            if (r2 == false) goto L9;
            FamilyEntrancePresenter.mf(this.a);
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.appbase.callback.b<MyJoinChannelItem> {
        final /* synthetic */ FamilyEntrancePresenter a;

        d(FamilyEntrancePresenter r1) {
            this.a = r1;
        }

        private final void a(MyJoinChannelItem r7) {
            com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            ArrayList<MyJoinChannelItem> r1 = null;
            if (r0 == null) goto L5;
            r1 = r0.s7(null, false);
        L5:
            if (r1 == null) goto L15;
            FamilyEntrancePresenter r2 = this.a;
            Iterator<T> r3 = r1.iterator();
        L8:
            if (r3.hasNext() == false) goto L23;
            MyJoinChannelItem r4 = (MyJoinChannelItem) r3.next();
            EnterParam r5 = EnterParam.of(r4.cid).V();
            if (r5 == null) goto L8;
            if (Intrinsics.c(r4.cid, r7.cid) == false) goto L8;
            FamilyEntrancePresenter.lf(r2, r5, r4.unreadMsgNum, r7);
            goto L8
        L23:
            return;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(MyJoinChannelItem r1, Object[] r2) {
            b(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.d("FamilyEntrancePresenter", "errCode:" + r2 + ", msg:" + r3, new Object[0]);
        }

        public void b(@Nullable MyJoinChannelItem r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            boolean r1 = false;
            if (this.a.isDestroyed() == false) goto L6;
            com.yy.base.logger.m.d("FamilyEntrancePresenter", "has destroy!!!", new Object[0]);
            return;
        L6:
            if (r5 == null) goto L8;
            String r7 = r5.cid;
        L9:
            if (r7 != null) goto L11;
            r7 = "";
        L11:
            com.yy.base.logger.m.l("FamilyEntrancePresenter", "getMyJoinedFamilyChannel cid:" + r7, new Object[0]);
            if (r5 == null) goto L21;
            String r0 = r5.cid;
            if (r0 == null) goto L21;
            if (r0.length() <= 0) goto L18;
            boolean r2 = true;
        L19:
            if (r2 != true) goto L21;
            r1 = true;
            goto L21
        L18:
            r2 = false;
        L21:
            if (r1 == false) goto L27;
            FamilyEntrancePresenter.rf(this.a, r5);
            if (this.a.getChannel().x().z0() == true) goto L25;
            FamilyEntrancePresenter.qf(this.a, "channl_my_family_entry_show");
        L25:
            a(r5);
            return;
        L27:
            return;
        L8:
            r7 = null;
            goto L9
        }
    }

    static {
        m = new a(null);
    }

    public FamilyEntrancePresenter() {
        this.l = kotlin.k.b(new FamilyEntrancePresenter$mKvoBinder$2(this));
    }

    private static final void Af(final FamilyEntrancePresenter r4, f0 r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r5 == null) goto L7;
        androidx.lifecycle.t<com.yy.hiyo.channel.base.bean.family.b> r0 = r5.l9();
        if (r0 == null) goto L7;
        r0.j(r4.mo770getLifeCycleOwner(), new i(r4));
    L7:
        if (r5 == null) goto L9;
        r5.sM();
    L9:
        if (r5 == null) goto L14;
        LiveData<com.yy.appbase.eventobserver.a<String>> r1 = r5.Cl();
        if (r1 == null) goto L14;
        r1.j(r4.mo770getLifeCycleOwner(), new com.yy.appbase.eventobserver.b(new FamilyEntrancePresenter$initObserve$1$2(r4)));
    L14:
        if (r4.getChannel().v().entry == 130) goto L19;
        if (r5 == null) goto L19;
        LiveData<com.yy.appbase.eventobserver.a<FamilyCallStart>> r2 = r5.s3();
        if (r2 == null) goto L19;
        r2.j(r4.mo770getLifeCycleOwner(), new com.yy.appbase.eventobserver.b(new FamilyEntrancePresenter$initObserve$1$3(r4)));
    L19:
        if (r5 == null) goto L23;
        LiveData<com.yy.appbase.eventobserver.a<Boolean>> r3 = r5.yF();
        if (r3 == null) goto L23;
        r3.j(r4.mo770getLifeCycleOwner(), new com.yy.appbase.eventobserver.b(new FamilyEntrancePresenter$initObserve$1$4(r4)));
    L23:
        if (r5 == null) goto L28;
        LiveData<com.yy.appbase.eventobserver.a<Boolean>> r6 = r5.Of();
        if (r6 == null) goto L29;
        r6.j(r4.mo770getLifeCycleOwner(), new com.yy.appbase.eventobserver.b(new FamilyEntrancePresenter$initObserve$1$5(r4)));
        return;
    L29:
        return;
    }

    private static final void Bf(FamilyEntrancePresenter r3, com.yy.hiyo.channel.base.bean.family.b r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 == null) goto L5;
        String r0 = r4.toString();
    L6:
        com.yy.base.logger.m.b("FamilyEntrancePresenter", r0, new Object[0]);
        FamilyEntranceLayout r5 = r3.i;
        if (r5 == null) goto L10;
        r5.setCurrentLuckyBagActivity(r4);
        return;
    L10:
        return;
    L5:
        r0 = null;
        goto L6
    }

    private final void Cf(String r2) {
        Df(r2, null);
    }

    private final void Df(String r3, Map<String, String> r4) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20043981").p("function_id", r3);
        if (r4 == null) goto L8;
        Iterator<Map.Entry<String, String>> r6 = r4.entrySet().iterator();
    L6:
        if (r6.hasNext() == false) goto L8;
        Map.Entry<String, String> r0 = r6.next();
        r5.p(r0.getKey(), r0.getValue());
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r5);
    }

    public static /* synthetic */ void jf(FamilyEntrancePresenter r0, com.yy.hiyo.channel.base.bean.family.b r1) {
        Bf(r0, r1);
    }

    public static /* synthetic */ void kf(FamilyEntrancePresenter r0, f0 r1) {
        Af(r0, r1);
    }

    public static final /* synthetic */ void lf(FamilyEntrancePresenter r0, EnterParam r1, long r2, MyJoinChannelItem r4) {
        r0.sf(r1, r2, r4);
    }

    public static final /* synthetic */ void mf(FamilyEntrancePresenter r0) {
        r0.vf();
    }

    public static final /* synthetic */ FamilyEntranceLayout nf(FamilyEntrancePresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ void pf(FamilyEntrancePresenter r0) {
        r0.yf();
    }

    public static final /* synthetic */ void qf(FamilyEntrancePresenter r0, String r1) {
        r0.Cf(r1);
    }

    public static final /* synthetic */ void rf(FamilyEntrancePresenter r0, MyJoinChannelItem r1) {
        r0.k = r1;
    }

    private final void sf(EnterParam r12, long r13, MyJoinChannelItem r15) {
        FamilyEntranceLayout r1 = new FamilyEntranceLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        this.i = r1;
        YYPlaceHolderView r2 = this.h;
        if (r2 == null) goto L5;
        Intrinsics.e(r1);
        r2.c(r1);
    L5:
        this.h = null;
        ((FamilyPanelPresenter) getPresenter(FamilyPanelPresenter.class)).Qf();
        FamilyEntranceLayout r3 = this.i;
        if (r3 == null) goto L8;
        e0 r4 = getChannel();
        String r6 = cf();
        BasePresenter r5 = getPresenter(IPublicScreenModulePresenter.class);
        Intrinsics.checkNotNullExpressionValue(r5, "getPresenter\n           …ulePresenter::class.java)");
        IPublicScreenModulePresenter<?, ?> r9 = (IPublicScreenModulePresenter) r5;
        BasePresenter r7 = getPresenter(FamilyPanelPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r7, "getPresenter(FamilyPanelPresenter::class.java)");
        r3.v0(r4, r12, r15, r6, r13, r9, (FamilyPanelPresenter) r7);
    L8:
        FamilyEntranceLayout r14 = this.i;
        if (r14 == null) goto L12;
        r14.setMFamilyGroupCallback(((FamilyPanelPresenter) getPresenter(FamilyPanelPresenter.class)).Of());
    L12:
        com.yy.hiyo.channel.base.service.j r16 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r15.cid);
        if (r16 != null) goto L15;
        return;
    L15:
        r16.x().zb(new b(this));
    }

    private final void uf() {
        getChannel().E3().Ab(new c(this));
    }

    private final void vf() {
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).DJ(new d(this));
    }

    private final com.yy.base.event.kvo.helper.a wf() {
        return (com.yy.base.event.kvo.helper.a) this.l.getValue();
    }

    private final void yf() {
        zf();
    }

    private final void zf() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        r0.d(f0.class, new h(this));
    L5:
        FamilyPartyModuleData r1 = ((com.yy.hiyo.channel.base.service.familypartyactivity.d) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.service.familypartyactivity.d.class)).N6();
        wf().d(r1);
    }

    public final void Ef(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        FamilyEntranceLayout r0 = this.i;
        if (r0 == null) goto L6;
        r0.K0(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        FamilyEntranceLayout r0 = this.i;
        if (r0 == null) goto L5;
        r0.H0();
    L5:
        FamilyLuckyBagToastLayout r1 = this.j;
        if (r1 == null) goto L8;
        r1.onDestroy();
    L8:
        wf().a();
    }

    @KvoMethodAnnotation(name = "state", sourceClass = FamilyPartyModuleData.class)
    public final void onFamilyPartyStateChange(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        Integer r0 = (Integer) r6.o();
        com.yy.base.event.kvo.e r7 = r6.t();
        Intrinsics.checkNotNullExpressionValue(r7, "eventIntent.source<FamilyPartyModuleData>()");
        FamilyPartyModuleData r8 = (FamilyPartyModuleData) r7;
        Act r1 = r8.getActivity();
        String r2 = null;
        if (r1 == null) goto L7;
        FamilyInfo r3 = r1.family;
        if (r3 == null) goto L7;
        String r4 = r3.fid;
    L8:
        z r5 = getChannel().E3().y6();
        if (r5 == null) goto L11;
        String r9 = r5.d();
    L12:
        boolean r10 = Intrinsics.c(r4, r9);
        int r11 = ActStatus.Beginning.getValue();
        if (r0 != null) goto L16;
        return;
    L16:
        if (r11 != r0.intValue()) goto L36;
        if (r10 == false) goto L37;
        String r12 = "";
        String r13 = com.yy.appbase.account.a.a().getString("key_family_party_show_id", "");
        Act r14 = r8.getActivity();
        if (r14 == null) goto L21;
        String r15 = r14.act_id;
    L22:
        if (r15 != null) goto L25;
        r15 = "";
    L25:
        if (Intrinsics.c(r13, r15) == true) goto L38;
        w r16 = com.yy.appbase.account.a.a();
        Act r17 = r8.getActivity();
        if (r17 == null) goto L29;
        r2 = r17.act_id;
    L29:
        if (r2 == null) goto L32;
        r12 = r2;
    L32:
        r16.putString("key_family_party_show_id", r12);
        FamilyEntranceLayout r18 = this.i;
        if (r18 == null) goto L39;
        r18.setNoticeMsg(FamilyNoticeType.FamilyParty);
        return;
    L39:
        return;
    L38:
        return;
    L21:
        r15 = null;
        goto L22
    L37:
        return;
    L36:
        return;
    L11:
        r9 = null;
    L7:
        r4 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        if ((r2 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        this.h = (YYPlaceHolderView) r2;
        uf();
    }

    public final void tf() {
        FamilyEntranceLayout r0 = this.i;
        if (r0 == null) goto L6;
        r0.o0("", cf());
        return;
    }

    public final void xf() {
        FamilyEntranceLayout r0 = this.i;
        if (r0 == null) goto L6;
        r0.setNoticeMsg(FamilyNoticeType.FamilyImport);
        return;
    }
}
