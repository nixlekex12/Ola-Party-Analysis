package org.apache.commons.lang3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class ClassUtils {
    public static final String a = null;
    public static final String b = null;
    private static final Map<Class<?>, Class<?>> c = null;
    private static final Map<Class<?>, Class<?>> d = null;
    private static final Map<String, String> e = null;
    private static final Map<String, String> f = null;

    public static final enum Interfaces extends Enum<Interfaces> {
        private static final /* synthetic */ Interfaces[] $VALUES = null;
        public static final Interfaces EXCLUDE = null;
        public static final Interfaces INCLUDE = null;

        static {
            Interfaces r0 = new Interfaces("INCLUDE", 0);
            INCLUDE = r0;
            Interfaces r1 = new Interfaces("EXCLUDE", 1);
            EXCLUDE = r1;
            $VALUES = new Interfaces[]{r0, r1};
        }

        private Interfaces(String r1, int r2) {
            super(r1, r2);
        }

        public static Interfaces valueOf(String r1) {
            return (Interfaces) Enum.valueOf(Interfaces.class, r1);
        }

        public static Interfaces[] values() {
            return (Interfaces[]) $VALUES.clone();
        }
    }

    static {
        a = String.valueOf('.');
        b = String.valueOf('$');
        HashMap r0 = new HashMap();
        c = r0;
        r0.put(Boolean.TYPE, Boolean.class);
        r0.put(Byte.TYPE, Byte.class);
        r0.put(Character.TYPE, Character.class);
        r0.put(Short.TYPE, Short.class);
        r0.put(Integer.TYPE, Integer.class);
        r0.put(Long.TYPE, Long.class);
        r0.put(Double.TYPE, Double.class);
        r0.put(Float.TYPE, Float.class);
        Class r1 = Void.TYPE;
        r0.put(r1, r1);
        d = new HashMap();
        Iterator r2 = r0.keySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Class<?> r3 = (Class) r2.next();
        Class<?> r4 = c.get(r3);
        if (r3.equals(r4) == true) goto L4;
        d.put(r4, r3);
        goto L4
    L8:
        HashMap r5 = new HashMap();
        r5.put("int", "I");
        r5.put("boolean", "Z");
        r5.put("float", "F");
        r5.put("long", "J");
        r5.put("short", "S");
        r5.put("byte", "B");
        r5.put("double", "D");
        r5.put("char", "C");
        r5.put("void", "V");
        HashMap r6 = new HashMap();
        Iterator r7 = r5.entrySet().iterator();
    L10:
        if (r7.hasNext() == false) goto L12;
        Map.Entry r8 = (Map.Entry) r7.next();
        r6.put(r8.getValue(), r8.getKey());
        goto L10
    L12:
        e = Collections.unmodifiableMap(r5);
        f = Collections.unmodifiableMap(r6);
    }

    public static List<Class<?>> a(Class<?> r1) {
        if (r1 != null) goto L5;
        return null;
    L5:
        LinkedHashSet r0 = new LinkedHashSet();
        b(r1, r0);
        return new ArrayList(r0);
    }

    private static void b(Class<?> r5, HashSet<Class<?>> r6) {
    L2:
        if (r5 == null) goto L10;
        Class<?>[] r0 = r5.getInterfaces();
        int r1 = r0.length;
        int r2 = 0;
    L4:
        if (r2 >= r1) goto L9;
        Class<?> r3 = r0[r2];
        if (r6.add(r3) == false) goto L8;
        b(r3, r6);
    L8:
        r2 = r2 + 1;
        goto L4
    L9:
        r5 = r5.getSuperclass();
        goto L2
    }

    public static String c(Class<?> r0) {
        if (r0 != null) goto L6;
        return "";
    L6:
        return d(r0.getName());
    }

    public static String d(String r7) {
        if (c.b(r7) == false) goto L6;
        return "";
    L6:
        StringBuilder r0 = new StringBuilder();
        int r2 = 0;
        if (r7.startsWith("[") == true) goto L9;
    L19:
        int r4 = r7.lastIndexOf(46);
        if (r4 == (-1)) goto L23;
        r2 = r4 + 1;
    L23:
        int r3 = r7.indexOf(36, r2);
        String r8 = r7.substring(r4 + 1);
        if (r3 == (-1)) goto L27;
        r8 = r8.replace('$', '.');
    L27:
        return r8 + r0;
    L9:
        if (r7.charAt(0) != '[') goto L12;
        r7 = r7.substring(1);
        r0.append("[]");
        goto L9
    L12:
        if (r7.charAt(0) == 'L') goto L14;
    L16:
        Map<String, String> r1 = f;
        if (r1.containsKey(r7) == false) goto L19;
        r7 = r1.get(r7);
        goto L19
    L14:
        if (r7.charAt(r7.length() - 1) != ';') goto L16;
        r7 = r7.substring(1, r7.length() - 1);
        goto L16
    }

    public static boolean e(Class<?> r1, Class<?> r2) {
        return f(r1, r2, d.e(JavaVersion.JAVA_1_5));
    }

    public static boolean f(Class<?> r5, Class<?> r6, boolean r7) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if (r5 == null) goto L8;
        if (r7 == false) goto L25;
        if (r5.isPrimitive() == false) goto L18;
        if (r6.isPrimitive() == true) goto L18;
        r5 = h(r5);
        if (r5 != null) goto L18;
        return false;
    L18:
        if (r6.isPrimitive() == false) goto L25;
        if (r5.isPrimitive() == true) goto L25;
        r5 = i(r5);
        if (r5 != null) goto L25;
        return false;
    L25:
        if (r5.equals(r6) == false) goto L28;
        return true;
    L28:
        if (r5.isPrimitive() == false) goto L99;
        if (r6.isPrimitive() == true) goto L32;
        return false;
    L32:
        Class r8 = Integer.TYPE;
        if (r8.equals(r5) == true) goto L35;
        Class r2 = Long.TYPE;
        if (r2.equals(r5) == false) goto L51;
        if (Float.TYPE.equals(r6) == false) goto L47;
    L48:
        return true;
    L47:
        if (Double.TYPE.equals(r6) == true) goto L48;
        return false;
    L51:
        if (Boolean.TYPE.equals(r5) == false) goto L54;
        return false;
    L54:
        if (Double.TYPE.equals(r5) == false) goto L56;
        return false;
    L56:
        Class r3 = Float.TYPE;
        if (r3.equals(r5) == false) goto L61;
        return Double.TYPE.equals(r6);
    L61:
        if (Character.TYPE.equals(r5) == false) goto L73;
        if (r8.equals(r6) == false) goto L65;
    L70:
        return true;
    L65:
        if (r2.equals(r6) == true) goto L70;
        if (r3.equals(r6) == true) goto L70;
        if (Double.TYPE.equals(r6) == true) goto L70;
        return false;
    L73:
        if (Short.TYPE.equals(r5) == false) goto L85;
        if (r8.equals(r6) == false) goto L77;
    L82:
        return true;
    L77:
        if (r2.equals(r6) == true) goto L82;
        if (r3.equals(r6) == true) goto L82;
        if (Double.TYPE.equals(r6) == true) goto L82;
        return false;
    L85:
        if (Byte.TYPE.equals(r5) == true) goto L87;
        return false;
    L87:
        if (Short.TYPE.equals(r6) == false) goto L89;
    L96:
        return true;
    L89:
        if (r8.equals(r6) == true) goto L96;
        if (r2.equals(r6) == true) goto L96;
        if (r3.equals(r6) == true) goto L96;
        if (Double.TYPE.equals(r6) == true) goto L96;
        return false;
    L35:
        if (Long.TYPE.equals(r6) == false) goto L37;
    L40:
        return true;
    L37:
        if (Float.TYPE.equals(r6) == true) goto L40;
        if (Double.TYPE.equals(r6) == true) goto L40;
        return false;
    L99:
        return r6.isAssignableFrom(r5);
    L8:
        return !r6.isPrimitive();
    }

    public static boolean g(Class<?> r1) {
        return d.containsKey(r1);
    }

    public static Class<?> h(Class<?> r1) {
        if (r1 != null) goto L4;
        return r1;
    L4:
        if (r1.isPrimitive() == true) goto L6;
        return r1;
    L6:
        return c.get(r1);
    }

    public static Class<?> i(Class<?> r1) {
        return d.get(r1);
    }
}
