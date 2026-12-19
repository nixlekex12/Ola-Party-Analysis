package com.inmobi.media;

import android.text.TextUtils;
import android.webkit.URLUtil;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class re {

    @NotNull
    public static final HashMap<String, String> f = null;

    @NotNull
    public final AdConfig.VastVideoConfig a;

    @Nullable
    public final l5 b;

    @NotNull
    public final ue c;
    public boolean d;
    public int e;

    static {
        f = kotlin.collections.j0.j(new Pair[]{kotlin.o.a("Error", "error"), kotlin.o.a("Impression", "Impression"), kotlin.o.a("ClickTracking", "click"), kotlin.o.a("creativeView", "creativeView"), kotlin.o.a("start", "start"), kotlin.o.a("firstQuartile", "firstQuartile"), kotlin.o.a("midpoint", "midpoint"), kotlin.o.a("thirdQuartile", "thirdQuartile"), kotlin.o.a("complete", "complete"), kotlin.o.a("mute", "mute"), kotlin.o.a("unmute", "unmute"), kotlin.o.a("pause", "pause"), kotlin.o.a("resume", "resume"), kotlin.o.a("fullscreen", "fullscreen"), kotlin.o.a("exitFullscreen", "exitFullscreen"), kotlin.o.a("closeEndCard", "closeEndCard")});
    }

    public re(@NotNull AdConfig.VastVideoConfig r3, @Nullable l5 r4) {
        Intrinsics.checkNotNullParameter(r3, "mVastVideoConfig");
        this.a = r3;
        this.b = r4;
        this.c = new ue(null, r3, 1);
    }

    @NotNull
    public final ue a(@Nullable String r10) {
        l5 r4 = this.b;
        if (r4 == null) goto L42;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r4.a("re", Intrinsics.o("vastXML = ", r10));
    L42:
    L37:
        e = move-exception;
        c(100);
        w5 r0 = w5.a;
        g2 r1 = new g2(e);
    L39:
        r0.a(r1);
    L41:
        return this.c;
    L35:
        e = move-exception;
        c(900);
        r0 = w5.a;
        r1 = new g2(e);
        goto L39
    L7:
        if (TextUtils.isEmpty(r10) == false) goto L10;
        c(303);     // Catch: Exception -> L35 XmlPullParserException -> L37
        return this.c;
    L10:
        XmlPullParser r5 = XmlPullParserFactory.newInstance().newPullParser();     // Catch: Exception -> L35 XmlPullParserException -> L37
        r5.setInput(new StringReader(r10));     // Catch: Exception -> L35 XmlPullParserException -> L37
        String[] r11 = {"Wrapper", "InLine"};     // Catch: Exception -> L35 XmlPullParserException -> L37
        Intrinsics.checkNotNullExpressionValue(r5, "vastParser");     // Catch: Exception -> L35 XmlPullParserException -> L37
        a(r5, "VAST");     // Catch: Exception -> L35 XmlPullParserException -> L37
        if (Intrinsics.c("VAST", r5.getName()) == false) goto L30;
        a(r5, "Ad");     // Catch: Exception -> L35 XmlPullParserException -> L37
        if (Intrinsics.c("Ad", r5.getName()) == false) goto L25;
        a(r5, r11);     // Catch: Exception -> L35 XmlPullParserException -> L37
        if (Intrinsics.c("InLine", r5.getName()) == false) goto L18;
        c(r5);     // Catch: Exception -> L35 XmlPullParserException -> L37
        goto L41
    L18:
        if (Intrinsics.c("Wrapper", r5.getName()) == false) goto L20;
        f(r5);     // Catch: Exception -> L35 XmlPullParserException -> L37
        goto L41
    L20:
        l5 r12 = this.b;     // Catch: Exception -> L35 XmlPullParserException -> L37
        if (r12 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");     // Catch: Exception -> L35 XmlPullParserException -> L37
        r12.b("re", "VAST Schema validation error: InLine node or Wrapper node at appropriate hierarchy not found");     // Catch: Exception -> L35 XmlPullParserException -> L37
    L24:
        c(101);     // Catch: Exception -> L35 XmlPullParserException -> L37
        goto L41
    L25:
        l5 r13 = this.b;     // Catch: Exception -> L35 XmlPullParserException -> L37
        if (r13 == null) goto L29;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");     // Catch: Exception -> L35 XmlPullParserException -> L37
        r13.b("re", "VAST Schema validation error: Ad node at appropriate hierarchy not found");     // Catch: Exception -> L35 XmlPullParserException -> L37
    L29:
        c(303);     // Catch: Exception -> L35 XmlPullParserException -> L37
        goto L41
    L30:
        l5 r14 = this.b;     // Catch: Exception -> L35 XmlPullParserException -> L37
        if (r14 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");     // Catch: Exception -> L35 XmlPullParserException -> L37
        r14.b("re", "VAST Schema validation error: VAST node at appropriate hierarchy not found");     // Catch: Exception -> L35 XmlPullParserException -> L37
        goto L24
    }

    public final void a(int r12) {
        HashMap r0 = new HashMap();
        r0.put("[ERRORCODE]", String.valueOf(r12));
        Iterator<p9> r13 = this.c.i.iterator();
    L4:
        if (r13.hasNext() == false) goto L8;
        p9 r1 = r13.next();
        if (Intrinsics.c("error", r1.c) == false) goto L4;
        String r2 = r1.e;
        String r5 = ha.a.a(r2, r0);
        m2.a.a(r5, r1.d, true, null, hb.d, this.b);
        goto L4
    }

    public final void a(XmlPullParser r13) {
    L2:
        int r0 = d(r13);
        if (r13.getName() == null) goto L11;
        if (Intrinsics.c(r13.getName(), "AdVerifications") == false) goto L11;
        if (b(r0) == false) goto L11;
        return;
    L11:
        if (r13.getName() == null) goto L2;
        if (b(r0) == true) goto L2;
        if (Intrinsics.c(r13.getName(), "Verification") == false) goto L2;
        String r4 = r13.getAttributeValue(null, "vendor");
        if (r4 == null) goto L2;
        Intrinsics.checkNotNullParameter(r13, "vastParser");
        Intrinsics.checkNotNullParameter(r4, "vendor");
        int r2 = d(r13);
        String r5 = null;
        String r10 = null;
    L21:
        if (r13.getName() == null) goto L34;
        if (Intrinsics.c(r13.getName(), "Verification") == false) goto L34;
        if (b(r2) == false) goto L34;
        if (URLUtil.isValidUrl(r10) == false) goto L2;
        Intrinsics.e(r10);
        oa r1 = new oa(r4, r5, r10, 0, "OMID_VIEWABILITY", null);
        ue r3 = this.c;
        r3.getClass();
        Intrinsics.checkNotNullParameter(r1, "tracker");
        r3.i.add(r1);
        l5 r6 = this.b;
        if (r6 == null) goto L2;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r6.b("re", Intrinsics.o("Omid JavaScript URL found inside VAST : ", r10));
    L34:
        if (r13.getName() == null) goto L86;
        if (b(r2) == true) goto L86;
        String r7 = r13.getName();
        boolean r8 = false;
        if (Intrinsics.c(r7, "JavaScriptResource") == false) goto L72;
        String r9 = r13.getAttributeValue(null, "apiFramework");
        if (r9 == null) goto L86;
        if (kotlin.text.h.P(r9, "omid", false, 2, null) == false) goto L86;
        if (d(r13) != 4) goto L86;
        String r11 = r13.getText();
        if (r11 != null) goto L48;
    L51:
        boolean r12 = true;
    L52:
        if (r12 == false) goto L54;
        r10 = null;
        goto L86
    L54:
        int r14 = r11.length() - 1;
        int r15 = 0;
        boolean r16 = false;
    L55:
        if (r15 > r14) goto L70;
        if (r16 == true) goto L58;
        int r17 = r15;
    L60:
        if (Intrinsics.h(r11.charAt(r17), 32) > 0) goto L62;
        boolean r18 = true;
    L63:
        if (r16 == false) goto L64;
        if (r18 == false) goto L70;
        r14 = r14 - 1;
        goto L55
    L64:
        if (r18 == false) goto L65;
        r15 = r15 + 1;
        goto L55
    L65:
        r16 = true;
        goto L55
    L62:
        r18 = false;
        goto L63
    L58:
        r17 = r14;
    L70:
        r10 = r11.subSequence(r15, r14 + 1).toString();
        goto L86
    L48:
        if (r11.length() == 0) goto L51;
        r12 = false;
        goto L52
    L72:
        if (Intrinsics.c(r7, "VerificationParameters") == false) goto L86;
        int r19 = d(r13);
        if (r19 != 4) goto L76;
    L78:
        String r20 = r13.getText();
        if (r20 != null) goto L81;
    L82:
        r8 = true;
    L83:
        if (r8 == false) goto L85;
        r5 = null;
        goto L86
    L85:
        String r21 = r13.getText();
        Intrinsics.checkNotNullExpressionValue(r21, "vastParser.text");
        r5 = kotlin.text.h.f1(r21).toString();
        goto L86
    L81:
        if (r20.length() != 0) goto L83;
    L76:
        if (r19 == 5) goto L78;
    L86:
        r2 = d(r13);
        goto L21
    }

    public final void a(XmlPullParser r7, String r8) {
        l5 r0 = this.b;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r0.a("re", Intrinsics.o("name=", r8));
    L6:
        int r1 = 0;
    L28:
        r1 = r7.next();     // Catch: XmlPullParserException -> L9 IOException -> L14
    L21:
        if (r1 == 1) goto L27;
        if (r7.getName() == null) goto L28;
        if (Intrinsics.c(r7.getName(), r8) == false) goto L28;
        return;
    L27:
        return;
    L14:
        e = move-exception;
        l5 r4 = this.b;
        if (r4 == null) goto L21;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        String r3 = Arrays.toString(e.getStackTrace());
        String r5 = "Parsing failed. ";
    L19:
        r4.b("re", Intrinsics.o(r5, r3));
    L9:
        e = move-exception;
        r4 = this.b;
        if (r4 == null) goto L21;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r3 = Arrays.toString(e.getStackTrace());
        r5 = "VAST Schema validation error: VAST node at appropriate hierarchy not found. ";
        goto L19
    }

    public final void a(XmlPullParser r9, boolean r10) {
    L2:
        int r0 = d(r9);
        if (r9.getName() == null) goto L9;
        if (Intrinsics.c(r9.getName(), "VideoClicks") == false) goto L9;
        if (b(r0) == false) goto L9;
        return;
    L9:
        if (r9.getName() == null) goto L2;
        if (b(r0) == true) goto L2;
        String r1 = r9.getName();
        if (Intrinsics.c(r1, "ClickThrough") == true) goto L14;
        if (Intrinsics.c(r1, "ClickTracking") == false) goto L2;
        if (d(r9) != 4) goto L2;
        String r2 = r9.getText();
        Intrinsics.checkNotNullExpressionValue(r2, "vastParser.text");
        a("click", r2);
        goto L2
    L14:
        if (r10 == false) goto L77;
        if (d(r9) != 4) goto L2;
        String r3 = r9.getText();
        if (r3 != null) goto L21;
    L24:
        boolean r4 = true;
    L25:
        if (r4 == false) goto L27;
        String r5 = null;
    L44:
        this.c.l = r5;
        goto L2
    L27:
        Intrinsics.checkNotNullExpressionValue(r3, "clickThroughUrl");
        int r6 = r3.length() - 1;
        int r7 = 0;
        boolean r8 = false;
    L28:
        if (r7 > r6) goto L43;
        if (r8 == true) goto L31;
        int r11 = r7;
    L33:
        if (Intrinsics.h(r3.charAt(r11), 32) > 0) goto L35;
        boolean r12 = true;
    L36:
        if (r8 == false) goto L37;
        if (r12 == false) goto L43;
        r6 = r6 - 1;
        goto L28
    L37:
        if (r12 == false) goto L38;
        r7 = r7 + 1;
        goto L28
    L38:
        r8 = true;
        goto L28
    L35:
        r12 = false;
        goto L36
    L31:
        r11 = r6;
    L43:
        r5 = r3.subSequence(r7, r6 + 1).toString();
        goto L44
    L21:
        if (r3.length() == 0) goto L24;
        r4 = false;
        goto L25
    }

    public final void a(XmlPullParser r11, String[] r12) {
        int r3 = 0;
        boolean r4 = false;
    L27:
        r3 = r11.next();     // Catch: XmlPullParserException -> L5 IOException -> L9
    L15:
        if (r3 == 1) goto L26;
        if (r11.getName() == null) goto L25;
        int r6 = r12.length;
        int r7 = 0;
    L20:
        if (r7 >= r6) goto L25;
        String r8 = r12[r7];
        if (Intrinsics.c(r11.getName(), r8) == true) goto L23;
        r7 = r7 + 1;
        goto L20
    L23:
        r4 = true;
    L25:
        if (r4 == false) goto L27;
        return;
    L26:
        return;
    L9:
        l5 r5 = this.b;
        if (r5 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        String r9 = "Parsing failed.";
    L13:
        r5.b("re", r9);
    L5:
        r5 = this.b;
        if (r5 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r9 = "VAST Schema validation error: VAST node at appropriate hierarchy not found.";
        goto L13
    }

    public final boolean a(String r9, String r10) {
        if (r10.length() != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L9;
        String r11 = null;
    L27:
        if (URLUtil.isValidUrl(r11) == true) goto L34;
        l5 r1 = this.b;
        if (r1 == null) goto L33;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r1.b("re", "Malformed URL " + r11 + " Discarding this tracker");
    L33:
        return !Intrinsics.c(r9, "Impression");
    L34:
        Intrinsics.e(r11);
        p9 r2 = new p9(r11, 0, r9, null);
        ue r12 = this.c;
        r12.getClass();
        Intrinsics.checkNotNullParameter(r2, "tracker");
        r12.i.add(r2);
        return true;
    L9:
        int r3 = r10.length() - 1;
        int r4 = 0;
        boolean r5 = false;
    L10:
        if (r4 > r3) goto L25;
        if (r5 == true) goto L13;
        int r6 = r4;
    L15:
        if (Intrinsics.h(r10.charAt(r6), 32) > 0) goto L17;
        boolean r7 = true;
    L18:
        if (r5 == false) goto L19;
        if (r7 == false) goto L25;
        r3 = r3 - 1;
        goto L10
    L19:
        if (r7 == false) goto L20;
        r4 = r4 + 1;
        goto L10
    L20:
        r5 = true;
        goto L10
    L17:
        r7 = false;
        goto L18
    L13:
        r6 = r3;
    L25:
        r11 = r10.subSequence(r4, r3 + 1).toString();
        goto L27
    L5:
        r0 = false;
        goto L7
    }

    public final void b(XmlPullParser r4) {
    L2:
        int r0 = d(r4);
        if (r4.getName() == null) goto L11;
        if (Intrinsics.c(r4.getName(), "Extensions") == false) goto L11;
        if (b(r0) == false) goto L11;
        return;
    L11:
        if (r4.getName() == null) goto L2;
        if (b(r0) == true) goto L2;
        String r1 = r4.getName();
        if (Intrinsics.c(r1, "CompanionAdTracking") == true) goto L16;
        if (Intrinsics.c(r1, "Extension") == false) goto L2;
        if (Intrinsics.c(r4.getAttributeValue(null, "type"), "AdVerifications") == false) goto L2;
        a(r4);
    L16:
        int r2 = d(r4);
        if (r4.getName() == null) goto L23;
        if (Intrinsics.c(r4.getName(), "CompanionAdTracking") == false) goto L23;
        if (b(r2) == true) goto L2;
    L23:
        if (r4.getName() == null) goto L16;
        if (b(r2) == true) goto L16;
        if (Intrinsics.c("TrackingEvents", r4.getName()) == false) goto L16;
        e(r4);
        goto L16
    }

    public final boolean b(int r2) {
        if (r2 != 3) goto L5;
        return true;
    L5:
        return false;
    }

    public final void c(int r2) {
        this.c.m = r2;
        a(r2);
    }

    /* JADX WARN: Type inference failed for: r12v28, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v56 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void c(XmlPullParser r30) {
        int r2 = d(r30);
        boolean r4 = false;
        boolean r5 = false;
    L3:
        int r7 = 101;
        if (r30.getName() == null) goto L19;
        if (Intrinsics.c(r30.getName(), "InLine") == false) goto L19;
        if (b(r2) == false) goto L19;
        if (r4 == false) goto L12;
        if (r5 == false) goto L12;
        return;
    L12:
        l5 r1 = this.b;
        if (r1 == null) goto L16;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r1.b("re", "VAST Schema validation error: Creatives at appropriate hierarchy  not found");
    L16:
        c(101);
        return;
    L19:
        if (r30.getName() != null) goto L21;
    L604:
        boolean r21 = r5;
    L605:
        r5 = r21;
    L606:
        r2 = d(r30);
        goto L3
    L21:
        if (b(r2) == true) goto L604;
        String r3 = r30.getName();
        if (r3 == null) goto L604;
        switch(r3.hashCode()) {
            case -2077435339: goto L600;
            case -1692490108: goto L45;
            case 67232232: goto L42;
            case 184043572: goto L38;
            case 2114088489: goto L28;
            default: goto L604;
        };
    L45:
        String r6 = "Creatives";
        if (r3.equals("Creatives") == false) goto L604;
        int r8 = d(r30);
        boolean r9 = false;
        boolean r13 = false;
        boolean r14 = false;
    L50:
        if (r30.getName() == null) goto L77;
        if (Intrinsics.c(r30.getName(), r6) == false) goto L77;
        if (b(r8) == false) goto L77;
        if (r9 == true) goto L62;
        l5 r10 = this.b;
        if (r10 == null) goto L61;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r10.b("re", "VAST Schema validation error: Creative at appropriate hierarchy not found");
    L61:
        c(r7);
    L62:
        if (r13 == true) goto L68;
        l5 r11 = this.b;
        if (r11 == null) goto L67;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r11.b("re", "VAST Schema validation error: Linear Node at appropriate hierarchy not found");
    L67:
        c(201);
    L68:
        if (r9 == false) goto L72;
        if (r13 == false) goto L72;
        if (r14 == false) goto L72;
        boolean r12 = true;
    L73:
        if (r12 == false) goto L74;
        r4 = true;
        goto L606
    L74:
        return;
    L72:
        r12 = false;
    L77:
        if (r30.getName() != null) goto L79;
    L597:
        boolean r20 = r9;
        boolean r22 = r5;
        String r23 = r6;
        boolean r26 = r13;
        boolean r27 = r14;
    L598:
        r9 = r20;
        r13 = r26;
        r14 = r27;
    L599:
        r8 = d(r30);
        r5 = r22;
        r6 = r23;
        r7 = 101;
        goto L50
    L79:
        if (b(r8) == true) goto L597;
        String r15 = r30.getName();
        if (r15 == null) goto L597;
        int r16 = r15.hashCode();
        String r17 = "TrackingEvents";
        if (r16 != (-2018804923)) goto L85;
        r20 = r9;
        r22 = r5;
        r23 = r6;
        r26 = r13;
        r27 = r14;
        String r18 = null;
        String r19 = "Linear";
        if (r15.equals("Linear") == false) goto L598;
        int r24 = d(r30);
        boolean r25 = false;
        boolean r28 = false;
        boolean r29 = false;
    L399:
        if (r30.getName() == null) goto L419;
        if (Intrinsics.c(r30.getName(), r19) == false) goto L419;
        if (b(r24) == false) goto L419;
        if (r28 == false) goto L407;
        if (r29 == false) goto L407;
    L412:
        if (r28 == false) goto L417;
        if (r29 == false) goto L417;
        if (r25 == false) goto L417;
        r14 = true;
    L587:
        r9 = r20;
        r13 = true;
    L417:
        r14 = false;
    L407:
        l5 r31 = this.b;
        if (r31 == null) goto L411;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r31.b("re", "VAST Schema Validation Error.Duration tag not found");
    L411:
        c(101);
    L419:
        if (r30.getName() != null) goto L421;
    L592:
        String r210 = r17;
        String r211 = r19;
        boolean r212 = r28;
    L595:
        boolean r110 = r212;
    L596:
        r24 = d(r30);
        r28 = r110;
        r17 = r210;
        r19 = r211;
        r18 = null;
        goto L399
    L421:
        if (b(r24) == true) goto L592;
        String r32 = r30.getName();
        if (r32 == null) goto L592;
        int r111 = r32.hashCode();
        if (r111 != (-2049897434)) goto L427;
        r210 = r17;
        r211 = r19;
        r212 = r28;
        if (r32.equals("VideoClicks") == false) goto L595;
        a(r30, true);
        goto L595
    L427:
        if (r111 != (-1927368268)) goto L429;
        r210 = r17;
        r211 = r19;
        r212 = r28;
        if (r32.equals("Duration") == false) goto L595;
        if (d(r30) != 4) goto L595;
        String r33 = r30.getText();
        if (TextUtils.isEmpty(r33) == true) goto L582;
        Intrinsics.checkNotNullExpressionValue(r33, "mediaDuration");
        if (new Regex("^(?:[01]\\d|2[0-3]):[0-5]\\d:[0-5]\\d(?:\\.\\d{1,3})?$").matches(r33) == false) goto L582;
        this.c.h = r33;
        r110 = true;
    L582:
        l5 r34 = this.b;
        if (r34 == null) goto L586;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r34.b("re", "VAST Schema Validation Error. " + r33 + " Media Duration invalid.");
    L586:
        c(101);
        goto L417
    L429:
        if (r111 == (-385055469)) goto L438;
        if (r111 != 611554000) goto L592;
        if (r32.equals(r17) == false) goto L592;
        e(r30);
        goto L592
    L438:
        if (r32.equals("MediaFiles") == false) goto L592;
        int r35 = d(r30);
        boolean r36 = false;
    L442:
        if (r30.getName() == null) goto L457;
        if (Intrinsics.c(r30.getName(), "MediaFiles") == false) goto L457;
        if (b(r35) == false) goto L457;
        if (r36 == true) goto L452;
        int r37 = 401;
    L450:
        c(r37);
        boolean r38 = false;
    L455:
        r25 = r38;
        r210 = r17;
        r211 = r19;
        r110 = r28;
        r29 = true;
        goto L596
    L452:
        if (this.c.f.isEmpty() == false) goto L454;
        r37 = 403;
        goto L450
    L454:
        r38 = true;
    L457:
        if (r30.getName() != null) goto L459;
    L568:
        String r213 = r17;
        String r214 = r19;
        r28 = r28;
    L569:
        r35 = d(r30);
        r17 = r213;
        r19 = r214;
        r28 = r28;
    L570:
        r18 = null;
        goto L442
    L459:
        if (Intrinsics.c("MediaFile", r30.getName()) == false) goto L568;
        if (b(r35) == true) goto L568;
        AdConfig.BitRateConfig r39 = this.a.getBitRate();
        int r40 = r30.getAttributeCount();
        if (r40 <= 0) goto L495;
        String r41 = r18;
        String r112 = r41;
        int r113 = 0;
        int r114 = 0;
    L465:
        int r115 = r113 + 1;
        String r116 = r30.getAttributeName(r113);
        r213 = r17;
        if (r116 == null) goto L491;
        int r42 = r116.hashCode();
        r214 = r19;
        if (r42 == (-102270099)) goto L483;
        if (r42 == 3575610) goto L479;
        if (r42 == 823466996) goto L475;
    L492:
        if (r115 >= r40) goto L493;
        r113 = r115;
        r17 = r213;
        r19 = r214;
        goto L465
    L493:
        int r117 = r114;
    L496:
        int r43 = d(r30);
        if (r43 != 4) goto L566;
        String r44 = r30.getText();
        if (r44 != null) goto L501;
    L504:
        boolean r45 = true;
    L505:
        if (r45 == false) goto L507;
        r43 = r43;
        r28 = r28;
        String r46 = null;
    L528:
        if (URLUtil.isValidUrl(r46) == true) goto L531;
    L565:
        r35 = r43;
        r17 = r213;
        r19 = r214;
        r28 = r28;
        r36 = true;
        goto L570
    L531:
        if (r39.isBitRateMandatory() == false) goto L533;
        if (r117 <= 0) goto L565;
    L533:
        if (r41 == null) goto L565;
        int r47 = r41.length() - 1;
        int r48 = 0;
        boolean r49 = false;
    L535:
        if (r48 > r47) goto L552;
        if (r49 == true) goto L538;
        int r50 = r48;
    L540:
        if (Intrinsics.h(r41.charAt(r50), 32) > 0) goto L542;
        boolean r51 = true;
    L543:
        if (r49 == false) goto L544;
        if (r51 == false) goto L552;
        r47 = r47 - 1;
        goto L535
    L544:
        if (r51 == false) goto L545;
        r48 = r48 + 1;
        goto L535
    L545:
        r49 = true;
        goto L535
    L542:
        r51 = false;
        goto L543
    L538:
        r50 = r47;
    L552:
        if (kotlin.text.h.z(r41.subSequence(r48, r47 + 1).toString(), "Progressive", true) == false) goto L565;
        List<String> r52 = this.a.getAllowedContentType();
        if (r112 == null) goto L567;
        int r53 = r52.size() - 1;
        if (r53 < 0) goto L567;
        int r54 = 0;
    L559:
        int r55 = r54 + 1;
        if (kotlin.text.h.z(r112, r52.get(r54), true) == false) goto L562;
        ue r56 = this.c;
        Intrinsics.e(r46);
        pe r118 = new pe(r46, r41, r112, r117);
        r56.getClass();
        Intrinsics.checkNotNullParameter(r118, "vastMediaFile");
        r56.f.add(r118);
    L562:
        if (r55 > r53) goto L567;
        r54 = r55;
    L567:
        r36 = true;
        goto L569
    L507:
        int r57 = r44.length() - 1;
        int r119 = 0;
        boolean r120 = false;
    L508:
        r43 = r43;
        if (r119 > r57) goto L525;
        if (r120 == true) goto L512;
        int r58 = r119;
    L513:
        r28 = r28;
        if (Intrinsics.h(r44.charAt(r58), 32) > 0) goto L516;
        boolean r59 = true;
    L517:
        if (r120 == true) goto L521;
        if (r59 == false) goto L519;
        r119 = r119 + 1;
        goto L508
    L519:
        r120 = true;
        goto L508
    L521:
        if (r59 == false) goto L526;
        r57 = r57 - 1;
    L526:
        r46 = r44.subSequence(r119, r57 + 1).toString();
        goto L528
    L516:
        r59 = false;
        goto L517
    L512:
        r58 = r57;
        goto L513
    L525:
        r28 = r28;
        goto L526
    L501:
        if (r44.length() == 0) goto L504;
        r45 = false;
        goto L505
    L566:
        r28 = r28;
        goto L567
    L475:
        if (r116.equals("delivery") == false) goto L492;
        r41 = r30.getAttributeValue(r113);
        goto L492
    L479:
        if (r116.equals("type") == false) goto L492;
        r112 = r30.getAttributeValue(r113);
        goto L492
    L483:
        if (r116.equals("bitrate") == false) goto L492;
        Integer r60 = Integer.valueOf(r30.getAttributeValue(r113));     // Catch: Exception -> L487
        Intrinsics.checkNotNullExpressionValue(r60, "valueOf(vastParser.getAttributeValue(i))");     // Catch: Exception -> L487
        r114 = r60.intValue();     // Catch: Exception -> L487
    L487:
        l5 r61 = this.b;
        if (r61 == null) goto L492;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r61.b("re", "Invalid value found for BitRate.");
        goto L492
    L491:
        r214 = r19;
        goto L492
    L495:
        r213 = r17;
        r214 = r19;
        r41 = null;
        r117 = 0;
        r112 = null;
        goto L496
    L85:
        if (r16 != 1150879268) goto L87;
        String r62 = "CompanionAds";
        if (r15.equals("CompanionAds") == false) goto L597;
        int r63 = d(r30);
        int r121 = 0;
    L98:
        if (r30.getName() == null) goto L114;
        if (Intrinsics.c(r30.getName(), r62) == false) goto L114;
        if (b(r63) == false) goto L114;
        int r64 = this.c.j.size();
        if (r64 == 0) goto L107;
    L110:
        if (r121 <= 0) goto L597;
        if (r64 != 0) goto L597;
        int r65 = 600;
    L109:
        a(r65);
        goto L597
    L107:
        if (this.d == false) goto L110;
        r65 = 604;
    L114:
        if (r30.getName() == null) goto L391;
        String r122 = "Companion";
        if (Intrinsics.c("Companion", r30.getName()) == false) goto L391;
        if (b(r63) == true) goto L391;
        r121 = r121 + 1;
        int r123 = r63;
        String r124 = r30.getAttributeValue(null, "width");     // Catch: Exception -> L608
        Intrinsics.checkNotNullExpressionValue(r124, "vastParser.getAttributeValue(null, WIDTH)");     // Catch: Exception -> L608
        int r215 = Integer.parseInt(r124);     // Catch: Exception -> L608
        String r125 = r30.getAttributeValue(null, "height");     // Catch: Exception -> L607
        Intrinsics.checkNotNullExpressionValue(r125, "vastParser.getAttributeValue(null, HEIGHT)");     // Catch: Exception -> L607
        int r126 = Integer.parseInt(r125);     // Catch: Exception -> L607
        int r66 = r215;
    L136:
        if (r66 <= 0) goto L390;
        if (r126 <= 0) goto L390;
        boolean r216 = r9;
        boolean r217 = r5;
        String r218 = r6;
        oe r67 = new oe(r66, r126, null, r30.getAttributeValue(null, "ID"));
        int r68 = d(r30);
        String r69 = null;
    L141:
        if (r30.getName() == null) goto L149;
        if (Intrinsics.c(r30.getName(), r122) == false) goto L149;
        if (b(r68) == false) goto L149;
        r62 = r62;
        r13 = r13;
    L206:
        if (r67.e.isEmpty() == false) goto L208;
        r63 = r123;
        r9 = r216;
        r5 = r217;
        r6 = r218;
        r62 = r62;
        r13 = r13;
        goto L98
    L208:
        ue r70 = this.c;
        r70.getClass();
        Intrinsics.checkNotNullParameter(r67, "companion");
        r70.j.add(r67);
    L209:
        boolean r219 = r14;
        r63 = d(r30);
        r9 = r216;
        r5 = r217;
        r6 = r218;
        r62 = r62;
        r13 = r13;
        r14 = r219;
    L149:
        if (r30.getName() != null) goto L151;
    L384:
        String r220 = r69;
    L385:
        r62 = r62;
        r122 = r122;
        r13 = r13;
    L386:
        r14 = r14;
        r121 = r121;
    L388:
        r69 = r220;
    L389:
        r68 = d(r30);
        r62 = r62;
        r122 = r122;
        r13 = r13;
        r14 = r14;
        r121 = r121;
        goto L141
    L151:
        if (b(r68) == true) goto L384;
        String r71 = r30.getName();
        if (r71 == null) goto L384;
        r220 = r69;
        switch(r71.hashCode()) {
            case -375340334: goto L376;
            case -348198615: goto L342;
            case 611554000: goto L281;
            case 676623548: goto L211;
            case 1877773523: goto L166;
            case 1928285401: goto L158;
            default: goto L385;
        };
    L211:
        r62 = r62;
        r122 = r122;
        r13 = r13;
        if (r71.equals("StaticResource") == true) goto L214;
        r14 = r14;
        r121 = r121;
        goto L388
    L214:
        String r72 = r30.getAttributeValue(null, "creativeType");
        if (d(r30) != 4) goto L242;
        String r73 = r30.getText();
        if (r73 != null) goto L219;
    L222:
        boolean r74 = true;
    L223:
        if (r74 == false) goto L225;
        r69 = null;
    L243:
        if (r72 == null) goto L389;
        int r75 = r72.length() - 1;
        boolean r76 = false;
        int r127 = 0;
    L245:
        if (r127 > r75) goto L261;
        if (r76 == true) goto L248;
        int r128 = r127;
    L250:
        if (Intrinsics.h(r72.charAt(r128), 32) > 0) goto L252;
        boolean r129 = true;
    L253:
        if (r76 == false) goto L254;
        if (r129 == false) goto L261;
        r75 = r75 - 1;
        goto L245
    L254:
        if (r129 == false) goto L255;
        r127 = r127 + 1;
        goto L245
    L255:
        r76 = true;
        goto L245
    L252:
        r129 = false;
        goto L253
    L248:
        r128 = r75;
    L261:
        if (r72.subSequence(r127, r75 + 1).toString().length() <= 0) goto L263;
        boolean r77 = true;
    L264:
        if (r77 == false) goto L389;
        int r78 = oe.h.size();
        if (r78 <= 0) goto L274;
        int r130 = 0;
    L268:
        int r79 = r130 + 1;
        ?? r131 = 1;
        boolean r132 = true;
        if (kotlin.text.h.z(r72, oe.h.get(r130), true) == true) goto L270;
        if (r79 >= r78) goto L275;
        r130 = r79;
    L275:
        boolean r133 = false;
        r131 = r132;
    L276:
        if (r133 == false) goto L278;
        r67.a(new oe.a(r131, r69));
        goto L389
    L278:
        this.d = r131;
        goto L389
    L270:
        r133 = true;
        goto L276
    L274:
        r132 = true;
        goto L275
    L263:
        r77 = false;
        goto L264
    L225:
        int r80 = r73.length() - 1;
        boolean r81 = false;
        int r134 = 0;
    L226:
        if (r134 > r80) goto L241;
        if (r81 == true) goto L229;
        int r135 = r134;
    L231:
        if (Intrinsics.h(r73.charAt(r135), 32) > 0) goto L233;
        boolean r136 = true;
    L234:
        if (r81 == false) goto L235;
        if (r136 == false) goto L241;
        r80 = r80 - 1;
        goto L226
    L235:
        if (r136 == false) goto L236;
        r134 = r134 + 1;
        goto L226
    L236:
        r81 = true;
        goto L226
    L233:
        r136 = false;
        goto L234
    L229:
        r135 = r80;
    L241:
        r69 = r73.subSequence(r134, r80 + 1).toString();
        goto L243
    L219:
        if (r73.length() == 0) goto L222;
        r74 = false;
        goto L223
    L242:
        r69 = r220;
        goto L243
    L281:
        r62 = r62;
        r122 = r122;
        r13 = r13;
        if (r71.equals("TrackingEvents") == false) goto L386;
        int r82 = d(r30);
    L286:
        if (r30.getName() == null) goto L292;
        if (Intrinsics.c(r30.getName(), "TrackingEvents") == false) goto L292;
        if (b(r82) == true) goto L386;
    L292:
        if (Intrinsics.c("Tracking", r30.getName()) == true) goto L294;
    L339:
        r14 = r14;
        r121 = r121;
    L341:
        r82 = d(r30);
        r14 = r14;
        r121 = r121;
        goto L286
    L294:
        if (b(r82) == true) goto L339;
        int r83 = r30.getAttributeCount();
        if (r83 <= 0) goto L339;
        int r137 = 0;
    L298:
        int r84 = r137 + 1;
        if (Intrinsics.c(r30.getAttributeName(r137), "event") == true) goto L300;
        r14 = r14;
        r121 = r121;
        if (r84 >= r83) goto L341;
        r137 = r84;
        r14 = r14;
        r121 = r121;
        goto L298
    L300:
        String r85 = r30.getAttributeValue(r137);
        if (d(r30) != 4) goto L339;
        String r86 = r30.getText();
        if (r86 != null) goto L305;
        r14 = r14;
        r121 = r121;
        String r87 = null;
    L326:
        if (URLUtil.isValidUrl(r87) == true) goto L331;
        l5 r88 = this.b;
        if (r88 == null) goto L341;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r88.b("re", "Malformed URL: " + r86 + "; Discarding this tracker");
        goto L341
    L331:
        String r89 = f.get(r85);
        if (r89 != null) goto L334;
        r89 = "unknown";
    L334:
        String r90 = r30.getText();
        Intrinsics.checkNotNullExpressionValue(r90, "vastParser.text");
        r67.a(new p9(r90, 0, r89, null));
        goto L341
    L305:
        int r91 = r86.length() - 1;
        int r138 = 0;
        boolean r139 = false;
    L306:
        r14 = r14;
        if (r138 > r91) goto L323;
        if (r139 == true) goto L310;
        int r140 = r138;
    L311:
        r121 = r121;
        if (Intrinsics.h(r86.charAt(r140), 32) > 0) goto L314;
        boolean r141 = true;
    L315:
        if (r139 == true) goto L319;
        if (r141 == false) goto L317;
        r138 = r138 + 1;
        goto L306
    L317:
        r139 = true;
        goto L306
    L319:
        if (r141 == false) goto L324;
        r91 = r91 - 1;
    L324:
        r87 = r86.subSequence(r138, r91 + 1).toString();
        goto L326
    L314:
        r141 = false;
        goto L315
    L310:
        r140 = r91;
        goto L311
    L323:
        r121 = r121;
        goto L324
    L342:
        r62 = r62;
        r122 = r122;
        r13 = r13;
        r14 = r14;
        r121 = r121;
        if (r71.equals("CompanionClickThrough") == false) goto L388;
        if (d(r30) != 4) goto L388;
        String r92 = r30.getText();
        if (r92 != null) goto L350;
    L353:
        boolean r93 = true;
    L354:
        if (r93 == false) goto L356;
        String r94 = null;
    L374:
        if (URLUtil.isValidUrl(r94) == false) goto L388;
        r67.c = r94;
        goto L388
    L356:
        int r95 = r92.length() - 1;
        int r96 = 0;
        boolean r97 = false;
    L357:
        if (r96 > r95) goto L372;
        if (r97 == true) goto L360;
        int r142 = r96;
    L362:
        if (Intrinsics.h(r92.charAt(r142), 32) > 0) goto L364;
        boolean r143 = true;
    L365:
        if (r97 == false) goto L366;
        if (r143 == false) goto L372;
        r95 = r95 - 1;
        goto L357
    L366:
        if (r143 == false) goto L367;
        r96 = r96 + 1;
        goto L357
    L367:
        r97 = true;
        goto L357
    L364:
        r143 = false;
        goto L365
    L360:
        r142 = r95;
    L372:
        r94 = r92.subSequence(r96, r95 + 1).toString();
        goto L374
    L350:
        if (r92.length() == 0) goto L353;
        r93 = false;
        goto L354
    L376:
        r62 = r62;
        r122 = r122;
        r13 = r13;
        r14 = r14;
        r121 = r121;
        if (r71.equals("IFrameResource") == false) goto L388;
        if (d(r30) != 4) goto L388;
        String r98 = r30.getText();
        if (TextUtils.isEmpty(r98) == true) goto L388;
        r67.a(new oe.a((byte) 3, r98));
        goto L388
    L158:
        if (r71.equals("HTMLResource") == false) goto L385;
        if (d(r30) != 4) goto L385;
        String r99 = r30.getText();
        if (TextUtils.isEmpty(r99) == true) goto L385;
        r67.a(new oe.a((byte) 2, r99));
        goto L385
    L166:
        if (r71.equals("CompanionClickTracking") == false) goto L385;
        if (d(r30) != 4) goto L385;
        String r100 = r30.getText();
        if (r100 != null) goto L173;
    L176:
        boolean r101 = true;
    L177:
        if (r101 == false) goto L179;
        r122 = r122;
        r13 = r13;
        String r102 = null;
    L200:
        if (URLUtil.isValidUrl(r102) == false) goto L201;
        Intrinsics.e(r102);
        r67.a(new p9(r102, 0, "click", null));
        r69 = r102;
        goto L389
    L201:
        l5 r103 = this.b;
        if (r103 == null) goto L206;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r103.b("re", "Malformed URL: " + r102 + "; Discarding this tracker");
        goto L206
    L179:
        int r104 = r100.length() - 1;
        int r105 = 0;
        boolean r221 = false;
    L180:
        r122 = r122;
        if (r105 > r104) goto L197;
        if (r221 == true) goto L184;
        int r144 = r105;
    L185:
        r13 = r13;
        if (Intrinsics.h(r100.charAt(r144), 32) > 0) goto L188;
        boolean r145 = true;
    L189:
        if (r221 == true) goto L193;
        if (r145 == false) goto L191;
        r105 = r105 + 1;
        goto L180
    L191:
        r221 = true;
        goto L180
    L193:
        if (r145 == false) goto L198;
        r104 = r104 - 1;
    L198:
        r102 = r100.subSequence(r105, r104 + 1).toString();
        goto L200
    L188:
        r145 = false;
        goto L189
    L184:
        r144 = r104;
        goto L185
    L197:
        r13 = r13;
        goto L198
    L173:
        if (r100.length() == 0) goto L176;
        r101 = false;
    L390:
        r63 = d(r30);
        r9 = r9;
        r5 = r5;
        r6 = r6;
        r62 = r62;
        r13 = r13;
        r14 = r14;
        r121 = r121;
    L131:
        l5 r106 = this.b;
        if (r106 == null) goto L135;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r106.b("re", "Invalid width or height encountered for a companion and ignoring that.");
    L135:
        r66 = r215;
        r126 = 0;
    L130:
        r215 = 0;
    L391:
        r216 = r9;
        r217 = r5;
        r218 = r6;
        r62 = r62;
        r13 = r13;
        goto L209
    L87:
        if (r16 != 1885066191) goto L597;
        if (r15.equals("Creative") == false) goto L597;
        r22 = r5;
        r23 = r6;
        r9 = true;
        goto L599
    L600:
        r21 = r5;
        if (r3.equals("AdVerifications") == false) goto L605;
        a(r30);
        goto L605
    L28:
        if (r3.equals("Impression") == false) goto L604;
        int r107 = d(r30);
        if (r107 != 4) goto L33;
        String r108 = r30.getText();
        Intrinsics.checkNotNullExpressionValue(r108, "vastParser.text");
        a("Impression", r108);
        r5 = true;
        goto L606
    L33:
        l5 r109 = this.b;
        if (r109 == null) goto L604;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r109.b("re", Intrinsics.o("VAST Schema Error: VastAdTagUri at appropriate hierarchy not found or invalid - ", Integer.valueOf(r107)));
        goto L604
    L38:
        if (r3.equals("Extensions") == false) goto L604;
        b(r30);
        goto L604
    L42:
        if (r3.equals("Error") == false) goto L604;
        d(r30);
        String r146 = r30.getText();
        Intrinsics.checkNotNullExpressionValue(r146, "vastParser.text");
        a("error", r146);
        goto L604
    }

    public final int d(XmlPullParser r3) {
        return r3.next();
    L9:
        l5 r4 = this.b;
        if (r4 == null) goto L19;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        String r0 = "Parsing failed.";
    L13:
        r4.b("re", r0);
        return -1;
    L19:
        return -1;
    L5:
        r4 = this.b;
        if (r4 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r0 = "VAST Schema validation error: VAST node at appropriate hierarchy not found.";
        goto L13
    L18:
        return -1;
    }

    public final void e(XmlPullParser r6) {
    L2:
        int r0 = d(r6);
        if (r6.getName() == null) goto L11;
        if (Intrinsics.c(r6.getName(), "TrackingEvents") == false) goto L11;
        if (b(r0) == false) goto L11;
        return;
    L11:
        if (r6.getName() == null) goto L2;
        if (Intrinsics.c("Tracking", r6.getName()) == false) goto L2;
        if (b(r0) == true) goto L2;
        int r1 = r6.getAttributeCount();
        int r2 = 0;
        if (r1 <= 0) goto L2;
    L18:
        int r3 = r2 + 1;
        if (Intrinsics.c(r6.getAttributeName(r2), "event") == true) goto L20;
        if (r3 >= r1) goto L2;
        r2 = r3;
        goto L18
    L20:
        String r4 = r6.getAttributeValue(r2);
        if (d(r6) != 4) goto L2;
        HashMap<String, String> r5 = f;
        if (r5.containsKey(r4) == false) goto L2;
        String r7 = r5.get(r4);
        Intrinsics.e(r7);
        Intrinsics.checkNotNullExpressionValue(r7, "vastTrackerLookup[event]!!");
        String r8 = r6.getText();
        Intrinsics.checkNotNullExpressionValue(r8, "vastParser.text");
        a(r7, r8);
        goto L2
    }

    public final void f(XmlPullParser r18) {
        int r1 = this.e + 1;
        this.e = r1;
        if (r1 <= this.a.getMaxWrapperLimit()) goto L10;
        l5 r2 = this.b;
        if (r2 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r2.b("re", "Schema Validation Error:Max VAST wrapper limit exceeded");
    L8:
        c(302);
        return;
    L10:
        int r3 = d(r18);
        boolean r6 = false;
        boolean r7 = false;
    L12:
        if (r18.getName() == null) goto L27;
        if (Intrinsics.c(r18.getName(), "Wrapper") == false) goto L27;
        if (b(r3) == false) goto L27;
        if (r6 == false) goto L20;
        if (r7 == false) goto L20;
        return;
    L20:
        l5 r4 = this.b;
        if (r4 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r4.b("re", "VAST Wrapper Error: VastAdTagUri at appropriate hierarchy not found or invalid");
    L24:
        c(101);
        return;
    L27:
        if (r18.getName() == null) goto L128;
        if (b(r3) == true) goto L128;
        String r5 = r18.getName();
        if (r5 == null) goto L128;
        switch(r5.hashCode()) {
            case -2077435339: goto L124;
            case -2049897434: goto L120;
            case -587420703: goto L60;
            case 67232232: goto L54;
            case 184043572: goto L50;
            case 611554000: goto L46;
            case 2114088489: goto L36;
            default: goto L128;
        };
    L36:
        if (r5.equals("Impression") == false) goto L128;
        int r8 = d(r18);
        if (r8 != 4) goto L41;
        String r9 = r18.getText();
        Intrinsics.checkNotNullExpressionValue(r9, "vastParser.text");
        a("Impression", r9);
        r7 = true;
        goto L128
    L41:
        l5 r10 = this.b;
        if (r10 == null) goto L128;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r10.b("re", Intrinsics.o("VAST Wrapper Error: VastAdTagUri at appropriate hierarchy not found or invalid - ", Integer.valueOf(r8)));
        goto L128
    L46:
        if (r5.equals("TrackingEvents") == false) goto L128;
        e(r18);
        goto L128
    L50:
        if (r5.equals("Extensions") == false) goto L128;
        b(r18);
        goto L128
    L54:
        if (r5.equals("Error") == false) goto L128;
        if (d(r18) != 4) goto L128;
        String r11 = r18.getText();
        Intrinsics.checkNotNullExpressionValue(r11, "vastParser.text");
        a("error", r11);
        goto L128
    L60:
        if (r5.equals("VASTAdTagURI") == false) goto L128;
        if (d(r18) != 4) goto L113;
        String r12 = r18.getText();
        if (r12 != null) goto L67;
    L70:
        boolean r13 = true;
    L71:
        if (r13 == false) goto L74;
        String r14 = null;
    L73:
        String r15 = r14;
        int r16 = 300;
        if (r15 == null) goto L93;
        if (URLUtil.isValidUrl(r15) == false) goto L105;
        ea r17 = new ea("GET", r15, false, this.b, null);
        r17.t = false;
        r17.u = false;
        r17.x = false;
        r17.r = true;
        Intrinsics.checkNotNullParameter(r17, "mRequest");
        fa r19 = r17.b();
        if (r19.d() == false) goto L104;
        r16 = 301;
        goto L105
    L104:
        a(r19.b());
    L107:
        if (this.c.m == 0) goto L109;
        boolean r20 = true;
    L110:
        if (r20 == true) goto L111;
        r6 = true;
        goto L128
    L111:
        return;
    L109:
        r20 = false;
    L105:
        c(r16);
        goto L107
    L93:
        l5 r21 = this.b;
        if (r21 == null) goto L97;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r21.b("re", "VAST Wrapper Error: VastAdTagUri at appropriate hierarchy not found or invalid");
    L97:
        c(300);
        return;
    L74:
        Intrinsics.checkNotNullExpressionValue(r12, "nextHopWrapperUrl");
        int r22 = r12.length() - 1;
        int r23 = 0;
        boolean r24 = false;
    L75:
        if (r23 > r22) goto L90;
        if (r24 == true) goto L78;
        int r110 = r23;
    L80:
        if (Intrinsics.h(r12.charAt(r110), 32) > 0) goto L82;
        boolean r111 = true;
    L83:
        if (r24 == false) goto L84;
        if (r111 == false) goto L90;
        r22 = r22 - 1;
        goto L75
    L84:
        if (r111 == false) goto L85;
        r23 = r23 + 1;
        goto L75
    L85:
        r24 = true;
        goto L75
    L82:
        r111 = false;
        goto L83
    L78:
        r110 = r22;
    L90:
        r14 = r12.subSequence(r23, r22 + 1).toString();
        goto L73
    L67:
        if (r12.length() == 0) goto L70;
        r13 = false;
        goto L71
    L113:
        l5 r25 = this.b;
        if (r25 == null) goto L117;
        Intrinsics.checkNotNullExpressionValue("re", "TAG");
        r25.b("re", "VAST Wrapper Error: VastAdTagUri at appropriate hierarchy not found or invalid");
    L117:
        c(101);
        return;
    L120:
        if (r5.equals("VideoClicks") == false) goto L128;
        a(r18, false);
        goto L128
    L124:
        if (r5.equals("AdVerifications") == false) goto L128;
        a(r18);
    L128:
        r3 = d(r18);
        goto L12
    }
}
