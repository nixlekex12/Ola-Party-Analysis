package com.yy.hiyo.channel.cbase;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.customview.widget.ViewDragHelper;
import androidx.drawerlayout.widget.DrawerLayout;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYDrawerLayout;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.WindowSwipeHelper;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.channel.cbase.view.BeautyFuzzyView;
import com.yy.hiyo.channel.cbase.view.VerticalSlidingLayout;
import com.yy.weight.YYPlaceHolderView;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsChannelDrawerWindow extends AbsChannelWindow {
    private static boolean k = true;
    private final String a;
    public DrawerLayout b;

    @NonNull
    private YYPlaceHolderView c;
    private VerticalSlidingLayout d;
    private BeautyFuzzyView f;
    private BeautyFuzzyView g;
    private BeautyFuzzyView h;
    private float i;
    private final DrawerLayout.e j;

    class a extends DrawerLayout.e {
        final /* synthetic */ AbsChannelDrawerWindow a;

        a(AbsChannelDrawerWindow r1) {
            this.a = r1;
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e, androidx.drawerlayout.widget.DrawerLayout.d
        public void d(View r3, float r4) {
            super.d(r3, r4);
            View r0 = this.a.b.getChildAt(0);
            if (r0 == null) goto L10;
            if (r0 == r3) goto L11;
            float r5 = (-r3.getWidth()) * r4;
            if (e0.i() == false) goto L8;
            r5 = -r5;
        L8:
            r0.setTranslationX(r5);
            r0.invalidate();
            return;
        L11:
            return;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    public interface c {
        void a(BeautyFuzzyView r1, BeautyFuzzyView r2, BeautyFuzzyView r3);
    }

    private class d extends YYDrawerLayout implements WindowSwipeHelper.c {
        final /* synthetic */ AbsChannelDrawerWindow d;

        public d(@NonNull AbsChannelDrawerWindow r1, Context r2) {
            this.d = r1;
            super(r2);
        }

        @Override // com.yy.framework.core.ui.WindowSwipeHelper.c
        public boolean a() {
            return !isDrawerOpen(8388613);
        }
    }

    static {
    }

    public AbsChannelDrawerWindow(Context r1, g0 r2, String r3, boolean r4) {
        super(r1, r2, r3);
        this.a = "AbsChannelDrawerWindow";
        this.j = new a(this);
        wc();
        if (r4 == false) goto L5;
        xc();
        getBaseLayer().addView(this.d);
        Ac();
        Ic();
    L6:
        this.c = new YYPlaceHolderView(r1);
        return;
    L5:
        getBaseLayer().addView(this.b);
        goto L6
    }

    private void Ac() {
        com.yy.appbase.ui.widget.banner.c r0 = new com.yy.appbase.ui.widget.banner.c(getContext());
        r0.a(CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        this.d.setScroller(r0);
    }

    public static boolean Ec(@NonNull DrawerLayout r5, float r6) {
        if (k == true) goto L13;
        return false;
    L13:
        Field r0 = r5.getClass().getSuperclass().getDeclaredField("mRightDragger");     // Catch: Exception -> L10
        if (r0 != null) goto L8;
        return false;
    L8:
        r0.setAccessible(true);     // Catch: Exception -> L10
        ViewDragHelper r1 = (ViewDragHelper) r0.get(r5);     // Catch: Exception -> L10
        Field r3 = r1.getClass().getDeclaredField("mEdgeSize");     // Catch: Exception -> L10
        r3.setAccessible(true);     // Catch: Exception -> L10
        r3.setInt(r1, (int) (w0.i() * r6));     // Catch: Exception -> L10
        Field r7 = r5.getClass().getSuperclass().getDeclaredField("mRightCallback");     // Catch: Exception -> L10
        r7.setAccessible(true);     // Catch: Exception -> L10
        ViewDragHelper.c r8 = (ViewDragHelper.c) r7.get(r5);     // Catch: Exception -> L10
        Field r9 = r8.getClass().getDeclaredField("mPeekRunnable");     // Catch: Exception -> L10
        r9.setAccessible(true);     // Catch: Exception -> L10
        r9.set(r8, new b());     // Catch: Exception -> L10
        return true;
    L10:
        e = move-exception;
        e.printStackTrace();
        k = false;
        return false;
    }

    private void Ic() {
        com.yy.hiyo.channel.cbase.view.e r0 = new com.yy.hiyo.channel.cbase.view.e();
        this.f = new BeautyFuzzyView(getContext());
        this.g = new BeautyFuzzyView(getContext());
        ArrayList r1 = new ArrayList(3);
        r1.add(this.f);
        r1.add(this.b);
        r1.add(this.g);
        r0.b(r1);
        this.d.setOffscreenPageLimit(4);
        this.d.setAdapter(r0);
        this.d.setCurrentItem(1);
        this.d.setOverScrollMode(2);
    }

    private void wc() {
        if (this.b != null) goto L6;
        d r0 = new d(this, getContext());
        this.b = r0;
        r0.addDrawerListener(this.j);
        return;
    }

    private void xc() {
        this.d = new VerticalSlidingLayout(getContext());
    }

    public boolean Bc() {
        DrawerLayout r0 = this.b;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.isDrawerOpen(8388613) == false) goto L10;
        this.b.closeDrawer(8388613);
        return true;
    L10:
        return false;
    }

    public void Cc(c r4) {
        m.l("AbsChannelDrawerWindow", "resetView", new Object[0]);
        com.yy.hiyo.channel.cbase.view.e r0 = new com.yy.hiyo.channel.cbase.view.e();
        this.f = new BeautyFuzzyView(getContext());
        this.g = new BeautyFuzzyView(getContext());
        this.h = new BeautyFuzzyView(getContext());
        ArrayList r1 = new ArrayList(3);
        r1.add(this.f);
        r1.add(this.h);
        r1.add(this.g);
        r0.b(r1);
        this.d.setOffscreenPageLimit(4);
        this.d.setAdapter(r0);
        this.d.setCurrentItem(1);
        r4.a(this.f, this.h, this.g);
    }

    public void Fc() {
        YYPlaceHolderView r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.f() == true) goto L16;
        YYPlaceHolderView r1 = this.c;
        if (r1.getParent() != null) goto L17;
        int r2 = w0.j(com.yy.base.g.b);
        int r3 = (int) (((double) r2) * 0.9d);
        int r4 = w0.d(315.0f);
        if (r3 >= r4) goto L11;
        r3 = r4;
    L11:
        if (r3 <= r2) goto L13;
        r3 = r2 - w0.d(45.0f);
    L13:
        DrawerLayout.LayoutParams r5 = new DrawerLayout.LayoutParams(r3, -1);
        r5.a = 8388613;
        this.b.addView(r1, r5);
        return;
    L17:
        return;
    }

    public void Jc(float r4) {
        if (r4 >= 0.0f) goto L5;
        return;
    L5:
        if (r4 == this.i) goto L12;
        boolean r0 = Ec(this.b, r4);
        if (r0 == false) goto L9;
        this.i = r4;
    L9:
        m.l("AbsChannelDrawerWindow", "updateDrawerTouchPercent " + r4 + ", result: " + r0, new Object[0]);
        return;
    }

    public DrawerLayout getDrawerLayout() {
        return this.b;
    }

    public BeautyFuzzyView getNextFuzzyView() {
        return this.g;
    }

    public BeautyFuzzyView getPreFuzzyView() {
        return this.f;
    }

    public YYPlaceHolderView getRightContainer() {
        return this.c;
    }

    public VerticalSlidingLayout getSlidingLayout() {
        return this.d;
    }

    protected void setCoverSlidingMode(boolean r3) {
        VerticalSlidingLayout r0 = this.d;
        if (r0 == null) goto L9;
        if (r3 == false) goto L6;
        com.yy.hiyo.channel.cbase.view.c r4 = new com.yy.hiyo.channel.cbase.view.c();
    L7:
        r0.S(false, r4, 0);
        return;
    L6:
        r4 = null;
        goto L7
    }

    public void setDrawerLockMode(int r2) {
        DrawerLayout r0 = this.b;
        if (r0 == null) goto L6;
        r0.setDrawerLockMode(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.AbsChannelWindow
    public void setMainPage(com.yy.hiyo.channel.cbase.c r4) {
        View r5 = r4.o();
        if (r5.getParent() != null) goto L6;
        DrawerLayout.LayoutParams r0 = new DrawerLayout.LayoutParams(-1, -1);
        this.b.addView(r5, 0, r0);
        return;
    }
}
