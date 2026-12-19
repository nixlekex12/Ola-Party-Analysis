package com.yy.hiyo.mixmodule.feedback;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;

/* JADX INFO: loaded from: classes8.dex */
public class FeedbackWindow extends DefaultWindow {
    private SimpleTitleBar a;
    private k b;
    private r c;
    private boolean d;

    class a implements View.OnClickListener {
        final /* synthetic */ FeedbackWindow a;

        a(FeedbackWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            FeedbackWindow.uc(this.a).m1();
        }
    }

    public FeedbackWindow(Context r5, int r6, r r7, boolean r8) {
        super(r5, r7, "Feedback");
        this.c = r7;
        YYFrameLayout r0 = new YYFrameLayout(r5);
        if (3 != r6) goto L5;
        this.d = true;
    L6:
        wc(r5);
        if (3 == r6) goto L11;
        if (r6 != 1) goto L10;
        r6 = 2;
        goto L11
    L10:
        r6 = 0;
    L11:
        this.b = new k(r5, r6, r7, r8);
        YYScrollView r9 = new YYScrollView(r5);
        r9.addView(this.b);
        r9.setVerticalScrollBarEnabled(false);
        int r10 = x0.d(R.dimen.top_header_height);
        FrameLayout.LayoutParams r11 = new FrameLayout.LayoutParams(-1, r10);
        this.a.setLayoutParams(r11);
        FrameLayout.LayoutParams r12 = new FrameLayout.LayoutParams(-1, -1);
        r12.topMargin = r10;
        r9.setLayoutParams(r12);
        r0.addView(this.a);
        r0.addView(r9);
        r0.setBackgroundColor(x0.b(R.color.bg_img));
        getBarLayer().addView(r0, -1, -1);
        return;
    L5:
        this.d = false;
        goto L6
    }

    static /* synthetic */ r uc(FeedbackWindow r0) {
        return r0.c;
    }

    private void wc(Context r3) {
        SimpleTitleBar r0 = new SimpleTitleBar(r3, null);
        this.a = r0;
        if (this.d == false) goto L5;
        String r4 = "提bug";
    L6:
        r0.setLeftTitle(r4);
        this.a.C3(R.drawable.icon_nav_back, new a(this));
        return;
    L5:
        r4 = x0.k(R.string.feedback_title);
        goto L6
    }

    public void Ac() {
        k r0 = this.b;
        if (r0 == null) goto L6;
        r0.Tc();
        return;
    }

    public void Bc(String r2, String r3) {
        k r0 = this.b;
        if (r0 == null) goto L6;
        r0.Vc(r2, r3);
        return;
    }

    public void Cc(String r2) {
        this.b.Yc(r2);
    }

    public void Ec(String r2) {
        this.b.ad(r2);
    }

    public void Fc(int r2, boolean r3) {
        this.b.bd(r2, r3);
    }

    public void hideProgress() {
        k r0 = this.b;
        if (r0 == null) goto L6;
        r0.hideProgress();
        return;
    }

    public void xc(String r2) {
        this.b.Sc(r2);
    }
}
