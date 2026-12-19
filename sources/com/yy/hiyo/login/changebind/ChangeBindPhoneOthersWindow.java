package com.yy.hiyo.login.changebind;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.e3;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.login.security.route.BaseLoginWindow;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.uaasadmin.ErrCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ChangeBindPhoneOthersWindow extends BaseLoginWindow {
    private final boolean b;

    @NotNull
    private final com.yy.hiyo.login.databinding.g c;

    @Nullable
    private d0 d;

    @Nullable
    private o0 f;

    @Nullable
    private n0 g;
    private int h;

    public ChangeBindPhoneOthersWindow(boolean r9) {
        super("LOGIN_CHANGE_BIND_PHONE_OTHERS", null, null, null, 14, null);
        this.b = r9;
        ViewGroup r10 = getBaseLayer();
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        boolean r2 = false;
        LayoutInflater r4 = LayoutInflater.from(r1);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");     // Catch: Exception -> L9
        if (r10 == null) goto L6;
        boolean r5 = true;
    L7:
        com.yy.hiyo.login.databinding.g r11 = com.yy.hiyo.login.databinding.g.c(r4, r10, r5);     // Catch: Exception -> L9
    L14:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…neOthersBinding::inflate)");
        this.c = r11;
        this.h = 1;
        r11.l.setBg(R.color.color_F7F8FB);
        Uc(1);
        setOnClickListener(new g());
        t r12 = t.a;
        if (this.b == false) goto L17;
        String r0 = "1";
    L18:
        r12.a("account_query_exposure", kotlin.collections.j0.e(kotlin.o.a("change_type", r0)));
        return;
    L17:
        r0 = "2";
        goto L18
    L6:
        r5 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r3 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");
        if (r10 == null) goto L13;
        r2 = true;
    L13:
        r11 = com.yy.hiyo.login.databinding.g.c(r3, r10, r2);
        goto L14
    }

    public static /* synthetic */ void Cc(View r0) {
        ad(r0);
    }

    public static /* synthetic */ void Ec(View r0) {
        Fc(r0);
    }

    private static final void Fc(View r1) {
        com.yy.base.utils.a0.b(r1.getContext(), r1);
    }

    public static final /* synthetic */ d0 Ic(ChangeBindPhoneOthersWindow r0) {
        return r0.d;
    }

    public static final /* synthetic */ n0 Jc(ChangeBindPhoneOthersWindow r0) {
        return r0.g;
    }

    public static final /* synthetic */ o0 Kc(ChangeBindPhoneOthersWindow r0) {
        return r0.f;
    }

    public static final /* synthetic */ void Mc(ChangeBindPhoneOthersWindow r0, int r1) {
        r0.Uc(r1);
    }

    public static final /* synthetic */ void Nc(ChangeBindPhoneOthersWindow r0, d0 r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void Oc(ChangeBindPhoneOthersWindow r0, n0 r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void Sc(ChangeBindPhoneOthersWindow r0, o0 r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void Tc(ChangeBindPhoneOthersWindow r0, d0 r1, o0 r2, n0 r3, Function1 r4) {
        r0.Vc(r1, r2, r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Uc(int r23) {
        int r2 = this.h - 1;
        int r4 = r23 - 1;
        if (r23 == 1) goto L19;
        AttributeSet r14 = null;
        Object[] r15 = 0;
        int r16 = 2;
        if (r23 == 2) goto L14;
        if (r23 == 3) goto L10;
    L23:
        this.h = r23;
        if (r23 != 1) goto L26;
        i.b(this);
        return;
    L26:
        i.c(this);
        return;
    L10:
        if (this.c.d.getChildAt(2) != null) goto L12;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        final StepThreeNewPhoneInfoPage r5 = new StepThreeNewPhoneInfoPage(r6, null, 2, null);
        r5.Cc(new ChangeBindPhoneOthersWindow$selectStep$3(this, r5));
        this.c.d.addView(r5);
    L12:
        Yc(r2, r4);
        RecycleImageView r3 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(r3, "bind.stepOneIcon");
        com.yy.weight.extensions.k.r(r3, R.drawable.login_change_bind_step_done);
        this.c.g.setTextColor(-16777216);
        RecycleImageView r7 = this.c.j;
        Intrinsics.checkNotNullExpressionValue(r7, "bind.stepTwoIcon");
        com.yy.weight.extensions.k.r(r7, R.drawable.login_change_bind_step_done);
        this.c.k.setTextColor(-16777216);
        RecycleImageView r8 = this.c.h;
        Intrinsics.checkNotNullExpressionValue(r8, "bind.stepThreeIcon");
        com.yy.weight.extensions.k.r(r8, R.drawable.login_change_bind_step_doing);
        this.c.i.setTextColor(-16777216);
        goto L23
    L14:
        if (this.c.d.getChildAt(1) != null) goto L16;
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        final StepTwoOrderInfoPage r10 = new StepTwoOrderInfoPage(r9, r14, r16, r15 == true ? 1 : 0);
        r10.ed(new ChangeBindPhoneOthersWindow$selectStep$2(this, r10));
        this.c.d.addView(r10);
    L16:
        Yc(r2, r4);
        RecycleImageView r11 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(r11, "bind.stepOneIcon");
        com.yy.weight.extensions.k.r(r11, R.drawable.login_change_bind_step_done);
        this.c.g.setTextColor(-16777216);
        RecycleImageView r12 = this.c.j;
        Intrinsics.checkNotNullExpressionValue(r12, "bind.stepTwoIcon");
        com.yy.weight.extensions.k.r(r12, R.drawable.login_change_bind_step_doing);
        this.c.k.setTextColor(-16777216);
        RecycleImageView r13 = this.c.h;
        Intrinsics.checkNotNullExpressionValue(r13, "bind.stepThreeIcon");
        com.yy.weight.extensions.k.r(r13, R.drawable.login_change_bind_step_not_done);
        TextView r17 = this.c.i;
        int r18 = -6710887;
    L17:
        r17.setTextColor(r18);
        goto L23
    L19:
        if (this.c.d.getChildAt(0) != null) goto L21;
        Context r19 = getContext();
        Intrinsics.checkNotNullExpressionValue(r19, "context");
        final StepOneBasicInfoPage r20 = new StepOneBasicInfoPage(r19, null, this.b, 2, null);
        r20.Jc(new ChangeBindPhoneOthersWindow$selectStep$1(this, r20));
        this.c.d.addView(r20, -1, -1);
    L22:
        RecycleImageView r21 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(r21, "bind.stepOneIcon");
        com.yy.weight.extensions.k.r(r21, R.drawable.login_change_bind_step_doing);
        this.c.g.setTextColor(-16777216);
        RecycleImageView r22 = this.c.j;
        Intrinsics.checkNotNullExpressionValue(r22, "bind.stepTwoIcon");
        com.yy.weight.extensions.k.r(r22, R.drawable.login_change_bind_step_not_done);
        r18 = -6710887;
        this.c.k.setTextColor(-6710887);
        RecycleImageView r24 = this.c.h;
        Intrinsics.checkNotNullExpressionValue(r24, "bind.stepThreeIcon");
        com.yy.weight.extensions.k.r(r24, R.drawable.login_change_bind_step_not_done);
        r17 = this.c.i;
        goto L17
    L21:
        Yc(r2, r4);
        goto L22
    }

    private final void Vc(d0 r5, o0 r6, n0 r7, final Function1<? super ErrCode, Unit> r8) {
        com.yy.appbase.service.o0.d(this, new com.yy.appbase.ui.dialog.m0("", false, false, null));
        z0 r0 = new z0(r5, r6, r7);
        ((w) ServiceManagerProxy.getService(w.class)).dp(r0, new ChangeBindPhoneOthersWindow$summitAll$1(this), new ChangeBindPhoneOthersWindow$summitAll$2(this, r8));
    }

    private final void Yc(int r5, int r6) {
        boolean r1 = false;
        com.yy.base.logger.m.l("ChangeBindPhoneOthersWindow", "swipeAnim from " + r5 + ", to " + r6, new Object[0]);
        if (r5 >= r6) goto L5;
        r1 = true;
    L5:
        float r0 = getMeasuredWidth();
        final View r7 = this.c.d.getChildAt(r5);
        e3 r2 = ViewCompat.e(r7);
        if (r1 == false) goto L8;
        float r3 = -r0;
    L9:
        r2.p(r3).r(new f(r7)).o();
        View r8 = this.c.d.getChildAt(r6);
        if (r1 == true) goto L13;
        r0 = -r0;
    L13:
        r8.setTranslationX(r0);
        Intrinsics.checkNotNullExpressionValue(r8, "toPage");
        com.yy.weight.extensions.k.Y(r8);
        ViewCompat.e(r8).p(0.0f).o();
        return;
    L8:
        r3 = r0;
        goto L9
    }

    private static final void ad(View r1) {
        Intrinsics.checkNotNullExpressionValue(r1, "fromPage");
        com.yy.weight.extensions.k.J(r1);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public boolean isCanPopByBackKey() {
        return false;
    }

    @Override // com.yy.appbase.service.EmptyWindow
    public boolean wc() {
        com.yy.base.logger.m.l("ChangeBindPhoneOthersWindow", "onBackPress, step " + this.h, new Object[0]);
        int r0 = this.h;
        if (r0 == 1) goto L7;
        Uc(r0 - 1);
        return true;
    L7:
        return super.wc();
    }
}
