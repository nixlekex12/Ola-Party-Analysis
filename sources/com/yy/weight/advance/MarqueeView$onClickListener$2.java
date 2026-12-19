package com.yy.weight.advance;

import android.view.View;
import com.yy.base.utils.r;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class MarqueeView$onClickListener$2 extends Lambda implements Function0<View.OnClickListener> {
    final /* synthetic */ MarqueeView<VIEW, DATA> this$0;

    MarqueeView$onClickListener$2(MarqueeView<VIEW, DATA> r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(MarqueeView r0, View r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(MarqueeView r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (MarqueeView.b(r3) == null) goto L23;
        Object r0 = null;
        if (MarqueeView.a(r3) == null) goto L21;
        b r5 = MarqueeView.a(r3);
        if (r5 == null) goto L9;
        List r6 = r5.d();
    L11:
        if (r.f(r6) == true) goto L21;
        if (r3.getChildCount() == 0) goto L21;
        int r7 = r3.getDisplayedChild();
        b r1 = MarqueeView.a(r3);
        if (r1 == null) goto L20;
        List r2 = r1.d();
        if (r2 == null) goto L20;
        r0 = r2.get(r7);
    L20:
        d r8 = MarqueeView.b(r3);
        View r9 = r3.getCurrentView();
        Intrinsics.f(r9, "null cannot be cast to non-null type VIEW of com.yy.weight.advance.MarqueeView.<no name provided>.invoke$lambda$0");
        r8.a(r9, r0, r7);
        return;
    L9:
        r6 = null;
    L21:
        MarqueeView.b(r3).a(null, null, -1);
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final View.OnClickListener invoke() {
        final MarqueeView<VIEW, DATA> r0 = this.this$0;
        return new c(r0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ View.OnClickListener invoke() {
        return invoke();
    }
}
