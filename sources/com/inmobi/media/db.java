package com.inmobi.media;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class db {

    @NotNull
    public static final db a = null;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    public static volatile Picasso b;

    @NotNull
    public static final Object c = null;

    @NotNull
    public static final List<WeakReference<Context>> d = null;

    @NotNull
    public static final Application.ActivityLifecycleCallbacks e = null;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NotNull Activity r1, @Nullable Bundle r2) {
            Intrinsics.checkNotNullParameter(r1, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NotNull Activity r3) {
            Intrinsics.checkNotNullParameter(r3, "activity");
            Object r0 = db.a();
            monitor-enter(r0);
        L19:
            th = move-exception;
            throw th;
        L5:
            if (db.c() == null) goto L16;
            WeakReference r1 = db.a(db.a, r3);     // Catch: Throwable -> L19
            if (r1 == null) goto L16;
            r3.getApplication().unregisterActivityLifecycleCallbacks(this);     // Catch: Throwable -> L19
            db.b().remove(r1);     // Catch: Throwable -> L19
            if (db.b().isEmpty() == false) goto L16;
            Intrinsics.checkNotNullExpressionValue(db.d(), "TAG");     // Catch: Throwable -> L19
            Objects.toString(db.c());     // Catch: Throwable -> L19
            Picasso r4 = db.c();     // Catch: Throwable -> L19
            if (r4 == null) goto L15;
            r4.shutdown();     // Catch: Throwable -> L19
        L15:
            db.a(null);     // Catch: Throwable -> L19
        L16:
            Unit r5 = Unit.a;     // Catch: Throwable -> L19
            monitor-exit(r0);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NotNull Activity r2, @NotNull Bundle r3) {
            Intrinsics.checkNotNullParameter(r2, "activity");
            Intrinsics.checkNotNullParameter(r3, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
        }
    }

    static {
        a = new db();
        c = new Object();
        d = new ArrayList();
        e = new a();
    }

    public db() {
    }

    public static final /* synthetic */ Object a() {
        return c;
    }

    public static final /* synthetic */ WeakReference a(db r0, Context r1) {
        return r0.b(r1);
    }

    public static final /* synthetic */ void a(Picasso r0) {
        b = r0;
    }

    public static final /* synthetic */ List b() {
        return d;
    }

    public static final /* synthetic */ Picasso c() {
        return b;
    }

    public static final /* synthetic */ String d() {
        return "db";
    }

    @NotNull
    public final Picasso a(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Object r0 = c;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (a.b(r4) != null) goto L7;
        List<WeakReference<Context>> r1 = d;     // Catch: Throwable -> L13
        ArrayList r2 = (ArrayList) r1;     // Catch: Throwable -> L13
        r2.add(new WeakReference(r4));     // Catch: Throwable -> L13
    L7:
        Picasso r3 = b;     // Catch: Throwable -> L13
        if (r3 != null) goto L10;
        r3 = new Picasso.Builder(r4).build();     // Catch: Throwable -> L13
        b = r3;     // Catch: Throwable -> L13
        vc.a(r4, e);     // Catch: Throwable -> L13
    L10:
        monitor-exit(r0);
        Intrinsics.checkNotNullExpressionValue(r3, "synchronized(sAcquisitio…        picasso\n        }");
        return r3;
    }

    @Nullable
    public final Object a(@NotNull InvocationHandler r5) {
        Intrinsics.checkNotNullParameter(r5, "connectionCallbackHandler");
        return Proxy.newProxyInstance(Callback.class.getClassLoader(), new Class[]{Callback.class}, r5);
    L5:
        return null;
    }

    public final WeakReference<Context> b(Context r6) {
        int r0 = ((ArrayList) d).size() - 1;
        if (r0 < 0) goto L14;
        int r1 = 0;
    L5:
        int r2 = r1 + 1;
        ArrayList r3 = (ArrayList) d;
        Context r4 = (Context) ((WeakReference) r3.get(r1)).get();
        if (r4 != null) goto L8;
    L11:
        if (r2 > r0) goto L18;
        r1 = r2;
        goto L5
    L18:
        return null;
    L8:
        if (Intrinsics.c(r4, r6) == false) goto L11;
        return (WeakReference) r3.get(r1);
    L14:
        return null;
    }
}
