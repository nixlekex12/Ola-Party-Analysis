package org.jsoup.parser;

import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes12.dex */
abstract enum HtmlTreeBuilderState extends Enum<HtmlTreeBuilderState> {
    private static final /* synthetic */ HtmlTreeBuilderState[] $VALUES = null;
    public static final HtmlTreeBuilderState AfterAfterBody = null;
    public static final HtmlTreeBuilderState AfterAfterFrameset = null;
    public static final HtmlTreeBuilderState AfterBody = null;
    public static final HtmlTreeBuilderState AfterFrameset = null;
    public static final HtmlTreeBuilderState AfterHead = null;
    public static final HtmlTreeBuilderState BeforeHead = null;
    public static final HtmlTreeBuilderState BeforeHtml = null;
    public static final HtmlTreeBuilderState ForeignContent = null;
    public static final HtmlTreeBuilderState InBody = null;
    public static final HtmlTreeBuilderState InCaption = null;
    public static final HtmlTreeBuilderState InCell = null;
    public static final HtmlTreeBuilderState InColumnGroup = null;
    public static final HtmlTreeBuilderState InFrameset = null;
    public static final HtmlTreeBuilderState InHead = null;
    public static final HtmlTreeBuilderState InHeadNoscript = null;
    public static final HtmlTreeBuilderState InRow = null;
    public static final HtmlTreeBuilderState InSelect = null;
    public static final HtmlTreeBuilderState InSelectInTable = null;
    public static final HtmlTreeBuilderState InTable = null;
    public static final HtmlTreeBuilderState InTableBody = null;
    public static final HtmlTreeBuilderState InTableText = null;
    public static final HtmlTreeBuilderState Initial = null;
    public static final HtmlTreeBuilderState Text = null;
    private static final String nullString = null;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Token.TokenType.values().length];
            a = r0;
            r0[Token.TokenType.Comment.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L16:
            a[Token.TokenType.Doctype.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L20:
            a[Token.TokenType.StartTag.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L26:
            a[Token.TokenType.EndTag.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L18:
            a[Token.TokenType.Character.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L22:
            a[Token.TokenType.EOF.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    static final class b {
        static final String[] A = null;
        static final String[] B = null;
        static final String[] C = null;
        static final String[] D = null;
        static final String[] E = null;
        static final String[] F = null;
        static final String[] G = null;
        static final String[] H = null;
        static final String[] I = null;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        static final String[] f1044J = null;
        static final String[] K = null;
        static final String[] L = null;
        static final String[] a = null;
        static final String[] b = null;
        static final String[] c = null;
        static final String[] d = null;
        static final String[] e = null;
        static final String[] f = null;
        static final String[] g = null;
        static final String[] h = null;
        static final String[] i = null;
        static final String[] j = null;
        static final String[] k = null;
        static final String[] l = null;
        static final String[] m = null;
        static final String[] n = null;
        static final String[] o = null;
        static final String[] p = null;
        static final String[] q = null;
        static final String[] r = null;
        static final String[] s = null;
        static final String[] t = null;
        static final String[] u = null;
        static final String[] v = null;
        static final String[] w = null;
        static final String[] x = null;
        static final String[] y = null;
        static final String[] z = null;

        static {
            a = new String[]{"base", "basefont", "bgsound", "command", "link"};
            b = new String[]{"noframes", "style"};
            c = new String[]{"body", "br", "html"};
            d = new String[]{"body", "html"};
            e = new String[]{"body", "br", "head", "html"};
            f = new String[]{"basefont", "bgsound", "link", "meta", "noframes", "style"};
            g = new String[]{"base", "basefont", "bgsound", "command", "link", "meta", "noframes", "script", "style", "title"};
            h = new String[]{"address", "article", "aside", "blockquote", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "menu", "nav", "ol", "p", "section", "summary", "ul"};
            i = new String[]{"h1", "h2", "h3", "h4", "h5", "h6"};
            j = new String[]{"address", "div", "p"};
            k = new String[]{"dd", "dt"};
            l = new String[]{"b", "big", "code", "em", "font", "i", "s", "small", "strike", "strong", "tt", "u"};
            m = new String[]{"applet", "marquee", "object"};
            n = new String[]{"area", "br", "embed", "img", "keygen", "wbr"};
            o = new String[]{RemoteMessageConst.MessageBody.PARAM, "source", "track"};
            p = new String[]{"action", "name", "prompt"};
            q = new String[]{"caption", "col", "colgroup", "frame", "head", "tbody", "td", "tfoot", "th", "thead", "tr"};
            r = new String[]{"address", "article", "aside", "blockquote", "button", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "listing", "menu", "nav", "ol", "pre", "section", "summary", "ul"};
            s = new String[]{"a", "b", "big", "code", "em", "font", "i", "nobr", "s", "small", "strike", "strong", "tt", "u"};
            t = new String[]{"table", "tbody", "tfoot", "thead", "tr"};
            u = new String[]{"tbody", "tfoot", "thead"};
            v = new String[]{"td", "th", "tr"};
            w = new String[]{"script", "style"};
            x = new String[]{"td", "th"};
            y = new String[]{"body", "caption", "col", "colgroup", "html"};
            z = new String[]{"table", "tbody", "tfoot", "thead", "tr"};
            A = new String[]{"caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr"};
            B = new String[]{"body", "caption", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
            C = new String[]{"table", "tbody", "tfoot", "thead", "tr"};
            D = new String[]{"caption", "col", "colgroup", "tbody", "tfoot", "thead"};
            E = new String[]{"body", "caption", "col", "colgroup", "html", "td", "th", "tr"};
            F = new String[]{"caption", "col", "colgroup", "tbody", "tfoot", "thead", "tr"};
            G = new String[]{"body", "caption", "col", "colgroup", "html", "td", "th"};
            H = new String[]{"input", "keygen", "textarea"};
            I = new String[]{"caption", "table", "tbody", "td", "tfoot", "th", "thead", "tr"};
            f1044J = new String[]{"tbody", "tfoot", "thead"};
            K = new String[]{"head", "noscript"};
            L = new String[]{"body", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
        }
    }

    static {
        final String r1 = "Initial";
        final int r2 = 0;
        HtmlTreeBuilderState r0 = new AnonymousClass1(r1, r2);
        Initial = r0;
        final String r3 = "BeforeHtml";
        final int r4 = 1;
        HtmlTreeBuilderState r5 = new AnonymousClass2(r3, r4);
        BeforeHtml = r5;
        final String r6 = "BeforeHead";
        final int r7 = 2;
        HtmlTreeBuilderState r8 = new AnonymousClass3(r6, r7);
        BeforeHead = r8;
        final String r9 = "InHead";
        final int r10 = 3;
        HtmlTreeBuilderState r11 = new AnonymousClass4(r9, r10);
        InHead = r11;
        final String r12 = "InHeadNoscript";
        final int r13 = 4;
        HtmlTreeBuilderState r14 = new AnonymousClass5(r12, r13);
        InHeadNoscript = r14;
        final String r15 = "AfterHead";
        final int r16 = 5;
        HtmlTreeBuilderState r17 = new AnonymousClass6(r15, r16);
        AfterHead = r17;
        final String r18 = "InBody";
        final int r19 = 6;
        HtmlTreeBuilderState r110 = new AnonymousClass7(r18, r19);
        InBody = r110;
        final String r111 = "Text";
        final int r112 = 7;
        HtmlTreeBuilderState r113 = new AnonymousClass8(r111, r112);
        Text = r113;
        final String r114 = "InTable";
        final int r115 = 8;
        HtmlTreeBuilderState r116 = new AnonymousClass9(r114, r115);
        InTable = r116;
        final String r117 = "InTableText";
        final int r118 = 9;
        HtmlTreeBuilderState r119 = new AnonymousClass10(r117, r118);
        InTableText = r119;
        final String r120 = "InCaption";
        final int r20 = 10;
        HtmlTreeBuilderState r121 = new AnonymousClass11(r120, r20);
        InCaption = r121;
        final String r21 = "InColumnGroup";
        final int r22 = 11;
        HtmlTreeBuilderState r122 = new AnonymousClass12(r21, r22);
        InColumnGroup = r122;
        final String r23 = "InTableBody";
        final int r24 = 12;
        HtmlTreeBuilderState r25 = new AnonymousClass13(r23, r24);
        InTableBody = r25;
        final String r26 = "InRow";
        final int r27 = 13;
        HtmlTreeBuilderState r28 = new AnonymousClass14(r26, r27);
        InRow = r28;
        final String r29 = "InCell";
        final int r30 = 14;
        HtmlTreeBuilderState r31 = new AnonymousClass15(r29, r30);
        InCell = r31;
        final String r32 = "InSelect";
        final int r33 = 15;
        HtmlTreeBuilderState r34 = new AnonymousClass16(r32, r33);
        InSelect = r34;
        final String r35 = "InSelectInTable";
        final int r36 = 16;
        HtmlTreeBuilderState r37 = new AnonymousClass17(r35, r36);
        InSelectInTable = r37;
        final String r38 = "AfterBody";
        final int r39 = 17;
        HtmlTreeBuilderState r40 = new AnonymousClass18(r38, r39);
        AfterBody = r40;
        final String r41 = "InFrameset";
        final int r42 = 18;
        HtmlTreeBuilderState r43 = new AnonymousClass19(r41, r42);
        InFrameset = r43;
        final String r44 = "AfterFrameset";
        final int r45 = 19;
        HtmlTreeBuilderState r46 = new AnonymousClass20(r44, r45);
        AfterFrameset = r46;
        final String r47 = "AfterAfterBody";
        final int r48 = 20;
        HtmlTreeBuilderState r49 = new AnonymousClass21(r47, r48);
        AfterAfterBody = r49;
        final String r50 = "AfterAfterFrameset";
        final int r51 = 21;
        HtmlTreeBuilderState r52 = new AnonymousClass22(r50, r51);
        AfterAfterFrameset = r52;
        final String r53 = "ForeignContent";
        final int r54 = 22;
        HtmlTreeBuilderState r55 = new AnonymousClass23(r53, r54);
        ForeignContent = r55;
        $VALUES = new HtmlTreeBuilderState[]{r0, r5, r8, r11, r14, r17, r110, r113, r116, r119, r121, r122, r25, r28, r31, r34, r37, r40, r43, r46, r49, r52, r55};
        nullString = String.valueOf(0);
    }

    private HtmlTreeBuilderState(String r1, int r2) {
        super(r1, r2);
    }

    /* synthetic */ HtmlTreeBuilderState(String r1, int r2, AnonymousClass1 r3) {
        this(r1, r2);
    }

    static /* synthetic */ boolean access$100(Token r0) {
        return isWhitespace(r0);
    }

    static /* synthetic */ void access$200(Token.h r0, org.jsoup.parser.b r1) {
        handleRcData(r0, r1);
    }

    static /* synthetic */ void access$300(Token.h r0, org.jsoup.parser.b r1) {
        handleRawtext(r0, r1);
    }

    static /* synthetic */ String access$400() {
        return nullString;
    }

    static /* synthetic */ boolean access$500(String r0) {
        return isWhitespace(r0);
    }

    private static void handleRawtext(Token.h r2, org.jsoup.parser.b r3) {
        r3.c.v(TokeniserState.Rawtext);
        r3.f0();
        r3.D0(Text);
        r3.N(r2);
    }

    private static void handleRcData(Token.h r2, org.jsoup.parser.b r3) {
        r3.c.v(TokeniserState.Rcdata);
        r3.f0();
        r3.D0(Text);
        r3.N(r2);
    }

    private static boolean isWhitespace(String r0) {
        return org.jsoup.internal.b.f(r0);
    }

    private static boolean isWhitespace(Token r1) {
        if (r1.g() == true) goto L5;
        return false;
    L5:
        return org.jsoup.internal.b.f(r1.a().q());
    }

    public static HtmlTreeBuilderState valueOf(String r1) {
        return (HtmlTreeBuilderState) Enum.valueOf(HtmlTreeBuilderState.class, r1);
    }

    public static HtmlTreeBuilderState[] values() {
        return (HtmlTreeBuilderState[]) $VALUES.clone();
    }

    abstract boolean process(Token r1, org.jsoup.parser.b r2);
}
