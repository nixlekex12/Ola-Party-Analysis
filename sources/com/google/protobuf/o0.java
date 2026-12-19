package com.google.protobuf;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
final class o0 {
    private static final String BUILDER_LIST_SUFFIX = "OrBuilderList";
    private static final String BYTES_SUFFIX = "Bytes";
    private static final char[] INDENT_BUFFER = null;
    private static final String LIST_SUFFIX = "List";
    private static final String MAP_SUFFIX = "Map";

    static {
        char[] r0 = new char[80];
        INDENT_BUFFER = r0;
        Arrays.fill(r0, ' ');
    }

    private o0() {
    }

    private static void indent(int r3, StringBuilder r4) {
    L2:
        if (r3 <= 0) goto L8;
        char[] r0 = INDENT_BUFFER;
        if (r3 <= r0.length) goto L6;
        int r1 = r0.length;
    L7:
        r4.append(r0, 0, r1);
        r3 = r3 - r1;
        goto L2
    L6:
        r1 = r3;
        goto L7
    }

    private static boolean isDefaultValue(Object r7) {
        if ((r7 instanceof Boolean) == false) goto L7;
        return !((Boolean) r7).booleanValue();
    L7:
        if ((r7 instanceof Integer) == false) goto L14;
        if (((Integer) r7).intValue() == 0) goto L50;
        return false;
    L50:
        return true;
    L14:
        if ((r7 instanceof Float) == false) goto L21;
        if (Float.floatToRawIntBits(((Float) r7).floatValue()) == 0) goto L51;
        return false;
    L51:
        return true;
    L21:
        if ((r7 instanceof Double) == false) goto L28;
        if (Double.doubleToRawLongBits(((Double) r7).doubleValue()) == 0) goto L52;
        return false;
    L52:
        return true;
    L28:
        if ((r7 instanceof String) == false) goto L33;
        Object r0 = "";
    L31:
        return r7.equals(r0);
    L33:
        if ((r7 instanceof ByteString) == false) goto L36;
        r0 = ByteString.EMPTY;
        goto L31
    L36:
        if ((r7 instanceof m0) == false) goto L43;
        if (r7 == ((m0) r7).getDefaultInstanceForType()) goto L53;
        return false;
    L53:
        return true;
    L43:
        if ((r7 instanceof Enum) == true) goto L45;
        return false;
    L45:
        if (((Enum) r7).ordinal() == 0) goto L54;
        return false;
    L54:
        return true;
    }

    private static String pascalCaseToSnakeCase(String r4) {
        if (r4.isEmpty() == false) goto L5;
        return r4;
    L5:
        StringBuilder r0 = new StringBuilder();
        r0.append(Character.toLowerCase(r4.charAt(0)));
        int r1 = 1;
    L7:
        if (r1 >= r4.length()) goto L13;
        char r2 = r4.charAt(r1);
        if (Character.isUpperCase(r2) == false) goto L11;
        r0.append("_");
    L11:
        r0.append(Character.toLowerCase(r2));
        r1 = r1 + 1;
        goto L7
    L13:
        return r0.toString();
    }

    static void printField(StringBuilder r4, int r5, String r6, Object r7) {
        if ((r7 instanceof List) == false) goto L10;
        Iterator r8 = ((List) r7).iterator();
    L6:
        if (r8.hasNext() == false) goto L8;
        printField(r4, r5, r6, r8.next());
        goto L6
    L8:
        return;
    L10:
        if ((r7 instanceof Map) == false) goto L16;
        Iterator r9 = ((Map) r7).entrySet().iterator();
    L13:
        if (r9.hasNext() == false) goto L15;
        printField(r4, r5, r6, (Map.Entry) r9.next());
        goto L13
    L15:
        return;
    L16:
        r4.append('\n');
        indent(r5, r4);
        r4.append(pascalCaseToSnakeCase(r6));
        if ((r7 instanceof String) == false) goto L21;
        r4.append(": \"");
        String r10 = h1.escapeText((String) r7);
    L19:
        r4.append(r10);
        r4.append('\"');
        return;
    L21:
        if ((r7 instanceof ByteString) == false) goto L24;
        r4.append(": \"");
        r10 = h1.escapeBytes((ByteString) r7);
        goto L19
    L24:
        if ((r7 instanceof GeneratedMessageLite) == false) goto L28;
        r4.append(" {");
        reflectivePrintWithIndent((GeneratedMessageLite) r7, r4, r5 + 2);
    L26:
        r4.append("\n");
        indent(r5, r4);
        r4.append("}");
        return;
    L28:
        if ((r7 instanceof Map.Entry) == false) goto L30;
        r4.append(" {");
        Map.Entry r11 = (Map.Entry) r7;
        int r12 = r5 + 2;
        printField(r4, r12, "key", r11.getKey());
        printField(r4, r12, "value", r11.getValue());
        goto L26
    L30:
        r4.append(": ");
        r4.append(r7);
    }

    private static void reflectivePrintWithIndent(m0 r16, StringBuilder r17, int r18) {
        HashSet r3 = new HashSet();
        HashMap r4 = new HashMap();
        TreeMap r5 = new TreeMap();
        Method[] r6 = r16.getClass().getDeclaredMethods();
        int r7 = r6.length;
        int r9 = 0;
    L3:
        int r13 = 3;
        if (r9 >= r7) goto L27;
        Method r14 = r6[r9];
        if (Modifier.isStatic(r14.getModifiers()) == true) goto L26;
        if (r14.getName().length() < 3) goto L26;
        if (r14.getName().startsWith("set") == false) goto L15;
        r3.add(r14.getName());
        goto L26
    L15:
        if (Modifier.isPublic(r14.getModifiers()) == false) goto L26;
        if (r14.getParameterTypes().length != 0) goto L26;
        if (r14.getName().startsWith("has") == false) goto L24;
        r4.put(r14.getName(), r14);
        goto L26
    L24:
        if (r14.getName().startsWith("get") == false) goto L26;
        r5.put(r14.getName(), r14);
    L26:
        r9 = r9 + 1;
        goto L3
    L27:
        Iterator r8 = r5.entrySet().iterator();
    L29:
        if (r8.hasNext() == false) goto L75;
        Map.Entry r10 = (Map.Entry) r8.next();
        String r11 = ((String) r10.getKey()).substring(r13);
        if (r11.endsWith(LIST_SUFFIX) == false) goto L43;
        if (r11.endsWith(BUILDER_LIST_SUFFIX) == true) goto L43;
        if (r11.equals(LIST_SUFFIX) == true) goto L43;
        Method r15 = (Method) r10.getValue();
        if (r15 == null) goto L43;
        if (r15.getReturnType().equals(List.class) == false) goto L43;
        String r12 = r11.substring(0, r11.length() - 4);
        Object r19 = GeneratedMessageLite.invokeOrDie(r15, r16, new Object[0]);
    L41:
        printField(r17, r18, r12, r19);
    L57:
        r13 = 3;
    L43:
        if (r11.endsWith(MAP_SUFFIX) == false) goto L56;
        if (r11.equals(MAP_SUFFIX) == true) goto L56;
        Method r110 = (Method) r10.getValue();
        if (r110 == null) goto L56;
        if (r110.getReturnType().equals(Map.class) == false) goto L56;
        if (r110.isAnnotationPresent(Deprecated.class) == true) goto L56;
        if (Modifier.isPublic(r110.getModifiers()) == false) goto L56;
        r12 = r11.substring(0, r11.length() - 3);
        r19 = GeneratedMessageLite.invokeOrDie(r110, r16, new Object[0]);
    L56:
        if (r3.contains("set" + r11) == false) goto L57;
        if (r11.endsWith(BYTES_SUFFIX) == true) goto L61;
    L63:
        Method r20 = (Method) r10.getValue();
        Method r111 = (Method) r4.get("has" + r11);
        if (r20 == null) goto L57;
        Object r21 = GeneratedMessageLite.invokeOrDie(r20, r16, new Object[0]);
        if (r111 == null) goto L68;
        boolean r112 = ((Boolean) GeneratedMessageLite.invokeOrDie(r111, r16, new Object[0])).booleanValue();
    L72:
        if (r112 == false) goto L57;
        printField(r17, r18, r11, r21);
        goto L57
    L68:
        if (isDefaultValue(r21) == true) goto L70;
        r112 = true;
        goto L72
    L70:
        r112 = false;
        goto L72
    L61:
        if (r5.containsKey("get" + r11.substring(0, r11.length() - 5)) == false) goto L63;
    L75:
        if ((r16 instanceof GeneratedMessageLite.d) == false) goto L80;
        Iterator<Map.Entry<T, Object>> r22 = ((GeneratedMessageLite.d) r16).extensions.iterator();
    L78:
        if (r22.hasNext() == false) goto L80;
        Map.Entry r23 = (Map.Entry) r22.next();
        printField(r17, r18, "[" + ((GeneratedMessageLite.f) r23.getKey()).getNumber() + "]", r23.getValue());
    L80:
        j1 r0 = ((GeneratedMessageLite) r16).unknownFields;
        if (r0 == null) goto L101;
        r0.printWithIndent(r17, r18);
        return;
    }

    static String toString(m0 r2, String r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("# ");
        r0.append(r3);
        reflectivePrintWithIndent(r2, r0, 0);
        return r0.toString();
    }
}
