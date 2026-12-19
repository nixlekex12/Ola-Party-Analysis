package androidx.work.impl.constraints.trackers;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.j;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class h extends c<Boolean> {
    private static final String i = null;

    static {
        i = j.f("StorageNotLowTracker");
    }

    public h(@NonNull Context r1, @NonNull androidx.work.impl.utils.taskexecutor.a r2) {
        super(r1, r2);
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public /* bridge */ /* synthetic */ Object b() {
        return i();
    }

    @Override // androidx.work.impl.constraints.trackers.c
    public IntentFilter g() {
        IntentFilter r0 = new IntentFilter();
        r0.addAction("android.intent.action.DEVICE_STORAGE_OK");
        r0.addAction("android.intent.action.DEVICE_STORAGE_LOW");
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
        if (r7.equals("android.intent.action.DEVICE_STORAGE_LOW") == false) goto L8;
        Boolean r8 = Boolean.FALSE;
    L11:
        d(r8);
        return;
    L8:
        if (r7.equals("android.intent.action.DEVICE_STORAGE_OK") == false) goto L14;
        r8 = Boolean.TRUE;
        goto L11
    }

    public Boolean i() {
        Intent r0 = this.b.registerReceiver(null, g());
        if (r0 == null) goto L17;
        if (r0.getAction() == null) goto L17;
        String r1 = r0.getAction();
        r1.hashCode();
        if (r1.equals("android.intent.action.DEVICE_STORAGE_LOW") == true) goto L15;
        if (r1.equals("android.intent.action.DEVICE_STORAGE_OK") == true) goto L13;
        return null;
    L13:
        return Boolean.TRUE;
    L15:
        return Boolean.FALSE;
    L17:
        return Boolean.TRUE;
    }
}
