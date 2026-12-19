package org.jsoup.parser;

/* JADX INFO: loaded from: classes12.dex */
abstract class Token {
    TokenType a;

    public static final enum TokenType extends Enum<TokenType> {
        private static final /* synthetic */ TokenType[] $VALUES = null;
        public static final TokenType Character = null;
        public static final TokenType Comment = null;
        public static final TokenType Doctype = null;
        public static final TokenType EOF = null;
        public static final TokenType EndTag = null;
        public static final TokenType StartTag = null;

        static {
            TokenType r0 = new TokenType("Doctype", 0);
            Doctype = r0;
            TokenType r1 = new TokenType("StartTag", 1);
            StartTag = r1;
            TokenType r3 = new TokenType("EndTag", 2);
            EndTag = r3;
            TokenType r5 = new TokenType("Comment", 3);
            Comment = r5;
            TokenType r7 = new TokenType("Character", 4);
            Character = r7;
            TokenType r9 = new TokenType("EOF", 5);
            EOF = r9;
            $VALUES = new TokenType[]{r0, r1, r3, r5, r7, r9};
        }

        private TokenType(String r1, int r2) {
            super(r1, r2);
        }

        public static TokenType valueOf(String r1) {
            return (TokenType) Enum.valueOf(TokenType.class, r1);
        }

        public static TokenType[] values() {
            return (TokenType[]) $VALUES.clone();
        }
    }

    static /* synthetic */ class a {
    }

    static final class b extends c {
        b(String r1) {
            p(r1);
        }

        @Override // org.jsoup.parser.Token.c
        public String toString() {
            return "<![CDATA[" + q() + "]]>";
        }
    }

    static class c extends Token {
        private String b;

        c() {
            super(null);
            this.a = TokenType.Character;
        }

        @Override // org.jsoup.parser.Token
        Token m() {
            this.b = null;
            return this;
        }

        c p(String r1) {
            this.b = r1;
            return this;
        }

        String q() {
            return this.b;
        }

        public String toString() {
            return q();
        }
    }

    static final class d extends Token {
        private final StringBuilder b;
        private String c;
        boolean d;

        d() {
            super(null);
            this.b = new StringBuilder();
            this.d = false;
            this.a = TokenType.Comment;
        }

        private void r() {
            String r0 = this.c;
            if (r0 == null) goto L6;
            this.b.append(r0);
            this.c = null;
            return;
        }

        @Override // org.jsoup.parser.Token
        Token m() {
            Token.n(this.b);
            this.c = null;
            this.d = false;
            return this;
        }

        final d p(char r2) {
            r();
            this.b.append(r2);
            return this;
        }

        final d q(String r2) {
            r();
            if (this.b.length() != 0) goto L5;
            this.c = r2;
        L6:
            return this;
        L5:
            this.b.append(r2);
            goto L6
        }

        String s() {
            String r0 = this.c;
            if (r0 == null) goto L6;
            return r0;
        L6:
            return this.b.toString();
        }

        public String toString() {
            return "<!--" + s() + "-->";
        }
    }

    static final class e extends Token {
        final StringBuilder b;
        String c;
        final StringBuilder d;
        final StringBuilder e;
        boolean f;

        e() {
            super(null);
            this.b = new StringBuilder();
            this.c = null;
            this.d = new StringBuilder();
            this.e = new StringBuilder();
            this.f = false;
            this.a = TokenType.Doctype;
        }

        @Override // org.jsoup.parser.Token
        Token m() {
            Token.n(this.b);
            this.c = null;
            Token.n(this.d);
            Token.n(this.e);
            this.f = false;
            return this;
        }

        String p() {
            return this.b.toString();
        }

        String q() {
            return this.c;
        }

        String r() {
            return this.d.toString();
        }

        public String s() {
            return this.e.toString();
        }

        public boolean t() {
            return this.f;
        }
    }

    static final class f extends Token {
        f() {
            super(null);
            this.a = TokenType.EOF;
        }

        @Override // org.jsoup.parser.Token
        Token m() {
            return this;
        }
    }

    static final class g extends i {
        g() {
            this.a = TokenType.EndTag;
        }

        public String toString() {
            StringBuilder r0 = new StringBuilder();
            r0.append("</");
            String r1 = this.b;
            if (r1 != null) goto L6;
            r1 = "(unset)";
        L6:
            r0.append(r1);
            r0.append(">");
            return r0.toString();
        }
    }

    static final class h extends i {
        h() {
            this.a = TokenType.StartTag;
        }

        @Override // org.jsoup.parser.Token.i
        i E() {
            super.E();
            this.j = null;
            return this;
        }

        h G(String r1, org.jsoup.nodes.b r2) {
            this.b = r1;
            this.j = r2;
            this.c = org.jsoup.internal.a.a(r1);
            return this;
        }

        @Override // org.jsoup.parser.Token.i, org.jsoup.parser.Token
        /* bridge */ /* synthetic */ Token m() {
            return E();
        }

        public String toString() {
            org.jsoup.nodes.b r0 = this.j;
            if (r0 != null) goto L5;
        L9:
            StringBuilder r1 = new StringBuilder();
            r1.append("<");
            String r2 = A();
        L7:
            r1.append(r2);
            r1.append(">");
            return r1.toString();
        L5:
            if (r0.size() <= 0) goto L9;
            r1 = new StringBuilder();
            r1.append("<");
            r1.append(A());
            r1.append(" ");
            r2 = this.j.toString();
            goto L7
        }
    }

    static abstract class i extends Token {
        protected String b;
        protected String c;
        private String d;
        private StringBuilder e;
        private String f;
        private boolean g;
        private boolean h;
        boolean i;
        org.jsoup.nodes.b j;

        i() {
            super(null);
            this.e = new StringBuilder();
            this.g = false;
            this.h = false;
            this.i = false;
        }

        private void w() {
            this.h = true;
            String r0 = this.f;
            if (r0 == null) goto L6;
            this.e.append(r0);
            this.f = null;
            return;
        }

        final String A() {
            String r0 = this.b;
            if (r0 != null) goto L5;
        L8:
            boolean r1 = true;
        L9:
            org.jsoup.helper.a.b(r1);
            return this.b;
        L5:
            if (r0.length() == 0) goto L8;
            r1 = false;
            goto L9
        }

        final i B(String r1) {
            this.b = r1;
            this.c = org.jsoup.internal.a.a(r1);
            return this;
        }

        final void C() {
            if (this.j != null) goto L5;
            this.j = new org.jsoup.nodes.b();
        L5:
            String r0 = this.d;
            if (r0 == null) goto L20;
            String r1 = r0.trim();
            this.d = r1;
            if (r1.length() <= 0) goto L20;
            if (this.h == false) goto L16;
            if (this.e.length() <= 0) goto L14;
            String r2 = this.e.toString();
        L19:
            this.j.f(this.d, r2);
            goto L20
        L14:
            r2 = this.f;
            goto L19
        L16:
            if (this.g == false) goto L18;
            r2 = "";
            goto L19
        L18:
            r2 = null;
        L20:
            this.d = null;
            this.g = false;
            this.h = false;
            Token.n(this.e);
            this.f = null;
        }

        final String D() {
            return this.c;
        }

        i E() {
            this.b = null;
            this.c = null;
            this.d = null;
            Token.n(this.e);
            this.f = null;
            this.g = false;
            this.h = false;
            this.i = false;
            this.j = null;
            return this;
        }

        final void F() {
            this.g = true;
        }

        @Override // org.jsoup.parser.Token
        /* bridge */ /* synthetic */ Token m() {
            return E();
        }

        final void p(char r1) {
            q(String.valueOf(r1));
        }

        final void q(String r2) {
            String r0 = this.d;
            if (r0 == null) goto L6;
            r2 = r0.concat(r2);
        L6:
            this.d = r2;
        }

        final void r(char r2) {
            w();
            this.e.append(r2);
        }

        final void s(String r2) {
            w();
            if (this.e.length() != 0) goto L5;
            this.f = r2;
            return;
        L5:
            this.e.append(r2);
        }

        final void t(int[] r5) {
            w();
            int r0 = r5.length;
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            int r2 = r5[r1];
            this.e.appendCodePoint(r2);
            r1 = r1 + 1;
            goto L3
        }

        final void u(char r1) {
            v(String.valueOf(r1));
        }

        final void v(String r2) {
            String r0 = this.b;
            if (r0 == null) goto L6;
            r2 = r0.concat(r2);
        L6:
            this.b = r2;
            this.c = org.jsoup.internal.a.a(r2);
        }

        final void x() {
            if (this.d == null) goto L6;
            C();
            return;
        }

        final org.jsoup.nodes.b y() {
            if (this.j != null) goto L6;
            this.j = new org.jsoup.nodes.b();
        L6:
            return this.j;
        }

        final boolean z() {
            return this.i;
        }
    }

    private Token() {
    }

    /* synthetic */ Token(a r1) {
        this();
    }

    static void n(StringBuilder r2) {
        if (r2 == null) goto L5;
        r2.delete(0, r2.length());
        return;
    }

    final c a() {
        return (c) this;
    }

    final d b() {
        return (d) this;
    }

    final e c() {
        return (e) this;
    }

    final g d() {
        return (g) this;
    }

    final h e() {
        return (h) this;
    }

    final boolean f() {
        return this instanceof b;
    }

    final boolean g() {
        if (this.a != TokenType.Character) goto L5;
        return true;
    L5:
        return false;
    }

    final boolean h() {
        if (this.a != TokenType.Comment) goto L5;
        return true;
    L5:
        return false;
    }

    final boolean i() {
        if (this.a != TokenType.Doctype) goto L5;
        return true;
    L5:
        return false;
    }

    final boolean j() {
        if (this.a != TokenType.EOF) goto L5;
        return true;
    L5:
        return false;
    }

    final boolean k() {
        if (this.a != TokenType.EndTag) goto L5;
        return true;
    L5:
        return false;
    }

    final boolean l() {
        if (this.a != TokenType.StartTag) goto L5;
        return true;
    L5:
        return false;
    }

    abstract Token m();

    String o() {
        return getClass().getSimpleName();
    }
}
