package kotlin.text;

import java.util.Iterator;
import java.util.regex.Matcher;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class f {
    public static final /* synthetic */ MatchResult a(Matcher r0, int r1, CharSequence r2) {
        return f(r0, r1, r2);
    }

    public static final /* synthetic */ MatchResult b(Matcher r0, CharSequence r1) {
        return g(r0, r1);
    }

    public static final /* synthetic */ IntRange c(java.util.regex.MatchResult r0) {
        return h(r0);
    }

    public static final /* synthetic */ IntRange d(java.util.regex.MatchResult r0, int r1) {
        return i(r0, r1);
    }

    public static final /* synthetic */ int e(Iterable r0) {
        return j(r0);
    }

    private static final MatchResult f(Matcher r0, int r1, CharSequence r2) {
        if (r0.find(r1) == true) goto L6;
        return null;
    L6:
        return new MatcherMatchResult(r0, r2);
    }

    private static final MatchResult g(Matcher r1, CharSequence r2) {
        if (r1.matches() == true) goto L6;
        return null;
    L6:
        return new MatcherMatchResult(r1, r2);
    }

    private static final IntRange h(java.util.regex.MatchResult r1) {
        return kotlin.ranges.l.o(r1.start(), r1.end());
    }

    private static final IntRange i(java.util.regex.MatchResult r1, int r2) {
        return kotlin.ranges.l.o(r1.start(r2), r1.end(r2));
    }

    private static final int j(Iterable<? extends d> r2) {
        Iterator<? extends d> r3 = r2.iterator();
        int r0 = 0;
    L4:
        if (r3.hasNext() == false) goto L6;
        r0 = r0 | r3.next().getValue();
        goto L4
    L6:
        return r0;
    }
}
