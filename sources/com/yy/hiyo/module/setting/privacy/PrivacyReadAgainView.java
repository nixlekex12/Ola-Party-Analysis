package com.yy.hiyo.module.setting.privacy;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PrivacyReadAgainView extends YYFrameLayout {

    @NotNull
    private final com.yy.hiyo.main.databinding.a a;

    @Nullable
    private Function0<Unit> b;

    @Nullable
    private Function0<Unit> c;

    @Nullable
    private Function0<Unit> d;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ PrivacyReadAgainView a;

        public a(PrivacyReadAgainView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function0<Unit> r0 = this.a.getOnDismiss();
            if (r0 == null) goto L6;
            r0.invoke();
            return;
        }
    }

    @JvmOverloads
    public PrivacyReadAgainView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.main.databinding.a r7 = com.yy.hiyo.main.databinding.a.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Rea…cyDialogBinding::inflate)");
        this.a = r7;
        com.yy.weight.extensions.k.J(this);
        r7.b.setOnClickListener(new d(this));
        r7.d.setOnClickListener(new e(this));
        r7.f.setOnClickListener(new f(this));
        r7.b().setOnClickListener(new g(this));
        r7.g.setMovementMethod(LinkMovementMethod.getInstance());
        r7.g.setText(getSpanMsg());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.main.databinding.a.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ PrivacyReadAgainView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private static final void Ac(PrivacyReadAgainView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.getParent() != null) goto L5;
        return;
    L5:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r0 = r2.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(r2);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L18;
        throw e;
    L18:
        return;
    }

    private final void Bc(ViewGroup r4) {
        setAlpha(0.0f);
        com.yy.weight.extensions.k.Y(this);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -1);
        r0.addRule(13, -1);
        r4.addView(this, r0);
        ViewCompat.e(this).b(1.0f).o();
    }

    public static /* synthetic */ void gc(PrivacyReadAgainView r0, View r1) {
        uc(r0, r1);
    }

    private final CharSequence getSpanMsg() {
        String r1 = x0.k(R.string.read_and_agree_privacy_policy_again);
        Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.MessageBody.MSG);
        int r0 = r1.length();
        int r3 = 0;
    L3:
        int r5 = -1;
        if (r3 >= r0) goto L12;
        if (r1.charAt(r3) != '{') goto L8;
        boolean r6 = true;
    L9:
        if (r6 == true) goto L13;
        r3 = r3 + 1;
    L13:
        int r2 = r3 - 1;
        int r4 = r1.length();
        int r7 = 0;
    L15:
        if (r7 >= r4) goto L23;
        if (r1.charAt(r7) != '}') goto L19;
        boolean r9 = true;
    L20:
        if (r9 == true) goto L24;
        r7 = r7 + 1;
    L24:
        int r10 = r7 - 1;
        int r8 = r1.length() - 1;
        if (r8 < 0) goto L35;
    L26:
        int r11 = r8 - 1;
        if (r1.charAt(r8) != '{') goto L29;
        boolean r12 = true;
    L30:
        if (r12 == true) goto L36;
        if (r11 < 0) goto L35;
        r8 = r11;
    L36:
        int r13 = r8 - 3;
        int r14 = r1.length() - 1;
        if (r14 < 0) goto L47;
    L38:
        int r15 = r14 - 1;
        if (r1.charAt(r14) != '}') goto L41;
        boolean r16 = true;
    L42:
        if (r16 == true) goto L43;
        if (r15 < 0) goto L47;
        r14 = r15;
        goto L38
    L43:
        r5 = r14;
        goto L47
    L41:
        r16 = false;
    L47:
        String r17 = kotlin.text.h.J(kotlin.text.h.J(r1, "{", "", false, 4, null), "}", "", false, 4, null);
        IChainSpan r18 = ChainSpan.b.c(ChainSpan.h, null, 1, null).append(r17).i(new ChainSpan.ClickSpan(true, -16777216, AnonymousClass1.INSTANCE), r2, r10).i(new ChainSpan.ClickSpan(true, -16777216, AnonymousClass2.INSTANCE), r13, r5 - 3);
        com.yy.weight.span.f r19 = com.yy.weight.span.f.d().c(-6710887).e(12);
        Intrinsics.checkNotNullExpressionValue(r19, "of().color(0xff999999.toInt()).size(12)");
        return r18.i(r19, kotlin.text.h.h0(r17, ContainerUtils.FIELD_DELIMITER, 0, false, 6, null), kotlin.text.h.h0(r17, ContainerUtils.FIELD_DELIMITER, 0, false, 6, null) + 1).l();
    L29:
        r12 = false;
    L35:
        r8 = -1;
        goto L36
    L19:
        r9 = false;
        goto L20
    L23:
        r7 = -1;
        goto L24
    L8:
        r6 = false;
        goto L9
    L12:
        r3 = -1;
        goto L13
    }

    public static /* synthetic */ void hc(PrivacyReadAgainView r0, View r1) {
        pc(r0, r1);
    }

    public static /* synthetic */ void jc(PrivacyReadAgainView r0) {
        Ac(r0);
    }

    public static /* synthetic */ void lc(PrivacyReadAgainView r0, View r1) {
        qc(r0, r1);
    }

    public static /* synthetic */ void mc(PrivacyReadAgainView r0, View r1) {
        wc(r0, r1);
    }

    private static final void pc(PrivacyReadAgainView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.xc();
        Function0<Unit> r2 = r0.c;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    private static final void qc(PrivacyReadAgainView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.xc();
        Function0<Unit> r2 = r0.b;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    private static final void uc(PrivacyReadAgainView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.xc();
        Function0<Unit> r2 = r0.c;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    private static final void wc(PrivacyReadAgainView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.xc();
        Function0<Unit> r2 = r0.c;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    @Nullable
    public final Function0<Unit> getOnCancelClick() {
        return this.c;
    }

    @Nullable
    public final Function0<Unit> getOnDismiss() {
        return this.d;
    }

    @Nullable
    public final Function0<Unit> getOnOkClick() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setOnCancelClick(@Nullable Function0<Unit> r1) {
        this.c = r1;
    }

    public final void setOnDismiss(@Nullable Function0<Unit> r1) {
        this.d = r1;
    }

    public final void setOnOkClick(@Nullable Function0<Unit> r1) {
        this.b = r1;
    }

    public final void show() {
        AbstractWindow r0 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().f();
        if (r0 != null) goto L5;
        return;
    L5:
        ViewGroup r1 = r0.getBaseLayer();
        Intrinsics.checkNotNullExpressionValue(r1, "window.baseLayer");
        Bc(r1);
    }

    public final void xc() {
        ViewCompat.e(this).b(0.0f).r(new h(this)).o();
        u.X(new a(this), 200);
    }
}
