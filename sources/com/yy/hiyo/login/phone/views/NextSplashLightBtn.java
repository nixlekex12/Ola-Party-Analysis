package com.yy.hiyo.login.phone.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.login.base.utils.NextBtn;
import com.yy.hiyo.login.phone.windows.w;

/* JADX INFO: loaded from: classes8.dex */
public class NextSplashLightBtn extends YYFrameLayout {
    private NextBtn a;
    private View b;
    private w c;
    private long d;

    class a implements Runnable {
        final /* synthetic */ NextSplashLightBtn a;

        a(NextSplashLightBtn r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            NextSplashLightBtn r0 = this.a;
            NextSplashLightBtn.gc(r0, r0.isEnabled());
        }
    }

    public NextSplashLightBtn(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.d = 1000;
        createView(r3);
    }

    public NextSplashLightBtn(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.d = 1000;
        createView(r1);
    }

    private void createView(Context r2) {
        View.inflate(r2, R.layout.login_next_light_btn, this);
        NextBtn r3 = (NextBtn) findViewById(R.id.btn);
        this.a = r3;
        r3.gc();
        this.b = findViewById(R.id.btn_light);
    }

    static /* synthetic */ void gc(NextSplashLightBtn r0, boolean r1) {
        r0.hc(r1);
    }

    private void hc(boolean r4) {
        if (r4 == true) goto L4;
        w r5 = this.c;
        if (r5 == null) goto L12;
        r5.e();
        this.c = null;
        return;
    L12:
        return;
    L4:
        if (this.c != null) goto L6;
        this.c = w.a(this.b, this.a.getMeasuredWidth(), 3000);
        setNextBtnAnimDuration(this.d);
    L6:
        this.c.e();
        this.c.c();
    }

    public NextBtn getNextBtn() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new a(this));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        w r0 = this.c;
        if (r0 == null) goto L6;
        r0.e();
        this.c = null;
        return;
    }

    @Override // android.view.View
    public void setEnabled(boolean r2) {
        super.setEnabled(r2);
        this.a.setEnabled(r2);
        hc(r2);
    }

    public void setNextBtnAnimDuration(long r2) {
        this.d = r2;
        w r0 = this.c;
        if (r0 == null) goto L6;
        r0.b(r2);
        return;
    }
}
