package com.yy.hiyo.login.changebind;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.weight.image.RoundImageView;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class PlatformPanelView extends FrameLayout {

    @NotNull
    private final com.yy.hiyo.login.databinding.p a;

    @Nullable
    private com.yy.hiyo.login.databinding.o b;

    @JvmOverloads
    public PlatformPanelView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.login.databinding.p r7 = com.yy.hiyo.login.databinding.p.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Log…ormPanelBinding::inflate)");
        this.a = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.login.databinding.p.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ PlatformPanelView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void a(View r0) {
        i(r0);
    }

    public static /* synthetic */ void b(PlatformPanelView r0, com.yy.hiyo.login.databinding.o r1, Function1 r2, ChangedBindAccount.PayPlatform r3, View r4) {
        j(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void c(PlatformPanelView r0) {
        f(r0);
    }

    public static /* synthetic */ void d(PlatformPanelView r0, View r1) {
        h(r0, r1);
    }

    private final void e() {
        ViewCompat.e(this).b(0.0f).r(new c0(this)).o();
    }

    private static final void f(PlatformPanelView r2) {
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

    private static final void h(PlatformPanelView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.e();
    }

    private static final void i(View r0) {
    }

    private static final void j(PlatformPanelView r1, com.yy.hiyo.login.databinding.o r2, Function1 r3, ChangedBindAccount.PayPlatform r4, View r5) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$itemView");
        Intrinsics.checkNotNullParameter(r3, "$onSelect");
        Intrinsics.checkNotNullParameter(r4, "$platform");
        if (Intrinsics.c(r1.b, r2) == false) goto L5;
        return;
    L5:
        com.yy.hiyo.login.databinding.o r6 = r1.b;
        if (r6 == null) goto L10;
        RecycleImageView r7 = r6.d;
        if (r7 == null) goto L10;
        com.yy.weight.extensions.k.r(r7, R.drawable.checkbox_off);
    L10:
        r1.b = r2;
        RecycleImageView r8 = r2.d;
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.selectIcon");
        com.yy.weight.extensions.k.r(r8, R.drawable.button_selected);
        r3.invoke(r4);
        r1.e();
    }

    public final void g(@Nullable ChangedBindAccount.PayPlatform r10, @NotNull final Function1<? super ChangedBindAccount.PayPlatform, Unit> r11) {
        Intrinsics.checkNotNullParameter(r11, "onSelect");
        setOnClickListener(new z(this));
        this.a.b.setOnClickListener(new a0());
        Iterator<T> r0 = ((w) ServiceManagerProxy.getService(w.class)).M().getBoss().getPayPlatforms().iterator();
    L4:
        if (r0.hasNext() == false) goto L20;
        final ChangedBindAccount.PayPlatform r1 = (ChangedBindAccount.PayPlatform) r0.next();
        final com.yy.hiyo.login.databinding.o r2 = com.yy.hiyo.login.databinding.o.c(LayoutInflater.from(getContext()), this.a.b, true);
        Intrinsics.checkNotNullExpressionValue(r2, "inflate(\n               …   true\n                )");
        String r3 = r1.getType();
        if (Intrinsics.c(r3, ChangedBindAccount.PayPlatform.GOOGLE_PAY) == false) goto L10;
        r2.c.setText(R.string.login_change_bind_google_pay);
        RoundImageView r4 = r2.b;
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.icon");
        int r5 = R.drawable.login_order_platform_google_pay;
    L8:
        com.yy.weight.extensions.k.r(r4, r5);
        r2.b().setOnClickListener(new b0(this, r2, r11, r1));
        if (r10 == null) goto L16;
        String r6 = r10.getType();
    L18:
        if (Intrinsics.c(r6, r1.getType()) == false) goto L4;
        this.b = r2;
        RecycleImageView r7 = r2.d;
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.selectIcon");
        com.yy.weight.extensions.k.r(r7, R.drawable.button_selected);
        goto L4
    L16:
        r6 = null;
        goto L18
    L10:
        if (Intrinsics.c(r3, ChangedBindAccount.PayPlatform.APP_NATIVE) == false) goto L12;
        r2.c.setText(com.yy.base.utils.x0.l(R.string.login_change_bind_native_pay, new Object[]{com.yy.base.utils.x0.k(R.string.hago_app_name)}));
        r4 = r2.b;
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.icon");
        r5 = R.mipmap.ic_launcher;
        goto L8
    L12:
        r2.c.setText(R.string.login_change_bind_others_pay);
        r4 = r2.b;
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.icon");
        r5 = R.drawable.login_order_platform_others;
        goto L8
    L20:
        ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().f().getBaseLayer().addView(this);
        setAlpha(0.0f);
        ViewCompat.e(this).b(1.0f).o();
    }
}
