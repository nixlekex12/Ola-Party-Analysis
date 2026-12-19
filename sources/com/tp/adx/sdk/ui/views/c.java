package com.tp.adx.sdk.ui.views;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tp.adx.open.InnerSdk;
import com.tp.adx.open.TPInnerAdListener;
import com.tp.adx.sdk.event.InnerSendEventMessage;
import com.tp.adx.sdk.ui.InnerWebViewActivity;
import com.tp.adx.sdk.util.JumpUtils;
import com.tp.adx.sdk.util.ResourceUtils;

/* JADX INFO: loaded from: classes4.dex */
public class c extends RelativeLayout {
    public LinearLayout a;
    public LinearLayout b;
    public Button c;
    public Context d;
    public int f;
    public CountDownAnimiView g;
    public TextView h;
    public int i;
    public boolean j;
    public TPInnerAdListener k;
    public InnerSendEventMessage l;
    public boolean m;
    public int n;

    public class a implements View.OnClickListener {
        public final /* synthetic */ Context a;
        public final /* synthetic */ c b;

        public a(c r1, Context r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            this.b.c(this.a, JumpUtils.getJumpPrivacyUrl(r3.getContext()));
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ c a;

        public b(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            this.a.l.sendCloseAd(0.0f, 0.0f);
            TPInnerAdListener r3 = this.a.k;
            if (r3 == null) goto L6;
            r3.onAdClosed();
            return;
        }
    }

    public c(Context r2, TPInnerAdListener r3, InnerSendEventMessage r4) {
        super(r2);
        this.f = 5;
        this.i = 5;
        this.n = -1;
        this.k = r3;
        this.l = r4;
        b(r2);
    }

    public static /* synthetic */ boolean d(c r0, boolean r1) {
        r0.j = r1;
        return r1;
    }

    public final void a() {
        if (this.m == true) goto L7;
        this.l.sendCloseAd(0.0f, 0.0f);
        TPInnerAdListener r0 = this.k;
        if (r0 == null) goto L9;
        r0.onAdClosed();
        return;
    L9:
        return;
    L7:
        this.c.setVisibility(0);
        this.b.setVisibility(8);
    }

    public final void b(Context r4) {
        this.d = r4;
        new Handler(Looper.getMainLooper());
        View.inflate(r4, ResourceUtils.getLayoutIdByName(r4, "tp_innerlayout_native_countdown"), this);
        this.a = (LinearLayout) findViewById(ResourceUtils.getViewIdByName(r4, "tp_innerlayout_render"));
        this.g = (CountDownAnimiView) findViewById(ResourceUtils.getViewIdByName(r4, "tp_innertv_countdown"));
        this.h = (TextView) findViewById(ResourceUtils.getViewIdByName(r4, "tp_innertv_skip"));
        this.b = (LinearLayout) findViewById(ResourceUtils.getViewIdByName(r4, "tp_innerlayout_skip"));
        this.c = (Button) findViewById(ResourceUtils.getViewIdByName(r4, "btn_close_splash"));
        ((TextView) findViewById(ResourceUtils.getViewIdByName(r4, "tp_tv_ad"))).setText(getResources().getString(ResourceUtils.getStringByName(r4, "tp_ad")));
        findViewById(ResourceUtils.getViewIdByName(r4, "tp_layout_ad")).setOnClickListener(new a(this, r4));
        this.c.setOnClickListener(new b(this));
    }

    public final boolean c(Context r3, String r4) {
    L8:
        return false;
    L3:
        if (InnerSdk.isJumpWebViewOutSide() == false) goto L5;
        Intent r0 = new Intent("android.intent.action.VIEW", Uri.parse(r4));     // Catch: Throwable -> L8
        r0.addCategory("android.intent.category.BROWSABLE");     // Catch: Throwable -> L8
    L6:
        r0.setFlags(268435456);     // Catch: Throwable -> L8
        r3.startActivity(r0);     // Catch: Throwable -> L8
        return true;
    L5:
        r0 = new Intent(r3, InnerWebViewActivity.class);     // Catch: Throwable -> L8
        r0.putExtra("inner_adx_url", r4);     // Catch: Throwable -> L8
        goto L6
    }

    public void setClose(boolean r1) {
    }
}
