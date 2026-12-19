package com.bytedance.adsdk.ugeno.core;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class so {
    private View Jd;
    private int NB;
    private pvs icD;
    Paint pvs;
    private int sUS;
    private AnimatorSet vG;
    private String yiw;

    public so(View r1, pvs r2) {
        this.Jd = r1;
        this.icD = r2;
        this.vG = new AnimatorSet();
        Paint r3 = new Paint();
        this.pvs = r3;
        r3.setAntiAlias(true);
    }

    static /* synthetic */ View pvs(so r0) {
        return r0.Jd;
    }

    public void icD() {
        AnimatorSet r0 = this.vG;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    public void pvs() {
        ArrayList r0 = new ArrayList();
        List<pvs.C0198pvs> r1 = this.icD.vG();
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.size() <= 0) goto L94;
        Iterator<pvs.C0198pvs> r2 = r1.iterator();
    L9:
        if (r2.hasNext() == false) goto L80;
        pvs.C0198pvs r3 = r2.next();
        if (r3 == null) goto L9;
        ObjectAnimator r4 = new ObjectAnimator();
        r4.setDuration(r3.pvs());
        if (TextUtils.equals(r3.NB(), "translateX") == false) goto L17;
        String r5 = "translationX";
    L15:
        r4.setPropertyName(r5);
        r4.setStartDelay(r3.Jd());
        r4.setTarget(this.Jd);
        byte r6 = 0;
        if (TextUtils.equals(r3.NB(), "backgroundColor") == false) goto L23;
        r4.setIntValues(new int[]{(int) r3.sUS(), (int) r3.yiw()});
    L24:
        int r7 = (int) this.icD.icD();
        if (r7 != 0) goto L28;
        r7 = (int) r3.icD();
    L28:
        r4.setRepeatCount(r7);
        if (TextUtils.equals(r3.NB(), "backgroundColor") == false) goto L31;
        r4.setEvaluator(new ArgbEvaluator());
    L31:
        String r8 = this.icD.sUS();
        if (TextUtils.isEmpty(r8) == false) goto L35;
        r8 = r3.vG();
    L35:
        if (TextUtils.equals(r8, "reverse") == false) goto L37;
        r4.setRepeatMode(2);
    L39:
        if (r3.so() == null) goto L44;
        if (r3.so().length <= 0) goto L44;
        r4.setFloatValues(r3.so());
    L44:
        if (TextUtils.equals(r3.NB(), "rotationX") == false) goto L47;
        this.Jd.post(new AnonymousClass1(this));
    L47:
        if (TextUtils.equals(r3.NB(), "ripple") == false) goto L49;
        this.yiw = r3.Wyp();
    L49:
        String r9 = r3.Mxy();
        r9.hashCode();
        switch(r9.hashCode()) {
            case -1354466595: goto L69;
            case -1263948740: goto L65;
            case -1102672091: goto L61;
            case 475910905: goto L57;
            case 1312628413: goto L53;
            default: goto L51;
        };
    L51:
        r6 = -1;
    L71:
        switch(r6) {
            case 0: goto L77;
            case 1: goto L76;
            case 2: goto L74;
            case 3: goto L73;
            case 4: goto L74;
            default: goto L78;
        };
    L73:
        TimeInterpolator r10 = new AccelerateDecelerateInterpolator();
    L75:
        r4.setInterpolator(r10);
        goto L78
    L74:
        r10 = new LinearInterpolator();
        goto L75
    L76:
        r10 = new DecelerateInterpolator();
        goto L75
    L77:
        r10 = new AccelerateInterpolator();
    L78:
        r0.add(r4);
        goto L9
    L53:
        if (r9.equals("standard") == false) goto L51;
        r6 = 4;
        goto L71
    L57:
        if (r9.equals("accelerateDecelerate") == false) goto L51;
        r6 = 3;
        goto L71
    L61:
        if (r9.equals("linear") == false) goto L51;
        r6 = 2;
        goto L71
    L65:
        if (r9.equals("decelerate") == false) goto L51;
        r6 = 1;
        goto L71
    L69:
        if (r9.equals("accelerate") == true) goto L71;
    L37:
        r4.setRepeatMode(1);
        goto L39
    L23:
        r4.setFloatValues(new float[]{r3.sUS(), r3.yiw()});
        goto L24
    L17:
        if (TextUtils.equals(r3.NB(), "translateY") == false) goto L19;
        r5 = "translationY";
        goto L15
    L19:
        r5 = r3.NB();
        goto L15
    L80:
        if (this.icD.Jd() == 0) goto L82;
        this.vG.setDuration(this.icD.Jd());
    L82:
        this.vG.setStartDelay(this.icD.NB());
        if (TextUtils.equals(this.icD.pvs(), "sequentially") == false) goto L85;
        this.vG.playSequentially(r0);
    L86:
        this.vG.start();
        return;
    L85:
        this.vG.playTogether(r0);
        goto L86
    }

    public void pvs(int r1, int r2) {
        this.NB = r1 / 2;
        this.sUS = r2 / 2;
    }

    public void pvs(Canvas r5, IAnimation r6) {
        if (r6.getRipple() != 0.0f) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(this.yiw) == true) goto L12;
        this.pvs.setColor(com.bytedance.adsdk.ugeno.icD.pvs.pvs(this.yiw));     // Catch: Throwable -> L8
        this.pvs.setAlpha(90);     // Catch: Throwable -> L8
        ((ViewGroup) this.Jd.getParent()).setClipChildren(true);     // Catch: Throwable -> L8
        int r0 = this.NB;     // Catch: Throwable -> L8
        int r2 = this.sUS;     // Catch: Throwable -> L8
        r5.drawCircle(r0, r2, (Math.min(r0, r2) * 2) * r6.getRipple(), this.pvs);     // Catch: Throwable -> L8
        return;
    L12:
        return;
    }
}
