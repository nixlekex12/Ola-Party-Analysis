package com.tencent.component.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Environment;
import android.os.StatFs;

/* JADX INFO: loaded from: classes4.dex */
public final class j {
    private static int a = -1;
    private static volatile boolean b;
    private static final i<BroadcastReceiver, Void> c = null;
    private static final Object d = null;

    static class a extends i<BroadcastReceiver, Void> {

        /* JADX INFO: renamed from: com.tencent.component.utils.j$a$a, reason: collision with other inner class name */
        class C0616a extends BroadcastReceiver {
            final /* synthetic */ a a;

            C0616a(a r1) {
                this.a = r1;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context r1, Intent r2) {
                j.e();
            }
        }

        a() {
        }

        @Override // com.tencent.component.utils.i
        protected /* bridge */ /* synthetic */ BroadcastReceiver a(Void r1) {
            return c(r1);
        }

        protected BroadcastReceiver c(Void r1) {
            return new C0616a(this);
        }
    }

    static {
        c = new a();
        d = new Object();
    }

    public static long a() {
        if (d(null) == true) goto L12;
        return -1;
    L12:
        StatFs r3 = new StatFs(Environment.getExternalStorageDirectory().getPath());     // Catch: Throwable -> L9
        return ((long) r3.getAvailableBlocks()) * r3.getBlockSize();
    L9:
        th = move-exception;
        d.n("StorageUtils", th);
        return -1;
    }

    private static boolean b(Context r4) {
        int r0 = a;
        if (r0 == (-1)) goto L8;
        if (r0 == 0) goto L15;
        return false;
    L15:
        return true;
    L8:
        int r1 = g();
        if (f(r4) == false) goto L11;
        a = r1;
    L11:
        if (r1 == 0) goto L16;
        return false;
    L16:
        return true;
    }

    private static boolean c(Context r4) {
        int r0 = a;
        if (r0 == (-1)) goto L7;
        if (r0 != 1) goto L13;
        return true;
    L13:
        return false;
    L7:
        int r1 = g();
        if (f(r4) == false) goto L10;
        a = r1;
    L10:
        if (r1 != 1) goto L14;
        return true;
    L14:
        return false;
    }

    public static boolean d(Context r1) {
        if (b(r1) == false) goto L5;
    L8:
        return true;
    L5:
        if (c(r1) == true) goto L8;
        return false;
    }

    static void e() {
        a = g();
    }

    private static boolean f(Context r4) {
        if (b == false) goto L5;
        return true;
    L5:
        if (r4 != null) goto L7;
        return false;
    L7:
        if (r4.getApplicationContext() == null) goto L24;
        i<BroadcastReceiver, Void> r0 = c;
        monitor-enter(r0);
    L18:
        th = move-exception;
        throw th;
    L12:
        if (b == false) goto L15;
        monitor-exit(r0);     // Catch: Throwable -> L18
        return true;
    L15:
        IntentFilter r2 = new IntentFilter();     // Catch: Throwable -> L18
        r2.addAction("android.intent.action.MEDIA_BAD_REMOVAL");     // Catch: Throwable -> L18
        r2.addAction("android.intent.action.MEDIA_EJECT");     // Catch: Throwable -> L18
        r2.addAction("android.intent.action.MEDIA_MOUNTED");     // Catch: Throwable -> L18
        r2.addAction("android.intent.action.MEDIA_REMOVED");     // Catch: Throwable -> L18
        r2.addAction("android.intent.action.MEDIA_UNMOUNTED");     // Catch: Throwable -> L18
        r2.addDataScheme("file");     // Catch: Throwable -> L18
        r4.getApplicationContext().registerReceiver(r0.b(null), r2);     // Catch: Throwable -> L18
        b = true;     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return true;
    L24:
        return false;
    }

    private static int g() {
        String r0 = Environment.getExternalStorageState();
        if ("mounted".equals(r0) == false) goto L7;
        return 0;
    L7:
        if ("mounted_ro".equals(r0) == false) goto L10;
        return 1;
    L10:
        return 2;
    }
}
