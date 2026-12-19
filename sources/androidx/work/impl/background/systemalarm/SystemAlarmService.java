package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.annotation.MainThread;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LifecycleService;
import androidx.work.impl.utils.m;
import androidx.work.j;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class SystemAlarmService extends LifecycleService implements e.c {
    private static final String d = null;
    private e b;
    private boolean c;

    static {
        d = j.f("SystemAlarmService");
    }

    public SystemAlarmService() {
    }

    @MainThread
    private void e() {
        e r0 = new e(this);
        this.b = r0;
        r0.m(this);
    }

    @Override // androidx.work.impl.background.systemalarm.e.c
    @MainThread
    public void b() {
        this.c = true;
        j.c().a(d, "All commands completed in dispatcher", new Throwable[0]);
        m.a();
        stopSelf();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        e();
        this.c = false;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.c = true;
        this.b.j();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent r5, int r6, int r7) {
        super.onStartCommand(r5, r6, r7);
        if (this.c == false) goto L5;
        j.c().d(d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
        this.b.j();
        e();
        this.c = false;
    L5:
        if (r5 == null) goto L9;
        this.b.a(r5, r7);
        return 3;
    L9:
        return 3;
    }
}
