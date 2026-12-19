package com.yy.hiyo.newchannellist.v5.itemtab;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.yy.appbase.f;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.hiyo.newchannellist.data.TabItemInfo;
import com.yy.hiyo.newchannellist.h;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a implements AdaptiveSlidingTabLayout.a {

    @NotNull
    private final List<b> a;
    private int b;

    @NotNull
    private h c;

    public a() {
        this.a = new ArrayList();
        this.b = -1;
        this.c = (h) ServiceManagerProxy.getService(h.class);
    }

    private final void d() {
        if (this.a.isEmpty() == false) goto L5;
        return;
    L5:
        Iterator<T> r0 = this.a.iterator();
        int r2 = 0;
    L7:
        if (r0.hasNext() == false) goto L9;
        r2 = r2 + ((b) r0.next()).getItemWidth();
        goto L7
    L9:
        int r1 = Math.max((int) (((double) ((a1.f().m() - r2) / this.a.size())) * 0.5d), f.u);
        Iterator<T> r3 = this.a.iterator();
    L11:
        if (r3.hasNext() == false) goto L13;
        ((b) r3.next()).setPadding(r1, 0, r1, 0);
        goto L11
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void a(int r1, int r2) {
        AdaptiveSlidingTabLayout.a.C2728a.b(this, r1, r2);
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void b(int r5) {
        int r0 = this.a.size();
        int r1 = this.b;
        boolean r2 = true;
        if (r1 < 0) goto L6;
        if (r1 >= r0) goto L6;
        boolean r3 = true;
    L7:
        if (r3 == false) goto L9;
        this.a.get(r1).j0();
    L9:
        if (r5 >= 0) goto L11;
    L13:
        r2 = false;
    L14:
        if (r2 == false) goto L16;
        this.a.get(r5).g();
    L16:
        d();
        this.b = r5;
        return;
    L11:
        if (r5 >= this.a.size()) goto L13;
    L6:
        r3 = false;
        goto L7
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    @NotNull
    public View c(@NotNull ViewGroup r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "parent");
        List<TabItemInfo> r0 = this.c.M().getSlidingTabInfoList();
        if (r7 >= 0) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L20;
        Context r8 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "parent.context");
        b r3 = new b(r8, r0.get(r7));
        LinearLayout.LayoutParams r9 = new LinearLayout.LayoutParams(-2, w0.d(28.0f));
        if (r7 != 0) goto L13;
        int r4 = f.r;
    L14:
        r9.setMarginStart(r4);
        if (r7 != r.o(r0)) goto L17;
        int r10 = f.r;
    L18:
        r9.setMarginEnd(r10);
        int r11 = f.u;
        r3.setPadding(r11, 0, r11, 0);
        r3.setLayoutParams(r9);
        this.a.add(r3);
        return r3;
    L17:
        r10 = r0.get(r7).getSpace();
        goto L18
    L13:
        r4 = r0.get(r7).getSpace();
        goto L14
    L20:
        return this.a.get(r7);
    L5:
        if (r7 >= this.a.size()) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void s0(@NotNull String r1) {
        AdaptiveSlidingTabLayout.a.C2728a.c(this, r1);
    }
}
