package com.duowan.hiyo.dress.innner.business.page;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.lifecycle.Lifecycle;
import com.duowan.hiyo.dress.databinding.k1;
import com.duowan.hiyo.dress.innner.business.face.DressEditFacePage;
import com.duowan.hiyo.dress.innner.business.history.ShoppingHistoryPage;
import com.duowan.hiyo.dress.innner.business.mall.IMallLayoutBehavior;
import com.duowan.hiyo.dress.innner.business.page.bean.DressPageData;
import com.duowan.hiyo.dress.innner.business.page.bean.OperateStep;
import com.duowan.hiyo.dress.innner.business.page.dialog.DressSync3dAvatarDialog;
import com.duowan.hiyo.dress.innner.business.page.toolbar.DressProductDetailLayout;
import com.duowan.hiyo.dress.innner.business.shopcart.ShoppingCartLayout;
import com.duowan.hiyo.dress.innner.business.shopcart.ShoppingCartPanel;
import com.duowan.hiyo.dress.innner.business.shopcart.data.ShoppingCartData;
import com.duowan.hiyo.dress.innner.service.DressMallCategoryData;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.RightBannerMvpContext;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.s;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import commodity.CommodityType;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import net.ihago.money.api.dressup.DataReport;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressPage extends YYConstraintLayout {

    @NotNull
    public static final b x = null;

    @NotNull
    private final e0 d;

    @NotNull
    private final DressPageData f;

    @NotNull
    private final com.duowan.hiyo.dress.base.dresspage.a g;

    @NotNull
    private final a h;

    @NotNull
    private final IMallLayoutBehavior i;

    @NotNull
    private final k1 j;

    @NotNull
    private final com.yy.base.event.kvo.helper.a k;

    @NotNull
    private final kotlin.j l;

    @NotNull
    private final kotlin.j m;

    @Nullable
    private AnimatorSet n;

    @Nullable
    private ObjectAnimator o;

    @Nullable
    private Runnable p;

    @NotNull
    private final UserInfoKS q;

    @Nullable
    private ShoppingHistoryPage r;

    @NotNull
    private final kotlin.j s;

    @Nullable
    private DressEditFacePage t;

    @NotNull
    private final kotlin.j u;

    @Nullable
    private AnimatorSet v;

    @Nullable
    private AnimatorSet w;

    public interface a {
        void a(@NotNull MallBaseItem r1);

        void c(int r1);

        void d();

        void e(boolean r1);

        void f(int r1, int r2);
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c extends com.yy.appbase.callback.f {
        final /* synthetic */ DressPage a;

        c(DressPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            YYLinearLayout r3 = DressPage.L3(this.a).x;
            Intrinsics.checkNotNullExpressionValue(r3, "viewBinding.lySuccessToast");
            k.E(r3);
        }
    }

    public static final class d implements s {
        final /* synthetic */ DressPage a;

        d(DressPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.s
        public boolean C8() {
            return s.a.c(this);
        }

        @Override // com.yy.hiyo.channel.base.s
        public int getLocation() {
            return 30;
        }

        @Override // com.yy.hiyo.channel.base.s
        @Nullable
        public String getRoomId() {
            return s.a.a(this);
        }

        @Override // com.yy.hiyo.channel.base.s
        @Nullable
        public com.yy.hiyo.wallet.base.action.c m3() {
            return s.a.b(this);
        }
    }

    public static final class e extends ShoppingHistoryPage {
        final /* synthetic */ DressPage f;

        e(DressPage r1, Context r2) {
            this.f = r1;
            Intrinsics.checkNotNullExpressionValue(r2, "context");
            super(r2);
        }

        @Override // com.duowan.hiyo.dress.innner.business.history.ShoppingHistoryPage, com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
        public /* bridge */ /* synthetic */ String getWindowName() {
            return com.yy.base.memoryrecycle.views.e.b(this);
        }

        @Override // com.yy.framework.core.ui.l
        protected void onHide() {
            super.onHide();
            DressPage.Q3(this.f, null);
        }
    }

    public static final class f extends com.yy.appbase.callback.f {
        final /* synthetic */ Function0<Unit> a;

        f(Function0<Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            this.a.invoke();
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            this.a.invoke();
        }
    }

    public static final class g extends com.yy.appbase.callback.f {
        final /* synthetic */ Function0<Unit> a;

        g(Function0<Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            this.a.invoke();
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            this.a.invoke();
        }
    }

    public static final class h extends com.yy.appbase.callback.g {
        final /* synthetic */ DressPage a;

        h(DressPage r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(DressPage r0) {
            c(r0);
        }

        private static final void c(DressPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            YYSvgaImageView r2 = DressPage.L3(r1).m;
            Intrinsics.checkNotNullExpressionValue(r2, "viewBinding.collectSuccess");
            k.E(r2);
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            final DressPage r0 = this.a;
            u.W(new com.duowan.hiyo.dress.innner.business.page.g(r0));
        }
    }

    public static final class i extends com.yy.appbase.callback.f {
        final /* synthetic */ DressPage a;

        i(DressPage r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(DressPage r0) {
            b(r0);
        }

        private static final void b(DressPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            DressPage.z3(r1);
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            if (DressPage.D3(this.a) != null) goto L6;
            final DressPage r4 = this.a;
            DressPage.R3(r4, new com.duowan.hiyo.dress.innner.business.page.h(r4));
            u.X(DressPage.D3(this.a), 2000);
            return;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            YYLinearLayout r3 = DressPage.L3(this.a).x;
            Intrinsics.checkNotNullExpressionValue(r3, "viewBinding.lySuccessToast");
            k.Y(r3);
        }
    }

    static {
        x = new b(null);
    }

    public DressPage(@NotNull e0 r3, @NotNull DressPageData r4, @NotNull com.duowan.hiyo.dress.base.dresspage.a r5, @NotNull a r6, @NotNull IMallLayoutBehavior r7) {
        Intrinsics.checkNotNullParameter(r3, "panelLayer");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r6, "viewCallback");
        Intrinsics.checkNotNullParameter(r7, "mallBehavior");
        super(r3.getContext());
        this.d = r3;
        this.f = r4;
        this.g = r5;
        this.h = r6;
        this.i = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        k1 r10 = k1.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…ressPageBinding::inflate)");
        this.j = r10;
        com.yy.base.event.kvo.helper.a r11 = new com.yy.base.event.kvo.helper.a(this);
        this.k = r11;
        this.l = kotlin.k.b(DressPage$shoppingCartPanel$2.INSTANCE);
        this.m = kotlin.k.b(new DressPage$dialogLinkManager$2(this));
        UserInfoKS r12 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r12, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        this.q = r12;
        this.s = kotlin.k.b(new DressPage$activityContext$2(this));
        this.u = kotlin.k.b(new DressPage$categoryViews$2(this));
        a4(this.f);
        r11.d(this.f);
        r11.d(r12);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r13 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r10 = k1.b(r13, this);
        goto L7
    }

    private static final void A4(Ref$ObjectRef r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback2");
        Function1 r3 = (Function1) r1.element;
        if (r3 == null) goto L5;
        r3.invoke(Boolean.FALSE);
    L5:
        r1.element = null;
    }

    public static final /* synthetic */ DressPageData B3(DressPage r0) {
        return r0.f;
    }

    public static final /* synthetic */ DressEditFacePage C3(DressPage r0) {
        return r0.t;
    }

    public static final /* synthetic */ Runnable D3(DressPage r0) {
        return r0.p;
    }

    private final void G4() {
        if (this.j.o.f() == false) goto L16;
        DressEditFacePage r0 = this.t;
        if (r0 != null) goto L7;
        Boolean r1 = null;
    L13:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L16;
        return;
    L7:
        if (r0.getVisibility() != 0) goto L9;
        boolean r2 = true;
    L10:
        r1 = Boolean.valueOf(r2);
        goto L13
    L9:
        r2 = false;
    L16:
        if (this.j.o.f() == false) goto L18;
    L20:
        u4(new DressPage$showEditFacePage$2(this));
        return;
    L18:
        if (this.t != null) goto L20;
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        DressEditFacePage r4 = new DressEditFacePage(r3, new DressPage$showEditFacePage$1(this), null, 4, null);
        this.t = r4;
        Intrinsics.e(r4);
        r4.setDataKvo(this.f);
        YYPlaceHolderView r5 = this.j.o;
        DressEditFacePage r6 = this.t;
        Intrinsics.e(r6);
        r5.c(r6);
        goto L20
    }

    public static final /* synthetic */ e0 H3(DressPage r0) {
        return r0.d;
    }

    public static final /* synthetic */ ShoppingCartData J3(DressPage r0) {
        return r0.getShoppingCartData();
    }

    public static final /* synthetic */ ShoppingCartPanel K3(DressPage r0) {
        return r0.getShoppingCartPanel();
    }

    public static final /* synthetic */ k1 L3(DressPage r0) {
        return r0.j;
    }

    public static final /* synthetic */ a M3(DressPage r0) {
        return r0.h;
    }

    public static /* synthetic */ void M4(DressPage r0, int r1, Function1 r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L5;
        r1 = R.string.btn_back_origin;
    L5:
        r0.L4(r1, r2);
    }

    public static final /* synthetic */ boolean N3(DressPage r0) {
        return r0.i4();
    }

    public static final /* synthetic */ void O3(DressPage r0) {
        r0.o4();
    }

    private static final void O4(Ref$ObjectRef r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback2");
        Function1 r3 = (Function1) r1.element;
        if (r3 == null) goto L5;
        r3.invoke(Boolean.TRUE);
    L5:
        r1.element = null;
    }

    public static final /* synthetic */ boolean P3(DressPage r0, int r1) {
        return r0.x4(r1);
    }

    public static final /* synthetic */ void Q3(DressPage r0, ShoppingHistoryPage r1) {
        r0.r = r1;
    }

    public static final /* synthetic */ void R3(DressPage r0, Runnable r1) {
        r0.p = r1;
    }

    private static final void R4(Ref$ObjectRef r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback2");
        Function1 r3 = (Function1) r1.element;
        if (r3 == null) goto L5;
        r3.invoke(Boolean.FALSE);
    L5:
        r1.element = null;
    }

    public static final /* synthetic */ void S3(DressPage r0) {
        r0.G4();
    }

    public static final /* synthetic */ void T3(DressPage r0) {
        r0.Y4();
    }

    private final void V3(final ShoppingCartData r8, final ShoppingCartLayout r9) {
        com.duowan.hiyo.dress.innner.service.pay.a r1 = (com.duowan.hiyo.dress.innner.service.pay.a) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.service.pay.a.class);
        com.duowan.hiyo.dress.base.bean.e r0 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud().a();
        DataReport r3 = new DataReport.Builder().gid(r0.b()).room_id(r0.a()).build();
        Intrinsics.checkNotNullExpressionValue(r3, "dataReport");
        r1.r7(r8, r3, new DressPage$buySelectedInCart$1(r9, r8), new DressPage$buySelectedInCart$2(r8, r9), new DressPage$buySelectedInCart$3(r8));
    }

    private final void W3() {
        int r0 = ((com.duowan.hiyo.dress.innner.business.page.moremenu.d) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.moremenu.d.class)).Uh();
        boolean r2 = false;
        m.l("FTDressPage", "checkMenuRedPoint redNum: " + r0, new Object[0]);
        if (r0 < 0) goto L9;
        YYView r1 = this.j.B;
        Intrinsics.checkNotNullExpressionValue(r1, "viewBinding.redPointView");
        if (r1.getVisibility() != 0) goto L7;
        r2 = true;
    L7:
        if (r2 == true) goto L11;
        YYView r3 = this.j.B;
        Intrinsics.checkNotNullExpressionValue(r3, "viewBinding.redPointView");
        k.Y(r3);
        com.duowan.hiyo.dress.innner.business.hiido.e.a.P();
        return;
    L11:
        return;
    L9:
        YYView r4 = this.j.B;
        Intrinsics.checkNotNullExpressionValue(r4, "viewBinding.redPointView");
        k.E(r4);
    }

    private final void X3() {
        this.f.getOperateFaceStep().clear();
        this.f.setCanFaceBack(false);
        this.f.setCanFaceRecover(false);
    }

    private final void Y3() {
        AnimatorSet r0 = this.n;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isStarted());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L11;
        AnimatorSet r2 = this.n;
        if (r2 == null) goto L11;
        r2.end();
    L11:
        ObjectAnimator r3 = this.o;
        if (r3 == null) goto L14;
        Boolean r4 = Boolean.valueOf(r3.isStarted());
    L16:
        if (com.yy.appbase.extension.a.a(r4) == false) goto L20;
        ObjectAnimator r5 = this.o;
        if (r5 == null) goto L20;
        r5.end();
    L20:
        Runnable r6 = this.p;
        if (r6 == null) goto L23;
        u.Y(r6);
        this.p = null;
    L23:
        YYLinearLayout r7 = this.j.x;
        Intrinsics.checkNotNullExpressionValue(r7, "viewBinding.lySuccessToast");
        k.E(r7);
        return;
    L14:
        r4 = null;
        goto L16
    L5:
        r1 = null;
        goto L7
    }

    private final void Y4() {
        if (com.yy.appbase.extensions.f.f(this.q) == false) goto L6;
        return;
    L6:
        if (this.g.c() == false) goto L13;
        com.duowan.hiyo.dress.base.bean.e r0 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud().a();
        Pair[] r3 = new Pair[2];
        r3[0] = o.a("game_id", r0.b());
        String r1 = r0.a();
        if (r1 != null) goto L10;
        r1 = "";
    L10:
        r3[1] = o.a("room_id", r1);
        Map<String, String> r8 = j0.k(r3);
        ((g0) ServiceManagerProxy.getService(g0.class)).sz(this.q, true, this.f.getGender(), r8, null);
        ToastUtils.l(com.yy.base.g.b, R.string.short_tips_already_sync_avatar_3d);
        return;
    L13:
        if (d1.g("key_show_sync_3d_avatar_dialog", true) == true) goto L15;
        return;
    L15:
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        DressSync3dAvatarDialog r2 = new DressSync3dAvatarDialog.a(r4).k(new com.duowan.hiyo.dress.innner.business.page.b(this)).h(R.style.DialogAnimation).a();
        getDialogLinkManager().x(r2);
        d1.u("key_show_sync_3d_avatar_dialog", false);
        com.duowan.hiyo.dress.innner.a.a.i();
    }

    private final void a4(final DressPageData r11) {
        k.k(this.j.u, 0, new DressPage$createView$1(this), 1, null);
        k.k(this.j.C, 0, new DressPage$createView$2(this, r11), 1, null);
        final com.duowan.hiyo.dress.base.bean.e r0 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud().a();
        String r1 = r0.a();
        if (TextUtils.isEmpty(r1) == true) goto L5;
        com.yy.hiyo.channel.base.service.j r2 = ((l) ServiceManagerProxy.getService(l.class)).tm(r1);
    L7:
        if (r2 == null) goto L13;
        EnterParam r3 = r2.v();
        if (r3 == null) goto L13;
        HashMap<String, Object> r4 = r3.extra;
        if (r4 == null) goto L13;
        boolean r5 = Intrinsics.c(r4.get("openDress"), Boolean.TRUE);
    L14:
        if (r5 == true) goto L25;
        if (r2 == null) goto L21;
        EnterParam r6 = r2.v();
        if (r6 == null) goto L21;
        HashMap<String, Object> r7 = r6.extra;
        if (r7 == null) goto L21;
        boolean r8 = Intrinsics.c(r7.get("sceneUpgrade"), Boolean.TRUE);
    L22:
        if (r8 == true) goto L25;
        final String r9 = "1";
    L26:
        m.l("FTDressPage", "createView saveSource: " + r9, new Object[0]);
        k.k(this.j.c, 0, new DressPage$createView$3(r0, r9, this), 1, null);
        YYTextView r10 = this.j.d;
        Intrinsics.checkNotNullExpressionValue(r10, "viewBinding.buyRed");
        k.D(r10, FontUtils.FontType.HagoNumber);
        k.k(this.j.z, 0, new DressPage$createView$4(this), 1, null);
        k.k(this.j.h, 0, new DressPage$createView$5(this), 1, null);
        k.k(this.j.k, 0, new DressPage$createView$6(this), 1, null);
        k.k(this.j.g, 0, new DressPage$createView$7(this), 1, null);
        k.k(this.j.l, 0, new DressPage$createView$8(this), 1, null);
        this.j.y.setData(r11);
        this.j.n.setOnCurrencyClick(DressPage$createView$9.INSTANCE);
        f4();
        if (d1.g("key_dress_show_face_edit", false) == true) goto L29;
        YYImageView r12 = this.j.i;
        Intrinsics.checkNotNullExpressionValue(r12, "viewBinding.categoryFaceEditGuide");
        k.Y(r12);
        d1.u("key_dress_show_face_edit", true);
        com.duowan.hiyo.dress.innner.business.hiido.d.a.f();
    L29:
        ((com.duowan.hiyo.dress.innner.business.page.moremenu.d) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.moremenu.d.class)).onPageShow();
        W3();
        return;
    L21:
        r8 = false;
    L25:
        r9 = "2";
    L13:
        r5 = false;
        goto L14
    L5:
        r2 = null;
        goto L7
    }

    private static final void a5(DressPage r8, View r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        com.duowan.hiyo.dress.base.bean.e r10 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud().a();
        Pair[] r0 = new Pair[2];
        r0[0] = o.a("game_id", r10.b());
        String r11 = r10.a();
        if (r11 != null) goto L5;
        r11 = "";
    L5:
        r0[1] = o.a("room_id", r11);
        Map<String, String> r6 = j0.k(r0);
        ((g0) ServiceManagerProxy.getService(g0.class)).sz(r8.q, true, r8.f.getGender(), r6, null);
    }

    private final void c4() {
        if (this.v != null) goto L5;
        return;
    L5:
        if (this.w == null) goto L16;
        this.j.t.clearAnimation();
        this.j.p.clearAnimation();
        this.j.s.clearAnimation();
        this.j.r.clearAnimation();
        AnimatorSet r0 = this.v;
        if (r0 == null) goto L10;
        r0.cancel();
        r0.removeAllListeners();
    L10:
        AnimatorSet r1 = this.w;
        if (r1 == null) goto L15;
        r1.cancel();
        r1.removeAllListeners();
        return;
    L15:
        return;
    }

    private final void c5() {
        ShoppingCartData r0 = getShoppingCartData();
        if (r0.getHasUnBuyDress() == false) goto L8;
        int r1 = r0.getCartList().size();
        this.j.c.setText(x0.k(R.string.btn_dress_buy));
        if (r1 <= 0) goto L7;
        this.j.d.setText(String.valueOf(r1));
        YYTextView r2 = this.j.d;
        Intrinsics.checkNotNullExpressionValue(r2, "viewBinding.buyRed");
        k.Y(r2);
        return;
    L7:
        YYTextView r3 = this.j.d;
        Intrinsics.checkNotNullExpressionValue(r3, "viewBinding.buyRed");
        k.E(r3);
        return;
    L8:
        YYTextView r4 = this.j.d;
        Intrinsics.checkNotNullExpressionValue(r4, "viewBinding.buyRed");
        k.E(r4);
        this.j.c.setText(R.string.btn_dress_save);
    }

    private final void d4() {
        if (this.o != null) goto L5;
        ObjectAnimator r0 = com.yy.base.ani.g.a(this.j.x, View.ALPHA, new float[]{1.0f, 0.0f}).setDuration(500);
        this.o = r0;
        Intrinsics.e(r0);
        r0.addListener(new c(this));
        com.yy.base.ani.a.c(this.o, this.j.x, "");
    L5:
        ObjectAnimator r1 = this.o;
        Intrinsics.e(r1);
        if (r1.isStarted() == true) goto L12;
        Runnable r2 = this.p;
        if (r2 == null) goto L10;
        u.Y(r2);
        this.p = null;
    L10:
        ObjectAnimator r3 = this.o;
        Intrinsics.e(r3);
        r3.start();
        return;
    }

    private final void f4() {
        this.j.v.setBehavior(this.i);
        ((com.yy.hiyo.channel.cbase.tools.g) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.tools.g.class)).Tt(this.j.b, getActivityContext(), new d(this));
        this.k.d(getShoppingCartData());
        this.k.d(this.f.getOperateStep());
        RightBannerMvpContext r0 = getActivityContext();
        if (r0 == null) goto L5;
        r0.E0(Lifecycle.Event.ON_PAUSE);
    L5:
        com.duowan.hiyo.dress.base.bean.g r1 = this.i.v1();
        if (r1 == null) goto L8;
        int r2 = r1.c();
    L9:
        if (r2 > 0) goto L11;
    L13:
        r2 = CommodityType.CommodityTypePersonalDecorate.getValue();
    L14:
        x4(r2);
        return;
    L11:
        if (l4(r2) == false) goto L13;
    L8:
        r2 = 0;
        goto L9
    }

    private final RightBannerMvpContext getActivityContext() {
        return (RightBannerMvpContext) this.s.getValue();
    }

    private final Map<Integer, com.duowan.hiyo.dress.innner.business.page.a> getCategoryViews() {
        return (Map) this.u.getValue();
    }

    private final ShoppingCartData getShoppingCartData() {
        return this.f.getShoppingCartListData().d();
    }

    private final ShoppingCartPanel getShoppingCartPanel() {
        return (ShoppingCartPanel) this.l.getValue();
    }

    private final boolean i4() {
        return this.f.getOperateFaceStep().hadChanged();
    }

    private final boolean l4(int r2) {
        if (r2 != CommodityType.CommodityTypePersonalDecorate.getValue()) goto L5;
    L10:
        return true;
    L5:
        if (r2 == CommodityType.CommodityTypeMount.getValue()) goto L10;
        if (r2 == CommodityType.CommodityTypeMakeUp.getValue()) goto L10;
        return false;
    }

    private final void o4() {
        DressEditFacePage r0 = this.t;
        if (r0 != null) goto L5;
        Boolean r1 = null;
    L11:
        if (com.yy.appbase.extension.a.a(r1) == true) goto L13;
        return;
    L13:
        YYConstraintLayout r2 = this.j.q;
        Intrinsics.checkNotNullExpressionValue(r2, "viewBinding.dressMallContainer");
        k.Y(r2);
        t4(new DressPage$onHideEditFacePage$1(this));
        return;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        boolean r3 = true;
    L8:
        r1 = Boolean.valueOf(r3);
        goto L11
    L7:
        r3 = false;
        goto L8
    }

    @KvoMethodAnnotation(name = "kvo_cartList", sourceClass = ShoppingCartData.class, thread = 1)
    private final void onCartListChanged(com.yy.base.event.kvo.b r1) {
        c5();
    }

    @KvoMethodAnnotation(name = "hasUnBuyDress", sourceClass = ShoppingCartData.class, thread = 1)
    private final void onCartUnBuyChanged(com.yy.base.event.kvo.b r1) {
        c5();
    }

    public static /* synthetic */ void r3(Ref$ObjectRef r0, DialogInterface r1) {
        A4(r0, r1);
    }

    public static /* synthetic */ void s3(Ref$ObjectRef r0, View r1) {
        O4(r0, r1);
    }

    public static /* synthetic */ void t3(Ref$ObjectRef r0, DialogInterface r1) {
        R4(r0, r1);
    }

    private final void t4(Function0<Unit> r14) {
        AnimatorSet r0 = this.w;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isRunning());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L10;
        return;
    L10:
        if (com.yy.base.g.a() > 1) goto L13;
        r14.invoke();
        return;
    L13:
        YYConstraintLayout r2 = this.j.t;
        Intrinsics.checkNotNullExpressionValue(r2, "viewBinding.dressMallTopContainer");
        YYConstraintLayout r3 = this.j.p;
        Intrinsics.checkNotNullExpressionValue(r3, "viewBinding.dressMallBottomContainer");
        YYConstraintLayout r4 = this.j.s;
        Intrinsics.checkNotNullExpressionValue(r4, "viewBinding.dressMallStartContainer");
        YYConstraintLayout r5 = this.j.r;
        Intrinsics.checkNotNullExpressionValue(r5, "viewBinding.dressMallEndContainer");
        ObjectAnimator r6 = com.yy.base.ani.g.a(r2, View.TRANSLATION_Y, new float[]{-r2.getHeight(), 0.0f});
        ObjectAnimator r7 = com.yy.base.ani.g.a(r3, View.TRANSLATION_Y, new float[]{r3.getHeight(), 0.0f});
        ObjectAnimator r8 = com.yy.base.ani.g.a(r4, View.TRANSLATION_X, new float[]{(-r4.getWidth()) - CommonExtensionsKt.d(15).floatValue(), 0.0f});
        ObjectAnimator r9 = com.yy.base.ani.g.a(r5, View.TRANSLATION_X, new float[]{r5.getWidth() + CommonExtensionsKt.d(15).floatValue(), 0.0f});
        AnimatorSet r10 = this.w;
        if (r10 == null) goto L16;
        r10.cancel();
        r10.removeAllListeners();
    L16:
        AnimatorSet r11 = com.yy.base.ani.f.a();
        this.w = r11;
        Intrinsics.e(r11);
        r11.setDuration(400);
        r11.setInterpolator(new AccelerateInterpolator());
        r11.addListener(new f(r14));
        r11.playTogether(new Animator[]{r6, r7, r8, r9});
        r11.start();
        return;
    L5:
        r1 = null;
        goto L7
    }

    public static /* synthetic */ void u3(Ref$ObjectRef r0, View r1) {
        z4(r0, r1);
    }

    private final void u4(Function0<Unit> r14) {
        AnimatorSet r0 = this.v;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isRunning());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L10;
        return;
    L10:
        if (com.yy.base.g.a() > 1) goto L13;
        r14.invoke();
        return;
    L13:
        YYConstraintLayout r2 = this.j.t;
        Intrinsics.checkNotNullExpressionValue(r2, "viewBinding.dressMallTopContainer");
        YYConstraintLayout r3 = this.j.p;
        Intrinsics.checkNotNullExpressionValue(r3, "viewBinding.dressMallBottomContainer");
        YYConstraintLayout r4 = this.j.s;
        Intrinsics.checkNotNullExpressionValue(r4, "viewBinding.dressMallStartContainer");
        YYConstraintLayout r5 = this.j.r;
        Intrinsics.checkNotNullExpressionValue(r5, "viewBinding.dressMallEndContainer");
        ObjectAnimator r6 = com.yy.base.ani.g.a(r2, View.TRANSLATION_Y, new float[]{0.0f, -r2.getHeight()});
        ObjectAnimator r7 = com.yy.base.ani.g.a(r3, View.TRANSLATION_Y, new float[]{0.0f, r3.getHeight()});
        ObjectAnimator r8 = com.yy.base.ani.g.a(r5, View.TRANSLATION_X, new float[]{0.0f, r5.getWidth() + CommonExtensionsKt.d(15).floatValue()});
        ObjectAnimator r9 = com.yy.base.ani.g.a(r4, View.TRANSLATION_X, new float[]{0.0f, (-r4.getWidth()) - CommonExtensionsKt.d(15).floatValue()});
        AnimatorSet r10 = this.v;
        if (r10 == null) goto L16;
        r10.cancel();
        r10.removeAllListeners();
    L16:
        AnimatorSet r11 = com.yy.base.ani.f.a();
        this.v = r11;
        Intrinsics.e(r11);
        r11.setDuration(400);
        r11.setInterpolator(new DecelerateInterpolator());
        r11.addListener(new g(r14));
        r11.playTogether(new Animator[]{r6, r7, r8, r9});
        r11.start();
        return;
    L5:
        r1 = null;
        goto L7
    }

    public static /* synthetic */ void v3(DressPage r0, View r1) {
        a5(r0, r1);
    }

    public static final /* synthetic */ void w3(DressPage r0, ShoppingCartData r1, ShoppingCartLayout r2) {
        r0.V3(r1, r2);
    }

    private final void w4(int r5, boolean r6) {
        int r0 = this.f.getCurSelectedCategory();
        com.duowan.hiyo.dress.innner.business.page.a r1 = getCategoryViews().get(Integer.valueOf(this.f.getCurSelectedCategory()));
        if (r1 == null) goto L5;
        r1.b(false);
    L5:
        com.duowan.hiyo.dress.innner.business.page.a r2 = getCategoryViews().get(Integer.valueOf(r5));
        if (r2 == null) goto L8;
        r2.b(true);
    L8:
        this.f.setCurSelectedCategory(r5);
        DressMallCategoryData r3 = this.f.getMallData();
        this.j.v.setData(r3);
        if (r6 == false) goto L12;
        this.h.f(r0, r5);
    L12:
        if (r5 != CommodityType.CommodityTypeMount.getValue()) goto L15;
        com.duowan.hiyo.dress.innner.business.hiido.e.a.W(0);
        return;
    L15:
        if (r5 != CommodityType.CommodityTypePersonalDecorate.getValue()) goto L18;
        com.duowan.hiyo.dress.innner.business.hiido.e.a.h(0);
        return;
    L18:
        if (r5 != CommodityType.CommodityTypeMakeUp.getValue()) goto L23;
        com.duowan.hiyo.dress.innner.business.hiido.e.a.G(0);
        return;
    }

    private final boolean x4(int r5) {
        DressEditFacePage r0 = this.t;
        if (r0 != null) goto L5;
        Boolean r1 = null;
    L11:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L23;
        if (i4() == false) goto L19;
        DressEditFacePage r2 = this.t;
        if (r2 == null) goto L17;
        r2.Bc();
    L17:
        w4(r5, false);
        return false;
    L19:
        DressEditFacePage r3 = this.t;
        if (r3 == null) goto L23;
        r3.Bc();
    L23:
        if (this.f.getCurSelectedCategory() != r5) goto L32;
        com.duowan.hiyo.dress.innner.business.page.a r4 = getCategoryViews().get(Integer.valueOf(r5));
        if (r4 != null) goto L27;
    L29:
        boolean r6 = false;
    L30:
        if (r6 == false) goto L32;
        return false;
    L27:
        if (r4.a() != true) goto L29;
        r6 = true;
    L32:
        w4(r5, true);
        return true;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        boolean r7 = true;
    L8:
        r1 = Boolean.valueOf(r7);
        goto L11
    L7:
        r7 = false;
        goto L8
    }

    public static final /* synthetic */ void y3(DressPage r0) {
        r0.X3();
    }

    public static final /* synthetic */ void z3(DressPage r0) {
        r0.d4();
    }

    private static final void z4(Ref$ObjectRef r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback2");
        Function1 r3 = (Function1) r1.element;
        if (r3 == null) goto L5;
        r3.invoke(Boolean.TRUE);
    L5:
        r1.element = null;
    }

    public final void C4(boolean r5) {
        YYSvgaImageView r0 = this.j.m;
        Intrinsics.checkNotNullExpressionValue(r0, "viewBinding.collectSuccess");
        k.Y(r0);
        this.j.m.setLoops(1);
        this.j.m.setCallback(new h(this));
        if (r5 == false) goto L5;
        DyResLoader r6 = DyResLoader.a;
        YYSvgaImageView r1 = this.j.m;
        com.yy.hiyo.dyres.inner.d r2 = com.duowan.hiyo.dress.base.a.b;
        String r3 = "dress_collect_success";
    L6:
        Intrinsics.checkNotNullExpressionValue(r2, r3);
        r6.m(r1, r2, true);
        return;
    L5:
        r6 = DyResLoader.a;
        r1 = this.j.m;
        r2 = com.duowan.hiyo.dress.base.a.a;
        r3 = "dress_collect_cancel";
        goto L6
    }

    public final void E4(@Nullable MallBaseItem r3) {
        this.j.z.setData(r3);
        DressProductDetailLayout r0 = this.j.z;
        Intrinsics.checkNotNullExpressionValue(r0, "viewBinding.productDetailLayout");
        int r1 = 0;
        if (r3 == null) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == true) goto L9;
        r1 = 8;
    L9:
        r0.setVisibility(r1);
        return;
    L5:
        r4 = false;
        goto L6
    }

    public final void H4(@NotNull Function1<? super Integer, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        com.duowan.hiyo.dress.innner.business.page.dialog.k.a r0 = new com.duowan.hiyo.dress.innner.business.page.dialog.k.a(r1);
        String r2 = x0.k(R.string.dress_give_up_save);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.dress_give_up_save)");
        String r3 = x0.k(R.string.dress_customization_save);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.dress_customization_save)");
        com.duowan.hiyo.dress.innner.business.page.dialog.k r4 = r0.l(r2, r3).k(R.color.color_FF4460).g(R.style.normal_yydialog).h(R.style.bottom_dialog_anim).a();
        r4.x(r5);
        getDialogLinkManager().x(r4);
    }

    public final void K4(@NotNull Function1<? super Integer, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        com.duowan.hiyo.dress.innner.business.page.dialog.k.a r0 = new com.duowan.hiyo.dress.innner.business.page.dialog.k.a(r1);
        String r2 = x0.k(R.string.dress_give_up_save);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.dress_give_up_save)");
        String r3 = x0.k(R.string.dress_customization_back_origin);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.dress…ustomization_back_origin)");
        com.duowan.hiyo.dress.innner.business.page.dialog.k r4 = r0.l(r2, r3).g(R.style.normal_yydialog).h(R.style.bottom_dialog_anim).a();
        r4.x(r5);
        getDialogLinkManager().x(r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L4(int r4, @NotNull Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        r0.element = r5;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        com.duowan.hiyo.dress.innner.business.page.dialog.g r6 = new com.duowan.hiyo.dress.innner.business.page.dialog.g.a(r1).k(r4, new com.duowan.hiyo.dress.innner.business.page.e(r0)).g(R.style.normal_yydialog).h(R.style.bottom_dialog_anim).a();
        r6.l(new com.duowan.hiyo.dress.innner.business.page.f(r0));
        getDialogLinkManager().x(r6);
    }

    public final void S4(@NotNull Function1<? super Integer, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        com.duowan.hiyo.dress.innner.business.page.dialog.k r0 = new com.duowan.hiyo.dress.innner.business.page.dialog.k.a(r1).g(R.style.normal_yydialog).h(R.style.bottom_dialog_anim).a();
        r0.x(r4);
        getDialogLinkManager().x(r0);
    }

    public final void T4(int r8, int r9) {
        this.j.D.setImageResource(r8);
        this.j.E.setText(x0.k(r9));
        if (this.n != null) goto L5;
        ObjectAnimator r10 = com.yy.base.ani.g.a(this.j.x, View.TRANSLATION_Y, new float[]{-w0.d(54.0f), 0.0f}).setDuration(500);
        Intrinsics.checkNotNullExpressionValue(r10, "ofFloat(\n               …       ).setDuration(500)");
        r10.addListener(new i(this));
        ObjectAnimator r11 = com.yy.base.ani.g.a(this.j.x, View.ALPHA, new float[]{0.0f, 1.0f}).setDuration(500);
        Intrinsics.checkNotNullExpressionValue(r11, "ofFloat(viewBinding.lySu…        .setDuration(500)");
        AnimatorSet r1 = com.yy.base.ani.f.a();
        this.n = r1;
        com.yy.base.ani.a.c(r1, this.j.x, "");
        AnimatorSet r2 = this.n;
        Intrinsics.e(r2);
        r2.playTogether(new Animator[]{r10, r11});
    L5:
        AnimatorSet r12 = this.n;
        Intrinsics.e(r12);
        if (r12.isStarted() == true) goto L8;
    L9:
        ObjectAnimator r13 = this.o;
        if (r13 == null) goto L12;
        Boolean r14 = Boolean.valueOf(r13.isStarted());
    L14:
        if (com.yy.appbase.extension.a.a(r14) == false) goto L18;
        ObjectAnimator r15 = this.o;
        if (r15 == null) goto L18;
        r15.end();
    L18:
        AnimatorSet r16 = this.n;
        Intrinsics.e(r16);
        r16.start();
        return;
    L12:
        r14 = null;
        goto L14
    L8:
        if (this.p == null) goto L9;
    }

    public final void d5() {
        W3();
    }

    public final void e4() {
        DressEditFacePage r0 = this.t;
        if (r0 != null) goto L5;
        Boolean r1 = null;
    L11:
        if (com.yy.appbase.extension.a.a(r1) == true) goto L13;
        return;
    L13:
        DressEditFacePage r2 = this.t;
        if (r2 == null) goto L17;
        r2.Bc();
        return;
    L17:
        return;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        boolean r3 = true;
    L8:
        r1 = Boolean.valueOf(r3);
        goto L11
    L7:
        r3 = false;
        goto L8
    }

    @NotNull
    public final com.yy.framework.core.ui.dialog.frame.h getDialogLinkManager() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.m.getValue();
    }

    @NotNull
    public final com.duowan.hiyo.dress.innner.business.shopcart.data.b getShoppingCartListData() {
        return this.f.getShoppingCartListData();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hideLoading() {
        YYProgressBar r0 = this.j.w;
        Intrinsics.checkNotNullExpressionValue(r0, "viewBinding.loadingProgress");
        k.E(r0);
    }

    public final boolean j4() {
        YYProgressBar r0 = this.j.w;
        Intrinsics.checkNotNullExpressionValue(r0, "viewBinding.loadingProgress");
        if (r0.getVisibility() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean n4() {
        if (getShoppingCartPanel().d() == false) goto L5;
        return true;
    L5:
        DressEditFacePage r0 = this.t;
        if (r0 != null) goto L8;
        Boolean r1 = null;
    L14:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L19;
        DressEditFacePage r2 = this.t;
        if (r2 == null) goto L18;
        r2.Bc();
    L18:
        return true;
    L19:
        ShoppingHistoryPage r3 = this.r;
        if (r3 == null) goto L25;
        if (r3 == null) goto L23;
        r3.destroy();
    L23:
        this.r = null;
        return true;
    L25:
        return false;
    L8:
        if (r0.getVisibility() != 0) goto L10;
        boolean r4 = true;
    L11:
        r1 = Boolean.valueOf(r4);
        goto L14
    L10:
        r4 = false;
        goto L11
    }

    public final void onDestroy() {
        ((com.duowan.hiyo.dress.innner.business.page.moremenu.d) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.moremenu.d.class)).Fv();
        RightBannerMvpContext r0 = getActivityContext();
        if (r0 == null) goto L5;
        r0.E0(Lifecycle.Event.ON_DESTROY);
    L5:
        hideLoading();
        getShoppingCartListData().c();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Y3();
        c4();
    }

    @KvoMethodAnnotation(name = "stepIndex", sourceClass = OperateStep.class, thread = 1)
    public final void onStepChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        getShoppingCartListData().e(this.f.getOperateStep().getCurrent());
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        W3();
    }

    public final void p4() {
        if (this.r != null) goto L5;
        e r1 = new e(this, this.d.getContext());
        r1.o0(this.d);
        this.r = r1;
    L5:
        com.duowan.hiyo.dress.innner.business.hiido.e.a.A();
    }

    public final void showLoading() {
        YYProgressBar r0 = this.j.w;
        Intrinsics.checkNotNullExpressionValue(r0, "viewBinding.loadingProgress");
        k.Y(r0);
    }

    public final void v4(@NotNull com.duowan.hiyo.dress.base.bean.g r2) {
        Intrinsics.checkNotNullParameter(r2, "params");
        if (r2.b() > 0) goto L5;
        return;
    L5:
        if (l4(r2.b()) == true) goto L7;
        return;
    L7:
        if (x4(r2.b()) == true) goto L12;
        this.j.v.g0();
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y4(@NotNull Function1<? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        r0.element = r4;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        com.duowan.hiyo.dress.innner.business.page.dialog.g r5 = new com.duowan.hiyo.dress.innner.business.page.dialog.g.a(r1).k(R.string.dress_give_up_save, new com.duowan.hiyo.dress.innner.business.page.c(r0)).m(R.color.color_FF4460).g(R.style.normal_yydialog).h(R.style.bottom_dialog_anim).a();
        r5.l(new com.duowan.hiyo.dress.innner.business.page.d(r0));
        getDialogLinkManager().x(r5);
    }
}
