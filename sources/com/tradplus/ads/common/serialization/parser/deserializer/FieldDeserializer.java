package com.tradplus.ads.common.serialization.parser.deserializer;

import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.serializer.BeanContext;
import com.tradplus.ads.common.serialization.util.FieldInfo;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FieldDeserializer {
    protected BeanContext beanContext;
    protected final Class<?> clazz;
    public final FieldInfo fieldInfo;

    public FieldDeserializer(Class<?> r1, FieldInfo r2) {
        this.clazz = r1;
        this.fieldInfo = r2;
    }

    private static void degradeValueAssignment(Field r4, Method r5, Object r6, Object r7) {
        if (setFieldValue(r4, r6, r7) == false) goto L5;
        return;
    L5:
        r6.getClass().getDeclaredMethod("set" + r5.getName().substring(3), new Class[]{r5.getReturnType()}).invoke(r6, new Object[]{r7});
    }

    private static boolean setFieldValue(Field r1, Object r2, Object r3) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (Modifier.isFinal(r1.getModifiers()) == true) goto L9;
        r1.set(r2, r3);
        return true;
    L9:
        return false;
    }

    public int getFastMatchToken() {
        return 0;
    }

    public abstract void parseField(DefaultJSONParser r1, Object r2, Type r3, Map<String, Object> r4);

    public void setValue(Object r1, int r2) {
        setValue(r1, Integer.valueOf(r2));
    }

    public void setValue(Object r1, long r2) {
        setValue(r1, Long.valueOf(r2));
    }

    public void setValue(Object r6, Object r7) {
        if (r7 == null) goto L4;
    L6:
        FieldInfo r0 = this.fieldInfo;
        if (r0.fieldClass != String.class) goto L156;
        String r1 = r0.format;
        if (r1 == null) goto L156;
        if (r1.equals("trim") == false) goto L156;
        r7 = ((String) r7).trim();
    L156:
        FieldInfo r2 = this.fieldInfo;     // Catch: Exception -> L151
        Method r3 = r2.method;     // Catch: Exception -> L151
        if (r3 != null) goto L17;
        Field r4 = r2.field;     // Catch: Exception -> L151
        if (r2.getOnly == false) goto L148;
        Class<?> r5 = r2.fieldClass;     // Catch: Exception -> L151
        if (r5 != AtomicInteger.class) goto L113;
        AtomicInteger r8 = (AtomicInteger) r4.get(r6);     // Catch: Exception -> L151
        if (r8 == null) goto L174;
        AtomicInteger r9 = (AtomicInteger) r7;     // Catch: Exception -> L151
    L111:
        r8.set(r9.get());     // Catch: Exception -> L151
        return;
    L174:
        return;
    L113:
        if (r5 != AtomicLong.class) goto L119;
        AtomicLong r10 = (AtomicLong) r4.get(r6);     // Catch: Exception -> L151
        if (r10 == null) goto L176;
        AtomicLong r11 = (AtomicLong) r7;     // Catch: Exception -> L151
    L117:
        r10.set(r11.get());     // Catch: Exception -> L151
        return;
    L176:
        return;
    L119:
        if (r5 != AtomicBoolean.class) goto L125;
        AtomicBoolean r12 = (AtomicBoolean) r4.get(r6);     // Catch: Exception -> L151
        if (r12 == null) goto L178;
        AtomicBoolean r13 = (AtomicBoolean) r7;     // Catch: Exception -> L151
    L123:
        r12.set(r13.get());     // Catch: Exception -> L151
        return;
    L178:
        return;
    L125:
        if (Map.class.isAssignableFrom(r5) == false) goto L135;
        Map r14 = (Map) r4.get(r6);     // Catch: Exception -> L151
        if (r14 != null) goto L129;
        return;
    L129:
        if (r14 != Collections.emptyMap()) goto L131;
        return;
    L131:
        if (r14.getClass().getName().startsWith("java.util.Collections$Unmodifiable") == true) goto L166;
    L133:
        r14.putAll((Map) r7);     // Catch: Exception -> L151
        return;
    L166:
        return;
    L135:
        Collection r15 = (Collection) r4.get(r6);     // Catch: Exception -> L151
        if (r15 == null) goto L182;
        if (r7 != null) goto L139;
        return;
    L139:
        if (r15 != Collections.emptySet()) goto L141;
        return;
    L141:
        if (r15 != Collections.emptyList()) goto L143;
        return;
    L143:
        if (r15.getClass().getName().startsWith("java.util.Collections$Unmodifiable") == true) goto L168;
        r15.clear();     // Catch: Exception -> L151
    L146:
        r15.addAll((Collection) r7);     // Catch: Exception -> L151
        return;
    L168:
        return;
    L182:
        return;
    L148:
        if (r4 == null) goto L185;
        r4.set(r6, r7);     // Catch: Exception -> L151
        return;
    L185:
        return;
    L17:
        if (r2.getOnly == false) goto L103;
        Class<?> r16 = r2.fieldClass;     // Catch: Exception -> L151
        if (r16 != AtomicInteger.class) goto L27;
        r8 = (AtomicInteger) r3.invoke(r6, new Object[0]);     // Catch: Exception -> L151
        if (r8 == null) goto L24;
        r9 = (AtomicInteger) r7;     // Catch: Exception -> L151
        goto L111
    L24:
        FieldInfo r17 = this.fieldInfo;     // Catch: Exception -> L151
    L100:
        degradeValueAssignment(r17.field, r3, r6, r7);     // Catch: Exception -> L151
        return;
    L27:
        if (r16 != AtomicLong.class) goto L34;
        r10 = (AtomicLong) r3.invoke(r6, new Object[0]);     // Catch: Exception -> L151
        if (r10 == null) goto L32;
        r11 = (AtomicLong) r7;     // Catch: Exception -> L151
        goto L117
    L32:
        r17 = this.fieldInfo;     // Catch: Exception -> L151
        goto L100
    L34:
        if (r16 != AtomicBoolean.class) goto L41;
        r12 = (AtomicBoolean) r3.invoke(r6, new Object[0]);     // Catch: Exception -> L151
        if (r12 == null) goto L39;
        r13 = (AtomicBoolean) r7;     // Catch: Exception -> L151
        goto L123
    L39:
        r17 = this.fieldInfo;     // Catch: Exception -> L151
        goto L100
    L41:
        if (Map.class.isAssignableFrom(r3.getReturnType()) == false) goto L157;
        r14 = (Map) r3.invoke(r6, new Object[0]);     // Catch: InvocationTargetException -> L67 Exception -> L151
        if (r14 != null) goto L45;
        if (r7 == null) goto L169;
        r17 = this.fieldInfo;     // Catch: Exception -> L151
        goto L100
    L169:
        return;
    L45:
        if (r14 != Collections.emptyMap()) goto L48;
        return;
    L48:
        if (r14.isEmpty() == true) goto L50;
    L52:
        String r18 = r14.getClass().getName();     // Catch: Exception -> L151
        if (r18.equals("java.util.ImmutableCollections$Map1") == false) goto L55;
        return;
    L55:
        if (r18.equals("java.util.ImmutableCollections$MapN") == false) goto L57;
        return;
    L57:
        if (r18.startsWith("java.util.Collections$Unmodifiable") == false) goto L60;
        return;
    L60:
        if (r14.getClass().getName().equals("kotlin.collections.EmptyMap") == false) goto L133;
        degradeValueAssignment(this.fieldInfo.field, r3, r6, r7);     // Catch: Exception -> L151
        return;
    L50:
        if (((Map) r7).isEmpty() == false) goto L52;
        return;
    L67:
        degradeValueAssignment(this.fieldInfo.field, r3, r6, r7);     // Catch: Exception -> L151
        return;
    L157:
        r15 = (Collection) r3.invoke(r6, new Object[0]);     // Catch: InvocationTargetException -> L101 Exception -> L151
        if (r15 == null) goto L97;
        if (r7 == null) goto L97;
        String r19 = r15.getClass().getName();     // Catch: Exception -> L151
        if (r15 != Collections.emptySet()) goto L75;
        return;
    L75:
        if (r15 != Collections.emptyList()) goto L77;
        return;
    L77:
        if (r19 != "java.util.ImmutableCollections$ListN") goto L79;
        return;
    L79:
        if (r19 != "java.util.ImmutableCollections$List12") goto L81;
        return;
    L81:
        if (r19.startsWith("java.util.Collections$Unmodifiable") == false) goto L84;
        return;
    L84:
        if (r15.isEmpty() == true) goto L87;
        r15.clear();     // Catch: Exception -> L151
    L90:
        if (r19.equals("kotlin.collections.EmptyList") == false) goto L92;
    L95:
        degradeValueAssignment(this.fieldInfo.field, r3, r6, r7);     // Catch: Exception -> L151
        return;
    L92:
        if (r19.equals("kotlin.collections.EmptySet") == false) goto L146;
    L87:
        if (((Collection) r7).isEmpty() == false) goto L90;
        return;
    L97:
        if (r15 != null) goto L170;
        if (r7 == null) goto L171;
        r17 = this.fieldInfo;     // Catch: Exception -> L151
        goto L100
    L171:
        return;
    L170:
        return;
    L101:
        degradeValueAssignment(this.fieldInfo.field, r3, r6, r7);     // Catch: Exception -> L151
        return;
    L103:
        r3.invoke(r6, new Object[]{r7});     // Catch: Exception -> L151
        return;
    L151:
        e = move-exception;
        throw new JSONException("set property error, " + this.clazz.getName() + "#" + this.fieldInfo.name, e);
    L4:
        if (this.fieldInfo.fieldClass.isPrimitive() == false) goto L6;
    }

    public void setValue(Object r1, String r2) {
        setValue(r1, r2);
    }

    public void setValue(Object r1, boolean r2) {
        setValue(r1, Boolean.valueOf(r2));
    }

    public void setWrappedValue(String r1, Object r2) {
        throw new JSONException("TODO");
    }
}
