package com.yy.hiyo.login.changebind;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.login.security.route.BaseLoginWindow;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class ChangeBindSuccessWindow extends BaseLoginWindow {

    @NotNull
    private final String b;

    @NotNull
    private final com.yy.hiyo.login.databinding.s c;

    public ChangeBindSuccessWindow(@NotNull String r11) {
        Intrinsics.checkNotNullParameter(r11, "serviceCode");
        super("LOGIN_CHANGE_BIND_SUCCESS", null, null, null, 14, null);
        this.b = r11;
        ViewGroup r12 = getBaseLayer();
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        LayoutInflater r4 = LayoutInflater.from(r1);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");     // Catch: Exception -> L9
        if (r12 == null) goto L6;
        boolean r5 = true;
    L7:
        com.yy.hiyo.login.databinding.s r13 = com.yy.hiyo.login.databinding.s.c(r4, r12, r5);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r13, "bindingInflate(baseLayer…dSuccessBinding::inflate)");
        this.c = r13;
        r13.j.setText(com.yy.base.utils.x0.l(R.string.title_service_code, new Object[]{this.b}));
        String r0 = com.yy.base.utils.x0.k(R.string.content_query_method);
        String r6 = com.yy.base.utils.x0.l(R.string.title_query_method, new Object[]{r0});
        SpannableStringBuilder r2 = new SpannableStringBuilder().append(r6);
        Intrinsics.checkNotNullExpressionValue(r6, "queryContent");
        Intrinsics.checkNotNullExpressionValue(r0, "queryMethod");
        int r3 = kotlin.text.h.h0(r6, r0, 0, false, 6, null);
        r2.setSpan(new ForegroundColorSpan(Color.parseColor("#FFA300")), r3, r0.length() + r3, 17);
        r13.h.setText(r2);
        r13.c.setOnClickListener(new p());
        r13.b.setOnClickListener(new q());
        r13.d.setOnClickListener(new r(this));
        t.b(t.a, "sumbit_success_exposure", null, 2, null);
        return;
    L6:
        r5 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r7 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        if (r12 == null) goto L13;
        boolean r8 = true;
    L14:
        r13 = com.yy.hiyo.login.databinding.s.c(r7, r12, r8);
        goto L15
    L13:
        r8 = false;
        goto L14
    }

    public static /* synthetic */ void Cc(ChangeBindSuccessWindow r0, View r1) {
        Kc(r0, r1);
    }

    public static /* synthetic */ void Ec(View r0) {
        Ic(r0);
    }

    public static /* synthetic */ void Fc(View r0) {
        Jc(r0);
    }

    private static final void Ic(View r0) {
        ((x) ServiceManagerProxy.getService(x.class)).LE();
    }

    private static final void Jc(View r0) {
        ((x) ServiceManagerProxy.getService(x.class)).LE();
    }

    private static final void Kc(ChangeBindSuccessWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.base.utils.h.a(r0.b);
        ToastUtils.l(r0.getContext(), R.string.value_copied_to_clipboard);
    }
}
