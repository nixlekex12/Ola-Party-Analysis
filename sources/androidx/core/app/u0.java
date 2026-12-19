package androidx.core.app;

import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class u0 {
    private static final Object c = null;

    @GuardedBy
    private static String d;

    @GuardedBy
    private static Set<String> e;
    private static final Object f = null;

    @GuardedBy
    private static c g;
    private final Context a;
    private final NotificationManager b;

    private static class a implements d {
        final String a;
        final int b;
        final String c;
        final Notification d;

        a(String r1, int r2, String r3, Notification r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // androidx.core.app.u0.d
        public void a(android.support.v4.app.a r5) throws RemoteException {
            r5.w(this.a, this.b, this.c, this.d);
        }

        @NonNull
        public String toString() {
            return "NotifyTask[packageName:" + this.a + ", id:" + this.b + ", tag:" + this.c + "]";
        }
    }

    private static class b {
        final ComponentName a;
        final IBinder b;

        b(ComponentName r1, IBinder r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    private static class c implements Handler.Callback, ServiceConnection {
        private final Context a;
        private final HandlerThread b;
        private final Handler c;
        private final Map<ComponentName, a> d;
        private Set<String> f;

        private static class a {
            final ComponentName a;
            boolean b;
            android.support.v4.app.a c;
            ArrayDeque<d> d;
            int e;

            a(ComponentName r2) {
                this.d = new ArrayDeque();
                this.e = 0;
                this.a = r2;
            }
        }

        c(Context r4) {
            this.d = new HashMap();
            this.f = new HashSet();
            this.a = r4;
            com.yy.base.taskexecutor.hook.b r5 = new com.yy.base.taskexecutor.hook.b("NotificationManagerCompat", "\u200bandroidx.core.app.NotificationManagerCompat$SideChannelManager", "androidx.core.app.NotificationManagerCompat$SideChannelManager#<init>");
            this.b = r5;
            com.yy.base.taskexecutor.hook.f.h(r5, "\u200bandroidx.core.app.NotificationManagerCompat$SideChannelManager").start();
            this.c = new Handler(r5.getLooper(), this);
        }

        private boolean a(a r4) {
            if (r4.b == false) goto L6;
            return true;
        L6:
            boolean r0 = this.a.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(r4.a), this, 33);
            r4.b = r0;
            if (r0 == false) goto L9;
            r4.e = 0;
        L11:
            return r4.b;
        L9:
            Log.w("NotifManCompat", "Unable to bind to listener " + r4.a);
            this.a.unbindService(this);
            goto L11
        }

        private void b(a r2) {
            if (r2.b == false) goto L5;
            this.a.unbindService(this);
            r2.b = false;
        L5:
            r2.c = null;
        }

        private void c(d r4) {
            j();
            Iterator<a> r0 = this.d.values().iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            a r1 = r0.next();
            r1.d.add(r4);
            g(r1);
            goto L4
        }

        private void d(ComponentName r2) {
            a r3 = this.d.get(r2);
            if (r3 == null) goto L6;
            g(r3);
            return;
        }

        private void e(ComponentName r2, IBinder r3) {
            a r4 = this.d.get(r2);
            if (r4 == null) goto L6;
            r4.c = android.support.v4.app.a.AbstractBinderC0008a.Z(r3);
            r4.e = 0;
            g(r4);
            return;
        }

        private void f(ComponentName r2) {
            a r3 = this.d.get(r2);
            if (r3 == null) goto L6;
            b(r3);
            return;
        }

        private void g(a r5) {
            Log.isLoggable("NotifManCompat", 3);
            if (r5.d.isEmpty() == false) goto L6;
            return;
        L6:
            if (a(r5) == true) goto L8;
        L22:
            i(r5);
            return;
        L8:
            if (r5.c == null) goto L22;
        L10:
            d r2 = r5.d.peek();
            if (r2 == null) goto L19;
            Log.isLoggable("NotifManCompat", 3);     // Catch: RemoteException -> L15 DeadObjectException -> L17
            r2.a(r5.c);     // Catch: RemoteException -> L15 DeadObjectException -> L17
            r5.d.remove();     // Catch: RemoteException -> L15 DeadObjectException -> L17
        L17:
            Log.isLoggable("NotifManCompat", 3);
        L15:
            e = move-exception;
            Log.w("NotifManCompat", "RemoteException communicating with " + r5.a, e);
        L19:
            if (r5.d.isEmpty() == true) goto L28;
            i(r5);
            return;
        }

        private void i(a r6) {
            if (this.c.hasMessages(3, r6.a) == false) goto L5;
            return;
        L5:
            int r0 = r6.e + 1;
            r6.e = r0;
            if (r0 <= 6) goto L9;
            Log.w("NotifManCompat", "Giving up on delivering " + r6.d.size() + " tasks to " + r6.a + " after " + r6.e + " retries");
            r6.d.clear();
            return;
        L9:
            Log.isLoggable("NotifManCompat", 3);
            this.c.sendMessageDelayed(this.c.obtainMessage(3, r6.a), (1 << (r0 - 1)) * 1000);
        }

        private void j() {
            Set<String> r0 = u0.e(this.a);
            if (r0.equals(this.f) == false) goto L5;
            return;
        L5:
            this.f = r0;
            List<ResolveInfo> r1 = this.a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet r2 = new HashSet();
            Iterator<ResolveInfo> r3 = r1.iterator();
        L7:
            if (r3.hasNext() == false) goto L15;
            ResolveInfo r4 = r3.next();
            if (r0.contains(r4.serviceInfo.packageName) == false) goto L7;
            ServiceInfo r6 = r4.serviceInfo;
            ComponentName r5 = new ComponentName(r6.packageName, r6.name);
            if (r4.serviceInfo.permission != null) goto L13;
            r2.add(r5);
            goto L7
        L13:
            Log.w("NotifManCompat", "Permission present on component " + r5 + ", not adding listener record.");
            goto L7
        L15:
            Iterator r7 = r2.iterator();
        L17:
            if (r7.hasNext() == false) goto L21;
            ComponentName r8 = (ComponentName) r7.next();
            if (this.d.containsKey(r8) == true) goto L17;
            Log.isLoggable("NotifManCompat", 3);
            this.d.put(r8, new a(r8));
            goto L17
        L21:
            Iterator<Map.Entry<ComponentName, a>> r9 = this.d.entrySet().iterator();
        L23:
            if (r9.hasNext() == false) goto L27;
            Map.Entry<ComponentName, a> r10 = r9.next();
            if (r2.contains(r10.getKey()) == true) goto L23;
            Log.isLoggable("NotifManCompat", 3);
            b(r10.getValue());
            r9.remove();
            goto L23
        }

        public void h(d r3) {
            this.c.obtainMessage(0, r3).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r4) {
            int r0 = r4.what;
            if (r0 == 0) goto L17;
            if (r0 != 1) goto L6;
            b r5 = (b) r4.obj;
            e(r5.a, r5.b);
            return true;
        L6:
            if (r0 != 2) goto L8;
            f((ComponentName) r4.obj);
            return true;
        L8:
            if (r0 == 3) goto L11;
            return false;
        L11:
            d((ComponentName) r4.obj);
            return true;
        L17:
            c((d) r4.obj);
            return true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName r4, IBinder r5) {
            Log.isLoggable("NotifManCompat", 3);
            this.c.obtainMessage(1, new b(r4, r5)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName r3) {
            Log.isLoggable("NotifManCompat", 3);
            this.c.obtainMessage(2, r3).sendToTarget();
        }
    }

    private interface d {
        void a(android.support.v4.app.a r1) throws RemoteException;
    }

    static {
        c = new Object();
        e = new HashSet();
        f = new Object();
    }

    private u0(Context r2) {
        this.a = r2;
        this.b = (NotificationManager) r2.getSystemService(RemoteMessageConst.NOTIFICATION);
    }

    @NonNull
    public static u0 d(@NonNull Context r1) {
        return new u0(r1);
    }

    @NonNull
    public static Set<String> e(@NonNull Context r6) {
        String r7 = Settings.Secure.getString(r6.getContentResolver(), "enabled_notification_listeners");
        Object r0 = c;
        monitor-enter(r0);
        if (r7 != null) goto L20;
    L14:
        Set<String> r8 = e;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r8;
    L17:
        th = move-exception;
        throw th;
    L20:
        if (r7.equals(d) == true) goto L14;
        String[] r1 = r7.split(":", -1);     // Catch: Throwable -> L17
        HashSet r2 = new HashSet(r1.length);     // Catch: Throwable -> L17
        int r3 = r1.length;     // Catch: Throwable -> L17
        int r4 = 0;
    L8:
        if (r4 >= r3) goto L13;
        ComponentName r5 = ComponentName.unflattenFromString(r1[r4]);     // Catch: Throwable -> L17
        if (r5 == null) goto L12;
        r2.add(r5.getPackageName());     // Catch: Throwable -> L17
    L12:
        r4 = r4 + 1;     // Catch: Throwable -> L17
        goto L8
    L13:
        e = r2;     // Catch: Throwable -> L17
        d = r7;     // Catch: Throwable -> L17
        goto L14
    }

    private void h(d r4) {
        Object r0 = f;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (g != null) goto L7;
        g = new c(this.a.getApplicationContext());     // Catch: Throwable -> L10
    L7:
        g.h(r4);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
    }

    private static boolean i(Notification r1) {
        Bundle r2 = NotificationCompat.a(r1);
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if (r2.getBoolean("android.support.useSideChannel") == false) goto L7;
        return true;
    }

    public boolean a() {
        if (Build.VERSION.SDK_INT >= 24) goto L5;
        AppOpsManager r0 = (AppOpsManager) this.a.getSystemService("appops");
        ApplicationInfo r1 = this.a.getApplicationInfo();
        String r2 = this.a.getApplicationContext().getPackageName();
        int r3 = r1.uid;
        Class<?> r4 = Class.forName(AppOpsManager.class.getName());     // Catch: Throwable -> L12
        Class<?> r8 = Integer.TYPE;     // Catch: Throwable -> L12
        if (((Integer) r4.getMethod("checkOpNoThrow", new Class[]{r8, r8, String.class}).invoke(r0, new Object[]{Integer.valueOf(((Integer) r4.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(r3), r2})).intValue() == 0) goto L15;
        return false;
    L15:
        return true;
    L16:
        return true;
    L5:
        return t0.a(this.b);
    }

    public void b(int r2) {
        c(null, r2);
    }

    public void c(@Nullable String r2, int r3) {
        this.b.cancel(r2, r3);
    }

    @RequiresPermission
    public void f(int r2, @NonNull Notification r3) {
        g(null, r2, r3);
    }

    @RequiresPermission
    public void g(@Nullable String r3, int r4, @NonNull Notification r5) {
        if (i(r5) == false) goto L5;
        h(new a(this.a.getPackageName(), r4, r3, r5));
        this.b.cancel(r3, r4);
        return;
    L5:
        this.b.notify(r3, r4, r5);
    }
}
