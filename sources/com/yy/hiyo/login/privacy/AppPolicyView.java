package com.yy.hiyo.login.privacy;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import com.huawei.hms.framework.common.ContainerUtils;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.framework.extension.c;
import com.yy.hiyo.login.databinding.v;
import com.yy.weight.extensions.k;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import com.yy.weight.span.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class AppPolicyView extends YYFrameLayout {
    private final boolean a;
    private final boolean b;

    @NotNull
    private final v c;
    private final int d;

    @Nullable
    private Function0<Unit> f;

    @Nullable
    private Function0<Unit> g;

    @Nullable
    private Function0<Unit> h;

    @Nullable
    private Function0<Unit> i;

    @Nullable
    private Function0<Unit> j;

    @Nullable
    private Function0<Unit> k;

    public AppPolicyView(@NotNull Context r3, boolean r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.a = r4;
        this.b = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        v r8 = v.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…ppPolicyBinding::inflate)");
        this.c = r8;
        this.d = x0.b(R.color.color_333333);
        jc();
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = v.b(r9, this);
        goto L7
    }

    public static final /* synthetic */ v gc(AppPolicyView r0) {
        return r0.c;
    }

    private final void hc() {
        this.c.g.setText(x0.k(R.string.short_tips_privacy_upgrade_title));
        String r2 = x0.k(R.string.tips_policy_dialog_notice_update);
        Intrinsics.checkNotNullExpressionValue(r2, "upgradeHint");
        int r1 = r2.length();
        int r4 = 0;
    L3:
        int r5 = -1;
        if (r4 >= r1) goto L12;
        if (r2.charAt(r4) != '{') goto L8;
        boolean r7 = true;
    L9:
        if (r7 == true) goto L13;
        r4 = r4 + 1;
    L13:
        int r3 = r4 - 1;
        int r6 = r2.length();
        int r8 = 0;
    L14:
        if (r8 >= r6) goto L22;
        if (r2.charAt(r8) != '}') goto L18;
        boolean r9 = true;
    L19:
        if (r9 == true) goto L20;
        r8 = r8 + 1;
        goto L14
    L20:
        r5 = r8;
        goto L22
    L18:
        r9 = false;
    L22:
        int r10 = r5 - 1;
        this.c.d.setMovementMethod(LinkMovementMethod.getInstance());
        YYTextView r11 = this.c.d;
        IChainSpan r12 = ChainSpan.b.c(ChainSpan.h, null, 1, null).append(h.J(h.J(r2, "{", "", false, 4, null), "}", "", false, 4, null));
        TextAppearanceSpan r13 = f.d().e(14).c(-34816).b();
        Intrinsics.checkNotNullExpressionValue(r13, "of().size(14).color(0xffFF7800.toInt()).build()");
        r11.setText(r12.i(r13, r3, r10).i(ChainSpan.ClickSpan.d.b(new AppPolicyView$setPolicyUpgradeText$1(this)), r3, r10).l());
        return;
    L8:
        r7 = false;
        goto L9
    L12:
        r4 = -1;
        goto L13
    }

    private final void jc() {
        setBackgroundColor(x0.b(R.color.color_black_4D));
        YYTextView r0 = this.c.c;
        if (this.a == false) goto L5;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        lc();
        this.c.getRoot().setOnClickListener(null);
        k.k(this.c.b, 0, new AppPolicyView$setupView$1(this), 1, null);
        k.k(this.c.c, 0, new AppPolicyView$setupView$2(this), 1, null);
        if (this.b == false) goto L10;
        hc();
        return;
    L10:
        return;
    L5:
        r1 = 8;
        goto L6
    }

    private final void lc() {
        this.c.f.setHighlightColor(x0.b(R.color.transparent));
        this.c.f.setMovementMethod(LinkMovementMethod.getInstance());
        String r0 = x0.k(R.string.short_tips_terms_of_service);
        String r1 = x0.k(R.string.short_tips_privacy_policy);
        String r2 = x0.k(R.string.short_tips_platform_rule);
        IChainSpan r3 = ChainSpan.b.c(ChainSpan.h, null, 1, null).e();
        TextAppearanceSpan r6 = f.d().e(14).c(this.d).a(true).b();
        Intrinsics.checkNotNullExpressionValue(r6, "of().size(14).color(colo…33333).bold(true).build()");
        IChainSpan r4 = r3.w(r0, new Object[]{r6}).u(true, this.d, new AppPolicyView$updateNotice$1(this)).g().d().append(ContainerUtils.FIELD_DELIMITER).d().e();
        TextAppearanceSpan r7 = f.d().e(14).c(this.d).a(true).b();
        Intrinsics.checkNotNullExpressionValue(r7, "of().size(14).color(colo…33333).bold(true).build()");
        IChainSpan r5 = r4.w(r1, new Object[]{r7}).u(true, this.d, new AppPolicyView$updateNotice$2(this)).g().d().append(ContainerUtils.FIELD_DELIMITER).d().e();
        TextAppearanceSpan r8 = f.d().e(14).c(this.d).a(true).b();
        Intrinsics.checkNotNullExpressionValue(r8, "of().size(14).color(colo…33333).bold(true).build()");
        r5.w(r2, new Object[]{r8}).u(true, this.d, new AppPolicyView$updateNotice$3(this)).g().a(new AppPolicyView$updateNotice$4(this)).build();
    }

    @Nullable
    public final Function0<Unit> getOnAgreeClicked() {
        return this.i;
    }

    @Nullable
    public final Function0<Unit> getOnDisagreeClicked() {
        return this.j;
    }

    @Nullable
    public final Function0<Unit> getOnPlatformRuleClicked() {
        return this.h;
    }

    @Nullable
    public final Function0<Unit> getOnPrivacyPolicyClicked() {
        return this.g;
    }

    @Nullable
    public final Function0<Unit> getOnPrivacyShowMoreClick() {
        return this.k;
    }

    @Nullable
    public final Function0<Unit> getOnTermsOfServiceClicked() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setOnAgreeClicked(@Nullable Function0<Unit> r1) {
        this.i = r1;
    }

    public final void setOnDisagreeClicked(@Nullable Function0<Unit> r1) {
        this.j = r1;
    }

    public final void setOnPlatformRuleClicked(@Nullable Function0<Unit> r1) {
        this.h = r1;
    }

    public final void setOnPrivacyPolicyClicked(@Nullable Function0<Unit> r1) {
        this.g = r1;
    }

    public final void setOnPrivacyShowMoreClick(@Nullable Function0<Unit> r1) {
        this.k = r1;
    }

    public final void setOnTermsOfServiceClicked(@Nullable Function0<Unit> r1) {
        this.f = r1;
    }
}
