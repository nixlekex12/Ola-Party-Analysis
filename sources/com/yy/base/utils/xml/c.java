package com.yy.base.utils.xml;

import android.util.Xml;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static final HashMap a(InputStream r2) throws XmlPullParserException, IOException {
        XmlPullParser r0 = Xml.newPullParser();
        r0.setInput(r2, null);
        return (HashMap) g(r0, new String[1]);
    }

    public static final int[] b(XmlPullParser r5, String r6, String[] r7) throws XmlPullParserException, IOException {
        int[] r8 = new int[Integer.parseInt(r5.getAttributeValue(null, "num"))];
        int r1 = 0;
        int r2 = r5.getEventType();
    L5:
        if (r2 != 2) goto L17;
        if (r5.getName().equals("item") == false) goto L15;
        r8[r1] = Integer.parseInt(r5.getAttributeValue(null, "value"));     // Catch: NumberFormatException -> L10 NullPointerException -> L12
    L26:
        r2 = r5.next();
        if (r2 != 1) goto L5;
        throw new XmlPullParserException("Document ended before " + r6 + " end tag");
    L13:
        throw new XmlPullParserException("Need value attribute in item");
    L11:
        throw new XmlPullParserException("Not a number in value attribute in item");
    L15:
        throw new XmlPullParserException("Expected item tag at: " + r5.getName());
    L17:
        if (r2 != 3) goto L26;
        if (r5.getName().equals(r6) == true) goto L20;
        if (r5.getName().equals("item") == false) goto L25;
        r1 = r1 + 1;
        goto L26
    L25:
        throw new XmlPullParserException("Expected " + r6 + " end tag at: " + r5.getName());
    L20:
        return r8;
    L34:
        throw new XmlPullParserException("Need num attribute in byte-array");
    L32:
        throw new XmlPullParserException("Not a number in num attribute in byte-array");
    }

    public static final ArrayList c(XmlPullParser r3, String r4, String[] r5) throws XmlPullParserException, IOException {
        ArrayList r0 = new ArrayList();
        int r1 = r3.getEventType();
    L4:
        if (r1 != 2) goto L7;
        r0.add(f(r3, r5));
    L13:
        r1 = r3.next();
        if (r1 != 1) goto L4;
        throw new XmlPullParserException("Document ended before " + r4 + " end tag");
    L7:
        if (r1 != 3) goto L13;
        if (r3.getName().equals(r4) == false) goto L12;
        return r0;
    L12:
        throw new XmlPullParserException("Expected " + r4 + " end tag at: " + r3.getName());
    }

    public static final HashMap d(XmlPullParser r3, String r4, String[] r5) throws XmlPullParserException, IOException {
        HashMap r0 = new HashMap();
        int r1 = r3.getEventType();
    L4:
        if (r1 != 2) goto L11;
        Object r2 = f(r3, r5);
        String r6 = r5[0];
        if (r6 == null) goto L9;
        r0.put(r6, r2);
    L17:
        r1 = r3.next();
        if (r1 != 1) goto L4;
        throw new XmlPullParserException("Document ended before " + r4 + " end tag");
    L9:
        throw new XmlPullParserException("Map value without name attribute: " + r3.getName());
    L11:
        if (r1 != 3) goto L17;
        if (r3.getName().equals(r4) == false) goto L16;
        return r0;
    L16:
        throw new XmlPullParserException("Expected " + r4 + " end tag at: " + r3.getName());
    }

    public static final HashSet e(XmlPullParser r3, String r4, String[] r5) throws XmlPullParserException, IOException {
        HashSet r0 = new HashSet();
        int r1 = r3.getEventType();
    L4:
        if (r1 != 2) goto L7;
        r0.add(f(r3, r5));
    L13:
        r1 = r3.next();
        if (r1 != 1) goto L4;
        throw new XmlPullParserException("Document ended before " + r4 + " end tag");
    L7:
        if (r1 != 3) goto L13;
        if (r3.getName().equals(r4) == false) goto L12;
        return r0;
    L12:
        throw new XmlPullParserException("Expected " + r4 + " end tag at: " + r3.getName());
    }

    private static final Object f(XmlPullParser r10, String[] r11) throws XmlPullParserException, IOException {
        Object r0 = null;
        String r1 = r10.getAttributeValue(null, "name");
        String r2 = r10.getName();
        if (r2.equals("null") == true) goto L41;
        if (r2.equals("string") == false) goto L26;
        String r3 = "";
    L8:
        int r4 = r10.next();
        if (r4 == 1) goto L24;
        if (r4 == 3) goto L12;
        if (r4 == 4) goto L18;
        if (r4 != 2) goto L8;
        throw new XmlPullParserException("Unexpected start tag in <string>: " + r10.getName());
    L18:
        r3 = r3 + r10.getText();
        goto L8
    L12:
        if (r10.getName().equals("string") == false) goto L16;
        r11[0] = r1;
        return r3;
    L16:
        throw new XmlPullParserException("Unexpected end tag in <string>: " + r10.getName());
    L24:
        throw new XmlPullParserException("Unexpected end of document in <string>");
    L26:
        if (r2.equals("int") == false) goto L29;
        r0 = Integer.valueOf(Integer.parseInt(r10.getAttributeValue(null, "value")));
        goto L41
    L29:
        if (r2.equals("long") == false) goto L32;
        r0 = Long.valueOf(r10.getAttributeValue(null, "value"));
        goto L41
    L32:
        if (r2.equals("float") == false) goto L36;
        Object r5 = new Float(r10.getAttributeValue(null, "value"));
    L34:
        r0 = r5;
        goto L41
    L36:
        if (r2.equals("double") == false) goto L39;
        r5 = new Double(r10.getAttributeValue(null, "value"));
        goto L34
    L39:
        if (r2.equals("boolean") == false) goto L61;
        r0 = Boolean.valueOf(r10.getAttributeValue(null, "value"));
        goto L41
    L61:
        if (r2.equals("int-array") == false) goto L65;
        r10.next();
        int[] r12 = b(r10, "int-array", r11);
        r11[0] = r1;
        return r12;
    L65:
        if (r2.equals("map") == false) goto L69;
        r10.next();
        HashMap r13 = d(r10, "map", r11);
        r11[0] = r1;
        return r13;
    L69:
        if (r2.equals("set") == false) goto L73;
        r10.next();
        HashSet r14 = e(r10, "set", r11);
        r11[0] = r1;
        return r14;
    L73:
        if (r2.equals("list") == false) goto L77;
        r10.next();
        ArrayList r15 = c(r10, "list", r11);
        r11[0] = r1;
        return r15;
    L77:
        throw new XmlPullParserException("Unknown tag: " + r2);
    L41:
        int r6 = r10.next();
        if (r6 == 1) goto L59;
        if (r6 == 3) goto L46;
        if (r6 == 4) goto L57;
        if (r6 != 2) goto L41;
        throw new XmlPullParserException("Unexpected start tag in <" + r2 + ">: " + r10.getName());
    L57:
        throw new XmlPullParserException("Unexpected text in <" + r2 + ">: " + r10.getName());
    L46:
        if (r10.getName().equals(r2) == false) goto L50;
        r11[0] = r1;
        return r0;
    L50:
        throw new XmlPullParserException("Unexpected end tag in <" + r2 + ">: " + r10.getName());
    L59:
        throw new XmlPullParserException("Unexpected end of document in <" + r2 + ">");
    }

    public static final Object g(XmlPullParser r2, String[] r3) throws XmlPullParserException, IOException {
        int r0 = r2.getEventType();
    L4:
        if (r0 == 2) goto L6;
        if (r0 == 3) goto L19;
        if (r0 == 4) goto L17;
        r0 = r2.next();
        if (r0 != 1) goto L4;
        throw new XmlPullParserException("Unexpected end of document");
    L17:
        throw new XmlPullParserException("Unexpected text: " + r2.getText());
    L19:
        throw new XmlPullParserException("Unexpected end tag at: " + r2.getName());
    L6:
        return f(r2, r3);
    }

    public static final void h(byte[] r7, String r8, XmlSerializer r9) throws XmlPullParserException, IOException {
        if (r7 != null) goto L6;
        r9.startTag(null, "null");
        r9.endTag(null, "null");
        return;
    L6:
        r9.startTag(null, "byte-array");
        if (r8 == null) goto L9;
        r9.attribute(null, "name", r8);
    L9:
        int r10 = r7.length;
        r9.attribute(null, "num", Integer.toString(r10));
        StringBuilder r2 = new StringBuilder(r7.length * 2);
        int r3 = 0;
    L10:
        if (r3 >= r10) goto L20;
        byte r4 = r7[r3];
        int r5 = r4 >> 4;
        if (r5 < 10) goto L14;
        int r6 = (r5 + 97) - 10;
    L15:
        r2.append(r6);
        int r11 = r4 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r11 < 10) goto L18;
        int r12 = (r11 + 97) - 10;
    L19:
        r2.append(r12);
        r3 = r3 + 1;
        goto L10
    L18:
        r12 = r11 + 48;
        goto L19
    L14:
        r6 = r5 + 48;
        goto L15
    L20:
        r9.text(r2.toString());
        r9.endTag(null, "byte-array");
    }

    public static final void i(int[] r6, String r7, XmlSerializer r8) throws XmlPullParserException, IOException {
        if (r6 != null) goto L6;
        r8.startTag(null, "null");
        r8.endTag(null, "null");
        return;
    L6:
        r8.startTag(null, "int-array");
        if (r7 == null) goto L9;
        r8.attribute(null, "name", r7);
    L9:
        int r9 = r6.length;
        r8.attribute(null, "num", Integer.toString(r9));
        int r2 = 0;
    L10:
        if (r2 >= r9) goto L12;
        r8.startTag(null, "item");
        r8.attribute(null, "value", Integer.toString(r6[r2]));
        r8.endTag(null, "item");
        r2 = r2 + 1;
        goto L10
    L12:
        r8.endTag(null, "int-array");
    }

    public static final void j(List r4, String r5, XmlSerializer r6) throws XmlPullParserException, IOException {
        if (r4 != null) goto L6;
        r6.startTag(null, "null");
        r6.endTag(null, "null");
        return;
    L6:
        r6.startTag(null, "list");
        if (r5 == null) goto L9;
        r6.attribute(null, "name", r5);
    L9:
        int r7 = r4.size();
        int r2 = 0;
    L10:
        if (r2 >= r7) goto L12;
        n(r4.get(r2), null, r6);
        r2 = r2 + 1;
        goto L10
    L12:
        r6.endTag(null, "list");
    }

    public static final void k(Map r3, OutputStream r4) throws XmlPullParserException, IOException {
        b r0 = new b();
        r0.setOutput(r4, "utf-8");
        r0.startDocument(null, Boolean.TRUE);
        r0.setFeature("http://xmlpull.org/v1/doc/features.html#indent-output", true);
        l(r3, null, r0);
        r0.endDocument();
    }

    public static final void l(Map r3, String r4, XmlSerializer r5) throws XmlPullParserException, IOException {
        if (r3 != null) goto L6;
        r5.startTag(null, "null");
        r5.endTag(null, "null");
        return;
    L6:
        Iterator r6 = r3.entrySet().iterator();
        r5.startTag(null, "map");
        if (r4 == null) goto L10;
        r5.attribute(null, "name", r4);
    L10:
        if (r6.hasNext() == false) goto L12;
        Map.Entry r7 = (Map.Entry) r6.next();
        n(r7.getValue(), (String) r7.getKey(), r5);
        goto L10
    L12:
        r5.endTag(null, "map");
    }

    public static final void m(Set r3, String r4, XmlSerializer r5) throws XmlPullParserException, IOException {
        if (r3 != null) goto L6;
        r5.startTag(null, "null");
        r5.endTag(null, "null");
        return;
    L6:
        Iterator r6 = r3.iterator();
        r5.startTag(null, "set");
        if (r4 == null) goto L10;
        r5.attribute(null, "name", r4);
    L10:
        if (r6.hasNext() == false) goto L12;
        n(r6.next(), null, r5);
        goto L10
    L12:
        r5.endTag(null, "set");
    }

    public static final void n(Object r4, String r5, XmlSerializer r6) throws XmlPullParserException, IOException {
        if (r4 != null) goto L10;
        r6.startTag(null, "null");
        if (r5 == null) goto L7;
        r6.attribute(null, "name", r5);
    L7:
        r6.endTag(null, "null");
        return;
    L10:
        if ((r4 instanceof String) == false) goto L17;
        r6.startTag(null, "string");
        if (r5 == null) goto L14;
        r6.attribute(null, "name", r5);
    L14:
        r6.text(r4.toString());
        r6.endTag(null, "string");
        return;
    L17:
        if ((r4 instanceof Integer) == false) goto L20;
        String r2 = "int";
    L31:
        r6.startTag(null, r2);
        if (r5 == null) goto L34;
        r6.attribute(null, "name", r5);
    L34:
        r6.attribute(null, "value", r4.toString());
        r6.endTag(null, r2);
        return;
    L20:
        if ((r4 instanceof Long) == false) goto L23;
        r2 = "long";
        goto L31
    L23:
        if ((r4 instanceof Float) == false) goto L26;
        r2 = "float";
        goto L31
    L26:
        if ((r4 instanceof Double) == false) goto L29;
        r2 = "double";
        goto L31
    L29:
        if ((r4 instanceof Boolean) == false) goto L37;
        r2 = "boolean";
        goto L31
    L37:
        if ((r4 instanceof byte[]) == false) goto L41;
        h((byte[]) r4, r5, r6);
        return;
    L41:
        if ((r4 instanceof int[]) == false) goto L45;
        i((int[]) r4, r5, r6);
        return;
    L45:
        if ((r4 instanceof Map) == false) goto L49;
        l((Map) r4, r5, r6);
        return;
    L49:
        if ((r4 instanceof Set) == false) goto L53;
        m((Set) r4, r5, r6);
        return;
    L53:
        if ((r4 instanceof List) == false) goto L57;
        j((List) r4, r5, r6);
        return;
    L57:
        if ((r4 instanceof CharSequence) == false) goto L64;
        r6.startTag(null, "string");
        if (r5 == null) goto L61;
        r6.attribute(null, "name", r5);
    L61:
        r6.text(r4.toString());
        r6.endTag(null, "string");
        return;
    L64:
        throw new RuntimeException("writeValueXml: unable to write value " + r4 + "type:" + r4.getClass());
    }
}
