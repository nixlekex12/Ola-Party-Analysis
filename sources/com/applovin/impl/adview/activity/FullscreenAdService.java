package com.applovin.impl.adview.activity;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.bc;
import com.applovin.impl.ob;
import com.applovin.impl.sdk.t;
import com.applovin.impl.zp;

/* JADX INFO: loaded from: classes.dex */
public class FullscreenAdService extends Service {

    static /* synthetic */ class a {
    }

    private static class b extends Handler {
        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        @Override // android.os.Handler
        public void handleMessage(Message r6) {
            ob r0 = AppLovinFullscreenActivity.parentInterstitialWrapper;     // Catch: Throwable -> L34
            if (r0 == null) goto L5;
            com.applovin.impl.sdk.ad.b r1 = r0.f();     // Catch: Throwable -> L34
            int r2 = r6.what;     // Catch: Throwable -> L34
            c r3 = c.b;     // Catch: Throwable -> L34
            if (r2 != r3.b()) goto L18;
            Bundle r4 = new Bundle();     // Catch: Throwable -> L34
            r4.putString("raw_full_ad_response", r1.getRawFullResponse());     // Catch: Throwable -> L34
            Message r5 = Message.obtain(null, r3.b());     // Catch: Throwable -> L34
            r5.setData(r4);     // Catch: Throwable -> L34
            r6.replyTo.send(r5);     // Catch: RemoteException -> L15 Throwable -> L34
            goto L45
        L44:
            return;
        L15:
            e = move-exception;
            t.c("FullscreenAdService", "Failed to respond to Fullscreen Activity in another process with ad", e);     // Catch: Throwable -> L34
            return;
        L18:
            if (r6.what != c.c.b()) goto L21;
            bc.a(r0.c(), r1);     // Catch: Throwable -> L34
            return;
        L21:
            if (r6.what != c.d.b()) goto L24;
            bc.a(r0.b(), r1);     // Catch: Throwable -> L34
            return;
        L24:
            if (r6.what != c.f.b()) goto L27;
            bc.a(r0.d(), r1);     // Catch: Throwable -> L34
            return;
        L27:
            if (r6.what != c.g.b()) goto L30;
            Bundle r7 = r6.getData();     // Catch: Throwable -> L34
            bc.a(r0.d(), r1, r7.getDouble("percent_viewed"), r7.getBoolean("fully_watched"));     // Catch: Throwable -> L34
            return;
        L30:
            if (r6.what != c.h.b()) goto L32;
            bc.b(r0.c(), r1);     // Catch: Throwable -> L34
            return;
        L32:
            super.handleMessage(r6);     // Catch: Throwable -> L34
            return;
        L5:
            if (zp.a(1) == true) goto L9;
            super.handleMessage(r6);     // Catch: Throwable -> L34
            return;
        L9:
            throw new RuntimeException("parentWrapper is null for " + r6.what);     // Catch: Throwable -> L34
        }
    }

    public static final enum c extends Enum {
        public static final c b = null;
        public static final c c = null;
        public static final c d = null;
        public static final c f = null;
        public static final c g = null;
        public static final c h = null;
        private static final /* synthetic */ c[] i = null;
        private final int a;

        static {
            b = new c("AD", 0, 0);
            c = new c("AD_DISPLAYED", 1, 1);
            d = new c("AD_CLICKED", 2, 2);
            f = new c("AD_VIDEO_STARTED", 3, 3);
            g = new c("AD_VIDEO_ENDED", 4, 4);
            h = new c("AD_HIDDEN", 5, 5);
            i = a();
        }

        private c(String r1, int r2, int r3) {
            super(r1, r2);
            this.a = r3;
        }

        private static /* synthetic */ c[] a() {
            return new c[]{b, c, d, f, g, h};
        }

        public static c valueOf(String r1) {
            return (c) Enum.valueOf(c.class, r1);
        }

        public static c[] values() {
            return (c[]) i.clone();
        }

        public int b() {
            return this.a;
        }
    }

    public FullscreenAdService() {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r3) {
        return new Messenger(new b(null)).getBinder();
    }
}
