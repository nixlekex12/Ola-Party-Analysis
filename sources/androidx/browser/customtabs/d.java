package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private final android.support.customtabs.b a;
    private final ComponentName b;
    private final Context c;

    class a extends i {
        final /* synthetic */ Context c;

        a(Context r1) {
            this.c = r1;
        }

        @Override // androidx.browser.customtabs.i
        public final void onCustomTabsServiceConnected(@NonNull ComponentName r3, @NonNull d r4) {
            r4.h(0);
            this.c.unbindService(this);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName r1) {
        }
    }

    class b extends android.support.customtabs.a.AbstractBinderC0000a {
        private Handler a;
        final /* synthetic */ androidx.browser.customtabs.c b;
        final /* synthetic */ d c;

        class a implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ Bundle b;
            final /* synthetic */ b c;

            a(b r1, int r2, Bundle r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.c.b.onNavigationEvent(this.a, this.b);
            }
        }

        /* JADX INFO: renamed from: androidx.browser.customtabs.d$b$b, reason: collision with other inner class name */
        class RunnableC0026b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ Bundle b;
            final /* synthetic */ b c;

            RunnableC0026b(b r1, String r2, Bundle r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.c.b.extraCallback(this.a, this.b);
            }
        }

        class c implements Runnable {
            final /* synthetic */ Bundle a;
            final /* synthetic */ b b;

            c(b r1, Bundle r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.b.onMessageChannelReady(this.a);
            }
        }

        /* JADX INFO: renamed from: androidx.browser.customtabs.d$b$d, reason: collision with other inner class name */
        class RunnableC0027d implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ Bundle b;
            final /* synthetic */ b c;

            RunnableC0027d(b r1, String r2, Bundle r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.c.b.onPostMessage(this.a, this.b);
            }
        }

        class e implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ Uri b;
            final /* synthetic */ boolean c;
            final /* synthetic */ Bundle d;
            final /* synthetic */ b f;

            e(b r1, int r2, Uri r3, boolean r4, Bundle r5) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r5;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f.b.onRelationshipValidationResult(this.a, this.b, this.c, this.d);
            }
        }

        class f implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ int b;
            final /* synthetic */ Bundle c;
            final /* synthetic */ b d;

            f(b r1, int r2, int r3, Bundle r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.d.b.onActivityResized(this.a, this.b, this.c);
            }
        }

        b(d r1, androidx.browser.customtabs.c r2) {
            this.c = r1;
            this.b = r2;
            this.a = new Handler(Looper.getMainLooper());
        }

        @Override // android.support.customtabs.a
        public void E(String r3, Bundle r4) throws RemoteException {
            if (this.b != null) goto L5;
            return;
        L5:
            this.a.post(new RunnableC0026b(this, r3, r4));
        }

        @Override // android.support.customtabs.a
        public void T(String r3, Bundle r4) throws RemoteException {
            if (this.b != null) goto L5;
            return;
        L5:
            this.a.post(new RunnableC0027d(this, r3, r4));
        }

        @Override // android.support.customtabs.a
        public void U(Bundle r3) throws RemoteException {
            if (this.b != null) goto L5;
            return;
        L5:
            this.a.post(new c(this, r3));
        }

        @Override // android.support.customtabs.a
        public void V(int r9, Uri r10, boolean r11, @Nullable Bundle r12) throws RemoteException {
            if (this.b != null) goto L5;
            return;
        L5:
            this.a.post(new e(this, r9, r10, r11, r12));
        }

        @Override // android.support.customtabs.a
        public Bundle i(@NonNull String r2, @Nullable Bundle r3) throws RemoteException {
            androidx.browser.customtabs.c r0 = this.b;
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.extraCallbackWithResult(r2, r3);
        }

        @Override // android.support.customtabs.a
        public void s(int r3, int r4, @Nullable Bundle r5) throws RemoteException {
            if (this.b != null) goto L5;
            return;
        L5:
            this.a.post(new f(this, r3, r4, r5));
        }

        @Override // android.support.customtabs.a
        public void v(int r3, Bundle r4) {
            if (this.b != null) goto L5;
            return;
        L5:
            this.a.post(new a(this, r3, r4));
        }
    }

    d(android.support.customtabs.b r1, ComponentName r2, Context r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public static boolean a(@NonNull Context r2, @Nullable String r3, @NonNull i r4) {
        r4.setApplicationContext(r2.getApplicationContext());
        Intent r0 = new Intent("android.support.customtabs.action.CustomTabsService");
        if (TextUtils.isEmpty(r3) == true) goto L6;
        r0.setPackage(r3);
    L6:
        return r2.bindService(r0, r4, 33);
    }

    public static boolean b(@NonNull Context r2, @NonNull String r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        Context r4 = r2.getApplicationContext();
        return a(r4, r3, new a(r4));
    L8:
        return false;
    }

    private android.support.customtabs.a.AbstractBinderC0000a c(@Nullable c r2) {
        return new b(this, r2);
    }

    @Nullable
    public static String d(@NonNull Context r1, @Nullable List<String> r2) {
        return e(r1, r2, false);
    }

    @Nullable
    public static String e(@NonNull Context r4, @Nullable List<String> r5, boolean r6) {
        PackageManager r7 = r4.getPackageManager();
        if (r5 != null) goto L5;
        List<String> r0 = new ArrayList();
    L6:
        Intent r1 = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
        if (r6 == true) goto L14;
        ResolveInfo r8 = r7.resolveActivity(r1, 0);
        if (r8 == null) goto L14;
        String r9 = r8.activityInfo.packageName;
        ArrayList r2 = new ArrayList(r0.size() + 1);
        r2.add(r9);
        if (r5 == null) goto L13;
        r2.addAll(r5);
    L13:
        r0 = r2;
    L14:
        Intent r10 = new Intent("android.support.customtabs.action.CustomTabsService");
        Iterator<String> r11 = r0.iterator();
    L16:
        if (r11.hasNext() == false) goto L21;
        String r3 = r11.next();
        r10.setPackage(r3);
        if (r7.resolveService(r10, 0) == null) goto L16;
        return r3;
    L21:
        if (Build.VERSION.SDK_INT < 30) goto L28;
        Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        return null;
    L28:
        return null;
    L5:
        r0 = r5;
        goto L6
    }

    @Nullable
    private m g(@Nullable c r4, @Nullable PendingIntent r5) {
        android.support.customtabs.a.AbstractBinderC0000a r6 = c(r4);
        if (r5 == null) goto L5;
        Bundle r1 = new Bundle();     // Catch: RemoteException -> L10
        r1.putParcelable("android.support.customtabs.extra.SESSION_ID", r5);     // Catch: RemoteException -> L10
        boolean r2 = this.a.D(r6, r1);     // Catch: RemoteException -> L10
    L6:
        if (r2 == true) goto L9;
        return null;
    L9:
        return new m(this.a, r6, this.b, r5);
    L5:
        r2 = this.a.u(r6);     // Catch: RemoteException -> L10
    L13:
        return null;
    }

    @Nullable
    public m f(@Nullable c r2) {
        return g(r2, null);
    }

    public boolean h(long r2) {
        return this.a.r(r2);
    L4:
        return false;
    }
}
