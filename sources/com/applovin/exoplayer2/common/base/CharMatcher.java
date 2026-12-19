package com.applovin.exoplayer2.common.base;

import java.util.Arrays;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class CharMatcher implements Predicate<Character> {

    private static final class a extends CharMatcher {
        final CharMatcher a;
        final CharMatcher b;

        a(CharMatcher r1, CharMatcher r2) {
            this.a = (CharMatcher) Preconditions.checkNotNull(r1);
            this.b = (CharMatcher) Preconditions.checkNotNull(r2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character r1) {
            return super.apply2(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r2) {
            if (this.a.matches(r2) == true) goto L5;
        L7:
            return false;
        L5:
            if (this.b.matches(r2) == false) goto L7;
            return true;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet r4) {
            BitSet r0 = new BitSet();
            this.a.setBits(r0);
            BitSet r1 = new BitSet();
            this.b.setBits(r1);
            r0.and(r1);
            r4.or(r0);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.and(" + this.a + ", " + this.b + ")";
        }
    }

    static final class a0 extends t {
        static final int b = 0;
        static final a0 c = null;

        static {
            b = Integer.numberOfLeadingZeros(31);
            c = new a0();
        }

        a0() {
            super("CharMatcher.whitespace()");
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r3) {
            if ("\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * r3) >>> b) != r3) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet r3) {
            int r0 = 0;
        L4:
            if (r0 >= 32) goto L6;
            r3.set("\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt(r0));
            r0 = r0 + 1;
            goto L4
        }
    }

    private static final class b extends t {
        static final b b = null;

        static {
            b = new b();
        }

        private b() {
            super("CharMatcher.any()");
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher and(CharMatcher r1) {
            return (CharMatcher) Preconditions.checkNotNull(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String collapseFrom(CharSequence r1, char r2) {
            if (r1.length() != 0) goto L6;
            return "";
        L6:
            return String.valueOf(r2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int countIn(CharSequence r1) {
            return r1.length();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int indexIn(CharSequence r1) {
            if (r1.length() != 0) goto L5;
            return -1;
        L5:
            return 0;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int indexIn(CharSequence r1, int r2) {
            int r3 = r1.length();
            Preconditions.checkPositionIndex(r2, r3);
            if (r2 != r3) goto L6;
            return -1;
        L6:
            return r2;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int lastIndexIn(CharSequence r1) {
            return r1.length() - 1;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r1) {
            return true;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matchesAllOf(CharSequence r1) {
            Preconditions.checkNotNull(r1);
            return true;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matchesNoneOf(CharSequence r1) {
            if (r1.length() != 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher.g, com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher negate() {
            return CharMatcher.none();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher or(CharMatcher r1) {
            Preconditions.checkNotNull(r1);
            return this;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String removeFrom(CharSequence r1) {
            Preconditions.checkNotNull(r1);
            return "";
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String replaceFrom(CharSequence r1, char r2) {
            char[] r3 = new char[r1.length()];
            Arrays.fill(r3, r2);
            return new String(r3);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String replaceFrom(CharSequence r4, CharSequence r5) {
            StringBuilder r0 = new StringBuilder(r4.length() * r5.length());
            int r1 = 0;
        L4:
            if (r1 >= r4.length()) goto L7;
            r0.append(r5);
            r1 = r1 + 1;
            goto L4
        L7:
            return r0.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String trimFrom(CharSequence r1) {
            Preconditions.checkNotNull(r1);
            return "";
        }
    }

    private static final class c extends CharMatcher {
        private final char[] a;

        public c(CharSequence r1) {
            char[] r2 = r1.toString().toCharArray();
            this.a = r2;
            Arrays.sort(r2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character r1) {
            return super.apply2(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r2) {
            if (Arrays.binarySearch(this.a, r2) < 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet r5) {
            char[] r0 = this.a;
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L5;
            r5.set(r0[r2]);
            r2 = r2 + 1;
            goto L3
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            StringBuilder r0 = new StringBuilder("CharMatcher.anyOf(\"");
            char[] r1 = this.a;
            int r2 = r1.length;
            int r3 = 0;
        L3:
            if (r3 >= r2) goto L5;
            r0.append(CharMatcher.access$000(r1[r3]));
            r3 = r3 + 1;
            goto L3
        L5:
            r0.append("\")");
            return r0.toString();
        }
    }

    private static final class d extends t {
        static final d b = null;

        static {
            b = new d();
        }

        d() {
            super("CharMatcher.ascii()");
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r2) {
            if (r2 > 127) goto L5;
            return true;
        L5:
            return false;
        }
    }

    private static final class e extends CharMatcher {
        static final CharMatcher a = null;

        static {
            a = new e();
        }

        private e() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character r1) {
            return super.apply2(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r4) {
            if (r4 != ' ') goto L5;
        L27:
            return true;
        L5:
            if (r4 == 133) goto L27;
            if (r4 == 5760) goto L27;
            if (r4 != 8199) goto L11;
            return false;
        L11:
            if (r4 == 8287) goto L27;
            if (r4 == 12288) goto L27;
            if (r4 == 8232) goto L27;
            if (r4 == 8233) goto L27;
            switch(r4) {
                case 9: goto L27;
                case 10: goto L27;
                case 11: goto L27;
                case 12: goto L27;
                case 13: goto L27;
                default: goto L20;
            };
        L20:
            if (r4 >= 8192) goto L22;
        L24:
            return false;
        L22:
            if (r4 > 8202) goto L24;
            return true;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.breakingWhitespace()";
        }
    }

    private static final class f extends y {
        static final f d = null;

        static {
            d = new f();
        }

        private f() {
            super("CharMatcher.digit()", b(), a());
        }

        private static char[] a() {
            char[] r1 = new char[37];
            int r2 = 0;
        L3:
            if (r2 >= 37) goto L5;
            r1[r2] = (char) ("0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".charAt(r2) + '\t');
            r2 = r2 + 1;
            goto L3
        L5:
            return r1;
        }

        private static char[] b() {
            return "0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０".toCharArray();
        }
    }

    static abstract class g extends CharMatcher {
        g() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character r1) {
            return super.apply2(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher negate() {
            return new v(this);
        }
    }

    private static final class h extends CharMatcher {
        private final Predicate a;

        h(Predicate r1) {
            this.a = (Predicate) Preconditions.checkNotNull(r1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean apply(Character r2) {
            return this.a.apply(Preconditions.checkNotNull(r2));
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character r1) {
            return apply(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r2) {
            return this.a.apply(Character.valueOf(r2));
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.forPredicate(" + this.a + ")";
        }
    }

    private static final class i extends g {
        private final char a;
        private final char b;

        i(char r2, char r3) {
            if (r3 < r2) goto L5;
            boolean r0 = true;
        L6:
            Preconditions.checkArgument(r0);
            this.a = r2;
            this.b = r3;
            return;
        L5:
            r0 = false;
            goto L6
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r2) {
            if (this.a <= r2) goto L5;
        L7:
            return false;
        L5:
            if (r2 > this.b) goto L7;
            return true;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet r3) {
            r3.set(this.a, this.b + 1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.inRange('" + CharMatcher.access$000(this.a) + "', '" + CharMatcher.access$000(this.b) + "')";
        }
    }

    private static final class j extends y {
        static final j d = null;

        static {
            d = new j();
        }

        private j() {
            super("CharMatcher.invisible()", "\u0000\u007f\u00ad\u0600\u061c\u06dd\u070f\u08e2\u1680\u180e\u2000\u2028\u205f\u2066\u3000\ud800\ufeff\ufff9".toCharArray(), "  \u00ad\u0605\u061c\u06dd\u070f\u08e2\u1680\u180e\u200f \u2064\u206f\u3000\uf8ff\ufeff\ufffb".toCharArray());
        }
    }

    private static final class k extends g {
        private final char a;

        k(char r1) {
            this.a = r1;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher and(CharMatcher r2) {
            if (r2.matches(this.a) == false) goto L6;
            return this;
        L6:
            return CharMatcher.none();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r2) {
            if (r2 != this.a) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher.g, com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher negate() {
            return CharMatcher.isNot(this.a);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher or(CharMatcher r2) {
            if (r2.matches(this.a) == false) goto L6;
            return r2;
        L6:
            return super.or(r2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String replaceFrom(CharSequence r2, char r3) {
            return r2.toString().replace(this.a, r3);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet r2) {
            r2.set(this.a);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.is('" + CharMatcher.access$000(this.a) + "')";
        }
    }

    private static final class l extends g {
        private final char a;
        private final char b;

        l(char r1, char r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r2) {
            if (r2 != this.a) goto L5;
        L8:
            return true;
        L5:
            if (r2 == this.b) goto L8;
            return false;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet r2) {
            r2.set(this.a);
            r2.set(this.b);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.anyOf(\"" + CharMatcher.access$000(this.a) + CharMatcher.access$000(this.b) + "\")";
        }
    }

    private static final class m extends g {
        private final char a;

        m(char r1) {
            this.a = r1;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher and(CharMatcher r2) {
            if (r2.matches(this.a) == true) goto L5;
            return r2;
        L5:
            return super.and(r2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r2) {
            if (r2 == this.a) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher.g, com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher negate() {
            return CharMatcher.is(this.a);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher or(CharMatcher r2) {
            if (r2.matches(this.a) == false) goto L6;
            return CharMatcher.any();
        L6:
            return this;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet r3) {
            r3.set(0, this.a);
            r3.set(this.a + 1, 65536);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.isNot('" + CharMatcher.access$000(this.a) + "')";
        }
    }

    private static final class n extends CharMatcher {
        static final n a = null;

        static {
            a = new n();
        }

        private n() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character r1) {
            return super.apply2(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r1) {
            return Character.isDigit(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaDigit()";
        }
    }

    private static final class o extends t {
        static final o b = null;

        static {
            b = new o();
        }

        private o() {
            super("CharMatcher.javaIsoControl()");
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r2) {
            if (r2 > 31) goto L5;
        L10:
            return true;
        L5:
            if (r2 >= 127) goto L7;
        L9:
            return false;
        L7:
            if (r2 > 159) goto L9;
            goto L9
        }
    }

    private static final class p extends CharMatcher {
        static final p a = null;

        static {
            a = new p();
        }

        private p() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character r1) {
            return super.apply2(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r1) {
            return Character.isLetter(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLetter()";
        }
    }

    private static final class q extends CharMatcher {
        static final q a = null;

        static {
            a = new q();
        }

        private q() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character r1) {
            return super.apply2(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r1) {
            return Character.isLetterOrDigit(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLetterOrDigit()";
        }
    }

    private static final class r extends CharMatcher {
        static final r a = null;

        static {
            a = new r();
        }

        private r() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character r1) {
            return super.apply2(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r1) {
            return Character.isLowerCase(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaLowerCase()";
        }
    }

    private static final class s extends CharMatcher {
        static final s a = null;

        static {
            a = new s();
        }

        private s() {
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character r1) {
            return super.apply2(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r1) {
            return Character.isUpperCase(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.javaUpperCase()";
        }
    }

    static abstract class t extends g {
        private final String a;

        t(String r1) {
            this.a = (String) Preconditions.checkNotNull(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public final String toString() {
            return this.a;
        }
    }

    private static class u extends CharMatcher {
        final CharMatcher a;

        u(CharMatcher r1) {
            this.a = (CharMatcher) Preconditions.checkNotNull(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character r1) {
            return super.apply2(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int countIn(CharSequence r3) {
            return r3.length() - this.a.countIn(r3);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r2) {
            return !this.a.matches(r2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matchesAllOf(CharSequence r2) {
            return this.a.matchesNoneOf(r2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matchesNoneOf(CharSequence r2) {
            return this.a.matchesAllOf(r2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher negate() {
            return this.a;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet r4) {
            BitSet r0 = new BitSet();
            this.a.setBits(r0);
            r0.flip(0, 65536);
            r4.or(r0);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return this.a + ".negate()";
        }
    }

    static class v extends u {
        v(CharMatcher r1) {
            super(r1);
        }
    }

    private static final class w extends t {
        static final w b = null;

        static {
            b = new w();
        }

        private w() {
            super("CharMatcher.none()");
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher and(CharMatcher r1) {
            Preconditions.checkNotNull(r1);
            return this;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String collapseFrom(CharSequence r1, char r2) {
            return r1.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int countIn(CharSequence r1) {
            Preconditions.checkNotNull(r1);
            return 0;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int indexIn(CharSequence r1) {
            Preconditions.checkNotNull(r1);
            return -1;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int indexIn(CharSequence r1, int r2) {
            Preconditions.checkPositionIndex(r2, r1.length());
            return -1;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public int lastIndexIn(CharSequence r1) {
            Preconditions.checkNotNull(r1);
            return -1;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r1) {
            return false;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matchesAllOf(CharSequence r1) {
            if (r1.length() != 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matchesNoneOf(CharSequence r1) {
            Preconditions.checkNotNull(r1);
            return true;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher.g, com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher negate() {
            return CharMatcher.any();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public CharMatcher or(CharMatcher r1) {
            return (CharMatcher) Preconditions.checkNotNull(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String removeFrom(CharSequence r1) {
            return r1.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String replaceFrom(CharSequence r1, char r2) {
            return r1.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String replaceFrom(CharSequence r1, CharSequence r2) {
            Preconditions.checkNotNull(r2);
            return r1.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String trimFrom(CharSequence r1) {
            return r1.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String trimLeadingFrom(CharSequence r1) {
            return r1.toString();
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String trimTrailingFrom(CharSequence r1) {
            return r1.toString();
        }
    }

    private static final class x extends CharMatcher {
        final CharMatcher a;
        final CharMatcher b;

        x(CharMatcher r1, CharMatcher r2) {
            this.a = (CharMatcher) Preconditions.checkNotNull(r1);
            this.b = (CharMatcher) Preconditions.checkNotNull(r2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character r1) {
            return super.apply2(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r2) {
            if (this.a.matches(r2) == false) goto L5;
        L8:
            return true;
        L5:
            if (this.b.matches(r2) == true) goto L8;
            return false;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        void setBits(BitSet r2) {
            this.a.setBits(r2);
            this.b.setBits(r2);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return "CharMatcher.or(" + this.a + ", " + this.b + ")";
        }
    }

    private static class y extends CharMatcher {
        private final String a;
        private final char[] b;
        private final char[] c;

        y(String r5, char[] r6, char[] r7) {
            this.a = r5;
            this.b = r6;
            this.c = r7;
            if (r6.length != r7.length) goto L5;
            boolean r8 = true;
        L6:
            Preconditions.checkArgument(r8);
            int r9 = 0;
        L8:
            if (r9 >= r6.length) goto L21;
            if (r6[r9] > r7[r9]) goto L12;
            boolean r0 = true;
        L13:
            Preconditions.checkArgument(r0);
            int r1 = r9 + 1;
            if (r1 >= r6.length) goto L20;
            if (r7[r9] >= r6[r1]) goto L18;
            boolean r10 = true;
        L19:
            Preconditions.checkArgument(r10);
            goto L20
        L18:
            r10 = false;
        L20:
            r9 = r1;
            goto L8
        L12:
            r0 = false;
            goto L13
        L21:
            return;
        L5:
            r8 = false;
            goto L6
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher, com.applovin.exoplayer2.common.base.Predicate
        public /* bridge */ /* synthetic */ boolean apply(Character r1) {
            return super.apply2(r1);
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public boolean matches(char r4) {
            int r0 = Arrays.binarySearch(this.b, r4);
            if (r0 < 0) goto L5;
            return true;
        L5:
            int r1 = (~r0) - 1;
            if (r1 >= 0) goto L8;
        L10:
            return false;
        L8:
            if (r4 > this.c[r1]) goto L10;
            return true;
        }

        @Override // com.applovin.exoplayer2.common.base.CharMatcher
        public String toString() {
            return this.a;
        }
    }

    private static final class z extends y {
        static final z d = null;

        static {
            d = new z();
        }

        private z() {
            super("CharMatcher.singleWidth()", "\u0000־א׳\u0600ݐ\u0e00Ḁ℀ﭐﹰ｡".toCharArray(), "ӹ־ת״ۿݿ\u0e7f₯℺﷿\ufeffￜ".toCharArray());
        }
    }

    protected CharMatcher() {
    }

    static /* synthetic */ String access$000(char r0) {
        return showCharacter(r0);
    }

    public static CharMatcher any() {
        return b.b;
    }

    public static CharMatcher anyOf(CharSequence r4) {
        int r0 = r4.length();
        if (r0 == 0) goto L15;
        if (r0 == 1) goto L13;
        if (r0 == 2) goto L11;
        return new c(r4);
    L11:
        return isEither(r4.charAt(0), r4.charAt(1));
    L13:
        return is(r4.charAt(0));
    L15:
        return none();
    }

    public static CharMatcher ascii() {
        return d.b;
    }

    public static CharMatcher breakingWhitespace() {
        return e.a;
    }

    @Deprecated
    public static CharMatcher digit() {
        return f.d;
    }

    private String finishCollapseFrom(CharSequence r3, int r4, int r5, char r6, StringBuilder r7, boolean r8) {
    L2:
        if (r4 >= r5) goto L10;
        char r0 = r3.charAt(r4);
        if (matches(r0) == false) goto L7;
        if (r8 == true) goto L8;
        r7.append(r6);
        r8 = true;
    L8:
        r4 = r4 + 1;
        goto L2
    L7:
        r7.append(r0);
        r8 = false;
        goto L8
    L10:
        return r7.toString();
    }

    public static CharMatcher forPredicate(Predicate<? super Character> r1) {
        if ((r1 instanceof CharMatcher) == false) goto L6;
        return (CharMatcher) r1;
    L6:
        return new h(r1);
    }

    public static CharMatcher inRange(char r1, char r2) {
        return new i(r1, r2);
    }

    @Deprecated
    public static CharMatcher invisible() {
        return j.d;
    }

    public static CharMatcher is(char r1) {
        return new k(r1);
    }

    private static l isEither(char r1, char r2) {
        return new l(r1, r2);
    }

    public static CharMatcher isNot(char r1) {
        return new m(r1);
    }

    @Deprecated
    public static CharMatcher javaDigit() {
        return n.a;
    }

    public static CharMatcher javaIsoControl() {
        return o.b;
    }

    @Deprecated
    public static CharMatcher javaLetter() {
        return p.a;
    }

    @Deprecated
    public static CharMatcher javaLetterOrDigit() {
        return q.a;
    }

    @Deprecated
    public static CharMatcher javaLowerCase() {
        return r.a;
    }

    @Deprecated
    public static CharMatcher javaUpperCase() {
        return s.a;
    }

    public static CharMatcher none() {
        return w.b;
    }

    public static CharMatcher noneOf(CharSequence r0) {
        return anyOf(r0).negate();
    }

    private static String showCharacter(char r6) {
        char[] r0 = {'\\', 'u', 0, 0, 0, 0};
        int r1 = 0;
    L4:
        if (r1 >= 4) goto L7;
        r0[5 - r1] = "0123456789ABCDEF".charAt(r6 & 15);
        r6 = (char) (r6 >> 4);
        r1 = r1 + 1;
        goto L4
    L7:
        return String.copyValueOf(r0);
    }

    @Deprecated
    public static CharMatcher singleWidth() {
        return z.d;
    }

    public static CharMatcher whitespace() {
        return a0.c;
    }

    public CharMatcher and(CharMatcher r2) {
        return new a(this, r2);
    }

    @Deprecated
    /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method */
    public boolean apply2(Character r1) {
        return matches(r1.charValue());
    }

    @Override // com.applovin.exoplayer2.common.base.Predicate
    @Deprecated
    public /* bridge */ /* synthetic */ boolean apply(Character r1) {
        return apply2(r1);
    }

    public String collapseFrom(CharSequence r8, char r9) {
        int r3 = r8.length();
        int r1 = 0;
    L3:
        if (r1 >= r3) goto L16;
        char r2 = r8.charAt(r1);
        if (matches(r2) == false) goto L14;
        if (r2 != r9) goto L12;
        if (r1 != (r3 - 1)) goto L10;
    L11:
        r1 = r1 + 1;
        goto L14
    L10:
        if (matches(r8.charAt(r1 + 1)) == false) goto L11;
    L12:
        StringBuilder r5 = new StringBuilder(r3);
        r5.append(r8, 0, r1);
        r5.append(r9);
        return finishCollapseFrom(r8, r1 + 1, r3, r9, r5, true);
    L14:
        r1 = r1 + 1;
        goto L3
    L16:
        return r8.toString();
    }

    public int countIn(CharSequence r4) {
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r0 >= r4.length()) goto L9;
        if (matches(r4.charAt(r0)) == false) goto L8;
        r1 = r1 + 1;
    L8:
        r0 = r0 + 1;
        goto L4
    L9:
        return r1;
    }

    public int indexIn(CharSequence r2) {
        return indexIn(r2, 0);
    }

    public int indexIn(CharSequence r3, int r4) {
        int r0 = r3.length();
        Preconditions.checkPositionIndex(r4, r0);
    L3:
        if (r4 >= r0) goto L8;
        if (matches(r3.charAt(r4)) == true) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return r4;
    L8:
        return -1;
    }

    public int lastIndexIn(CharSequence r3) {
        int r0 = r3.length() - 1;
    L3:
        if (r0 < 0) goto L8;
        if (matches(r3.charAt(r0)) == true) goto L6;
        r0 = r0 - 1;
        goto L3
    L6:
        return r0;
    L8:
        return -1;
    }

    public abstract boolean matches(char r1);

    public boolean matchesAllOf(CharSequence r4) {
        int r0 = r4.length() - 1;
    L3:
        if (r0 < 0) goto L9;
        if (matches(r4.charAt(r0)) == false) goto L6;
        r0 = r0 - 1;
        goto L3
    L6:
        return false;
    L9:
        return true;
    }

    public boolean matchesAnyOf(CharSequence r1) {
        return !matchesNoneOf(r1);
    }

    public boolean matchesNoneOf(CharSequence r2) {
        if (indexIn(r2) != (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    public CharMatcher negate() {
        return new u(this);
    }

    public CharMatcher or(CharMatcher r2) {
        return new x(this, r2);
    }

    public String removeFrom(CharSequence r6) {
        String r7 = r6.toString();
        int r0 = indexIn(r7);
        if (r0 != (-1)) goto L5;
        return r7;
    L5:
        char[] r8 = r7.toCharArray();
        int r2 = 1;
    L6:
        r0 = r0 + 1;
    L8:
        if (r0 == r8.length) goto L10;
        if (matches(r8[r0]) == true) goto L13;
        r8[r0 - r2] = r8[r0];
        r0 = r0 + 1;
        goto L8
    L13:
        r2 = r2 + 1;
        goto L6
    L10:
        return new String(r8, 0, r0 - r2);
    }

    public String replaceFrom(CharSequence r3, char r4) {
        String r5 = r3.toString();
        int r0 = indexIn(r5);
        if (r0 != (-1)) goto L5;
        return r5;
    L5:
        char[] r6 = r5.toCharArray();
        r6[r0] = r4;
    L6:
        r0 = r0 + 1;
        if (r0 >= r6.length) goto L12;
        if (matches(r6[r0]) == false) goto L6;
        r6[r0] = r4;
        goto L6
    L12:
        return new String(r6);
    }

    public String replaceFrom(CharSequence r8, CharSequence r9) {
        int r0 = r9.length();
        if (r0 == 0) goto L5;
        int r1 = 0;
        if (r0 == 1) goto L9;
        String r10 = r8.toString();
        int r2 = indexIn(r10);
        if (r2 != (-1)) goto L13;
        return r10;
    L13:
        int r4 = r10.length();
        StringBuilder r5 = new StringBuilder(((r4 * 3) / 2) + 16);
    L14:
        r5.append(r10, r1, r2);
        r5.append(r9);
        r1 = r2 + 1;
        r2 = indexIn(r10, r1);
        if (r2 != (-1)) goto L14;
        r5.append(r10, r1, r4);
        return r5.toString();
    L9:
        return replaceFrom(r8, r9.charAt(0));
    L5:
        return removeFrom(r8);
    }

    public String retainFrom(CharSequence r2) {
        return negate().removeFrom(r2);
    }

    void setBits(BitSet r3) {
        int r0 = 65535;
    L3:
        if (r0 < 0) goto L8;
        if (matches((char) r0) == false) goto L7;
        r3.set(r0);
    L7:
        r0 = r0 - 1;
        goto L3
    }

    public String toString() {
        return super.toString();
    }

    public String trimAndCollapseFrom(CharSequence r11, char r12) {
        int r0 = r11.length();
        int r1 = r0 - 1;
        int r5 = 0;
    L3:
        if (r5 >= r0) goto L7;
        if (matches(r11.charAt(r5)) == false) goto L7;
        r5 = r5 + 1;
    L7:
        int r2 = r1;
    L8:
        if (r2 <= r5) goto L12;
        if (matches(r11.charAt(r2)) == false) goto L12;
        r2 = r2 - 1;
    L12:
        if (r5 != 0) goto L15;
        if (r2 != r1) goto L15;
        return collapseFrom(r11, r12);
    L15:
        int r6 = r2 + 1;
        return finishCollapseFrom(r11, r5, r6, r12, new StringBuilder(r6 - r5), false);
    }

    public String trimFrom(CharSequence r4) {
        int r0 = r4.length();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        if (matches(r4.charAt(r1)) == false) goto L8;
        r1 = r1 + 1;
    L8:
        int r2 = r0 - 1;
    L9:
        if (r2 <= r1) goto L15;
        if (matches(r4.charAt(r2)) == false) goto L15;
        r2 = r2 - 1;
    L15:
        return r4.subSequence(r1, r2 + 1).toString();
    }

    public String trimLeadingFrom(CharSequence r4) {
        int r0 = r4.length();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        if (matches(r4.charAt(r1)) == false) goto L7;
        r1 = r1 + 1;
        goto L3
    L7:
        return r4.subSequence(r1, r0).toString();
    L9:
        return "";
    }

    public String trimTrailingFrom(CharSequence r3) {
        int r0 = r3.length() - 1;
    L3:
        if (r0 < 0) goto L9;
        if (matches(r3.charAt(r0)) == false) goto L7;
        r0 = r0 - 1;
        goto L3
    L7:
        return r3.subSequence(0, r0 + 1).toString();
    L9:
        return "";
    }
}
