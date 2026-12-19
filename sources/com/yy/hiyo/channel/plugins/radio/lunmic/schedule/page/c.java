package com.yy.hiyo.channel.plugins.radio.lunmic.schedule.page;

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

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class c implements AdaptiveSlidingTabLayout.a {

    @NotNull
    private final List<o> a;

    @NotNull
    private final List<d> b;
    private int c;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull List<? extends o> r2) {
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
    public void b(int r4) {
        Iterator<T> r0 = this.b.iterator();
    L3:
        boolean r2 = false;
        if (r0.hasNext() == false) goto L6;
        ((d) r0.next()).b(false);
        goto L3
    L6:
        this.c = r4;
        if (r4 >= 0) goto L9;
    L11:
        if (r2 == false) goto L15;
        this.b.get(r4).b(true);
        return;
    L15:
        return;
    L9:
        if (r4 >= this.a.size()) goto L11;
        r2 = true;
        goto L11
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    @NotNull
    public View c(@NotNull ViewGroup r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        d r0 = new d(r2.getContext());
        this.b.add(r0);
        r0.setText(this.a.get(r3).b());
        return r0;
    }

    public final void d() {
        this.b.clear();
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.a
    public void s0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "countryCode");
    }
}
