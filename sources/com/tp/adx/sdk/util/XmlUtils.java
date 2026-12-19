package com.tp.adx.sdk.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes4.dex */
public class XmlUtils {

    public interface NodeProcessor<T> {
        T process(Node r1);
    }

    public class a implements NodeProcessor<String> {
        public a() {
        }

        @Override // com.tp.adx.sdk.util.XmlUtils.NodeProcessor
        public String process(Node r1) {
            return XmlUtils.getNodeValue(r1);
        }
    }

    public class b implements NodeProcessor<String> {
        public b() {
        }

        @Override // com.tp.adx.sdk.util.XmlUtils.NodeProcessor
        public String process(Node r1) {
            return XmlUtils.getNodeValue(r1);
        }
    }

    public class c implements NodeProcessor<Node> {
        public c() {
        }

        @Override // com.tp.adx.sdk.util.XmlUtils.NodeProcessor
        public Node process(Node r1) {
            return r1;
        }
    }

    public XmlUtils() {
    }

    public static String getAttributeValue(Node r1, String r2) {
        if (r1 == null) goto L10;
        if (r2 == null) goto L10;
        Node r3 = r1.getAttributes().getNamedItem(r2);
        if (r3 == null) goto L10;
        return r3.getNodeValue();
    L10:
        return null;
    }

    public static Integer getAttributeValueAsInt(Node r1, String r2) {
        if (r1 == null) goto L8;
        if (r2 == null) goto L8;
        return Integer.valueOf(Integer.parseInt(getAttributeValue(r1, r2)));
    L8:
        return null;
    }

    public static <T> T getFirstMatchFromDocument(Document r3, String r4, String r5, String r6, NodeProcessor<T> r7) {
        if (r3 != null) goto L5;
        return null;
    L5:
        NodeList r8 = r3.getElementsByTagName(r4);
        if (r8 != null) goto L8;
        return null;
    L8:
        int r9 = 0;
        if (r6 != null) goto L11;
        List r10 = null;
    L13:
        if (r9 >= r8.getLength()) goto L22;
        Node r1 = r8.item(r9);
        if (r1 == null) goto L21;
        if (nodeMatchesAttributeFilter(r1, r5, r10) == false) goto L21;
        T r2 = r7.process(r1);
        if (r2 == null) goto L21;
        return r2;
    L21:
        r9 = r9 + 1;
        goto L13
    L22:
        return null;
    L11:
        r10 = Arrays.asList(new String[]{r6});
        goto L13
    }

    public static Node getFirstMatchingChildNode(Node r1, String r2) {
        return getFirstMatchingChildNode(r1, r2, null, null);
    }

    public static Node getFirstMatchingChildNode(Node r1, String r2, String r3, List<String> r4) {
        if (r1 == null) goto L12;
        if (r2 == null) goto L12;
        List<Node> r5 = getMatchingChildNodes(r1, r2, r3, r4);
        if (r5 == null) goto L12;
        if (r5.isEmpty() == true) goto L12;
        return r5.get(0);
    L12:
        return null;
    }

    public static String getFirstMatchingStringData(Document r1, String r2) {
        return getFirstMatchingStringData(r1, r2, null, null);
    }

    public static String getFirstMatchingStringData(Document r1, String r2, String r3, String r4) {
        return (String) getFirstMatchFromDocument(r1, r2, r3, r4, new a());
    }

    public static <T> List<T> getListFromDocument(Document r3, String r4, String r5, String r6, NodeProcessor<T> r7) {
        ArrayList r0 = new ArrayList();
        if (r3 != null) goto L5;
        return r0;
    L5:
        NodeList r8 = r3.getElementsByTagName(r4);
        if (r8 != null) goto L8;
        return r0;
    L8:
        int r9 = 0;
        if (r6 != null) goto L11;
        List r10 = null;
    L13:
        if (r9 >= r8.getLength()) goto L22;
        Node r1 = r8.item(r9);
        if (r1 == null) goto L21;
        if (nodeMatchesAttributeFilter(r1, r5, r10) == false) goto L21;
        T r2 = r7.process(r1);
        if (r2 == null) goto L21;
        r0.add(r2);
    L21:
        r9 = r9 + 1;
        goto L13
    L22:
        return r0;
    L11:
        r10 = Arrays.asList(new String[]{r6});
        goto L13
    }

    public static List<Node> getMatchingChildNodes(Node r1, String r2) {
        return getMatchingChildNodes(r1, r2, null, null);
    }

    public static List<Node> getMatchingChildNodes(Node r4, String r5, String r6, List<String> r7) {
        if (r4 == null) goto L15;
        if (r5 == null) goto L21;
        ArrayList r0 = new ArrayList();
        NodeList r8 = r4.getChildNodes();
        int r1 = 0;
    L7:
        if (r1 >= r8.getLength()) goto L14;
        Node r2 = r8.item(r1);
        if (r2.getNodeName().equals(r5) == false) goto L13;
        if (nodeMatchesAttributeFilter(r2, r6, r7) == false) goto L13;
        r0.add(r2);
    L13:
        r1 = r1 + 1;
        goto L7
    L14:
        return r0;
    L21:
        return null;
    L15:
        return null;
    }

    public static String getNodeValue(Node r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        if (r1.getFirstChild() != null) goto L6;
        return null;
    L6:
        if (r1.getFirstChild().getNodeValue() != null) goto L8;
        return null;
    L8:
        return r1.getFirstChild().getNodeValue().trim();
    }

    public static List<Node> getNodesWithElementAndAttribute(Document r1, String r2, String r3, String r4) {
        return getListFromDocument(r1, r2, r3, r4, new c());
    }

    public static List<String> getStringDataAsList(Document r1, String r2) {
        return getStringDataAsList(r1, r2, null, null);
    }

    public static List<String> getStringDataAsList(Document r1, String r2, String r3, String r4) {
        return getListFromDocument(r1, r2, r3, r4, new b());
    }

    public static boolean nodeMatchesAttributeFilter(Node r1, String r2, List<String> r3) {
        if (r2 == null) goto L15;
        if (r3 == null) goto L15;
        NamedNodeMap r4 = r1.getAttributes();
        if (r4 == null) goto L13;
        Node r5 = r4.getNamedItem(r2);
        if (r5 != null) goto L11;
        return false;
    L11:
        if (r3.contains(r5.getNodeValue()) == false) goto L17;
        return true;
    L17:
        return false;
    L13:
        return false;
    L15:
        return true;
    }
}
