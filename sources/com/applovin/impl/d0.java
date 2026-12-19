package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
public class d0 extends Dialog {
    private ViewGroup a;
    private AppLovinSdkUtils.Size b;
    private Activity c;
    private RelativeLayout d;

    public d0(ViewGroup r2, AppLovinSdkUtils.Size r3, Activity r4) {
        super(r4, R.style.Theme.Translucent.NoTitleBar);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        requestWindowFeature(1);
    }

    private /* synthetic */ void a(View r1) {
        dismiss();
    }

    public static /* synthetic */ void a(d0 r0, View r1) {
        r0.b(r1);
    }

    private /* synthetic */ void b(View r1) {
        dismiss();
    }

    public static /* synthetic */ void b(d0 r0, View r1) {
        r0.a(r1);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.d.removeView(this.a);
        super.dismiss();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle r4) {
        super.onCreate(r4);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(AppLovinSdkUtils.dpToPx(this.c, this.b.getWidth()), AppLovinSdkUtils.dpToPx(this.c, this.b.getHeight()));
        r1.addRule(13);
        this.a.setLayoutParams(r1);
        int r5 = AppLovinSdkUtils.dpToPx(this.c, 60);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(r5, r5);
        r0.addRule(14);
        r0.addRule(12);
        ImageButton r6 = new ImageButton(this.c);
        r6.setLayoutParams(r0);
        r6.setImageDrawable(this.c.getResources().getDrawable(com.live.party.R.drawable.applovin_ic_x_mark));
        r6.setScaleType(ImageView.ScaleType.FIT_CENTER);
        r6.setColorFilter(-1);
        r6.setBackground(null);
        r6.setOnClickListener(new bw(this));
        RelativeLayout r2 = new RelativeLayout(this.c);
        this.d = r2;
        r2.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.d.setBackgroundColor(Integer.MIN_VALUE);
        this.d.addView(r6);
        this.d.addView(this.a);
        this.d.setOnClickListener(new cw(this));
        setContentView(this.d);
    }
}
