package com.yy.hiyo.linkmic.business.linker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.mvp.base.x;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public final class LinkerVideoView extends YYLinearLayout implements com.yy.hiyo.mvp.base.g {

    @NotNull
    private final com.yy.hiyo.linkmic.databinding.l a;
    private YYPlaceHolderView b;

    @JvmOverloads
    public LinkerVideoView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public LinkerVideoView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        LayoutInflater r6 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.linkmic.databinding.l r7 = com.yy.hiyo.linkmic.databinding.l.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(context, …nkerViewBinding::inflate)");
        this.a = r7;
        setOrientation(0);
        View r8 = findViewById(R.id.optionsHolder);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.optionsHolder)");
        this.b = (YYPlaceHolderView) r8;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r9 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = com.yy.hiyo.linkmic.databinding.l.b(r9, this);
        goto L7
    }

    public /* synthetic */ LinkerVideoView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void A(a r0, LinkerVideoView r1, Boolean r2) {
        J(r0, r1, r2);
    }

    public static /* synthetic */ void B(a r0, a r1, UserInfoKS r2, View r3) {
        L(r0, r1, r2, r3);
    }

    public static /* synthetic */ void C(LinkerVideoView r0, x r1, Boolean r2) {
        M(r0, r1, r2);
    }

    public static /* synthetic */ void D(LinkerVideoView r0, a r1, a r2, UserInfoKS r3) {
        K(r0, r1, r2, r3);
    }

    private final void E(x r4) {
        com.yy.base.logger.m.l("FTLinkMic.Linker.LinkerVideoView", "onDestroy", new Object[0]);
        if (getParent() != null) goto L5;
    L13:
        r4.E0(Lifecycle.Event.ON_DESTROY);
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r0 = getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(this);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }

    private static final void F(a r6, LinkerVideoView r7, View r8) {
        Intrinsics.checkNotNullParameter(r6, "$this_with");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        UserInfoKS r9 = r6.Y2().f();
        boolean r1 = false;
        if (r9 != null) goto L5;
    L7:
        if (r1 == false) goto L9;
        YYPlaceHolderView r10 = r7.a.g;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.optionsHolder");
        r6.n5(true, r10);
        return;
    L9:
        r6.S();
        return;
    L5:
        if (r9.uid != com.yy.appbase.account.b.n()) goto L7;
        r1 = true;
        goto L7
    }

    private static final void H(LinkerVideoView r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        boolean r3 = com.yy.appbase.extension.a.a(r2);
        RecycleImageView r4 = r1.a.h;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.optionsIcon");
        if (r3 == false) goto L5;
        com.yy.weight.extensions.k.Y(r4);
        return;
    L5:
        com.yy.weight.extensions.k.E(r4);
    }

    private static final void J(a r1, LinkerVideoView r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "$this_with");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.appbase.extension.a.a(r3) == false) goto L13;
        UserInfoKS r4 = r1.Y2().f();
        if (r4 == null) goto L7;
        String r5 = r4.nick;
    L9:
        if (TextUtils.isEmpty(r5) == true) goto L11;
        r2.a.d.setText(r5);
    L12:
        r2.a.d.setTextColor(x0.b(R.color.black));
        YYLinearLayout r6 = r2.a.c;
        int r7 = R.drawable.bg_white_80_round_13;
    L14:
        r6.setBackgroundResource(r7);
        return;
    L11:
        r2.a.d.setText(R.string.string_following);
        goto L12
    L7:
        r5 = null;
        goto L9
    L13:
        r2.a.d.setText(R.string.string_follow);
        r2.a.d.setTextColor(x0.b(R.color.white));
        r6 = r2.a.c;
        r7 = R.drawable.link_mic_follow_bg;
        goto L14
    }

    private static final void K(LinkerVideoView r6, final a r7, final a r8, final UserInfoKS r9) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$this_with");
        Intrinsics.checkNotNullParameter(r8, "$presenter");
        if (r9 != null) goto L5;
    L10:
        YYLinearLayout r10 = r6.a.c;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.followLayout");
        com.yy.weight.extensions.k.E(r10);
        return;
    L5:
        if (r9.uid <= 0) goto L10;
        if (com.yy.appbase.account.b.n() == r9.uid) goto L10;
        CircleImageView r1 = r6.a.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.avatarIcon");
        com.yy.weight.extensions.k.s(r1, r9.avatar + x1.r());
        YYLinearLayout r2 = r6.a.c;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.followLayout");
        com.yy.weight.extensions.k.Y(r2);
        r6.a.c.setOnClickListener(new o(r7, r8, r9));
    }

    private static final void L(a r0, a r1, UserInfoKS r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "$this_with");
        Intrinsics.checkNotNullParameter(r1, "$presenter");
        if (com.yy.appbase.extension.a.a(r0.A3().f()) == false) goto L5;
        r1.S();
        return;
    L5:
        r0.x0(r2.uid);
    }

    private static final void M(LinkerVideoView r1, x r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$innerOwner");
        if (com.yy.appbase.extension.a.a(r3) == false) goto L6;
        r1.E(r2);
        return;
    }

    private static final void N(LinkerVideoView r1, x r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$innerOwner");
        if (com.yy.appbase.extension.a.a(r3) == true) goto L6;
        r1.E(r2);
        return;
    }

    private static final void O(a r0, LinkerVideoView r1, a r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "$this_with");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$presenter");
        YYPlaceHolderView r4 = r1.a.g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.optionsHolder");
        r0.n5(true, r4);
        com.yy.hiyo.linkmic.report.a.a.f(r2.i0());
    }

    public static /* synthetic */ void r(a r0, LinkerVideoView r1, View r2) {
        F(r0, r1, r2);
    }

    public static /* synthetic */ void s(a r0, LinkerVideoView r1, a r2, View r3) {
        O(r0, r1, r2, r3);
    }

    public static /* synthetic */ void u(LinkerVideoView r0, Boolean r1) {
        H(r0, r1);
    }

    public static /* synthetic */ void z(LinkerVideoView r0, x r1, Boolean r2) {
        N(r0, r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setPresenter(@NotNull final a r4) {
        Intrinsics.checkNotNullParameter(r4, "presenter");
        final x r0 = new x("FTLinkMic.Linker.LinkerVideoView");
        r0.E0(Lifecycle.Event.ON_RESUME);
        this.a.f.setOnClickListener(new h(r4, this));
        r4.d9().j(r0, new i(this));
        r4.A3().j(r0, new j(r4, this));
        r4.Y2().j(r0, new k(this, r4, r4));
        r4.t2().j(r0, new l(this, r0));
        r4.W().j(r0, new m(this, r0));
        this.a.h.setOnClickListener(new n(r4, this, r4));
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((a) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }
}
