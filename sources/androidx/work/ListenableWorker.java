package androidx.work;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.annotation.IntRange;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class ListenableWorker {

    @NonNull
    private Context mAppContext;
    private boolean mRunInForeground;
    private volatile boolean mStopped;
    private boolean mUsed;

    @NonNull
    private WorkerParameters mWorkerParams;

    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.ListenableWorker$a$a, reason: collision with other inner class name */
        @RestrictTo
        public static final class C0096a extends a {
            private final d a;

            public C0096a() {
                this(d.c);
            }

            public C0096a(@NonNull d r1) {
                this.a = r1;
            }

            @NonNull
            public d e() {
                return this.a;
            }

            public boolean equals(Object r3) {
                if (this != r3) goto L5;
                return true;
            L5:
                if (r3 != null) goto L7;
                return false;
            L7:
                if (C0096a.class == r3.getClass()) goto L10;
                return false;
            L10:
                return this.a.equals(((C0096a) r3).a);
            }

            public int hashCode() {
                return (C0096a.class.getName().hashCode() * 31) + this.a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.a + '}';
            }
        }

        @RestrictTo
        public static final class b extends a {
            public b() {
            }

            public boolean equals(Object r3) {
                if (this != r3) goto L5;
                return true;
            L5:
                if (r3 != null) goto L7;
            L9:
                return false;
            L7:
                if (b.class != r3.getClass()) goto L9;
                return true;
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        @RestrictTo
        public static final class c extends a {
            private final d a;

            public c() {
                this(d.c);
            }

            public c(@NonNull d r1) {
                this.a = r1;
            }

            @NonNull
            public d e() {
                return this.a;
            }

            public boolean equals(Object r3) {
                if (this != r3) goto L5;
                return true;
            L5:
                if (r3 != null) goto L7;
                return false;
            L7:
                if (c.class == r3.getClass()) goto L10;
                return false;
            L10:
                return this.a.equals(((c) r3).a);
            }

            public int hashCode() {
                return (c.class.getName().hashCode() * 31) + this.a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.a + '}';
            }
        }

        @RestrictTo
        a() {
        }

        @NonNull
        public static a a() {
            return new C0096a();
        }

        @NonNull
        public static a b() {
            return new b();
        }

        @NonNull
        public static a c() {
            return new c();
        }

        @NonNull
        public static a d(@NonNull d r1) {
            return new c(r1);
        }
    }

    @Keep
    @SuppressLint({"BanKeepAnnotation"})
    public ListenableWorker(@NonNull Context r1, @NonNull WorkerParameters r2) {
        if (r1 == null) goto L10;
        if (r2 == null) goto L8;
        this.mAppContext = r1;
        this.mWorkerParams = r2;
        return;
    L8:
        throw new IllegalArgumentException("WorkerParameters is null");
    L10:
        throw new IllegalArgumentException("Application Context is null");
    }

    @NonNull
    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    @NonNull
    @RestrictTo
    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.a();
    }

    @NonNull
    public com.google.common.util.concurrent.m<e> getForegroundInfoAsync() {
        androidx.work.impl.utils.futures.a r0 = androidx.work.impl.utils.futures.a.s();
        r0.p(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return r0;
    }

    @NonNull
    public final UUID getId() {
        return this.mWorkerParams.c();
    }

    @NonNull
    public final d getInputData() {
        return this.mWorkerParams.d();
    }

    @Nullable
    @RequiresApi
    public final Network getNetwork() {
        return this.mWorkerParams.e();
    }

    @IntRange
    public final int getRunAttemptCount() {
        return this.mWorkerParams.g();
    }

    @NonNull
    public final Set<String> getTags() {
        return this.mWorkerParams.h();
    }

    @NonNull
    @RestrictTo
    public androidx.work.impl.utils.taskexecutor.a getTaskExecutor() {
        return this.mWorkerParams.i();
    }

    @NonNull
    @RequiresApi
    public final List<String> getTriggeredContentAuthorities() {
        return this.mWorkerParams.j();
    }

    @NonNull
    @RequiresApi
    public final List<Uri> getTriggeredContentUris() {
        return this.mWorkerParams.k();
    }

    @NonNull
    @RestrictTo
    public s getWorkerFactory() {
        return this.mWorkerParams.l();
    }

    @RestrictTo
    public boolean isRunInForeground() {
        return this.mRunInForeground;
    }

    public final boolean isStopped() {
        return this.mStopped;
    }

    @RestrictTo
    public final boolean isUsed() {
        return this.mUsed;
    }

    public void onStopped() {
    }

    @NonNull
    public final com.google.common.util.concurrent.m<Void> setForegroundAsync(@NonNull e r4) {
        this.mRunInForeground = true;
        return this.mWorkerParams.b().a(getApplicationContext(), getId(), r4);
    }

    @NonNull
    public com.google.common.util.concurrent.m<Void> setProgressAsync(@NonNull d r4) {
        return this.mWorkerParams.f().a(getApplicationContext(), getId(), r4);
    }

    @RestrictTo
    public void setRunInForeground(boolean r1) {
        this.mRunInForeground = r1;
    }

    @RestrictTo
    public final void setUsed() {
        this.mUsed = true;
    }

    @NonNull
    @MainThread
    public abstract com.google.common.util.concurrent.m<a> startWork();

    @RestrictTo
    public final void stop() {
        this.mStopped = true;
        onStopped();
    }
}
