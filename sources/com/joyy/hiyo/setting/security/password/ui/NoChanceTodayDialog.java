package com.joyy.hiyo.setting.security.password.ui;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.joyy.hido.setting.databinding.q;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.a0;
import com.yy.base.utils.x0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class NoChanceTodayDialog implements com.yy.framework.core.ui.dialog.frame.f {
    private final int a;

    @NotNull
    private final String b;

    @NotNull
    private final Function0<Unit> c;

    @NotNull
    private final String d;

    public NoChanceTodayDialog(int r2, @NotNull String r3, @NotNull Function0<Unit> r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r3, "buttonText");
        Intrinsics.checkNotNullParameter(r4, "buttonClick");
        Intrinsics.checkNotNullParameter(r5, "contentText");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public /* synthetic */ NoChanceTodayDialog(int r2, String r3, Function0 r4, String r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 2) == 0) goto L6;
        r3 = x0.k(R.string.find_your_security_password);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.find_your_security_password)");
    L6:
        if ((r6 & 4) == 0) goto L9;
        r4 = AnonymousClass1.INSTANCE;
    L9:
        if ((r6 & 8) == 0) goto L11;
        r5 = x0.l(R.string.you_have_run_out_of_attempts_today_please_come_back_tomorrow, new Object[]{h.a(r2)});
        Intrinsics.checkNotNullExpressionValue(r5, "getString(\n        R.str…atTime(restSeconds)\n    )");
    L11:
        this(r2, r3, r4, r5);
    }

    public static /* synthetic */ void a(Dialog r0, View r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void b(View r0) {
        g(r0);
    }

    public static /* synthetic */ void c(Dialog r0, View r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void d(Dialog r0, NoChanceTodayDialog r1, View r2) {
        i(r0, r1, r2);
    }

    private final void e(Dialog r3) {
        if (r3 == null) goto L4;
        Window r4 = r3.getWindow();
    L5:
        if (r4 == null) goto L10;
        WindowManager.LayoutParams r0 = r4.getAttributes();
        if (r0 == null) goto L11;
        r0.dimAmount = 0.3f;
        r4.setAttributes(r0);
        r4.setLayout(-1, -1);
        r0.gravity = 17;
        return;
    L11:
        return;
    L10:
        return;
    L4:
        r4 = null;
        goto L5
    }

    private static final void f(Dialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        r0.dismiss();
    }

    private static final void g(View r0) {
    }

    private static final void h(Dialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        r0.dismiss();
    }

    private static final void i(Dialog r0, NoChanceTodayDialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.dismiss();
        r1.c.invoke();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ int getId() {
        return com.yy.framework.core.ui.dialog.frame.e.b(this);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull final Dialog r5) {
        Intrinsics.checkNotNullParameter(r5, "dialog");
        m.l("NoChanceTodayDialog", "init restSeconds " + this.a, new Object[0]);
        e(r5);
        r5.setCanceledOnTouchOutside(true);
        q r0 = q.c(LayoutInflater.from(r5.getContext()));
        Intrinsics.checkNotNullExpressionValue(r0, "inflate(LayoutInflater.from(dialog.context))");
        r5.setContentView(r0.b(), new ViewGroup.LayoutParams(-1, -1));
        r0.c.setText(this.d);
        r0.b().setOnClickListener(new b(r5));
        r0.b.setOnClickListener(new c());
        r0.f.setOnClickListener(new d(r5));
        r0.d.setText(this.b);
        r0.d.setOnClickListener(new e(r5, this));
    }

    public final void j() {
        FragmentActivity r0 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().getActivity();
        a0.a(r0);
        new com.yy.framework.core.ui.dialog.frame.h(r0).x(this);
    }
}
