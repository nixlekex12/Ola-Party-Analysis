package com.yy.im.module.room.game.panel;

import android.view.View;
import androidx.annotation.MainThread;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c extends YYLinearLayout {

    @NotNull
    private final SlidingTabLayout a;

    @NotNull
    private final YYViewPager b;

    @NotNull
    private final List<d> c;
    private int d;

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Nullable
    public final View r(int r3) {
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r0 == true) goto L11;
        return null;
    L11:
        return this.c.get(r3).a().getPage();
    L5:
        if (r3 >= this.c.size()) goto L7;
        r0 = true;
        goto L7
    }

    public final void s() {
        Iterator<T> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((d) r0.next()).a().onHide();
        goto L4
    }

    public final void setCurrentItem(int r3) {
        if (r3 >= 0) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == true) goto L11;
        r3 = 0;
    L11:
        this.d = r3;
        this.b.setCurrentItem(r3);
        return;
    L5:
        if (r3 >= this.c.size()) goto L7;
        r1 = true;
        goto L8
    }

    @MainThread
    public final void setPageList(@NotNull List<d> r7) {
        Intrinsics.checkNotNullParameter(r7, "pageItemDataList");
        this.c.clear();
        this.c.addAll(r7);
        String[] r8 = new String[r7.size()];
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = this.c.iterator();
        int r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L9;
        Object r3 = r1.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L8;
        r.v();
    L8:
        d r5 = (d) r3;
        r8[r2] = r5.b();
        r0.add(r5.a().getPage());
        r2 = r4;
        goto L4
    L9:
        b r6 = new b(r0);
        this.b.setAdapter(r6);
        this.a.w(this.b, r8);
    }
}
