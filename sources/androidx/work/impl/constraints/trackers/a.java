package androidx.work.impl.constraints.trackers;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.j;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class a extends c<Boolean> {
    private static final String i = null;

    static {
        i = j.f("BatteryChrgTracker");
    }

    public a(@NonNull Context r1, @NonNull androidx.work.impl.utils.taskexecutor.a r2) {
        super(r1, r2);
    }

    private boolean j(Intent r5) {
        if (Build.VERSION.SDK_INT < 23) goto L11;
        int r6 = r5.getIntExtra("status", -1);
        if (r6 != 2) goto L7;
        return true;
    L7:
        if (r6 == 5) goto L15;
    L9:
        return false;
    L15:
        return true;
    L11:
        if (r5.getIntExtra("plugged", 0) == 0) goto L9;
        return true;
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public /* bridge */ /* synthetic */ Object b() {
        return i();
    }

    @Override // androidx.work.impl.constraints.trackers.c
    public IntentFilter g() {
        IntentFilter r0 = new IntentFilter();
        if (Build.VERSION.SDK_INT < 23) goto L5;
        r0.addAction("android.os.action.CHARGING");
        String r1 = "android.os.action.DISCHARGING";
    L6:
        r0.addAction(r1);
        return r0;
    L5:
        r0.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        r1 = "android.intent.action.ACTION_POWER_DISCONNECTED";
        goto L6
    }

    @Override // androidx.work.impl.constraints.trackers.c
    public void h(Context r6, @NonNull Intent r7) {
        String r8 = r7.getAction();
        if (r8 != null) goto L5;
        return;
    L5:
        byte r1 = 1;
        j.c().a(i, String.format("Received %s", new Object[]{r8}), new Throwable[0]);
        switch(r8.hashCode()) {
            case -1886648615: goto L20;
            case -54942926: goto L17;
            case 948344062: goto L13;
            case 1019184907: goto L9;
            default: goto L7;
        };
    L7:
        r1 = -1;
    L23:
        switch(r1) {
            case 0: goto L27;
            case 1: goto L27;
            case 2: goto L25;
            case 3: goto L25;
            default: goto L29;
        };
    L25:
        Boolean r9 = Boolean.TRUE;
    L26:
        d(r9);
        return;
    L27:
        r9 = Boolean.FALSE;
        goto L26
    L29:
        return;
    L9:
        if (r8.equals("android.intent.action.ACTION_POWER_CONNECTED") == false) goto L7;
        r1 = 3;
        goto L23
    L13:
        if (r8.equals("android.os.action.CHARGING") == false) goto L7;
        r1 = 2;
        goto L23
    L17:
        if (r8.equals("android.os.action.DISCHARGING") == true) goto L23;
    L20:
        if (r8.equals("android.intent.action.ACTION_POWER_DISCONNECTED") == false) goto L7;
        r1 = 0;
        goto L23
    }

    public Boolean i() {
        IntentFilter r0 = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        Intent r1 = this.b.registerReceiver(null, r0);
        if (r1 != null) goto L7;
        j.c().b(i, "getInitialState - null intent received", new Throwable[0]);
        return null;
    L7:
        return Boolean.valueOf(j(r1));
    }
}
