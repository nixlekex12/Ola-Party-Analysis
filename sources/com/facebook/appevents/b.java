package com.facebook.appevents;

import android.preference.PreferenceManager;
import android.util.Log;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class b {

    @NotNull
    public static final b a = null;
    private static final String b = null;

    @NotNull
    private static final ReentrantReadWriteLock c = null;

    @Nullable
    private static String d;
    private static volatile boolean e;

    static {
        a = new b();
        b = b.class.getSimpleName();
        c = new ReentrantReadWriteLock();
    }

    private b() {
    }

    public static /* synthetic */ void a() {
        e();
    }

    @JvmStatic
    @Nullable
    public static final String b() {
        if (e == true) goto L5;
        Log.w(b, "initStore should have been called before calling setUserID");
        a.c();
    L5:
        ReentrantReadWriteLock r0 = c;
        r0.readLock().lock();
        String r1 = d;     // Catch: Throwable -> L9
        r0.readLock().unlock();
        return r1;
    L9:
        th = move-exception;
        c.readLock().unlock();
        throw th;
    }

    private final void c() {
        if (e == false) goto L5;
        return;
    L5:
        ReentrantReadWriteLock r0 = c;
        r0.writeLock().lock();
    L13:
        th = move-exception;
        c.writeLock().unlock();
        throw th;
    L7:
        if (e == false) goto L10;
        r0.writeLock().unlock();
        return;
    L10:
        d = PreferenceManager.getDefaultSharedPreferences(com.facebook.w.l()).getString("com.facebook.appevents.AnalyticsUserIDStore.userID", null);     // Catch: Throwable -> L13
        e = true;     // Catch: Throwable -> L13
        r0.writeLock().unlock();
    }

    @JvmStatic
    public static final void d() {
        if (e == false) goto L5;
        return;
    L5:
        c0.b.c().execute(new a());
    }

    private static final void e() {
        a.c();
    }
}
