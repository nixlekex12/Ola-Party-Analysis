package com.inmobi.media;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.UiThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class y0 {

    @NotNull
    public static final y0 a = null;

    @Nullable
    public static HashSet<b> b;
    public static boolean c;

    public static final class a extends Handler {
        public boolean a;

        public a(@NotNull Looper r2) {
            Intrinsics.checkNotNullParameter(r2, "looper");
            super(r2);
            this.a = true;
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            if (y0.a() == false) goto L5;
            return;
        L5:
            int r4 = r3.what;
            if (r4 != 1001) goto L12;
            if (this.a == false) goto L12;
            boolean r5 = false;
        L10:
            this.a = r5;
            y0.a(y0.a, r5);
            Intrinsics.checkNotNullExpressionValue(y0.b(), "TAG");
            return;
        L12:
            if (r4 == 1002) goto L14;
            return;
        L14:
            if (this.a == true) goto L18;
            r5 = true;
            goto L10
        }
    }

    public interface b {
        @UiThread
        void a(boolean r1);
    }

    public static final class c implements Application.ActivityLifecycleCallbacks {

        @NotNull
        public final Handler a;

        @Nullable
        public WeakReference<Activity> b;
        public final /* synthetic */ Context c;

        public c(Context r3) {
            this.c = r3;
            Looper r0 = Looper.getMainLooper();
            Intrinsics.checkNotNullExpressionValue(r0, "getMainLooper()");
            this.a = new a(r0);
        }

        public static final void a(Context r2, c r3) {
            Intrinsics.checkNotNullParameter(r2, "$context");
            Intrinsics.checkNotNullParameter(r3, "this$0");
            if ((!y0.a(y0.a, r2)) == true) goto L5;
            return;
        L5:
            if (r3.b != null) goto L9;
            r3.a.sendEmptyMessageDelayed(1001, 3000);
            return;
        }

        public final void a(Activity r2) {
            WeakReference<Activity> r0 = this.b;
            if (r0 != null) goto L5;
            Activity r1 = null;
        L7:
            if (Intrinsics.c(r1, r2) == true) goto L9;
            this.b = new WeakReference(r2);
        L9:
            this.a.removeMessages(1001);
            this.a.sendEmptyMessage(1002);
            return;
        L5:
            r1 = r0.get();
            goto L7
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NotNull Activity r1, @Nullable Bundle r2) {
            Intrinsics.checkNotNullParameter(r1, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
            a(r2);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NotNull Activity r2, @NotNull Bundle r3) {
            Intrinsics.checkNotNullParameter(r2, "activity");
            Intrinsics.checkNotNullParameter(r3, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
            a(r2);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NotNull Activity r4) {
            Intrinsics.checkNotNullParameter(r4, "activity");
            WeakReference<Activity> r0 = this.b;
            if (r0 != null) goto L5;
            Activity r1 = null;
        L7:
            if (Intrinsics.c(r1, r4) == false) goto L10;
            this.a.sendEmptyMessageDelayed(1001, 3000);
            return;
        L10:
            if (this.b != null) goto L14;
            final Context r5 = this.c;
            vc.a(new lm(r5, this));
            return;
        L14:
            return;
        L5:
            r1 = r0.get();
            goto L7
        }
    }

    static {
        a = new y0();
    }

    public y0() {
    }

    public static final void a(y0 r3, boolean r4) {
        r3.getClass();
        if (vc.d() == null) goto L16;
        HashSet<b> r5 = b;
        if (r5 == null) goto L23;
        Iterator<T> r6 = r5.iterator();
    L10:
        if (r6.hasNext() == false) goto L24;
        ((b) r6.next()).a(r4);     // Catch: Exception -> L14
    L14:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("y0", "TAG");
        Intrinsics.o("SDK encountered an unexpected error in handling focus change event; ", e.getMessage());
        goto L10
    L24:
        return;
    L23:
        return;
    }

    public static final /* synthetic */ boolean a() {
        return c;
    }

    public static final boolean a(y0 r4, Context r5) {
        r4.getClass();
        Object r1 = r5.getSystemService("activity");     // Catch: Exception -> L23
        if (r1 == null) goto L22;
        List<ActivityManager.RunningAppProcessInfo> r2 = ((ActivityManager) r1).getRunningAppProcesses();     // Catch: Exception -> L23
        if (r2 != null) goto L8;
    L11:
        boolean r3 = true;
    L12:
        if (r3 == true) goto L25;
        String r6 = r5.getPackageName();     // Catch: Exception -> L23
        Iterator<ActivityManager.RunningAppProcessInfo> r7 = r2.iterator();     // Catch: Exception -> L23
    L15:
        if (r7.hasNext() == false) goto L25;
        ActivityManager.RunningAppProcessInfo r8 = r7.next();     // Catch: Exception -> L23
        if (r6.equals(r8.processName) == false) goto L15;
        if (r8.importance != 100) goto L25;
        return true;
    L25:
        return false;
    L8:
        if (r2.isEmpty() == true) goto L11;
        r3 = false;
        goto L12
    L22:
        throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");     // Catch: Exception -> L23
    L23:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("y0", "TAG");
        Intrinsics.o("exception in checkIfAppInBackgroundAndTriggerFocusChange: ", e.getMessage());
        goto L25
    }

    public static final /* synthetic */ String b() {
        return "y0";
    }

    @UiThread
    public final void a(@NotNull Context r3, @NotNull b r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "listener");
        if (b != null) goto L12;
        b = new LinkedHashSet();
        Context r0 = r3.getApplicationContext();
        if ((r0 instanceof Application) == false) goto L7;
        Application r1 = (Application) r0;
    L8:
        if (r1 == null) goto L12;
        r1.registerActivityLifecycleCallbacks(new c(r3));     // Catch: Throwable -> L11
        goto L12
    L7:
        r1 = null;
    L12:
        HashSet<b> r5 = b;
        if (r5 == null) goto L19;
        r5.add(r4);
        return;
    }

    public final void c() {
        c = true;
    }

    public final void d() {
        c = false;
    }
}
