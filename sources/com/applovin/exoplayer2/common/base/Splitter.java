package com.applovin.exoplayer2.common.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Splitter {
    private final int limit;
    private final boolean omitEmptyStrings;
    private final e strategy;
    private final CharMatcher trimmer;

    class a implements e {
        final /* synthetic */ CharMatcher a;

        /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Splitter$a$a, reason: collision with other inner class name */
        class C0112a extends d {
            final /* synthetic */ a i;

            C0112a(a r1, Splitter r2, CharSequence r3) {
                this.i = r1;
                super(r2, r3);
            }

            @Override // com.applovin.exoplayer2.common.base.Splitter.d
            int a(int r1) {
                return r1 + 1;
            }

            @Override // com.applovin.exoplayer2.common.base.Splitter.d
            int b(int r3) {
                return this.i.a.indexIn(this.c, r3);
            }
        }

        a(CharMatcher r1) {
            this.a = r1;
        }

        @Override // com.applovin.exoplayer2.common.base.Splitter.e
        public /* bridge */ /* synthetic */ Iterator a(Splitter r1, CharSequence r2) {
            return b(r1, r2);
        }

        public d b(Splitter r2, CharSequence r3) {
            return new C0112a(this, r2, r3);
        }
    }

    class b implements e {
        final /* synthetic */ String a;

        class a extends d {
            final /* synthetic */ b i;

            a(b r1, Splitter r2, CharSequence r3) {
                this.i = r1;
                super(r2, r3);
            }

            @Override // com.applovin.exoplayer2.common.base.Splitter.d
            public int a(int r2) {
                return r2 + this.i.a.length();
            }

            @Override // com.applovin.exoplayer2.common.base.Splitter.d
            public int b(int r6) {
                int r0 = this.i.a.length();
                int r1 = this.c.length() - r0;
            L3:
                if (r6 > r1) goto L11;
                int r2 = 0;
            L5:
                if (r2 >= r0) goto L10;
                if (this.c.charAt(r2 + r6) != this.i.a.charAt(r2)) goto L8;
                r2 = r2 + 1;
                goto L5
            L8:
                r6 = r6 + 1;
                goto L3
            L10:
                return r6;
            L11:
                return -1;
            }
        }

        b(String r1) {
            this.a = r1;
        }

        @Override // com.applovin.exoplayer2.common.base.Splitter.e
        public /* bridge */ /* synthetic */ Iterator a(Splitter r1, CharSequence r2) {
            return b(r1, r2);
        }

        public d b(Splitter r2, CharSequence r3) {
            return new a(this, r2, r3);
        }
    }

    class c implements e {
        final /* synthetic */ int a;

        class a extends d {
            final /* synthetic */ c i;

            a(c r1, Splitter r2, CharSequence r3) {
                this.i = r1;
                super(r2, r3);
            }

            @Override // com.applovin.exoplayer2.common.base.Splitter.d
            public int a(int r1) {
                return r1;
            }

            @Override // com.applovin.exoplayer2.common.base.Splitter.d
            public int b(int r2) {
                int r3 = r2 + this.i.a;
                if (r3 < this.c.length()) goto L7;
                return -1;
            L7:
                return r3;
            }
        }

        c(int r1) {
            this.a = r1;
        }

        @Override // com.applovin.exoplayer2.common.base.Splitter.e
        public /* bridge */ /* synthetic */ Iterator a(Splitter r1, CharSequence r2) {
            return b(r1, r2);
        }

        public d b(Splitter r2, CharSequence r3) {
            return new a(this, r2, r3);
        }
    }

    private static abstract class d extends com.applovin.exoplayer2.common.base.b {
        final CharSequence c;
        final CharMatcher d;
        final boolean f;
        int g;
        int h;

        protected d(Splitter r2, CharSequence r3) {
            this.g = 0;
            this.d = Splitter.access$000(r2);
            this.f = Splitter.access$100(r2);
            this.h = Splitter.access$200(r2);
            this.c = r3;
        }

        abstract int a(int r1);

        @Override // com.applovin.exoplayer2.common.base.b
        protected /* bridge */ /* synthetic */ Object a() {
            return d();
        }

        abstract int b(int r1);

        protected String d() {
        L2:
            int r0 = this.g;
        L3:
            int r1 = this.g;
            if (r1 == (-1)) goto L37;
            int r2 = b(r1);
            if (r2 != (-1)) goto L8;
            r2 = this.c.length();
            this.g = -1;
        L9:
            int r3 = this.g;
            if (r3 != r0) goto L14;
            int r4 = r3 + 1;
            this.g = r4;
            if (r4 <= this.c.length()) goto L3;
            this.g = -1;
        L14:
            if (r0 >= r2) goto L18;
            if (this.d.matches(this.c.charAt(r0)) == false) goto L18;
            r0 = r0 + 1;
        L18:
            if (r2 <= r0) goto L23;
            if (this.d.matches(this.c.charAt(r2 - 1)) == false) goto L23;
            r2 = r2 - 1;
        L23:
            if (this.f == false) goto L26;
            if (r0 == r2) goto L2;
        L26:
            int r5 = this.h;
            if (r5 != 1) goto L33;
            r2 = this.c.length();
            this.g = -1;
        L29:
            if (r2 <= r0) goto L35;
            if (this.d.matches(this.c.charAt(r2 - 1)) == false) goto L35;
            r2 = r2 - 1;
        L35:
            return this.c.subSequence(r0, r2).toString();
        L33:
            this.h = r5 - 1;
            goto L35
        L8:
            this.g = a(r2);
            goto L9
        L37:
            return (String) b();
        }
    }

    private interface e {
        Iterator a(Splitter r1, CharSequence r2);
    }

    private Splitter(e r4) {
        this(r4, false, CharMatcher.none(), Integer.MAX_VALUE);
    }

    private Splitter(e r1, boolean r2, CharMatcher r3, int r4) {
        this.strategy = r1;
        this.omitEmptyStrings = r2;
        this.trimmer = r3;
        this.limit = r4;
    }

    static /* synthetic */ CharMatcher access$000(Splitter r0) {
        return r0.trimmer;
    }

    static /* synthetic */ boolean access$100(Splitter r0) {
        return r0.omitEmptyStrings;
    }

    static /* synthetic */ int access$200(Splitter r0) {
        return r0.limit;
    }

    public static Splitter fixedLength(int r2) {
        if (r2 <= 0) goto L4;
        boolean r0 = true;
    L5:
        Preconditions.checkArgument(r0, "The length may not be less than 1");
        return new Splitter(new c(r2));
    L4:
        r0 = false;
        goto L5
    }

    public static Splitter on(char r0) {
        return on(CharMatcher.is(r0));
    }

    public static Splitter on(CharMatcher r2) {
        Preconditions.checkNotNull(r2);
        return new Splitter(new a(r2));
    }

    public static Splitter on(String r4) {
        if (r4.length() == 0) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkArgument(r0, "The separator may not be the empty string.");
        if (r4.length() != 1) goto L11;
        return on(r4.charAt(0));
    L11:
        return new Splitter(new b(r4));
    L5:
        r0 = false;
        goto L6
    }

    private Iterator<String> splittingIterator(CharSequence r2) {
        return this.strategy.a(this, r2);
    }

    public Splitter limit(int r5) {
        if (r5 <= 0) goto L4;
        boolean r0 = true;
    L5:
        Preconditions.checkArgument(r0, "must be greater than zero: %s", r5);
        return new Splitter(this.strategy, this.omitEmptyStrings, this.trimmer, r5);
    L4:
        r0 = false;
        goto L5
    }

    public Splitter omitEmptyStrings() {
        return new Splitter(this.strategy, true, this.trimmer, this.limit);
    }

    public List<String> splitToList(CharSequence r3) {
        Preconditions.checkNotNull(r3);
        Iterator<String> r4 = splittingIterator(r3);
        ArrayList r0 = new ArrayList();
    L4:
        if (r4.hasNext() == false) goto L7;
        r0.add(r4.next());
        goto L4
    L7:
        return Collections.unmodifiableList(r0);
    }

    public Splitter trimResults() {
        return trimResults(CharMatcher.whitespace());
    }

    public Splitter trimResults(CharMatcher r5) {
        Preconditions.checkNotNull(r5);
        return new Splitter(this.strategy, this.omitEmptyStrings, r5, this.limit);
    }
}
