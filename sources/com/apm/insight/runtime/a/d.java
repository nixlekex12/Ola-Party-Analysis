package com.apm.insight.runtime.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.apm.insight.runtime.p;

/* JADX INFO: loaded from: classes.dex */
class d {
    private int a;

    private class a extends BroadcastReceiver {
        final /* synthetic */ d a;

        private a(d r1) {
            this.a = r1;
        }

        /* synthetic */ a(d r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r3, Intent r4) {
            if ("android.intent.action.BATTERY_CHANGED".equals(r4.getAction()) == false) goto L9;
            int r5 = r4.getIntExtra("level", 0);     // Catch: Throwable -> L6
            d.a(this.a, (int) ((r5 * 100.0f) / r4.getIntExtra("scale", 100)));     // Catch: Throwable -> L6
            return;
        L9:
            return;
        }
    }

    d(final Context r3) {
        p.b().a(new AnonymousClass1(this, r3));
    }

    static /* synthetic */ int a(d r0, int r1) {
        r0.a = r1;
        return r1;
    }

    private void a(Context r4) {
        r4.registerReceiver(new a(this, null), new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }

    static /* synthetic */ void a(d r0, Context r1) {
        r0.a(r1);
    }

    public int a() {
        return this.a;
    }
}
