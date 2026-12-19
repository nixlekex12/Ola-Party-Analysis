package com.yy.hiyo.wallet.prop.gift.ui.diy.view.old;

import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.l3;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.databinding.l;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.GetPropsPartsResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class DiyGiftEditPanelOld extends YYLinearLayout {

    @Nullable
    private ViewGroup a;

    @Nullable
    private com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b b;

    @NotNull
    private final n<GetPropsPartsResult.PropsPart, String, com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d>, Unit> c;

    @NotNull
    private final l d;
    private final long f;
    private boolean g;
    private boolean h;

    @NotNull
    private final List<GetPropsPartsResult.PropsPart> i;
    private int j;

    @Nullable
    private GetPropsPartsResult.PropsPart k;

    @Nullable
    private View l;

    @NotNull
    private final DiyGiftInputViewOld m;
    private boolean n;

    @Nullable
    private Function0<Unit> o;

    @NotNull
    private final j p;

    @NotNull
    private final j q;

    @Nullable
    private f r;

    @NotNull
    private final j s;

    @NotNull
    private final j t;

    @NotNull
    private final j u;

    @NotNull
    private final j v;

    public static final class a implements com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> {
        final /* synthetic */ DiyGiftEditPanelOld a;

        a(DiyGiftEditPanelOld r1) {
            this.a = r1;
        }

        public void a(@Nullable com.yy.hiyo.wallet.base.revenue.prop.bean.d r2) {
            DiyGiftEditPanelOld.U(this.a, false);
            this.a.X();
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.wallet.base.revenue.prop.bean.d r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, @Nullable String r3) {
            DiyGiftEditPanelOld.U(this.a, false);
            if (r2 != 20925) goto L5;
            ToastUtils.n(com.yy.base.g.b, x0.k(R.string.diy_gift_panel_content_limit_tip));
            DiyGiftEditPanelOld.A(this.a).d.setLimitStyle(true);
            return;
        L5:
            this.a.X();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public DiyGiftEditPanelOld(@NotNull Context r7, @Nullable ViewGroup r8, @Nullable com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r9, @NotNull n<? super GetPropsPartsResult.PropsPart, ? super String, ? super com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d>, Unit> r10, @Nullable AttributeSet r11) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r10, "onSendClick");
        super(r7, r11);
        this.a = r8;
        this.b = r9;
        this.c = r10;
        Context r12 = getContext();
        Intrinsics.checkNotNullExpressionValue(r12, "context");
        LayoutInflater r13 = LayoutInflater.from(r12);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");     // Catch: Exception -> L5
        l r14 = l.b(r13, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r14, "bindingInflate(this, Lay…GiftEditBinding::inflate)");
        this.d = r14;
        this.f = 300;
        this.i = new ArrayList();
        this.p = k.b(new DiyGiftEditPanelOld$mOnItemCallback$2(this));
        this.q = k.b(new DiyGiftEditPanelOld$mCardAdapter$2(this));
        this.s = k.b(new DiyGiftEditPanelOld$onSendClickInterceptor$2(this));
        setClickable(true);
        setFocusable(true);
        setOrientation(1);
        r14.i.setAdapter(getMCardAdapter());
        r14.c.setOnClickListener(new com.yy.hiyo.wallet.prop.gift.ui.diy.view.old.a(this));
        DiyGiftInputViewOld r15 = r14.d;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.diyGiftEditContentLy");
        this.m = r15;
        r15.setInputEditTextFocusable(false);
        com.yy.weight.extensions.k.k(r15.getEditTextClickView(), 0, new AnonymousClass2(this), 1, null);
        r14.g.setOnClickListener(new b(this));
        this.t = k.b(new DiyGiftEditPanelOld$onInputDialogListener$2(this));
        this.u = k.b(new DiyGiftEditPanelOld$mPanelInSet$2(this));
        this.v = k.b(new DiyGiftEditPanelOld$mPanelOutSet$2(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r12, e);
        LayoutInflater r16 = LayoutInflater.from(r12);
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");
        r14 = l.b(r16, this);
        goto L7
    }

    public /* synthetic */ DiyGiftEditPanelOld(Context r7, ViewGroup r8, com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r9, n r10, AttributeSet r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 16) == 0) goto L5;
        r11 = null;
    L5:
        this(r7, r8, r9, r10, r11);
    }

    public static final /* synthetic */ l A(DiyGiftEditPanelOld r0) {
        return r0.d;
    }

    public static final /* synthetic */ long B(DiyGiftEditPanelOld r2) {
        return r2.f;
    }

    public static final /* synthetic */ List C(DiyGiftEditPanelOld r0) {
        return r0.i;
    }

    public static final /* synthetic */ DiyGiftInputViewOld D(DiyGiftEditPanelOld r0) {
        return r0.m;
    }

    public static final /* synthetic */ DiyGiftEditPanelOld$mOnItemCallback$2.a E(DiyGiftEditPanelOld r0) {
        return r0.getMOnItemCallback();
    }

    public static final /* synthetic */ View F(DiyGiftEditPanelOld r0) {
        return r0.l;
    }

    public static final /* synthetic */ void H(DiyGiftEditPanelOld r0) {
        r0.Y();
    }

    public static final /* synthetic */ void J(DiyGiftEditPanelOld r0) {
        r0.b0();
    }

    public static final /* synthetic */ void K(DiyGiftEditPanelOld r0, GetPropsPartsResult.PropsPart r1) {
        r0.c0(r1);
    }

    public static final /* synthetic */ void L(DiyGiftEditPanelOld r0) {
        r0.d0();
    }

    public static final /* synthetic */ void M(DiyGiftEditPanelOld r0) {
        r0.e0();
    }

    public static final /* synthetic */ void N(DiyGiftEditPanelOld r0) {
        r0.f0();
    }

    public static final /* synthetic */ void O(DiyGiftEditPanelOld r0, boolean r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void P(DiyGiftEditPanelOld r0, boolean r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void T(DiyGiftEditPanelOld r0, View r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void U(DiyGiftEditPanelOld r0, boolean r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void V(DiyGiftEditPanelOld r0) {
        r0.j0();
    }

    private final void Y() {
        this.g = false;
    }

    private final void b0() {
        this.g = true;
        m.l("DiyGiftEditPanel", "mPanelInSet, onAnimationStart mIsAnimating=%s", new Object[]{true});
    }

    private final void c0(GetPropsPartsResult.PropsPart r3) {
        if (Intrinsics.c(r3, this.k) == false) goto L5;
        return;
    L5:
        View r0 = this.l;
        if (r0 == null) goto L9;
        r0.setSelected(false);
    L9:
        this.k = r3;
        this.d.d.setBgUrl(r3.getImg());
    }

    private final void d0() {
        this.g = false;
        this.h = false;
        f r0 = this.r;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isShowing());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L13;
        f r2 = this.r;
        if (r2 == null) goto L11;
        r2.dismiss();
    L11:
        this.r = null;
    L13:
        if (getParent() != null) goto L15;
        return;
    L15:
        if ((getParent() instanceof ViewGroup) == false) goto L26;
        ViewParent r3 = getParent();     // Catch: Exception -> L18
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L18
        ((ViewGroup) r3).removeView(this);     // Catch: Exception -> L18
        return;
    L18:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L28;
        throw e;
    L28:
        return;
    L26:
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void e0() {
        this.g = true;
    }

    private final void f0() {
        if (this.k != null) goto L6;
        m.d("DiyGiftEditPanel", "mSelectedCard is null!", new Object[0]);
        return;
    L6:
        String r0 = this.d.d.getText();
        if (TextUtils.isEmpty(r0) == false) goto L11;
        ToastUtils.n(com.yy.base.g.b, x0.k(R.string.diy_gift_panel_content_empty_tip));
        return;
    L11:
        if (this.n == false) goto L14;
        m.d("DiyGiftEditPanel", "onSendGift return!", new Object[0]);
        return;
    L14:
        this.n = true;
        GetPropsPartsResult.PropsPart r1 = this.k;
        Intrinsics.e(r1);
        this.c.invoke(r1, r0, new a(this));
        com.yy.hiyo.wallet.prop.gift.statis.a.i(r1.getPartId());
    }

    private final f getInputDialog() {
        if (this.r != null) goto L6;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        f r0 = new f(r1, this.m);
        this.r = r0;
        Intrinsics.e(r0);
        r0.C(getOnInputDialogListener());
    L6:
        if (this.k == null) goto L8;
        f r2 = this.r;
        Intrinsics.e(r2);
        GetPropsPartsResult.PropsPart r3 = this.k;
        Intrinsics.e(r3);
        r2.D(r3);
    L9:
        f r4 = this.r;
        Intrinsics.e(r4);
        return r4;
    L8:
        m.d("DiyGiftEditPanel", "mSelectedCard is null!", new Object[0]);
        goto L9
    }

    private final me.drakeet.multitype.f getMCardAdapter() {
        return (me.drakeet.multitype.f) this.q.getValue();
    }

    private final DiyGiftEditPanelOld$mOnItemCallback$2.a getMOnItemCallback() {
        return (DiyGiftEditPanelOld$mOnItemCallback$2.a) this.p.getValue();
    }

    private final AnimatorSet getMPanelInSet() {
        return (AnimatorSet) this.u.getValue();
    }

    private final AnimatorSet getMPanelOutSet() {
        return (AnimatorSet) this.v.getValue();
    }

    private final DiyGiftEditPanelOld$onInputDialogListener$2.a getOnInputDialogListener() {
        return (DiyGiftEditPanelOld$onInputDialogListener$2.a) this.t.getValue();
    }

    private final DiyGiftEditPanelOld$onSendClickInterceptor$2.a getOnSendClickInterceptor() {
        return (DiyGiftEditPanelOld$onSendClickInterceptor$2.a) this.s.getValue();
    }

    private final void j0() {
        f r0 = this.r;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isShowing());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == true) goto L10;
        getInputDialog().E();
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L7
    }

    public static /* synthetic */ void r(DiyGiftEditPanelOld r0, View r1) {
        u(r0, r1);
    }

    public static /* synthetic */ void s(DiyGiftEditPanelOld r0, View r1) {
        z(r0, r1);
    }

    private static final void u(DiyGiftEditPanelOld r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.X();
    }

    private static final void z(DiyGiftEditPanelOld r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        String r3 = l3.b.a();
        r1.m.setText(r3);
        com.yy.hiyo.wallet.prop.gift.statis.a.h(r1.j);
    }

    public final void X() {
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r0 = this.b;
        if (r0 == null) goto L21;
        if (this.a == null) goto L21;
        Intrinsics.e(r0);
        if (Intrinsics.c(r0.getView().getParent(), this.a) == true) goto L21;
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r1 = this.b;
        Intrinsics.e(r1);
        View r2 = r1.getView();
        if (r2.getParent() != null) goto L11;
    L19:
        ViewGroup r3 = this.a;
        Intrinsics.e(r3);
        r3.addView(r1.getView());
        r1.setOnSendClickInterceptor(null);
        goto L21
    L11:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L19;
        ViewParent r4 = r2.getParent();     // Catch: Exception -> L14
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L14
        ((ViewGroup) r4).removeView(r2);     // Catch: Exception -> L14
    L14:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L19;
        throw e;
    L21:
        if (isAttachToWindow() == true) goto L23;
        return;
    L23:
        getMPanelOutSet().start();
        d1.y("diy_gift_edit_content_cache", this.d.d.getText());
        this.n = false;
        Function0<Unit> r5 = this.o;
        if (r5 == null) goto L26;
        r5.invoke();
    L26:
        this.o = null;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void g0(int r6, @NotNull List<GetPropsPartsResult.PropsPart> r7) {
        Intrinsics.checkNotNullParameter(r7, "list");
        this.j = r6;
        this.i.clear();
        ArrayList r8 = new ArrayList();
        Iterator<T> r0 = r7.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        GetPropsPartsResult.PropsPart r1 = (GetPropsPartsResult.PropsPart) r0.next();
        if (r1.getStatus() == GetPropsPartsResult.PartStatus.VISIBLE) goto L7;
        m.l("DiyGiftEditPanel", "setDiyGiftCardData: " + r1.getPartId() + " status = " + r1.getStatus(), new Object[0]);
        goto L4
    L7:
        r8.add(r1);
        goto L4
    L10:
        if ((!r8.isEmpty()) == false) goto L12;
        this.i.addAll(r7);
    L12:
        getMCardAdapter().notifyDataSetChanged();
        String r9 = d1.o("diy_gift_edit_content_cache");
        if (TextUtils.isEmpty(r9) == true) goto L22;
        DiyGiftInputViewOld r10 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r9, "cache");
        r10.setText(r9);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void h0(@NotNull ViewGroup r5) {
        Intrinsics.checkNotNullParameter(r5, "layer");
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r0 = this.b;
        if (r0 == null) goto L19;
        Intrinsics.e(r0);
        if (Intrinsics.c(r0.getView().getParent(), this.d.b) == true) goto L19;
        com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r1 = this.b;
        Intrinsics.e(r1);
        View r2 = r1.getView();
        if (r2.getParent() != null) goto L9;
    L17:
        this.d.b.addView(r1.getView());
        r1.setOnSendClickInterceptor(getOnSendClickInterceptor());
        goto L19
    L9:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L17;
        ViewParent r3 = r2.getParent();     // Catch: Exception -> L12
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L12
        ((ViewGroup) r3).removeView(r2);     // Catch: Exception -> L12
    L12:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L17;
        throw e;
    L19:
        if (isAttachToWindow() == false) goto L22;
        return;
    L22:
        if (getParent() != null) goto L27;
        this.h = true;
        r5.addView(this);
        getMPanelInSet().start();
        return;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent r2) {
        if (this.g == false) goto L6;
        return true;
    L6:
        return super.onInterceptTouchEvent(r2);
    }

    public final void setOnDismissListener(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "dismissListener");
        this.o = r2;
    }
}
