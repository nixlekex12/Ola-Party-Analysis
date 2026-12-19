package com.yy.hiyo.bbs.home.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.hiyo.bbs.e1;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class SecretCallEntranceView extends YYFrameLayout {
    private YYConstraintLayout a;
    private YYSvgaImageView b;
    private YYConstraintLayout c;
    private RecycleImageView d;
    private RecycleImageView f;
    private YYTextView g;
    private RecycleImageView h;

    @Nullable
    private u i;
    private boolean j;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ SecretCallEntranceView a;

        a(SecretCallEntranceView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r6) {
            YYConstraintLayout r0 = SecretCallEntranceView.qc(this.a);
            YYSvgaImageView r1 = null;
            if (r0 != null) goto L6;
            Intrinsics.x("spreadLayout");
            r0 = null;
        L6:
            if (r0.getVisibility() != 8) goto L8;
            return;
        L8:
            g0 r2 = (g0) ServiceManagerProxy.c().U(g0.class);
            if (r2 == null) goto L11;
            UserInfoKS r3 = r2.u3(com.yy.appbase.account.b.n());
        L12:
            SVGADynamicEntity r4 = new SVGADynamicEntity();
            if (r3 == null) goto L17;
            String r5 = r3.avatar;
            if (r5 == null) goto L17;
            Boolean r7 = Boolean.valueOf(CommonExtensionsKt.k(r5));
        L19:
            if (com.yy.appbase.extension.a.b(r7, false) == false) goto L25;
            StringBuilder r8 = new StringBuilder();
            if (r3 == null) goto L23;
            String r9 = r3.avatar;
        L24:
            r8.append(r9);
            r8.append(x1.j(75));
            r4.o(r8.toString(), "img_230");
            goto L25
        L23:
            r9 = null;
        L25:
            Intrinsics.e(r6);
            com.opensource.svgaplayer.h r10 = new com.opensource.svgaplayer.h(r6, r4);
            YYSvgaImageView r11 = SecretCallEntranceView.uc(this.a);
            if (r11 != null) goto L28;
            Intrinsics.x("spreadSvga");
            r11 = null;
        L28:
            r11.setImageDrawable(r10);
            YYSvgaImageView r12 = SecretCallEntranceView.uc(this.a);
            if (r12 != null) goto L31;
            Intrinsics.x("spreadSvga");
        L32:
            r1.A();
            return;
        L31:
            r1 = r12;
        L17:
            r7 = null;
            goto L19
        L11:
            r3 = null;
            goto L12
        }
    }

    public SecretCallEntranceView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public SecretCallEntranceView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.j = true;
        LayoutInflater.from(getContext()).inflate(R.layout.layout_secret_call_entrance_view, this);
        View r5 = findViewById(R.id.spreadLayout);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.spreadLayout)");
        this.a = (YYConstraintLayout) r5;
        View r6 = findViewById(R.id.spreadSvga);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.spreadSvga)");
        this.b = (YYSvgaImageView) r6;
        View r7 = findViewById(R.id.foldLayout);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.foldLayout)");
        this.c = (YYConstraintLayout) r7;
        View r8 = findViewById(R.id.foldBgIv);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.foldBgIv)");
        this.d = (RecycleImageView) r8;
        View r9 = findViewById(R.id.foldCallIv);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.foldCallIv)");
        this.f = (RecycleImageView) r9;
        View r10 = findViewById(R.id.foldTv);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.foldTv)");
        this.g = (YYTextView) r10;
        View r11 = findViewById(R.id.spreadCloseIv);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.spreadCloseIv)");
        this.h = (RecycleImageView) r11;
        YYConstraintLayout r12 = this.a;
        RecycleImageView r13 = null;
        if (r12 != null) goto L5;
        Intrinsics.x("spreadLayout");
        r12 = null;
    L5:
        r12.setOnClickListener(new r(this));
        YYConstraintLayout r14 = this.c;
        if (r14 != null) goto L8;
        Intrinsics.x("foldLayout");
        r14 = null;
    L8:
        r14.setOnClickListener(new s(this));
        RecycleImageView r15 = this.h;
        if (r15 != null) goto L11;
        Intrinsics.x("spreadCloseIv");
    L12:
        r13.setOnClickListener(new t(this));
        return;
    L11:
        r13 = r15;
        goto L12
    }

    private final void Ac() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "secret_call_close"));
    }

    private final void Bc() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("page", com.yy.base.g.u).p("function_id", "secret_call_click"));
    }

    private final void Cc() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("page", com.yy.base.g.u).p("function_id", "secret_call_show"));
    }

    private final void Ec(boolean r14) {
        YYConstraintLayout r0 = this.a;
        RecycleImageView r2 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("spreadLayout");
        r0 = null;
    L6:
        if (r0.getVisibility() != 8) goto L8;
        return;
    L8:
        YYSvgaImageView r1 = this.b;
        if (r1 != null) goto L11;
        Intrinsics.x("spreadSvga");
        r1 = null;
    L11:
        r1.I();
        YYConstraintLayout r3 = this.a;
        if (r3 != null) goto L14;
        Intrinsics.x("spreadLayout");
        r3 = null;
    L14:
        r3.setVisibility(8);
        YYConstraintLayout r4 = this.c;
        if (r4 != null) goto L17;
        Intrinsics.x("foldLayout");
        r4 = null;
    L17:
        r4.setVisibility(0);
        long r5 = 0;
        if (r14 == false) goto L20;
        r5 = 200;
    L20:
        RecycleImageView r15 = this.d;
        if (r15 != null) goto L23;
        Intrinsics.x("foldBgIv");
        r15 = null;
    L23:
        ObjectAnimator r16 = com.yy.base.ani.g.b(r15, "scaleY", new float[]{2.5f, 1.0f});
        ObjectAnimator r6 = com.yy.base.ani.g.b(this, "translationY", new float[]{0.0f, w0.d(30.0f)});
        RecycleImageView r11 = this.d;
        if (r11 != null) goto L26;
        Intrinsics.x("foldBgIv");
        r11 = null;
    L26:
        com.yy.base.ani.g.b(r11, "translationY", new float[]{0.0f, w0.d(30.0f)});
        YYTextView r7 = this.g;
        if (r7 != null) goto L29;
        Intrinsics.x("foldTv");
        r7 = null;
    L29:
        com.yy.base.ani.g.b(r7, "translationY", new float[]{0.0f, w0.d(30.0f)});
        RecycleImageView r8 = this.f;
        if (r8 != null) goto L32;
        Intrinsics.x("foldCallIv");
    L33:
        com.yy.base.ani.g.b(r2, "translationY", new float[]{0.0f, w0.d(30.0f)});
        AnimatorSet r9 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r9, this, "");
        AnimatorSet.Builder r17 = r9.play(r16);
        if (r17 == null) goto L36;
        r17.with(r6);
    L36:
        r9.setDuration(r5);
        r9.start();
        return;
    L32:
        r2 = r8;
        goto L33
    }

    private final void Ic() {
        if (this.j == false) goto L9;
        this.j = false;
        YYConstraintLayout r1 = this.a;
        if (r1 != null) goto L7;
        Intrinsics.x("spreadLayout");
        r1 = null;
    L7:
        r1.setVisibility(0);
        return;
    }

    private final void Kc() {
        setVisibility(0);
        YYConstraintLayout r0 = this.a;
        YYSvgaImageView r1 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("spreadLayout");
        r0 = null;
    L6:
        if (r0.getVisibility() != 0) goto L18;
        YYSvgaImageView r2 = this.b;
        if (r2 != null) goto L11;
        Intrinsics.x("spreadSvga");
        r2 = null;
    L11:
        if (r2.m() == true) goto L19;
        DyResLoader r3 = DyResLoader.a;
        YYSvgaImageView r4 = this.b;
        if (r4 != null) goto L15;
        Intrinsics.x("spreadSvga");
    L16:
        com.yy.hiyo.dyres.inner.d r5 = e1.r;
        Intrinsics.checkNotNullExpressionValue(r5, "secret_call_entance_spread");
        r3.k(r1, r5, new a(this));
        return;
    L15:
        r1 = r4;
        goto L16
    L19:
        return;
    }

    public static /* synthetic */ void gc(SecretCallEntranceView r0, View r1) {
        pc(r0, r1);
    }

    public static /* synthetic */ void hc(SecretCallEntranceView r0, View r1) {
        mc(r0, r1);
    }

    public static /* synthetic */ void jc(SecretCallEntranceView r0, View r1) {
        lc(r0, r1);
    }

    private static final void lc(SecretCallEntranceView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.xc();
    }

    private static final void mc(SecretCallEntranceView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.xc();
    }

    private static final void pc(SecretCallEntranceView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Ac();
        r0.Ec(true);
    }

    public static final /* synthetic */ YYConstraintLayout qc(SecretCallEntranceView r0) {
        return r0.a;
    }

    public static final /* synthetic */ YYSvgaImageView uc(SecretCallEntranceView r0) {
        return r0.b;
    }

    private final void wc() {
        d1.u("key_bbs_secret_call_red" + com.yy.appbase.account.b.n(), true);
        com.yy.framework.core.z.i().l(y.a(com.yy.hiyo.home.base.a.a.c()));
    }

    public final void Fc() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.p.a;
        v.r().v(r0);
        y r1 = y.a(a0.f0);
        r1.b = "secretcall";
        com.yy.framework.core.z.i().l(r1);
    }

    public final void Jc(int r1) {
        if (r1 <= 0) goto L5;
        Ec(true);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void onPageHide() {
        setVisibility(8);
        YYSvgaImageView r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("spreadSvga");
        r0 = null;
    L5:
        r0.I();
    }

    public final void onPageShow() {
        Ic();
        Cc();
        Kc();
    }

    public final void setCallback(@NotNull u r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.i = r2;
    }

    public final void xc() {
        Bc();
        wc();
        u r0 = this.i;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        if (r1 == false) goto L10;
        Fc();
        return;
    L10:
        return;
    L5:
        if (r0.r() == true) goto L7;
        r1 = true;
        goto L7
    }
}
