package com.yy.hiyo.login.changebind;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.span.ChainSpan;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class StepTwoOrderInfoPage extends YYFrameLayout {

    @NotNull
    private final com.yy.hiyo.login.databinding.m a;

    @NotNull
    private y b;

    @NotNull
    private y c;
    private boolean d;

    @NotNull
    private Function0<Unit> f;

    @SourceDebugExtension
    public static final class a implements TextWatcher {
        final /* synthetic */ Ref$ObjectRef a;
        final /* synthetic */ Function1 b;

        public a(Ref$ObjectRef r1, Function1 r2) {
            this.a = r1;
            this.b = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v1, types: [T, com.yy.hiyo.login.changebind.y] */
        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r13) {
            Ref$ObjectRef r0 = this.a;
            r0.element = y.b((y) r0.element, null, String.valueOf(r13), null, null, null, null, null, 125, null);
            this.b.invoke(this.a.element);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }
    }

    @JvmOverloads
    public StepTwoOrderInfoPage(@NotNull Context r26, @Nullable AttributeSet r27) {
        Intrinsics.checkNotNullParameter(r26, "context");
        super(r26, r27);
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        LayoutInflater r0 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r0, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.login.databinding.m r1 = com.yy.hiyo.login.databinding.m.c(r0, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r1, "bindingInflate(this, Log…sStepTwoBinding::inflate)");
        this.a = r1;
        this.b = new y(new ChangedBindAccount.PayPlatform(null, 1, null), "", "", "", null, null, null, 112, null);
        this.c = new y(new ChangedBindAccount.PayPlatform(null, 1, null), "", "", "", null, null, null, 112, null);
        this.f = StepTwoOrderInfoPage$onNext$1.INSTANCE;
        r1.c.setSelected(false);
        r1.b.setOnClickListener(new p0(this));
        gd(false);
        r1.g.setMovementMethod(LinkMovementMethod.getInstance());
        r1.g.setOnClickListener(new q0(this));
        YYTextView r2 = r1.c;
        Intrinsics.checkNotNullExpressionValue(r2, "bind.nextBtn");
        com.yy.weight.extensions.k.O(r2, 0.0f, 1, null);
        r1.c.setOnClickListener(new r0(this));
        com.yy.hiyo.login.databinding.n r4 = r1.d;
        Intrinsics.checkNotNullExpressionValue(r4, "bind.orderA");
        Oc(r4, this.b, new AnonymousClass4(this));
        com.yy.hiyo.login.databinding.n r5 = r1.f;
        Intrinsics.checkNotNullExpressionValue(r5, "bind.orderB");
        Oc(r5, this.c, new AnonymousClass5(this));
        i.d(kotlin.collections.r.p(new AppCompatEditText[]{r1.d.l.b, r1.f.l.b}), new AnonymousClass6(this));
        t.b(t.a, "submit_receipt_exposure", null, 2, null);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r6 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");
        r1 = com.yy.hiyo.login.databinding.m.c(r6, this, true);
        goto L7
    }

    public /* synthetic */ StepTwoOrderInfoPage(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private static final void Ac(StepTwoOrderInfoPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Nc();
    }

    private static final void Bc(StepTwoOrderInfoPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.gd(!r0.d);
        r0.Kc();
    }

    private static final void Cc(StepTwoOrderInfoPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r0.d == false) goto L10;
        if (r0.dd(r0.b) == false) goto L10;
        if (r0.dd(r0.c) == false) goto L10;
        r0.f.invoke();
        return;
    L10:
        if (r0.d == false) goto L12;
    L16:
        int r2 = R.string.login_bind_info_not_input;
    L17:
        ToastUtils.j(r2);
        return;
    L12:
        if (r0.dd(r0.b) == false) goto L16;
        if (r0.dd(r0.c) == false) goto L16;
        r2 = R.string.login_bind_info_not_checkek_privacy;
        goto L17
    }

    public static final /* synthetic */ void Ec(StepTwoOrderInfoPage r0) {
        r0.Kc();
    }

    public static final /* synthetic */ void Fc(com.yy.hiyo.login.databinding.n r0, boolean r1) {
        cd(r0, r1);
    }

    public static final /* synthetic */ void Ic(StepTwoOrderInfoPage r0, y r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void Jc(StepTwoOrderInfoPage r0, y r1) {
        r0.c = r1;
    }

    private final void Kc() {
        YYTextView r0 = this.a.c;
        if (this.d == true) goto L5;
    L9:
        boolean r1 = false;
    L10:
        r0.setSelected(r1);
        return;
    L5:
        if (dd(this.b) == false) goto L9;
        if (dd(this.c) == false) goto L9;
        r1 = true;
        goto L10
    }

    private final void Nc() {
        this.a.d.l.b.clearFocus();
        this.a.f.l.b.clearFocus();
        Context r0 = getContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.app.Activity");
        com.yy.base.utils.a0.a((Activity) r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Oc(final com.yy.hiyo.login.databinding.n r3, y r4, final Function1<? super y, Unit> r5) {
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        r0.element = r4;
        r3.l.d.setText(R.string.login_change_bind_order_title);
        r3.l.b.setHint(R.string.login_change_bind_order_hint);
        r3.l.b.setInputType(1);
        AppCompatEditText r6 = r3.l.b;
        Intrinsics.checkNotNullExpressionValue(r6, "orderBinding.orderLayout.input");
        i.e(r6);
        AppCompatEditText r7 = r3.l.b;
        Intrinsics.checkNotNullExpressionValue(r7, "orderBinding.orderLayout.input");
        r7.addTextChangedListener(new a(r0, r5));
        r3.b.setOnClickListener(new s0(r0));
        r3.f.setOnClickListener(new t0(r3));
        r3.d.setOnClickListener(new u0(r3, r0, r5));
        r3.h.setOnClickListener(new v0(r3));
        r3.g.setOnClickListener(new w0(r3, r0, r5));
        r3.o.setOnClickListener(new x0(r3));
        r3.n.setOnClickListener(new y0(this, r0, r5, r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void Sc(StepTwoOrderInfoPage r2, final Ref$ObjectRef r3, final Function1 r4, final com.yy.hiyo.login.databinding.n r5, View r6) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$order");
        Intrinsics.checkNotNullParameter(r4, "$update");
        Intrinsics.checkNotNullParameter(r5, "$orderBinding");
        Context r7 = r2.getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        new PlatformPanelView(r7, null, 2, null).g(((y) r3.element).f(), new StepTwoOrderInfoPage$initOrder$8$1(r3, r4, r5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void Tc(Ref$ObjectRef r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$order");
        ((x) ServiceManagerProxy.getService(x.class)).b7(((y) r0.element).f());
    }

    private static final void Uc(com.yy.hiyo.login.databinding.n r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$orderBinding");
        RoundImageView r3 = r1.d;
        Intrinsics.checkNotNullExpressionValue(r3, "orderBinding.imageA");
        com.yy.weight.extensions.k.E(r3);
        RecycleImageView r4 = r1.f;
        Intrinsics.checkNotNullExpressionValue(r4, "orderBinding.imageADelete");
        com.yy.weight.extensions.k.E(r4);
        cd(r1, true);
    }

    private static final void Vc(final com.yy.hiyo.login.databinding.n r1, final Ref$ObjectRef r2, final Function1 r3, View r4) {
        Intrinsics.checkNotNullParameter(r1, "$orderBinding");
        Intrinsics.checkNotNullParameter(r2, "$order");
        Intrinsics.checkNotNullParameter(r3, "$update");
        ((x) ServiceManagerProxy.getService(x.class)).pk(new StepTwoOrderInfoPage$initOrder$4$1(r1, r2, r3));
    }

    private static final void Yc(com.yy.hiyo.login.databinding.n r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$orderBinding");
        RoundImageView r3 = r1.g;
        Intrinsics.checkNotNullExpressionValue(r3, "orderBinding.imageB");
        com.yy.weight.extensions.k.E(r3);
        RecycleImageView r4 = r1.h;
        Intrinsics.checkNotNullExpressionValue(r4, "orderBinding.imageBDelete");
        com.yy.weight.extensions.k.E(r4);
        cd(r1, true);
    }

    private static final void ad(final com.yy.hiyo.login.databinding.n r1, final Ref$ObjectRef r2, final Function1 r3, View r4) {
        Intrinsics.checkNotNullParameter(r1, "$orderBinding");
        Intrinsics.checkNotNullParameter(r2, "$order");
        Intrinsics.checkNotNullParameter(r3, "$update");
        ((x) ServiceManagerProxy.getService(x.class)).pk(new StepTwoOrderInfoPage$initOrder$6$1(r1, r2, r3));
    }

    private static final void bd(com.yy.hiyo.login.databinding.n r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$orderBinding");
        RoundImageView r3 = r1.d;
        Intrinsics.checkNotNullExpressionValue(r3, "orderBinding.imageA");
        if (r3.getVisibility() != 0) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == true) goto L8;
        RoundImageView r5 = r1.d;
    L9:
        r5.performClick();
        return;
    L8:
        r5 = r1.g;
        goto L9
    L5:
        r4 = false;
        goto L6
    }

    private static final void cd(com.yy.hiyo.login.databinding.n r2, boolean r3) {
        if (r3 == false) goto L5;
        RoundImageView r4 = r2.o;
        Intrinsics.checkNotNullExpressionValue(r4, "orderBinding.uploadImage");
        com.yy.weight.extensions.k.Y(r4);
        AppCompatTextView r5 = r2.p;
        Intrinsics.checkNotNullExpressionValue(r5, "orderBinding.uploadText");
        com.yy.weight.extensions.k.Y(r5);
        return;
    L5:
        RoundImageView r6 = r2.o;
        Intrinsics.checkNotNullExpressionValue(r6, "orderBinding.uploadImage");
        com.yy.weight.extensions.k.E(r6);
        AppCompatTextView r7 = r2.p;
        Intrinsics.checkNotNullExpressionValue(r7, "orderBinding.uploadText");
        com.yy.weight.extensions.k.E(r7);
    }

    private final boolean dd(y r4) {
        if (r4.e().length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
    L20:
        return false;
    L8:
        if (r4.f().isValid() == false) goto L20;
        if (r4.c().length() <= 0) goto L12;
        boolean r1 = true;
    L13:
        if (r1 == false) goto L15;
        return true;
    L15:
        if (r4.d().length() <= 0) goto L17;
        boolean r5 = true;
    L18:
        if (r5 == false) goto L20;
        return true;
    L17:
        r5 = false;
        goto L18
    L12:
        r1 = false;
        goto L13
    L5:
        r0 = false;
        goto L6
    }

    public static /* synthetic */ void gc(com.yy.hiyo.login.databinding.n r0, View r1) {
        bd(r0, r1);
    }

    private final void gd(boolean r21) {
        this.d = r21;
        String r2 = com.yy.base.utils.x0.k(R.string.login_change_bind_view_privacy);
        Intrinsics.checkNotNullExpressionValue(r2, "text");
        int r9 = kotlin.text.h.h0(r2, "{", 0, false, 6, null);
        int r11 = kotlin.text.h.h0(r2, "}", 0, false, 6, null) - 1;
        com.yy.base.logger.m.l("ChangeBindPhoneOthersWindow", "startAt " + r9 + ", endAt " + r11, new Object[0]);
        TextView r12 = this.a.g;
        ChainSpan.b r3 = ChainSpan.h;
        ChainSpan r5 = ChainSpan.b.c(r3, null, 1, null);
        if (r21 == false) goto L5;
        int r1 = R.drawable.checkbox_on;
    L6:
        float r6 = 13;
        r12.setText(r5.q(r1, com.yy.weight.span.d.a(com.yy.base.utils.w0.d(r6), com.yy.base.utils.w0.d(r6)), com.yy.weight.span.c.f().h(com.yy.base.utils.w0.d(2))).append(ChainSpan.b.c(r3, null, 1, null).append(kotlin.text.h.J(kotlin.text.h.J(r2, "{", "", false, 4, null), "}", "", false, 4, null)).t(com.yy.weight.span.f.d().c(-23808).e(com.yy.base.utils.w0.n(12)), r9, r11, 33).t(new ChainSpan.ClickSpan(true, -23808, StepTwoOrderInfoPage$isPrivacyChecked$1.INSTANCE), r9, r11, 33).l()).l());
        return;
    L5:
        r1 = R.drawable.checkbox_off;
        goto L6
    }

    public static /* synthetic */ void hc(Ref$ObjectRef r0, View r1) {
        Tc(r0, r1);
    }

    public static /* synthetic */ void jc(com.yy.hiyo.login.databinding.n r0, View r1) {
        Yc(r0, r1);
    }

    public static /* synthetic */ void lc(com.yy.hiyo.login.databinding.n r0, View r1) {
        Uc(r0, r1);
    }

    public static /* synthetic */ void mc(StepTwoOrderInfoPage r0, Ref$ObjectRef r1, Function1 r2, com.yy.hiyo.login.databinding.n r3, View r4) {
        Sc(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void pc(com.yy.hiyo.login.databinding.n r0, Ref$ObjectRef r1, Function1 r2, View r3) {
        Vc(r0, r1, r2, r3);
    }

    public static /* synthetic */ void qc(com.yy.hiyo.login.databinding.n r0, Ref$ObjectRef r1, Function1 r2, View r3) {
        ad(r0, r1, r2, r3);
    }

    public static /* synthetic */ void uc(StepTwoOrderInfoPage r0, View r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void wc(StepTwoOrderInfoPage r0, View r1) {
        Bc(r0, r1);
    }

    public static /* synthetic */ void xc(StepTwoOrderInfoPage r0, View r1) {
        Ac(r0, r1);
    }

    @NotNull
    public final o0 Mc() {
        return new o0(kotlin.collections.r.p(new y[]{this.b, this.c}));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@NotNull MotionEvent r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        if (r5.getAction() != 0) goto L11;
        View r0 = getFocusedChild();
        if ((r0 instanceof EditText) == false) goto L9;
        Rect r1 = new Rect();
        EditText r2 = (EditText) r0;
        r2.getGlobalVisibleRect(r1);
        if (r1.contains((int) r5.getRawX(), (int) r5.getRawY()) == true) goto L11;
        r2.clearFocus();
    L9:
        Nc();
    L11:
        return super.dispatchTouchEvent(r5);
    }

    public final void ed(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }
}
