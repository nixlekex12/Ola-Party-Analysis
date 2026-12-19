package org.chromium.base;

import android.annotation.SuppressLint;
import android.app.Activity;
import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.concurrent.GuardedBy;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
public class ApplicationStatus {
    private static final Map<Activity, Object> a = null;

    @GuardedBy
    @SuppressLint({"SupportAnnotationUsage"})
    private static int b;

    @SuppressLint({"StaticFieldLeak"})
    private static Activity c;
    private static b d;
    private static final k<Object> e = null;
    private static final k<b> f = null;
    private static final k<Object> g = null;

    class a implements Runnable {

        /* JADX INFO: renamed from: org.chromium.base.ApplicationStatus$a$a, reason: collision with other inner class name */
        class C2819a implements b {
            final /* synthetic */ a a;

            C2819a(a r1) {
                this.a = r1;
            }
        }

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ApplicationStatus.a() == null) goto L5;
            return;
        L5:
            ApplicationStatus.b(new C2819a(this));
            ApplicationStatus.d(ApplicationStatus.a());
        }
    }

    public interface b {
    }

    static {
        a = Collections.synchronizedMap(new HashMap());
        b = 0;
        e = new k();
        f = new k();
        g = new k();
    }

    private ApplicationStatus() {
    }

    static /* synthetic */ b a() {
        return d;
    }

    static /* synthetic */ b b(b r0) {
        d = r0;
        return r0;
    }

    @MainThread
    public static Activity c() {
        return c;
    }

    @MainThread
    public static void d(b r1) {
        f.e(r1);
    }

    @MainThread
    public static void e(b r1) {
        f.k(r1);
    }

    @AnyThread
    @CalledByNative
    public static int getStateForApplication() {
        Map<Activity, Object> r0 = a;
        monitor-enter(r0);
        int r1 = b;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @AnyThread
    @CalledByNative
    public static boolean hasVisibleActivities() {
        int r0 = getStateForApplication();
        if (r0 != 1) goto L5;
        return true;
    L5:
        if (r0 == 2) goto L10;
        return false;
    L10:
        return true;
    }

    @CalledByNative
    private static void registerThreadSafeNativeApplicationStateListener() {
        ThreadUtils.g(new a());
    }
}
