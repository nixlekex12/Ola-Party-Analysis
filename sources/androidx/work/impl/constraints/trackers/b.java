package androidx.work.impl.constraints.trackers;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.j;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class b extends c<Boolean> {
    private static final String i = null;

    static {
        i = j.f("BatteryNotLowTracker");
    }

    public b(@NonNull Context r1, @NonNull androidx.work.impl.utils.taskexecutor.a r2) {
        super(r1, r2);
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public /* bridge */ /* synthetic */ Object b() {
        return i();
    }

    @Override // androidx.work.impl.constraints.trackers.c
    public IntentFilter g() {
        IntentFilter r0 = new IntentFilter();
        r0.addAction("android.intent.action.BATTERY_OKAY");
        r0.addAction("android.intent.action.BATTERY_LOW");
        return r0;
    }

    @Override // androidx.work.impl.constraints.trackers.c
    public void h(Context r5, @NonNull Intent r6) {
        if (r6.getAction() != null) goto L5;
        return;
    L5:
        j.c().a(i, String.format("Received %s", new Object[]{r6.getAction()}), new Throwable[0]);
        String r7 = r6.getAction();
        r7.hashCode();
        if (r7.equals("android.intent.action.BATTERY_OKAY") == false) goto L8;
        Boolean r8 = Boolean.TRUE;
    L12:
        d(r8);
        return;
    L8:
        if (r7.equals("android.intent.action.BATTERY_LOW") == false) goto L14;
        r8 = Boolean.FALSE;
        goto L12
    }

    public Boolean i() {
        Intent r0 = this.b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        boolean r1 = false;
        if (r0 != null) goto L6;
        j.c().b(i, "getInitialState - null intent received", new Throwable[0]);
        return null;
    L6:
        int r2 = r0.getIntExtra("status", -1);
        float r3 = r0.getIntExtra("level", -1) / r0.getIntExtra("scale", -1);
        if (r2 != 1) goto L9;
    L10:
        r1 = true;
    L12:
        return Boolean.valueOf(r1);
    L9:
        if (r3 <= 0.15f) goto L12;
        goto L10
    }
}
