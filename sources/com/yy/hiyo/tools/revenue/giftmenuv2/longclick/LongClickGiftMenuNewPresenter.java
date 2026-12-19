package com.yy.hiyo.tools.revenue.giftmenuv2.longclick;

import android.graphics.Point;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.lifecycle.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.tools.revenue.giftmenuv2.quick.QuickGiftDataModel;
import com.yy.hiyo.tools.revenue.report.ReportTrack;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.k;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.celebration.CelebrationNotify;
import net.ihago.room.srv.celebration.EasyGift;
import net.ihago.room.srv.celebration.GetUserEasySwitchFaceGiftAndStatusRes;
import net.ihago.room.srv.celebration.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class LongClickGiftMenuNewPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> implements com.yy.hiyo.tools.revenue.giftmenuv2.longclick.callback.a, com.yy.hiyo.wallet.base.revenue.gift.e.a {

    @NotNull
    public static final a s = null;
    private long h;

    @Nullable
    private u<Map<Long, FacePoint>> i;

    @Nullable
    private u<Map<Long, FacePoint>> j;

    @NotNull
    private final j k;

    @NotNull
    private final j l;

    @NotNull
    private final j m;

    @NotNull
    private final j n;

    @Nullable
    private GetUserEasySwitchFaceGiftAndStatusRes o;

    @NotNull
    private List<PackageGiftInfo> p;
    private boolean q;

    @NotNull
    private final c r;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<GetUserEasySwitchFaceGiftAndStatusRes> {
        final /* synthetic */ LongClickGiftMenuNewPresenter a;

        b(LongClickGiftMenuNewPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetUserEasySwitchFaceGiftAndStatusRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable GetUserEasySwitchFaceGiftAndStatusRes r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            LongClickGiftMenuNewPresenter.uf(this.a, r5);
            LongClickGiftMenuNewPresenter r7 = this.a;
            Object r0 = null;
            if (r5 == null) goto L13;
            List<EasyGift> r8 = r5.gifts;
            if (r8 == null) goto L13;
            Iterator<T> r9 = r8.iterator();
        L8:
            if (r9.hasNext() == false) goto L12;
            Object r1 = r9.next();
            Boolean r2 = ((EasyGift) r1).already_issue;
            Intrinsics.checkNotNullExpressionValue(r2, "it.already_issue");
            if (r2.booleanValue() == false) goto L8;
            r0 = r1;
        L12:
            r0 = (EasyGift) r0;
        L13:
            if (r0 == null) goto L15;
            boolean r10 = true;
        L16:
            LongClickGiftMenuNewPresenter.tf(r7, r10);
            LongClickGiftMenuNewPresenter.wf(this.a);
            return;
        L15:
            r10 = false;
            goto L16
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.hiyo.proto.callback.f<CelebrationNotify> {
        final /* synthetic */ LongClickGiftMenuNewPresenter a;

        c(LongClickGiftMenuNewPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull CelebrationNotify r3) {
            Intrinsics.checkNotNullParameter(r3, "notify");
            if (r3.uri != Uri.UriGrantedFreeEasyGiftToUser) goto L9;
            m.l("GiftMenuNewPresenter", "发放通知", new Object[0]);
            com.yy.hiyo.wallet.base.revenue.prop.e r4 = ((k) ServiceManagerProxy.getService(k.class)).qm(this.a.e());
            if (r4 == null) goto L7;
            r4.v(null);
        L7:
            LongClickGiftMenuNewPresenter.tf(this.a, true);
            LongClickGiftMenuNewPresenter.wf(this.a);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.room.srv.celebration";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((CelebrationNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class d implements l {
        final /* synthetic */ LongClickGiftMenuNewPresenter a;

        d(LongClickGiftMenuNewPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.bubble.l
        public void onDismiss() {
            LongClickGiftMenuNewPresenter.nf(this.a).clear();
            LongClickGiftMenuNewPresenter.sf(this.a);
        }
    }

    @SourceDebugExtension
    public static final class e implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<? extends GiftItemInfo>> {
        final /* synthetic */ LongClickGiftMenuNewPresenter a;
        final /* synthetic */ long b;
        final /* synthetic */ View c;
        final /* synthetic */ BubbleStyle.ArrowDirection d;

        e(LongClickGiftMenuNewPresenter r1, long r2, View r4, BubbleStyle.ArrowDirection r5) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
            this.d = r5;
        }

        public void a(@Nullable List<? extends GiftItemInfo> r5) {
            LongClickGiftMenuNewPresenter.lf(this.a).clear();
            if (r5 == null) goto L17;
            LongClickGiftMenuNewPresenter r0 = this.a;
            Iterator<T> r6 = r5.iterator();
        L6:
            if (r6.hasNext() == false) goto L17;
            GiftItemInfo r1 = (GiftItemInfo) r6.next();
            k r2 = (k) ServiceManagerProxy.getService(k.class);
            if (r2 == null) goto L14;
            com.yy.hiyo.wallet.base.revenue.prop.e r3 = r2.qm(r0.e());
            if (r3 == null) goto L14;
            com.yy.hiyo.wallet.base.revenue.gift.e r4 = r3.I();
            if (r4 == null) goto L14;
            PackageGiftInfo r7 = r4.e(r1.getPropsId());
        L15:
            if (r7 == null) goto L6;
            r7.setGiftItemInfo(r1);
            LongClickGiftMenuNewPresenter.lf(r0).add(r7);
        L14:
            r7 = null;
        L17:
            LongClickGiftMenuNewPresenter.vf(this.a, this.b, this.c, this.d);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<? extends GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, @Nullable String r3) {
            m.l("GiftMenuNewPresenter", "showGiftMenu return onFailed code: " + r2, new Object[0]);
        }
    }

    public static final class f implements l {
        final /* synthetic */ LongClickGiftMenuNewPresenter a;

        f(LongClickGiftMenuNewPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.bubble.l
        public void onDismiss() {
            LongClickGiftMenuNewPresenter.rf(this.a);
        }
    }

    static {
        s = new a(null);
    }

    public LongClickGiftMenuNewPresenter() {
        this.k = kotlin.k.b(new LongClickGiftMenuNewPresenter$mBubbleQuickGiftGuideView$2(this));
        this.l = kotlin.k.b(new LongClickGiftMenuNewPresenter$menuContainer$2(this));
        this.m = kotlin.k.b(LongClickGiftMenuNewPresenter$dataModel$2.INSTANCE);
        this.n = kotlin.k.b(new LongClickGiftMenuNewPresenter$mBinder$2(this));
        this.p = new ArrayList();
        this.r = new c(this);
    }

    private final com.yy.hiyo.tools.revenue.giftmenuv2.guide.c Af() {
        return (com.yy.hiyo.tools.revenue.giftmenuv2.guide.c) this.k.getValue();
    }

    private final com.yy.hiyo.tools.revenue.giftmenuv2.longclick.d Bf() {
        return (com.yy.hiyo.tools.revenue.giftmenuv2.longclick.d) this.l.getValue();
    }

    private final void Cf() {
        Bf().hc();
        Ff();
    }

    private final void Ef() {
        u<Map<Long, FacePoint>> r0 = this.j;
        if (r0 != null) goto L5;
    L8:
        this.j = null;
        return;
    L5:
        if (isDestroyed() == false) goto L7;
        return;
    L7:
        ((SeatLocationPresenter) getPresenter(SeatLocationPresenter.class)).e5().o(r0);
        goto L8
    }

    private final void Ff() {
        u<Map<Long, FacePoint>> r0 = this.i;
        if (r0 != null) goto L5;
    L8:
        this.i = null;
        return;
    L5:
        if (isDestroyed() == false) goto L7;
        return;
    L7:
        ((SeatLocationPresenter) getPresenter(SeatLocationPresenter.class)).e5().o(r0);
        goto L8
    }

    private final void Gf(final long r11, final View r13, final BubbleStyle.ArrowDirection r14) {
        List<PackageGiftInfo> r0 = this.p;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        if (r1 == false) goto L13;
        m.l("GiftMenuNewPresenter", "showGiftMenu return giftList isNullOrEmpty", new Object[0]);
        return;
    L13:
        final Ref$ObjectRef r6 = new Ref$ObjectRef();
        if (this.i != null) goto L17;
        u<Map<Long, FacePoint>> r2 = new com.yy.hiyo.tools.revenue.giftmenuv2.longclick.f(r11, r6, this, r13, r14);
        this.i = r2;
        ((SeatLocationPresenter) getPresenter(SeatLocationPresenter.class)).e5().j(mo770getLifeCycleOwner(), r2);
        ReportTrack.a.l(e(), B());
        return;
    L17:
        m.l("GiftMenuNewPresenter", "showGiftMenu", new Object[0]);
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L10
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [T, android.graphics.Point, com.yy.appbase.common.FacePoint] */
    private static final void Hf(long r7, Ref$ObjectRef r9, LongClickGiftMenuNewPresenter r10, View r11, BubbleStyle.ArrowDirection r12, Map r13) {
        Intrinsics.checkNotNullParameter(r9, "$point");
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Intrinsics.checkNotNullParameter(r11, "$view");
        Intrinsics.checkNotNullParameter(r12, "$arrow");
        ?? r8 = (FacePoint) r13.get(Long.valueOf(r7));
        if (r8 == 0) goto L24;
        T r14 = r9.element;
        if (r14 == 0) goto L21;
        FacePoint r15 = (FacePoint) r14;
        boolean r0 = true;
        if (r15 != null) goto L9;
    L11:
        boolean r16 = false;
    L12:
        if (r16 == false) goto L24;
        FacePoint r17 = (FacePoint) r14;
        if (r17 != null) goto L16;
    L18:
        r0 = false;
    L19:
        if (r0 == true) goto L21;
    L16:
        if (((Point) r8).y != ((Point) r17).y) goto L18;
    L9:
        if (((Point) r8).x != ((Point) r15).x) goto L11;
        r16 = true;
    L21:
        if (r14 == 0) goto L23;
        return;
    L23:
        r9.element = r8;
        com.yy.hiyo.tools.revenue.giftmenuv2.longclick.d r1 = r10.Bf();
        List<PackageGiftInfo> r2 = r10.xf(r10.p);
        RelativeLayout r4 = r10.ef().getExtLayer();
        Intrinsics.checkNotNullExpressionValue(r4, "window.extLayer");
        r1.jc(r2, r11, r4, r12, new d(r10));
        return;
    L24:
        r10.Cf();
    }

    private final void Jf() {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (d1.g("key_long_click_gift_guide", false) == false) goto L8;
    L16:
        m.l("GiftMenuNewPresenter", "showGuide return, already show alreadyIssue " + this.q, new Object[0]);
        return;
    L8:
        if (this.q == false) goto L16;
        final long r3 = com.yy.appbase.account.b.n();
        if (this.j != null) goto L14;
        u<Map<Long, FacePoint>> r0 = new com.yy.hiyo.tools.revenue.giftmenuv2.longclick.e(r3, this);
        this.j = r0;
        ((SeatLocationPresenter) getPresenter(SeatLocationPresenter.class)).e5().j(mo770getLifeCycleOwner(), r0);
        return;
    L14:
        m.l("GiftMenuNewPresenter", "showGuide return", new Object[0]);
    }

    private static final void Kf(long r10, LongClickGiftMenuNewPresenter r12, Map r13) {
        Intrinsics.checkNotNullParameter(r12, "this$0");
        FacePoint r1 = (FacePoint) r13.get(Long.valueOf(r10));
        if (r1 == null) goto L6;
        d1.u("key_long_click_gift_guide", true);
        com.yy.hiyo.tools.revenue.giftmenuv2.guide.c r0 = r12.Af();
        RelativeLayout r2 = r12.ef().getExtLayer();
        Intrinsics.checkNotNullExpressionValue(r2, "window.extLayer");
        BubbleStyle.ArrowDirection r3 = BubbleStyle.ArrowDirection.Up;
        f r4 = new f(r12);
        String r5 = x0.k(R.string.tips_long_click_send_gift);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.tips_long_click_send_gift)");
        com.yy.hiyo.tools.revenue.giftmenuv2.guide.c.h(r0, r1, r2, r3, r4, r5, false, false, 96, null);
        return;
    }

    public static /* synthetic */ void jf(long r0, Ref$ObjectRef r2, LongClickGiftMenuNewPresenter r3, View r4, BubbleStyle.ArrowDirection r5, Map r6) {
        Hf(r0, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ void kf(long r0, LongClickGiftMenuNewPresenter r2, Map r3) {
        Kf(r0, r2, r3);
    }

    public static final /* synthetic */ List lf(LongClickGiftMenuNewPresenter r0) {
        return r0.p;
    }

    public static final /* synthetic */ com.yy.hiyo.tools.revenue.giftmenuv2.guide.c mf(LongClickGiftMenuNewPresenter r0) {
        return r0.Af();
    }

    public static final /* synthetic */ com.yy.hiyo.tools.revenue.giftmenuv2.longclick.d nf(LongClickGiftMenuNewPresenter r0) {
        return r0.Bf();
    }

    public static final /* synthetic */ long pf(LongClickGiftMenuNewPresenter r2) {
        return r2.h;
    }

    public static final /* synthetic */ void qf(LongClickGiftMenuNewPresenter r0) {
        r0.Cf();
    }

    public static final /* synthetic */ void rf(LongClickGiftMenuNewPresenter r0) {
        r0.Ef();
    }

    public static final /* synthetic */ void sf(LongClickGiftMenuNewPresenter r0) {
        r0.Ff();
    }

    public static final /* synthetic */ void tf(LongClickGiftMenuNewPresenter r0, boolean r1) {
        r0.q = r1;
    }

    public static final /* synthetic */ void uf(LongClickGiftMenuNewPresenter r0, GetUserEasySwitchFaceGiftAndStatusRes r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void vf(LongClickGiftMenuNewPresenter r0, long r1, View r3, BubbleStyle.ArrowDirection r4) {
        r0.Gf(r1, r3, r4);
    }

    public static final /* synthetic */ void wf(LongClickGiftMenuNewPresenter r0) {
        r0.Jf();
    }

    private final List<PackageGiftInfo> xf(List<PackageGiftInfo> r9) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r10 = r9.iterator();
    L3:
        boolean r2 = false;
        if (r10.hasNext() == false) goto L13;
        Object r1 = r10.next();
        PackageGiftInfo r3 = (PackageGiftInfo) r1;
        if (r3.getCount() <= 0) goto L8;
    L9:
        r2 = true;
    L10:
        if (r2 == false) goto L3;
        r0.add(r1);
        goto L3
    L8:
        if (com.yy.hiyo.wallet.base.revenue.gift.c.o(r3.getGiftItemInfo()) <= 0) goto L10;
    L13:
        if (r0.size() > 3) goto L15;
        return r0;
    L15:
        return r0.subList(0, 3);
    }

    private final QuickGiftDataModel yf() {
        return (QuickGiftDataModel) this.m.getValue();
    }

    private final com.yy.base.event.kvo.helper.a zf() {
        return (com.yy.base.event.kvo.helper.a) this.n.getValue();
    }

    public void Df(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L12;
        zf().d(getChannel().T2().g6());
        r.o().B(this.r);
        k r4 = (k) ServiceManagerProxy.getService(k.class);
        if (r4 == null) goto L13;
        com.yy.hiyo.wallet.base.revenue.prop.e r5 = r4.qm(e());
        if (r5 == null) goto L14;
        com.yy.hiyo.wallet.base.revenue.gift.e r6 = r5.I();
        if (r6 == null) goto L15;
        r6.c(this);
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public /* bridge */ /* synthetic */ void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        Df((com.yy.hiyo.channel.plugins.voiceroom.b) r1, r2);
    }

    public final void If(@NotNull View r11, long r12, @NotNull BubbleStyle.ArrowDirection r14) {
        Intrinsics.checkNotNullParameter(r11, "view");
        Intrinsics.checkNotNullParameter(r14, "arrow");
        Cf();
        this.h = r12;
        GetUserEasySwitchFaceGiftAndStatusRes r0 = this.o;
        ArrayList r1 = null;
        if (r0 == null) goto L5;
        List<EasyGift> r2 = r0.gifts;
    L7:
        if (r2 != null) goto L9;
    L12:
        boolean r3 = true;
    L13:
        if (r3 == false) goto L15;
    L27:
        m.l("GiftMenuNewPresenter", "showGiftMenu return uid: " + r12, new Object[0]);
        return;
    L15:
        if (r12 <= 0) goto L27;
        GetUserEasySwitchFaceGiftAndStatusRes r4 = this.o;
        if (r4 == null) goto L25;
        List<EasyGift> r5 = r4.gifts;
        if (r5 == null) goto L25;
        r1 = new ArrayList(kotlin.collections.r.w(r5, 10));
        Iterator<T> r6 = r5.iterator();
    L23:
        if (r6.hasNext() == false) goto L25;
        r1.add(Integer.valueOf((int) ((EasyGift) r6.next()).gift_id.longValue()));
    L25:
        ((k) ServiceManagerProxy.getService(k.class)).On(GiftChannel.VOICE_ROOM_USED_CHANNEL.getChannel(), r1, new e(this, r12, r11, r14));
        return;
    L9:
        if (r2.isEmpty() == true) goto L12;
        r3 = false;
        goto L13
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.e.a
    public void Qd() {
        yf().a(e(), B(), new b(this));
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.e.a
    public void be() {
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Cf();
        r.o().S(this.r);
        Af().f();
        Ef();
        Ff();
        this.p.clear();
        zf().a();
        k r0 = (k) ServiceManagerProxy.getService(k.class);
        if (r0 == null) goto L10;
        com.yy.hiyo.wallet.base.revenue.prop.e r1 = r0.qm(e());
        if (r1 == null) goto L11;
        com.yy.hiyo.wallet.base.revenue.gift.e r2 = r1.I();
        if (r2 == null) goto L12;
        r2.b(this);
        return;
    L12:
        return;
    L11:
        return;
    }

    @KvoMethodAnnotation(name = "isSeatChanged", sourceClass = SeatData.class)
    public final void onSeatDataChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.weight.extensions.k.w(this, new AnonymousClass1(this));
    }

    @Override // com.yy.hiyo.tools.revenue.giftmenuv2.longclick.callback.a
    public void p() {
        Cf();
        ShowGiftPanelParam r0 = new ShowGiftPanelParam(31);
        List<PackageGiftInfo> r1 = this.p;
        if (r1 == null) goto L7;
        PackageGiftInfo r2 = (PackageGiftInfo) kotlin.collections.r.j0(r1);
        if (r2 == null) goto L7;
        int r3 = r2.getPropId();
    L8:
        r0.setPropId(r3);
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).zf(r0);
        return;
    L7:
        r3 = 0;
        goto L8
    }

    @Override // com.yy.hiyo.tools.revenue.giftmenuv2.longclick.callback.a
    public void w0(@NotNull PackageGiftInfo r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        StringBuilder r0 = new StringBuilder();
        r0.append("onItemClick  uid ");
        r0.append(this.h);
        r0.append(" propid ");
        GiftItemInfo r1 = r7.getGiftItemInfo();
        Integer r2 = null;
        if (r1 == null) goto L5;
        Integer r3 = Integer.valueOf(r1.getPropsId());
    L6:
        r0.append(r3);
        r0.append(" count  ");
        r0.append(r7.getCount());
        m.l("GiftMenuNewPresenter", r0.toString(), new Object[0]);
        if (this.h > 0) goto L9;
        return;
    L9:
        if (r7.getGiftItemInfo() == null) goto L26;
        ReportTrack r4 = ReportTrack.a;
        GiftItemInfo r5 = r7.getGiftItemInfo();
        if (r5 == null) goto L14;
        r2 = Integer.valueOf(r5.getPropsId());
    L14:
        r4.m(String.valueOf(r2), e(), B());
        g0 r6 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r6 == null) goto L23;
        UserInfoKS r8 = r6.u3(this.h);
        if (r8 == null) goto L24;
        ArrayList r9 = new ArrayList();
        com.yy.hiyo.wallet.base.revenue.gift.param.b r10 = new com.yy.hiyo.wallet.base.revenue.gift.param.b();
        r10.n(r8);
        r9.add(r10);
        if (isDestroyed() == true) goto L25;
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).Df(new com.yy.hiyo.wallet.base.revenue.prop.bean.e(r9, r7.getGiftItemInfo(), 31, 1));
        return;
    L25:
        return;
    L24:
        return;
    L23:
        return;
    L26:
        return;
    L5:
        r3 = null;
        goto L6
    }
}
