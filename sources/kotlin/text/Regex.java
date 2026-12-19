package kotlin.text;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.WasExperimental;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class Regex implements Serializable {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private Set<? extends RegexOption> _options;

    @NotNull
    private final Pattern nativePattern;

    private static final class Serialized implements Serializable {

        @NotNull
        public static final a Companion = null;
        private static final long serialVersionUID = 0;
        private final int flags;

        @NotNull
        private final String pattern;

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

        public Serialized(@NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "pattern");
            this.pattern = r2;
            this.flags = r3;
        }

        private final Object readResolve() {
            Pattern r1 = Pattern.compile(this.pattern, this.flags);
            Intrinsics.checkNotNullExpressionValue(r1, "compile(pattern, flags)");
            return new Regex(r1);
        }

        public final int getFlags() {
            return this.flags;
        }

        @NotNull
        public final String getPattern() {
            return this.pattern;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ int a(a r0, int r1) {
            return r0.b(r1);
        }

        private final int b(int r2) {
            if ((r2 & 2) != 0) goto L5;
            return r2;
        L5:
            return r2 | 64;
        }
    }

    /* JADX INFO: renamed from: kotlin.text.Regex$findAll$2, reason: invalid class name */
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<MatchResult, MatchResult> {
        public static final AnonymousClass2 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass2();
        }

        AnonymousClass2() {
            super(1, MatchResult.class, "next", "next()Lkotlin/text/MatchResult;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ MatchResult invoke(MatchResult r1) {
            return invoke2(r1);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final MatchResult invoke2(@NotNull MatchResult r2) {
            Intrinsics.checkNotNullParameter(r2, "p0");
            return r2.next();
        }
    }

    /* JADX INFO: renamed from: kotlin.text.Regex$splitToSequence$1, reason: invalid class name and case insensitive filesystem */
    @DebugMetadata(c = "kotlin.text.Regex$splitToSequence$1", f = "Regex.kt", l = {276, 284, 288}, m = "invokeSuspend")
    static final class C40741 extends RestrictedSuspendLambda implements Function2<kotlin.sequences.j<? super String>, kotlin.coroutines.c<? super Unit>, Object> {
        final /* synthetic */ CharSequence $input;
        final /* synthetic */ int $limit;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ Regex this$0;

        C40741(Regex r1, CharSequence r2, int r3, kotlin.coroutines.c<? super C40741> r4) {
            this.this$0 = r1;
            this.$input = r2;
            this.$limit = r3;
            super(2, r4);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final kotlin.coroutines.c<Unit> create(@Nullable Object r5, @NotNull kotlin.coroutines.c<?> r6) {
            C40741 r0 = new C40741(this.this$0, this.$input, this.$limit, r6);
            r0.L$0 = r5;
            return r0;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlin.sequences.j<? super String> r1, kotlin.coroutines.c<? super Unit> r2) {
            return invoke2(r1, r2);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull kotlin.sequences.j<? super String> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
            return ((C40741) create(r1, r2)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0070 -> B:21:0x0073). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object r11) {
            Object r0 = kotlin.coroutines.intrinsics.a.d();
            int r1 = this.label;
            int r2 = 0;
            if (r1 == 0) goto L12;
            if (r1 == 1) goto L11;
            if (r1 == 2) goto L10;
            if (r1 != 3) goto L9;
            kotlin.n.b(r11);
        L29:
            return Unit.a;
        L9:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L10:
            int r3 = this.I$0;
            Matcher r4 = (Matcher) this.L$1;
            kotlin.sequences.j r6 = (kotlin.sequences.j) this.L$0;
            kotlin.n.b(r11);
            C40741 r7 = this;
            int r12 = r3;
            Matcher r5 = r4;
        L21:
            r2 = r5.end();
            r12 = r12 + 1;
            if (r12 != (r7.$limit - 1)) goto L24;
        L25:
            CharSequence r13 = r7.$input;
            String r14 = r13.subSequence(r2, r13.length()).toString();
            r7.L$0 = null;
            r7.L$1 = null;
            r7.label = 3;
            if (r6.b(r14, r7) != r0) goto L29;
            return r0;
        L24:
            if (r5.find() == false) goto L25;
        L18:
            String r8 = r7.$input.subSequence(r2, r5.start()).toString();
            r7.L$0 = r6;
            r7.L$1 = r5;
            r7.I$0 = r12;
            r7.label = 2;
            if (r6.b(r8, r7) != r0) goto L21;
            return r0;
        L11:
            kotlin.n.b(r11);
        L34:
            return Unit.a;
        L12:
            kotlin.n.b(r11);
            kotlin.sequences.j r15 = (kotlin.sequences.j) this.L$0;
            r5 = Regex.access$getNativePattern$p(this.this$0).matcher(this.$input);
            if (this.$limit != 1) goto L15;
        L30:
            String r9 = this.$input.toString();
            this.label = 1;
            if (r15.b(r9, this) != r0) goto L34;
            return r0;
        L15:
            if (r5.find() == false) goto L30;
            r7 = this;
            r6 = r15;
            r12 = 0;
            goto L18
        }
    }

    static {
        Companion = new a(null);
    }

    public Regex(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pattern");
        Pattern r3 = Pattern.compile(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "compile(pattern)");
        this(r3);
    }

    public Regex(@NotNull String r2, @NotNull Set<? extends RegexOption> r3) {
        Intrinsics.checkNotNullParameter(r2, "pattern");
        Intrinsics.checkNotNullParameter(r3, "options");
        Pattern r4 = Pattern.compile(r2, a.a(Companion, f.e(r3)));
        Intrinsics.checkNotNullExpressionValue(r4, "compile(pattern, ensureU…odeCase(options.toInt()))");
        this(r4);
    }

    public Regex(@NotNull String r2, @NotNull RegexOption r3) {
        Intrinsics.checkNotNullParameter(r2, "pattern");
        Intrinsics.checkNotNullParameter(r3, "option");
        Pattern r4 = Pattern.compile(r2, a.a(Companion, r3.getValue()));
        Intrinsics.checkNotNullExpressionValue(r4, "compile(pattern, ensureUnicodeCase(option.value))");
        this(r4);
    }

    @PublishedApi
    public Regex(@NotNull Pattern r2) {
        Intrinsics.checkNotNullParameter(r2, "nativePattern");
        this.nativePattern = r2;
    }

    public static final /* synthetic */ Pattern access$getNativePattern$p(Regex r0) {
        return r0.nativePattern;
    }

    public static /* synthetic */ MatchResult find$default(Regex r0, CharSequence r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = 0;
    L6:
        return r0.find(r1, r2);
    }

    public static /* synthetic */ Sequence findAll$default(Regex r0, CharSequence r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = 0;
    L6:
        return r0.findAll(r1, r2);
    }

    public static /* synthetic */ List split$default(Regex r0, CharSequence r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = 0;
    L6:
        return r0.split(r1, r2);
    }

    public static /* synthetic */ Sequence splitToSequence$default(Regex r0, CharSequence r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = 0;
    L6:
        return r0.splitToSequence(r1, r2);
    }

    private final Object writeReplace() {
        String r1 = this.nativePattern.pattern();
        Intrinsics.checkNotNullExpressionValue(r1, "nativePattern.pattern()");
        return new Serialized(r1, this.nativePattern.flags());
    }

    public final boolean containsMatchIn(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "input");
        return this.nativePattern.matcher(r2).find();
    }

    @Nullable
    public final MatchResult find(@NotNull CharSequence r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "input");
        Matcher r0 = this.nativePattern.matcher(r3);
        Intrinsics.checkNotNullExpressionValue(r0, "nativePattern.matcher(input)");
        return f.a(r0, r4, r3);
    }

    @NotNull
    public final Sequence<MatchResult> findAll(@NotNull final CharSequence r4, final int r5) {
        Intrinsics.checkNotNullParameter(r4, "input");
        if (r5 < 0) goto L9;
        if (r5 > r4.length()) goto L9;
        return kotlin.sequences.k.j(new AnonymousClass1(this, r4, r5), AnonymousClass2.INSTANCE);
    L9:
        throw new IndexOutOfBoundsException("Start index out of bounds: " + r5 + ", input length: " + r4.length());
    }

    @NotNull
    public final Set<RegexOption> getOptions() {
        Set r0 = this._options;
        if (r0 != null) goto L6;
        final int r1 = this.nativePattern.flags();
        EnumSet r2 = EnumSet.allOf(RegexOption.class);
        Intrinsics.checkNotNullExpressionValue(r2, "fromInt$lambda$1");
        kotlin.collections.r.L(r2, new Regex$special$$inlined$fromInt$1(r1));
        Set<RegexOption> r3 = Collections.unmodifiableSet(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "unmodifiableSet(EnumSet.…mask == it.value }\n    })");
        this._options = r3;
        return r3;
    L6:
        return r0;
    }

    @NotNull
    public final String getPattern() {
        String r0 = this.nativePattern.pattern();
        Intrinsics.checkNotNullExpressionValue(r0, "nativePattern.pattern()");
        return r0;
    }

    @SinceKotlin
    @WasExperimental
    @Nullable
    public final MatchResult matchAt(@NotNull CharSequence r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "input");
        Matcher r5 = this.nativePattern.matcher(r3).useAnchoringBounds(false).useTransparentBounds(true).region(r4, r3.length());
        if (r5.lookingAt() == false) goto L5;
        Intrinsics.checkNotNullExpressionValue(r5, "this");
        return new MatcherMatchResult(r5, r3);
    L5:
        return null;
    }

    @Nullable
    public final MatchResult matchEntire(@NotNull CharSequence r3) {
        Intrinsics.checkNotNullParameter(r3, "input");
        Matcher r0 = this.nativePattern.matcher(r3);
        Intrinsics.checkNotNullExpressionValue(r0, "nativePattern.matcher(input)");
        return f.b(r0, r3);
    }

    public final boolean matches(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "input");
        return this.nativePattern.matcher(r2).matches();
    }

    @SinceKotlin
    @WasExperimental
    public final boolean matchesAt(@NotNull CharSequence r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "input");
        return this.nativePattern.matcher(r3).useAnchoringBounds(false).useTransparentBounds(true).region(r4, r3.length()).lookingAt();
    }

    @NotNull
    public final String replace(@NotNull CharSequence r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "input");
        Intrinsics.checkNotNullParameter(r3, "replacement");
        String r4 = this.nativePattern.matcher(r2).replaceAll(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "nativePattern.matcher(in…).replaceAll(replacement)");
        return r4;
    }

    @NotNull
    public final String replace(@NotNull CharSequence r6, @NotNull Function1<? super MatchResult, ? extends CharSequence> r7) {
        Intrinsics.checkNotNullParameter(r6, "input");
        Intrinsics.checkNotNullParameter(r7, "transform");
        int r0 = 0;
        MatchResult r1 = find$default(this, r6, 0, 2, null);
        if (r1 == null) goto L5;
        int r2 = r6.length();
        StringBuilder r3 = new StringBuilder(r2);
    L7:
        r3.append(r6, r0, r1.c().k().intValue());
        r3.append(r7.invoke(r1));
        r0 = r1.c().j().intValue() + 1;
        r1 = r1.next();
        if (r0 >= r2) goto L10;
        if (r1 != null) goto L7;
    L10:
        if (r0 >= r2) goto L12;
        r3.append(r6, r0, r2);
    L12:
        String r8 = r3.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "sb.toString()");
        return r8;
    L5:
        return r6.toString();
    }

    @NotNull
    public final String replaceFirst(@NotNull CharSequence r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "input");
        Intrinsics.checkNotNullParameter(r3, "replacement");
        String r4 = this.nativePattern.matcher(r2).replaceFirst(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "nativePattern.matcher(in…replaceFirst(replacement)");
        return r4;
    }

    @NotNull
    public final List<String> split(@NotNull CharSequence r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "input");
        StringsKt__StringsKt.E0(r6);
        Matcher r0 = this.nativePattern.matcher(r5);
        if (r6 == 1) goto L20;
        if (r0.find() == false) goto L20;
        int r3 = 10;
        if (r6 <= 0) goto L10;
        r3 = kotlin.ranges.l.f(r6, 10);
    L10:
        ArrayList r2 = new ArrayList(r3);
        int r4 = 0;
        int r7 = r6 - 1;
    L11:
        r2.add(r5.subSequence(r4, r0.start()).toString());
        r4 = r0.end();
        if (r7 < 0) goto L16;
        if (r2.size() != r7) goto L16;
    L17:
        r2.add(r5.subSequence(r4, r5.length()).toString());
        return r2;
    L16:
        if (r0.find() == true) goto L11;
    L20:
        return kotlin.collections.r.e(r5.toString());
    }

    @SinceKotlin
    @WasExperimental
    @NotNull
    public final Sequence<String> splitToSequence(@NotNull CharSequence r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "input");
        StringsKt__StringsKt.E0(r4);
        return kotlin.sequences.k.b(new C40741(this, r3, r4, null));
    }

    @NotNull
    public final Pattern toPattern() {
        return this.nativePattern;
    }

    @NotNull
    public String toString() {
        String r0 = this.nativePattern.toString();
        Intrinsics.checkNotNullExpressionValue(r0, "nativePattern.toString()");
        return r0;
    }
}
