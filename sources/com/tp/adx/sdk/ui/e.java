package com.tp.adx.sdk.ui;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tp.ads.g0;
import com.tp.ads.h0;
import com.tp.adx.open.TPInnerAdListener;
import com.tp.adx.open.TPInnerMediaView;
import com.tp.adx.sdk.InnerSplashMgr;
import com.tp.adx.sdk.common.InnerTaskManager;
import com.tp.adx.sdk.event.InnerSendEventMessage;
import com.tp.vast.VastManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    public ArrayList<View> a;
    public ImageView b;
    public Bitmap c;
    public ImageView d;
    public String e;
    public TPInnerMediaView f;
    public TextView g;
    public ImageView h;
    public d i;
    public com.tp.adx.sdk.ui.a j;
    public LinearLayout k;
    public boolean l;
    public int m;
    public Runnable n;

    public class a implements com.tp.adx.sdk.ui.a.InterfaceC0641a {
        public final /* synthetic */ e a;

        public a(e r1) {
            this.a = r1;
        }

        @Override // com.tp.adx.sdk.ui.a.InterfaceC0641a
        public void a() {
        }

        @Override // com.tp.adx.sdk.ui.a.InterfaceC0641a
        public void a(String r4) {
            d r5 = this.a.i;
            if (r5 == null) goto L17;
            InnerSplashMgr.c r6 = (InnerSplashMgr.c) r5;
            InnerSendEventMessage r0 = r6.a.n;
            if (r0 == null) goto L7;
            r0.sendClickAdStart();
        L7:
            TPInnerAdListener r1 = r6.a.e;
            if (r1 == null) goto L10;
            r1.onAdClicked();
        L10:
            e r2 = r6.a.l;
            if (r2 == null) goto L13;
            r2.c();
        L13:
            h0.a().d(r6.a.d());
            InnerSplashMgr r3 = r6.a;
            g0.b(r3.o, r3.n, VastManager.getVastNetworkMediaUrl(r3.d()));
            InnerSendEventMessage r7 = r6.a.n;
            if (r7 == null) goto L18;
            r7.sendClickAdEnd(1);
            return;
        L18:
            return;
        }

        @Override // com.tp.adx.sdk.ui.a.InterfaceC0641a
        public void a(boolean r1) {
        }

        @Override // com.tp.adx.sdk.ui.a.InterfaceC0641a
        public void b() {
        }

        @Override // com.tp.adx.sdk.ui.a.InterfaceC0641a
        public void c() {
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ e a;

        public class a implements Runnable {
            public final /* synthetic */ b a;

            public a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.a.g.setText(this.a.a.m + "s");
                e r0 = this.a.a;
                if (r0.m <= 0) goto L5;
                r0.a();
                return;
            L5:
                r0.b();
            }
        }

        public b(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            e r0 = this.a;
            if (r0.l == false) goto L5;
            return;
        L5:
            r0.m--;
            InnerTaskManager.getInstance().runOnMainThread(new a(this));
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ e a;

        public c(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.g.setText(this.a.m + "s");
        }
    }

    public interface d {
    }

    public e() {
        this.a = new ArrayList();
        this.b = null;
        this.e = "";
        this.m = 5;
        this.n = new b(this);
    }

    public final void a() {
        InnerTaskManager.getInstance().runOnMainThread(new c(this));
        InnerTaskManager.getInstance().getThreadHandler().postDelayed(this.n, 1000);
    }

    public void b() {
        this.l = true;
        d r0 = this.i;
        if (r0 == null) goto L8;
        InnerSplashMgr.c r1 = (InnerSplashMgr.c) r0;
        r1.a.n.sendCloseAd(0.0f, 0.0f);
        TPInnerAdListener r2 = r1.a.e;
        if (r2 == null) goto L9;
        r2.onAdClosed();
        return;
    L9:
        return;
    }

    public void c() {
        d r0 = this.i;
        if (r0 == null) goto L8;
        InnerSplashMgr.c r1 = (InnerSplashMgr.c) r0;
        r1.a.n.sendCloseAd(0.0f, 0.0f);
        TPInnerAdListener r2 = r1.a.e;
        if (r2 == null) goto L9;
        r2.onAdClosed();
        return;
    L9:
        return;
    }

    public final void d() {
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, -1);
        r0.gravity = 17;
        this.k.addView(this.j, r0);
        this.j.setLoadListener(new a(this));
    }
}
