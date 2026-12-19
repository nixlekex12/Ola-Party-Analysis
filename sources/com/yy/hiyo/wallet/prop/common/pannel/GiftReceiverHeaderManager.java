package com.yy.hiyo.wallet.prop.common.pannel;

import biz.UserInfo;
import com.duowan.hiyo.dress.base.bean.DressUpListInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.hiyo.cp.base.bean.CpSeatData;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.EGender;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GiftReceiverHeaderManager implements a0 {

    @NotNull
    public static final a m = null;

    @NotNull
    private final b a;

    @Nullable
    private com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.e b;

    @NotNull
    private final List<com.yy.hiyo.wallet.base.revenue.gift.param.b> c;

    @NotNull
    private List<com.yy.hiyo.wallet.base.revenue.gift.param.b> d;

    @Nullable
    private List<DressUpListInfo> e;
    private boolean f;

    @Nullable
    private ShowGiftPanelParam g;
    private int h;

    @NotNull
    private final List<Long> i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final v k;
    private boolean l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        m = new a(null);
    }

    public GiftReceiverHeaderManager(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "mPresenter");
        this.a = r2;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.i = new ArrayList();
        this.j = kotlin.k.b(new GiftReceiverHeaderManager$kvoBinder$2(this));
        this.k = new v();
    }

    private final void B(List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r13, boolean r14) {
        if (com.yy.base.utils.r.f(r13) == false) goto L5;
        this.c.clear();
        com.yy.base.featurelog.d.b("FTGiftPanelGiftReceiverHeaderCallbackManager", "updateSelectedReceiver, list is empty", new Object[0]);
    L59:
        z(r13, r14);
        return;
    L5:
        if (this.f == false) goto L8;
        this.c.clear();
        this.c.addAll(r13);
        z(r13, r14);
        return;
    L8:
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r0 = this.c;
        ArrayList r2 = new ArrayList();
        Iterator<T> r1 = r0.iterator();
    L9:
        boolean r4 = true;
        Object r5 = null;
        if (r1.hasNext() == false) goto L29;
        Object r3 = r1.next();
        com.yy.hiyo.wallet.base.revenue.gift.param.b r6 = (com.yy.hiyo.wallet.base.revenue.gift.param.b) r3;
        Iterator<T> r7 = r13.iterator();
    L13:
        if (r7.hasNext() == false) goto L24;
        Object r8 = r7.next();
        com.yy.hiyo.wallet.base.revenue.gift.param.b r9 = (com.yy.hiyo.wallet.base.revenue.gift.param.b) r8;
        if (r9 == null) goto L17;
        Long r10 = Long.valueOf(r9.p());
    L18:
        if (r6 == null) goto L20;
        Long r11 = Long.valueOf(r6.p());
    L22:
        if (Intrinsics.c(r10, r11) == false) goto L13;
        r5 = r8;
        goto L24
    L20:
        r11 = null;
        goto L22
    L17:
        r10 = null;
    L24:
        if (r5 != null) goto L27;
        r4 = false;
    L27:
        if (r4 == false) goto L9;
        r2.add(r3);
        goto L9
    L29:
        this.c.clear();
        this.c.addAll(r2);
        if (this.c.isEmpty() == false) goto L54;
        ShowGiftPanelParam r12 = this.g;
        if (r12 == null) goto L34;
        List<Long> r15 = r12.getSelectedUid();
    L35:
        Iterator<T> r16 = r13.iterator();
    L37:
        if (r16.hasNext() == false) goto L54;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r17 = (com.yy.hiyo.wallet.base.revenue.gift.param.b) r16.next();
        if (r15 == null) goto L46;
        if (r17 == null) goto L42;
        Long r18 = Long.valueOf(r17.p());
    L44:
        if (kotlin.collections.r.Y(r15, r18) != true) goto L46;
        boolean r19 = true;
    L47:
        if (r19 == false) goto L37;
        if (this.h == 17) goto L52;
        if (this.c.isEmpty() == false) goto L37;
    L52:
        this.c.add(r17);
        goto L37
    L42:
        r18 = null;
    L46:
        r19 = false;
        goto L47
    L34:
        r15 = null;
    L54:
        if (this.c.isEmpty() == false) goto L59;
        if (this.h == 17) goto L59;
        this.c.add(r13.get(0));
        goto L59
    }

    static /* synthetic */ void C(GiftReceiverHeaderManager r0, List r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.B(r1, r2);
    }

    private final void D(List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r9) {
        if (this.e != null) goto L5;
        return;
    L5:
        Iterator<T> r10 = r9.iterator();
    L7:
        if (r10.hasNext() == false) goto L23;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r0 = (com.yy.hiyo.wallet.base.revenue.gift.param.b) r10.next();
        if (r0 == null) goto L7;
        List<DressUpListInfo> r1 = this.e;
        Intrinsics.e(r1);
        Iterator<DressUpListInfo> r2 = r1.iterator();
    L12:
        if (r2.hasNext() == false) goto L7;
        DressUpListInfo r3 = r2.next();
        if (r0.p() != r3.getUid()) goto L12;
        int r4 = r3.getGender();
        if (r4 != EGender.GENDER_MAN.getValue()) goto L20;
        ESexType r5 = ESexType.ESTMale;
    L18:
        r0.m(r5.getValue());
        goto L7
    L20:
        if (r4 != EGender.GENDER_WOMEN.getValue()) goto L22;
        r5 = ESexType.ESTFemale;
        goto L18
    L22:
        r5 = ESexType.ESTUnknown;
        goto L18
    }

    public static /* synthetic */ void i(GiftReceiverHeaderManager r0, ShowGiftPanelParam r1) {
        v(r0, r1);
    }

    public static final /* synthetic */ List j(GiftReceiverHeaderManager r0) {
        return r0.d;
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.e k(GiftReceiverHeaderManager r0) {
        return r0.b;
    }

    public static final /* synthetic */ boolean m(GiftReceiverHeaderManager r0) {
        return r0.l;
    }

    public static final /* synthetic */ void n(GiftReceiverHeaderManager r0, List r1) {
        r0.e = r1;
    }

    public static final /* synthetic */ void o(GiftReceiverHeaderManager r0, List r1) {
        r0.D(r1);
    }

    private final com.yy.base.event.kvo.helper.a r() {
        return (com.yy.base.event.kvo.helper.a) this.j.getValue();
    }

    private final boolean u(CpSeatData r5) {
        if (r5.getList().size() != this.i.size()) goto L11;
        Iterator<T> r6 = r5.getList().iterator();
        boolean r0 = false;
    L6:
        if (r6.hasNext() == false) goto L10;
        UserInfo r1 = (UserInfo) r6.next();
        if (this.i.contains(r1.uid) == true) goto L6;
        r0 = true;
        goto L6
    L10:
        return r0;
    L11:
        return true;
    }

    private static final void v(GiftReceiverHeaderManager r1, ShowGiftPanelParam r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$source");
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r3 = r2.getSeatUser();
        Intrinsics.checkNotNullExpressionValue(r3, "source.seatUser");
        r1.w(r3);
    }

    private final void w(List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r5) {
        com.yy.base.featurelog.d.b("FTGiftPanel_GiftPanelPresenter", "onSeatUserChange, list : %s", new Object[]{Integer.valueOf(r5.size())});
        this.d = kotlin.collections.r.X0(r5);
        B(r5, true);
    }

    private final void z(final List<? extends com.yy.hiyo.wallet.base.revenue.gift.param.b> r8, boolean r9) {
        Iterator<T> r0 = r8.iterator();
    L4:
        if (r0.hasNext() == false) goto L14;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r1 = (com.yy.hiyo.wallet.base.revenue.gift.param.b) r0.next();
        if (r1 == null) goto L4;
        UserInfoKS r2 = r1.c();
        if (r2 == null) goto L11;
        int r3 = r2.sex;
    L12:
        r1.m(r3);
        goto L4
    L11:
        r3 = ESexType.ESTUnknown.getValue();
        goto L12
    L14:
        if ((!r8.isEmpty()) == true) goto L16;
    L35:
        com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.e r10 = this.b;
        if (r10 == null) goto L38;
        r10.P2(r8);
    L38:
        ((com.yy.hiyo.wallet.base.expiration.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.expiration.a.class)).fx(e());
        return;
    L16:
        if (this.h != 19) goto L35;
        if (r9 == true) goto L22;
        D(r8);
        com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.e r11 = this.b;
        if (r11 == null) goto L50;
        r11.P2(r8);
        return;
    L50:
        return;
    L22:
        ArrayList r12 = new ArrayList();
        Iterator<T> r4 = r8.iterator();
    L24:
        if (r4.hasNext() == false) goto L28;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r5 = (com.yy.hiyo.wallet.base.revenue.gift.param.b) r4.next();
        if (r5 == null) goto L24;
        r12.add(Long.valueOf(r5.p()));
        goto L24
    L28:
        com.hgrouter.service.b r6 = ServiceManagerProxy.c().U(com.duowan.hiyo.dress.base.b.class);
        Intrinsics.checkNotNullExpressionValue(r6, "getInstance()\n          …ssApiService::class.java)");
        com.duowan.hiyo.dress.base.b r7 = (com.duowan.hiyo.dress.base.b) r6;
        GiftPanelData r13 = this.a.getData();
        if (r13 == null) goto L32;
        String r14 = r13.getRoomId();
        if (r14 == null) goto L32;
    L33:
        com.duowan.hiyo.dress.base.b.a.a(r7, r14, r12, false, new GiftReceiverHeaderManager$updateReceiverHeaders$3(this, r8), 4, null);
        ((g0) ServiceManagerProxy.getService(g0.class)).QB(r12, null);
        return;
    L32:
        r14 = "";
        goto L33
    }

    public final void A(@NotNull GiftItemInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "selectedGift");
        com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.e r0 = this.b;
        if (r0 == null) goto L6;
        r0.o(r2);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.a0
    @NotNull
    public List<Long> a() {
        return this.i;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.a0
    public boolean b() {
        return this.f;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.a0
    public void c() {
        this.f = !this.f;
        this.c.clear();
        if (this.f == false) goto L5;
        this.k.d(this.d);
    L5:
        String r3 = null;
        C(this, this.d, false, 2, null);
        ShowGiftPanelParam r0 = this.g;
        if (r0 == null) goto L8;
        r3 = r0.getRoomId();
    L8:
        if (r3 != null) goto L11;
        r3 = "";
    L11:
        if (this.f == false) goto L13;
        String r1 = "1";
    L14:
        com.yy.hiyo.wallet.prop.gift.statis.a.e(r3, r1);
        return;
    L13:
        r1 = "2";
        goto L14
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.a0
    @Nullable
    public GiftItemInfo d() {
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r0 = this.a.getData().getMSelectedGift();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.f();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.a0
    @NotNull
    public List<com.yy.hiyo.wallet.base.revenue.gift.param.b> e() {
        return this.k.b(this.c);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.a0
    public void f(@Nullable com.yy.hiyo.wallet.base.revenue.gift.param.b r4) {
        this.k.c(r4);
        boolean r0 = true;
        if (r4 != null) goto L5;
    L7:
        r0 = false;
    L8:
        if (r0 == false) goto L10;
        x(r4);
        return;
    L10:
        p(r4);
        return;
    L5:
        if (r4.g() != true) goto L7;
        goto L7
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.a0
    @NotNull
    public List<com.yy.hiyo.wallet.base.revenue.gift.param.b> g() {
        return this.d;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.a0
    public void h(@Nullable com.yy.hiyo.wallet.base.revenue.gift.param.b r2) {
        this.k.c(r2);
        this.c.clear();
        p(r2);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.a0
    public int l() {
        return this.h;
    }

    @KvoMethodAnnotation(name = "seatCpUser", sourceClass = CpSeatData.class)
    public final void onCpChange(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        if (((List) r6.o()) == null) goto L13;
        CpSeatData r7 = ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).K5(false, null);
        if (u(r7) == false) goto L14;
        this.i.clear();
        Iterator<T> r8 = r7.getList().iterator();
    L8:
        if (r8.hasNext() == false) goto L10;
        UserInfo r2 = (UserInfo) r8.next();
        List<Long> r3 = this.i;
        Long r4 = r2.uid;
        Intrinsics.checkNotNullExpressionValue(r4, "it.uid");
        r3.add(r4);
        goto L8
    L10:
        C(this, this.d, false, 2, null);
        return;
    L14:
        return;
    }

    @KvoMethodAnnotation(name = "seatUser", sourceClass = ShowGiftPanelParam.class)
    public final void onGiftPanelParamChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "data.source()");
        final ShowGiftPanelParam r4 = (ShowGiftPanelParam) r3;
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r5 = r4.getSeatUser();
        Intrinsics.checkNotNullExpressionValue(r5, "source.seatUser");
        w(r5);
        return;
    L5:
        com.yy.base.taskexecutor.u.W(new u(this, r4));
    }

    public void p(@Nullable com.yy.hiyo.wallet.base.revenue.gift.param.b r5) {
        this.c.add(r5);
        this.f = false;
        C(this, this.d, false, 2, null);
        ShowGiftPanelParam r1 = this.g;
        if (r1 == null) goto L7;
        List<Long> r2 = r1.getSelectedUid();
        if (r2 == null) goto L7;
        r2.clear();
    L7:
        com.yy.base.featurelog.d.b("FTGiftPanelGiftReceiverHeaderCallbackManager", "setSelectedReceiver : %s", new Object[]{r5});
    }

    public final void q() {
        this.l = true;
        ShowGiftPanelParam r0 = this.g;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        com.yy.base.event.kvo.a.e(r0, this);
    L5:
        this.g = null;
        this.c.clear();
        this.e = null;
        this.f = false;
    }

    public final void s() {
        ShowGiftPanelParam r0 = this.g;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        com.yy.base.event.kvo.a.e(r0, this);
    L5:
        r().a();
    }

    public final void t(@NotNull com.yy.hiyo.wallet.prop.common.pannel.ui.receiver.e r2, int r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "receiverHeaderView");
        this.l = false;
        this.h = r3;
        this.k.e(r3);
        r2.setPresenter(this);
        if (r4 == false) goto L5;
        r2.D0();
    L5:
        this.b = r2;
    }

    public void x(@Nullable com.yy.hiyo.wallet.base.revenue.gift.param.b r8) {
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r0 = this.c;
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L3:
        Long r3 = null;
        if (r2.hasNext() == false) goto L14;
        Object r4 = r2.next();
        com.yy.hiyo.wallet.base.revenue.gift.param.b r5 = (com.yy.hiyo.wallet.base.revenue.gift.param.b) r4;
        if (r5 == null) goto L8;
        Long r6 = Long.valueOf(r5.p());
    L9:
        if (r8 == null) goto L12;
        r3 = Long.valueOf(r8.p());
    L12:
        if ((!Intrinsics.c(r6, r3)) == false) goto L3;
        r1.add(r4);
        goto L3
    L8:
        r6 = null;
        goto L9
    L14:
        this.c.clear();
        this.c.addAll(r1);
        this.f = false;
        ShowGiftPanelParam r7 = this.g;
        if (r7 == null) goto L19;
        List<Long> r9 = r7.getSelectedUid();
        if (r9 == null) goto L19;
        r9.clear();
    L19:
        C(this, this.d, false, 2, null);
    }

    public final void y(@Nullable ShowGiftPanelParam r7, @Nullable String r8) {
        ShowGiftPanelParam r9 = this.g;
        if (r9 == null) goto L6;
        if (r9 == r7) goto L6;
        Intrinsics.e(r9);
        com.yy.base.event.kvo.a.e(r9, this);
    L6:
        this.g = r7;
        boolean r10 = true;
        if (r7 == null) goto L13;
        List<Long> r1 = r7.getSelectedUid();
        if (r1 == null) goto L13;
        if (r1.isEmpty() == true) goto L13;
        boolean r2 = true;
    L15:
        if (r2 == false) goto L17;
        Long r3 = r7.getSelectedUid().get(0);
        Intrinsics.checkNotNullExpressionValue(r3, "param.selectedUid[0]");
        long r4 = r3.longValue();
    L19:
        if (this.f == false) goto L21;
    L34:
        this.c.clear();
    L35:
        ShowGiftPanelParam r11 = this.g;
        Intrinsics.e(r11);
        com.yy.base.event.kvo.a.c(r11, this);
        r().a();
        this.i.clear();
        r().d(((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).K5(false, null));
        return;
    L21:
        if (r4 > 0) goto L34;
        if (r7 != null) goto L24;
    L26:
        boolean r5 = false;
    L27:
        if (r5 == true) goto L34;
        if (r7 != null) goto L30;
    L32:
        r10 = false;
    L33:
        if (r10 == false) goto L35;
    L30:
        if (r7.getFrom() != 18) goto L32;
    L24:
        if (r7.getFrom() != 19) goto L26;
        r5 = true;
        goto L27
    L17:
        r4 = 0;
    L13:
        r2 = false;
        goto L15
    }
}
