package com.duowan.hiyo.dress.innner.business.collect.guide;

import android.content.Context;
import android.view.View;
import android.widget.PopupWindow;
import androidx.core.widget.n;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class d {

    @NotNull
    private final Context a;
    private final boolean b;

    @NotNull
    private final View c;

    @NotNull
    private YYTextView d;

    @NotNull
    private final View e;

    @NotNull
    private final SVGAImageView f;

    @Nullable
    private PopupWindow g;

    @Nullable
    private com.duowan.hiyo.dress.innner.business.collect.guide.a h;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ d a;

        public a(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.e(null);
            this.a.c();
        }
    }

    public d(@NotNull Context r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this.a = r3;
        this.b = r4;
        if (r4 == false) goto L5;
        int r5 = R.layout.layout_dress_collect_tab_guide_window;
    L6:
        View r6 = View.inflate(r3, r5, null);
        Intrinsics.checkNotNullExpressionValue(r6, "{\n        View.inflate(c…guide_window, null)\n    }");
        this.c = r6;
        View r7 = r6.findViewById(R.id.vmg_text);
        Intrinsics.checkNotNullExpressionValue(r7, "bubble.findViewById(R.id.vmg_text)");
        this.d = (YYTextView) r7;
        View r8 = r6.findViewById(R.id.constraint_layout);
        Intrinsics.checkNotNullExpressionValue(r8, "bubble.findViewById(R.id.constraint_layout)");
        this.e = r8;
        View r9 = r6.findViewById(R.id.vmg_svga);
        Intrinsics.checkNotNullExpressionValue(r9, "bubble.findViewById(R.id.vmg_svga)");
        this.f = (SVGAImageView) r9;
        return;
    L5:
        r5 = R.layout.layout_dress_collect_guide_window;
        goto L6
    }

    public static /* synthetic */ void a(d r0, View r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void b(d r0) {
        g(r0);
    }

    private final void d() {
        com.duowan.hiyo.dress.innner.business.collect.guide.a r0 = this.h;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.h = null;
    }

    private static final void g(d r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.duowan.hiyo.dress.innner.business.collect.guide.a r0 = r1.h;
        if (r0 == null) goto L5;
        r0.onDismiss();
    L5:
        r1.d();
    }

    private static final void h(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d();
        r0.c();
    }

    public final void c() {
        PopupWindow r0 = this.g;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isShowing());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L12;
        PopupWindow r2 = this.g;
        if (r2 == null) goto L13;
        r2.dismiss();
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L7
    }

    public final void e(@Nullable com.duowan.hiyo.dress.innner.business.collect.guide.a r1) {
        this.h = r1;
    }

    public final void f(@NotNull View r6) {
        Intrinsics.checkNotNullParameter(r6, "anchor");
        PopupWindow r0 = this.g;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.isShowing());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L10;
        return;
    L10:
        if (this.b == false) goto L12;
        YYTextView r2 = this.d;
        int r3 = R.string.dress_collect_guide_tab_click;
    L13:
        r2.setText(x0.k(r3));
        if (this.g == null) goto L16;
    L20:
        PopupWindow r4 = this.g;
        Intrinsics.e(r4);
        float r5 = (-(r4.getWidth() - r6.getWidth())) / 2.0f;
        if (this.b == false) goto L23;
        int r7 = -r6.getHeight();
        float r8 = 50.0f;
    L24:
        int r9 = r7 - w0.d(r8);
        PopupWindow r10 = this.g;
        Intrinsics.e(r10);
        n.c(r10, r6, (int) r5, r9, 81);
        DyResLoader r11 = DyResLoader.a;
        SVGAImageView r12 = this.f;
        if (e0.i() == false) goto L27;
        com.yy.hiyo.dyres.inner.d r13 = com.duowan.hiyo.dress.base.a.d;
    L28:
        Intrinsics.checkNotNullExpressionValue(r13, "if (LanguageUtils.isRtl(…_long_click\n            }");
        r11.m(r12, r13, true);
        this.e.setOnClickListener(new c(this));
        u.X(new a(this), 5000);
        return;
    L27:
        r13 = com.duowan.hiyo.dress.base.a.c;
        goto L28
    L23:
        r7 = -r6.getHeight();
        r8 = 32.0f;
        goto L24
    L16:
        if (this.b == false) goto L18;
        float r14 = 150.0f;
    L19:
        PopupWindow r15 = new PopupWindow(this.c, w0.d(r14), -2);
        r15.setOutsideTouchable(true);
        r15.setOnDismissListener(new b(this));
        this.g = r15;
        goto L20
    L18:
        r14 = 170.0f;
        goto L19
    L12:
        r2 = this.d;
        r3 = R.string.dress_collect_guide_long_click;
        goto L13
    L5:
        r1 = null;
        goto L7
    }
}
