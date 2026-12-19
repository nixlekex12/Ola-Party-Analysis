package com.bytedance.sdk.component.adexpress.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.rCZ;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ShakeAnimationView extends LinearLayout {
    private rCZ Jd;
    private int Mxy;
    private TextView NB;
    private int Wyp;
    private TextView icD;
    private JSONObject kj;
    private TextView pvs;
    private int qh;
    private TextView sUS;
    private LinearLayout so;
    private ImageView vG;
    private pvs yiw;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ ShakeAnimationView pvs;

        AnonymousClass1(ShakeAnimationView r1) {
            this.pvs = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ShakeAnimationView.pvs(this.pvs) == null) goto L6;
            final RotateAnimation r0 = new RotateAnimation(-14.0f, 14.0f, 1, 0.9f, 1, 0.9f);
            r0.setInterpolator(new icD(null));
            r0.setDuration(1000);
            r0.setAnimationListener(new AnimationAnimationListenerC02101(this, r0));
            ShakeAnimationView.pvs(this.pvs).startAnimation(r0);
            return;
        }
    }

    private static class icD implements Interpolator {
        private icD() {
        }

        /* synthetic */ icD(AnonymousClass1 r1) {
            this();
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float r3) {
            if (r3 > 0.25f) goto L7;
            return (r3 * (-2.0f)) + 0.5f;
        L7:
            if (r3 > 0.5f) goto L11;
            return (r3 * 4.0f) - 1.0f;
        L11:
            if (r3 > 0.75f) goto L15;
            return (r3 * (-4.0f)) + 3.0f;
        L15:
            return (r3 * 2.0f) - 1.5f;
        }
    }

    public interface pvs {
    }

    public ShakeAnimationView(Context r1, View r2, int r3, int r4, int r5, JSONObject r6) {
        super(r1);
        this.Mxy = r3;
        this.Wyp = r4;
        this.qh = r5;
        this.kj = r6;
        pvs(r1, r2);
    }

    static /* synthetic */ ImageView pvs(ShakeAnimationView r0) {
        return r0.vG;
    }

    public LinearLayout getShakeLayout() {
        return this.so;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown() == true) goto L5;
        return;
    L5:
        if (this.Jd != null) goto L7;
        this.Jd = new rCZ(getContext().getApplicationContext(), 1);
    L7:
        new AnonymousClass2(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r1) {
    }

    public void pvs() {
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this, "alpha", new float[]{0.0f, 1.0f});
        r0.setDuration(300);
        r0.start();
        postDelayed(new AnonymousClass1(this), 500);
    }

    protected void pvs(Context r1, View r2) {
        addView(r2);
        this.so = (LinearLayout) findViewById(2097610727);
        this.vG = (ImageView) findViewById(2097610725);
        this.pvs = (TextView) findViewById(2097610724);
        this.icD = (TextView) findViewById(2097610726);
        this.NB = (TextView) findViewById(2097610723);
        this.sUS = (TextView) findViewById(2097610728);
        GradientDrawable r3 = new GradientDrawable();
        r3.setShape(1);
        r3.setColor(Color.parseColor("#57000000"));
        this.so.setBackground(r3);
    }

    public void setOnShakeViewListener(pvs r1) {
        this.yiw = r1;
    }

    public void setShakeText(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        this.NB.setVisibility(8);
        this.sUS.setVisibility(8);
        return;
    L6:
        this.NB.setText(r2);
    }
}
