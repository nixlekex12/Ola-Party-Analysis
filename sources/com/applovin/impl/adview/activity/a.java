package com.applovin.impl.adview.activity;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.h0;
import com.applovin.impl.n9;
import com.applovin.impl.ob;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.tm;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a implements ServiceConnection {
    private final k a;
    private final t b;
    private final WeakReference c;
    private final AtomicBoolean d;
    private Messenger e;

    /* JADX INFO: renamed from: com.applovin.impl.adview.activity.a$a, reason: collision with other inner class name */
    class C0118a implements AppLovinAdLoadListener {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.applovin.impl.adview.activity.a$a$a, reason: collision with other inner class name */
        class C0119a implements n9.d {
            final /* synthetic */ AppLovinFullscreenActivity a;
            final /* synthetic */ AppLovinAd b;
            final /* synthetic */ b c;
            final /* synthetic */ C0118a d;

            C0119a(C0118a r1, AppLovinFullscreenActivity r2, AppLovinAd r3, b r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // com.applovin.impl.n9.d
            public void a(n9 r2) {
                this.a.setPresenter(r2);
                r2.A();
            }

            @Override // com.applovin.impl.n9.d
            public void a(String r4, Throwable r5) {
                ob.a((com.applovin.impl.sdk.ad.b) this.b, this.c, r4, r5, this.a);
            }
        }

        C0118a(a r1) {
            this.a = r1;
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd r10) {
            AppLovinFullscreenActivity r7 = (AppLovinFullscreenActivity) a.a(this.a).get();
            a.b(this.a);
            boolean r1 = t.a();
            if (r7 == null) goto L7;
            if (r1 == false) goto L6;
            a.b(this.a).a("AppLovinFullscreenActivity", "Presenting ad...");
        L6:
            b r4 = new b(this.a, null);
            n9.a((com.applovin.impl.sdk.ad.b) r10, r4, r4, r4, null, a.c(this.a), r7, new C0119a(this, r7, r10, r4));
            return;
        L7:
            if (r1 == false) goto L11;
            a.b(this.a).b("AppLovinFullscreenActivity", "Unable to present ad, parent activity has been GC'd - " + r10);
            return;
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int r1) {
            a.d(this.a);
        }
    }

    private class b implements AppLovinAdDisplayListener, AppLovinAdClickListener, AppLovinAdVideoPlaybackListener {
        final /* synthetic */ a a;

        private b(a r1) {
            this.a = r1;
        }

        /* synthetic */ b(a r1, C0118a r2) {
            this(r1);
        }

        private void a(Bundle r4, FullscreenAdService.c r5) {
            Message r0 = Message.obtain(null, r5.b());
            if (r4 == null) goto L12;
            r0.setData(r4);
        L12:
            a.e(this.a).send(r0);     // Catch: RemoteException -> L7
            return;
        L7:
            e = move-exception;
            a.b(this.a);
            if (t.a() == false) goto L14;
            a.b(this.a).a("AppLovinFullscreenActivity", "Failed to forward callback (" + r5.b() + ")", e);
            return;
        }

        private void a(FullscreenAdService.c r2) {
            a(null, r2);
        }

        @Override // com.applovin.sdk.AppLovinAdClickListener
        public void adClicked(AppLovinAd r1) {
            a(FullscreenAdService.c.d);
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adDisplayed(AppLovinAd r1) {
            a(FullscreenAdService.c.c);
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adHidden(AppLovinAd r1) {
            a(FullscreenAdService.c.h);
        }

        @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
        public void videoPlaybackBegan(AppLovinAd r1) {
            a(FullscreenAdService.c.f);
        }

        @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
        public void videoPlaybackEnded(AppLovinAd r2, double r3, boolean r5) {
            Bundle r4 = new Bundle();
            r4.putDouble("percent_viewed", r3);
            r4.putBoolean("fully_watched", r5);
            a(r4, FullscreenAdService.c.g);
        }
    }

    private static class c extends Handler {
        private final WeakReference a;

        private c(a r2) {
            this.a = new WeakReference(r2);
        }

        /* synthetic */ c(a r1, C0118a r2) {
            this(r1);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            if (r3.what != FullscreenAdService.c.b.b()) goto L8;
            a r0 = (a) this.a.get();
            if (r0 == null) goto L8;
            a.a(r0, r3.getData().getString("raw_full_ad_response"));
            return;
        L8:
            super.handleMessage(r3);
        }
    }

    public a(AppLovinFullscreenActivity r2, k r3) {
        this.d = new AtomicBoolean();
        this.a = r3;
        this.b = r3.L();
        this.c = new WeakReference(r2);
    }

    static /* synthetic */ WeakReference a(a r0) {
        return r0.c;
    }

    private void a() {
        AppLovinFullscreenActivity r0 = (AppLovinFullscreenActivity) this.c.get();
        if (r0 == null) goto L9;
        if (t.a() == false) goto L7;
        this.b.a("AppLovinFullscreenActivity", "Dismissing...");
    L7:
        r0.dismiss();
        return;
    L9:
        if (t.a() == false) goto L13;
        this.b.b("AppLovinFullscreenActivity", "Unable to dismiss parent Activity");
        return;
    }

    static /* synthetic */ void a(a r0, String r1) {
        r0.a(r1);
    }

    private void a(String r7) {
        JSONObject r0 = new JSONObject(r7);     // Catch: JSONException -> L7
        String r1 = JsonUtils.getString(r0, "zone_id", "");     // Catch: JSONException -> L7
        if (TextUtils.isEmpty(r1) == true) goto L6;
        this.a.l0().a(new tm(r0, h0.a(r1), new C0118a(this), this.a));     // Catch: JSONException -> L7
        return;
    L6:
        throw new IllegalStateException("No zone identifier found in ad response: " + r0);     // Catch: JSONException -> L7
    L7:
        e = move-exception;
        if (t.a() == false) goto L11;
        this.b.a("AppLovinFullscreenActivity", "Unable to process ad: " + r7, e);
    L11:
        a();
    }

    static /* synthetic */ t b(a r0) {
        return r0.b;
    }

    static /* synthetic */ k c(a r0) {
        return r0.a;
    }

    static /* synthetic */ void d(a r0) {
        r0.a();
    }

    static /* synthetic */ Messenger e(a r0) {
        return r0.e;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName r5, IBinder r6) {
        if (this.d.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        if (t.a() == false) goto L7;
        this.b.a("AppLovinFullscreenActivity", "Fullscreen ad service connected to " + r5);
    L7:
        this.e = new Messenger(r6);
        Message r7 = Message.obtain(null, FullscreenAdService.c.b.b());
        r7.replyTo = new Messenger(new c(this, null));
    L13:
        e = move-exception;
        if (t.a() == false) goto L17;
        this.b.a("AppLovinFullscreenActivity", "Failed to send ad request message to FullscreenAdService", e);
    L17:
        a();
        return;
    L9:
        if (t.a() == false) goto L11;
        this.b.a("AppLovinFullscreenActivity", "Requesting ad from FullscreenAdService...");     // Catch: RemoteException -> L13
    L11:
        this.e.send(r7);     // Catch: RemoteException -> L13
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName r4) {
        if (this.d.compareAndSet(true, false) == true) goto L5;
        return;
    L5:
        if (t.a() == false) goto L9;
        this.b.a("AppLovinFullscreenActivity", "FullscreenAdService disconnected from " + r4);
        return;
    }
}
