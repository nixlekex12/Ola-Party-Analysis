package com.yy.hiyo.login.changebind;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.login.security.route.BaseLoginWindow;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ChangeBindMainWindow extends BaseLoginWindow {

    @NotNull
    private final com.yy.hiyo.login.databinding.e b;

    public ChangeBindMainWindow() {
        super("LoginChangeBindMain", null, null, null, 14, null);
        ViewGroup r1 = getBaseLayer();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        boolean r3 = false;
        LayoutInflater r5 = LayoutInflater.from(r2);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L9
        if (r1 == null) goto L6;
        boolean r6 = true;
    L7:
        com.yy.hiyo.login.databinding.e r0 = com.yy.hiyo.login.databinding.e.c(r5, r1, r6);     // Catch: Exception -> L9
    L14:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(baseLayer…BindMainBinding::inflate)");
        this.b = r0;
        YYTextView r4 = r0.c;
        Intrinsics.checkNotNullExpressionValue(r4, "bind.phoneBtn");
        com.yy.weight.extensions.k.O(r4, 0.0f, 1, null);
        r0.c.setOnClickListener(new c());
        YYTextView r7 = r0.b;
        Intrinsics.checkNotNullExpressionValue(r7, "bind.othersBtn");
        com.yy.weight.extensions.k.O(r7, 0.0f, 1, null);
        r0.b.setOnClickListener(new d());
        YYTextView r8 = r0.d;
        Intrinsics.checkNotNullExpressionValue(r8, "bind.searchBtn");
        com.yy.weight.extensions.k.O(r8, 0.0f, 1, null);
        r0.d.getPaint().setUnderlineText(true);
        r0.d.setOnClickListener(new e());
        t.b(t.a, "account_change_exposure", null, 2, null);
        return;
    L6:
        r6 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r9 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        if (r1 == null) goto L13;
        r3 = true;
    L13:
        r0 = com.yy.hiyo.login.databinding.e.c(r9, r1, r3);
        goto L14
    }

    public static /* synthetic */ void Cc(View r0) {
        Kc(r0);
    }

    public static /* synthetic */ void Ec(View r0) {
        Jc(r0);
    }

    public static /* synthetic */ void Fc(View r0) {
        Ic(r0);
    }

    private static final void Ic(View r3) {
        ((x) ServiceManagerProxy.getService(x.class)).Gi();
        t.b(t.a, "phonechange_click", null, 2, null);
    }

    private static final void Jc(View r3) {
        ((x) ServiceManagerProxy.getService(x.class)).uM();
        t.b(t.a, "thirdplatform_click", null, 2, null);
    }

    private static final void Kc(View r3) {
        ((x) ServiceManagerProxy.getService(x.class)).b0();
        t.b(t.a, "progress_query_click", null, 2, null);
    }
}
