package org.chromium.base;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
public class PowerMonitor {
    private static PowerMonitor b;
    private boolean a;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r1, Intent r2) {
            PowerMonitor.a(r2.getAction().equals("android.intent.action.ACTION_POWER_DISCONNECTED"));
        }
    }

    interface b {
        void a();
    }

    static {
    }

    private PowerMonitor() {
    }

    static /* synthetic */ void a(boolean r0) {
        d(r0);
    }

    public static void b() {
        ThreadUtils.b();
        if (b == null) goto L5;
        return;
    L5:
        Context r0 = c.d();
        b = new PowerMonitor();
        Intent r1 = r0.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (r1 == null) goto L11;
        boolean r3 = false;
        if (r1.getIntExtra("plugged", 0) != 0) goto L10;
        r3 = true;
    L10:
        d(r3);
    L11:
        IntentFilter r2 = new IntentFilter();
        r2.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        r2.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        r0.registerReceiver(new a(), r2);
    }

    @TargetApi(21)
    private static int c() {
        return ((BatteryManager) c.d().getSystemService("batterymanager")).getIntProperty(1);
    }

    private static void d(boolean r1) {
        b.a = r1;
        l.b().a();
    }

    @CalledByNative
    private static int getRemainingBatteryCapacity() {
        if (b != null) goto L6;
        b();
    L6:
        return c();
    }

    @CalledByNative
    private static boolean isBatteryPower() {
        if (b != null) goto L6;
        b();
    L6:
        return b.a;
    }
}
