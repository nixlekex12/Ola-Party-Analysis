package com.yy.hiyo.wallet.ai.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.g0;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class AiRuleWindow extends LifecycleWindow2 {

    @NotNull
    private final com.yy.hiyo.wallet.databinding.g f;

    public AiRuleWindow(@Nullable Context r6, @Nullable g0 r7) {
        super(r6, r7, "AiRuleWindow");
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r3 = LayoutInflater.from(r9);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L9
        if (r8 == null) goto L6;
        boolean r4 = true;
    L7:
        com.yy.hiyo.wallet.databinding.g r10 = com.yy.hiyo.wallet.databinding.g.c(r3, r8, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(baseLayer…leWindowBinding::inflate)");
        this.f = r10;
        xc(r.p(new Integer[]{Integer.valueOf(R.string.title_ai_rule_0), Integer.valueOf(R.string.title_ai_rule_1), Integer.valueOf(R.string.title_ai_rule_2), Integer.valueOf(R.string.title_ai_rule_3), Integer.valueOf(R.string.title_ai_rule_4), Integer.valueOf(R.string.title_ai_rule_5), Integer.valueOf(R.string.title_ai_rule_6), Integer.valueOf(R.string.title_ai_rule_7)}));
        return;
    L6:
        r4 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r11 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        if (r8 == null) goto L13;
        boolean r0 = true;
    L14:
        r10 = com.yy.hiyo.wallet.databinding.g.c(r11, r8, r0);
        goto L15
    L13:
        r0 = false;
        goto L14
    }

    private final void xc(List<Integer> r9) {
        Iterator<T> r10 = r9.iterator();
        int r1 = 0;
    L4:
        if (r10.hasNext() == false) goto L13;
        Object r2 = r10.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L8;
        r.v();
    L8:
        int r4 = ((Number) r2).intValue();
        YYTextView r5 = new YYTextView(getContext());
        r5.setTextColor(-16777216);
        r5.setTextSize(14.0f);
        r5.setText(x0.k(r4));
        YYLinearLayout r6 = this.f.b;
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-1, -2);
        if (r1 != 0) goto L11;
        int r8 = 0;
    L12:
        r7.topMargin = r8;
        Unit r11 = Unit.a;
        r6.addView(r5, r7);
        r1 = r3;
        goto L4
    L11:
        r8 = CommonExtensionsKt.d(20).intValue();
        goto L12
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        SimpleTitleBar r0 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.titleBar");
        return r0;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }
}
