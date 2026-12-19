package com.yy.hiyo.channel.plugins.general.task;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.r4;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class c extends YYConstraintLayout {

    @NotNull
    private final r4 d;

    @Nullable
    private Function0<Unit> f;

    public c(@NotNull Context r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.FROM);
        super(r4);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        r4 r7 = r4.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…anceViewBinding::inflate)");
        this.d = r7;
        YYTextView r0 = r7.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.taskTv");
        k.H(r0);
        setVisibility(8);
        setOnClickListener(new b(this));
        if (Intrinsics.c(r5, "1") == false) goto L13;
        r7.c.setBackgroundResource(R.drawable.bg_family_party_entrance_compat);
        r7.b.setImageResource(R.drawable.icon_family_task);
        ViewGroup.LayoutParams r8 = r7.b.getLayoutParams();
        if ((r8 instanceof ConstraintLayout.LayoutParams) == false) goto L12;
        ((ConstraintLayout.LayoutParams) r8).setMarginStart(CommonExtensionsKt.d(6).intValue());
    L12:
        r7.d.setTextColor(x0.b(android.R.color.white));
        YYTextView r9 = r7.d;
        float r10 = 11.0f;
    L14:
        r9.setTextSize(r10);
        return;
    L13:
        r7.c.setBackgroundResource(R.drawable.bg_task_entrance_white_shape);
        r7.b.setImageResource(R.drawable.icon_task_entrance);
        r7.d.setTextColor(Color.parseColor("#FF333333"));
        r9 = r7.d;
        r10 = 14.0f;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r7 = r4.b(r11, this);
        goto L7
    }

    public static /* synthetic */ void r3(c r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.f;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    @Nullable
    public final Function0<Unit> getOnTaskViewClick() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setOnTaskViewClick(@Nullable Function0<Unit> r1) {
        this.f = r1;
    }

    public final void t3() {
        this.d.c.setBackgroundResource(R.drawable.bg_10a_ffffff_corner);
        this.d.d.setTextColor(x0.b(android.R.color.white));
        ViewGroup.LayoutParams r0 = this.d.b.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) r0).setMarginStart(CommonExtensionsKt.d(3).intValue());
    }

    public final void u3() {
        this.d.d.setText(x0.k(R.string.sign_entrance_text));
    }

    public final void v3() {
        this.d.d.setText(x0.k(R.string.task_entrance_text));
    }
}
