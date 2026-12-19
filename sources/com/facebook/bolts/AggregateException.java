package com.facebook.bolts;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class AggregateException extends Exception {

    @NotNull
    public static final a Companion = null;
    private static final long serialVersionUID = 1;

    @NotNull
    private final List<Throwable> innerThrowables;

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

    public AggregateException(@Nullable String r2, @Nullable List<? extends Throwable> r3) {
        if (r3 != null) goto L4;
    L6:
        Throwable r0 = null;
    L7:
        super(r2, r0);
        if (r3 != null) goto L10;
        r3 = r.m();
    L10:
        List<Throwable> r4 = Collections.unmodifiableList(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "unmodifiableList(innerThrowables ?: emptyList())");
        this.innerThrowables = r4;
        return;
    L4:
        if ((!r3.isEmpty()) == false) goto L6;
        r0 = r3.get(0);
        goto L7
    }

    @Override // java.lang.Throwable
    public void printStackTrace(@NotNull PrintStream r6) {
        Intrinsics.checkNotNullParameter(r6, "err");
        super.printStackTrace(r6);
        Iterator<Throwable> r0 = this.innerThrowables.iterator();
        int r1 = -1;
    L4:
        if (r0.hasNext() == false) goto L10;
        Throwable r2 = r0.next();
        r6.append("\n");
        r6.append("  Inner throwable #");
        r1 = r1 + 1;
        r6.append(String.valueOf(r1));
        r6.append(": ");
        if (r2 == null) goto L9;
        r2.printStackTrace(r6);
    L9:
        r6.append("\n");
        goto L4
    }

    @Override // java.lang.Throwable
    public void printStackTrace(@NotNull PrintWriter r6) {
        Intrinsics.checkNotNullParameter(r6, "err");
        super.printStackTrace(r6);
        Iterator<Throwable> r0 = this.innerThrowables.iterator();
        int r1 = -1;
    L4:
        if (r0.hasNext() == false) goto L10;
        Throwable r2 = r0.next();
        r6.append("\n");
        r6.append("  Inner throwable #");
        r1 = r1 + 1;
        r6.append(String.valueOf(r1));
        r6.append(": ");
        if (r2 == null) goto L9;
        r2.printStackTrace(r6);
    L9:
        r6.append("\n");
        goto L4
    }
}
