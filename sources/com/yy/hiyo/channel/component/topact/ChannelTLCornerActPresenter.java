package com.yy.hiyo.channel.component.topact;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.degrade.DiscardResult;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.channelbg.ChannelSvgaBgPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.anchortask.AnchorTaskNotify;
import net.ihago.money.api.anchortask.EntranceInfo;
import net.ihago.money.api.anchortask.FansBox;
import net.ihago.money.api.anchortask.GetHappyGameRes;
import net.ihago.money.api.anchortask.GuidePop;
import net.ihago.money.api.anchortask.HappyGameStart;
import net.ihago.money.api.anchortask.HappyGameStop;
import net.ihago.money.api.anchortask.NotifyUri;
import net.ihago.money.api.anchortask.TemporaryInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class ChannelTLCornerActPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a r = null;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private com.yy.hiyo.channel.component.topact.f h;

    @Nullable
    private com.yy.hiyo.channel.component.topact.bean.a i;
    private long j;

    @Nullable
    private g k;
    private int l;

    @NotNull
    private String m;

    @NotNull
    private final e n;

    @NotNull
    private final kotlin.j o;

    @NotNull
    private final f p;

    @NotNull
    private b q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.proto.callback.f<AnchorTaskNotify> {
        final /* synthetic */ ChannelTLCornerActPresenter a;

        b(ChannelTLCornerActPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull AnchorTaskNotify r31) {
            Intrinsics.checkNotNullParameter(r31, "notify");
            m.l("ChannelTLCornerActPresenter", "uri =" + r31.uri, new Object[0]);
            NotifyUri r3 = r31.uri;
            com.yy.hiyo.wallet.base.revenue.gift.param.c r7 = null;
            com.yy.hiyo.channel.component.topact.bean.b.a r8 = null;
            String r9 = null;
            if (r3 != NotifyUri.kUriEntranceInfoChange) goto L14;
            EntranceInfo r1 = r31.entrance_info;
            if (r1 == null) goto L7;
            TemporaryInfo r2 = r1.temporary_info;
        L8:
            if (r2 == null) goto L10;
            r8 = new com.yy.hiyo.channel.component.topact.bean.b.a(r2.pic_url, r2.tip_msg, r2.expire);
        L10:
            com.yy.hiyo.channel.component.topact.bean.b.a r19 = r8;
            if (r1 == null) goto L85;
            ChannelTLCornerActPresenter r4 = this.a;
            String r10 = r1.room_id;
            String r11 = r1.jump_url;
            String r12 = r1.pic_url;
            String r13 = r1.msg;
            Float r14 = r1.rate;
            Long r15 = r1.rate_type;
            Long r16 = r1.gift_type;
            String r5 = r1.tip_msg;
            Long r6 = r1.tip_expire;
            Intrinsics.checkNotNullExpressionValue(r6, "entranceInfo.tip_expire");
            long r17 = r6.longValue();
            Boolean r18 = r1.is_open;
            Long r20 = r1.count_down;
            Intrinsics.checkNotNullExpressionValue(r20, "entranceInfo.count_down");
            long r21 = r20.longValue();
            String r22 = r1.svga_url;
            Intrinsics.checkNotNullExpressionValue(r22, "entranceInfo.svga_url");
            Long r23 = r1.svga_repeat;
            Intrinsics.checkNotNullExpressionValue(r23, "entranceInfo.svga_repeat");
            long r24 = r23.longValue();
            Long r25 = r1.sweep_type;
            Intrinsics.checkNotNullExpressionValue(r25, "entranceInfo.sweep_type");
            long r26 = r25.longValue();
            Long r27 = r1.sweep_repeat;
            Intrinsics.checkNotNullExpressionValue(r27, "entranceInfo.sweep_repeat");
            r4.yf(new com.yy.hiyo.channel.component.topact.bean.b(r10, r11, r12, r13, r14, r15, r16, r5, r17, r19, r18, r21, r22, r24, r26, r27.longValue()));
            return;
        L85:
            return;
        L7:
            r2 = null;
            goto L8
        L14:
            if (r3 != NotifyUri.kUriHappyGameStart) goto L29;
            String r28 = this.a.getChannel().e();
            HappyGameStart r29 = r31.happy_game_start;
            if (r29 == null) goto L18;
            String r30 = r29.room_id;
        L20:
            if (TextUtils.equals(r28, r30) == false) goto L87;
            ChannelTLCornerActPresenter r32 = this.a;
            HappyGameStart r33 = r31.happy_game_start;
            if (r33 == null) goto L24;
            String r34 = r33.svga_url;
        L25:
            if (r33 == null) goto L27;
            r9 = r33.jump_url;
        L27:
            ChannelTLCornerActPresenter.mf(r32, r34, r9);
            return;
        L24:
            r34 = null;
            goto L25
        L87:
            return;
        L18:
            r30 = null;
            goto L20
        L29:
            if (r3 != NotifyUri.kUriHappyGameStop) goto L32;
            ChannelTLCornerActPresenter.rf(this.a, r31);
            return;
        L32:
            if (r3 != NotifyUri.kUriGuideSide) goto L35;
            m.l("ChannelTLCornerActPresenter", "received NotifyUri.kUriGuideSide", new Object[0]);
            TopPresenter r35 = (TopPresenter) this.a.getPresenter(TopPresenter.class);
            String r36 = r31.guide_side.svga_url;
            Intrinsics.checkNotNullExpressionValue(r36, "notify.guide_side.svga_url");
            r35.og(r36, (int) r31.guide_side.count_down.longValue());
            ChannelTLCornerActPresenter r37 = this.a;
            String r38 = r31.guide_side.room_Id;
            Intrinsics.checkNotNullExpressionValue(r38, "notify.guide_side.room_Id");
            ChannelTLCornerActPresenter.nf(r37, r38);
            return;
        L35:
            if (r3 != NotifyUri.kUriGuidePop) goto L71;
            com.yy.hiyo.wallet.base.k r39 = (com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class);
            if (r39 == null) goto L43;
            com.yy.hiyo.wallet.base.revenue.prop.e r40 = r39.qm(this.a.e());
            if (r40 == null) goto L43;
            com.yy.hiyo.wallet.base.revenue.gift.e r41 = r40.I();
            if (r41 == null) goto L43;
            int r42 = r41.f();
        L44:
            com.yy.hiyo.wallet.base.k r43 = (com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class);
            if (r43 == null) goto L51;
            com.yy.hiyo.wallet.base.revenue.prop.e r44 = r43.qm(this.a.e());
            if (r44 == null) goto L51;
            com.yy.hiyo.wallet.base.revenue.gift.e r45 = r44.I();
            if (r45 == null) goto L51;
            long r46 = r45.a();
        L52:
            m.l("ChannelTLCornerActPresenter", "kUriGuidePop  count: " + r42 + ", balance: " + r46, new Object[0]);
            if (r42 <= 0) goto L55;
            return;
        L55:
            if (r46 > 0) goto L84;
            GuidePop r47 = r31.guide_pop;
            if (r47 == null) goto L91;
            String r48 = r47.pop_url;
            if (r48 == null) goto L92;
            ChannelTLCornerActPresenter r49 = this.a;
            if (r46 != 0) goto L68;
            c0 r50 = ServiceManagerProxy.d();
            if (r50 == null) goto L93;
            i0 r51 = (i0) r50.U(i0.class);
            if (r51 == null) goto L94;
            r51.nO(r48);
            return;
        L94:
            return;
        L93:
            return;
        L68:
            ChannelTLCornerActPresenter.jf(r49, r48);
            return;
        L92:
            return;
        L91:
            return;
        L84:
            return;
        L51:
            r46 = -1;
        L43:
            r42 = -1;
            goto L44
        L71:
            if (r3 != NotifyUri.kUriFansBox) goto L97;
            FansBox r52 = r31.fans_box;
            if (r52 == null) goto L98;
            String r110 = r52.icon_url;
            if (r110 == null) goto L99;
            ChannelTLCornerActPresenter r53 = this.a;
            com.yy.hiyo.channel.component.topact.f r54 = r53.vf();
            if (r54 == null) goto L79;
            r7 = r54.getLeftIconLocationParam();
        L79:
            com.yy.hiyo.wallet.base.revenue.gift.param.c r111 = r7;
            com.yy.hiyo.wallet.base.revenue.gift.param.c r112 = ((BottomPresenter) r53.getPresenter(BottomPresenter.class)).jg();
            if (r111 == null) goto L100;
            if (r112 == null) goto L101;
            FragmentActivity r55 = ((com.yy.hiyo.channel.cbase.context.c) r53.getMvpContext()).getContext();
            Intrinsics.checkNotNullExpressionValue(r55, "mvpContext.context");
            RelativeLayout r113 = r53.ef().getExtLayer();
            Intrinsics.checkNotNullExpressionValue(r113, "window.extLayer");
            new h(r55, r111, r112, r113, r110, 0, 0, 96, null).lc();
            return;
        L101:
            return;
        L100:
            return;
        L99:
            return;
        L98:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.anchortask";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((AnchorTaskNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.hiyo.channel.base.callback.m<com.yy.hiyo.channel.component.topact.bean.c> {
        final /* synthetic */ ChannelTLCornerActPresenter a;

        c(ChannelTLCornerActPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.m
        public void a(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        }

        public void b(@Nullable com.yy.hiyo.channel.component.topact.bean.c r5) {
            StringBuilder r0 = new StringBuilder();
            r0.append("getEntranceInfo isOpen ");
            if (r5 == null) goto L5;
            Boolean r1 = r5.b();
        L6:
            r0.append(r1);
            boolean r2 = false;
            m.l("ChannelTLCornerActPresenter", r0.toString(), new Object[0]);
            y r3 = this.a.getChannel().x();
            Boolean r4 = Boolean.TRUE;
            r3.D2("key_anchor", r4);
            if (r5 == null) goto L9;
            r2 = Intrinsics.c(r5.b(), r4);
        L9:
            if (r2 == false) goto L14;
            com.yy.hiyo.channel.component.topact.bean.b r6 = r5.a();
            if (r6 == null) goto L15;
            this.a.yf(r6);
            return;
        L15:
            return;
        L14:
            return;
        L5:
            r1 = null;
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.callback.m
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.channel.component.topact.bean.c r1) {
            b(r1);
        }
    }

    public static final class d implements com.yy.hiyo.channel.base.callback.m<GetHappyGameRes> {
        final /* synthetic */ ChannelTLCornerActPresenter a;

        d(ChannelTLCornerActPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.m
        public void a(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        }

        public void b(@Nullable GetHappyGameRes r4) {
            ChannelTLCornerActPresenter r0 = this.a;
            String r1 = null;
            if (r4 == null) goto L5;
            String r2 = r4.svga_url;
        L6:
            if (r4 == null) goto L8;
            r1 = r4.jump_url;
        L8:
            ChannelTLCornerActPresenter.mf(r0, r2, r1);
            return;
        L5:
            r2 = null;
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.callback.m
        public /* bridge */ /* synthetic */ void onSuccess(GetHappyGameRes r1) {
            b(r1);
        }
    }

    public static final class e implements com.yy.appbase.degrade.c<com.yy.hiyo.channel.component.topact.bean.b> {
        final /* synthetic */ ChannelTLCornerActPresenter a;

        e(ChannelTLCornerActPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.degrade.c
        public void a() {
            com.yy.appbase.degrade.c.a.d(this);
        }

        @Override // com.yy.appbase.degrade.c
        public void b() {
            com.yy.appbase.degrade.c.a.e(this);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ DiscardResult c(com.yy.hiyo.channel.component.topact.bean.b r1, float r2, int r3, int r4) {
            return j(r1, r2, r3, r4);
        }

        @Override // com.yy.appbase.degrade.c
        @Nullable
        public List<com.yy.hiyo.channel.component.topact.bean.b> d(@NotNull List<? extends com.yy.hiyo.channel.component.topact.bean.b> r1, float r2, int r3, int r4) {
            return com.yy.appbase.degrade.c.a.b(this, r1, r2, r3, r4);
        }

        @Override // com.yy.appbase.degrade.c
        public boolean e() {
            return true;
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ boolean f(com.yy.hiyo.channel.component.topact.bean.b r1) {
            return h(r1);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ void g(com.yy.hiyo.channel.component.topact.bean.b r1) {
            i(r1);
        }

        public boolean h(@NotNull com.yy.hiyo.channel.component.topact.bean.b r2) {
            Intrinsics.checkNotNullParameter(r2, "item");
            return CommonExtensionsKt.k(r2.o());
        }

        public void i(@NotNull com.yy.hiyo.channel.component.topact.bean.b r6) {
            Intrinsics.checkNotNullParameter(r6, "item");
            if (((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).isDestroy() == false) goto L6;
            return;
        L6:
            if (this.a.vf() == null) goto L8;
            com.yy.hiyo.channel.component.topact.f r0 = this.a.vf();
            Intrinsics.e(r0);
            r0.B0(r6, (Boolean) this.a.getChannel().x().G0("key_radio_screen_close", Boolean.FALSE), this.a.ef().getCurWindowShow());
            ChannelTLCornerActPresenter.qf(this.a, null);
            return;
        L8:
            ChannelTLCornerActPresenter r1 = this.a;
            ChannelTLCornerActPresenter.qf(r1, new g(r6, (Boolean) r1.getChannel().x().G0("key_radio_screen_close", Boolean.FALSE)));
        }

        @NotNull
        public DiscardResult j(@NotNull com.yy.hiyo.channel.component.topact.bean.b r1, float r2, int r3, int r4) {
            return com.yy.appbase.degrade.c.a.c(this, r1, r2, r3, r4);
        }
    }

    public static final class f implements Runnable {
        final /* synthetic */ ChannelTLCornerActPresenter a;

        f(ChannelTLCornerActPresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            long r0 = ChannelTLCornerActPresenter.kf(this.a);
            ChannelTLCornerActPresenter r1 = this.a;
            if (r0 <= 0) goto L8;
            ChannelTLCornerActPresenter.pf(r1, ChannelTLCornerActPresenter.kf(r1) - 1);
            com.yy.hiyo.channel.component.topact.f r2 = this.a.vf();
            if (r2 == null) goto L7;
            StringBuilder r3 = new StringBuilder();
            r3.append(ChannelTLCornerActPresenter.kf(this.a));
            r3.append('s');
            r2.E0(r3.toString());
        L7:
            u.X(this, 990);
            return;
        L8:
            com.yy.hiyo.channel.component.topact.f r4 = r1.vf();
            if (r4 == null) goto L13;
            r4.E0("");
            return;
        }
    }

    static {
        r = new a(null);
    }

    public ChannelTLCornerActPresenter() {
        this.l = -1;
        this.m = "";
        this.n = new e(this);
        this.o = kotlin.k.b(new ChannelTLCornerActPresenter$sceneOptLimiter$2(this));
        this.p = new f(this);
        this.q = new b(this);
    }

    private final void Bf() {
        r.o().B(this.q);
    }

    private final void Df(AnchorTaskNotify r2) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        String r0 = getChannel().e();
        HappyGameStop r3 = r2.happy_game_stop;
        if (r3 == null) goto L8;
        String r4 = r3.room_id;
    L10:
        if (TextUtils.equals(r0, r4) == false) goto L13;
        ((ChannelSvgaBgPresenter) getPresenter(ChannelSvgaBgPresenter.class)).nf();
        return;
    L13:
        return;
    L8:
        r4 = null;
        goto L10
    }

    private final void Ef() {
        r.o().S(this.q);
    }

    public static final /* synthetic */ void jf(ChannelTLCornerActPresenter r0, String r1) {
        r0.sf(r1);
    }

    public static final /* synthetic */ long kf(ChannelTLCornerActPresenter r2) {
        return r2.j;
    }

    public static final /* synthetic */ e lf(ChannelTLCornerActPresenter r0) {
        return r0.n;
    }

    public static final /* synthetic */ void mf(ChannelTLCornerActPresenter r0, String r1, String r2) {
        r0.xf(r1, r2);
    }

    public static final /* synthetic */ void nf(ChannelTLCornerActPresenter r0, String r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void pf(ChannelTLCornerActPresenter r0, long r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void qf(ChannelTLCornerActPresenter r0, g r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void rf(ChannelTLCornerActPresenter r0, AnchorTaskNotify r1) {
        r0.Df(r1);
    }

    private final void sf(String r6) {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L9;
        com.yy.hiyo.wallet.base.m r1 = (com.yy.hiyo.wallet.base.m) r0.U(com.yy.hiyo.wallet.base.m.class);
        if (r1 == null) goto L9;
        BalanceKvoInfo r2 = r1.Sf();
        if (r2 == null) goto L9;
        long r3 = r2.getDiamondAmount();
    L11:
        if (r3 > 0) goto L18;
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L19;
        i0 r5 = (i0) r4.U(i0.class);
        if (r5 == null) goto L20;
        r5.nO(r6);
        return;
    L20:
        return;
    L19:
        return;
    L18:
        return;
    L9:
        r3 = 0;
        goto L11
    }

    private final com.yy.hiyo.channel.component.topact.bean.a tf() {
        if (this.i != null) goto L6;
        this.i = new com.yy.hiyo.channel.component.topact.bean.a();
    L6:
        return this.i;
    }

    private final com.yy.appbase.degrade.b<com.yy.hiyo.channel.component.topact.bean.b> wf() {
        return (com.yy.appbase.degrade.b) this.o.getValue();
    }

    private final void xf(String r4, String r5) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        BasePresenter r0 = getPresenter(ChannelSvgaBgPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getPresenter(ChannelSvgaBgPresenter::class.java)");
        ChannelSvgaBgPresenter.mf((ChannelSvgaBgPresenter) r0, r4, null, 2, null);
        if (r5 == null) goto L13;
        c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L14;
        i0 r7 = (i0) r6.U(i0.class);
        if (r7 == null) goto L15;
        r7.nO(r5);
        return;
    L15:
        return;
    L14:
        return;
    }

    protected void Af(@NotNull com.yy.hiyo.channel.cbase.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        m.l("ChannelTLCornerActPresenter", "super onPageAttachInner", new Object[0]);
        if (r4 == true) goto L14;
        Bf();
        if (Intrinsics.c(getChannel().x().G0("key_anchor", Boolean.FALSE), Boolean.TRUE) == false) goto L7;
        return;
    L7:
        com.yy.hiyo.channel.component.topact.bean.a r5 = tf();
        if (r5 == null) goto L10;
        r5.b(e(), new c(this));
    L10:
        com.yy.hiyo.channel.component.topact.bean.a r6 = tf();
        if (r6 == null) goto L15;
        r6.a(e(), new d(this));
        return;
    L15:
        return;
    }

    protected final void Cf(@Nullable com.yy.hiyo.channel.component.topact.f r1) {
        this.h = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        Af(r2, r3);
    }

    protected final void Ff() {
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).isDestroy() == false) goto L5;
        return;
    L5:
        g r0 = this.k;
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.component.topact.f r1 = this.h;
        if (r1 == null) goto L10;
        Intrinsics.e(r1);
        r1.z0(r0.a(), r0.b(), ef().getCurWindowShow());
        this.k = null;
    L10:
        int r2 = this.l;
        if (r2 == (-1)) goto L17;
        com.yy.hiyo.channel.component.topact.f r3 = this.h;
        if (r3 == null) goto L15;
        r3.setViewVisibility(r2);
    L15:
        this.l = -1;
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Ef();
        this.k = null;
        this.l = -1;
        wf().destroy();
        com.yy.hiyo.channel.component.topact.f r0 = this.h;
        if (r0 == null) goto L5;
        r0.m0();
    L5:
        u.Z(this.p);
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == false) goto L7;
        YYPlaceHolderView r5 = (YYPlaceHolderView) r4;
        if (r5.f() == true) goto L7;
        com.yy.hiyo.channel.component.topact.f r0 = new com.yy.hiyo.channel.component.topact.f(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), getChannel().x().z0());
        this.h = r0;
        Intrinsics.e(r0);
        r5.c(r0);
    L7:
        Ff();
    }

    @NotNull
    public final String uf() {
        return this.m;
    }

    @Nullable
    protected final com.yy.hiyo.channel.component.topact.f vf() {
        return this.h;
    }

    public final void yf(@NotNull com.yy.hiyo.channel.component.topact.bean.b r6) {
        Intrinsics.checkNotNullParameter(r6, "mEntranceBroInfo");
        if (TextUtils.equals(getChannel().e(), r6.h()) == true) goto L6;
        return;
    L6:
        if (Intrinsics.c(r6.p(), Boolean.TRUE) == false) goto L17;
        com.yy.hiyo.channel.component.topact.f r0 = this.h;
        if (r0 == null) goto L10;
        Intrinsics.e(r0);
        r0.setViewVisibility(0);
    L11:
        wf().a(r6, 0);
        if (r6.a() <= 0) goto L14;
        this.j = r6.a();
        u.Z(this.p);
        u.X(this.p, 990);
        return;
    L14:
        u.Z(this.p);
        com.yy.hiyo.channel.component.topact.f r7 = this.h;
        if (r7 == null) goto L23;
        r7.E0("");
        return;
    L23:
        return;
    L10:
        this.l = 0;
        goto L11
    L17:
        com.yy.hiyo.channel.component.topact.f r8 = this.h;
        if (r8 == null) goto L20;
        Intrinsics.e(r8);
        r8.setViewVisibility(8);
        return;
    L20:
        this.l = 8;
    }

    public final void zf(boolean r4) {
        m.l("ChannelTLCornerActPresenter", "onGuideStatusChanged, isOnGuideStatus = " + r4, new Object[0]);
        if (r4 == true) goto L6;
        this.m = "";
        return;
    }
}
