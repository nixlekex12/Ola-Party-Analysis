package com.yy.appbase.permission;

import android.app.Activity;
import android.os.Build;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static final d a = null;
    private static com.yy.appbase.permission.source.a.InterfaceC0756a b;
    private static SparseArray<com.yy.appbase.permission.source.b.a> c;

    class a implements com.yy.appbase.permission.source.a.InterfaceC0756a {
        a() {
        }

        @Override // com.yy.appbase.permission.source.a.InterfaceC0756a
        public void a(int r8, com.yy.appbase.permission.source.b.a r9) {
            m.l("AndPermission", "onRegisterCall %s, %s", new Object[]{Integer.valueOf(r8), r9});
            SparseArray r0 = b.a();
            monitor-enter(r0);
            b.a().put(r8, r9);     // Catch: Throwable -> L7
            m.l("AndPermission", "onRegisterCall %s, %s, %s", new Object[]{Integer.valueOf(r8), r9, b.a()});     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.yy.appbase.permission.b$b, reason: collision with other inner class name */
    private static class C0750b implements d {
        private C0750b() {
        }

        /* synthetic */ C0750b(a r1) {
            this();
        }

        @Override // com.yy.appbase.permission.b.d
        public g a(com.yy.appbase.permission.source.b r2) {
            return new com.yy.appbase.permission.c(r2);
        }
    }

    @RequiresApi
    private static class c implements d {
        private c() {
        }

        /* synthetic */ c(a r1) {
            this();
        }

        @Override // com.yy.appbase.permission.b.d
        public g a(com.yy.appbase.permission.source.b r2) {
            return new com.yy.appbase.permission.d(r2);
        }
    }

    private interface d {
        g a(com.yy.appbase.permission.source.b r1);
    }

    static {
        c = new SparseArray(5);
        a r1 = null;
        if (Build.VERSION.SDK_INT < 23) goto L5;
        d r0 = new c(r1);
    L6:
        a = r0;
        b = new a();
        return;
    L5:
        r0 = new C0750b(r1);
        goto L6
    }

    static /* synthetic */ SparseArray a() {
        return c;
    }

    public static boolean b(@NonNull Activity r2, @NonNull String... r3) {
        if (r2 != null) goto L6;
        return false;
    L6:
        return c(new com.yy.appbase.permission.source.a(r2, b), r3);
    }

    private static boolean c(@NonNull com.yy.appbase.permission.source.b r4, @NonNull String... r5) {
        int r0 = r5.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (r4.b(r5[r2]) == false) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public static List<String> d(@NonNull Activity r0, @NonNull String... r1) {
        if (r0 != null) goto L6;
        return null;
    L6:
        return h(r0).e(r1).d();
    }

    public static List<String> e(@NonNull Activity r0, @NonNull String... r1) {
        if (r0 != null) goto L6;
        return null;
    L6:
        return h(r0).e(r1).f();
    }

    public static void f(int r6, @NonNull String[] r7, @NonNull int[] r8) {
        if (d1.g("andPermissionFix", true) == false) goto L8;
        if (r7 != null) goto L6;
        return;
    L6:
        if (r7.length != 0) goto L8;
        return;
    L8:
        SparseArray<com.yy.appbase.permission.source.b.a> r9 = c;
        monitor-enter(r9);
        m.l("AndPermission", "onRequestPermissionsResult %s,  %s, %s", new Object[]{Integer.valueOf(r6), r7, c});     // Catch: Throwable -> L17
        com.yy.appbase.permission.source.b.a r1 = c.get(r6);     // Catch: Throwable -> L17
        if (r1 == null) goto L15;
        r1.b(r7);     // Catch: Throwable -> L17
        if (d1.g("andPermissionFix", true) == false) goto L15;
        c.remove(r6);     // Catch: Throwable -> L17
    L15:
        monitor-exit(r9);     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        throw th;
    }

    @NonNull
    public static j g(@NonNull Activity r3) {
        return new com.yy.appbase.permission.setting.a(new com.yy.appbase.permission.source.a(r3, b));
    }

    @NonNull
    public static g h(@NonNull Activity r3) {
        return a.a(new com.yy.appbase.permission.source.a(r3, b));
    }
}
