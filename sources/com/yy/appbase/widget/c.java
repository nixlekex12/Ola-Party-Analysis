package com.yy.appbase.widget;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Space;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.weight.RoundFrameLayout;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class c implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final List<com.yy.framework.core.ui.dialog.popmenu.a> a;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull List<? extends com.yy.framework.core.ui.dialog.popmenu.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "buttons");
        this.a = r2;
    }

    public static /* synthetic */ void a(Dialog r0, com.yy.framework.core.ui.dialog.popmenu.a r1, View r2) {
        c(r0, r1, r2);
    }

    public static /* synthetic */ void b(Dialog r0, View r1) {
        d(r0, r1);
    }

    private static final void c(Dialog r0, com.yy.framework.core.ui.dialog.popmenu.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$button");
        r0.dismiss();
        com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a r3 = r1.c;
        if (r3 == null) goto L6;
        r3.onClick();
        return;
    }

    private static final void d(Dialog r0, View r1) {
        r0.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 789789;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r17) {
        if (r17 != null) goto L5;
        return;
    L5:
        Context r1 = r17.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "dialog.context");
        Window r2 = r17.getWindow();
        if (r2 == null) goto L16;
        WindowManager.LayoutParams r6 = r2.getAttributes();
        if (r6 == null) goto L11;
        r6.height = -2;
    L11:
        WindowManager.LayoutParams r7 = r2.getAttributes();
        if (r7 == null) goto L15;
        r7.width = -1;
    L15:
        r2.setAttributes(r2.getAttributes());
        r2.setGravity(80);
        r2.setWindowAnimations(R.style.DialogAnimation);
        r2.setDimAmount(0.3f);
    L16:
        YYLinearLayout r3 = new YYLinearLayout(r1);
        r3.setOrientation(1);
        ViewGroup.MarginLayoutParams r8 = new ViewGroup.MarginLayoutParams(-1, -2);
        float r9 = 15;
        r8.setMarginStart(w0.d(r9));
        r8.setMarginEnd(w0.d(r9));
        r3.setGravity(80);
        r3.setLayoutParams(r8);
        RoundFrameLayout r4 = new RoundFrameLayout(r1);
        r4.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        float r5 = 10;
        r4.setRoundRadius(w0.d(r5));
        YYLinearLayout r10 = new YYLinearLayout(r1);
        r10.setOrientation(1);
        Iterator<com.yy.framework.core.ui.dialog.popmenu.a> r11 = this.a.iterator();
    L18:
        if (r11.hasNext() == false) goto L20;
        final com.yy.framework.core.ui.dialog.popmenu.a r12 = r11.next();
        YYTextView r15 = new YYTextView(r1);
        r15.setText(r12.a);
        r15.setTextSize(15.0f);
        r15.setTextColor(-16777216);
        r15.setMaxLines(1);
        r15.setGravity(17);
        r15.setBackgroundResource(R.drawable.popup_dialog_btn_color);
        r15.setOnClickListener(new a(r17, r12));
        r10.addView(r15, -1, w0.d(50));
        View r13 = new View(r1);
        r13.setBackgroundColor(-1907221);
        r10.addView(r13, -1, w0.d((float) 0.5d));
        goto L18
    L20:
        r4.addView(r10);
        r3.addView(r4);
        r3.addView(new Space(r1), -1, w0.d(r5));
        YYTextView r14 = new YYTextView(r1);
        r14.setText(x0.k(R.string.cancel));
        r14.setTextSize(15.0f);
        r14.setTextColor(-16777216);
        r14.setMaxLines(1);
        r14.setGravity(17);
        r14.setRadius(w0.d(r5));
        r14.setBackgroundResource(R.drawable.popup_dialog_btn_color_cancel_round);
        r14.setOnClickListener(new b(r17));
        r3.addView(r14, -1, w0.d(50));
        r3.addView(new Space(r1), -1, w0.d(14));
        r17.setContentView(r3);
    }
}
