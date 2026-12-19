package com.yy.hiyo.plugintools.calculator.ui;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.hiyo.plugintools.calculator.callback.CalculatorType;
import com.yy.hiyo.plugintools.databinding.h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class f extends YYScrollView implements com.yy.hiyo.plugintools.calculator.callback.c {

    @NotNull
    private h d;

    @NotNull
    private final String[] f;

    @NotNull
    private final String[] g;

    public f(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        h r3 = h.c(LayoutInflater.from(r2), this, true);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(LayoutInflater.from(context), this, true)");
        this.d = r3;
        this.f = new String[]{"{[img1]}"};
        this.g = new String[]{"{[img3]}"};
        r3.c.setOnClickListener(new d(this));
        this.d.b.setOnClickListener(new e(this));
        g(false);
    }

    public static /* synthetic */ void b(f r0, View r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void c(f r0, View r1) {
        d(r0, r1);
    }

    private static final void d(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.g(true);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.d3();
    }

    private static final void e(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.g(false);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.b1();
    }

    private final void f(SpannableStringBuilder r5, String[] r6, int r7) {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        Resources r2 = this.d.d.getResources();
        Intrinsics.checkNotNullExpressionValue(r2, "binding.ruleContentTv.resources");
        com.yy.weight.utils.f r0 = new com.yy.weight.utils.f(r1, r2);
        int r3 = r6.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        r0.l(r6[r4], r5, r7);
        r4 = r4 + 1;
        goto L3
    L5:
        this.d.d.setText(r5);
    }

    private final void g(boolean r5) {
        if (r5 == true) goto L5;
        this.d.c.setSelected(false);
        this.d.b.setSelected(true);
        this.d.c.setTextColor(i.e("#ffffff"));
        this.d.b.setTextColor(i.e("#ffef16"));
        f(new SpannableStringBuilder(x0.l(R.string.tips_calculator_rule_content, new Object[]{this.f[0]})), this.f, R.drawable.ic_charm_value);
        return;
    L5:
        this.d.c.setSelected(true);
        this.d.b.setSelected(false);
        this.d.b.setTextColor(i.e("#ffffff"));
        this.d.c.setTextColor(i.e("#ffef16"));
        f(new SpannableStringBuilder(x0.l(R.string.tips_gift_num_rule_content, new Object[]{this.g[0]})), this.g, R.drawable.icon_calculator_send_num);
    }

    @Override // com.yy.hiyo.plugintools.calculator.callback.c
    @NotNull
    public CalculatorType getViewType() {
        if (this.d.c.isSelected() == false) goto L6;
        return CalculatorType.GIFT_NUM_TYPE;
    L6:
        return CalculatorType.CHARM_TYPE;
    }

    @Override // com.yy.base.memoryrecycle.views.YYScrollView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
