package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@s6
public final class ga {
    public a others;
    public a wifi;

    @s6
    public static final class a {
        private int maxBatchSize;
        private int minBatchSize;
        private long retryInterval;

        public a() {
        }

        public final int a() {
            return this.maxBatchSize;
        }

        public final void a(long r1) {
            this.retryInterval = r1;
        }

        public final boolean a(int r6) {
            int r0 = this.maxBatchSize;
            if (r0 <= r6) goto L5;
        L11:
            return false;
        L5:
            if (this.retryInterval <= 0) goto L11;
            if (r0 <= 0) goto L11;
            int r7 = this.minBatchSize;
            if (r7 <= 0) goto L11;
            if (r7 > r0) goto L11;
            return true;
        }

        public final int b() {
            return this.minBatchSize;
        }

        public final void b(int r1) {
            this.maxBatchSize = r1;
        }

        public final long c() {
            return this.retryInterval;
        }

        public final void c(int r1) {
            this.minBatchSize = r1;
        }
    }

    public ga() {
    }

    @NotNull
    public final a a() {
        a r0 = this.others;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("others");
        return null;
    }

    @NotNull
    public final a b() {
        a r0 = this.wifi;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("wifi");
        return null;
    }
}
