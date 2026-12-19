package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class LifecycleService extends Service implements n {
    private final b0 a;

    public LifecycleService() {
        this.a = new b0(this);
    }

    @Override // androidx.lifecycle.n
    @NonNull
    public Lifecycle getLifecycle() {
        return this.a.a();
    }

    @Override // android.app.Service
    @Nullable
    @CallSuper
    public IBinder onBind(@NonNull Intent r1) {
        this.a.b();
        return null;
    }

    @Override // android.app.Service
    @CallSuper
    public void onCreate() {
        this.a.c();
        super.onCreate();
    }

    @Override // android.app.Service
    @CallSuper
    public void onDestroy() {
        this.a.d();
        super.onDestroy();
    }

    @Override // android.app.Service
    @CallSuper
    public void onStart(@Nullable Intent r2, int r3) {
        this.a.e();
        super.onStart(r2, r3);
    }

    @Override // android.app.Service
    @CallSuper
    public int onStartCommand(@Nullable Intent r1, int r2, int r3) {
        return super.onStartCommand(r1, r2, r3);
    }
}
