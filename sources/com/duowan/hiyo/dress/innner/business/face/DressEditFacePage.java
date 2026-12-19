package com.duowan.hiyo.dress.innner.business.face;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.duowan.hiyo.dress.databinding.r0;
import com.duowan.hiyo.dress.innner.business.page.bean.DressPageData;
import com.duowan.hiyo.dress.innner.service.o;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressEditFacePage extends YYFrameLayout {

    @NotNull
    private final f a;

    @NotNull
    private final String b;

    @NotNull
    private final r0 c;
    private boolean d;

    @NotNull
    private final me.drakeet.multitype.f f;

    @NotNull
    private final List<com.duowan.hiyo.dress.innner.business.face.bean.a> g;

    @Nullable
    private AnimatorSet h;

    @Nullable
    private AnimatorSet i;

    @Nullable
    private ApparatusVH.a j;

    public static final class a extends RecyclerView.l {
        final /* synthetic */ DressEditFacePage a;
        final /* synthetic */ int b;

        a(DressEditFacePage r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r4, @NotNull View r5, @NotNull RecyclerView r6, @NotNull RecyclerView.x r7) {
            Intrinsics.checkNotNullParameter(r4, "outRect");
            Intrinsics.checkNotNullParameter(r5, "view");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Intrinsics.checkNotNullParameter(r7, "state");
            int r8 = r6.getChildAdapterPosition(r5);
            int r9 = CommonExtensionsKt.o(Integer.valueOf(DressEditFacePage.lc(this.a).getItemCount()));
            int r10 = r9 - 1;
            if (r10 > 0) goto L6;
            return;
        L6:
            if (r8 == 0) goto L8;
            if (r8 != r10) goto L16;
            if (e0.f() == true) goto L10;
        L9:
            int r11 = CommonExtensionsKt.d(20).intValue();
        L21:
            int r12 = 0;
        L22:
            r4.set(r11, 0, r12, 0);
            return;
        L10:
            r12 = CommonExtensionsKt.d(20).intValue();
            r11 = 0;
            goto L22
        L16:
            if (r9 > 5) goto L20;
            int r13 = this.b;
            if (r13 <= 0) goto L20;
            r12 = r13 / 2;
            r11 = r13 / 2;
        L20:
            r11 = 0;
            goto L21
        L8:
            if (e0.f() == false) goto L10;
            goto L9
        }
    }

    public static final class b extends BaseItemBinder<com.duowan.hiyo.dress.innner.business.face.bean.a, ApparatusVH> {
        final /* synthetic */ DressEditFacePage b;

        public static final class a implements h {
            final /* synthetic */ DressEditFacePage a;

            a(DressEditFacePage r1) {
                this.a = r1;
            }

            @Override // com.duowan.hiyo.dress.innner.business.face.h
            public void a(int r3, @NotNull ApparatusVH.a r4) {
                Intrinsics.checkNotNullParameter(r4, "item");
                if (DressEditFacePage.mc(this.a) == null) goto L5;
                DressEditFacePage.jc(this.a).a((int) r4.a().b());
            L5:
                DressEditFacePage.xc(this.a, r4);
                com.duowan.hiyo.dress.innner.business.hiido.d.a.b(r4.a().b());
            }

            @Override // com.duowan.hiyo.dress.innner.business.face.h
            @Nullable
            public ApparatusVH.a b() {
                return DressEditFacePage.mc(this.a);
            }
        }

        b(DressEditFacePage r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @NotNull
        protected ApparatusVH q(@NotNull LayoutInflater r7, @NotNull ViewGroup r8) {
            Intrinsics.checkNotNullParameter(r7, "inflater");
            Intrinsics.checkNotNullParameter(r8, "parent");
            return new ApparatusVH(r8, new a(this.b), null, 4, null);
        }
    }

    public static final class c extends com.yy.appbase.callback.f {
        final /* synthetic */ Function0<Unit> a;

        c(Function0<Unit> r1) {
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

    @JvmOverloads
    public DressEditFacePage(@NotNull Context r13, @NotNull f r14, @Nullable AttributeSet r15) {
        Intrinsics.checkNotNullParameter(r13, "context");
        Intrinsics.checkNotNullParameter(r14, "listener");
        super(r13, r15);
        this.a = r14;
        this.b = "DressEditFacePage";
        Context r16 = getContext();
        Intrinsics.checkNotNullExpressionValue(r16, "context");
        LayoutInflater r17 = LayoutInflater.from(r16);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r17, "from(context)");     // Catch: Exception -> L5
        r0 r18 = r0.b(r17, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r18, "bindingInflate(this, Lay…FacePageBinding::inflate)");
        this.c = r18;
        this.d = true;
        this.f = new me.drakeet.multitype.f();
        this.g = new ArrayList();
        k.k(r18.i, 0, new AnonymousClass1(this), 1, null);
        k.k(r18.g, 0, new AnonymousClass2(this), 1, null);
        k.k(r18.h, 0, new AnonymousClass3(this), 1, null);
        k.k(r18.f, 0, new AnonymousClass4(this), 1, null);
        Ec();
        k.E(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r16, e);
        LayoutInflater r19 = LayoutInflater.from(r16);
        Intrinsics.checkNotNullExpressionValue(r19, "from(context)");
        r18 = r0.b(r19, this);
        goto L7
    }

    public /* synthetic */ DressEditFacePage(Context r1, f r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    private final void Ac(boolean r4) {
        this.a.b(r4);
        YYImageView r2 = this.c.g;
        if (r4 == false) goto L5;
        r2.setBackgroundResource(R.drawable.bg_ffef16_corner_15);
        this.c.h.setBackgroundColor(x0.b(R.color.transparent));
    L6:
        this.d = r4;
        return;
    L5:
        r2.setBackgroundColor(x0.b(R.color.transparent));
        this.c.h.setBackgroundResource(R.drawable.bg_ffef16_corner_15);
        goto L6
    }

    private final void Cc() {
        if (this.h != null) goto L5;
        return;
    L5:
        if (this.i == null) goto L16;
        this.c.c.clearAnimation();
        this.c.b.clearAnimation();
        AnimatorSet r0 = this.h;
        if (r0 == null) goto L10;
        r0.cancel();
        r0.removeAllListeners();
    L10:
        AnimatorSet r1 = this.i;
        if (r1 == null) goto L15;
        r1.cancel();
        r1.removeAllListeners();
        return;
    L15:
        return;
    }

    private final void Ec() {
        int r0 = ((a1.f().m() - CommonExtensionsKt.d(40).intValue()) / 5) - CommonExtensionsKt.d(64).intValue();
        this.c.d.addItemDecoration(new a(this, r0));
        me.drakeet.multitype.f r1 = this.f;
        r1.w(com.duowan.hiyo.dress.innner.business.face.bean.a.class, new b(this));
        r1.y(this.g);
        this.c.d.setAdapter(this.f);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void Fc() {
        if ((!this.g.isEmpty()) == false) goto L6;
        this.j = null;
        this.f.notifyDataSetChanged();
        return;
    L6:
        ((o) ServiceManagerProxy.getService(o.class)).r6(new com.duowan.hiyo.dress.innner.business.face.a(this));
    }

    private static final void Ic(DressEditFacePage r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isAttachToWindow() == false) goto L8;
        Intrinsics.checkNotNullExpressionValue(r2, "list");
        if ((!r2.isEmpty()) == false) goto L9;
        r1.g.clear();
        r1.g.addAll(r2);
        r1.j = null;
        r1.f.notifyDataSetChanged();
        return;
    L9:
        return;
    }

    private final void Jc(Function0<Unit> r10) {
        AnimatorSet r0 = this.i;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isRunning());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L11;
        r10.invoke();
        return;
    L11:
        if (com.yy.base.g.a() > 1) goto L14;
        r10.invoke();
        return;
    L14:
        YYConstraintLayout r2 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r2, "vb.dressFaceTopContainer");
        YYConstraintLayout r3 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.dressFaceBottomContainer");
        ObjectAnimator r4 = com.yy.base.ani.g.a(r2, View.TRANSLATION_Y, new float[]{0.0f, -r2.getHeight()});
        ObjectAnimator r5 = com.yy.base.ani.g.a(r3, View.TRANSLATION_Y, new float[]{0.0f, r3.getHeight()});
        AnimatorSet r6 = this.i;
        if (r6 == null) goto L17;
        r6.cancel();
        r6.removeAllListeners();
    L17:
        AnimatorSet r7 = com.yy.base.ani.f.a();
        this.i = r7;
        Intrinsics.e(r7);
        r7.setDuration(200);
        r7.setInterpolator(new AccelerateInterpolator());
        r7.addListener(new c(r10));
        r7.playTogether(new Animator[]{r4, r5});
        r7.start();
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void Kc() {
        AnimatorSet r0 = this.h;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isRunning());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L9;
        return;
    L9:
        YYConstraintLayout r2 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r2, "vb.dressFaceTopContainer");
        YYConstraintLayout r3 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.dressFaceBottomContainer");
        if (r2.getHeight() <= 0) goto L12;
        int r4 = r2.getHeight();
    L14:
        if (r3.getHeight() <= 0) goto L16;
        int r5 = r3.getHeight();
    L17:
        ObjectAnimator r6 = com.yy.base.ani.g.a(r2, View.TRANSLATION_Y, new float[]{-r4, 0.0f});
        ObjectAnimator r7 = com.yy.base.ani.g.a(r3, View.TRANSLATION_Y, new float[]{r5, 0.0f});
        AnimatorSet r8 = this.h;
        if (r8 == null) goto L20;
        r8.cancel();
        r8.removeAllListeners();
    L20:
        AnimatorSet r9 = com.yy.base.ani.f.a();
        this.h = r9;
        Intrinsics.e(r9);
        r9.setDuration(200);
        r9.setInterpolator(new DecelerateInterpolator());
        r9.playTogether(new Animator[]{r6, r7});
        r9.start();
        return;
    L16:
        r5 = CommonExtensionsKt.d(120).intValue();
        goto L17
    L12:
        r4 = CommonExtensionsKt.d(50).intValue();
        goto L14
    L5:
        r1 = null;
        goto L7
    }

    private final void Mc() {
        Jc(new DressEditFacePage$realBack$1(this));
    }

    private final void Nc(final Function1<? super String, Unit> r3) {
        ((com.duowan.hiyo.dress.innner.business.page.service.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.service.c.class)).h(new DressEditFacePage$saveEditedBSList$1(r3, this));
    }

    public static /* synthetic */ void gc(DressEditFacePage r0, List r1) {
        Ic(r0, r1);
    }

    public static final /* synthetic */ void hc(DressEditFacePage r0, boolean r1) {
        r0.Ac(r1);
    }

    public static final /* synthetic */ f jc(DressEditFacePage r0) {
        return r0.a;
    }

    public static final /* synthetic */ me.drakeet.multitype.f lc(DressEditFacePage r0) {
        return r0.f;
    }

    public static final /* synthetic */ ApparatusVH.a mc(DressEditFacePage r0) {
        return r0.j;
    }

    public static final /* synthetic */ String pc(DressEditFacePage r0) {
        return r0.b;
    }

    public static final /* synthetic */ boolean qc(DressEditFacePage r0) {
        return r0.d;
    }

    public static final /* synthetic */ void uc(DressEditFacePage r0) {
        r0.Mc();
    }

    public static final /* synthetic */ void wc(DressEditFacePage r0, Function1 r1) {
        r0.Nc(r1);
    }

    public static final /* synthetic */ void xc(DressEditFacePage r0, ApparatusVH.a r1) {
        r0.j = r1;
    }

    public final void Bc() {
        if (this.a.d() == false) goto L5;
        this.a.c(new DressEditFacePage$clickBack$1(this));
        com.duowan.hiyo.dress.innner.business.hiido.d.a.i();
        return;
    L5:
        Mc();
    }

    public final void T5() {
        if (getVisibility() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        m.l("DressEditFacePage", "showPage return!", new Object[0]);
        return;
    L9:
        k.Y(this);
        Kc();
        Fc();
        ((com.duowan.hiyo.dress.innner.business.page.service.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.service.c.class)).i();
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Cc();
    }

    public final void setDataKvo(@NotNull DressPageData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.c.j.setDataKvo(r2);
    }
}
