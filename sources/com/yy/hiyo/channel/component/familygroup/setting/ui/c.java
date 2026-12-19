package com.yy.hiyo.channel.component.familygroup.setting.ui;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.weight.extensions.k;
import com.yy.weight.rclayout.RCLinearLayout;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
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
        d(r0, r1, r2);
    }

    public static /* synthetic */ void b(Dialog r0, com.yy.framework.core.ui.dialog.popmenu.a r1, View r2) {
        c(r0, r1, r2);
    }

    private static final void c(Dialog r0, com.yy.framework.core.ui.dialog.popmenu.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$button");
        r0.dismiss();
        com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a r3 = r1.c;
        if (r3 == null) goto L6;
        r3.onClick();
        return;
    }

    private static final void d(Dialog r0, com.yy.framework.core.ui.dialog.popmenu.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$button");
        r0.dismiss();
        com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a r3 = r1.c;
        if (r3 == null) goto L6;
        r3.onClick();
        return;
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
    public void init(@Nullable final Dialog r13) {
        if (r13 != null) goto L4;
        return;
    L4:
        Context r0 = r13.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "dialog.context");
        Window r1 = r13.getWindow();
        if (r1 == null) goto L15;
        WindowManager.LayoutParams r5 = r1.getAttributes();
        if (r5 == null) goto L10;
        r5.height = -2;
    L10:
        WindowManager.LayoutParams r6 = r1.getAttributes();
        if (r6 == null) goto L14;
        r6.width = -1;
    L14:
        r1.setAttributes(r1.getAttributes());
        r1.setGravity(80);
        r1.setWindowAnimations(R.style.DialogAnimation);
        r1.setDimAmount(0.3f);
    L15:
        RCLinearLayout r2 = new RCLinearLayout(r0);
        r2.setOrientation(1);
        r2.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        r2.setGravity(80);
        float r3 = 10;
        r2.setTopLeftRadius(w0.d(r3));
        r2.setTopRightRadius(w0.d(r3));
        YYLinearLayout r4 = new YYLinearLayout(r0);
        r4.setOrientation(1);
        Iterator<com.yy.framework.core.ui.dialog.popmenu.a> r7 = this.a.iterator();
    L17:
        if (r7.hasNext() == false) goto L25;
        final com.yy.framework.core.ui.dialog.popmenu.a r8 = r7.next();
        if ((r8 instanceof com.yy.hiyo.channel.component.familygroup.setting.data.a) == true) goto L21;
    L23:
        YYTextView r9 = new YYTextView(r0);
        float r10 = 15;
        r9.setPadding(w0.d(r10), 0, w0.d(r10), 0);
        r9.setText(r8.a);
        r9.setTextSize(16.0f);
        r9.setTextColor(-16777216);
        k.D(r9, FontUtils.FontType.ROBOTO_MEDIUM);
        r9.setMaxLines(1);
        r9.setGravity(16);
        r9.setBackgroundResource(R.drawable.popup_dialog_btn_color);
        r9.setOnClickListener(new b(r13, r8));
        r4.addView(r9, -1, w0.d(50));
    L24:
        YYFrameLayout r11 = new YYFrameLayout(r0);
        float r12 = 15;
        r11.setPadding(w0.d(r12), 0, w0.d(r12), 0);
        r11.setBackgroundColor(-1);
        View r14 = new View(r0);
        r14.setBackgroundColor(-1907221);
        float r15 = (float) 0.5d;
        r11.addView(r14, -1, w0.d(r15));
        r4.addView(r11, -1, w0.d(r15));
        goto L17
    L21:
        if (((com.yy.hiyo.channel.component.familygroup.setting.data.a) r8).b() != ((com.yy.hiyo.channel.family.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.family.b.class)).getData().getSortType()) goto L23;
        j r16 = new j(r0);
        CharSequence r17 = r8.a;
        Intrinsics.checkNotNullExpressionValue(r17, "button.mText");
        r16.setText(r17);
        r16.setOnClickListener(new a(r13, r8));
        r4.addView(r16);
        goto L24
    L25:
        r2.addView(r4);
        r13.setContentView(r2);
    }
}
