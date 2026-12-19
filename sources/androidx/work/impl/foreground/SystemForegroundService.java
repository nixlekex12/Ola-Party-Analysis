package androidx.work.impl.foreground;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LifecycleService;
import androidx.work.j;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class SystemForegroundService extends LifecycleService implements androidx.work.impl.foreground.b.InterfaceC0099b {
    private static final String g = null;

    @Nullable
    private static SystemForegroundService h;
    private Handler b;
    private boolean c;
    androidx.work.impl.foreground.b d;
    NotificationManager f;

    class a implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ Notification b;
        final /* synthetic */ int c;
        final /* synthetic */ SystemForegroundService d;

        a(SystemForegroundService r1, int r2, Notification r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Build.VERSION.SDK_INT < 29) goto L5;
            this.d.startForeground(this.a, this.b, this.c);
            return;
        L5:
            this.d.startForeground(this.a, this.b);
        }
    }

    class b implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ Notification b;
        final /* synthetic */ SystemForegroundService c;

        b(SystemForegroundService r1, int r2, Notification r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.f.notify(this.a, this.b);
        }
    }

    class c implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ SystemForegroundService b;

        c(SystemForegroundService r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.f.cancel(this.a);
        }
    }

    static {
        g = j.f("SystemFgService");
        h = null;
    }

    public SystemForegroundService() {
    }

    @MainThread
    private void e() {
        this.b = new Handler(Looper.getMainLooper());
        this.f = (NotificationManager) getApplicationContext().getSystemService(RemoteMessageConst.NOTIFICATION);
        androidx.work.impl.foreground.b r0 = new androidx.work.impl.foreground.b(getApplicationContext());
        this.d = r0;
        r0.m(this);
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0099b
    public void a(int r3, @NonNull Notification r4) {
        this.b.post(new b(this, r3, r4));
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0099b
    public void c(int r3, int r4, @NonNull Notification r5) {
        this.b.post(new a(this, r3, r5, r4));
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0099b
    public void d(int r3) {
        this.b.post(new c(this, r3));
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        h = this;
        e();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.d.k();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(@Nullable Intent r4, int r5, int r6) {
        super.onStartCommand(r4, r5, r6);
        if (this.c == false) goto L5;
        j.c().d(g, "Re-initializing SystemForegroundService after a request to shut-down.", new Throwable[0]);
        this.d.k();
        e();
        this.c = false;
    L5:
        if (r4 == null) goto L9;
        this.d.l(r4);
        return 3;
    L9:
        return 3;
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0099b
    @MainThread
    public void stop() {
        this.c = true;
        j.c().a(g, "All commands completed.", new Throwable[0]);
        if (Build.VERSION.SDK_INT < 26) goto L5;
        stopForeground(true);
    L5:
        h = null;
        stopSelf();
    }
}
