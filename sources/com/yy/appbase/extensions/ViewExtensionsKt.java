package com.yy.appbase.extensions;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.hiyo.hgimage.HgImageLoader;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.util.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p;
import com.yy.base.utils.w0;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ViewExtensionsKt {
    public static /* synthetic */ void a(Function1 r0, boolean r1) {
        x(r0, r1);
    }

    public static /* synthetic */ void b(RecyclerView r0, Function1 r1, boolean r2) {
        v(r0, r1, r2);
    }

    public static /* synthetic */ void c(Function1 r0, boolean r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void d(Function0 r0) {
        j(r0);
    }

    public static /* synthetic */ void e(Function1 r0, boolean r1) {
        y(r0, r1);
    }

    public static /* synthetic */ void f(Function1 r0, boolean r1) {
        w(r0, r1);
    }

    public static final boolean g(@Nullable View r0) {
        return u.j(r0);
    }

    public static final void h(@NotNull ImageView r1, @Nullable String r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        if (r3 <= 0) goto L7;
        r3 = w0.d(r3);
    L7:
        if (r4 <= 0) goto L9;
        r4 = w0.d(r4);
    L9:
        HgImageLoader.t(r1).l(r2).y(r3, r4).m();
    }

    public static final void i(@NotNull Object r1, @NotNull final Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "task");
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        r2.invoke();
        return;
    L5:
        com.yy.base.taskexecutor.u.W(new g(r2));
    }

    private static final void j(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$task");
        r1.invoke();
    }

    public static final void k(@NotNull SVGAImageView r2, @NotNull com.yy.hiyo.dyres.inner.d r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "resource");
        DyResLoader.a.m(r2, r3, true);
    }

    public static final void l(@NotNull SVGAImageView r1, @Nullable String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r2 != null) goto L5;
    L10:
        r1.clearAnimation();
        return;
    L5:
        if (r2.length() <= 0) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == false) goto L10;
        com.yy.framework.core.ui.svga.i.m(r1, r2, r3);
        return;
    L7:
        r0 = false;
        goto L8
    }

    public static /* synthetic */ void m(SVGAImageView r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        l(r0, r1, r2);
    }

    public static final void n(@NotNull RecyclerView r1, @Nullable Function1<? super Boolean, Unit> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        u(r1, false, new ViewExtensionsKt$scrollTopRefresh$1(r1, r2));
    }

    public static final void o(@NotNull View r9, float r10, float r11, float r12) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        if (r9.getBackground() != null) goto L5;
        r9.setBackground(p.c(CommonExtensionsKt.q(Float.valueOf(r12)).intValue(), -1));
    L5:
        r9.setElevation(r11);
        r9.setOutlineProvider(new com.yy.weight.extensions.m(0, 0, r10, true, r12, 3, null));
    }

    public static /* synthetic */ void p(View r1, float r2, float r3, float r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = 0.4f;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = CommonExtensionsKt.d(4).floatValue();
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = CommonExtensionsKt.d(10).floatValue();
    L11:
        o(r1, r2, r3, r4);
    }

    public static final void q(@NotNull View r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.setVisibility(8);
    }

    public static final void r(@NotNull TextView r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
    }

    public static final void s(@NotNull TextView r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.setTypeface(FontUtils.b(FontUtils.FontType.HagoTitle));
    }

    public static final void t(@NotNull View r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.setVisibility(0);
    }

    public static final void u(@NotNull final RecyclerView r5, boolean r6, @Nullable final Function1<? super Boolean, Unit> r7) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        final boolean r0 = r5.canScrollVertically(-1);
        if (r6 == false) goto L20;
        RecyclerView.m r8 = r5.getLayoutManager();
        if ((r8 instanceof LinearLayoutManager) == false) goto L7;
        LinearLayoutManager r9 = (LinearLayoutManager) r8;
    L9:
        if (r9 != null) goto L11;
        if (r7 == null) goto L29;
        Runnable r10 = new j(r7, r0);
    L26:
        r5.postDelayed(r10, 50);
        return;
    L29:
        return;
    L11:
        if (r9.findFirstVisibleItemPosition() <= 2) goto L14;
        r5.scrollToPosition(2);
    L14:
        if (r9.getItemCount() <= 0) goto L16;
        r10 = new h(r5, r7, r0);
        goto L26
    L16:
        if (r7 == null) goto L28;
        r10 = new i(r7, r0);
        goto L26
    L28:
        return;
    L7:
        r9 = null;
        goto L9
    L20:
        RecyclerView.Adapter r11 = r5.getAdapter();
        if (r11 != null) goto L23;
    L25:
        r10 = new k(r7, r0);
        goto L26
    L23:
        if (r11.getItemCount() <= 0) goto L25;
        r5.scrollToPosition(0);
        goto L25
    }

    private static final void v(RecyclerView r1, final Function1 r2, final boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "$this_smoothScrollToTop");
        r1.smoothScrollToPosition(0);
        if (r2 == null) goto L6;
        r1.postDelayed(new l(r2, r3), 200);
        return;
    }

    private static final void w(Function1 r0, boolean r1) {
        r0.invoke(Boolean.valueOf(r1));
    }

    private static final void x(Function1 r0, boolean r1) {
        r0.invoke(Boolean.valueOf(r1));
    }

    private static final void y(Function1 r0, boolean r1) {
        r0.invoke(Boolean.valueOf(r1));
    }

    private static final void z(Function1 r0, boolean r1) {
        if (r0 == null) goto L5;
        r0.invoke(Boolean.valueOf(r1));
        return;
    }
}
