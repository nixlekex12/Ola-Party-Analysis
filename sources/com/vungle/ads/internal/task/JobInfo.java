package com.vungle.ads.internal.task;

import android.os.Bundle;
import com.vungle.ads.internal.util.o;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class JobInfo implements Cloneable {

    @NotNull
    public static final a Companion = null;
    private long delay;

    @NotNull
    private Bundle extras;

    @NotNull
    private final String jobTag;
    private long nextRescheduleTimeout;
    private int priority;
    private int requiredNetworkType;
    private int reschedulePolicy;
    private long rescheduleTimeout;
    private boolean updateCurrent;

    @Metadata
    @Retention(RetentionPolicy.RUNTIME)
    public @interface NetworkType {

        @NotNull
        public static final a Companion = null;

        @Metadata
        public static final class a {
            static final /* synthetic */ a $$INSTANCE = null;

            static {
                $$INSTANCE = new a();
            }

            private a() {
            }
        }

        static {
            Companion = a.$$INSTANCE;
        }
    }

    @Metadata
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface Priority {

        @NotNull
        public static final a Companion = null;

        @Metadata
        public static final class a {
            static final /* synthetic */ a $$INSTANCE = null;

            static {
                $$INSTANCE = new a();
            }

            private a() {
            }
        }

        static {
            Companion = a.$$INSTANCE;
        }
    }

    @Metadata
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface ReschedulePolicy {

        @NotNull
        public static final a Companion = null;

        @Metadata
        public static final class a {
            static final /* synthetic */ a $$INSTANCE = null;

            static {
                $$INSTANCE = new a();
            }

            private a() {
            }
        }

        static {
            Companion = a.$$INSTANCE;
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public JobInfo(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "jobTag");
        this.jobTag = r2;
        this.extras = new Bundle();
        this.reschedulePolicy = 1;
        this.priority = 2;
    }

    public static /* synthetic */ void getPriority$annotations() {
    }

    @NetworkType
    public static /* synthetic */ void getRequiredNetworkType$annotations() {
    }

    private static /* synthetic */ void getReschedulePolicy$annotations() {
    }

    @NotNull
    public Object clone() {
        return super.clone();
    }

    @Nullable
    public final JobInfo copy() {
        Object r0 = super.clone();     // Catch: CloneNotSupportedException -> L4
        Intrinsics.f(r0, "null cannot be cast to non-null type com.vungle.ads.internal.task.JobInfo");     // Catch: CloneNotSupportedException -> L4
        return (JobInfo) r0;
    L4:
        e = move-exception;
        o.Companion.e("JobInfo", "Cannot copy JobInfo " + this, e);
        return null;
    }

    public final long getDelay() {
        return this.delay;
    }

    @NotNull
    public final Bundle getExtras() {
        return this.extras;
    }

    @NotNull
    public final String getJobTag() {
        return this.jobTag;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final int getRequiredNetworkType() {
        return this.requiredNetworkType;
    }

    public final boolean getUpdateCurrent() {
        return this.updateCurrent;
    }

    public final long makeNextRescedule() {
        long r0 = this.rescheduleTimeout;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        long r4 = this.nextRescheduleTimeout;
        if (r4 != 0) goto L9;
        this.nextRescheduleTimeout = r0;
    L12:
        return this.nextRescheduleTimeout;
    L9:
        if (this.reschedulePolicy != 1) goto L12;
        this.nextRescheduleTimeout = r4 * ((long) 2);
        goto L12
    }

    @NotNull
    public final JobInfo setDelay(long r1) {
        this.delay = r1;
        return this;
    }

    @NotNull
    public final JobInfo setExtras(@NotNull Bundle r2) {
        Intrinsics.checkNotNullParameter(r2, "extras");
        this.extras = r2;
        return this;
    }

    @NotNull
    public final JobInfo setPriority(int r1) {
        this.priority = r1;
        return this;
    }

    @NotNull
    public final JobInfo setRequiredNetworkType(@NetworkType int r1) {
        this.requiredNetworkType = r1;
        return this;
    }

    @NotNull
    public final JobInfo setReschedulePolicy(long r1, int r3) {
        this.rescheduleTimeout = r1;
        this.reschedulePolicy = r3;
        return this;
    }

    @NotNull
    public final JobInfo setUpdateCurrent(boolean r1) {
        this.updateCurrent = r1;
        return this;
    }
}
