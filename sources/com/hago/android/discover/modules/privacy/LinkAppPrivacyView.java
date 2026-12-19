package com.hago.android.discover.modules.privacy;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.hago.android.discover.databinding.d;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class LinkAppPrivacyView extends FrameLayout {

    @NotNull
    private final d a;

    @JvmOverloads
    public LinkAppPrivacyView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        super(r8, r9);
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r1 = LayoutInflater.from(r10);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        d r11 = d.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(this, Dis…vacyTipsBinding::inflate)");
        this.a = r11;
        r11.d.setOnClickListener(new a(this));
        r11.b.setOnClickListener(new b(this));
        ConstraintLayout r2 = r11.c;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.content");
        k.A(r2, 0.0f, 0.0f, 0.0f, 7, null);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r12 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r11 = d.c(r12, this, true);
        goto L7
    }

    public static /* synthetic */ void a(LinkAppPrivacyView r0, View r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void b(LinkAppPrivacyView r0, View r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void c(LinkAppPrivacyView r0) {
        g(r0);
    }

    private static final void d(LinkAppPrivacyView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f();
        r0.h();
    }

    private static final void e(LinkAppPrivacyView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f();
    }

    private static final void g(LinkAppPrivacyView r2) {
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
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L18;
        throw e;
    L18:
        return;
    }

    private final void h() {
        ((com.yy.appbase.service.privacy.a) ServiceManagerProxy.getService(com.yy.appbase.service.privacy.a.class)).hH();
    }

    public final void f() {
        ViewCompat.e(this).b(0.0f).r(new c(this)).o();
    }
}
