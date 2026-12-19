package com.yy.game.gamemodule.teamgame.teammatch.ui.widget;

import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a implements BarragePanelView.b {
    private Context a;
    private BarragePanelView b;
    private FrameLayout c;
    private List<String> d;
    private BarragePanelView.b e;
    private long f;
    private boolean g;
    private boolean h;
    private int i;
    private int j;
    private d k;

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.ui.widget.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC0958a implements View.OnClickListener {
        final /* synthetic */ a a;

        ViewOnClickListenerC0958a(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            this.a.g(true);
        }
    }

    class b implements Runnable {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.c(this.a);
        }
    }

    private class c implements d {
        final /* synthetic */ a a;

        private c(a r1) {
            this.a = r1;
        }

        /* synthetic */ c(a r1, ViewOnClickListenerC0958a r2) {
            this(r1);
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.widget.a.d
        public int a(View r2) {
            return w0.j(a.d(this.a)) - (r2.getWidth() * 2);
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.widget.a.d
        public int b(View r1) {
            return r1.getWidth();
        }
    }

    public interface d {
        int a(View r1);

        int b(View r1);
    }

    public a(Context r3) {
        this.d = new ArrayList();
        this.f = 150;
        this.g = false;
        this.h = false;
        this.i = 0;
        this.j = w0.d(10.0f);
        this.k = new c(this, null);
        this.a = r3;
        YYFrameLayout r0 = new YYFrameLayout(r3);
        this.c = r0;
        r0.setOnClickListener(new ViewOnClickListenerC0958a(this));
        this.c.setVisibility(8);
    }

    static /* synthetic */ void c(a r0) {
        r0.e();
    }

    static /* synthetic */ Context d(a r0) {
        return r0.a;
    }

    private void e() {
        BarragePanelView r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setVisibility(4);
        this.c.setVisibility(8);
        this.h = false;
    }

    private void h() {
        BarragePanelView r0 = new BarragePanelView(this.a);
        this.b = r0;
        r0.setQuickMsgs(this.d);
        this.b.setUiCallback(this);
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-2, -2);
        this.c.addView(this.b, r1);
        this.g = false;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.widget.BarragePanelView.b
    public void a() {
        e();
        BarragePanelView.b r0 = this.e;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.widget.BarragePanelView.b
    public void b(String r2, int r3) {
        BarragePanelView.b r0 = this.e;
        if (r0 == null) goto L6;
        r0.b(r2, r3);
        return;
    }

    public View f() {
        return this.c;
    }

    public void g(boolean r13) {
        if (this.b != null) goto L5;
        return;
    L5:
        if (this.h == false) goto L18;
        m.l("BarragePanel", "hide", new Object[0]);
        if (r13 == true) goto L10;
        e();
        return;
    L10:
        if (e0.f() == false) goto L12;
        float r9 = 1.0f;
    L13:
        ScaleAnimation r14 = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, r9, 0, this.b.getArrowCenterTop());
        r14.setDuration(this.f);
        r14.setFillAfter(true);
        r14.setInterpolator(new AccelerateInterpolator());
        this.b.startAnimation(r14);
        this.b.postDelayed(new b(this), this.f);
        return;
    L12:
        r9 = 0.0f;
        goto L13
    }

    public boolean i() {
        return this.h;
    }

    public void j(d r1) {
        this.k = r1;
    }

    public void k(List<String> r2) {
        this.d.clear();
        this.d.addAll(r2);
        this.g = true;
        this.i = 0;
    }

    public void l(BarragePanelView.b r1) {
        this.e = r1;
    }

    public void m(View r18) {
        if (this.k != null) goto L6;
        return;
    L6:
        if (this.b != null) goto L8;
    L9:
        h();
    L10:
        m.l("BarragePanel", "show", new Object[0]);
        this.c.setVisibility(0);
        int r3 = this.k.b(r18);
        int r4 = this.k.a(r18);
        FrameLayout.LayoutParams r5 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        r5.width = r4;
        r5.gravity = 51;
        r5.leftMargin = r3;
        this.b.setLayoutParams(r5);
        int[] r6 = new int[2];
        r18.getLocationOnScreen(r6);
        int r8 = (r6[1] - this.b.getArrowCenterTop()) + (r18.getHeight() / 2);
        if (this.i > 0) goto L13;
        int r9 = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.b.measure(View.MeasureSpec.makeMeasureSpec(r4, Integer.MIN_VALUE), r9);
        this.i = this.b.getMeasuredHeight();
    L13:
        int r7 = w0.g(this.a);
        int r10 = this.i;
        int r11 = this.j;
        if (((r8 + r10) + r11) <= r7) goto L16;
        r8 = (r7 - r10) - r11;
        this.b.setArrowTop((r6[1] - r8) + ((r18.getHeight() - this.b.getArrowHeight()) / 2));
    L16:
        r5.topMargin = r8;
        this.b.setVisibility(0);
        this.h = true;
        if (e0.f() == false) goto L19;
        float r14 = 1.0f;
    L20:
        ScaleAnimation r1 = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, r14, 0, this.b.getArrowCenterTop());
        r1.setDuration(this.f);
        r1.setFillAfter(true);
        r1.setInterpolator(new AccelerateDecelerateInterpolator());
        this.b.startAnimation(r1);
        return;
    L19:
        r14 = 0.0f;
        goto L20
    L8:
        if (this.g == false) goto L10;
        goto L9
    }
}
