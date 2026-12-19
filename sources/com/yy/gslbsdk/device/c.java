package com.yy.gslbsdk.device;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.yy.gslbsdk.util.e;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private boolean a;
    private final b b;
    private final BroadcastReceiver c;

    class a extends BroadcastReceiver {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r1, Intent r2) {
            if (Objects.equals(r2.getAction(), "android.net.conn.CONNECTIVITY_CHANGE") == true) goto L5;
            return;
        L5:
            if (c.a(this.a) == true) goto L7;
            return;
        L7:
            if (c.b(this.a) == null) goto L12;
            c.b(this.a).a();
            return;
        }
    }

    public interface b {
        void a();
    }

    public c(b r2) {
        this.c = new a(this);
        this.b = r2;
    }

    static /* synthetic */ boolean a(c r0) {
        return r0.a;
    }

    static /* synthetic */ b b(c r0) {
        return r0.b;
    }

    public void c(Context r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (this.a == true) goto L14;
        IntentFilter r0 = new IntentFilter();
        r0.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        r4.registerReceiver(this.c, r0);     // Catch: Exception -> L8
        this.a = true;     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        e.f("NetStatusReceiver", String.format(Locale.US, "register net receiver failed! error: %s", new Object[]{e.getMessage()}));
        return;
    }

    public void d(Context r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.a == false) goto L8;
        r2.unregisterReceiver(this.c);
        this.a = false;
        return;
    }
}
