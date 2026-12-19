package com.yy.sdk.crashreport.file;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Environment;
import com.yy.sdk.crashreport.f;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    private BroadcastReceiver a;
    private boolean b;
    private boolean c;
    private Context d;
    private volatile boolean e;

    class a extends BroadcastReceiver {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r2, Intent r3) {
            f.d("ExternalStorageState", "[startWatchingExternalStorage] onReceive:" + r3.getData());
            b.a(this.a);
        }
    }

    b(Context r1) {
        this.d = r1;
    }

    static /* synthetic */ void a(b r0) {
        r0.e();
    }

    private synchronized void c() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.e == true) goto L6;
        e();     // Catch: Throwable -> L8
        d();     // Catch: Throwable -> L8
        this.e = true;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    private synchronized void d() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.d != null) goto L8;
        f.b("ExternalStorageState", "mContext null when startWatchingExternalStorage");     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        this.a = new a(this);     // Catch: Throwable -> L11
        IntentFilter r0 = new IntentFilter();     // Catch: Throwable -> L11
        r0.addAction("android.intent.action.MEDIA_MOUNTED");     // Catch: Throwable -> L11
        r0.addAction("android.intent.action.MEDIA_REMOVED");     // Catch: Throwable -> L11
        r0.addAction("android.intent.action.MEDIA_EJECT");     // Catch: Throwable -> L11
        r0.addDataScheme("file");     // Catch: Throwable -> L11
        this.d.registerReceiver(this.a, r0);     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    private void e() {
        String r0 = Environment.getExternalStorageState();
        if ("mounted".equals(r0) == false) goto L6;
        this.c = true;
        this.b = true;
        return;
    L6:
        if ("mounted_ro".equals(r0) == false) goto L8;
        this.b = true;
        this.c = false;
        return;
    L8:
        this.c = false;
        this.b = false;
    }

    public boolean b() {
        c();
        if (this.b == true) goto L5;
    L7:
        return false;
    L5:
        if (this.c == false) goto L7;
        return true;
    }
}
