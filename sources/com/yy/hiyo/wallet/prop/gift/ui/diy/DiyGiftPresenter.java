package com.yy.hiyo.wallet.prop.gift.ui.diy;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.dres.ResDownloadUtils;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.hiyo.wallet.prop.gift.ui.diy.view.DiyGiftView;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.GetPropsPartsResult;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class DiyGiftPresenter extends com.yy.hiyo.wallet.prop.gift.effect.a<com.yy.hiyo.wallet.base.revenue.gift.bean.d> implements com.yy.appbase.basecontract.a {

    @NotNull
    private final ViewGroup c;
    private boolean d;

    @Nullable
    private com.yy.hiyo.wallet.prop.gift.ui.diy.b f;

    @Nullable
    private com.yy.hiyo.wallet.prop.gift.ui.diy.d g;

    @NotNull
    private final List<com.yy.hiyo.wallet.prop.gift.ui.diy.bean.a> h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;
    private int k;
    private volatile boolean l;

    @SourceDebugExtension
    public static final class a<T> implements Comparator {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r3, T r4) {
            return kotlin.comparisons.a.d(Long.valueOf(((com.yy.hiyo.wallet.prop.gift.ui.diy.bean.a) r4).d()), Long.valueOf(((com.yy.hiyo.wallet.prop.gift.ui.diy.bean.a) r3).d()));
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ DiyGiftPresenter a;
        final /* synthetic */ Function1 b;

        public b(DiyGiftPresenter r1, Function1 r2) {
            this.a = r1;
            this.b = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            String r0 = DiyGiftPresenter.s(this.a);
            Unit r1 = null;
            if (r0 == null) goto L18;
            String r2 = w1.s0(r0 + File.separator + "prop_diy_content_list");
            if (r2 == null) goto L15;
            Ref$ObjectRef r3 = new Ref$ObjectRef();
            List r4 = com.yy.base.utils.json.a.i(r2, com.yy.hiyo.wallet.prop.gift.ui.diy.bean.a.class);     // Catch: Exception -> L12
            T r5 = r4;
            if (r4 != null) goto L10;
            r5 = r.m();     // Catch: Exception -> L12
        L10:
            r3.element = r5;     // Catch: Exception -> L12
        L14:
            u.X(new e(r3, this.b), 0);
            r1 = Unit.a;
        L12:
            e = move-exception;
            m.e("DiyGiftPresenter", e);
        L15:
            if (r1 != null) goto L17;
            u.X(new d(this.b), 0);
        L17:
            r1 = Unit.a;
        L18:
            if (r1 != null) goto L23;
            u.X(new c(this.b), 0);
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ Function1 a;

        public c(Function1 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(null);
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ Function1 a;

        public d(Function1 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(null);
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ Ref$ObjectRef a;
        final /* synthetic */ Function1 b;

        public e(Ref$ObjectRef r1, Function1 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.invoke(this.a.element);
        }
    }

    public static final class f implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ Function0<Unit> a;
        final /* synthetic */ String b;

        f(Function0<Unit> r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            m.d("DiyGiftPresenter", "无法下载资源" + this.b + "，无法播放效果!", new Object[0]);
        }

        public void a(@Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 == null) goto L5;
            this.a.invoke();
            return;
        L5:
            m.d("DiyGiftPresenter", "无法下载资源" + this.b + "，无法播放效果!", new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class g implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ DiyGiftPresenter b;

        public g(List r1, DiyGiftPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
        L11:
            e = move-exception;
            m.e("DiyGiftPresenter", e);
        L13:
            String r2 = "[]";
        L14:
            String r3 = DiyGiftPresenter.s(this.b);
            if (r3 == null) goto L20;
            boolean r4 = w1.G0(r2, r3 + File.separator + "prop_diy_content_list");
            StringBuilder r5 = new StringBuilder();
            r5.append("saveDiyContentTextToFile: ");
            r5.append(r4);
            m.l("DiyGiftPresenter", r5.toString(), new Object[0]);
            DiyGiftPresenter.E(this.b, false);
            return;
        L20:
            return;
        L4:
            if (this.a.size() <= 100) goto L6;
            List r6 = r.J0(this.a, new h()).subList(0, 99);     // Catch: Exception -> L11
        L7:
            r2 = com.yy.base.utils.json.a.o(r6);     // Catch: Exception -> L11
            if (r2 == null) goto L13;
            Intrinsics.checkNotNullExpressionValue(r2, "toJson(toCacheList)");     // Catch: Exception -> L11
            goto L14
        L6:
            r6 = this.a;     // Catch: Exception -> L11
            goto L7
        }
    }

    @SourceDebugExtension
    public static final class h<T> implements Comparator {
        public h() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r3, T r4) {
            return kotlin.comparisons.a.d(Long.valueOf(((com.yy.hiyo.wallet.prop.gift.ui.diy.bean.a) r4).d()), Long.valueOf(((com.yy.hiyo.wallet.prop.gift.ui.diy.bean.a) r3).d()));
        }
    }

    public static final class i implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GetPropsPartsResult> {
        final /* synthetic */ DiyGiftPresenter a;
        final /* synthetic */ ViewGroup b;
        final /* synthetic */ ViewGroup c;
        final /* synthetic */ com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b d;
        final /* synthetic */ com.yy.hiyo.wallet.prop.common.pannel.bean.c e;

        i(DiyGiftPresenter r1, ViewGroup r2, ViewGroup r3, com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r4, com.yy.hiyo.wallet.prop.common.pannel.bean.c r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        public void a(@Nullable GetPropsPartsResult r10) {
            DiyGiftPresenter.D(this.a, -1);
            if (DiyGiftPresenter.v(this.a) == true) goto L8;
            if (r10 == null) goto L8;
            m.l("DiyGiftPresenter", "loadDiyPropsParts result: " + r10.b(), new Object[0]);
            DiyGiftPresenter.G(this.a, this.b, this.c, this.d, this.e, r10);
            return;
        L8:
            StringBuilder r0 = new StringBuilder();
            r0.append("loadDiyPropsParts error：");
            if (r10 != null) goto L11;
            boolean r11 = true;
        L12:
            r0.append(r11);
            m.d("DiyGiftPresenter", r0.toString(), new Object[0]);
            ToastUtils.l(com.yy.base.g.b, R.string.tips_operating_too_fast);
            return;
        L11:
            r11 = false;
            goto L12
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GetPropsPartsResult r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r3, @Nullable String r4) {
            DiyGiftPresenter.D(this.a, -1);
            m.d("DiyGiftPresenter", "loadDiyPropsParts code：" + r3 + ", msg:" + r4, new Object[0]);
            ToastUtils.l(com.yy.base.g.b, R.string.tips_operating_too_fast);
        }
    }

    public DiyGiftPresenter(@NotNull ViewGroup r2, @Nullable com.yy.hiyo.wallet.base.revenue.gift.event.d r3) {
        Intrinsics.checkNotNullParameter(r2, "diyGiftLayer");
        super(r3);
        this.c = r2;
        this.f = new DiyGiftView();
        this.h = new ArrayList();
        this.i = k.b(DiyGiftPresenter$svgaDownload$2.INSTANCE);
        this.j = k.b(DiyGiftPresenter$videoDownload$2.INSTANCE);
        this.k = -1;
        O(new AnonymousClass1(this));
    }

    public static final /* synthetic */ void A(DiyGiftPresenter r0, List r1, Function0 r2) {
        r0.U(r1, r2);
    }

    public static final /* synthetic */ void B(DiyGiftPresenter r0, List r1) {
        r0.W(r1);
    }

    public static final /* synthetic */ void C(DiyGiftPresenter r0, GetPropsPartsResult.PropsPart r1, String r2, com.yy.hiyo.wallet.base.revenue.gift.event.e r3) {
        r0.X(r1, r2, r3);
    }

    public static final /* synthetic */ void D(DiyGiftPresenter r0, int r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void E(DiyGiftPresenter r0, boolean r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void G(DiyGiftPresenter r0, ViewGroup r1, ViewGroup r2, com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r3, com.yy.hiyo.wallet.prop.common.pannel.bean.c r4, GetPropsPartsResult r5) {
        r0.Z(r1, r2, r3, r4, r5);
    }

    private final void I(com.yy.hiyo.wallet.base.revenue.gift.bean.d r4, String r5) {
        String r0 = r4.u();
        Intrinsics.checkNotNullExpressionValue(r0, "result.roomId");
        V(r0, r4.h().j(), r5);
        l(r4);
        P();
    }

    private final void J(final List<? extends com.yy.hiyo.wallet.base.revenue.gift.bean.f> r7, final Function1<? super List<? extends UserInfoKS>, Unit> r8) {
        final ArrayList r0 = new ArrayList();
        Iterator<T> r1 = r7.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        com.yy.hiyo.wallet.base.revenue.gift.bean.f r2 = (com.yy.hiyo.wallet.base.revenue.gift.bean.f) r1.next();
        com.yy.appbase.user.c.a.a(r2.b(), new DiyGiftPresenter$downloadAllUserAvatar$1$1(r0, r7, r8));
        goto L4
    }

    private final String L() {
        File r2 = com.yy.base.utils.filestorage.b.l().a("wallet");     // Catch: Exception -> L7
        if (r2 == null) goto L13;
        return r2.getAbsolutePath();
    L13:
        return null;
    L7:
        File r0 = com.yy.base.utils.filestorage.b.l().i("wallet");
        if (r0 != null) goto L10;
        return null;
    L10:
        return r0.getAbsolutePath();
    }

    private final ResDownloadUtils M() {
        return (ResDownloadUtils) this.i.getValue();
    }

    private final ResDownloadUtils N() {
        return (ResDownloadUtils) this.j.getValue();
    }

    private final void O(Function1<? super List<com.yy.hiyo.wallet.prop.gift.ui.diy.bean.a>, Unit> r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new b(this, r5), 0, r0.a());
    }

    private final void P() {
        final int r2 = 0;
        if (this.d == false) goto L5;
    L28:
        m.d("DiyGiftPresenter", "next isDestroy %s, cid %s", new Object[]{Boolean.valueOf(this.d), l.l()});
        return;
    L5:
        if (com.yy.base.utils.r.e(l.l()) == true) goto L28;
        if (j() == false) goto L11;
        m.d("DiyGiftPresenter", "next empty return!", new Object[0]);
        return;
    L11:
        com.yy.hiyo.wallet.base.revenue.gift.bean.d r0 = m();
        if (r0 != null) goto L14;
    L26:
        P();
        return;
    L14:
        if (com.yy.base.utils.r.e(l.l()) == true) goto L26;
        String r1 = l.l();
        com.yy.hiyo.channel.base.service.j r3 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r3 != null) goto L18;
    L24:
        P();
        return;
    L18:
        if (p1.k(r3.e(), r1) == false) goto L24;
        com.yy.hiyo.channel.base.service.u r4 = r3.U2();
        if (r0.h().j() != com.yy.appbase.account.b.n()) goto L23;
        r2 = -128;
    L23:
        r4.b(new DiyGiftPresenter$next$1(r2, this));
    }

    private final void Q(final com.yy.hiyo.wallet.base.revenue.gift.bean.d r14, final Function0<Unit> r15) {
        if (this.d == false) goto L6;
        m.d("DiyGiftPresenter", "addGiftEffect play return!", new Object[0]);
        return;
    L6:
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r0 = r14.e();
        String r3 = null;
        if (r0 == null) goto L9;
        String r1 = r0.M;
    L11:
        if (r1 != null) goto L13;
        final String r9 = "";
    L14:
        final com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b r12 = com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b.g.a(r14);
        if (r12 != null) goto L18;
        m.d("DiyGiftPresenter", "addGiftEffect play error, res is empty!", new Object[0]);
        r15.invoke();
        return;
    L18:
        String r2 = r14.h().m();
        if (r2 != null) goto L21;
        final String r10 = "";
    L22:
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r4 = r14.e();
        if (r4 == null) goto L25;
        r3 = r4.a;
    L25:
        if (r3 != null) goto L27;
        final String r11 = "";
    L29:
        if (r14.h().h() == null) goto L31;
        m.l("DiyGiftPresenter", "addGiftEffect play user size: " + r14.h().h().size(), new Object[0]);
        List<com.yy.hiyo.wallet.base.revenue.gift.bean.f> r5 = r14.h().h();
        Intrinsics.checkNotNullExpressionValue(r5, "result.giftBroInfo.revUserInfos");
        J(r5, new DiyGiftPresenter$play$1(this, r15, r14, r9, r10, r11, r12));
        return;
    L31:
        m.d("DiyGiftPresenter", "addGiftEffect revUserInfos error!", new Object[0]);
        r15.invoke();
        return;
    L27:
        r11 = r3;
        goto L29
    L21:
        r10 = r2;
        goto L22
    L13:
        r9 = r1;
        goto L14
    L9:
        r1 = null;
        goto L11
    }

    private final void R(final ResPersistUtils.Dir r19, final String r20, final com.yy.hiyo.wallet.base.revenue.gift.bean.d r21, final Function1<? super com.yy.hiyo.wallet.base.revenue.gift.bean.d, Unit> r22) {
        m.l("DiyGiftPresenter", "preLoadRes: " + r21.h().e(), new Object[0]);
        ResPersistUtils.d(r19, new com.yy.appbase.resource.file.e(r20, "", null, -1, null, 16, null), new com.yy.hiyo.wallet.prop.gift.ui.diy.c(r22, r21, this, r19, r20));
    }

    private static final void S(final Function1 r2, final com.yy.hiyo.wallet.base.revenue.gift.bean.d r3, DiyGiftPresenter r4, ResPersistUtils.Dir r5, String r6, String r7) {
        Intrinsics.checkNotNullParameter(r2, "$onFinish");
        Intrinsics.checkNotNullParameter(r3, "$result");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$cacheDir");
        Intrinsics.checkNotNullParameter(r6, "$url");
        if (TextUtils.isEmpty(r7) == true) goto L5;
        r2.invoke(r3);
        return;
    L5:
        m.l("DiyGiftPresenter", "reLoadRes: " + r3.h().e(), new Object[0]);
        r4.T(r5, r6, new DiyGiftPresenter$preLoadRes$1$1(r2, r3));
    }

    private final void T(ResPersistUtils.Dir r2, String r3, Function0<Unit> r4) {
        if (r2 != ResPersistUtils.Dir.GIFT_VIDEO) goto L5;
        ResDownloadUtils r5 = N();
    L6:
        r5.v(r3, new f(r4, r3));
        return;
    L5:
        r5 = M();
        goto L6
    }

    private final void U(final List<com.yy.hiyo.wallet.prop.gift.ui.diy.a> r17, final Function0<Unit> r18) {
        if (r17.isEmpty() == false) goto L6;
        m.l("DiyGiftPresenter", "realPlay end!", new Object[0]);
        r18.invoke();
        return;
    L6:
        com.yy.hiyo.wallet.prop.gift.ui.diy.a r2 = r17.remove(0);
        m.l("DiyGiftPresenter", "realPlay size: " + r17.size(), new Object[0]);
        com.yy.hiyo.wallet.prop.gift.ui.diy.b r6 = this.f;
        if (r6 == null) goto L10;
        r6.k4(this.c, r2.d(), r2.g(), r2.f(), r2.e(), r2.b(), r2.a(), r2.c(), new DiyGiftPresenter$realPlay$1$1(this, r17, r18));
        return;
    }

    private final void V(String r2, long r3, String r5) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L10;
        com.yy.hiyo.wallet.prop.gift.ui.diy.bean.a r0 = new com.yy.hiyo.wallet.prop.gift.ui.diy.bean.a();
        r0.f(r2);
        r0.g(r3);
        r0.e(r5);
        r0.h(SystemClock.elapsedRealtime());
        this.h.add(r0);
        W(this.h);
        return;
    }

    private final void W(List<com.yy.hiyo.wallet.prop.gift.ui.diy.bean.a> r5) {
        if (this.l == false) goto L6;
        m.l("DiyGiftPresenter", "saveDiyContentTextToFile: " + this.l + " return!", new Object[0]);
        return;
    L6:
        this.l = true;
        u.T(new g(r5, this), 0, com.yy.weight.extensions.a.C2724a.b.a());
    }

    private final void X(GetPropsPartsResult.PropsPart r2, String r3, com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> r4) {
        if (this.d == false) goto L6;
        m.d("DiyGiftPresenter", "sendProp error, isDestroy:" + this.d, new Object[0]);
        return;
    L6:
        com.yy.hiyo.wallet.prop.gift.ui.diy.d r0 = this.g;
        if (r0 == null) goto L10;
        r0.a(r2, r3, r4);
        return;
    }

    private final void Z(ViewGroup r10, ViewGroup r11, com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r12, com.yy.hiyo.wallet.prop.common.pannel.bean.c r13, GetPropsPartsResult r14) {
        boolean r1 = true;
        if (r14 == null) goto L10;
        Iterator<GetPropsPartsResult.PropsPart> r2 = r14.a().iterator();
    L6:
        if (r2.hasNext() == false) goto L10;
        GetPropsPartsResult.PropsPart r3 = r2.next();
        if (com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b.g.b(r3.getPartType().getValue()) == false) goto L6;
        r1 = false;
    L10:
        com.yy.hiyo.wallet.prop.gift.ui.diy.b r4 = this.f;
        if (r4 == null) goto L13;
        boolean r7 = r1;
        r4.Ob(r10, r11, r12, r13.t(), r7, new DiyGiftPresenter$showDiyGiftEditPanel$2(this));
    L13:
        if (r14 == null) goto L38;
        List<GetPropsPartsResult.PropsPart> r15 = r14.a();
        ArrayList r16 = new ArrayList();
        Iterator<T> r17 = r15.iterator();
    L16:
        if (r17.hasNext() == false) goto L26;
        Object r18 = r17.next();
        GetPropsPartsResult.PropsPart r19 = (GetPropsPartsResult.PropsPart) r18;
        com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b.a r5 = com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b.g;
        if (r5.d(r19.getPartType().getValue()) == true) goto L20;
        boolean r110 = false;
    L24:
        if (r110 == false) goto L16;
        r16.add(r18);
        goto L16
    L20:
        int r111 = r19.getPartType().getValue();
        if (r1 == false) goto L23;
        r110 = r5.c(r111);
        goto L24
    L23:
        r110 = r5.b(r111);
        goto L24
    L26:
        com.yy.hiyo.wallet.prop.gift.ui.diy.b r112 = this.f;
        if (r112 == null) goto L39;
        r112.Ea(r1, r13.o(), r13.t(), r16);
        return;
    L39:
        return;
    }

    public static /* synthetic */ void p(Function1 r0, com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, DiyGiftPresenter r2, ResPersistUtils.Dir r3, String r4, String r5) {
        S(r0, r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ void r(DiyGiftPresenter r0, com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, String r2) {
        r0.I(r1, r2);
    }

    public static final /* synthetic */ String s(DiyGiftPresenter r0) {
        return r0.L();
    }

    public static final /* synthetic */ List u(DiyGiftPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ boolean v(DiyGiftPresenter r0) {
        return r0.d;
    }

    public static final /* synthetic */ void w(DiyGiftPresenter r0) {
        r0.P();
    }

    public static final /* synthetic */ void x(DiyGiftPresenter r0, com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, Function0 r2) {
        r0.Q(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.bean.d y(DiyGiftPresenter r0) {
        return r0.o();
    }

    public static final /* synthetic */ void z(DiyGiftPresenter r0, ResPersistUtils.Dir r1, String r2, com.yy.hiyo.wallet.base.revenue.gift.bean.d r3, Function1 r4) {
        r0.R(r1, r2, r3, r4);
    }

    public void H(@NotNull final com.yy.hiyo.wallet.base.revenue.gift.bean.d r6) {
        Intrinsics.checkNotNullParameter(r6, "result");
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r0 = r6.e();
        if (r0 == null) goto L5;
        final String r1 = r0.M;
    L6:
        if (r1 != null) goto L8;
        r1 = "";
    L8:
        final com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b r2 = com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b.g.a(r6);
        if (r2 != null) goto L13;
        m.d("DiyGiftPresenter", "addGiftEffect res is empty!", new Object[0]);
        return;
    L13:
        if (r6.x() == false) goto L17;
        m.d("DiyGiftPresenter", "addGiftEffect isFinish", new Object[0]);
        return;
    L17:
        if (r2.e() != GetPropsPartsResult.PartType.BACKGROUND.getValue()) goto L19;
        R(ResPersistUtils.Dir.GIFT_SVGA, r2.d(), r6, new DiyGiftPresenter$addGiftEffect$1(this, r1));
        return;
    L19:
        R(ResPersistUtils.Dir.GIFT_VIDEO, r2.f(), r6, new DiyGiftPresenter$addGiftEffect$2(this, r2, r6, r1));
        return;
    L5:
        r1 = null;
        goto L6
    }

    @NotNull
    public final List<String> K(@Nullable String r10, long r11) {
        ArrayList r0 = new ArrayList();
        if (TextUtils.isEmpty(r10) == false) goto L5;
        return r0;
    L5:
        List<com.yy.hiyo.wallet.prop.gift.ui.diy.bean.a> r1 = this.h;
        ArrayList r2 = new ArrayList();
        Iterator<T> r3 = r1.iterator();
    L6:
        int r4 = 0;
        if (r3.hasNext() == false) goto L15;
        Object r5 = r3.next();
        com.yy.hiyo.wallet.prop.gift.ui.diy.bean.a r6 = (com.yy.hiyo.wallet.prop.gift.ui.diy.bean.a) r5;
        if (r6.c() == r11) goto L11;
    L13:
        if (r4 == 0) goto L6;
        r2.add(r5);
        goto L6
    L11:
        if (p1.k(r6.b(), r10) == false) goto L13;
        r4 = 1;
        goto L13
    L15:
        Iterator r12 = r.J0(r2, new a()).iterator();
    L17:
        if (r12.hasNext() == false) goto L23;
        com.yy.hiyo.wallet.prop.gift.ui.diy.bean.a r13 = (com.yy.hiyo.wallet.prop.gift.ui.diy.bean.a) r12.next();
        if (r4 >= 10) goto L17;
        if (TextUtils.isEmpty(r13.a()) == true) goto L17;
        StringBuilder r14 = new StringBuilder();
        r14.append("DIYCARD:");
        String r15 = r13.a();
        Intrinsics.e(r15);
        r14.append(r15);
        r0.add(r14.toString());
        r4 = r4 + 1;
        goto L17
    L23:
        return r0;
    }

    public final void Y(@NotNull com.yy.hiyo.wallet.prop.gift.ui.diy.d r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.g = r2;
    }

    public void c0(@Nullable ViewGroup r9, @NotNull ViewGroup r10, @NotNull com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r11, @NotNull com.yy.hiyo.wallet.prop.common.pannel.bean.c r12, int r13) {
        Intrinsics.checkNotNullParameter(r10, "buttonContainer");
        Intrinsics.checkNotNullParameter(r11, "buttonView");
        Intrinsics.checkNotNullParameter(r12, "props");
        if (r9 != null) goto L7;
        m.d("DiyGiftPresenter", "showPreviewPanel error!", new Object[0]);
        return;
    L7:
        if (this.k != r12.o()) goto L10;
        ToastUtils.l(com.yy.base.g.b, R.string.pull_to_refresh_refreshing_label);
        m.l("DiyGiftPresenter", "showPreviewPanel skip! id:" + this.k, new Object[0]);
        return;
    L10:
        int r2 = r12.o();
        m.l("DiyGiftPresenter", "showPreviewPanel cache:" + this.k + " id: " + r2, new Object[0]);
        this.k = r2;
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).P9(new com.yy.hiyo.wallet.base.revenue.gift.bean.l(com.yy.appbase.account.b.n(), r13, r2), new i(this, r9, r10, r11, r12));
    }

    @Override // com.yy.hiyo.wallet.prop.gift.effect.a
    public void h() {
        super.h();
        this.d = true;
        this.f = null;
        this.g = null;
        ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).nB("diy_gift_effect");
        if (this.c.getChildCount() <= 0) goto L10;
        this.c.removeAllViews();     // Catch: Exception -> L7
        return;
    L10:
        return;
    }
}
