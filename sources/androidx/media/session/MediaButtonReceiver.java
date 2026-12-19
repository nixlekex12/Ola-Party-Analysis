package androidx.media.session;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.RemoteException;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.util.Log;
import android.view.KeyEvent;
import androidx.core.content.h;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MediaButtonReceiver extends BroadcastReceiver {

    private static class a extends MediaBrowserCompat.b {
        private final Context c;
        private final Intent d;
        private final BroadcastReceiver.PendingResult e;
        private MediaBrowserCompat f;

        a(Context r1, Intent r2, BroadcastReceiver.PendingResult r3) {
            this.c = r1;
            this.d = r2;
            this.e = r3;
        }

        private void e() {
            this.f.b();
            this.e.finish();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.b
        public void a() {
            new MediaControllerCompat(this.c, this.f.c()).a((KeyEvent) this.d.getParcelableExtra("android.intent.extra.KEY_EVENT"));     // Catch: RemoteException -> L4
        L6:
            e();
            return;
        L4:
            e = move-exception;
            Log.e("MediaButtonReceiver", "Failed to create a media controller", e);
            goto L6
        }

        @Override // android.support.v4.media.MediaBrowserCompat.b
        public void b() {
            e();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.b
        public void c() {
            e();
        }

        void f(MediaBrowserCompat r1) {
            this.f = r1;
        }
    }

    public MediaButtonReceiver() {
    }

    private static ComponentName a(Context r3, String r4) {
        PackageManager r0 = r3.getPackageManager();
        Intent r1 = new Intent(r4);
        r1.setPackage(r3.getPackageName());
        List<ResolveInfo> r2 = r0.queryIntentServices(r1, 0);
        if (r2.size() != 1) goto L7;
        ServiceInfo r5 = r2.get(0).serviceInfo;
        return new ComponentName(r5.packageName, r5.name);
    L7:
        if (r2.isEmpty() == false) goto L11;
        return null;
    L11:
        throw new IllegalStateException("Expected 1 service that handles " + r4 + ", found " + r2.size());
    }

    private static void b(Context r2, Intent r3) {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        h.a(r2, r3);
        return;
    L5:
        r2.startService(r3);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r4, Intent r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if ("android.intent.action.MEDIA_BUTTON".equals(r5.getAction()) == true) goto L6;
        return;
    L6:
        if (r5.hasExtra("android.intent.extra.KEY_EVENT") == false) goto L20;
        ComponentName r0 = a(r4, "android.intent.action.MEDIA_BUTTON");
        if (r0 == null) goto L12;
        r5.setComponent(r0);
        b(r4, r5);
        return;
    L12:
        ComponentName r1 = a(r4, "android.media.browse.MediaBrowserService");
        if (r1 == null) goto L17;
        BroadcastReceiver.PendingResult r2 = goAsync();
        Context r6 = r4.getApplicationContext();
        a r3 = new a(r6, r5, r2);
        MediaBrowserCompat r7 = new MediaBrowserCompat(r6, r1, r3, null);
        r3.f(r7);
        r7.a();
        return;
    L17:
        throw new IllegalStateException("Could not find any Service that handles android.intent.action.MEDIA_BUTTON or implements a media browser service.");
    }
}
