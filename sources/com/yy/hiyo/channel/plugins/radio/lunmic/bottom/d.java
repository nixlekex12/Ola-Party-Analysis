package com.yy.hiyo.channel.plugins.radio.lunmic.bottom;

import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.h;
import com.opensource.svgaplayer.z;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.channel.base.bean.h0;
import com.yy.hiyo.channel.base.service.l;
import com.yy.weight.FlowLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d {

    @NotNull
    public static final d a = null;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ YYSvgaImageView a;

        a(YYSvgaImageView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            this.a.I();
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r2) {
            if (r2 == null) goto L5;
            h r0 = new h(r2);
            this.a.setImageDrawable(r0);
            this.a.A();
            return;
        }
    }

    static {
        a = new d();
    }

    private d() {
    }

    public static /* synthetic */ void a(View r0) {
        g(r0);
    }

    public static /* synthetic */ void b(View r0) {
        e(r0);
    }

    private final void d(h0 r5, FlowLayout r6) {
        RecycleImageView r0 = new RecycleImageView(r6.getContext());
        ((FlowLayout) r6.findViewById(R.id.medalsFlowLayout)).addView(r0, ((FlowLayout) r6.findViewById(R.id.medalsFlowLayout)).getChildCount() - 2, new ViewGroup.LayoutParams(w0.d((r5.h() * 14) / r5.c()), w0.d(14.0f)));
        g.Q(r0, r5.g());
        r0.setOnClickListener(new c());
    }

    private static final void e(View r0) {
    }

    private final void f(h0 r5, FlowLayout r6) {
        YYSvgaImageView r0 = new YYSvgaImageView(r6.getContext());
        r0.setFillMode(SVGAImageView.FillMode.Forward);
        ((FlowLayout) r6.findViewById(R.id.medalsFlowLayout)).addView(r0, ((FlowLayout) r6.findViewById(R.id.medalsFlowLayout)).getChildCount() - 2, new ViewGroup.LayoutParams(w0.d((r5.h() * 14) / r5.c()), w0.d(14.0f)));
        i.l(r0, r5.g(), new a(r0));
        r0.setOnClickListener(new b());
    }

    private static final void g(View r0) {
    }

    private final List<h0> h(List<Integer> r3) {
        ArrayList r0 = new ArrayList();
        if (r.f(r3) == true) goto L7;
        l r1 = (l) ServiceManagerProxy.getService(l.class);
        if (r1 == null) goto L7;
        List<h0> r4 = r1.sD(r3);
        Intrinsics.e(r4);
        r0.addAll(r4);
    L7:
        return r0;
    }

    public final void c(@Nullable com.yy.hiyo.channel.plugins.radio.lunmic.data.c r7, @NotNull FlowLayout r8) {
        Intrinsics.checkNotNullParameter(r8, "layout");
        r8.removeAllViews();
        if (r7 == null) goto L18;
        List<Integer> r9 = r7.a();
        if (r9 == null) goto L26;
        List<h0> r10 = a.h(r9);
        if (r10 == null) goto L27;
        Iterator<T> r11 = r10.iterator();
    L10:
        if (r11.hasNext() == false) goto L28;
        h0 r0 = (h0) r11.next();
        if (r0 == null) goto L13;
        String r1 = r0.g();
        Intrinsics.checkNotNullExpressionValue(r1, "honorBean.url");
        if (kotlin.text.h.y(r1, ".svga", false, 2, null) == true) goto L16;
        a.d(r0, r8);
        goto L10
    L16:
        a.f(r0, r8);
        goto L10
    L13:
        return;
    L28:
        return;
    L27:
        return;
    L26:
        return;
    }
}
