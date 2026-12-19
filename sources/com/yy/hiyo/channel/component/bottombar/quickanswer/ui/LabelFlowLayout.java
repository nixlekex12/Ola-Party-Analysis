package com.yy.hiyo.channel.component.bottombar.quickanswer.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes6.dex */
public class LabelFlowLayout extends FlowLayout implements com.yy.hiyo.channel.component.bottombar.quickanswer.ui.a.InterfaceC1266a {
    private com.yy.hiyo.channel.component.bottombar.quickanswer.ui.a c;
    private b d;
    private c f;

    class a implements View.OnClickListener {
        final /* synthetic */ com.yy.hiyo.channel.component.bottombar.quickanswer.ui.b a;
        final /* synthetic */ int b;
        final /* synthetic */ LabelFlowLayout c;

        a(LabelFlowLayout r1, com.yy.hiyo.channel.component.bottombar.quickanswer.ui.b r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            LabelFlowLayout.a(this.c, this.a, this.b);
        }
    }

    public interface b {
        boolean a(View r1, int r2, boolean r3, FlowLayout r4);
    }

    public interface c {
        void onUnableSelect();
    }

    public LabelFlowLayout(Context r1) {
        super(r1);
    }

    public LabelFlowLayout(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public LabelFlowLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    static /* synthetic */ void a(LabelFlowLayout r0, com.yy.hiyo.channel.component.bottombar.quickanswer.ui.b r1, int r2) {
        r0.c(r1, r2);
    }

    private void b() {
        removeAllViews();
        com.yy.hiyo.channel.component.bottombar.quickanswer.ui.a r0 = this.c;
        int r2 = 0;
    L4:
        if (r2 >= r0.a()) goto L12;
        View r3 = r0.e(this, r2, r0.b(r2));
        com.yy.hiyo.channel.component.bottombar.quickanswer.ui.b r4 = new com.yy.hiyo.channel.component.bottombar.quickanswer.ui.b(getContext());
        r3.setDuplicateParentStateEnabled(true);
        if (r3.getLayoutParams() == null) goto L8;
        r4.setLayoutParams(r3.getLayoutParams());
    L8:
        r3.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r4.addView(r3);
        addView(r4);
        if (r0.d().contains(r0.b(r2)) == false) goto L11;
        d(r2, r4);
    L11:
        r3.setClickable(false);
        r4.setOnClickListener(new a(this, r4, r2));
        r2 = r2 + 1;
        goto L4
    }

    private void c(com.yy.hiyo.channel.component.bottombar.quickanswer.ui.b r3, int r4) {
        if (r3.isChecked() == false) goto L5;
        e(r4, r3);
        b r0 = this.d;
        if (r0 == null) goto L19;
        boolean r1 = false;
    L16:
        r0.a(r3, r4, r1, this);
        return;
    L19:
        return;
    L5:
        if (this.c.c() > 0) goto L10;
        c r2 = this.f;
        if (r2 == null) goto L10;
        r2.onUnableSelect();
        return;
    L10:
        d(r4, r3);
        r0 = this.d;
        if (r0 == null) goto L18;
        r1 = true;
        goto L16
    }

    private void d(int r2, com.yy.hiyo.channel.component.bottombar.quickanswer.ui.b r3) {
        r3.setChecked(true);
        this.c.f(r2, r3.getLabelView());
    }

    private void e(int r2, com.yy.hiyo.channel.component.bottombar.quickanswer.ui.b r3) {
        r3.setChecked(false);
        this.c.h(r2, r3.getLabelView());
    }

    public com.yy.hiyo.channel.component.bottombar.quickanswer.ui.a getAdapter() {
        return this.c;
    }

    public void setAdapter(com.yy.hiyo.channel.component.bottombar.quickanswer.ui.a r1) {
        this.c = r1;
        r1.g(this);
        this.c.d().clear();
        b();
    }

    public void setOnLabelClickListener(b r1) {
        this.d = r1;
    }

    public void setOnUnableSelectListener(c r1) {
        this.f = r1;
    }
}
