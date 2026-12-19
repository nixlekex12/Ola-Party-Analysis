package com.google.protobuf.nano;

import com.inmobi.commons.core.configs.AdConfig;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class i {
    private static final String INDENT = "  ";
    private static final int MAX_STRING_LEN = 200;

    private i() {
    }

    private static void appendQuotedBytes(byte[] r5, StringBuffer r6) {
        if (r5 != null) goto L5;
        r6.append("\"\"");
        return;
    L5:
        r6.append('\"');
        int r2 = 0;
    L7:
        if (r2 >= r5.length) goto L21;
        int r3 = r5[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r3 == 92) goto L18;
        if (r3 == 34) goto L18;
        if (r3 >= 32) goto L15;
    L17:
        r6.append(String.format("\\%03o", new Object[]{Integer.valueOf(r3)}));
    L20:
        r2 = r2 + 1;
        goto L7
    L15:
        if (r3 >= 127) goto L17;
    L19:
        r6.append((char) r3);
    L18:
        r6.append('\\');
        goto L19
    L21:
        r6.append('\"');
    }

    private static String deCamelCaseify(String r4) {
        StringBuffer r0 = new StringBuffer();
        int r1 = 0;
    L4:
        if (r1 >= r4.length()) goto L14;
        char r2 = r4.charAt(r1);
        if (r1 != 0) goto L10;
    L7:
        r2 = Character.toLowerCase(r2);
    L8:
        r0.append(r2);
        r1 = r1 + 1;
        goto L4
    L10:
        if (Character.isUpperCase(r2) == false) goto L8;
        r0.append('_');
        goto L7
    L14:
        return r0.toString();
    }

    private static String escapeString(String r6) {
        int r0 = r6.length();
        StringBuilder r1 = new StringBuilder(r0);
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L16;
        char r4 = r6.charAt(r3);
        if (r4 >= ' ') goto L7;
    L13:
        r1.append(String.format("\\u%04x", new Object[]{Integer.valueOf(r4)}));
    L14:
        r3 = r3 + 1;
        goto L3
    L7:
        if (r4 > '~') goto L13;
        if (r4 == '\"') goto L13;
        if (r4 == '\'') goto L13;
        r1.append(r4);
        goto L14
    L16:
        return r1.toString();
    }

    public static <T extends h> String print(T r4) {
        if (r4 != null) goto L6;
        return "";
    L6:
        StringBuffer r1 = new StringBuffer();
        print(null, r4, new StringBuffer(), r1);     // Catch: InvocationTargetException -> L10 IllegalAccessException -> L14
    L9:
        return r1.toString();
    L14:
        e = e;
        StringBuilder r2 = new StringBuilder();
    L12:
        r2.append("Error printing proto: ");
        r2.append(e.getMessage());
        return r2.toString();
    L10:
        e = e;
        r2 = new StringBuilder();
        goto L12
    }

    private static void print(String r12, Object r13, StringBuffer r14, StringBuffer r15) throws IllegalAccessException, InvocationTargetException {
        if (r13 != null) goto L5;
        return;
    L5:
        if ((r13 instanceof h) == false) goto L50;
        int r0 = r14.length();
        if (r12 == null) goto L9;
        r15.append(r14);
        r15.append(deCamelCaseify(r12));
        r15.append(" <\n");
        r14.append(INDENT);
    L9:
        Class<?> r2 = r13.getClass();
        Field[] r3 = r2.getFields();
        int r4 = r3.length;
        int r6 = 0;
    L10:
        if (r6 >= r4) goto L35;
        Field r7 = r3[r6];
        int r8 = r7.getModifiers();
        String r9 = r7.getName();
        if ("cachedSize".equals(r9) == true) goto L34;
        if ((r8 & 1) != 1) goto L34;
        if ((r8 & 8) == 8) goto L34;
        if (r9.startsWith("_") == true) goto L34;
        if (r9.endsWith("_") == true) goto L34;
        Class<?> r10 = r7.getType();
        Object r11 = r7.get(r13);
        if (r10.isArray() == true) goto L25;
    L33:
        print(r9, r11, r14, r15);
        goto L34
    L25:
        if (r10.getComponentType() == Byte.TYPE) goto L33;
        if (r11 != null) goto L29;
        int r16 = 0;
    L30:
        int r17 = 0;
    L31:
        if (r17 >= r16) goto L34;
        print(r9, Array.get(r11, r17), r14, r15);
        r17 = r17 + 1;
        goto L31
    L29:
        r16 = Array.getLength(r11);
    L34:
        r6 = r6 + 1;
        goto L10
    L35:
        Method[] r5 = r2.getMethods();
        int r18 = r5.length;
        int r19 = 0;
    L36:
        if (r19 >= r18) goto L47;
        String r20 = r5[r19].getName();
        if (r20.startsWith("set") == false) goto L46;
        String r21 = r20.substring(3);
        if (((Boolean) r2.getMethod("has" + r21, new Class[0]).invoke(r13, new Object[0])).booleanValue() == false) goto L46;
        print(r21, r2.getMethod("get" + r21, new Class[0]).invoke(r13, new Object[0]), r14, r15);
    L46:
        r19 = r19 + 1;
        goto L36
    L47:
        if (r12 == null) goto L80;
        r14.setLength(r0);
        r15.append(r14);
        r15.append(">\n");
        return;
    L80:
        return;
    L50:
        if ((r13 instanceof Map) == false) goto L55;
        String r110 = deCamelCaseify(r12);
        Iterator r111 = ((Map) r13).entrySet().iterator();
    L53:
        if (r111.hasNext() == false) goto L83;
        Map.Entry r1 = (Map.Entry) r111.next();
        r15.append(r14);
        r15.append(r110);
        r15.append(" <\n");
        int r22 = r14.length();
        r14.append(INDENT);
        print("key", r1.getKey(), r14, r15);
        print("value", r1.getValue(), r14, r15);
        r14.setLength(r22);
        r15.append(r14);
        r15.append(">\n");
        goto L53
    L83:
        return;
    L55:
        String r112 = deCamelCaseify(r12);
        r15.append(r14);
        r15.append(r112);
        r15.append(": ");
        if ((r13 instanceof String) == false) goto L59;
        String r113 = sanitizeString((String) r13);
        r15.append("\"");
        r15.append(r113);
        r15.append("\"");
    L62:
        r15.append("\n");
        return;
    L59:
        if ((r13 instanceof byte[]) == false) goto L61;
        appendQuotedBytes((byte[]) r13, r15);
        goto L62
    L61:
        r15.append(r13);
        goto L62
    }

    private static String sanitizeString(String r3) {
        if (r3.startsWith("http") == true) goto L8;
        if (r3.length() <= 200) goto L8;
        r3 = r3.substring(0, 200) + "[...]";
    L8:
        return escapeString(r3);
    }
}
