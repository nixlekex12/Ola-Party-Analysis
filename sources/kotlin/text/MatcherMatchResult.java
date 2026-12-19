package kotlin.text;

import java.util.List;
import java.util.regex.Matcher;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class MatcherMatchResult implements MatchResult {

    @NotNull
    private final Matcher a;

    @NotNull
    private final CharSequence b;

    @NotNull
    private final e c;

    @Nullable
    private List<String> d;

    public static final class a extends kotlin.collections.b<String> {
        final /* synthetic */ MatcherMatchResult a;

        a(MatcherMatchResult r1) {
            this.a = r1;
        }

        public /* bridge */ boolean a(String r1) {
            return super.contains(r1);
        }

        @NotNull
        public String b(int r2) {
            String r3 = MatcherMatchResult.d(this.a).group(r2);
            if (r3 != null) goto L6;
            return "";
        L6:
            return r3;
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection
        public final /* bridge */ boolean contains(Object r2) {
            if ((r2 instanceof String) == true) goto L7;
            return false;
        L7:
            return a((String) r2);
        }

        public /* bridge */ int d(String r1) {
            return super.indexOf(r1);
        }

        public /* bridge */ int e(String r1) {
            return super.lastIndexOf(r1);
        }

        @Override // kotlin.collections.b, java.util.List
        public /* bridge */ /* synthetic */ Object get(int r1) {
            return b(r1);
        }

        @Override // kotlin.collections.b, kotlin.collections.AbstractCollection
        public int getSize() {
            return MatcherMatchResult.d(this.a).groupCount() + 1;
        }

        @Override // kotlin.collections.b, java.util.List
        public final /* bridge */ int indexOf(Object r2) {
            if ((r2 instanceof String) == true) goto L7;
            return -1;
        L7:
            return d((String) r2);
        }

        @Override // kotlin.collections.b, java.util.List
        public final /* bridge */ int lastIndexOf(Object r2) {
            if ((r2 instanceof String) == true) goto L7;
            return -1;
        L7:
            return e((String) r2);
        }
    }

    public MatcherMatchResult(@NotNull Matcher r2, @NotNull CharSequence r3) {
        Intrinsics.checkNotNullParameter(r2, "matcher");
        Intrinsics.checkNotNullParameter(r3, "input");
        this.a = r2;
        this.b = r3;
        this.c = new MatcherMatchResult$groups$1(this);
    }

    public static final /* synthetic */ java.util.regex.MatchResult d(MatcherMatchResult r0) {
        return r0.e();
    }

    private final java.util.regex.MatchResult e() {
        return this.a;
    }

    @Override // kotlin.text.MatchResult
    @NotNull
    public e a() {
        return this.c;
    }

    @Override // kotlin.text.MatchResult
    @NotNull
    public List<String> b() {
        if (this.d != null) goto L5;
        this.d = new a(this);
    L5:
        List<String> r0 = this.d;
        Intrinsics.e(r0);
        return r0;
    }

    @Override // kotlin.text.MatchResult
    @NotNull
    public IntRange c() {
        return f.c(e());
    }

    @Override // kotlin.text.MatchResult
    @NotNull
    public String getValue() {
        String r0 = e().group();
        Intrinsics.checkNotNullExpressionValue(r0, "matchResult.group()");
        return r0;
    }

    @Override // kotlin.text.MatchResult
    @Nullable
    public MatchResult next() {
        int r0 = e().end();
        if (e().end() != e().start()) goto L5;
        int r1 = 1;
    L6:
        int r2 = r0 + r1;
        if (r2 > this.b.length()) goto L9;
        Matcher r3 = this.a.pattern().matcher(this.b);
        Intrinsics.checkNotNullExpressionValue(r3, "matcher.pattern().matcher(input)");
        return f.a(r3, r2, this.b);
    L9:
        return null;
    L5:
        r1 = 0;
        goto L6
    }
}
