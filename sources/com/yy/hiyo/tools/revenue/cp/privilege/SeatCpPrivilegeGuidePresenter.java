package com.yy.hiyo.tools.revenue.cp.privilege;

import androidx.fragment.app.FragmentActivity;
import biz.CInfo;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.w3;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.service.i1;
import com.yy.hiyo.channel.base.service.v;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.family.base.q;
import com.yy.hiyo.cp.base.bean.cpmicprivilege.CpMicPrivilegeData;
import com.yy.hiyo.tools.revenue.cp.privilege.ui.SeatCpPrivilegeGuidePanel;
import com.yy.hiyo.tools.revenue.prop.presenter.RoomPropPresenter;
import com.yy.hiyo.tools.revenue.report.ReportTrack;
import com.yy.hiyo.tools.revenue.roomfloatmsg.RoomFloatPresenter;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.micwave.EResourceType;
import net.ihago.money.api.micwave.MicwaveConf;
import net.ihago.money.api.micwave.ResourceUrl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class SeatCpPrivilegeGuidePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.cp.base.a.b, com.yy.hiyo.tools.revenue.cp.privilege.callback.a {

    @NotNull
    public static final a n = null;

    @NotNull
    private final j h;

    @Nullable
    private SeatCpPrivilegeGuidePanel i;

    @Nullable
    private Function0<Unit> j;

    @NotNull
    private final j k;

    @NotNull
    private final j l;

    @Nullable
    private Runnable m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<q> {
        final /* synthetic */ String a;
        final /* synthetic */ SeatCpPrivilegeGuidePresenter b;
        final /* synthetic */ Ref$IntRef c;

        b(String r1, SeatCpPrivilegeGuidePresenter r2, Ref$IntRef r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void a(SeatCpPrivilegeGuidePresenter r0, String r1) {
            c(r0, r1);
        }

        private static final void c(SeatCpPrivilegeGuidePresenter r1, String r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$cid");
            SeatCpPrivilegeGuidePresenter.qf(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(q r1, Object[] r2) {
            b(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void b(@Nullable q r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            boolean r7 = true;
            if (r5 != null) goto L5;
        L7:
            r7 = false;
        L8:
            if (r7 == false) goto L10;
            return;
        L10:
            m.l("SeatCpPrivilegeGuidePresenter", "checkFamilyGuide cid " + this.a, new Object[0]);
            if (SeatCpPrivilegeGuidePresenter.nf(this.b) != null) goto L13;
            final SeatCpPrivilegeGuidePresenter r8 = this.b;
            final String r9 = this.a;
            SeatCpPrivilegeGuidePresenter.sf(r8, new com.yy.hiyo.tools.revenue.cp.privilege.c(r8, r9));
        L13:
            u.Z(SeatCpPrivilegeGuidePresenter.nf(this.b));
            Runnable r10 = SeatCpPrivilegeGuidePresenter.nf(this.b);
            Intrinsics.e(r10);
            u.X(r10, ((long) this.c.element) * 1000);
            return;
        L5:
            if (r5.b() != true) goto L7;
            goto L7
        }
    }

    public static final class c implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ SeatCpPrivilegeGuidePresenter a;
        final /* synthetic */ com.yy.hiyo.channel.plugins.family.base.c b;

        c(SeatCpPrivilegeGuidePresenter r1, com.yy.hiyo.channel.plugins.family.base.c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.d("SeatCpPrivilegeGuidePresenter", "fetchFamilyTheme errCode: " + r2 + ", msg: " + r3, new Object[0]);
            SeatCpPrivilegeGuidePresenter.kf(this.a, this.b, "");
        }

        public void a(@Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            SeatCpPrivilegeGuidePresenter.kf(this.a, this.b, r2);
        }
    }

    public static final class d implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ com.yy.hiyo.cp.base.bean.cpmicprivilege.b a;
        final /* synthetic */ MicwaveConf b;
        final /* synthetic */ SeatCpPrivilegeGuidePresenter c;

        d(com.yy.hiyo.cp.base.bean.cpmicprivilege.b r1, MicwaveConf r2, SeatCpPrivilegeGuidePresenter r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public void a(@Nullable GiftItemInfo r9) {
            if (r9 != null) goto L6;
            m.l("SeatCpPrivilegeGuidePresenter", "onReceiveCpEffectGuide giftInfo is null propId :" + this.a.b(), new Object[0]);
            return;
        L6:
            MicwaveConf r1 = this.b;
            String r2 = null;
            if (r1 == null) goto L24;
            List<ResourceUrl> r3 = r1.urls;
            if (r3 == null) goto L24;
            Iterator<T> r4 = r3.iterator();
        L12:
            if (r4.hasNext() == false) goto L22;
            Object r5 = r4.next();
            Integer r6 = ((ResourceUrl) r5).resource_type;
            int r7 = EResourceType.RESOURCE_SVGA.getValue();
            if (r6 != null) goto L17;
        L19:
            boolean r8 = false;
        L20:
            if (r8 == false) goto L12;
        L23:
            ResourceUrl r10 = (ResourceUrl) r5;
        L25:
            SeatCpPrivilegeGuidePanel r0 = SeatCpPrivilegeGuidePresenter.mf(this.c);
            com.yy.hiyo.cp.base.bean.cpmicprivilege.b r11 = this.a;
            if (r10 == null) goto L28;
            String r12 = r10.url;
        L29:
            String r13 = "";
            if (r12 != null) goto L32;
            r12 = "";
        L32:
            UserInfo r14 = r11.d();
            if (r14 == null) goto L35;
            String r15 = r14.avatar;
        L36:
            if (r15 != null) goto L38;
            r15 = "";
        L38:
            UserInfo r16 = this.a.c();
            if (r16 == null) goto L41;
            r2 = r16.avatar;
        L41:
            if (r2 == null) goto L44;
            r13 = r2;
        L44:
            r0.Z(r11, r9, new com.yy.hiyo.tools.revenue.cp.privilege.data.a(r12, r15, r13));
            this.c.Cf();
            return;
        L35:
            r15 = null;
            goto L36
        L28:
            r12 = null;
            goto L29
        L17:
            if (r6.intValue() != r7) goto L19;
            r8 = true;
            goto L20
        L22:
            r5 = null;
        L24:
            r10 = null;
            goto L25
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
        }
    }

    public static final class e implements com.yy.appbase.callback.b<q> {
        final /* synthetic */ SeatCpPrivilegeGuidePresenter a;
        final /* synthetic */ String b;

        e(SeatCpPrivilegeGuidePresenter r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(q r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            m.l("SeatCpPrivilegeGuidePresenter", "realShow onFail cid " + this.b + " errCode " + r1, new Object[0]);
        }

        public void a(@Nullable q r7, @NotNull Object... r8) {
            Intrinsics.checkNotNullParameter(r8, "ext");
            String r9 = null;
            if (r7 == null) goto L5;
            com.yy.hiyo.channel.plugins.family.base.c r0 = r7.a();
        L7:
            if (r0 == null) goto L34;
            com.yy.hiyo.channel.plugins.family.base.c r1 = r7.a();
            if (r1 == null) goto L11;
            r9 = r1.b();
        L11:
            boolean r2 = true;
            if (r9 != null) goto L14;
        L17:
            boolean r10 = true;
        L18:
            if (r10 == true) goto L34;
            com.yy.hiyo.channel.plugins.family.base.c r11 = r7.a();
            if (r11 == null) goto L29;
            CInfo r12 = r11.a();
            if (r12 == null) goto L29;
            Long r13 = r12.owner;
            long r3 = this.a.getChannel().getOwnerUid();
            if (r13 == null) goto L29;
            if (r13.longValue() != r3) goto L29;
        L30:
            if (r2 == false) goto L34;
            SeatCpPrivilegeGuidePresenter r14 = this.a;
            com.yy.hiyo.channel.plugins.family.base.c r15 = r7.a();
            Intrinsics.e(r15);
            SeatCpPrivilegeGuidePresenter.pf(r14, r15);
            return;
        L29:
            r2 = false;
            goto L30
        L14:
            if (r9.length() == 0) goto L17;
            r10 = false;
        L34:
            m.l("SeatCpPrivilegeGuidePresenter", "realShow ownerUid " + this.a.getChannel().getOwnerUid() + " familyInfo is null", new Object[0]);
            return;
        L5:
            r0 = null;
            goto L7
        }
    }

    public static final class f implements com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> {
        f() {
        }

        public void a(@Nullable com.yy.hiyo.wallet.base.revenue.prop.bean.d r2) {
            ReportTrack.a.h("0");
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.wallet.base.revenue.prop.bean.d r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
            ReportTrack.a.h("1");
        }
    }

    public static final class g implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> {
        final /* synthetic */ SeatCpPrivilegeGuidePresenter a;
        final /* synthetic */ CpMicPrivilegeData b;

        public static final class a implements com.yy.hiyo.tools.revenue.cp.privilege.ui.c.b {
            final /* synthetic */ SeatCpPrivilegeGuidePresenter a;

            a(SeatCpPrivilegeGuidePresenter r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.tools.revenue.cp.privilege.ui.c.b
            public void a() {
                SeatCpPrivilegeGuidePresenter.lf(this.a).a();
            }
        }

        g(SeatCpPrivilegeGuidePresenter r1, CpMicPrivilegeData r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable List<GiftItemInfo> r6) {
            FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext();
            Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
            com.yy.hiyo.cp.base.bean.cpmicprivilege.a r2 = this.b.getCpMicConfigData();
            if (r2 == null) goto L5;
            List<com.yy.hiyo.cp.base.bean.cpmicprivilege.c> r3 = r2.a();
        L6:
            SeatCpPrivilegeGuidePresenter.lf(this.a).x(new com.yy.hiyo.tools.revenue.cp.privilege.ui.c.a(r1, r3, r6, new a(this.a)).n());
            d1.u("key_cp_effect_guide" + com.yy.appbase.account.b.n(), true);
            ReportTrack.a.j();
            return;
        L5:
            r3 = null;
            goto L6
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
        }
    }

    public static final class h extends v {
        final /* synthetic */ SeatCpPrivilegeGuidePresenter c;

        h(SeatCpPrivilegeGuidePresenter r1) {
            this.c = r1;
            super(0);
        }

        @Override // com.yy.hiyo.channel.base.service.v
        public void b(@NotNull Function0<Unit> r3) {
            Intrinsics.checkNotNullParameter(r3, "nextCallback");
            SeatCpPrivilegeGuidePresenter.rf(this.c, r3);
            SeatCpPrivilegeGuidePanel r4 = SeatCpPrivilegeGuidePresenter.mf(this.c);
            e0 r0 = this.c.ef().getPanelLayer();
            Intrinsics.checkNotNullExpressionValue(r0, "window.panelLayer");
            r4.b0(r0);
            d1.u("key_cp_effect_guide" + com.yy.appbase.account.b.n(), true);
            ReportTrack.a.i();
        }
    }

    static {
        n = new a(null);
    }

    public SeatCpPrivilegeGuidePresenter() {
        this.h = k.b(SeatCpPrivilegeGuidePresenter$service$2.INSTANCE);
        this.k = k.b(new SeatCpPrivilegeGuidePresenter$kvoBinder$2(this));
        this.l = k.b(new SeatCpPrivilegeGuidePresenter$dialogLinkManager$2(this));
    }

    private final void Af(String r5) {
        ((n) ServiceManagerProxy.getService(n.class)).Kj(getChannel().getOwnerUid(), new e(this, r5));
    }

    private final void Bf() {
        CpMicPrivilegeData r0 = xf().fB();
        com.yy.hiyo.cp.base.bean.cpmicprivilege.a r1 = r0.getCpMicConfigData();
        ArrayList r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.b();
    L7:
        if (Intrinsics.c(r3, r0.getGiftTabId()) == true) goto L9;
    L30:
        m.l("SeatCpPrivilegeGuidePresenter", "showDialog return, tab id error", new Object[0]);
        return;
    L9:
        if (r0.getGiftTabId().length() != 0) goto L11;
        boolean r4 = true;
    L12:
        if (r4 == true) goto L30;
        if (d1.g("key_cp_effect_guide" + com.yy.appbase.account.b.n(), false) == true) goto L30;
        if (xf().Iq().getCpCount() > 0) goto L20;
        m.l("SeatCpPrivilegeGuidePresenter", "showDialog return, no cp", new Object[0]);
        return;
    L20:
        com.yy.hiyo.wallet.base.k r5 = (com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class);
        int r6 = getChannel().R2().yf().mode;
        com.yy.hiyo.cp.base.bean.cpmicprivilege.a r7 = r0.getCpMicConfigData();
        if (r7 == null) goto L28;
        List<com.yy.hiyo.cp.base.bean.cpmicprivilege.c> r8 = r7.a();
        if (r8 == null) goto L28;
        r2 = new ArrayList(r.w(r8, 10));
        Iterator<T> r9 = r8.iterator();
    L26:
        if (r9.hasNext() == false) goto L28;
        r2.add(Integer.valueOf(((com.yy.hiyo.cp.base.bean.cpmicprivilege.c) r9.next()).a()));
    L28:
        r5.On(r6, r2, new g(this, r0));
        return;
    L11:
        r4 = false;
        goto L12
    L5:
        r3 = null;
        goto L7
    }

    private final com.yy.framework.core.ui.dialog.frame.h getDialogLinkManager() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.l.getValue();
    }

    public static /* synthetic */ void jf(SeatCpPrivilegeGuidePresenter r0) {
        zf(r0);
    }

    public static final /* synthetic */ void kf(SeatCpPrivilegeGuidePresenter r0, com.yy.hiyo.channel.plugins.family.base.c r1, String r2) {
        r0.tf(r1, r2);
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h lf(SeatCpPrivilegeGuidePresenter r0) {
        return r0.getDialogLinkManager();
    }

    public static final /* synthetic */ SeatCpPrivilegeGuidePanel mf(SeatCpPrivilegeGuidePresenter r0) {
        return r0.wf();
    }

    public static final /* synthetic */ Runnable nf(SeatCpPrivilegeGuidePresenter r0) {
        return r0.m;
    }

    public static final /* synthetic */ void pf(SeatCpPrivilegeGuidePresenter r0, com.yy.hiyo.channel.plugins.family.base.c r1) {
        r0.yf(r1);
    }

    public static final /* synthetic */ void qf(SeatCpPrivilegeGuidePresenter r0, String r1) {
        r0.Af(r1);
    }

    public static final /* synthetic */ void rf(SeatCpPrivilegeGuidePresenter r0, Function0 r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void sf(SeatCpPrivilegeGuidePresenter r0, Runnable r1) {
        r0.m = r1;
    }

    private final void tf(com.yy.hiyo.channel.plugins.family.base.c r7, String r8) {
        if (isDestroyed() == false) goto L6;
        m.d("SeatCpPrivilegeGuidePresenter", "addFloatMsg isDestroyed", new Object[0]);
        return;
    L6:
        long r0 = com.yy.appbase.account.a.a().getLong("key_family_show_times", 0) + 1;
        com.yy.appbase.account.a.a().putLong("key_family_show_times", r0);
        ((RoomFloatPresenter) getPresenter(RoomFloatPresenter.class)).jf(new com.yy.hiyo.channel.anchorfansclub.floatmsg.a(r7, r8), true);
    }

    private final void uf() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.FAMILY_FLOAT_GUIDE);
        Ref$IntRef r1 = new Ref$IntRef();
        r1.element = 10;
        boolean r3 = true;
        if ((r0 instanceof w3) == false) goto L5;
        w3 r2 = (w3) r0;
        r1.element = r2.b();
        int r4 = r2.c();
    L7:
        if (com.yy.base.utils.m.s(Calendar.getInstance(), com.yy.appbase.account.a.a().getLong("key_family_last_show_time", 0)) == true) goto L9;
        com.yy.appbase.account.a.a().putLong("key_family_last_show_time", System.currentTimeMillis());
        com.yy.appbase.account.a.a().putLong("key_family_show_times", 0);
    L9:
        ChannelDetailInfo r5 = getChannel().x().a1();
        if (r5 == null) goto L14;
        ChannelInfo r6 = r5.baseInfo;
        if (r6 == null) goto L14;
        String r7 = r6.pid;
    L15:
        if (r7 != null) goto L17;
        r7 = "";
    L17:
        long r8 = com.yy.appbase.account.a.a().getLong("key_family_show_times", 0);
        if (r8 < r4) goto L20;
    L27:
        m.l("SeatCpPrivilegeGuidePresenter", "checkFamilyGuide return cid: " + r7 + " showTime: " + r8 + " times: " + r4, new Object[0]);
        return;
    L20:
        if (r7.length() == 0) goto L23;
        r3 = false;
    L23:
        if (r3 == true) goto L27;
        ((n) ServiceManagerProxy.getService(n.class)).YD(false, new b(r7, this, r1));
        return;
    L14:
        r7 = null;
        goto L15
    L5:
        r4 = 1;
        goto L7
    }

    private final com.yy.base.event.kvo.helper.a vf() {
        return (com.yy.base.event.kvo.helper.a) this.k.getValue();
    }

    private final SeatCpPrivilegeGuidePanel wf() {
        if (this.i != null) goto L5;
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        this.i = new SeatCpPrivilegeGuidePanel(r1, this);
    L5:
        SeatCpPrivilegeGuidePanel r0 = this.i;
        Intrinsics.e(r0);
        return r0;
    }

    private final com.yy.hiyo.cp.base.a xf() {
        return (com.yy.hiyo.cp.base.a) this.h.getValue();
    }

    private final void yf(com.yy.hiyo.channel.plugins.family.base.c r5) {
        n r0 = (n) ServiceManagerProxy.getService(n.class);
        Integer r1 = r5.a().first_type;
        Intrinsics.checkNotNullExpressionValue(r1, "familyInfo.cInfo.first_type");
        int r2 = r1.intValue();
        Integer r3 = r5.a().second_type;
        Intrinsics.checkNotNullExpressionValue(r3, "familyInfo.cInfo.second_type");
        r0.i6(r2, r3.intValue(), new c(this, r5));
    }

    private static final void zf(SeatCpPrivilegeGuidePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.uf();
    }

    @Override // com.yy.hiyo.cp.base.a.b
    public void B7(@NotNull com.yy.hiyo.cp.base.bean.d r1) {
        com.yy.hiyo.cp.base.a.b.C1801a.e(this, r1);
    }

    public final void Cf() {
        getChannel().U2().b(new h(this));
    }

    @Override // com.yy.hiyo.cp.base.a.b
    public void D7(@NotNull com.yy.hiyo.cp.base.bean.e r1) {
        com.yy.hiyo.cp.base.a.b.C1801a.c(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        super.Fc(r3, r4);
        if (r4 == true) goto L9;
        vf().d(xf().fB());
        if (d1.g("key_cp_effect_guide" + com.yy.appbase.account.b.n(), false) == true) goto L7;
        com.yy.hiyo.cp.base.a.C1800a.b(xf(), null, 1, null);
    L7:
        com.yy.hiyo.cp.base.a.C1800a.a(xf(), null, 1, null);
        ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).aJ(this);
        u.X(new com.yy.hiyo.tools.revenue.cp.privilege.b(this), 1000);
        return;
    }

    @Override // com.yy.hiyo.cp.base.a.b
    public void c5(@NotNull com.yy.hiyo.cp.base.bean.b r1) {
        com.yy.hiyo.cp.base.a.b.C1801a.a(this, r1);
    }

    @Override // com.yy.hiyo.tools.revenue.cp.privilege.callback.a
    public void k4(@Nullable com.yy.hiyo.cp.base.bean.cpmicprivilege.b r11, @Nullable GiftItemInfo r12) {
        if (r11 == null) goto L39;
        if (r12 == null) goto L39;
        if (r11.c() == null) goto L39;
        Iterator<T> r1 = getChannel().T2().d6().iterator();
    L10:
        if (r1.hasNext() == false) goto L22;
        Object r2 = r1.next();
        long r5 = ((Number) r2).longValue();
        UserInfo r7 = r11.c();
        if (r7 == null) goto L19;
        Long r8 = r7.uid;
        if (r8 == null) goto L19;
        if (r5 != r8.longValue()) goto L19;
        boolean r6 = true;
    L20:
        if (r6 == false) goto L10;
    L23:
        Long r3 = (Long) r2;
        if (r3 == null) goto L37;
        long r9 = 0;
        if (r3.longValue() <= 0) goto L37;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r0 = new com.yy.hiyo.wallet.base.revenue.gift.param.b();
        com.yy.hiyo.channel.cbase.channelhiido.a r4 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        UserInfo r10 = r11.c();
        if (r10 == null) goto L31;
        Long r13 = r10.uid;
    L32:
        if (r13 == null) goto L35;
        r9 = r13.longValue();
    L35:
        r4.v1(r9);
        com.yy.appbase.kvomodule.module.c r14 = (com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        UserInfo r15 = r11.c();
        Intrinsics.e(r15);
        Long r16 = r15.uid;
        Intrinsics.checkNotNullExpressionValue(r16, "data.receiver!!.uid");
        r0.n(r14.p(r16.longValue(), null));
        ArrayList r17 = new ArrayList();
        r17.add(r0);
        RoomPropPresenter r18 = (RoomPropPresenter) getPresenter(RoomPropPresenter.class);
        com.yy.hiyo.wallet.base.revenue.prop.bean.e r19 = new com.yy.hiyo.wallet.base.revenue.prop.bean.e(r17, r12, 32, 1);
        r19.p(new f());
        r18.wf(r19);
        return;
    L31:
        r13 = null;
    L37:
        ToastUtils.n(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), x0.k(R.string.tips_no_user_on_seat));
        return;
    L19:
        r6 = false;
        goto L20
    L22:
        r2 = null;
    L39:
        m.l("CpGiftPresenter", "sendGift return data is null", new Object[0]);
    }

    @Override // com.yy.hiyo.cp.base.a.b
    public void mc(@NotNull com.yy.hiyo.cp.base.bean.cpmicprivilege.b r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        com.yy.hiyo.cp.base.a.b.C1801a.b(this, r6);
        i1 r0 = getChannel().A3();
        if (r0 == null) goto L5;
        MicwaveConf r1 = r0.Xd(r6.b());
    L6:
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).qM(getChannel().R2().yf().mode, r6.b(), new d(r6, r1, this));
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        u.Z(this.m);
        ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).l5(this);
    }

    @KvoMethodAnnotation(name = "kvo_gift_tab_id", sourceClass = CpMicPrivilegeData.class, thread = 1)
    public final void onGiftProgressChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        String r3 = (String) r2.o();
        Bf();
    }

    @Override // com.yy.hiyo.tools.revenue.cp.privilege.callback.a
    public void onHide() {
        Function0<Unit> r0 = this.j;
        if (r0 == null) goto L5;
        Unit r1 = r0.invoke();
    L5:
        this.j = null;
    }

    @Override // com.yy.hiyo.cp.base.a.b
    public void r4(@NotNull com.yy.hiyo.cp.base.bean.e r1) {
        com.yy.hiyo.cp.base.a.b.C1801a.d(this, r1);
    }
}
