package androidx.work.impl.constraints.trackers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.j;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public abstract class c<T> extends d<T> {
    private static final String h = null;
    private final BroadcastReceiver g;

    class a extends BroadcastReceiver {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r2, Intent r3) {
            if (r3 == null) goto L5;
            this.a.h(r2, r3);
            return;
        }
    }

    static {
        h = j.f("BrdcstRcvrCnstrntTrckr");
    }

    public c(@NonNull Context r1, @NonNull androidx.work.impl.utils.taskexecutor.a r2) {
        super(r1, r2);
        this.g = new a(this);
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public void e() {
        j.c().a(h, String.format("%s: registering receiver", new Object[]{getClass().getSimpleName()}), new Throwable[0]);
        this.b.registerReceiver(this.g, g());
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public void f() {
        j.c().a(h, String.format("%s: unregistering receiver", new Object[]{getClass().getSimpleName()}), new Throwable[0]);
        this.b.unregisterReceiver(this.g);
    }

    public abstract IntentFilter g();

    public abstract void h(Context r1, @NonNull Intent r2);
}
