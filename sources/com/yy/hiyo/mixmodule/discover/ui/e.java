package com.yy.hiyo.mixmodule.discover.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes8.dex */
public class e extends PopupWindow implements View.OnClickListener {
    private int a;
    private int b;
    private int c;
    private TextView d;
    private TextView f;
    private TextView g;
    private f h;

    class a implements PopupWindow.OnDismissListener {
        final /* synthetic */ Context a;
        final /* synthetic */ e b;

        a(e r1, Context r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            e.f((Activity) this.a, 1.0f);
        }
    }

    class b implements Runnable {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.dismiss();
        }
    }

    public e(Context r1) {
        super(r1);
        a(r1);
    }

    private void a(Context r4) {
        this.a = w0.d(100.0f);
        this.b = w0.d(165.0f);
        this.c = w0.d(5.0f);
        View r0 = LayoutInflater.from(r4).inflate(R.layout.layout_select_sex_pop, null);
        setContentView(r0);
        setBackgroundDrawable(b());
        f((Activity) r4, 0.9f);
        setOutsideTouchable(true);
        setFocusable(true);
        setWidth(this.a);
        setHeight(this.b);
        this.d = (TextView) r0.findViewById(R.id.sex_all);
        this.f = (TextView) r0.findViewById(R.id.sex_woman);
        this.g = (TextView) r0.findViewById(R.id.sex_man);
        this.d.setOnClickListener(this);
        this.f.setOnClickListener(this);
        this.g.setOnClickListener(this);
        setOnDismissListener(new a(this, r4));
    }

    private Drawable b() {
        ShapeDrawable r0 = new ShapeDrawable(new OvalShape());
        r0.getPaint().setColor(0);
        return r0;
    }

    private static Rect c(View r4) {
        int[] r0 = new int[2];
        if (r4 != null) goto L9;
        return null;
    L9:
        r4.getLocationOnScreen(r0);     // Catch: NullPointerException -> L8
        Rect r1 = new Rect();
        int r2 = r0[0];
        r1.left = r2;
        r1.top = r0[1];
        r1.right = r2 + r4.getWidth();
        r1.bottom = r1.top + r4.getHeight();
        return r1;
    L11:
        return null;
    }

    private void d(int r3) {
        e(r3);
        f r0 = this.h;
        if (r0 == null) goto L5;
        r0.a(r3);
    L5:
        u.X(new b(this), 200);
    }

    private void e(int r3) {
        if (this.d.isSelected() == false) goto L6;
        this.d.setSelected(false);
    L6:
        if (this.g.isSelected() == false) goto L9;
        this.g.setSelected(false);
    L9:
        if (this.f.isSelected() == false) goto L12;
        this.f.setSelected(false);
    L12:
        if (r3 != 1) goto L15;
        TextView r4 = this.g;
    L14:
        r4.setSelected(true);
        return;
    L15:
        if (r3 != 0) goto L17;
        r4 = this.f;
        goto L14
    L17:
        r4 = this.d;
        goto L14
    }

    public static void f(Activity r3, float r4) {
        WindowManager.LayoutParams r0 = r3.getWindow().getAttributes();
        r0.alpha = r4;
        if (r4 != 1.0f) goto L5;
        r3.getWindow().clearFlags(2);
    L6:
        r3.getWindow().setAttributes(r0);
        return;
    L5:
        r3.getWindow().addFlags(2);
        goto L6
    }

    public void g(f r1) {
        this.h = r1;
    }

    public void h(View r4, int r5) {
        m.o();
        f((Activity) r4.getContext(), 0.9f);
        Rect r0 = c(r4);
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = this.c;
        int r2 = r0.bottom + r1;
        if (e0.i() == false) goto L8;
        int r3 = 51;
    L9:
        showAtLocation(r4, r3, r1, r2);
        e(r5);
        return;
    L8:
        r3 = 53;
        goto L9
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2 != this.d) goto L7;
        int r3 = 2;
    L5:
        d(r3);
        return;
    L7:
        if (r2 != this.f) goto L10;
        r3 = 0;
        goto L5
    L10:
        if (r2 != this.g) goto L13;
        r3 = 1;
        goto L5
    }
}
