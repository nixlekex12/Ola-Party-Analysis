package kotlin.io;

import java.io.BufferedReader;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.k;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@JvmName
@SourceDebugExtension
public final class TextStreamsKt {
    public static final long a(@NotNull Reader r5, @NotNull Writer r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r6, "out");
        char[] r8 = new char[r7];
        int r0 = r5.read(r8);
        long r1 = 0;
    L3:
        if (r0 < 0) goto L5;
        r6.write(r8, 0, r0);
        r1 = r1 + ((long) r0);
        r0 = r5.read(r8);
        goto L3
    L5:
        return r1;
    }

    public static /* synthetic */ long b(Reader r0, Writer r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = Segment.SIZE;
    L6:
        return a(r0, r1, r2);
    }

    public static final void c(@NotNull Reader r3, @NotNull Function1<? super String, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "action");
        if ((r3 instanceof BufferedReader) == false) goto L5;
        BufferedReader r5 = (BufferedReader) r3;
    L19:
        Iterator<String> r1 = d(r5).iterator();     // Catch: Throwable -> L14
    L9:
        if (r1.hasNext() == false) goto L11;
        r4.invoke(r1.next());     // Catch: Throwable -> L14
        goto L9
    L11:
        Unit r6 = Unit.a;     // Catch: Throwable -> L14
        b.a(r5, null);
        return;
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        b.a(r5, th);
        throw th;
    L5:
        r5 = new BufferedReader(r3, Segment.SIZE);
        goto L19
    }

    @NotNull
    public static final Sequence<String> d(@NotNull BufferedReader r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return k.d(new j(r1));
    }

    @NotNull
    public static final List<String> e(@NotNull Reader r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        final ArrayList r0 = new ArrayList();
        c(r2, new TextStreamsKt$readLines$1(r0));
        return r0;
    }

    @NotNull
    public static final String f(@NotNull Reader r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        StringWriter r0 = new StringWriter();
        b(r4, r0, 0, 2, null);
        String r5 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r5, "buffer.toString()");
        return r5;
    }
}
