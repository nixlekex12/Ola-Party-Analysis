package com.joyy.hiyo.setting.security.ui;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @Nullable
    private final Function0<Unit> c;

    @NotNull
    private final String d;

    @Nullable
    private final Function0<Unit> f;
    private final boolean g;

    public u(@NotNull String r2, @NotNull String r3, @Nullable Function0<Unit> r4, @NotNull String r5, @Nullable Function0<Unit> r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r3, "okBtnText");
        Intrinsics.checkNotNullParameter(r5, "cancelBtnText");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = r6;
        this.g = r7;
    }

    public /* synthetic */ u(String r10, String r11, Function0 r12, String r13, Function0 r14, boolean r15, int r16, DefaultConstructorMarker r17) {
        if ((r16 & 4) == 0) goto L5;
        Function0 r5 = null;
    L7:
        if ((r16 & 8) == 0) goto L9;
        String r6 = "";
    L11:
        if ((r16 & 16) == 0) goto L13;
        Function0 r7 = null;
    L15:
        if ((r16 & 32) == 0) goto L17;
        boolean r8 = true;
    L18:
        this(r10, r11, r5, r6, r7, r8);
        return;
    L17:
        r8 = r15;
        goto L18
    L13:
        r7 = r14;
        goto L15
    L9:
        r6 = r13;
        goto L11
    L5:
        r5 = r12;
        goto L7
    }

    public static /* synthetic */ void a(Dialog r0, u r1, View r2) {
        c(r0, r1, r2);
    }

    public static /* synthetic */ void b(Dialog r0, u r1, View r2) {
        d(r0, r1, r2);
    }

    private static final void c(Dialog r0, u r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.dismiss();
        Function0<Unit> r3 = r1.c;
        if (r3 == null) goto L6;
        r3.invoke();
        return;
    }

    private static final void d(Dialog r0, u r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.dismiss();
        Function0<Unit> r3 = r1.f;
        if (r3 == null) goto L6;
        r3.invoke();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public final void e(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        new com.yy.framework.core.ui.dialog.frame.h(r2).x(this);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull final Dialog r7) {
        Intrinsics.checkNotNullParameter(r7, "dialog");
        com.joyy.hido.setting.databinding.n r0 = com.joyy.hido.setting.databinding.n.c(LayoutInflater.from(r7.getContext()));
        Intrinsics.checkNotNullExpressionValue(r0, "inflate(LayoutInflater.from(dialog.context))");
        r0.d.setText(this.a);
        r0.f.setText(this.b);
        YYTextView r1 = r0.f;
        boolean r3 = true;
        int r4 = 0;
        if (this.b.length() <= 0) goto L5;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L9;
        int r5 = 0;
    L10:
        r1.setVisibility(r5);
        r0.f.setOnClickListener(new s(r7, this));
        r0.b.setText(this.d);
        YYTextView r6 = r0.b;
        if (this.d.length() > 0) goto L14;
        r3 = false;
    L14:
        if (r3 == true) goto L17;
        r4 = 8;
    L17:
        r6.setVisibility(r4);
        r0.b.setOnClickListener(new t(r7, this));
        r7.setCanceledOnTouchOutside(this.g);
        r7.setContentView(r0.b());
        return;
    L9:
        r5 = 8;
        goto L10
    L5:
        r2 = false;
        goto L7
    }
}
