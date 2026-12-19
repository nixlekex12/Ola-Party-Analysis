package com.yy.hiyo.emotion.base.container.widget;

import android.content.Context;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class a extends ViewPager {
    private com.yy.hiyo.emotion.base.container.page.d a;
    private int b;

    @Nullable
    private ArrayList<InterfaceC1806a> c;

    /* JADX INFO: renamed from: com.yy.hiyo.emotion.base.container.widget.a$a, reason: collision with other inner class name */
    public interface InterfaceC1806a {
        void u3(@NotNull com.yy.hiyo.emotion.base.container.page.c r1, int r2);
    }

    @SourceDebugExtension
    public static final class b extends ViewPager.SimpleOnPageChangeListener {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r6) {
            ArrayList r0 = a.b(this.a);
            if (r0 == null) goto L11;
            a r1 = this.a;
            Iterator r2 = r0.iterator();
        L6:
            if (r2.hasNext() == false) goto L11;
            InterfaceC1806a r3 = (InterfaceC1806a) r2.next();
            com.yy.hiyo.emotion.base.container.page.d r4 = a.c(r1);
            if (r4 != null) goto L10;
            Intrinsics.x("pageEntityAdapter");
            r4 = null;
        L10:
            com.yy.hiyo.emotion.base.container.page.c r5 = r4.f().get(r6);
            Intrinsics.checkNotNullExpressionValue(r5, "pageEntityAdapter.pageEntityList[position]");
            r3.u3(r5, r6);
        L11:
            a.d(this.a, r6);
        }
    }

    public a(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    public static final /* synthetic */ ArrayList b(a r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.hiyo.emotion.base.container.page.d c(a r0) {
        return r0.a;
    }

    public static final /* synthetic */ void d(a r0, int r1) {
        r0.b = r1;
    }

    public static /* synthetic */ void g(a r0, com.yy.hiyo.emotion.base.container.page.c r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        r0.f(r1, r2);
    }

    public final void e(@NotNull InterfaceC1806a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        if (this.c != null) goto L5;
        this.c = new ArrayList();
    L5:
        ArrayList<InterfaceC1806a> r0 = this.c;
        if (r0 == null) goto L9;
        r0.add(r2);
        return;
    }

    public final void f(@Nullable com.yy.hiyo.emotion.base.container.page.c r4, boolean r5) {
        com.yy.hiyo.emotion.base.container.page.d r0 = this.a;
        com.yy.hiyo.emotion.base.container.page.d r1 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("pageEntityAdapter");
        r0 = null;
    L6:
        if (r0.getCount() > 0) goto L8;
        return;
    L8:
        com.yy.hiyo.emotion.base.container.page.d r2 = this.a;
        if (r2 != null) goto L11;
        Intrinsics.x("pageEntityAdapter");
    L12:
        setCurrentItem(r1.g(r4), r5);
        return;
    L11:
        r1 = r2;
        goto L12
    }

    @Nullable
    public final com.yy.hiyo.emotion.base.container.page.c getCurrentPage() {
        com.yy.hiyo.emotion.base.container.page.d r0 = this.a;
        com.yy.hiyo.emotion.base.container.page.d r2 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("pageEntityAdapter");
        r0 = null;
    L6:
        if (r0.getCount() > 0) goto L8;
        return null;
    L8:
        int r1 = getCurrentItem();
        com.yy.hiyo.emotion.base.container.page.d r3 = this.a;
        if (r3 != null) goto L11;
        Intrinsics.x("pageEntityAdapter");
    L13:
        return r2.d(r1);
    L11:
        r2 = r3;
        goto L13
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final void setAdapter(@NotNull com.yy.hiyo.emotion.base.container.page.d r6) {
        Intrinsics.checkNotNullParameter(r6, "adapter");
        super.setAdapter(r6);
        this.a = r6;
        addOnPageChangeListener(new b(this));
        if ((!r6.f().isEmpty()) == false) goto L10;
        ArrayList<InterfaceC1806a> r0 = this.c;
        if (r0 == null) goto L12;
        Iterator<T> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L13;
        InterfaceC1806a r2 = (InterfaceC1806a) r1.next();
        com.yy.hiyo.emotion.base.container.page.c r3 = r6.f().get(0);
        Intrinsics.checkNotNullExpressionValue(r3, "pageEntity");
        r2.u3(r3, 0);
        goto L8
    L13:
        return;
    L12:
        return;
    }
}
