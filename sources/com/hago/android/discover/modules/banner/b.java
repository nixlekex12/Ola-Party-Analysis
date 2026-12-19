package com.hago.android.discover.modules.banner;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.hago.android.discover.databinding.u;
import com.hago.android.discover.o;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.ui.widget.banner.e;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.framework.extension.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class b extends YYFrameLayout {

    @NotNull
    private final u a;
    private final int b;
    private final int c;

    @NotNull
    private final List<com.hago.android.discover.data.b> d;

    @NotNull
    private final e f;

    public static final class a extends e {
        final /* synthetic */ b e;

        a(b r1) {
            this.e = r1;
        }

        @Override // com.yy.appbase.ui.widget.banner.b
        public void g(int r2, @NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemContainer");
            b.gc(this.e, r2);
        }
    }

    public b(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        u r6 = u.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Vie…erBannerBinding::inflate)");
        this.a = r6;
        int r0 = a1.f().m() - w0.d(30.0f);
        this.b = r0;
        int r2 = (r0 * 60) / 330;
        this.c = r2;
        this.d = new ArrayList();
        ViewGroup.MarginLayoutParams r3 = new ViewGroup.MarginLayoutParams(r0, r2);
        r3.topMargin = w0.d(10.0f);
        r3.bottomMargin = w0.d(10.0f);
        setLayoutParams(r3);
        r6.b.hd(w0.d(10.0f));
        a r7 = new a(this);
        this.f = r7;
        r6.b.Vc(r7);
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r6 = u.b(r8, this);
        goto L7
    }

    public static final /* synthetic */ void gc(b r0, int r1) {
        r0.hc(r1);
    }

    private final void hc(int r4) {
        com.hago.android.discover.data.b r0 = (com.hago.android.discover.data.b) r.k0(this.d, r4);
        if (r0 != null) goto L6;
        return;
    L6:
        if ((!h.C(r0.b())) == false) goto L8;
        ((h0) ServiceManagerProxy.getService(h0.class)).sw(r0.b(), "");
    L8:
        o.a.b(r4);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull List<com.hago.android.discover.data.b> r3) {
        Intrinsics.checkNotNullParameter(r3, "items");
        this.d.clear();
        this.d.addAll(r3);
        List<com.hago.android.discover.data.b> r4 = this.d;
        ArrayList r0 = new ArrayList(r.w(r4, 10));
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r0.add(((com.hago.android.discover.data.b) r5.next()).a());
        goto L4
    L6:
        this.f.m(r0);
    }
}
