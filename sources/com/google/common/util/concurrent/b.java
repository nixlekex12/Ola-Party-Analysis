package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.j2objc.annotations.ReflectionSupport;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
@ReflectionSupport
abstract class b<OutputT> extends AbstractFuture.i<OutputT> {
    private static final AbstractC0380b k = null;
    private static final Logger l = null;

    @CheckForNull
    private volatile Set<Throwable> i;
    private volatile int j;

    static /* synthetic */ class a {
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$b, reason: collision with other inner class name */
    private static abstract class AbstractC0380b {
        private AbstractC0380b() {
        }

        /* synthetic */ AbstractC0380b(a r1) {
            this();
        }
    }

    private static final class c extends AbstractC0380b {
        final AtomicReferenceFieldUpdater<b<?>, Set<Throwable>> a;
        final AtomicIntegerFieldUpdater<b<?>> b;

        c(AtomicReferenceFieldUpdater r2, AtomicIntegerFieldUpdater r3) {
            super(null);
            this.a = r2;
            this.b = r3;
        }
    }

    private static final class d extends AbstractC0380b {
        private d() {
            super(null);
        }

        /* synthetic */ d(a r1) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        l = Logger.getLogger(b.class.getName());
        Throwable r0 = null;
        Object[] r1 = 0;
        AbstractC0380b r2 = new c(AtomicReferenceFieldUpdater.newUpdater(b.class, Set.class, "i"), AtomicIntegerFieldUpdater.newUpdater(b.class, "j"));     // Catch: Throwable -> L5
    L7:
        k = r2;
        if (r0 == null) goto L13;
        l.log(Level.SEVERE, "SafeAtomicHelper is broken!", r0);
        return;
    L13:
        return;
    L5:
        th = move-exception;
        d r3 = new d(r1 == true ? 1 : 0);
        r0 = th;
        r2 = r3;
        goto L7
    }
}
