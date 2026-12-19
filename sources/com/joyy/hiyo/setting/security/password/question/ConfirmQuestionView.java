package com.joyy.hiyo.setting.security.password.question;

import android.app.Dialog;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.joyy.hiyo.setting.security.password.Question;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.h;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ConfirmQuestionView extends FrameLayout {

    @NotNull
    private final com.joyy.hido.setting.databinding.c a;

    @NotNull
    private final j b;

    @JvmOverloads
    public ConfirmQuestionView(@NotNull final Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        com.joyy.hido.setting.databinding.c r4 = com.joyy.hido.setting.databinding.c.c(LayoutInflater.from(r2), this, true);
        Intrinsics.checkNotNullExpressionValue(r4, "inflate(LayoutInflater.from(context), this, true)");
        this.a = r4;
        this.b = k.b(new ConfirmQuestionView$dialogLinkManager$2(r2));
    }

    public /* synthetic */ ConfirmQuestionView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void a(ConfirmQuestionView r0, View r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void b(ConfirmQuestionView r0, Dialog r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void c(ConfirmQuestionView r0, View r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void d(ConfirmQuestionView r0, Function0 r1, View r2) {
        h(r0, r1, r2);
    }

    private final void e() {
        getDialogLinkManager().a();
    }

    private static final void g(ConfirmQuestionView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.e();
    }

    private final h getDialogLinkManager() {
        return (h) this.b.getValue();
    }

    private static final void h(ConfirmQuestionView r0, Function0 r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$onOk");
        r0.e();
        r1.invoke();
    }

    private static final void i(ConfirmQuestionView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.e();
    }

    private static final void k(ConfirmQuestionView r1, Dialog r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r2.setContentView(r1);
    }

    public final void f(@NotNull Question r3, @NotNull Question r4, @NotNull final Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "questionA");
        Intrinsics.checkNotNullParameter(r4, "questionB");
        Intrinsics.checkNotNullParameter(r5, "onOk");
        this.a.i.setText(r3.getQuestion());
        this.a.b.setText(r3.getAnswer());
        this.a.k.setText(r4.getQuestion());
        this.a.c.setText(r4.getAnswer());
        this.a.d.setOnClickListener(new a(this));
        this.a.f.setOnClickListener(new b(this, r5));
        this.a.g.setOnClickListener(new c(this));
    }

    public final void j() {
        f r0 = new d(this);
        getDialogLinkManager().x(r0);
    }
}
