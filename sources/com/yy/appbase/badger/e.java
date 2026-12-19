package com.yy.appbase.badger;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.badger.impl.f;
import com.yy.appbase.badger.impl.g;
import com.yy.appbase.badger.impl.h;
import com.yy.appbase.badger.impl.i;
import com.yy.appbase.badger.impl.j;
import com.yy.appbase.badger.impl.k;
import com.yy.appbase.badger.impl.l;
import com.yy.appbase.badger.impl.m;
import com.yy.appbase.badger.impl.n;
import com.yy.appbase.badger.impl.p;
import com.yy.appbase.badger.impl.r;
import com.yy.appbase.badger.impl.t;
import com.yy.base.taskexecutor.u;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class e {
    private static final List<Class<? extends a>> a = null;
    private static Reference<Notification> b;
    private static a c;
    private static ComponentName d;

    static {
        LinkedList r0 = new LinkedList();
        a = r0;
        b = null;
        r0.add(com.yy.appbase.badger.impl.a.class);
        r0.add(com.yy.appbase.badger.impl.b.class);
        r0.add(com.yy.appbase.badger.impl.d.class);
        r0.add(g.class);
        r0.add(h.class);
        r0.add(k.class);
        r0.add(com.yy.appbase.badger.impl.c.class);
        r0.add(f.class);
        r0.add(i.class);
        r0.add(j.class);
        r0.add(t.class);
        r0.add(m.class);
        r0.add(r.class);
        r0.add(com.yy.appbase.badger.impl.e.class);
        r0.add(p.class);
        r0.add(n.class);
        r0.add(l.class);
    }

    private e() {
    }

    public static /* synthetic */ void a(Context r0, int r1) {
        g(r0, r1);
    }

    public static void b(final Context r1, final int r2) {
        u.q(new d(r1, r2));
    }

    private static void c(Context r3, int r4) throws ShortcutBadgeException {
        monitor-enter(e.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (c != null) goto L7;
        e(r3);     // Catch: Throwable -> L9 Exception -> L15
    L7:
        c.b(r3, d, r4);     // Catch: Throwable -> L9 Exception -> L15
    L11:
        monitor-exit(e.class);     // Catch: Throwable -> L9
    }

    @Nullable
    public static Notification d() {
        Reference<Notification> r0 = b;
        if (r0 == null) goto L10;
        Notification r1 = r0.get();
        StringBuilder r2 = new StringBuilder();
        r2.append("getCurrentNotification is not null: ");
        if (r1 == null) goto L7;
        boolean r3 = true;
    L8:
        r2.append(r3);
        com.yy.base.logger.m.b("ShortcutBadger", r2.toString(), new Object[0]);
        return r1;
    L7:
        r3 = false;
        goto L8
    L10:
        return null;
    }

    @SuppressLint({"LoopUsage"})
    private static boolean e(Context r5) {
        Intent r0 = r5.getPackageManager().getLaunchIntentForPackage(r5.getPackageName());
        if (r0 != null) goto L6;
        com.yy.base.logger.m.d("ShortcutBadger", "Unable to find launch intent for package " + r5.getPackageName(), new Object[0]);
        return false;
    L6:
        d = r0.getComponent();
        Intent r1 = new Intent("android.intent.action.MAIN");
        r1.addCategory("android.intent.category.HOME");
        List<ResolveInfo> r2 = r5.getPackageManager().queryIntentActivities(r1, 65536);
        if (r2.isEmpty() == true) goto L28;
        i(r5.getPackageManager().resolveActivity(r1, 65536), r2);
        Iterator<ResolveInfo> r3 = r2.iterator();
    L10:
        if (r3.hasNext() == false) goto L28;
        String r4 = r3.next().activityInfo.packageName;
        Iterator<Class<? extends a>> r6 = a.iterator();
    L13:
        if (r6.hasNext() == false) goto L26;
        a r7 = null;
        r7 = r6.next().newInstance();     // Catch: Exception -> L17
    L19:
        if (r7 == null) goto L13;
        if (r7.a().contains(r4) == false) goto L13;
        if (f(r5, r4) == false) goto L26;
        c = r7;
    L17:
        e = move-exception;
        e.printStackTrace();
    L26:
        if (c == null) goto L10;
    L28:
        if (c != null) goto L43;
        String r8 = Build.MANUFACTURER;
        if (r8.equalsIgnoreCase("ZUK") == false) goto L34;
        a r9 = new t();
    L32:
        c = r9;
        return true;
    L34:
        if (r8.equalsIgnoreCase("OPPO") == false) goto L37;
        r9 = new i();
        goto L32
    L37:
        if (r8.equalsIgnoreCase("VIVO") == false) goto L40;
        r9 = new m();
        goto L32
    L40:
        if (r8.equalsIgnoreCase("ZTE") == false) goto L42;
        r9 = new r();
        goto L32
    L42:
        r9 = new com.yy.appbase.badger.impl.d();
        goto L32
    L43:
        return true;
    }

    private static boolean f(Context r1, String r2) {
        if ("com.yandex.launcher".equals(r2) == true) goto L7;
        return true;
    L7:
        return p.d(r1);
    }

    private static /* synthetic */ void g(Context r2, int r3) {
        c(r2, r3);     // Catch: ShortcutBadgeException -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.c("ShortcutBadger", "applyCount error", e, new Object[0]);
    }

    public static void h(@NonNull Notification r1) {
        b = new WeakReference(r1);
    }

    private static void i(ResolveInfo r6, List<ResolveInfo> r7) {
        int r0 = r7.size();
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r0) goto L8;
        if (r7.get(r2).activityInfo.packageName.equals(r6.activityInfo.packageName) == false) goto L7;
        r3 = r2;
    L7:
        r2 = r2 + 1;
        goto L3
    L8:
        Collections.swap(r7, 0, r3);
    }
}
