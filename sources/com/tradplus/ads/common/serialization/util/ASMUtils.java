package com.tradplus.ads.common.serialization.util;

import com.tradplus.ads.common.serialization.annotation.JSONField;
import com.tradplus.ads.common.serialization.asm.ClassReader;
import com.tradplus.ads.common.serialization.asm.TypeCollector;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public class ASMUtils {
    public static final boolean IS_ANDROID = false;
    public static final String JAVA_VM_NAME = null;

    static {
        String r0 = System.getProperty("java.vm.name");
        JAVA_VM_NAME = r0;
        IS_ANDROID = isAndroid(r0);
    }

    public ASMUtils() {
    }

    public static boolean checkName(String r4) {
        int r1 = 0;
    L4:
        if (r1 >= r4.length()) goto L14;
        char r2 = r4.charAt(r1);
        if (r2 < 1) goto L13;
        if (r2 > 127) goto L13;
        if (r2 == '.') goto L13;
        r1 = r1 + 1;
    L13:
        return false;
    L14:
        return true;
    }

    public static String desc(Class<?> r2) {
        if (r2.isPrimitive() == false) goto L7;
        return getPrimitiveLetter(r2);
    L7:
        if (r2.isArray() == false) goto L11;
        StringBuilder r0 = new StringBuilder();
        r0.append("[");
        String r3 = desc(r2.getComponentType());
    L9:
        r0.append(r3);
        return r0.toString();
    L11:
        r0 = new StringBuilder();
        r0.append("L");
        r0.append(type(r2));
        r3 = ";";
        goto L9
    }

    public static String desc(Method r4) {
        Class<?>[] r0 = r4.getParameterTypes();
        StringBuilder r1 = new StringBuilder((r0.length + 1) << 4);
        r1.append('(');
        int r2 = 0;
    L4:
        if (r2 >= r0.length) goto L6;
        r1.append(desc(r0[r2]));
        r2 = r2 + 1;
        goto L4
    L6:
        r1.append(')');
        r1.append(desc(r4.getReturnType()));
        return r1.toString();
    }

    public static Type getMethodType(Class<?> r1, String r2) {
        return r1.getMethod(r2, new Class[0]).getGenericReturnType();
    L5:
        return null;
    }

    public static String getPrimitiveLetter(Class<?> r3) {
        if (Integer.TYPE != r3) goto L7;
        return "I";
    L7:
        if (Void.TYPE != r3) goto L11;
        return "V";
    L11:
        if (Boolean.TYPE != r3) goto L15;
        return "Z";
    L15:
        if (Character.TYPE != r3) goto L19;
        return "C";
    L19:
        if (Byte.TYPE != r3) goto L23;
        return "B";
    L23:
        if (Short.TYPE != r3) goto L27;
        return "S";
    L27:
        if (Float.TYPE != r3) goto L31;
        return "F";
    L31:
        if (Long.TYPE != r3) goto L35;
        return "J";
    L35:
        if (Double.TYPE != r3) goto L39;
        return "D";
    L39:
        throw new IllegalStateException("Type: " + r3.getCanonicalName() + " is not a primitive type");
    }

    public static boolean isAndroid(String r2) {
        if (r2 != null) goto L5;
        return false;
    L5:
        String r3 = r2.toLowerCase();
        if (r3.contains("dalvik") == false) goto L8;
    L9:
        return true;
    L8:
        if (r3.contains("lemur") == true) goto L9;
        return false;
    }

    public static String[] lookupParameterNames(AccessibleObject r8) {
        if (IS_ANDROID == false) goto L7;
        return new String[0];
    L7:
        if ((r8 instanceof Method) == false) goto L9;
        Method r9 = (Method) r8;
        Class<?>[] r0 = r9.getParameterTypes();
        String r2 = r9.getName();
        Class<?> r3 = r9.getDeclaringClass();
        Annotation[][] r10 = TypeUtils.getParameterAnnotations(r9);
    L11:
        if (r0.length == 0) goto L13;
        ClassLoader r4 = r3.getClassLoader();
        if (r4 != null) goto L17;
        r4 = ClassLoader.getSystemClassLoader();
    L17:
        InputStream r5 = r4.getResourceAsStream(r3.getName().replace('.', '/') + ".class");
        if (r5 == null) goto L20;
        ClassReader r6 = new ClassReader(r5, false);     // Catch: Throwable -> L40 IOException -> L42
        TypeCollector r7 = new TypeCollector(r2, r0);     // Catch: Throwable -> L40 IOException -> L42
        r6.accept(r7);     // Catch: Throwable -> L40 IOException -> L42
        String[] r1 = r7.getParameterNamesForMethod();     // Catch: Throwable -> L40 IOException -> L42
        int r11 = 0;
    L23:
        if (r11 >= r1.length) goto L38;
        Annotation[] r12 = r10[r11];     // Catch: Throwable -> L40 IOException -> L42
        if (r12 == null) goto L37;
        int r13 = 0;
    L28:
        if (r13 >= r12.length) goto L37;
        Annotation r14 = r12[r13];     // Catch: Throwable -> L40 IOException -> L42
        if ((r14 instanceof JSONField) == false) goto L36;
        String r15 = ((JSONField) r14).name();     // Catch: Throwable -> L40 IOException -> L42
        if (r15 == null) goto L36;
        if (r15.length() <= 0) goto L36;
        r1[r11] = r15;     // Catch: Throwable -> L40 IOException -> L42
    L36:
        r13 = r13 + 1;
    L37:
        r11 = r11 + 1;
        goto L23
    L38:
        IOUtils.close(r5);
        return r1;
    L42:
        String[] r16 = new String[0];     // Catch: Throwable -> L40
        IOUtils.close(r5);
        return r16;
    L20:
        return new String[0];
    L40:
        th = move-exception;
        IOUtils.close(r5);
        throw th;
    L13:
        return new String[0];
    L9:
        Constructor r17 = (Constructor) r8;
        r0 = r17.getParameterTypes();
        r3 = r17.getDeclaringClass();
        r10 = TypeUtils.getParameterAnnotations(r17);
        r2 = "<init>";
        goto L11
    }

    public static String type(Class<?> r2) {
        if (r2.isArray() == false) goto L7;
        return "[" + desc(r2.getComponentType());
    L7:
        if (r2.isPrimitive() == true) goto L11;
        return r2.getName().replace('.', '/');
    L11:
        return getPrimitiveLetter(r2);
    }
}
