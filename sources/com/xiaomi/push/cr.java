package com.xiaomi.push;

import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes4.dex */
public class cr {
    private static XmlPullParser a;

    static {
    }

    public static cg a(String r1, String r2, XmlPullParser r3) {
        Object r4 = cq.a().m434a("all", "xm:chat");
        if (r4 != null) goto L5;
        return null;
    L5:
        if ((r4 instanceof com.xiaomi.push.service.k) == true) goto L7;
        return null;
    L7:
        return ((com.xiaomi.push.service.k) r4).b(r3);
    }

    public static ch a(XmlPullParser r13, bt r14) {
        String r1 = r13.getAttributeValue("", "id");
        String r2 = r13.getAttributeValue("", RemoteMessageConst.TO);
        String r3 = r13.getAttributeValue("", RemoteMessageConst.FROM);
        String r4 = r13.getAttributeValue("", "chid");
        ch.a r5 = ch.a.a(r13.getAttributeValue("", "type"));
        HashMap r6 = new HashMap();
        boolean r7 = false;
        int r8 = 0;
    L4:
        if (r8 >= r13.getAttributeCount()) goto L6;
        String r9 = r13.getAttributeName(r8);
        r6.put(r9, r13.getAttributeValue("", r9));
        r8 = r8 + 1;
        goto L4
    L6:
        ch r10 = null;
        cn r11 = null;
    L7:
        if (r7 == true) goto L19;
        int r12 = r13.next();
        if (r12 == 2) goto L10;
        if (r12 != 3) goto L7;
        if (r13.getName().equals("iq") == false) goto L7;
        r7 = true;
        goto L7
    L10:
        String r15 = r13.getName();
        String r16 = r13.getNamespace();
        if (r15.equals("error") == true) goto L12;
        r10 = new ch();
        r10.a(a(r15, r16, r13));
        goto L7
    L12:
        r11 = m438a(r13);
        goto L7
    L19:
        if (r10 == null) goto L21;
    L28:
        r10.k(r1);
        r10.m(r2);
        r10.l(r4);
        r10.n(r3);
        r10.a(r5);
        r10.a(r11);
        r10.a(r6);
        return r10;
    L21:
        if (ch.a.a != r5) goto L23;
    L26:
        cs r17 = new cs();
        r17.k(r1);
        r17.m(r3);
        r17.n(r2);
        r17.a(ch.a.d);
        r17.l(r4);
        r17.a(new cn(cn.a.e));
        r14.a(r17);
        com.xiaomi.channel.commonutils.logger.b.d("iq usage error. send packet in packet parser.");
        return null;
    L23:
        if (ch.a.b == r5) goto L26;
        r10 = new ct();
        goto L28
    }

    public static cj a(XmlPullParser r16) {
        boolean r12 = false;
        String r14 = null;
        if ("1".equals(r16.getAttributeValue("", "s")) == false) goto L40;
        String r3 = r16.getAttributeValue("", "chid");
        String r10 = r16.getAttributeValue("", "id");
        String r9 = r16.getAttributeValue("", RemoteMessageConst.FROM);
        String r8 = r16.getAttributeValue("", RemoteMessageConst.TO);
        String r1 = r16.getAttributeValue("", "type");
        com.xiaomi.push.service.az.b r7 = com.xiaomi.push.service.az.a().a(r3, r8);
        if (r7 != null) goto L7;
        r7 = com.xiaomi.push.service.az.a().a(r3, r9);
    L7:
        if (r7 == null) goto L39;
        cj r11 = null;
    L10:
        if (r12 == true) goto L34;
        int r5 = r16.next();
        if (r5 == 2) goto L14;
        if (r5 != 3) goto L10;
        if (r16.getName().equals(CrashHianalyticsData.MESSAGE) == false) goto L10;
        r12 = true;
        goto L10
    L14:
        if ("s".equals(r16.getName()) == false) goto L28;
        if (r16.next() != 4) goto L26;
        String r6 = r16.getText();
        if ("5".equals(r3) == true) goto L23;
        if ("6".equals(r3) == true) goto L23;
        a(com.xiaomi.push.service.bh.a(com.xiaomi.push.service.bh.a(r7.h, r10), r6));
        a.next();
        r11 = a(a);
    L23:
        ci r0 = new ci();
        r0.l(r3);
        r0.b(true);
        r0.n(r9);
        r0.m(r8);
        r0.k(r10);
        r0.f(r1);
        cg r2 = new cg("s", null, null, null);
        r2.m425a(r6);
        r0.a(r2);
        return r0;
    L26:
        throw new cd("error while receiving a encrypted message with wrong format");
    L28:
        throw new cd("error while receiving a encrypted message with wrong format");
    L34:
        if (r11 == null) goto L37;
        return r11;
    L37:
        throw new cd("error while receiving a encrypted message with wrong format");
    L39:
        throw new cd("the channel id is wrong while receiving a encrypted message");
    L40:
        ci r4 = new ci();
        String r13 = r16.getAttributeValue("", "id");
        if (r13 != null) goto L43;
        r13 = "ID_NOT_AVAILABLE";
    L43:
        r4.k(r13);
        r4.m(r16.getAttributeValue("", RemoteMessageConst.TO));
        r4.n(r16.getAttributeValue("", RemoteMessageConst.FROM));
        r4.l(r16.getAttributeValue("", "chid"));
        r4.a(r16.getAttributeValue("", HiAnalyticsConstant.HaKey.BI_KEY_APPID));
        String r15 = r16.getAttributeValue("", "transient");     // Catch: Exception -> L46
    L107:
        String r17 = r16.getAttributeValue("", "seq");     // Catch: Exception -> L104
        if (TextUtils.isEmpty(r17) == true) goto L111;
        r4.b(r17);     // Catch: Exception -> L104
    L111:
        String r18 = r16.getAttributeValue("", "mseq");     // Catch: Exception -> L105
        if (TextUtils.isEmpty(r18) == true) goto L115;
        r4.c(r18);     // Catch: Exception -> L105
    L115:
        String r19 = r16.getAttributeValue("", "fseq");     // Catch: Exception -> L106
        if (TextUtils.isEmpty(r19) == true) goto L113;
        r4.d(r19);     // Catch: Exception -> L106
    L113:
        String r20 = r16.getAttributeValue("", "status");     // Catch: Exception -> L60
        if (TextUtils.isEmpty(r20) == true) goto L62;
        r4.e(r20);     // Catch: Exception -> L60
    L62:
        if (TextUtils.isEmpty(r15) == false) goto L64;
    L66:
        boolean r21 = false;
    L67:
        r4.a(r21);
        r4.f(r16.getAttributeValue("", "type"));
        String r22 = b(r16);
        if (r22 != null) goto L70;
    L72:
        cj.q();
    L73:
        if (r12 == true) goto L102;
        int r23 = r16.next();
        if (r23 == 2) goto L76;
        if (r23 != 3) goto L73;
        if (r16.getName().equals(CrashHianalyticsData.MESSAGE) == false) goto L73;
        r12 = true;
        goto L73
    L76:
        String r24 = r16.getName();
        String r25 = r16.getNamespace();
        if (TextUtils.isEmpty(r25) == false) goto L80;
        r25 = "xm";
    L80:
        if (r24.equals("subject") == false) goto L83;
        b(r16);
        r4.g(m439a(r16));
        goto L73
    L83:
        if (r24.equals("body") == false) goto L89;
        String r26 = r16.getAttributeValue("", "encode");
        String r27 = m439a(r16);
        if (TextUtils.isEmpty(r26) == true) goto L87;
        r4.a(r27, r26);
        goto L73
    L87:
        r4.h(r27);
        goto L73
    L89:
        if (r24.equals("thread") == false) goto L93;
        if (r14 != null) goto L73;
        r14 = r16.nextText();
        goto L73
    L93:
        if (r24.equals("error") == false) goto L95;
        r4.a(m438a(r16));
        goto L73
    L95:
        r4.a(a(r24, r25, r16));
        goto L73
    L102:
        r4.i(r14);
        return r4;
    L70:
        if ("".equals(r22.trim()) == true) goto L72;
        r4.j(r22);
        goto L73
    L64:
        if (r15.equalsIgnoreCase("true") == false) goto L66;
        r21 = true;
    L46:
        r15 = null;
        goto L107
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static cl m436a(XmlPullParser r7) {
        cl.b r0 = cl.b.a;
        String r2 = r7.getAttributeValue("", "type");
        if (r2 != null) goto L5;
    L9:
        cl r3 = new cl(r0);
        r3.m(r7.getAttributeValue("", RemoteMessageConst.TO));
        r3.n(r7.getAttributeValue("", RemoteMessageConst.FROM));
        r3.l(r7.getAttributeValue("", "chid"));
        String r1 = r7.getAttributeValue("", "id");
        if (r1 != null) goto L12;
        r1 = "ID_NOT_AVAILABLE";
    L12:
        r3.k(r1);
        boolean r4 = false;
    L13:
        if (r4 == true) goto L40;
        int r5 = r7.next();
        if (r5 == 2) goto L16;
        if (r5 != 3) goto L13;
        if (r7.getName().equals("presence") == false) goto L13;
        r4 = true;
        goto L13
    L16:
        String r6 = r7.getName();
        String r8 = r7.getNamespace();
        if (r6.equals("status") == true) goto L18;
        if (r6.equals(RemoteMessageConst.Notification.PRIORITY) == false) goto L26;
        r3.a(Integer.parseInt(r7.nextText()));     // Catch: IllegalArgumentException -> L23 NumberFormatException -> L24
    L23:
        r3.a(0);
        goto L13
    L26:
        if (r6.equals("show") == true) goto L27;
        if (r6.equals("error") == true) goto L33;
        r3.a(a(r6, r8, r7));
        goto L13
    L33:
        r3.a(m438a(r7));
        goto L13
    L27:
        String r9 = r7.nextText();
        r3.a(cl.a.valueOf(r9));     // Catch: IllegalArgumentException -> L30
    L30:
        System.err.println("Found invalid presence mode " + r9);
        goto L13
    L18:
        r3.a(r7.nextText());
        goto L13
    L40:
        return r3;
    L5:
        if (r2.equals("") == true) goto L9;
        r0 = cl.b.valueOf(r2);     // Catch: IllegalArgumentException -> L8
    L8:
        System.err.println("Found invalid presence type " + r2);
        goto L9
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static cm m437a(XmlPullParser r4) {
        cm r0 = null;
        boolean r1 = false;
    L3:
        if (r1 == true) goto L12;
        int r2 = r4.next();
        if (r2 == 2) goto L6;
        if (r2 != 3) goto L3;
        if (r4.getName().equals("error") == false) goto L3;
        r1 = true;
        goto L3
    L6:
        r0 = new cm(r4.getName());
        goto L3
    L12:
        return r0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static cn m438a(XmlPullParser r10) {
        ArrayList r6 = new ArrayList();
        boolean r0 = false;
        String r2 = "-1";
        String r3 = null;
        String r5 = null;
        int r4 = 0;
    L4:
        if (r4 >= r10.getAttributeCount()) goto L15;
        if (r10.getAttributeName(r4).equals("code") == false) goto L9;
        r2 = r10.getAttributeValue("", "code");
    L9:
        if (r10.getAttributeName(r4).equals("type") == false) goto L12;
        r5 = r10.getAttributeValue("", "type");
    L12:
        if (r10.getAttributeName(r4).equals("reason") == false) goto L14;
        r3 = r10.getAttributeValue("", "reason");
    L14:
        r4 = r4 + 1;
        goto L4
    L15:
        String r7 = null;
        String r8 = null;
    L16:
        if (r0 == true) goto L34;
        int r1 = r10.next();
        if (r1 == 2) goto L20;
        if (r1 == 3) goto L29;
        if (r1 != 4) goto L16;
        r8 = r10.getText();
        goto L16
    L29:
        if (r10.getName().equals("error") == false) goto L16;
        r0 = true;
        goto L16
    L20:
        if (r10.getName().equals("text") == true) goto L21;
        String r9 = r10.getName();
        String r11 = r10.getNamespace();
        if ("urn:ietf:params:xml:ns:xmpp-stanzas".equals(r11) == true) goto L24;
        r6.add(a(r9, r11, r10));
        goto L16
    L24:
        r7 = r9;
        goto L16
    L21:
        r8 = r10.nextText();
        goto L16
    L34:
        if (r5 != null) goto L36;
        String r12 = "cancel";
    L38:
        return new cn(Integer.parseInt(r2), r12, r3, r7, r8, r6);
    L36:
        r12 = r5;
        goto L38
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static String m439a(XmlPullParser r4) {
        int r0 = r4.getDepth();
        String r1 = "";
    L4:
        if (r4.next() != 3) goto L9;
        if (r4.getDepth() != r0) goto L9;
        return r1;
    L9:
        r1 = r1 + r4.getText();
        goto L4
    }

    private static void a(byte[] r3) {
        if (a == null) goto L8;
    L5:
        a.setInput(new InputStreamReader(new ByteArrayInputStream(r3)));
        return;
    L8:
        XmlPullParser r0 = XmlPullParserFactory.newInstance().newPullParser();     // Catch: XmlPullParserException -> L7
        a = r0;     // Catch: XmlPullParserException -> L7
        r0.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);     // Catch: XmlPullParserException -> L7
        goto L5
    }

    private static String b(XmlPullParser r3) {
        int r0 = 0;
    L4:
        if (r0 >= r3.getAttributeCount()) goto L15;
        String r1 = r3.getAttributeName(r0);
        if ("xml:lang".equals(r1) == true) goto L14;
        if ("lang".equals(r1) == false) goto L12;
        if ("xml".equals(r3.getAttributePrefix(r0)) == true) goto L14;
    L12:
        r0 = r0 + 1;
    L14:
        return r3.getAttributeValue(r0);
    L15:
        return null;
    }
}
