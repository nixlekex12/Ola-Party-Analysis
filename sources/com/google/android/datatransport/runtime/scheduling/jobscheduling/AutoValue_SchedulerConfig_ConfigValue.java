package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_SchedulerConfig_ConfigValue extends SchedulerConfig.ConfigValue {
    private final long delta;
    private final Set<SchedulerConfig.Flag> flags;
    private final long maxAllowedDelay;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.scheduling.jobscheduling.AutoValue_SchedulerConfig_ConfigValue$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends SchedulerConfig.ConfigValue.Builder {
        private Long delta;
        private Set<SchedulerConfig.Flag> flags;
        private Long maxAllowedDelay;

        Builder() {
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder
        public SchedulerConfig.ConfigValue build() {
            String r1 = "";
            if (this.delta != null) goto L6;
            r1 = " delta";
        L6:
            if (this.maxAllowedDelay != null) goto L9;
            r1 = r1 + " maxAllowedDelay";
        L9:
            if (this.flags != null) goto L12;
            r1 = r1 + " flags";
        L12:
            if (r1.isEmpty() == false) goto L16;
            return new AutoValue_SchedulerConfig_ConfigValue(this.delta.longValue(), this.maxAllowedDelay.longValue(), this.flags, null);
        L16:
            throw new IllegalStateException("Missing required properties:" + r1);
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder
        public SchedulerConfig.ConfigValue.Builder setDelta(long r1) {
            this.delta = Long.valueOf(r1);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder
        public SchedulerConfig.ConfigValue.Builder setFlags(Set<SchedulerConfig.Flag> r2) {
            if (r2 == null) goto L6;
            this.flags = r2;
            return this;
        L6:
            throw new NullPointerException("Null flags");
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder
        public SchedulerConfig.ConfigValue.Builder setMaxAllowedDelay(long r1) {
            this.maxAllowedDelay = Long.valueOf(r1);
            return this;
        }
    }

    private AutoValue_SchedulerConfig_ConfigValue(long r1, long r3, Set<SchedulerConfig.Flag> r5) {
        this.delta = r1;
        this.maxAllowedDelay = r3;
        this.flags = r5;
    }

    /* synthetic */ AutoValue_SchedulerConfig_ConfigValue(long r1, long r3, Set r5, AnonymousClass1 r6) {
        this(r1, r3, r5);
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof SchedulerConfig.ConfigValue) == false) goto L16;
        SchedulerConfig.ConfigValue r9 = (SchedulerConfig.ConfigValue) r8;
        if (this.delta == r9.getDelta()) goto L10;
    L14:
        return false;
    L10:
        if (this.maxAllowedDelay != r9.getMaxAllowedDelay()) goto L14;
        if (this.flags.equals(r9.getFlags()) == false) goto L14;
        return true;
    L16:
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue
    long getDelta() {
        return this.delta;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue
    Set<SchedulerConfig.Flag> getFlags() {
        return this.flags;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue
    long getMaxAllowedDelay() {
        return this.maxAllowedDelay;
    }

    public int hashCode() {
        long r0 = this.delta;
        int r1 = (((int) (r0 ^ (r0 >>> 32))) ^ 1000003) * 1000003;
        long r3 = this.maxAllowedDelay;
        int r2 = this.flags.hashCode();
        return r2 ^ ((r1 ^ ((int) ((r3 >>> 32) ^ r3))) * 1000003);
    }

    public String toString() {
        return "ConfigValue{delta=" + this.delta + ", maxAllowedDelay=" + this.maxAllowedDelay + ", flags=" + this.flags + "}";
    }
}
