package androidx.browser.trusted;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import androidx.annotation.BinderThread;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.RestrictTo;
import androidx.core.app.u0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Locale;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public abstract class TrustedWebActivityService extends Service {
    private NotificationManager a;
    int b;
    private final android.support.customtabs.trusted.b.a c;

    class a extends android.support.customtabs.trusted.b.a {
        final /* synthetic */ TrustedWebActivityService a;

        a(TrustedWebActivityService r1) {
            this.a = r1;
        }

        private void Z() {
            TrustedWebActivityService r0 = this.a;
            if (r0.b != (-1)) goto L6;
            r0.getPackageManager().getPackagesForUid(Binder.getCallingUid());
            this.a.c().load();
            this.a.getPackageManager();
        L6:
            if (this.a.b != Binder.getCallingUid()) goto L9;
            return;
        L9:
            throw new SecurityException("Caller is not verified as Trusted Web Activity provider.");
        }

        @Override // android.support.customtabs.trusted.b
        public Bundle A() {
            Z();
            return this.a.h();
        }

        @Override // android.support.customtabs.trusted.b
        public Bundle I() {
            Z();
            return new l.a(this.a.g()).a();
        }

        @Override // android.support.customtabs.trusted.b
        public int O() {
            Z();
            return this.a.i();
        }

        @Override // android.support.customtabs.trusted.b
        public Bundle P(Bundle r2) {
            Z();
            l.c r3 = l.c.a(r2);
            return new l.e(this.a.d(r3.a)).a();
        }

        @Override // android.support.customtabs.trusted.b
        public void R(Bundle r3) {
            Z();
            l.b r4 = l.b.a(r3);
            this.a.e(r4.a, r4.b);
        }

        @Override // android.support.customtabs.trusted.b
        @RequiresPermission
        public Bundle l(Bundle r5) {
            Z();
            l.d r6 = l.d.a(r5);
            return new l.e(this.a.j(r6.a, r6.b, r6.c, r6.d)).a();
        }

        @Override // android.support.customtabs.trusted.b
        public Bundle z(String r2, Bundle r3, IBinder r4) {
            Z();
            return this.a.f(r2, r3, k.a(r4));
        }
    }

    public TrustedWebActivityService() {
        this.b = -1;
        this.c = new a(this);
    }

    private static String a(String r3) {
        return r3.toLowerCase(Locale.ROOT).replace(' ', '_') + "_channel_id";
    }

    private void b() {
        if (this.a == null) goto L6;
        return;
    L6:
        throw new IllegalStateException("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
    }

    @NonNull
    @BinderThread
    public abstract j c();

    @BinderThread
    public boolean d(@NonNull String r3) {
        b();
        if (u0.d(this).a() == true) goto L7;
        return false;
    L7:
        if (Build.VERSION.SDK_INT >= 26) goto L11;
        return true;
    L11:
        return h.b(this.a, a(r3));
    }

    @BinderThread
    public void e(@NonNull String r2, int r3) {
        b();
        this.a.cancel(r2, r3);
    }

    @Nullable
    @BinderThread
    public Bundle f(@NonNull String r1, @NonNull Bundle r2, @Nullable k r3) {
        return null;
    }

    @NonNull
    @BinderThread
    @RestrictTo
    public Parcelable[] g() {
        b();
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return b.a(this.a);
    L7:
        throw new IllegalStateException("onGetActiveNotifications cannot be called pre-M.");
    }

    @NonNull
    @BinderThread
    public Bundle h() {
        int r0 = i();
        Bundle r1 = new Bundle();
        if (r0 != (-1)) goto L5;
        return r1;
    L5:
        r1.putParcelable("android.support.customtabs.trusted.SMALL_ICON_BITMAP", BitmapFactory.decodeResource(getResources(), r0));
        return r1;
    }

    @BinderThread
    public int i() {
        Bundle r1 = getPackageManager().getServiceInfo(new ComponentName(this, getClass()), TJ.FLAG_FORCESSE3).metaData;     // Catch: PackageManager.NameNotFoundException -> L8
        if (r1 != null) goto L6;
        return -1;
    L6:
        return r1.getInt("android.support.customtabs.trusted.SMALL_ICON", -1);
    L11:
        return -1;
    }

    @BinderThread
    @RequiresPermission
    public boolean j(@NonNull String r4, int r5, @NonNull Notification r6, @NonNull String r7) {
        b();
        if (u0.d(this).a() == true) goto L6;
        return false;
    L6:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        String r0 = a(r7);
        r6 = h.a(this, this.a, r6, r0, r7);
        if (h.b(this.a, r0) == true) goto L10;
        return false;
    L10:
        this.a.notify(r4, r5, r6);
        return true;
    }

    @Override // android.app.Service
    @Nullable
    @MainThread
    public final IBinder onBind(@Nullable Intent r1) {
        return this.c;
    }

    @Override // android.app.Service
    @CallSuper
    @MainThread
    public void onCreate() {
        super.onCreate();
        this.a = (NotificationManager) getSystemService(RemoteMessageConst.NOTIFICATION);
    }

    @Override // android.app.Service
    @MainThread
    public final boolean onUnbind(@Nullable Intent r2) {
        this.b = -1;
        return super.onUnbind(r2);
    }
}
