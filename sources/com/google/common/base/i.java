package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public class i {
    private final String a;

    class a extends i {
        final /* synthetic */ String b;
        final /* synthetic */ i c;

        a(i r1, i r2, String r3) {
            this.c = r1;
            this.b = r3;
            super(r2, null);
        }

        @Override // com.google.common.base.i
        CharSequence h(@CheckForNull Object r2) {
            if (r2 != null) goto L5;
            return this.b;
        L5:
            return this.c.h(r2);
        }

        @Override // com.google.common.base.i
        public i i(String r2) {
            throw new UnsupportedOperationException("already specified useForNull");
        }
    }

    private i(i r1) {
        this.a = r1.a;
    }

    /* synthetic */ i(i r1, a r2) {
        this(r1);
    }

    private i(String r1) {
        this.a = (String) o.p(r1);
    }

    public static i f(char r1) {
        return new i(String.valueOf(r1));
    }

    public static i g(String r1) {
        return new i(r1);
    }

    @CanIgnoreReturnValue
    public <A extends Appendable> A a(A r2, Iterator<? extends Object> r3) throws IOException {
        o.p(r2);
        if (r3.hasNext() == false) goto L7;
    L4:
        r2.append(h(r3.next()));
        if (r3.hasNext() == false) goto L7;
        r2.append(this.a);
    L7:
        return r2;
    }

    @CanIgnoreReturnValue
    public final StringBuilder b(StringBuilder r1, Iterator<? extends Object> r2) {
        a(r1, r2);     // Catch: IOException -> L4
        return r1;
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    public final String c(Iterable<? extends Object> r1) {
        return d(r1.iterator());
    }

    public final String d(Iterator<? extends Object> r2) {
        return b(new StringBuilder(), r2).toString();
    }

    public final String e(Object[] r1) {
        return c(Arrays.asList(r1));
    }

    CharSequence h(@CheckForNull Object r2) {
        Objects.requireNonNull(r2);
        if ((r2 instanceof CharSequence) == false) goto L6;
        return (CharSequence) r2;
    L6:
        return r2.toString();
    }

    public i i(String r2) {
        o.p(r2);
        return new a(this, this, r2);
    }
}
