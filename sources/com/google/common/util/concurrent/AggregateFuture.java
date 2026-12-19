package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.h1;
import com.google.errorprone.annotations.ForOverride;
import com.google.errorprone.annotations.OverridingMethodsMustInvokeSuper;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
abstract class AggregateFuture<InputT, OutputT> extends b<OutputT> {
    private static final Logger n = null;

    @CheckForNull
    private ImmutableCollection<? extends m<? extends InputT>> m;

    static final enum ReleaseResourcesReason extends Enum<ReleaseResourcesReason> {
        private static final /* synthetic */ ReleaseResourcesReason[] $VALUES = null;
        public static final ReleaseResourcesReason ALL_INPUT_FUTURES_PROCESSED = null;
        public static final ReleaseResourcesReason OUTPUT_FUTURE_DONE = null;

        private static /* synthetic */ ReleaseResourcesReason[] $values() {
            return new ReleaseResourcesReason[]{OUTPUT_FUTURE_DONE, ALL_INPUT_FUTURES_PROCESSED};
        }

        static {
            OUTPUT_FUTURE_DONE = new ReleaseResourcesReason("OUTPUT_FUTURE_DONE", 0);
            ALL_INPUT_FUTURES_PROCESSED = new ReleaseResourcesReason("ALL_INPUT_FUTURES_PROCESSED", 1);
            $VALUES = $values();
        }

        private ReleaseResourcesReason(String r1, int r2) {
            super(r1, r2);
        }

        public static ReleaseResourcesReason valueOf(String r1) {
            return (ReleaseResourcesReason) Enum.valueOf(ReleaseResourcesReason.class, r1);
        }

        public static ReleaseResourcesReason[] values() {
            return (ReleaseResourcesReason[]) $VALUES.clone();
        }
    }

    static {
        n = Logger.getLogger(AggregateFuture.class.getName());
    }

    @ForOverride
    @OverridingMethodsMustInvokeSuper
    void F(ReleaseResourcesReason r1) {
        com.google.common.base.o.p(r1);
        this.m = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final void m() {
        super.m();
        ImmutableCollection<? extends m<? extends InputT>> r0 = this.m;
        F(ReleaseResourcesReason.OUTPUT_FUTURE_DONE);
        boolean r1 = isCancelled();
        if (r0 == null) goto L5;
        boolean r2 = true;
    L7:
        if ((r1 & r2) == false) goto L12;
        boolean r3 = E();
        h1<? extends m<? extends InputT>> r4 = r0.iterator();
    L10:
        if (r4.hasNext() == false) goto L14;
        r4.next().cancel(r3);
        goto L10
    L14:
        return;
    L12:
        return;
    L5:
        r2 = false;
        goto L7
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    @CheckForNull
    protected final String y() {
        ImmutableCollection<? extends m<? extends InputT>> r0 = this.m;
        if (r0 == null) goto L7;
        String r1 = String.valueOf(r0);
        StringBuilder r2 = new StringBuilder(r1.length() + 8);
        r2.append("futures=");
        r2.append(r1);
        return r2.toString();
    L7:
        return super.y();
    }
}
