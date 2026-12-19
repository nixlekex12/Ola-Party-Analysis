package org.jsoup.parser;

import okio.Utf8;

/* JADX INFO: loaded from: classes12.dex */
abstract enum TokeniserState extends Enum<TokeniserState> {
    private static final /* synthetic */ TokeniserState[] $VALUES = null;
    public static final TokeniserState AfterAttributeName = null;
    public static final TokeniserState AfterAttributeValue_quoted = null;
    public static final TokeniserState AfterDoctypeName = null;
    public static final TokeniserState AfterDoctypePublicIdentifier = null;
    public static final TokeniserState AfterDoctypePublicKeyword = null;
    public static final TokeniserState AfterDoctypeSystemIdentifier = null;
    public static final TokeniserState AfterDoctypeSystemKeyword = null;
    public static final TokeniserState AttributeName = null;
    public static final TokeniserState AttributeValue_doubleQuoted = null;
    public static final TokeniserState AttributeValue_singleQuoted = null;
    public static final TokeniserState AttributeValue_unquoted = null;
    public static final TokeniserState BeforeAttributeName = null;
    public static final TokeniserState BeforeAttributeValue = null;
    public static final TokeniserState BeforeDoctypeName = null;
    public static final TokeniserState BeforeDoctypePublicIdentifier = null;
    public static final TokeniserState BeforeDoctypeSystemIdentifier = null;
    public static final TokeniserState BetweenDoctypePublicAndSystemIdentifiers = null;
    public static final TokeniserState BogusComment = null;
    public static final TokeniserState BogusDoctype = null;
    public static final TokeniserState CdataSection = null;
    public static final TokeniserState CharacterReferenceInData = null;
    public static final TokeniserState CharacterReferenceInRcdata = null;
    public static final TokeniserState Comment = null;
    public static final TokeniserState CommentEnd = null;
    public static final TokeniserState CommentEndBang = null;
    public static final TokeniserState CommentEndDash = null;
    public static final TokeniserState CommentStart = null;
    public static final TokeniserState CommentStartDash = null;
    public static final TokeniserState Data = null;
    public static final TokeniserState Doctype = null;
    public static final TokeniserState DoctypeName = null;
    public static final TokeniserState DoctypePublicIdentifier_doubleQuoted = null;
    public static final TokeniserState DoctypePublicIdentifier_singleQuoted = null;
    public static final TokeniserState DoctypeSystemIdentifier_doubleQuoted = null;
    public static final TokeniserState DoctypeSystemIdentifier_singleQuoted = null;
    public static final TokeniserState EndTagOpen = null;
    public static final TokeniserState MarkupDeclarationOpen = null;
    public static final TokeniserState PLAINTEXT = null;
    public static final TokeniserState RCDATAEndTagName = null;
    public static final TokeniserState RCDATAEndTagOpen = null;
    public static final TokeniserState Rawtext = null;
    public static final TokeniserState RawtextEndTagName = null;
    public static final TokeniserState RawtextEndTagOpen = null;
    public static final TokeniserState RawtextLessthanSign = null;
    public static final TokeniserState Rcdata = null;
    public static final TokeniserState RcdataLessthanSign = null;
    public static final TokeniserState ScriptData = null;
    public static final TokeniserState ScriptDataDoubleEscapeEnd = null;
    public static final TokeniserState ScriptDataDoubleEscapeStart = null;
    public static final TokeniserState ScriptDataDoubleEscaped = null;
    public static final TokeniserState ScriptDataDoubleEscapedDash = null;
    public static final TokeniserState ScriptDataDoubleEscapedDashDash = null;
    public static final TokeniserState ScriptDataDoubleEscapedLessthanSign = null;
    public static final TokeniserState ScriptDataEndTagName = null;
    public static final TokeniserState ScriptDataEndTagOpen = null;
    public static final TokeniserState ScriptDataEscapeStart = null;
    public static final TokeniserState ScriptDataEscapeStartDash = null;
    public static final TokeniserState ScriptDataEscaped = null;
    public static final TokeniserState ScriptDataEscapedDash = null;
    public static final TokeniserState ScriptDataEscapedDashDash = null;
    public static final TokeniserState ScriptDataEscapedEndTagName = null;
    public static final TokeniserState ScriptDataEscapedEndTagOpen = null;
    public static final TokeniserState ScriptDataEscapedLessthanSign = null;
    public static final TokeniserState ScriptDataLessthanSign = null;
    public static final TokeniserState SelfClosingStartTag = null;
    public static final TokeniserState TagName = null;
    public static final TokeniserState TagOpen = null;
    static final char[] attributeDoubleValueCharsSorted = null;
    static final char[] attributeNameCharsSorted = null;
    static final char[] attributeSingleValueCharsSorted = null;
    static final char[] attributeValueUnquoted = null;
    private static final String replacementStr = null;

    static {
        final String r1 = "Data";
        final int r2 = 0;
        TokeniserState r0 = new AnonymousClass1(r1, r2);
        Data = r0;
        final String r3 = "CharacterReferenceInData";
        final int r4 = 1;
        TokeniserState r5 = new AnonymousClass2(r3, r4);
        CharacterReferenceInData = r5;
        final String r6 = "Rcdata";
        final int r7 = 2;
        TokeniserState r8 = new AnonymousClass3(r6, r7);
        Rcdata = r8;
        final String r9 = "CharacterReferenceInRcdata";
        final int r10 = 3;
        TokeniserState r11 = new AnonymousClass4(r9, r10);
        CharacterReferenceInRcdata = r11;
        final String r12 = "Rawtext";
        final int r13 = 4;
        TokeniserState r14 = new AnonymousClass5(r12, r13);
        Rawtext = r14;
        final String r15 = "ScriptData";
        final int r16 = 5;
        TokeniserState r17 = new AnonymousClass6(r15, r16);
        ScriptData = r17;
        final String r18 = "PLAINTEXT";
        final int r19 = 6;
        TokeniserState r110 = new AnonymousClass7(r18, r19);
        PLAINTEXT = r110;
        final String r111 = "TagOpen";
        final int r112 = 7;
        TokeniserState r113 = new AnonymousClass8(r111, r112);
        TagOpen = r113;
        final String r114 = "EndTagOpen";
        final int r115 = 8;
        TokeniserState r116 = new AnonymousClass9(r114, r115);
        EndTagOpen = r116;
        final String r117 = "TagName";
        final int r118 = 9;
        TokeniserState r119 = new AnonymousClass10(r117, r118);
        TagName = r119;
        final String r120 = "RcdataLessthanSign";
        final int r20 = 10;
        TokeniserState r121 = new AnonymousClass11(r120, r20);
        RcdataLessthanSign = r121;
        final String r21 = "RCDATAEndTagOpen";
        final int r22 = 11;
        TokeniserState r122 = new AnonymousClass12(r21, r22);
        RCDATAEndTagOpen = r122;
        final String r23 = "RCDATAEndTagName";
        final int r24 = 12;
        TokeniserState r25 = new AnonymousClass13(r23, r24);
        RCDATAEndTagName = r25;
        final String r26 = "RawtextLessthanSign";
        final int r27 = 13;
        TokeniserState r28 = new AnonymousClass14(r26, r27);
        RawtextLessthanSign = r28;
        final String r29 = "RawtextEndTagOpen";
        final int r30 = 14;
        TokeniserState r31 = new AnonymousClass15(r29, r30);
        RawtextEndTagOpen = r31;
        final String r32 = "RawtextEndTagName";
        final int r33 = 15;
        TokeniserState r34 = new AnonymousClass16(r32, r33);
        RawtextEndTagName = r34;
        final String r35 = "ScriptDataLessthanSign";
        final int r36 = 16;
        TokeniserState r37 = new AnonymousClass17(r35, r36);
        ScriptDataLessthanSign = r37;
        final String r38 = "ScriptDataEndTagOpen";
        final int r39 = 17;
        TokeniserState r40 = new AnonymousClass18(r38, r39);
        ScriptDataEndTagOpen = r40;
        final String r41 = "ScriptDataEndTagName";
        final int r42 = 18;
        TokeniserState r43 = new AnonymousClass19(r41, r42);
        ScriptDataEndTagName = r43;
        final String r44 = "ScriptDataEscapeStart";
        final int r45 = 19;
        TokeniserState r46 = new AnonymousClass20(r44, r45);
        ScriptDataEscapeStart = r46;
        final String r47 = "ScriptDataEscapeStartDash";
        final int r48 = 20;
        TokeniserState r49 = new AnonymousClass21(r47, r48);
        ScriptDataEscapeStartDash = r49;
        final String r50 = "ScriptDataEscaped";
        final int r51 = 21;
        TokeniserState r52 = new AnonymousClass22(r50, r51);
        ScriptDataEscaped = r52;
        final String r53 = "ScriptDataEscapedDash";
        final int r54 = 22;
        TokeniserState r55 = new AnonymousClass23(r53, r54);
        ScriptDataEscapedDash = r55;
        final String r56 = "ScriptDataEscapedDashDash";
        final int r57 = 23;
        TokeniserState r58 = new AnonymousClass24(r56, r57);
        ScriptDataEscapedDashDash = r58;
        final String r59 = "ScriptDataEscapedLessthanSign";
        final int r60 = 24;
        TokeniserState r61 = new AnonymousClass25(r59, r60);
        ScriptDataEscapedLessthanSign = r61;
        final String r62 = "ScriptDataEscapedEndTagOpen";
        final int r63 = 25;
        TokeniserState r64 = new AnonymousClass26(r62, r63);
        ScriptDataEscapedEndTagOpen = r64;
        final String r65 = "ScriptDataEscapedEndTagName";
        final int r66 = 26;
        TokeniserState r67 = new AnonymousClass27(r65, r66);
        ScriptDataEscapedEndTagName = r67;
        final String r68 = "ScriptDataDoubleEscapeStart";
        final int r69 = 27;
        TokeniserState r70 = new AnonymousClass28(r68, r69);
        ScriptDataDoubleEscapeStart = r70;
        final String r71 = "ScriptDataDoubleEscaped";
        final int r72 = 28;
        TokeniserState r73 = new AnonymousClass29(r71, r72);
        ScriptDataDoubleEscaped = r73;
        final String r74 = "ScriptDataDoubleEscapedDash";
        final int r75 = 29;
        TokeniserState r76 = new AnonymousClass30(r74, r75);
        ScriptDataDoubleEscapedDash = r76;
        final String r77 = "ScriptDataDoubleEscapedDashDash";
        final int r78 = 30;
        TokeniserState r79 = new AnonymousClass31(r77, r78);
        ScriptDataDoubleEscapedDashDash = r79;
        final String r80 = "ScriptDataDoubleEscapedLessthanSign";
        final int r81 = 31;
        TokeniserState r82 = new AnonymousClass32(r80, r81);
        ScriptDataDoubleEscapedLessthanSign = r82;
        final String r83 = "ScriptDataDoubleEscapeEnd";
        final int r84 = 32;
        TokeniserState r85 = new AnonymousClass33(r83, r84);
        ScriptDataDoubleEscapeEnd = r85;
        final String r86 = "BeforeAttributeName";
        final int r87 = 33;
        TokeniserState r88 = new AnonymousClass34(r86, r87);
        BeforeAttributeName = r88;
        final String r89 = "AttributeName";
        final int r90 = 34;
        TokeniserState r91 = new AnonymousClass35(r89, r90);
        AttributeName = r91;
        final String r92 = "AfterAttributeName";
        final int r93 = 35;
        TokeniserState r94 = new AnonymousClass36(r92, r93);
        AfterAttributeName = r94;
        final String r95 = "BeforeAttributeValue";
        final int r96 = 36;
        TokeniserState r97 = new AnonymousClass37(r95, r96);
        BeforeAttributeValue = r97;
        final String r98 = "AttributeValue_doubleQuoted";
        final int r99 = 37;
        TokeniserState r100 = new AnonymousClass38(r98, r99);
        AttributeValue_doubleQuoted = r100;
        final String r101 = "AttributeValue_singleQuoted";
        final int r102 = 38;
        TokeniserState r103 = new AnonymousClass39(r101, r102);
        AttributeValue_singleQuoted = r103;
        final String r104 = "AttributeValue_unquoted";
        final int r105 = 39;
        TokeniserState r106 = new AnonymousClass40(r104, r105);
        AttributeValue_unquoted = r106;
        final String r107 = "AfterAttributeValue_quoted";
        final int r108 = 40;
        TokeniserState r109 = new AnonymousClass41(r107, r108);
        AfterAttributeValue_quoted = r109;
        final String r123 = "SelfClosingStartTag";
        final int r124 = 41;
        TokeniserState r125 = new AnonymousClass42(r123, r124);
        SelfClosingStartTag = r125;
        final String r126 = "BogusComment";
        final int r127 = 42;
        TokeniserState r128 = new AnonymousClass43(r126, r127);
        BogusComment = r128;
        final String r129 = "MarkupDeclarationOpen";
        final int r130 = 43;
        TokeniserState r131 = new AnonymousClass44(r129, r130);
        MarkupDeclarationOpen = r131;
        final String r132 = "CommentStart";
        final int r133 = 44;
        TokeniserState r134 = new AnonymousClass45(r132, r133);
        CommentStart = r134;
        final String r135 = "CommentStartDash";
        final int r136 = 45;
        TokeniserState r137 = new AnonymousClass46(r135, r136);
        CommentStartDash = r137;
        final String r138 = "Comment";
        final int r139 = 46;
        TokeniserState r140 = new AnonymousClass47(r138, r139);
        Comment = r140;
        final String r141 = "CommentEndDash";
        final int r142 = 47;
        TokeniserState r143 = new AnonymousClass48(r141, r142);
        CommentEndDash = r143;
        final String r144 = "CommentEnd";
        final int r145 = 48;
        TokeniserState r146 = new AnonymousClass49(r144, r145);
        CommentEnd = r146;
        final String r147 = "CommentEndBang";
        final int r148 = 49;
        TokeniserState r149 = new AnonymousClass50(r147, r148);
        CommentEndBang = r149;
        final String r150 = "Doctype";
        final int r151 = 50;
        TokeniserState r152 = new AnonymousClass51(r150, r151);
        Doctype = r152;
        final String r153 = "BeforeDoctypeName";
        final int r154 = 51;
        TokeniserState r155 = new AnonymousClass52(r153, r154);
        BeforeDoctypeName = r155;
        final String r156 = "DoctypeName";
        final int r157 = 52;
        TokeniserState r158 = new AnonymousClass53(r156, r157);
        DoctypeName = r158;
        final String r159 = "AfterDoctypeName";
        final int r160 = 53;
        TokeniserState r161 = new AnonymousClass54(r159, r160);
        AfterDoctypeName = r161;
        final String r162 = "AfterDoctypePublicKeyword";
        final int r163 = 54;
        TokeniserState r164 = new AnonymousClass55(r162, r163);
        AfterDoctypePublicKeyword = r164;
        final String r165 = "BeforeDoctypePublicIdentifier";
        final int r166 = 55;
        TokeniserState r167 = new AnonymousClass56(r165, r166);
        BeforeDoctypePublicIdentifier = r167;
        final String r168 = "DoctypePublicIdentifier_doubleQuoted";
        final int r169 = 56;
        TokeniserState r170 = new AnonymousClass57(r168, r169);
        DoctypePublicIdentifier_doubleQuoted = r170;
        final String r171 = "DoctypePublicIdentifier_singleQuoted";
        final int r172 = 57;
        TokeniserState r173 = new AnonymousClass58(r171, r172);
        DoctypePublicIdentifier_singleQuoted = r173;
        final String r174 = "AfterDoctypePublicIdentifier";
        final int r175 = 58;
        TokeniserState r176 = new AnonymousClass59(r174, r175);
        AfterDoctypePublicIdentifier = r176;
        final String r177 = "BetweenDoctypePublicAndSystemIdentifiers";
        final int r178 = 59;
        TokeniserState r179 = new AnonymousClass60(r177, r178);
        BetweenDoctypePublicAndSystemIdentifiers = r179;
        final String r180 = "AfterDoctypeSystemKeyword";
        final int r181 = 60;
        TokeniserState r182 = new AnonymousClass61(r180, r181);
        AfterDoctypeSystemKeyword = r182;
        final String r183 = "BeforeDoctypeSystemIdentifier";
        final int r184 = 61;
        TokeniserState r185 = new AnonymousClass62(r183, r184);
        BeforeDoctypeSystemIdentifier = r185;
        final String r186 = "DoctypeSystemIdentifier_doubleQuoted";
        final int r187 = 62;
        TokeniserState r188 = new AnonymousClass63(r186, r187);
        DoctypeSystemIdentifier_doubleQuoted = r188;
        final String r189 = "DoctypeSystemIdentifier_singleQuoted";
        final int r190 = 63;
        TokeniserState r191 = new AnonymousClass64(r189, r190);
        DoctypeSystemIdentifier_singleQuoted = r191;
        final String r192 = "AfterDoctypeSystemIdentifier";
        final int r193 = 64;
        TokeniserState r194 = new AnonymousClass65(r192, r193);
        AfterDoctypeSystemIdentifier = r194;
        final String r195 = "BogusDoctype";
        final int r196 = 65;
        TokeniserState r197 = new AnonymousClass66(r195, r196);
        BogusDoctype = r197;
        final String r198 = "CdataSection";
        final int r199 = 66;
        TokeniserState r200 = new AnonymousClass67(r198, r199);
        CdataSection = r200;
        $VALUES = new TokeniserState[]{r0, r5, r8, r11, r14, r17, r110, r113, r116, r119, r121, r122, r25, r28, r31, r34, r37, r40, r43, r46, r49, r52, r55, r58, r61, r64, r67, r70, r73, r76, r79, r82, r85, r88, r91, r94, r97, r100, r103, r106, r109, r125, r128, r131, r134, r137, r140, r143, r146, r149, r152, r155, r158, r161, r164, r167, r170, r173, r176, r179, r182, r185, r188, r191, r194, r197, r200};
        attributeSingleValueCharsSorted = new char[]{0, '&', '\''};
        attributeDoubleValueCharsSorted = new char[]{0, '\"', '&'};
        attributeNameCharsSorted = new char[]{0, '\t', '\n', '\f', '\r', ' ', '\"', '\'', '/', '<', '=', '>'};
        attributeValueUnquoted = new char[]{0, '\t', '\n', '\f', '\r', ' ', '\"', '&', '\'', '<', '=', '>', '`'};
        replacementStr = String.valueOf(Utf8.REPLACEMENT_CHARACTER);
    }

    private TokeniserState(String r1, int r2) {
        super(r1, r2);
    }

    /* synthetic */ TokeniserState(String r1, int r2, AnonymousClass1 r3) {
        this(r1, r2);
    }

    static /* synthetic */ void access$100(h r0, TokeniserState r1) {
        readCharRef(r0, r1);
    }

    static /* synthetic */ void access$200(h r0, a r1, TokeniserState r2, TokeniserState r3) {
        readRawData(r0, r1, r2, r3);
    }

    static /* synthetic */ String access$300() {
        return replacementStr;
    }

    static /* synthetic */ void access$400(h r0, a r1, TokeniserState r2, TokeniserState r3) {
        readEndTag(r0, r1, r2, r3);
    }

    static /* synthetic */ void access$500(h r0, a r1, TokeniserState r2) {
        handleDataEndTag(r0, r1, r2);
    }

    static /* synthetic */ void access$600(h r0, a r1, TokeniserState r2, TokeniserState r3) {
        handleDataDoubleEscapeTag(r0, r1, r2, r3);
    }

    private static void handleDataDoubleEscapeTag(h r2, a r3, TokeniserState r4, TokeniserState r5) {
        if (r3.E() == false) goto L6;
        String r6 = r3.i();
        r2.h.append(r6);
        r2.k(r6);
        return;
    L6:
        char r0 = r3.e();
        if (r0 == '\t') goto L22;
        if (r0 == '\n') goto L22;
        if (r0 == '\f') goto L22;
        if (r0 == '\r') goto L22;
        if (r0 == ' ') goto L22;
        if (r0 == '/') goto L22;
        if (r0 == '>') goto L22;
        r3.K();
        r2.v(r5);
        return;
    L22:
        if (r2.h.toString().equals("script") == false) goto L24;
        r2.v(r4);
    L25:
        r2.j(r0);
        return;
    L24:
        r2.v(r5);
        goto L25
    }

    private static void handleDataEndTag(h r3, a r4, TokeniserState r5) {
        if (r4.E() == false) goto L6;
        String r6 = r4.i();
        r3.i.v(r6);
        r3.h.append(r6);
        return;
    L6:
        boolean r0 = false;
        boolean r2 = true;
        if (r3.t() == true) goto L9;
    L30:
        if (r2 == false) goto L33;
        r3.k("</" + r3.h.toString());
        r3.v(r5);
        return;
    L33:
        return;
    L9:
        if (r4.t() == true) goto L30;
        char r7 = r4.e();
        if (r7 != '\t') goto L13;
    L27:
        TokeniserState r8 = BeforeAttributeName;
    L28:
        r3.v(r8);
    L29:
        r2 = r0;
        goto L30
    L13:
        if (r7 == '\n') goto L27;
        if (r7 == '\f') goto L27;
        if (r7 == '\r') goto L27;
        if (r7 == ' ') goto L27;
        if (r7 != '/') goto L23;
        r8 = SelfClosingStartTag;
        goto L28
    L23:
        if (r7 == '>') goto L25;
        r3.h.append(r7);
        r0 = true;
        goto L29
    L25:
        r3.p();
        r8 = Data;
        goto L28
    }

    private static void readCharRef(h r2, TokeniserState r3) {
        int[] r0 = r2.d(null, false);
        if (r0 != null) goto L5;
        r2.j('&');
    L6:
        r2.v(r3);
        return;
    L5:
        r2.m(r0);
        goto L6
    }

    private static void readEndTag(h r0, a r1, TokeniserState r2, TokeniserState r3) {
        if (r1.E() == false) goto L5;
        r0.h(false);
        r0.v(r2);
        return;
    L5:
        r0.k("</");
        r0.v(r3);
    }

    private static void readRawData(h r1, a r2, TokeniserState r3, TokeniserState r4) {
        char r0 = r2.s();
        if (r0 != 0) goto L5;
        r1.s(r3);
        r2.a();
        r1.j(Utf8.REPLACEMENT_CHARACTER);
        return;
    L5:
        if (r0 != '<') goto L7;
        r1.a(r4);
        return;
    L7:
        if (r0 == 65535) goto L9;
        r1.k(r2.k());
        return;
    L9:
        r1.l(new Token.f());
    }

    public static TokeniserState valueOf(String r1) {
        return (TokeniserState) Enum.valueOf(TokeniserState.class, r1);
    }

    public static TokeniserState[] values() {
        return (TokeniserState[]) $VALUES.clone();
    }

    abstract void read(h r1, a r2);
}
