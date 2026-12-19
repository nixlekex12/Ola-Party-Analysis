package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.NetworkType;
import androidx.work.impl.model.p;
import androidx.work.j;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class ConstraintProxy extends BroadcastReceiver {
    private static final String a = null;

    public static class BatteryChargingProxy extends ConstraintProxy {
        public BatteryChargingProxy() {
        }

        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context r1, Intent r2) {
            super.onReceive(r1, r2);
        }
    }

    public static class BatteryNotLowProxy extends ConstraintProxy {
        public BatteryNotLowProxy() {
        }

        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context r1, Intent r2) {
            super.onReceive(r1, r2);
        }
    }

    public static class NetworkStateProxy extends ConstraintProxy {
        public NetworkStateProxy() {
        }

        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context r1, Intent r2) {
            super.onReceive(r1, r2);
        }
    }

    public static class StorageNotLowProxy extends ConstraintProxy {
        public StorageNotLowProxy() {
        }

        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context r1, Intent r2) {
            super.onReceive(r1, r2);
        }
    }

    static {
        a = j.f("ConstraintProxy");
    }

    ConstraintProxy() {
    }

    static void a(Context r7, List<p> r8) {
        Iterator<p> r9 = r8.iterator();
        boolean r1 = false;
        boolean r2 = false;
        boolean r3 = false;
        boolean r4 = false;
    L4:
        if (r9.hasNext() == false) goto L14;
        androidx.work.b r5 = r9.next().j;
        r1 = r1 | r5.f();
        r2 = r2 | r5.g();
        r3 = r3 | r5.i();
        if (r5.b() == NetworkType.NOT_REQUIRED) goto L8;
        boolean r6 = true;
    L9:
        r4 = r4 | r6;
        if (r1 == false) goto L4;
        if (r2 == false) goto L4;
        if (r3 == false) goto L4;
        if (r4 == false) goto L4;
    L8:
        r6 = false;
    L14:
        r7.sendBroadcast(ConstraintProxyUpdateReceiver.a(r7, r1, r2, r3, r4));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r5, Intent r6) {
        j.c().a(a, String.format("onReceive : %s", new Object[]{r6}), new Throwable[0]);
        r5.startService(b.a(r5));
    }
}
