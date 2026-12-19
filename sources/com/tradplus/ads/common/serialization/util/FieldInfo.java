package com.tradplus.ads.common.serialization.util;

import com.tradplus.ads.common.serialization.annotation.JSONField;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class FieldInfo implements Comparable<FieldInfo> {
    public final String[] alternateNames;
    public final Class<?> declaringClass;
    public final Field field;
    public final boolean fieldAccess;
    private final JSONField fieldAnnotation;
    public final Class<?> fieldClass;
    public final boolean fieldTransient;
    public final Type fieldType;
    public final String format;
    public final boolean getOnly;
    public final boolean isEnum;
    public final boolean jsonDirect;
    public final String label;
    public final Method method;
    private final JSONField methodAnnotation;
    public final String name;
    public final long nameHashCode;
    public final char[] name_chars;
    private int ordinal;
    public final int parserFeatures;
    public final int serialzeFeatures;
    public final boolean unwrapped;

    public FieldInfo(String r2, Class<?> r3, Class<?> r4, Type r5, Field r6, int r7, int r8, int r9) {
        this.ordinal = 0;
        if (r7 >= 0) goto L5;
        r7 = 0;
    L5:
        this.name = r2;
        this.declaringClass = r3;
        this.fieldClass = r4;
        this.fieldType = r5;
        this.method = null;
        this.field = r6;
        this.ordinal = r7;
        this.serialzeFeatures = r8;
        this.parserFeatures = r9;
        this.isEnum = r4.isEnum();
        if (r6 == null) goto L8;
        int r10 = r6.getModifiers();
        this.fieldAccess = true;
        this.fieldTransient = Modifier.isTransient(r10);
    L9:
        this.name_chars = genFieldNameChars();
        if (r6 == null) goto L12;
        TypeUtils.setAccessible(r6);
    L12:
        this.label = "";
        if (r6 != null) goto L15;
        JSONField r11 = null;
    L16:
        this.fieldAnnotation = r11;
        this.methodAnnotation = null;
        this.getOnly = false;
        this.jsonDirect = false;
        this.unwrapped = false;
        this.format = null;
        this.alternateNames = new String[0];
        this.nameHashCode = nameHashCode64(r2, r11);
        return;
    L15:
        r11 = (JSONField) TypeUtils.getAnnotation(r6, JSONField.class);
        goto L16
    L8:
        this.fieldTransient = false;
        this.fieldAccess = false;
        goto L9
    }

    public FieldInfo(String r14, Method r15, Field r16, Class<?> r17, Type r18, int r19, int r20, int r21, JSONField r22, JSONField r23, String r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, null);
    }

    public FieldInfo(String r14, Method r15, Field r16, Class<?> r17, Type r18, int r19, int r20, int r21, JSONField r22, JSONField r23, String r24, Map<TypeVariable, Type> r25) {
        Type r4 = r18;
        String r5 = r24;
        boolean r8 = false;
        this.ordinal = 0;
        if (r16 == null) goto L8;
        String r9 = r16.getName();
        if (r9.equals(r14) == false) goto L8;
    L9:
        if (r19 >= 0) goto L11;
        int r10 = 0;
    L12:
        this.name = r9;
        this.method = r15;
        this.field = r16;
        this.ordinal = r10;
        this.serialzeFeatures = r20;
        this.parserFeatures = r21;
        this.fieldAnnotation = r22;
        this.methodAnnotation = r23;
        if (r16 == null) goto L27;
        int r11 = r16.getModifiers();
        if ((r11 & 1) != 0) goto L19;
        if (r15 == null) goto L19;
        boolean r12 = false;
    L20:
        this.fieldAccess = r12;
        if (Modifier.isTransient(r11) == false) goto L23;
    L26:
        boolean r13 = true;
    L28:
        this.fieldTransient = r13;
        if (r5 != null) goto L31;
    L33:
        r5 = "";
    L34:
        this.label = r5;
        JSONField r6 = getAnnotation();
        this.nameHashCode = nameHashCode64(r9, r6);
        String r26 = null;
        if (r6 == null) goto L41;
        String r110 = r6.format();
        if (r110.trim().length() == 0) goto L40;
        r26 = r110;
    L40:
        boolean r111 = r6.jsonDirect();
        this.unwrapped = r6.unwrapped();
        this.alternateNames = r6.alternateNames();
    L42:
        this.format = r26;
        this.name_chars = genFieldNameChars();
        if (r15 == null) goto L45;
        TypeUtils.setAccessible(r15);
    L45:
        if (r16 == null) goto L47;
        TypeUtils.setAccessible(r16);
    L47:
        if (r15 == null) goto L61;
        Class<?>[] r2 = r15.getParameterTypes();
        if (r2.length != 1) goto L53;
        Class<?> r3 = r2[0];
        Class<?> r7 = r3;
        Type r27 = r15.getGenericParameterTypes()[0];
    L51:
        boolean r28 = false;
        Class<?> r29 = r7;
        Type r30 = r27;
    L60:
        this.declaringClass = r15.getDeclaringClass();
        Class<?> r31 = r29;
        Type r32 = r30;
    L62:
        this.getOnly = r28;
        if (r111 == false) goto L66;
        if (r31 != String.class) goto L66;
        r8 = true;
    L66:
        this.jsonDirect = r8;
        if (r17 == null) goto L76;
        if (r31 != Object.class) goto L76;
        if ((r32 instanceof TypeVariable) == false) goto L76;
        Type r1 = getInheritGenericType(r17, r4, (TypeVariable) r32);
        if (r1 == null) goto L76;
        this.fieldClass = TypeUtils.getClass(r1);
        this.fieldType = r1;
        Class<?> r33 = r31;
    L74:
        this.isEnum = r33.isEnum();
        return;
    L76:
        boolean r34 = r32 instanceof Class;
        Class<?> r35 = r31;
        Type r36 = r32;
        if (r34 == false) goto L79;
    L91:
        this.fieldType = r36;
        this.fieldClass = r35;
        r33 = r35;
        goto L74
    L79:
        if (r4 != null) goto L82;
        r4 = r17;
    L82:
        Type r37 = getFieldType(r17, r4, r32, r25);
        Class<?> r38 = r31;
        if (r37 != r32) goto L85;
    L90:
        r36 = r37;
        r35 = r38;
        goto L91
    L85:
        if ((r37 instanceof ParameterizedType) == true) goto L89;
        r38 = r31;
        if ((r37 instanceof Class) == false) goto L90;
    L89:
        r38 = TypeUtils.getClass(r37);
        goto L90
    L53:
        if (r2.length != 2) goto L59;
        Class<?> r39 = r2[0];
        if (r39 != String.class) goto L59;
        if (r2[1] != Object.class) goto L59;
        r7 = r39;
        r27 = r39;
    L59:
        Class<?> r40 = r15.getReturnType();
        r28 = true;
        r29 = r40;
        r30 = r15.getGenericReturnType();
        goto L60
    L61:
        Class<?> r41 = r16.getType();
        Type r42 = r16.getGenericType();
        this.declaringClass = r16.getDeclaringClass();
        r28 = Modifier.isFinal(r16.getModifiers());
        r31 = r41;
        r32 = r42;
        goto L62
    L41:
        this.unwrapped = false;
        this.alternateNames = new String[0];
        r111 = false;
        goto L42
    L31:
        if (r24.length() <= 0) goto L33;
    L23:
        if (TypeUtils.isTransient(r15) == true) goto L26;
        r13 = false;
    L19:
        r12 = true;
        goto L20
    L27:
        this.fieldAccess = false;
        r13 = TypeUtils.isTransient(r15);
        goto L28
    L11:
        r10 = r19;
    L8:
        r9 = r14;
        goto L9
    }

    private static boolean getArgument(Type[] r6, Map<TypeVariable, Type> r7) {
        int r0 = 0;
        if (r7 != null) goto L5;
    L23:
        return false;
    L5:
        if (r7.size() == 0) goto L23;
        boolean r1 = false;
    L9:
        if (r0 >= r6.length) goto L22;
        Type r2 = r6[r0];
        if ((r2 instanceof ParameterizedType) == false) goto L17;
        ParameterizedType r3 = (ParameterizedType) r2;
        Type[] r4 = r3.getActualTypeArguments();
        if (getArgument(r4, r7) == false) goto L21;
        r6[r0] = new ParameterizedTypeImpl(r4, r3.getOwnerType(), r3.getRawType());
    L15:
        r1 = true;
    L21:
        r0 = r0 + 1;
        goto L9
    L17:
        if ((r2 instanceof TypeVariable) == false) goto L21;
        if (r7.containsKey(r2) == false) goto L21;
        r6[r0] = r7.get(r2);
        goto L15
    L22:
        return r1;
    }

    private static boolean getArgument(Type[] r7, TypeVariable[] r8, Type[] r9) {
        if (r9 != null) goto L5;
    L26:
        return false;
    L5:
        if (r8.length == 0) goto L26;
        int r1 = 0;
        boolean r2 = false;
    L9:
        if (r1 >= r7.length) goto L25;
        Type r3 = r7[r1];
        if ((r3 instanceof ParameterizedType) == false) goto L16;
        ParameterizedType r4 = (ParameterizedType) r3;
        Type[] r5 = r4.getActualTypeArguments();
        if (getArgument(r5, r8, r9) == false) goto L24;
        r7[r1] = new ParameterizedTypeImpl(r5, r4.getOwnerType(), r4.getRawType());
        r2 = true;
    L24:
        r1 = r1 + 1;
        goto L9
    L16:
        if ((r3 instanceof TypeVariable) == false) goto L24;
        int r6 = 0;
    L19:
        if (r6 >= r8.length) goto L24;
        if (r3.equals(r8[r6]) == false) goto L23;
        r7[r1] = r9[r6];
        r2 = true;
    L23:
        r6 = r6 + 1;
        goto L19
    L25:
        return r2;
    }

    public static Type getFieldType(Class<?> r1, Type r2, Type r3) {
        return getFieldType(r1, r2, r3, null);
    }

    public static Type getFieldType(Class<?> r6, Type r7, Type r8, Map<TypeVariable, Type> r9) {
        if (r6 == null) goto L41;
        if (r7 == null) goto L41;
        int r1 = 0;
        if ((r8 instanceof GenericArrayType) == false) goto L13;
        Type r0 = ((GenericArrayType) r8).getGenericComponentType();
        Type r10 = getFieldType(r6, r7, r0, r9);
        if (r0 != r10) goto L10;
        return r8;
    L10:
        return Array.newInstance(TypeUtils.getClass(r10), 0).getClass();
    L13:
        if (TypeUtils.isGenericParamType(r7) == true) goto L16;
        return r8;
    L16:
        if ((r8 instanceof TypeVariable) == false) goto L26;
        ParameterizedType r2 = (ParameterizedType) TypeUtils.getGenericParamType(r7);
        TypeVariable r3 = (TypeVariable) r8;
        TypeVariable<Class<?>>[] r4 = TypeUtils.getClass(r2).getTypeParameters();
    L19:
        if (r1 >= r4.length) goto L26;
        if (r4[r1].getName().equals(r3.getName()) == true) goto L23;
        r1 = r1 + 1;
        goto L19
    L23:
        return r2.getActualTypeArguments()[r1];
    L26:
        if ((r8 instanceof ParameterizedType) == false) goto L41;
        ParameterizedType r5 = (ParameterizedType) r8;
        Type[] r11 = r5.getActualTypeArguments();
        boolean r12 = getArgument(r11, r9);
        if (r12 == false) goto L30;
    L38:
        if (r12 == false) goto L41;
        return new ParameterizedTypeImpl(r11, r5.getOwnerType(), r5.getRawType());
    L30:
        if ((r7 instanceof ParameterizedType) == false) goto L34;
        ParameterizedType r13 = (ParameterizedType) r7;
    L32:
        TypeVariable<Class<?>>[] r14 = r6.getTypeParameters();
    L37:
        r12 = getArgument(r11, r14, r13.getActualTypeArguments());
        goto L38
    L34:
        if ((r6.getGenericSuperclass() instanceof ParameterizedType) == false) goto L36;
        r13 = (ParameterizedType) r6.getGenericSuperclass();
        r6 = r6.getSuperclass();
        goto L32
    L36:
        r14 = r7.getClass().getTypeParameters();
        r13 = r5;
    L41:
        return r8;
    }

    private static Type getInheritGenericType(Class<?> r4, Type r5, TypeVariable<?> r6) {
        if ((r6.getGenericDeclaration() instanceof Class) == false) goto L5;
        Class<?> r0 = (Class) r6.getGenericDeclaration();
    L6:
        if (r0 == r4) goto L8;
        Type[] r7 = null;
    L12:
        if (r4 == null) goto L20;
        if (r4 == Object.class) goto L20;
        if (r4 == r0) goto L20;
        Type r2 = r4.getGenericSuperclass();
        if ((r2 instanceof ParameterizedType) == false) goto L19;
        Type[] r3 = ((ParameterizedType) r2).getActualTypeArguments();
        getArgument(r3, r4.getTypeParameters(), r7);
        r7 = r3;
    L19:
        r4 = r4.getSuperclass();
    L20:
        Type[] r8 = r7;
    L21:
        if (r8 == null) goto L31;
        if (r0 == null) goto L40;
        TypeVariable<Class<?>>[] r9 = r0.getTypeParameters();
        int r1 = 0;
    L26:
        if (r1 >= r9.length) goto L41;
        if (r6.equals(r9[r1]) == true) goto L39;
        r1 = r1 + 1;
        goto L26
    L39:
        return r8[r1];
    L41:
        return null;
    L40:
        return null;
    L31:
        return null;
    L8:
        if ((r5 instanceof ParameterizedType) == false) goto L10;
        r8 = ((ParameterizedType) r5).getActualTypeArguments();
        goto L21
    L10:
        r8 = null;
        goto L21
    L5:
        r0 = null;
        goto L6
    }

    private long nameHashCode64(String r1, JSONField r2) {
        if (r2 == null) goto L8;
        if (r2.name().length() == 0) goto L8;
        return TypeUtils.fnv1a_64_lower(r1);
    L8:
        return TypeUtils.fnv1a_64_extract(r1);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(FieldInfo r7) {
        Method r0 = r7.method;
        if (r0 != null) goto L5;
    L13:
        int r1 = this.ordinal;
        int r2 = r7.ordinal;
        if (r1 >= r2) goto L16;
        return -1;
    L16:
        if (r1 <= r2) goto L18;
        return 1;
    L18:
        int r3 = this.name.compareTo(r7.name);
        if (r3 == 0) goto L21;
        return r3;
    L21:
        Class<?> r4 = getDeclaredClass();
        Class<?> r5 = r7.getDeclaredClass();
        if (r4 == null) goto L31;
        if (r5 == null) goto L31;
        if (r4 == r5) goto L31;
        if (r4.isAssignableFrom(r5) == false) goto L29;
        return -1;
    L29:
        if (r5.isAssignableFrom(r4) == false) goto L31;
        return 1;
    L31:
        Field r6 = this.field;
        boolean r8 = false;
        if (r6 != null) goto L34;
    L36:
        boolean r9 = false;
    L37:
        Field r10 = r7.field;
        if (r10 != null) goto L40;
    L42:
        if (r9 == false) goto L45;
        if (r8 == true) goto L45;
        return 1;
    L45:
        if (r8 == false) goto L49;
        if (r9 == true) goto L49;
        return -1;
    L49:
        if (r7.fieldClass.isPrimitive() == false) goto L54;
        if (this.fieldClass.isPrimitive() == true) goto L54;
        return 1;
    L54:
        if (this.fieldClass.isPrimitive() == false) goto L59;
        if (r7.fieldClass.isPrimitive() == true) goto L59;
        return -1;
    L59:
        if (r7.fieldClass.getName().startsWith("java.") == false) goto L64;
        if (this.fieldClass.getName().startsWith("java.") == true) goto L64;
        return 1;
    L64:
        if (this.fieldClass.getName().startsWith("java.") == false) goto L69;
        if (r7.fieldClass.getName().startsWith("java.") == true) goto L69;
        return -1;
    L69:
        return this.fieldClass.getName().compareTo(r7.fieldClass.getName());
    L40:
        if (r10.getType() != r7.fieldClass) goto L42;
        r8 = true;
        goto L42
    L34:
        if (r6.getType() != this.fieldClass) goto L36;
        r9 = true;
        goto L37
    L5:
        if (this.method == null) goto L13;
        if (r0.isBridge() == false) goto L13;
        if (this.method.isBridge() == true) goto L13;
        if (r7.method.getName().equals(this.method.getName()) == false) goto L13;
        return 1;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(FieldInfo r1) {
        return compareTo2(r1);
    }

    protected char[] genFieldNameChars() {
        int r0 = this.name.length();
        char[] r1 = new char[r0 + 3];
        String r2 = this.name;
        r2.getChars(0, r2.length(), r1, 1);
        r1[0] = '\"';
        r1[r0 + 1] = '\"';
        r1[r0 + 2] = ':';
        return r1;
    }

    public Object get(Object r3) {
        Method r0 = this.method;
        if (r0 == null) goto L6;
        return r0.invoke(r3, new Object[0]);
    L6:
        return this.field.get(r3);
    }

    public <T extends Annotation> T getAnnation(Class<T> r3) {
        if (r3 == JSONField.class) goto L5;
        T r0 = null;
        Method r1 = this.method;
        if (r1 == null) goto L9;
        r0 = (T) TypeUtils.getAnnotation(r1, r3);
    L9:
        if (r0 != null) goto L14;
        Field r2 = this.field;
        if (r2 != null) goto L13;
        return r0;
    L13:
        return (T) TypeUtils.getAnnotation(r2, r3);
    L14:
        return r0;
    L5:
        return getAnnotation();
    }

    public JSONField getAnnotation() {
        JSONField r0 = this.fieldAnnotation;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.methodAnnotation;
    }

    protected Class<?> getDeclaredClass() {
        Method r0 = this.method;
        if (r0 != null) goto L5;
        Field r1 = this.field;
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.getDeclaringClass();
    L5:
        return r0.getDeclaringClass();
    }

    public String getFormat() {
        return this.format;
    }

    public Member getMember() {
        Method r0 = this.method;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.field;
    }

    public void set(Object r4, Object r5) {
        Method r0 = this.method;
        if (r0 == null) goto L6;
        r0.invoke(r4, new Object[]{r5});
        return;
    L6:
        this.field.set(r4, r5);
    }

    public void setAccessible() {
        Method r0 = this.method;
        if (r0 == null) goto L6;
        TypeUtils.setAccessible(r0);
        return;
    L6:
        TypeUtils.setAccessible(this.field);
    }

    public String toString() {
        return this.name;
    }
}
