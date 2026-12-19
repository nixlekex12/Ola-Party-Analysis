package com.joyy.hiyo.setting.security.password.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.joyy.hiyo.setting.security.password.ui.setpassword.BasePasswordWindow;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class FindPasswordWindow extends BasePasswordWindow {
    public FindPasswordWindow() {
        super("FindPassword", null, null, null, 14, null);
        ViewGroup r1 = getBaseLayer();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        boolean r3 = true;
        LayoutInflater r5 = LayoutInflater.from(r2);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L9
        if (r1 == null) goto L6;
        boolean r6 = true;
    L7:
        com.joyy.hido.setting.databinding.g r0 = com.joyy.hido.setting.databinding.g.c(r5, r1, r6);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(baseLayer…yFindPwdBinding::inflate)");
        r0.b.setOnClickListener(new a(this));
        return;
    L6:
        r6 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r4 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");
        if (r1 != null) goto L14;
        r3 = false;
    L14:
        r0 = com.joyy.hido.setting.databinding.g.c(r4, r1, r3);
        goto L15
    }

    public static /* synthetic */ void Cc(FindPasswordWindow r0, View r1) {
        Ec(r0, r1);
    }

    private static final void Ec(FindPasswordWindow r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.getEnv().k2().r(new FindPasswordVerifyQuestionWindow(), true);
    }
}
