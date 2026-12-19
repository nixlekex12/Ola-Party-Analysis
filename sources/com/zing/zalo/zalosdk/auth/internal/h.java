package com.zing.zalo.zalosdk.auth.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.zing.zalo.zalosdk.core.helper.AppInfo;
import com.zing.zalo.zalosdk.core.log.Log;

/* JADX INFO: loaded from: classes10.dex */
public class h implements ServiceConnection {
    private final Context a;
    private final Handler b;
    private b c;
    private int d;
    private boolean e;
    private Messenger f;

    class a extends Handler {
        final /* synthetic */ h a;

        a(h r1, Looper r2) {
            this.a = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r2) {
            h.a(this.a, r2);
        }
    }

    public interface b {
        void a(Bundle r1);
    }

    h(Context r2, int r3) {
        Context r0 = r2.getApplicationContext();
        if (r0 == null) goto L6;
        r2 = r0;
    L6:
        this.a = r2;
        this.d = r3;
        this.b = new a(this, Looper.getMainLooper());
    }

    private void a(Bundle r2) {
        if (this.e == false) goto L8;
        this.e = false;
        b r0 = this.c;
        if (r0 == null) goto L9;
        r0.a(r2);
        return;
    L9:
        return;
    }

    private void a(Message r3) {
        if (r3.what == this.d) goto L5;
        return;
    L5:
        if (r3.arg2 != 2) goto L18;
        Bundle r4 = r3.getData();
        if (r4.getInt("com.zing.zalo.platform.result.ERROR_CODE") == 0) goto L9;
        r4 = null;
    L9:
        a(r4);
        this.a.unbindService(this);     // Catch: IllegalArgumentException -> L12
        return;
    L12:
        e = move-exception;
        Log.v(e.toString());
        return;
    }

    static /* synthetic */ void a(h r0, Message r1) {
        r0.a(r1);
    }

    private void b(Bundle r1) {
    }

    private void c() {
        Bundle r0 = new Bundle();
        r0.putString("com.zing.zalo.platform.request.APPLICATION_ID", AppInfo.getAppId(a()));
        b(r0);
        Message r1 = Message.obtain(null, this.d);
        r1.arg1 = 1;
        r1.arg2 = 1;
        r1.setData(r0);
        r1.replyTo = new Messenger(this.b);
        this.f.send(r1);     // Catch: RemoteException -> L5
        return;
    L5:
        a(null);
    }

    protected Context a() {
        return this.a;
    }

    void a(b r1) {
        this.c = r1;
    }

    public boolean b() {
        if (this.e == false) goto L5;
        return false;
    L5:
        Intent r0 = g.a(this.a);
        if (r0 != null) goto L8;
        return false;
    L8:
        this.e = true;
        this.a.bindService(r0, this, 1);
        return true;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName r1, IBinder r2) {
        this.f = new Messenger(r2);
        c();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName r2) {
        this.f = null;
        this.a.unbindService(this);     // Catch: IllegalArgumentException -> L6
    L4:
        a(null);
    }
}
