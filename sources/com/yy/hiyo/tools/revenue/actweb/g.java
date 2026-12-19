package com.yy.hiyo.tools.revenue.actweb;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.yy.appbase.data.o;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class g implements AdaptiveSlidingTabLayout.a {

    @NotNull
    private final List<o> a;

    @NotNull
    private final List<d> b;
    private int c;

    /* JADX WARN: Multi-variable type inference failed */
    public g(@NotNull List<? extends o> r2) {
        Intrinsics.checkNotNullParameter(r2, "tabs");
        this.a = r2;
        this.b = new ArrayList();
        this.c = -1;
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void a(int r1, int r2) {
        AdaptiveSlidingTabLayout.a.C2728a.b(this, r1, r2);
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void b(int r3) {
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((d) r0.next()).j0();
        goto L4
    L6:
        this.c = r3;
        boolean r1 = false;
        if (r3 >= 0) goto L9;
    L11:
        if (r1 == false) goto L15;
        this.b.get(r3).g();
        return;
    L15:
        return;
    L9:
        if (r3 >= this.a.size()) goto L11;
        r1 = true;
        goto L11
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    @NotNull
    public View c(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        Context r5 = r3.getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "parent.context");
        com.yy.hiyo.tools.revenue.actweb.ui.c r0 = new com.yy.hiyo.tools.revenue.actweb.ui.c(r5);
        this.b.add(r0);
        r0.r3(this.a.get(r4), r4);
        return r0;
    }

    public final void d() {
        this.b.clear();
    }

    @NotNull
    protected final List<d> e() {
        return this.b;
    }

    @NotNull
    public final List<o> f() {
        return this.a;
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void s0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "countryCode");
    }
}
