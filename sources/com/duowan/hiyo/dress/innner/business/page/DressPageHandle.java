package com.duowan.hiyo.dress.innner.business.page;

import android.content.Context;
import android.widget.RelativeLayout;
import com.duowan.hiyo.dress.base.bean.DressCustomizationOperationInfo;
import com.duowan.hiyo.dress.base.bean.DressFaceBSInfo;
import com.duowan.hiyo.dress.base.bean.DressResourceInfo;
import com.duowan.hiyo.dress.base.bean.DressUpInfo;
import com.duowan.hiyo.dress.base.bean.DressUpItem;
import com.duowan.hiyo.dress.base.bean.DressUpListInfo;
import com.duowan.hiyo.dress.innner.business.face.DressFacePageHandle;
import com.duowan.hiyo.dress.innner.business.mall.detail.DressMallProductInfoPanel;
import com.duowan.hiyo.dress.innner.business.page.bean.DressPageData;
import com.duowan.hiyo.dress.innner.business.page.bean.OperateStep;
import com.duowan.hiyo.dress.innner.business.page.guide.DressSaveGuidePresenter;
import com.duowan.hiyo.dress.innner.business.paint.PaintPanelHandle;
import com.duowan.hiyo.dress.innner.business.shopcart.data.CartItem;
import com.duowan.hiyo.dress.innner.service.DressMallCategoryData;
import com.duowan.hiyo.dress.innner.service.DressMallData;
import com.duowan.hiyo.dress.innner.service.ItemUiState;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.MallItem;
import com.duowan.hiyo.dress.innner.service.SubMallTab;
import com.duowan.hiyo.dress.innner.service.TopMallTab;
import com.duowan.hiyo.dress.innner.service.WardrobeTab;
import com.duowan.hiyo.dress.innner.service.o;
import com.duowan.hiyo.dress.innner.service.p;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.cevent.CEventName;
import com.yy.appbase.cevent.CEventReportService;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelDynamicInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.GameDialogType;
import commodity.CommodityType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.dressup.DressItem;
import net.ihago.money.api.dressup.ItemResult;
import net.ihago.money.api.dressup.PriceItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressPageHandle implements com.duowan.hiyo.dress.base.dresspage.c, com.duowan.hiyo.dress.innner.business.page.service.b, com.duowan.hiyo.dress.innner.business.page.service.a {

    @NotNull
    public static final a D = null;

    @NotNull
    private final kotlin.j A;

    @NotNull
    private final kotlin.j B;

    @NotNull
    private final PaintPanelHandle.a C;

    @NotNull
    private final com.duowan.hiyo.dress.base.dresspage.a a;

    @NotNull
    private final com.duowan.hiyo.dress.base.dresspage.b b;

    @NotNull
    private final Function1<DressPageHandle, Unit> c;

    @NotNull
    private final DressPageData d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;
    private int g;

    @Nullable
    private DressPage h;

    @Nullable
    private l i;

    @NotNull
    private final kotlin.j j;

    @Nullable
    private e0 k;

    @Nullable
    private DressOperate l;

    @Nullable
    private TopMallTab m;

    @Nullable
    private SubMallTab n;

    @Nullable
    private List<? extends MallBaseItem> o;

    @Nullable
    private MallBaseItem p;

    @Nullable
    private DressMallProductInfoPanel q;

    @NotNull
    private final com.duowan.hiyo.dress.innner.business.page.entrancedialog.b r;

    @Nullable
    private DressSaveGuidePresenter s;
    private boolean t;

    @Nullable
    private com.duowan.hiyo.dress.base.bean.g u;

    @Nullable
    private com.duowan.hiyo.dress.base.e v;

    @NotNull
    private final kotlin.j w;

    @NotNull
    private final kotlin.j x;

    @Nullable
    private TopMallTab y;

    @NotNull
    private final DressFacePageHandle z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.duowan.hiyo.dress.innner.business.face.g {
        final /* synthetic */ DressPageHandle a;

        b(DressPageHandle r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.dress.innner.business.face.g
        @NotNull
        public DressPageData a() {
            return DressPageHandle.E(this.a);
        }

        @Override // com.duowan.hiyo.dress.innner.business.face.g
        public void b(@NotNull DressCustomizationOperationInfo r2) {
            Intrinsics.checkNotNullParameter(r2, "faceBSInfo");
            DressPageHandle.j(this.a, r2.getFaceBSList());
        }

        @Override // com.duowan.hiyo.dress.innner.business.face.g
        @Nullable
        public DressPage getPage() {
            return DressPageHandle.D(this.a);
        }
    }

    @SourceDebugExtension
    public static final class c implements PaintPanelHandle.a {
        final /* synthetic */ DressPageHandle a;

        c(DressPageHandle r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.dress.innner.business.paint.PaintPanelHandle.a
        public void A(@NotNull MallBaseItem r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "item");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.COLOR);
            this.a.M0(r2, r3);
        }

        @Override // com.duowan.hiyo.dress.innner.business.paint.PaintPanelHandle.a
        public void B(@Nullable MallBaseItem r1) {
        }

        @Override // com.duowan.hiyo.dress.innner.business.paint.PaintPanelHandle.a
        @NotNull
        public String getRoomId() {
            String r0 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud().a().a();
            if (r0 != null) goto L6;
            return "";
        L6:
            return r0;
        }

        @Override // com.duowan.hiyo.dress.innner.business.paint.PaintPanelHandle.a
        @NotNull
        public String z() {
            return ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud().a().b();
        }
    }

    public static final class d implements com.duowan.hiyo.dress.innner.business.shopcart.data.a {
        final /* synthetic */ DressPageHandle a;

        d(DressPageHandle r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.dress.innner.business.shopcart.data.a
        @NotNull
        public List<CartItem> a(@NotNull List<com.duowan.hiyo.dress.innner.service.c> r2) {
            Intrinsics.checkNotNullParameter(r2, "commodities");
            return DressPageHandle.r(this.a, r2);
        }
    }

    @SourceDebugExtension
    public static final class e implements com.duowan.hiyo.dress.base.e {
        final /* synthetic */ DressPageHandle a;

        e(DressPageHandle r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.dress.base.e
        public void a(long r2) {
            DressPage r3 = DressPageHandle.D(this.a);
            if (r3 == null) goto L6;
            r3.T4(R.drawable.dress_toast_top_error_icon, R.string.dress_collect_faild);
            return;
        }

        @Override // com.duowan.hiyo.dress.base.e
        public void b(boolean r8, @NotNull List<DressItem> r9) {
            Intrinsics.checkNotNullParameter(r9, "list");
            DressPageHandle r0 = this.a;
            Iterator<T> r1 = r9.iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            DressItem r2 = (DressItem) r1.next();
            Long r4 = r2.id;
            Intrinsics.checkNotNullExpressionValue(r4, "it.id");
            long r5 = r4.longValue();
            Integer r3 = r2.category;
            Intrinsics.checkNotNullExpressionValue(r3, "it.category");
            DressPageHandle.k(r0, new com.duowan.hiyo.dress.innner.service.c(r5, r3.intValue()), r8);
            goto L4
        L6:
            DressPageHandle.o(this.a, r9, r8);
            DressPage r10 = DressPageHandle.D(this.a);
            if (r10 == null) goto L11;
            r10.C4(r8);
            return;
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ DressPageHandle a;
        final /* synthetic */ com.duowan.hiyo.dress.base.bean.f b;

        public f(DressPageHandle r1, com.duowan.hiyo.dress.base.bean.f r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DressPageHandle.P(this.a, this.b);
        }
    }

    public static final class g extends l.f {
        final /* synthetic */ DressPageHandle a;

        g(DressPageHandle r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r2) {
            DressPageHandle.x(this.a).invoke(this.a);
            DressPageHandle.t(this.a).m();
            DressPageHandle.U(this.a, null);
            DressPageHandle.b0(this.a);
            this.a.onDestroy();
        }
    }

    @SourceDebugExtension
    public static final class h implements Runnable {
        final /* synthetic */ DressPageHandle a;
        final /* synthetic */ e0 b;

        public h(DressPageHandle r1, e0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            final DressPageHandle r0 = this.a;
            final e0 r2 = this.b;
            DressPageHandle.p(r0, false, new DressPageHandle$showDressPage$2$2$2$1(r0, r2));
        }
    }

    static {
        D = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DressPageHandle(@NotNull com.duowan.hiyo.dress.base.dresspage.a r3, @NotNull com.duowan.hiyo.dress.base.dresspage.b r4, @NotNull Function1<? super DressPageHandle, Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r4, "appHandle");
        Intrinsics.checkNotNullParameter(r5, "finishCallback");
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = new DressPageData(com.yy.appbase.account.b.n(), new d(this));
        this.f = new com.yy.base.event.kvo.helper.a(this);
        this.g = 1;
        this.j = k.b(DressPageHandle$loadingResources$2.INSTANCE);
        this.r = new com.duowan.hiyo.dress.innner.business.page.entrancedialog.b();
        this.w = k.b(new DressPageHandle$mPaintHandle$2(this));
        this.x = k.b(new DressPageHandle$operateTimeoutTask$2(this));
        this.z = new DressFacePageHandle(r4, new b(this));
        this.A = k.b(new DressPageHandle$mallUiStateData$2(this));
        this.B = k.b(new DressPageHandle$mallBehavior$2(this));
        this.C = new c(this);
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a A(DressPageHandle r0) {
        return r0.f;
    }

    private final Set<DressResourceInfo> A0() {
        return (Set) this.j.getValue();
    }

    public static final /* synthetic */ DressPageHandle$mallUiStateData$2.a B(DressPageHandle r0) {
        return r0.E0();
    }

    private final PaintPanelHandle B0() {
        return (PaintPanelHandle) this.w.getValue();
    }

    public static final /* synthetic */ DressOperate C(DressPageHandle r0) {
        return r0.l;
    }

    private final void C0() {
        ((p) ServiceManagerProxy.getService(p.class)).LL();
        this.f.d(this.d.getOperateStep());
    }

    public static final /* synthetic */ DressPage D(DressPageHandle r0) {
        return r0.h;
    }

    private final DressPageHandle$mallBehavior$2.AnonymousClass1 D0() {
        return (DressPageHandle$mallBehavior$2.AnonymousClass1) this.B.getValue();
    }

    public static final /* synthetic */ DressPageData E(DressPageHandle r0) {
        return r0.d;
    }

    private final DressPageHandle$mallUiStateData$2.a E0() {
        return (DressPageHandle$mallUiStateData$2.a) this.A.getValue();
    }

    public static final /* synthetic */ DressMallProductInfoPanel F(DressPageHandle r0) {
        return r0.q;
    }

    private final Runnable F0() {
        return (Runnable) this.x.getValue();
    }

    public static final /* synthetic */ void G(DressPageHandle r0, e0 r1) {
        r0.H0(r1);
    }

    public static final /* synthetic */ void H(DressPageHandle r0, String r1, MallBaseItem r2, TopMallTab r3) {
        r0.I0(r1, r2, r3);
    }

    private final void H0(e0 r3) {
        if (Intrinsics.c(this.k, r3) == false) goto L5;
        this.k = null;
    L5:
        l r0 = this.i;
        if (r0 == null) goto L8;
        r3.jc(r0, false);
    L8:
        A0().clear();
        DressPage r4 = this.h;
        if (r4 == null) goto L11;
        r4.hideLoading();
    L11:
        DressPage r5 = this.h;
        if (r5 == null) goto L15;
        r5.onDestroy();
        return;
    }

    public static final /* synthetic */ boolean I(DressPageHandle r0) {
        return r0.J0();
    }

    private final void I0(String r23, MallBaseItem r24, TopMallTab r25) {
        TopMallTab r2 = this.m;
        long r3 = -1;
        if (r2 == null) goto L7;
        com.duowan.hiyo.dress.innner.service.c r4 = r2.getKey();
        if (r4 == null) goto L7;
        long r11 = r4.b();
    L8:
        SubMallTab r5 = this.n;
        if (r5 == null) goto L13;
        com.duowan.hiyo.dress.innner.service.c r6 = r5.getKey();
        if (r6 == null) goto L13;
        r3 = r6.b();
    L13:
        long r14 = r3;
        int r13 = r.m0(this.d.getMallData().getTabs(), this.m) + 1;
        TopMallTab r7 = this.m;
        if (r7 == null) goto L18;
        List<SubMallTab> r8 = r7.getSubTabs();
        if (r8 == null) goto L18;
        int r9 = r.m0(r8, this.n);
    L19:
        int r16 = r9 + 1;
        long r10 = this.d.getItemUiState(r24.getKey()).getSelectPrice();
        boolean r12 = r24 instanceof MallItem;
        MallItem r15 = null;
        if (r12 == false) goto L22;
        MallItem r17 = (MallItem) r24;
    L23:
        if (r17 == null) goto L40;
        List<PriceItem> r18 = r17.getPriceList();
        if (r18 == null) goto L40;
        Iterator<T> r19 = r18.iterator();
    L28:
        if (r19.hasNext() == false) goto L38;
        Object r20 = r19.next();
        Long r110 = ((PriceItem) r20).id;
        if (r110 != null) goto L33;
    L35:
        boolean r111 = false;
    L36:
        if (r111 == false) goto L28;
    L39:
        PriceItem r21 = (PriceItem) r20;
    L41:
        long r22 = 0;
        if (r21 == null) goto L46;
        Long r26 = r21.valid_seconds;
        if (r26 == null) goto L46;
        long r112 = r26.longValue();
    L52:
        if (r21 == null) goto L56;
        Long r27 = r21.price;
        if (r27 == null) goto L56;
        r22 = r27.longValue();
    L60:
        TopMallTab r28 = this.m;
        if ((r28 instanceof WardrobeTab) == false) goto L63;
        int r113 = 1;
    L66:
        com.duowan.hiyo.dress.innner.business.hiido.e.a.B(r24.getKey(), r23, r113, r11, r13, r14, r16, D0().e(), String.valueOf(r112), String.valueOf(r22), ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).sN().b(), r25);
        return;
    L63:
        if (r28 == null) goto L65;
        r113 = 2;
        goto L66
    L65:
        r113 = -1;
    L56:
        if (r12 == false) goto L58;
        r15 = (MallItem) r24;
    L58:
        if (r15 == null) goto L60;
        r22 = r15.getPrice();
    L46:
        if (r12 == false) goto L48;
        MallItem r29 = (MallItem) r24;
    L49:
        if (r29 == null) goto L51;
        r112 = r29.getValidSeconds();
        goto L52
    L51:
        r112 = 0;
        goto L52
    L48:
        r29 = null;
        goto L49
    L33:
        if (r110.longValue() != r10) goto L35;
        r111 = true;
        goto L36
    L38:
        r20 = null;
    L40:
        r21 = null;
        goto L41
    L22:
        r17 = null;
    L18:
        r9 = -1;
    L7:
        r11 = -1;
        goto L8
    }

    public static final /* synthetic */ void J(DressPageHandle r0, int r1, DressUpListInfo r2) {
        r0.L0(r1, r2);
    }

    private final boolean J0() {
        return this.d.getOperateStep().hadChanged();
    }

    public static final /* synthetic */ void K(DressPageHandle r0, DressUpListInfo r1) {
        r0.N0(r1);
    }

    public static final /* synthetic */ void L(DressPageHandle r0, MallBaseItem r1, DressUpListInfo r2) {
        r0.O0(r1, r2);
    }

    private final void L0(int r2, DressUpListInfo r3) {
        this.d.setGender(r2);
        DressUpListInfo r4 = r0(r3);
        this.d.getOperateStep().addStep(r4);
        U0();
        i0();
    }

    public static final /* synthetic */ void M(DressPageHandle r0, DressUpListInfo r1) {
        r0.P0(r1);
    }

    public static final /* synthetic */ void N(DressPageHandle r0, DressUpListInfo r1, boolean r2, n r3) {
        r0.S0(r1, r2, r3);
    }

    private final void N0(DressUpListInfo r4) {
        DressPage r0 = this.h;
        if (r0 == null) goto L5;
        r0.T4(R.drawable.icon_toast_green, R.string.dress_save_successful);
    L5:
        this.d.getOperateStep().onSaveSuccess(r4);
    }

    public static final /* synthetic */ void O(DressPageHandle r0) {
        r0.W0();
    }

    private final void O0(MallBaseItem r2, DressUpListInfo r3) {
        h0(r2, false);
        DressUpListInfo r4 = r0(r3);
        this.d.getOperateStep().addStep(r4);
        U0();
        i0();
    }

    public static final /* synthetic */ void P(DressPageHandle r0, com.duowan.hiyo.dress.base.bean.f r1) {
        r0.Y0(r1);
    }

    private final void P0(DressUpListInfo r2) {
        DressUpListInfo r3 = r0(r2);
        this.d.getOperateStep().addStep(r3);
        U0();
        i0();
    }

    public static final /* synthetic */ void Q(DressPageHandle r0) {
        r0.Z0();
    }

    public static final /* synthetic */ void R(DressPageHandle r0) {
        r0.a1();
    }

    private final void R0() {
        W0();
        u.X(F0(), 20000);
    }

    public static final /* synthetic */ void S(DressPageHandle r0, SubMallTab r1) {
        r0.n = r1;
    }

    private final void S0(final DressUpListInfo r5, final boolean r6, final n<? super Integer, ? super String, ? super Boolean, Unit> r7) {
        com.duowan.hiyo.dress.base.bean.e r0 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud().a();
        com.duowan.hiyo.dress.innner.a.C0267a r1 = com.duowan.hiyo.dress.innner.a.a;
        String r2 = r0.b();
        String r3 = r0.a();
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        r1.n(r2, r3, r5);
        com.duowan.hiyo.dress.innner.business.hiido.e.a.q0(r0.b());
        this.l = DressOperate.SAVE;
        R0();
        ((o) ServiceManagerProxy.getService(o.class)).TL(r5, new DressPageHandle$realSave$1(this, r5, r6, r7));
    }

    public static final /* synthetic */ void T(DressPageHandle r0, TopMallTab r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void U(DressPageHandle r0, com.duowan.hiyo.dress.base.bean.g r1) {
        r0.u = r1;
    }

    public static final /* synthetic */ void V(DressPageHandle r0, MallBaseItem r1) {
        r0.p = r1;
    }

    private final void V0() {
        this.v = new e(this);
        com.duowan.hiyo.dress.base.c r0 = (com.duowan.hiyo.dress.base.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.c.class);
        com.duowan.hiyo.dress.base.e r1 = this.v;
        Intrinsics.e(r1);
        r0.Bb(r1);
    }

    public static final /* synthetic */ void W(DressPageHandle r0, DressOperate r1) {
        r0.l = r1;
    }

    private final void W0() {
        u.Y(F0());
    }

    public static final /* synthetic */ void X(DressPageHandle r0, DressMallProductInfoPanel r1) {
        r0.q = r1;
    }

    private final void X0(int r8, String r9) {
        com.duowan.hiyo.dress.base.bean.d r0 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud();
        com.duowan.hiyo.dress.innner.business.hiido.e r1 = com.duowan.hiyo.dress.innner.business.hiido.e.a;
        int r2 = r0.a().c();
        String r3 = r0.a().b();
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        r1.i(r2, r3, r8, r9, false);
    }

    public static final /* synthetic */ void Y(DressPageHandle r0, List r1) {
        r0.o = r1;
    }

    private final void Y0(com.duowan.hiyo.dress.base.bean.f r4) {
        com.yy.appbase.data.f r0 = com.yy.appbase.data.f.e().f("uid", Long.valueOf(com.yy.appbase.account.b.n()));
        com.duowan.hiyo.dress.base.bean.g r1 = r4.e();
        if (r1 == null) goto L5;
        int r2 = r1.h();
    L6:
        com.yy.appbase.data.f r5 = r0.f("source", Integer.valueOf(r2)).f("deep_link_uri", r4.b()).f("create_ts", Integer.valueOf(SystemUtils.b()));
        com.duowan.hiyo.dress.base.bean.e r3 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).sN();
        r5.f("room_id", r3.a()).f("game_id", r3.b());
        CEventName r6 = CEventName.DRESS_MALL_OPEN;
        String r7 = r5.a();
        Intrinsics.checkNotNullExpressionValue(r7, "builder.buildJson()");
        com.yy.appbase.cevent.a r8 = new com.yy.appbase.cevent.a(r6, r7);
        CEventReportService.a.k(r8);
        return;
    L5:
        r2 = 0;
        goto L6
    }

    public static final /* synthetic */ void Z(DressPageHandle r0, DressUpListInfo r1) {
        r0.g1(r1);
    }

    private final void Z0() {
        DressOperate r0 = DressOperate.RESET_LAST_SAVE;
        if (o0(r0) == true) goto L5;
        return;
    L5:
        DressUpListInfo r1 = ((o) ServiceManagerProxy.getService(o.class)).GB();
        m.l("FTDressPageHandle", "resetToLastSave lastSave " + r1, new Object[0]);
        if (r1 != null) goto L8;
        return;
    L8:
        com.duowan.hiyo.dress.innner.business.hiido.e.a.p0();
        f0(r0, r1, new DressPageHandle$resetToLastSave$1(this));
    }

    public static final /* synthetic */ void a0(DressPageHandle r0, DressUpListInfo r1, List r2) {
        r0.i1(r1, r2);
    }

    private final void a1() {
        DressOperate r0 = DressOperate.RESET_ORIGIN;
        if (o0(r0) == true) goto L5;
        return;
    L5:
        DressUpListInfo r1 = this.d.getOperateStep().getCurrent();
        if (r1 != null) goto L8;
        r1 = ((o) ServiceManagerProxy.getService(o.class)).GB();
    L8:
        m.l("FTDressPageHandle", "resetToOrigin cur " + r1, new Object[0]);
        if (r1 != null) goto L11;
        return;
    L11:
        if (r1.getDressList().isEmpty() == true) goto L16;
        com.duowan.hiyo.dress.innner.business.hiido.e.a.c();
        f0(r0, new DressUpListInfo(r1.getUid(), r1.getGender(), r1.getSkinColor(), r.m(), r1.getFaceBSList()), new DressPageHandle$resetToOrigin$1(this));
        return;
    }

    public static final /* synthetic */ void b0(DressPageHandle r0) {
        r0.j1();
    }

    public static final /* synthetic */ void c0(DressPageHandle r0, DressUpListInfo r1, List r2) {
        r0.m1(r1, r2);
    }

    private final void d0(List<DressFaceBSInfo> r12) {
        DressUpListInfo r0 = this.d.getOperateStep().getCurrent();
        if (r0 != null) goto L6;
        r0 = ((o) ServiceManagerProxy.getService(o.class)).GB();
    L6:
        if (r0 != null) goto L10;
        m.d("FTDressPageHandle", "addBSListChangedStep error, curLastDressUpListInfo = null!", new Object[0]);
        return;
    L10:
        if (com.yy.base.g.f == true) goto L17;
        StringBuilder r3 = new StringBuilder();
        r3.append("addBSListChangedStep ");
        if (r12 == null) goto L15;
        int r4 = r12.size();
    L16:
        r3.append(r4);
        m.l("FTDressPageHandle", r3.toString(), new Object[0]);
        goto L17
    L15:
        r4 = 0;
    L17:
        DressUpListInfo r1 = new DressUpListInfo(com.yy.appbase.account.b.n(), r0.getGender(), r0.getSkinColor(), r0.getDressList(), r12);
        this.d.getOperateStep().addStep(r1);
        i0();
    }

    private static final boolean d1(final DressPageHandle r4, final e0 r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$panelLayer");
        DressPage r0 = r4.h;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.n4());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L10;
        return true;
    L10:
        if (r4.J0() == false) goto L14;
        DressPage r2 = r4.h;
        if (r2 == null) goto L15;
        r2.y4(new DressPageHandle$showDressPage$2$2$1(r4, r5));
    L15:
        return true;
    L14:
        u.X(new h(r4, r5), 200);
        goto L15
    L5:
        r1 = null;
        goto L7
    }

    private final void e0() {
        DressUpListInfo r0 = ((o) ServiceManagerProxy.getService(o.class)).GB();
        if (r0 == null) goto L8;
        this.d.setGender(r0.getGender());
        if (this.d.getOperateStep().isEmpty() == false) goto L9;
        DressUpListInfo r1 = r0(r0);
        this.d.getOperateStep().addStep(r1);
        this.d.getOperateStep().onSaveSuccess(r1);
        return;
    L9:
        return;
    }

    private final void f0(final DressOperate r3, final DressUpListInfo r4, final n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r5) {
        this.l = r3;
        R0();
        this.b.h(r4, new DressPageHandle$callGameRollback$1(r3, this, r5, r4));
    }

    private final void f1(String r3) {
        if (r3 == null) goto L5;
        com.yy.hiyo.game.service.bean.g r0 = new com.yy.hiyo.game.service.bean.g();
        r0.l(r3);
        r0.p(GameDialogType.AppUpgrade);
        ((com.yy.hiyo.game.service.g) ServiceManagerProxy.getService(com.yy.hiyo.game.service.g.class)).J9(r0, null);
        return;
    }

    public static /* synthetic */ boolean g(DressPageHandle r0, e0 r1) {
        return d1(r0, r1);
    }

    private final void g0(com.duowan.hiyo.dress.innner.service.c r2, boolean r3) {
        this.d.getItemUiState(r2).setCollected(r3);
    }

    private final void g1(DressUpListInfo r12) {
        UserInfoKS r5 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r5, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        HashMap r9 = new HashMap();
        ((g0) ServiceManagerProxy.getService(g0.class)).mD(r5, true, false, r12.getGender(), r9, null);
        ToastUtils.m(com.yy.base.g.b, R.string.sync_solo_show_toast, 0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_all_synchronize").p("switch_click_type", "1").p("sync_image_source", "3").p("group_type", "2"));
    }

    private final void h0(MallBaseItem r3, boolean r4) {
        this.d.getItemUiState(r3.getKey()).getSelect().setSelected(r4);
        SubMallTab r5 = r3.getParentTab();
        if (r5 == null) goto L5;
        TopMallTab r6 = r5.getTopTab();
    L6:
        q0(r6, r3.getParentTab());
        return;
    L5:
        r6 = null;
        goto L6
    }

    private final void i0() {
        DressPageData r0 = this.d;
        boolean r2 = true;
        if (r0.getOperateStep().getLast() == null) goto L5;
        boolean r1 = true;
    L6:
        r0.setCanBack(r1);
        DressPageData r3 = this.d;
        if (r3.getOperateStep().getNext() != null) goto L10;
        r2 = false;
    L10:
        r3.setCanRecover(r2);
        return;
    L5:
        r1 = false;
        goto L6
    }

    private final void i1(DressUpListInfo r12, List<ItemResult> r13) {
        ArrayList r5 = new ArrayList();
        Iterator<T> r0 = r12.getDressList().iterator();
    L4:
        if (r0.hasNext() == false) goto L26;
        DressUpInfo r1 = (DressUpInfo) r0.next();
        Iterator<T> r2 = r13.iterator();
    L7:
        if (r2.hasNext() == false) goto L22;
        Object r3 = r2.next();
        ItemResult r4 = (ItemResult) r3;
        Long r6 = r4.id;
        long r7 = r1.getDressItem().getId();
        if (r6 != null) goto L12;
    L19:
        boolean r8 = false;
    L20:
        if (r8 == false) goto L7;
    L24:
        if (((ItemResult) r3) != null) goto L4;
        r5.add(r1);
        goto L4
    L12:
        if (r6.longValue() != r7) goto L19;
        Integer r9 = r4.category;
        int r10 = r1.getDressItem().getCategory();
        if (r9 == null) goto L19;
        if (r9.intValue() != r10) goto L19;
        r8 = true;
        goto L20
    L22:
        r3 = null;
        goto L24
    L26:
        DressUpListInfo r14 = new DressUpListInfo(r12.getUid(), r12.getGender(), r12.getSkinColor(), r5, r12.getFaceBSList());
        f0(DressOperate.SAVE_FAIL_TAKEOFF, r14, new DressPageHandle$takeoffSaveFailList$2(this));
    }

    public static final /* synthetic */ void j(DressPageHandle r0, List r1) {
        r0.d0(r1);
    }

    private final void j0(List<DressItem> r2, boolean r3) {
        this.d.updateCollectTab(r2, r3);
    }

    private final void j1() {
        com.duowan.hiyo.dress.base.e r0 = this.v;
        if (r0 == null) goto L6;
        ((com.duowan.hiyo.dress.base.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.c.class)).n8(r0);
        return;
    }

    public static final /* synthetic */ void k(DressPageHandle r0, com.duowan.hiyo.dress.innner.service.c r1, boolean r2) {
        r0.g0(r1, r2);
    }

    private final boolean k0(MallBaseItem r9, String r10) {
        DressUpListInfo r0 = this.d.getOperateStep().getCurrent();
        boolean r1 = false;
        if (r0 == null) goto L16;
        List<DressUpInfo> r2 = r0.getDressList();
        if (r2 == null) goto L16;
        Iterator<T> r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L16;
        DressUpInfo r4 = (DressUpInfo) r3.next();
        if (r4.getDressItem().getId() != r9.getKey().b()) goto L8;
        if (r9.getKey().a() != r4.getDressItem().getCategory()) goto L8;
        if (Intrinsics.c(r4.getDressItem().getColor(), r10) == true) goto L8;
        r1 = true;
    L16:
        return r1;
    }

    public static final /* synthetic */ void m(DressPageHandle r0, MallBaseItem r1, boolean r2) {
        r0.h0(r1, r2);
    }

    private final void m0() {
        ArrayList r0 = new ArrayList();
        DressUpListInfo r1 = this.d.getOperateStep().getCurrent();
        if (r1 == null) goto L12;
        List<DressUpInfo> r2 = r1.getDressList();
        if (r2 == null) goto L12;
        Iterator<T> r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L12;
        DressUpInfo r4 = (DressUpInfo) r3.next();
        int r5 = r4.getDressItem().getCategory();
        if (CommodityType.CommodityTypeMakeUp.getValue() != r5) goto L8;
        r0.add(r4.getDressItem());
    L12:
        this.d.getMallData().updateColorsByDressItem(r0);
    }

    private final void m1(DressUpListInfo r10, List<DressUpInfo> r11) {
        Iterator<T> r0 = r11.iterator();
    L4:
        if (r0.hasNext() == false) goto L17;
        DressUpInfo r1 = (DressUpInfo) r0.next();
        com.duowan.hiyo.dress.base.b r2 = (com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class);
        GameInfo r3 = this.a.a();
        boolean r4 = true;
        if (r3 != null) goto L8;
    L10:
        r4 = false;
    L11:
        if (r4 == false) goto L13;
        String r5 = r1.getUnityResourceUrl();
    L14:
        DressResourceInfo r6 = r2.X7(r5);
        if (r6.isFileValid() == true) goto L4;
        this.f.e(r6.getUrl(), r6);
        goto L4
    L13:
        r5 = r1.getResourceUrl();
        goto L14
    L8:
        if (r3.isUnityGame() != true) goto L10;
    L17:
        Set r7 = r.Y0(r10.getDressList());
        r7.addAll(r11);
        DressUpListInfo r8 = new DressUpListInfo(r10.getUid(), r10.getGender(), r10.getSkinColor(), r.U0(r7), r10.getFaceBSList());
        Iterator<T> r12 = r11.iterator();
    L19:
        if (r12.hasNext() == false) goto L23;
        DressUpInfo r9 = (DressUpInfo) r12.next();
        if (r10.getDressList().contains(r9) == true) goto L19;
        r10.getDressList();
        goto L19
    L23:
        this.l = DressOperate.WEAR;
        R0();
        this.b.j(r8, new DressPageHandle$wearList$4(this));
    }

    public static final /* synthetic */ void n(DressPageHandle r0) {
        r0.i0();
    }

    private final void n0(MallBaseItem r2) {
        this.d.setLastSelectItem(r2);
    }

    public static final /* synthetic */ void o(DressPageHandle r0, List r1, boolean r2) {
        r0.j0(r1, r2);
    }

    private final boolean o0(DressOperate r5) {
        if (this.l == null) goto L14;
        DressPage r0 = this.h;
        if (r0 == null) goto L7;
        boolean r1 = r0.j4();
    L8:
        m.l("FTDressPageHandle", "checkOperate operating: " + this.l + ", next: " + r5 + ", isLoading: " + r1, new Object[0]);
        if (r1 == true) goto L13;
        DressPage r6 = this.h;
        if (r6 == null) goto L13;
        r6.T4(R.drawable.toast_warm_green, R.string.toast_operation_frequent);
    L13:
        return false;
    L7:
        r1 = false;
        goto L8
    L14:
        return true;
    }

    public static final /* synthetic */ void p(DressPageHandle r0, boolean r1, Function1 r2) {
        r0.p0(r1, r2);
    }

    private final void p0(boolean r10, Function1<? super Integer, Unit> r11) {
        com.duowan.hiyo.dress.base.bean.e r0 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud().a();
        boolean r3 = true;
        if (p1.E(com.yy.base.env.l.l()) == false) goto L21;
        String r1 = r0.a();
        if (r1 != null) goto L7;
    L10:
        boolean r2 = true;
    L11:
        if (r2 == false) goto L21;
        if (this.s != null) goto L15;
        this.s = new DressSaveGuidePresenter();
    L15:
        DressSaveGuidePresenter r4 = this.s;
        Intrinsics.e(r4);
        DressPage r5 = this.h;
        Intrinsics.e(r5);
        Context r6 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "page!!.context");
        String r7 = r0.b();
        if (r10 == false) goto L18;
        String r8 = "2";
    L19:
        r4.c(r6, r7, r8, r11);
    L48:
        com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        if (r10 == false) goto L51;
        String r13 = "dress_back_unsaved_click";
    L52:
        com.yy.yylite.commonbase.hiido.a r14 = r12.p("function_id", r13);
        String r15 = r0.a();
        if (r15 != null) goto L55;
        r15 = "";
    L55:
        com.yy.yylite.commonbase.hiido.i.O(r14.p("room_id", r15).p("game_id", r0.b()));
        return;
    L51:
        r13 = "dress_back_click";
        goto L52
    L18:
        r8 = "1";
        goto L19
    L7:
        if (r1.length() == 0) goto L10;
        r2 = false;
    L21:
        if (CommonExtensionsKt.k(r0.a()) == false) goto L47;
        com.yy.hiyo.channel.base.service.j r9 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r0.a());
        if (r9.M2().z7() == 1) goto L26;
        r3 = false;
    L26:
        ChannelDetailInfo r16 = r9.x().a1();
        if (r16 == null) goto L31;
        ChannelDynamicInfo r17 = r16.dynamicInfo;
        if (r17 == null) goto L31;
        Long r18 = Long.valueOf(r17.onlines);
    L32:
        m.l("FTDressPageHandle", "checkRoomGuide canShow:" + r3 + " onlines:" + r18, new Object[0]);
        if (r3 == false) goto L47;
        if (r18 == null) goto L47;
        if (r18.longValue() != 1) goto L47;
        if (this.s != null) goto L42;
        this.s = new DressSaveGuidePresenter();
    L42:
        DressSaveGuidePresenter r19 = this.s;
        Intrinsics.e(r19);
        DressPage r20 = this.h;
        Intrinsics.e(r20);
        Context r21 = r20.getContext();
        Intrinsics.checkNotNullExpressionValue(r21, "page!!.context");
        String r22 = r0.a();
        String r23 = r0.b();
        if (r10 == false) goto L45;
        String r24 = "5";
    L46:
        r19.h(r21, r22, r23, r24, r11);
        goto L48
    L45:
        r24 = "4";
    L31:
        r18 = null;
    L47:
        r11.invoke(0);
        goto L48
    }

    public static final /* synthetic */ DressUpListInfo q(DressPageHandle r0, DressUpListInfo r1) {
        return r0.r0(r1);
    }

    private final void q0(TopMallTab r2, SubMallTab r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (Intrinsics.c(this.m, r2) == true) goto L6;
        return;
    L6:
        if (Intrinsics.c(this.n, r3) == false) goto L11;
        l0();
        return;
    }

    public static final /* synthetic */ List r(DressPageHandle r0, List r1) {
        return r0.u0(r1);
    }

    private final DressUpListInfo r0(DressUpListInfo r9) {
        return new DressUpListInfo(com.yy.appbase.account.b.n(), r9.getGender(), r9.getSkinColor(), r9.getDressList(), r9.getFaceBSList());
    }

    public static final /* synthetic */ void s(DressPageHandle r0, DressResourceInfo r1) {
        r0.v0(r1);
    }

    public static final /* synthetic */ com.duowan.hiyo.dress.base.dresspage.b t(DressPageHandle r0) {
        return r0.b;
    }

    private final DressUpListInfo t0(DressUpListInfo r11, MallBaseItem r12, String r13) {
        long r1 = com.yy.appbase.account.b.n();
        ArrayList r5 = new ArrayList();
        Iterator<T> r0 = r11.getDressList().iterator();
    L4:
        if (r0.hasNext() == false) goto L13;
        DressUpInfo r3 = (DressUpInfo) r0.next();
        if (r3.getDressItem().getId() != r12.getKey().b()) goto L11;
        if (r3.getDressItem().getCategory() != r12.getKey().a()) goto L11;
        r5.add(new DressUpInfo(new DressUpItem(r3.getDressItem().getId(), r3.getDressItem().getCategory(), r13), r3.getResourceUrl(), r3.getUnityResourceUrl(), r3.getUgcResourceUrl()));
    L11:
        r5.add(r3);
        goto L4
    L13:
        return new DressUpListInfo(r1, r11.getGender(), r11.getSkinColor(), r5, r11.getFaceBSList());
    }

    public static final /* synthetic */ SubMallTab u(DressPageHandle r0) {
        return r0.n;
    }

    private final List<CartItem> u0(List<com.duowan.hiyo.dress.innner.service.c> r13) {
        DressMallData r0 = ((o) ServiceManagerProxy.getService(o.class)).M().dressMallOf(com.yy.appbase.account.b.n());
        ArrayList r1 = new ArrayList();
        Iterator<T> r14 = r13.iterator();
    L4:
        if (r14.hasNext() == false) goto L8;
        com.duowan.hiyo.dress.innner.service.c r2 = (com.duowan.hiyo.dress.innner.service.c) r14.next();
        MallItem r3 = r0.mallData(r2.a()).getMallItems().get(r2);
        if (r3 == null) goto L4;
        r1.add(r3);
        goto L4
    L8:
        ArrayList r15 = new ArrayList();
        Iterator r4 = r1.iterator();
    L9:
        boolean r5 = true;
        if (r4.hasNext() == false) goto L19;
        Object r6 = r4.next();
        MallItem r7 = (MallItem) r6;
        if (r7.isBuyed() == false) goto L14;
    L16:
        r5 = false;
    L17:
        if (r5 == false) goto L9;
        r15.add(r6);
        goto L9
    L14:
        if (r7.getPrice() <= 0) goto L16;
    L19:
        ArrayList r8 = new ArrayList(r.w(r15, 10));
        Iterator r16 = r15.iterator();
    L21:
        if (r16.hasNext() == false) goto L23;
        MallItem r9 = (MallItem) r16.next();
        Long r10 = (Long) r.k0(r9.getLabels(), 0);
        CartItem r11 = new CartItem(r9.getKey(), r10, null, r9, this.d.getItemUiState(r9.getKey()), 4, null);
        r11.getSelected().setSelected(true);
        r8.add(r11);
        goto L21
    L23:
        return r8;
    }

    public static final /* synthetic */ TopMallTab v(DressPageHandle r0) {
        return r0.m;
    }

    private final void v0(DressResourceInfo r4) {
        this.f.b(r4.getUrl());
        m.l("FTDressPageHandle", "hide loading " + r4 + ", last:" + A0().size(), new Object[0]);
        A0().remove(r4);
        if (A0().isEmpty() == false) goto L8;
        DressPage r5 = this.h;
        if (r5 == null) goto L9;
        r5.hideLoading();
        return;
    L9:
        return;
    }

    public static final /* synthetic */ com.duowan.hiyo.dress.base.bean.g w(DressPageHandle r0) {
        return r0.u;
    }

    public static final /* synthetic */ Function1 x(DressPageHandle r0) {
        return r0.c;
    }

    private final void x0() {
        ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Sf().forceReq();
    }

    public static final /* synthetic */ boolean y(DressPageHandle r0) {
        return r0.t;
    }

    public static final /* synthetic */ int z(DressPageHandle r0, MallBaseItem r1) {
        return r0.z0(r1);
    }

    private final int z0(MallBaseItem r2) {
        SubMallTab r0 = this.n;
        if (r0 == null) goto L7;
        List<MallBaseItem> r1 = r0.getItems();
        if (r1 == null) goto L7;
        return r1.indexOf(r2);
    L7:
        return -1;
    }

    @NotNull
    public final com.duowan.hiyo.dress.base.dresspage.a G0() {
        return this.a;
    }

    public final void Iv(@NotNull List<? extends MallBaseItem> r10) {
        Intrinsics.checkNotNullParameter(r10, "items");
        if (o0(DressOperate.BUY_SUCCESS_TAKEOFF_CANCEL) == true) goto L5;
        return;
    L5:
        DressUpListInfo r0 = this.d.getOperateStep().getCurrent();
        if (r0 != null) goto L9;
        m.d("FTDressPageHandle", "takeoffList had not to save", new Object[0]);
        return;
    L9:
        ArrayList r7 = new ArrayList();
        Iterator<T> r1 = r0.getDressList().iterator();
    L11:
        if (r1.hasNext() == false) goto L22;
        DressUpInfo r2 = (DressUpInfo) r1.next();
        Iterator<T> r3 = r10.iterator();
    L14:
        if (r3.hasNext() == false) goto L18;
        Object r4 = r3.next();
        if (((MallBaseItem) r4).getKey().c(r2.getDressItem()) == false) goto L14;
    L20:
        if (((MallBaseItem) r4) != null) goto L11;
        r7.add(r2);
        goto L11
    L18:
        r4 = null;
        goto L20
    L22:
        DressUpListInfo r11 = new DressUpListInfo(r0.getUid(), r0.getGender(), r0.getSkinColor(), r7, r0.getFaceBSList());
        f0(DressOperate.BUY_SUCCESS_TAKEOFF_CANCEL, r11, new DressPageHandle$takeoffList$2(this));
    }

    public final boolean K0() {
        l r0 = this.i;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isShowing();
    }

    public final void M0(@NotNull MallBaseItem r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "item");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.COLOR);
        DressUpListInfo r0 = this.d.getOperateStep().getCurrent();
        if (r0 != null) goto L5;
        return;
    L5:
        if (k0(r3, r4) == false) goto L9;
        this.d.getOperateStep().addStep(t0(r0, r3, r4));
        i0();
        return;
    }

    public final void Q0(@NotNull MallBaseItem r4) {
        Intrinsics.checkNotNullParameter(r4, "item");
        e0 r0 = this.k;
        if (r0 == null) goto L6;
        B0().n(this.C);
        PaintPanelHandle r1 = B0();
        Context r2 = r0.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "it.context");
        r1.o(r2, r4);
        return;
    }

    public final void T0() {
        Iterator<T> r0 = this.d.getMallData().getTabs().iterator();
    L4:
        if (r0.hasNext() == false) goto L18;
        Iterator<T> r1 = ((TopMallTab) r0.next()).getSubTabs().iterator();
    L7:
        if (r1.hasNext() == false) goto L4;
        List<MallBaseItem> r2 = ((SubMallTab) r1.next()).getItems();
        ArrayList r3 = new ArrayList();
        Iterator<T> r4 = r2.iterator();
    L10:
        if (r4.hasNext() == false) goto L14;
        Object r5 = r4.next();
        if ((r5 instanceof MallItem) == false) goto L10;
        r3.add(r5);
        goto L10
    L14:
        Iterator r6 = r3.iterator();
    L16:
        if (r6.hasNext() == false) goto L7;
        MallItem r7 = (MallItem) r6.next();
        this.d.getItemUiState(r7.getKey()).setCollected(r7.getCollected());
        goto L16
    }

    public final void U0() {
        DressUpListInfo r1 = this.d.getOperateStep().getCurrent();
        if (r1 != null) goto L5;
        r1 = ((o) ServiceManagerProxy.getService(o.class)).GB();
    L5:
        if (r1 != null) goto L7;
        return;
    L7:
        Iterator<T> r2 = this.d.getMallData().getTabs().iterator();
    L9:
        if (r2.hasNext() == false) goto L38;
        TopMallTab r3 = (TopMallTab) r2.next();
        Iterator<T> r4 = r3.getSubTabs().iterator();
    L12:
        if (r4.hasNext() == false) goto L9;
        SubMallTab r5 = (SubMallTab) r4.next();
        Iterator<T> r6 = r5.getItems().iterator();
    L15:
        if (r6.hasNext() == false) goto L37;
        MallBaseItem r7 = (MallBaseItem) r6.next();
        ItemUiState r8 = this.d.getItemUiState(r7.getKey());
        Iterator<T> r9 = r1.getDressList().iterator();
    L18:
        if (r9.hasNext() == false) goto L27;
        Object r10 = r9.next();
        DressUpInfo r13 = (DressUpInfo) r10;
        if (r13.getDressItem().getId() == r7.getKey().b()) goto L22;
    L24:
        boolean r14 = false;
    L25:
        if (r14 == false) goto L18;
    L28:
        DressUpInfo r11 = (DressUpInfo) r10;
        if (r11 == null) goto L33;
        if (r8.getSelect().getSelected() == true) goto L33;
        r8.getSelect().setSelected(true);
    L33:
        if (r11 != null) goto L15;
        if (r8.getSelect().getSelected() == false) goto L15;
        r8.getSelect().setSelected(false);
        goto L15
    L22:
        if (r13.getDressItem().getCategory() != r7.getKey().a()) goto L24;
        r14 = true;
        goto L25
    L27:
        r10 = null;
        goto L28
    L37:
        q0(r3, r5);
        goto L12
    }

    public final void Y4() {
        DressPage r0 = this.h;
        if (r0 == null) goto L6;
        r0.d5();
        return;
    }

    @Override // com.duowan.hiyo.dress.base.dresspage.c
    public void a(@NotNull final e0 r8, boolean r9, @NotNull final com.yy.framework.core.m r10, @NotNull com.duowan.hiyo.dress.base.bean.f r11) {
        Intrinsics.checkNotNullParameter(r8, "panelLayer");
        Intrinsics.checkNotNullParameter(r10, "env");
        Intrinsics.checkNotNullParameter(r11, "openParam");
        this.k = r8;
        this.t = r9;
        this.a.e(r11.f());
        this.i = new l(r8.getContext());
        this.h = new DressPage(r8, this.d, this.a, new DressPageHandle$showDressPage$1(this, r8, r10), D0());
        RelativeLayout.LayoutParams r12 = new RelativeLayout.LayoutParams(-1, -1);
        l r13 = this.i;
        int r0 = 0;
        if (r13 == null) goto L5;
        r13.setCanKeyback(false);
        r13.setCanHideOutside(false);
        r13.setEnableTouchThrough(true);
        r13.setListener(new g(this));
        r13.setInterceptorBackKeyEventCallback(new i(this, r8));
        r12.topMargin = StatusBarManager.INSTANCE.getStatusBarHeightWithDefault(r13.getContext());
        r13.setContent(this.h, r12);
        r8.xc(r13, false);
        z.i().l(y.a(a0.x0));
        com.duowan.hiyo.dress.innner.business.hiido.e.a.H();
    L5:
        x0();
        C0();
        e0();
        V0();
        DressPage r14 = this.h;
        if (r14 == null) goto L10;
        com.yy.framework.core.ui.dialog.frame.h r15 = r14.getDialogLinkManager();
        if (r15 == null) goto L10;
        this.r.c(this.d, r11, r15);
    L10:
        com.duowan.hiyo.dress.base.bean.g r16 = r11.e();
        if (r16 == null) goto L13;
        c1(r16);
    L13:
        com.duowan.hiyo.dress.base.bean.g r17 = r11.e();
        if (r17 == null) goto L16;
        r0 = r17.h();
    L16:
        com.duowan.hiyo.dress.base.bean.g r18 = r11.e();
        if (r18 == null) goto L20;
        String r19 = r18.a();
        if (r19 == null) goto L20;
    L21:
        X0(r0, r19);
        if (u.O() == false) goto L24;
        u.S(new f(this, r11));
        return;
    L24:
        P(this, r11);
        return;
    L20:
        r19 = "";
        goto L21
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void b() {
        this.z.b();
    }

    public final void b1(@Nullable final n<? super Integer, ? super String, ? super Boolean, Unit> r8) {
        if (o0(DressOperate.SAVE) == true) goto L5;
        return;
    L5:
        final DressUpListInfo r0 = this.d.getOperateStep().getCurrent();
        if (r0 != null) goto L9;
        m.d("FTDressPageHandle", "save had not to save", new Object[0]);
        return;
    L9:
        Iterator<T> r2 = r0.getDressList().iterator();
    L10:
        boolean r4 = true;
        if (r2.hasNext() == false) goto L18;
        Object r3 = r2.next();
        if (((DressUpInfo) r3).getDressItem().getCategory() != CommodityType.CommodityTypeMount.getValue()) goto L15;
        boolean r5 = true;
    L16:
        if (r5 == false) goto L10;
    L19:
        if (r3 != null) goto L22;
        r4 = false;
    L22:
        if (r4 == false) goto L24;
        ((com.duowan.hiyo.dress.innner.service.mount.a) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.service.mount.a.class)).eC(new DressPageHandle$save$1(this, r0, r8));
        return;
    L24:
        S0(r0, false, r8);
        return;
    L15:
        r5 = false;
        goto L16
    L18:
        r3 = null;
        goto L19
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void c(@NotNull Function1<? super Boolean, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.z.c(r2);
    }

    public final void c1(@NotNull com.duowan.hiyo.dress.base.bean.g r3) {
        Intrinsics.checkNotNullParameter(r3, "params");
        this.u = r3;
        DressPage r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isAttachToWindow() == true) goto L7;
        return;
    L7:
        if (r0.getVisibility() != 0) goto L9;
        boolean r1 = true;
    L10:
        if (r1 == false) goto L15;
        r0.v4(r3);
        return;
    L15:
        return;
    L9:
        r1 = false;
        goto L10
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void d() {
        this.z.d();
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void e() {
        this.z.e();
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void e1(@Nullable DressCustomizationOperationInfo r2) {
        this.z.e1(r2);
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void f() {
        this.z.f();
    }

    public final void gn() {
        final int r1 = 1;
        if (this.d.getGender() != 1) goto L5;
        r1 = 2;
    L5:
        m.l("FTDressPageHandle", "changeGender gender: " + this.g + ", next: " + r1, new Object[0]);
        DressOperate r0 = DressOperate.CHANGE_GENDER;
        if (o0(r0) == true) goto L8;
        return;
    L8:
        com.duowan.hiyo.dress.innner.a.a.d(r1);
        com.duowan.hiyo.dress.innner.business.hiido.e.a.n();
        this.l = r0;
        R0();
        this.b.n(r1, new DressPageHandle$changeGender$1(this, r1));
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void h(@NotNull Function2<? super Boolean, ? super String, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.z.h(r2);
    }

    public final void h1(@NotNull final MallBaseItem r9) {
        Intrinsics.checkNotNullParameter(r9, "item");
        m.l("FTDressPageHandle", "takeoff item: " + r9.getKey(), new Object[0]);
        DressOperate r0 = DressOperate.TAKE_OFF;
        if (o0(r0) == true) goto L5;
        return;
    L5:
        CommodityItem r2 = r9.getCommodityItem();
        String r4 = null;
        if (r2 == null) goto L8;
        String r3 = r2.getResourceUrl();
    L9:
        CommodityItem r5 = r9.getCommodityItem();
        if (r5 == null) goto L12;
        String r6 = r5.getUnityResourceUrl();
    L13:
        CommodityItem r7 = r9.getCommodityItem();
        if (r7 == null) goto L16;
        r4 = r7.getUgcResourceUrl();
    L16:
        boolean r8 = true;
        if (r3 != null) goto L19;
    L21:
        boolean r10 = false;
    L22:
        if (r10 == true) goto L31;
        if (r6 != null) goto L25;
    L27:
        r8 = false;
    L28:
        if (r8 == true) goto L31;
        m.d("FTDressPageHandle", "wear resource url is ready", new Object[0]);
        return;
    L25:
        if (CommonExtensionsKt.k(r6) != true) goto L27;
    L31:
        DressUpItem r11 = com.duowan.hiyo.dress.innner.service.d.b(r9);
        if (r3 != null) goto L34;
        r3 = "";
    L34:
        if (r6 != null) goto L36;
        r6 = "";
    L36:
        if (r4 != null) goto L38;
        r4 = "";
    L38:
        DressUpInfo r1 = new DressUpInfo(r11, r3, r6, r4);
        this.l = r0;
        R0();
        this.b.o(r1, new DressPageHandle$takeoff$1(r9, this));
        return;
    L19:
        if (CommonExtensionsKt.k(r3) != true) goto L21;
        r10 = true;
        goto L22
    L12:
        r6 = null;
        goto L13
    L8:
        r3 = null;
        goto L9
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.a
    public void i() {
        this.z.i();
    }

    public final void k1(int r2) {
        this.d.setGender(r2);
    }

    public final void kG() {
        this.d.updateCollectTab(new ArrayList(), false);
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.b
    public void l() {
        DressOperate r0 = DressOperate.RECOVER;
        if (o0(r0) == true) goto L5;
        return;
    L5:
        DressUpListInfo r1 = this.d.getOperateStep().getNext();
        m.l("FTDressPageHandle", "recover next " + r1, new Object[0]);
        if (r1 != null) goto L9;
        this.d.setCanRecover(false);
        return;
    L9:
        com.duowan.hiyo.dress.innner.business.hiido.e.a.g0();
        f0(r0, r1, new DressPageHandle$recover$1(this));
    }

    public final void l0() {
        String r1 = null;
        if ((this.m instanceof WardrobeTab) == false) goto L9;
        DressPage r0 = this.h;
        if (r0 == null) goto L7;
        r0.E4(null);
    L7:
        n0(null);
        return;
    L9:
        MallBaseItem r2 = this.p;
        if (r2 != null) goto L12;
    L14:
        r2 = null;
    L15:
        if (r2 != null) goto L27;
        List<? extends MallBaseItem> r3 = this.o;
        if (r3 == null) goto L26;
        Iterator<T> r4 = r3.iterator();
    L20:
        if (r4.hasNext() == false) goto L24;
        Object r5 = r4.next();
        if (this.d.getItemUiState(((MallBaseItem) r5).getKey()).getSelect().getSelected() == false) goto L20;
    L25:
        r2 = (MallBaseItem) r5;
        goto L27
    L24:
        r5 = null;
        goto L25
    L26:
        r2 = null;
    L27:
        if (r2 != null) goto L41;
        SubMallTab r6 = this.n;
        if (r6 == null) goto L40;
        List<MallBaseItem> r7 = r6.getItems();
        if (r7 == null) goto L40;
        Iterator<T> r8 = r7.iterator();
    L34:
        if (r8.hasNext() == false) goto L38;
        Object r9 = r8.next();
        if (this.d.getItemUiState(((MallBaseItem) r9).getKey()).getSelect().getSelected() == false) goto L34;
    L39:
        r2 = (MallBaseItem) r9;
        goto L41
    L38:
        r9 = null;
    L40:
        r2 = null;
    L41:
        StringBuilder r10 = new StringBuilder();
        r10.append("checkDetailEntrance ");
        if (r2 == null) goto L44;
        com.duowan.hiyo.dress.innner.service.c r11 = r2.getKey();
    L45:
        r10.append(r11);
        r10.append(", ");
        if (r2 == null) goto L48;
        r1 = r2.getName();
    L48:
        r10.append(r1);
        m.l("FTDressPageHandle", r10.toString(), new Object[0]);
        DressPage r12 = this.h;
        if (r12 == null) goto L51;
        r12.E4(r2);
    L51:
        n0(r2);
        return;
    L44:
        r11 = null;
        goto L45
    L12:
        if (this.d.getItemUiState(r2.getKey()).getSelect().getSelected() == false) goto L14;
        goto L14
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, com.duowan.hiyo.dress.base.bean.DressResourceInfo] */
    public final void l1(@NotNull final MallBaseItem r12, @Nullable final TopMallTab r13) {
        Intrinsics.checkNotNullParameter(r12, "item");
        boolean r1 = false;
        m.l("FTDressPageHandle", "wear item: " + r12.getKey(), new Object[0]);
        DressOperate r0 = DressOperate.WEAR;
        if (o0(r0) == true) goto L6;
        I0("2_-1", r12, r13);
        return;
    L6:
        CommodityItem r2 = r12.getCommodityItem();
        String r4 = null;
        if (r2 == null) goto L9;
        String r3 = r2.getResourceUrl();
    L10:
        CommodityItem r5 = r12.getCommodityItem();
        if (r5 == null) goto L13;
        String r6 = r5.getUnityResourceUrl();
    L14:
        CommodityItem r7 = r12.getCommodityItem();
        if (r7 == null) goto L17;
        String r8 = r7.getUgcResourceUrl();
    L19:
        if (this.a.a() == null) goto L56;
        this.y = null;
        this.f.b("commodityItem");
        GameInfo r9 = this.a.a();
        if (r9 != null) goto L23;
    L25:
        boolean r10 = false;
    L26:
        if (r10 == false) goto L38;
        if (r6 != null) goto L29;
    L31:
        boolean r11 = false;
    L32:
        if (r11 == false) goto L38;
        m.l("FTDressPageHandle", "unity game without unityResource", new Object[0]);
        GameInfo r14 = this.a.a();
        if (r14 == null) goto L36;
        r4 = r14.gid;
    L36:
        f1(r4);
        return;
    L29:
        if (CommonExtensionsKt.k(r6) == true) goto L31;
        r11 = true;
    L38:
        GameInfo r15 = this.a.a();
        if (r15 != null) goto L41;
    L43:
        boolean r16 = false;
    L44:
        if (r16 == false) goto L56;
        if (r3 != null) goto L47;
    L49:
        boolean r17 = false;
    L50:
        if (r17 == false) goto L56;
        m.l("FTDressPageHandle", "laya game without Resource", new Object[0]);
        GameInfo r18 = this.a.a();
        if (r18 == null) goto L54;
        r4 = r18.gid;
    L54:
        f1(r4);
        return;
    L47:
        if (CommonExtensionsKt.k(r3) == true) goto L49;
        r17 = true;
        goto L50
    L41:
        if (r15.isUnityGame() == true) goto L43;
        r16 = true;
        goto L44
    L23:
        if (r9.isUnityGame() != true) goto L25;
        r10 = true;
    L56:
        if (r3 != null) goto L58;
    L60:
        boolean r19 = false;
    L61:
        if (r19 == true) goto L70;
        if (r6 != null) goto L64;
    L66:
        boolean r20 = false;
    L67:
        if (r20 == true) goto L70;
        m.d("FTDressPageHandle", "wear resource url is ready", new Object[0]);
        this.y = r13;
        this.f.d(r12);
        I0("2_-2", r12, r13);
        return;
    L64:
        if (CommonExtensionsKt.k(r6) != true) goto L66;
        r20 = true;
    L70:
        DressUpItem r21 = com.duowan.hiyo.dress.innner.service.d.b(r12);
        if (r3 != null) goto L73;
        String r22 = "";
    L74:
        if (r6 != null) goto L76;
        String r110 = "";
    L77:
        if (r8 != null) goto L79;
        r8 = "";
    L79:
        final DressUpInfo r23 = new DressUpInfo(r21, r22, r110, r8);
        GameInfo r24 = this.a.a();
        if (r24 != null) goto L82;
    L84:
        if (r1 == false) goto L88;
        if (r6 == null) goto L89;
        r3 = r6;
    L90:
        final Ref$ObjectRef r25 = new Ref$ObjectRef();
        if (CommonExtensionsKt.k(r3) == false) goto L95;
        ?? r26 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).X7(r3);
        r25.element = r26;
        if (r26.isFileValid() == true) goto L95;
        this.f.e(((DressResourceInfo) r25.element).getUrl(), (com.yy.base.event.kvo.e) r25.element);
    L95:
        this.l = r0;
        R0();
        this.b.g(r23, new DressPageHandle$wear$1(r12, r25, this, r13, r23));
        return;
    L89:
        r3 = "";
        goto L90
    L88:
        if (r3 != null) goto L90;
    L82:
        if (r24.isUnityGame() != true) goto L84;
        r1 = true;
        goto L84
    L76:
        r110 = r6;
        goto L77
    L73:
        r22 = r3;
        goto L74
    L58:
        if (CommonExtensionsKt.k(r3) != true) goto L60;
        r19 = true;
        goto L61
    L17:
        r8 = null;
        goto L19
    L13:
        r6 = null;
        goto L14
    L9:
        r3 = null;
        goto L10
    }

    public final void nc(@NotNull List<CommodityItem> r7) {
        Intrinsics.checkNotNullParameter(r7, "list");
        Iterator<T> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L11;
        Object r0 = r8.next();
        if (((CommodityItem) r0).getIdKey().a() != this.d.getMallData().getCategory()) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == false) goto L4;
    L13:
        if (((CommodityItem) r0) == null) goto L21;
        o.a.c((o) ServiceManagerProxy.getService(o.class), this.d.getMallData().getCategory(), this.t, null, 4, null);
        return;
    L21:
        return;
    L8:
        r1 = false;
        goto L9
    L11:
        r0 = null;
        goto L13
    }

    @KvoMethodAnnotation(name = "colors", sourceClass = DressMallCategoryData.class, thread = 1)
    public final void onCateGoryColorsChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        m0();
    }

    @Override // com.duowan.hiyo.dress.base.dresspage.c
    public void onDestroy() {
        StringBuilder r0 = new StringBuilder();
        r0.append("game destroy ");
        if (this.k != null) goto L5;
        boolean r1 = true;
    L6:
        r0.append(r1);
        m.l("FTDressPageHandle", r0.toString(), new Object[0]);
        u.Y(F0());
        e0 r2 = this.k;
        if (r2 == null) goto L9;
        H0(r2);
    L9:
        DressMallProductInfoPanel r3 = this.q;
        if (r3 == null) goto L12;
        r3.destroy();
    L12:
        this.r.b();
        this.d.onPageExit();
        DressSaveGuidePresenter r4 = this.s;
        if (r4 == null) goto L15;
        r4.d();
    L15:
        this.z.s();
        return;
    L5:
        r1 = false;
        goto L6
    }

    @KvoMethodAnnotation(name = "stepIndex", sourceClass = OperateStep.class, thread = 1)
    public final void onDressingChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        m0();
    }

    @KvoMethodAnnotation(name = "commodityItem", sourceClass = MallBaseItem.class, thread = 1)
    public final void onUpdateResourceUrl(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "event.source<MallBaseItem>()");
        MallBaseItem r4 = (MallBaseItem) r3;
        if (r4.getCommodityItem() == null) goto L6;
        l1(r4, this.y);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_state", sourceClass = DressResourceInfo.class, thread = 1)
    public final void onUpdateState(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        com.yy.base.event.kvo.e r5 = r4.t();
        Intrinsics.checkNotNullExpressionValue(r5, "event.source<DressResourceInfo>()");
        DressResourceInfo r6 = (DressResourceInfo) r5;
        if (r6.getState() != DressResourceInfo.State.PENDING) goto L8;
        m.l("FTDressPageHandle", "show loading " + r6 + ", last:" + A0().size(), new Object[0]);
        A0().add(r6);
        DressPage r7 = this.h;
        if (r7 == null) goto L13;
        r7.showLoading();
        return;
    L13:
        return;
    L8:
        if (r6.getState() != DressResourceInfo.State.FAIL) goto L10;
    L11:
        v0(r6);
        return;
    L10:
        if (r6.getState() == DressResourceInfo.State.SUCCESS) goto L11;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.b
    public void reset() {
        com.duowan.hiyo.dress.innner.a.a.j();
        com.duowan.hiyo.dress.innner.business.hiido.e.a.o0(((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).sN().b());
        if (this.d.getOperateStep().hadChanged() == false) goto L7;
        DressPage r0 = this.h;
        if (r0 == null) goto L11;
        r0.S4(new AnonymousClass1(this));
        return;
    L11:
        return;
    L7:
        DressPage r1 = this.h;
        if (r1 == null) goto L13;
        DressPage.M4(r1, 0, new AnonymousClass2(this), 1, null);
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.service.b
    public void rollback() {
        DressOperate r0 = DressOperate.BACK;
        if (o0(r0) == true) goto L5;
        return;
    L5:
        DressUpListInfo r1 = this.d.getOperateStep().getLast();
        m.l("FTDressPageHandle", "rollback last " + r1, new Object[0]);
        if (r1 != null) goto L9;
        this.d.setCanBack(false);
        return;
    L9:
        com.duowan.hiyo.dress.innner.business.hiido.e.a.z0();
        f0(r0, r1, new C29251(this));
    }

    public final void td(@NotNull List<com.duowan.hiyo.dress.innner.service.e> r7) {
        Intrinsics.checkNotNullParameter(r7, "list");
        m.l("FTDressPageHandle", "wearList item: " + r7.size(), new Object[0]);
        if (o0(DressOperate.WEAR) == true) goto L5;
        return;
    L5:
        final ArrayList r0 = new ArrayList(r.w(r7, 10));
        Iterator<T> r8 = r7.iterator();
    L7:
        if (r8.hasNext() == false) goto L9;
        com.duowan.hiyo.dress.innner.service.e r1 = (com.duowan.hiyo.dress.innner.service.e) r8.next();
        r0.add(new DressUpInfo(r1.b(), r1.a().getResourceUrl(), r1.a().getUnityResourceUrl(), r1.a().getUgcResourceUrl()));
        goto L7
    L9:
        ((o) ServiceManagerProxy.getService(o.class)).cm(new DressPageHandle$wearList$1(this, r0));
    }

    public final void w0(@Nullable com.yy.appbase.callback.b<UserInfoKS> r2) {
        this.b.l(r2);
    }

    @Override // com.duowan.hiyo.dress.base.dresspage.c
    public void y0() {
        e0 r0 = this.k;
        if (r0 == null) goto L6;
        H0(r0);
        return;
    }

    public final void yu() {
        DressPage r0 = this.h;
        if (r0 == null) goto L6;
        r0.p4();
        return;
    }
}
