package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.j;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {
    static final String a = null;

    class a implements Runnable {
        final /* synthetic */ Intent a;
        final /* synthetic */ Context b;
        final /* synthetic */ BroadcastReceiver.PendingResult c;
        final /* synthetic */ ConstraintProxyUpdateReceiver d;

        a(ConstraintProxyUpdateReceiver r1, Intent r2, Context r3, BroadcastReceiver.PendingResult r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean r0 = this.a.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);     // Catch: Throwable -> L5
            boolean r1 = this.a.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);     // Catch: Throwable -> L5
            boolean r3 = this.a.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);     // Catch: Throwable -> L5
            boolean r4 = this.a.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);     // Catch: Throwable -> L5
            j.c().a(ConstraintProxyUpdateReceiver.a, String.format("Updating proxies: BatteryNotLowProxy enabled (%s), BatteryChargingProxy enabled (%s), StorageNotLowProxy (%s), NetworkStateProxy enabled (%s)", new Object[]{Boolean.valueOf(r0), Boolean.valueOf(r1), Boolean.valueOf(r3), Boolean.valueOf(r4)}), new Throwable[0]);     // Catch: Throwable -> L5
            androidx.work.impl.utils.f.a(this.b, ConstraintProxy.BatteryNotLowProxy.class, r0);     // Catch: Throwable -> L5
            androidx.work.impl.utils.f.a(this.b, ConstraintProxy.BatteryChargingProxy.class, r1);     // Catch: Throwable -> L5
            androidx.work.impl.utils.f.a(this.b, ConstraintProxy.StorageNotLowProxy.class, r3);     // Catch: Throwable -> L5
            androidx.work.impl.utils.f.a(this.b, ConstraintProxy.NetworkStateProxy.class, r4);     // Catch: Throwable -> L5
            this.c.finish();
            return;
        L5:
            th = move-exception;
            this.c.finish();
            throw th;
        }
    }

    static {
        a = j.f("ConstrntProxyUpdtRecvr");
    }

    public ConstraintProxyUpdateReceiver() {
    }

    public static Intent a(Context r3, boolean r4, boolean r5, boolean r6, boolean r7) {
        Intent r0 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
        r0.setComponent(new ComponentName(r3, ConstraintProxyUpdateReceiver.class));
        r0.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", r4).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", r5).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", r6).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", r7);
        return r0;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NonNull Context r4, @Nullable Intent r5) {
        if (r5 == null) goto L4;
        String r0 = r5.getAction();
    L6:
        if ("androidx.work.impl.background.systemalarm.UpdateProxies".equals(r0) == true) goto L8;
        j.c().a(a, String.format("Ignoring unknown action %s", new Object[]{r0}), new Throwable[0]);
        return;
    L8:
        androidx.work.impl.j.k(r4).p().b(new a(this, r5, r4, goAsync()));
        return;
    L4:
        r0 = null;
        goto L6
    }
}
