package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Ordering;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
final class i {
    private static final Ordering<Constructor<?>> a = null;

    class a implements com.google.common.base.g<Constructor<?>, Boolean> {
        a() {
        }

        public Boolean a(Constructor<?> r2) {
            return Boolean.valueOf(Arrays.asList(r2.getParameterTypes()).contains(String.class));
        }

        @Override // com.google.common.base.g
        public /* bridge */ /* synthetic */ Boolean apply(Constructor<?> r1) {
            return a(r1);
        }
    }

    static {
        a = Ordering.natural().onResultOf(new a()).reverse();
    }

    @VisibleForTesting
    static void a(Class<? extends Exception> r2) {
        com.google.common.base.o.k(c(r2), "Futures.getChecked exception type (%s) must not be a RuntimeException", r2);
        com.google.common.base.o.k(b(r2), "Futures.getChecked exception type (%s) must be an accessible class with an accessible constructor whose parameters (if any) must be of type String and/or Throwable", r2);
    }

    private static boolean b(Class<? extends Exception> r1) {
        e(r1, new Exception());     // Catch: Exception -> L5
        return true;
    L5:
        return false;
    }

    @VisibleForTesting
    static boolean c(Class<? extends Exception> r1) {
        return !RuntimeException.class.isAssignableFrom(r1);
    }

    @CheckForNull
    private static <X> X d(Constructor<X> r6, Throwable r7) {
        Class<?>[] r0 = r6.getParameterTypes();
        Object[] r1 = new Object[r0.length];
        int r2 = 0;
    L4:
        if (r2 >= r0.length) goto L16;
        Class<?> r3 = r0[r2];
        if (r3.equals(String.class) == false) goto L9;
        r1[r2] = r7.toString();
    L11:
        r2 = r2 + 1;
        goto L4
    L9:
        if (r3.equals(Throwable.class) == false) goto L12;
        r1[r2] = r7;
        goto L11
    L12:
        return null;
    L16:
        return r6.newInstance(r1);
    L15:
        return null;
    }

    private static <X extends Exception> X e(Class<X> r3, Throwable r4) {
        Iterator r0 = f(Arrays.asList(r3.getConstructors())).iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        X r1 = (X) d((Constructor) r0.next(), r4);
        if (r1 == null) goto L4;
        if (r1.getCause() != null) goto L10;
        r1.initCause(r4);
    L10:
        return r1;
    L11:
        String r5 = String.valueOf(r3);
        StringBuilder r2 = new StringBuilder(r5.length() + 82);
        r2.append("No appropriate constructor for exception of type ");
        r2.append(r5);
        r2.append(" in response to chained exception");
        throw new IllegalArgumentException(r2.toString(), r4);
    }

    private static <X extends Exception> List<Constructor<X>> f(List<Constructor<X>> r1) {
        return (List<Constructor<X>>) a.sortedCopy(r1);
    }
}
