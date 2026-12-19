package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.PropertyNamingStrategy;
import com.tradplus.ads.common.serialization.annotation.JSONField;
import com.tradplus.ads.common.serialization.annotation.JSONType;
import com.tradplus.ads.common.serialization.util.FieldInfo;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class JavaBeanSerializer extends SerializeFilterable implements ObjectSerializer {
    protected SerializeBeanInfo beanInfo;
    protected final FieldSerializer[] getters;
    private volatile transient long[] hashArray;
    private volatile transient short[] hashArrayMapping;
    protected final FieldSerializer[] sortedGetters;

    public JavaBeanSerializer(SerializeBeanInfo r7) {
        this.beanInfo = r7;
        this.sortedGetters = new FieldSerializer[r7.sortedFields.length];
        int r1 = 0;
    L3:
        FieldSerializer[] r2 = this.sortedGetters;
        if (r1 >= r2.length) goto L6;
        r2[r1] = new FieldSerializer(r7.beanType, r7.sortedFields[r1]);
        r1 = r1 + 1;
        goto L3
    L6:
        FieldInfo[] r3 = r7.fields;
        if (r3 != r7.sortedFields) goto L9;
        this.getters = r2;
    L19:
        JSONType r8 = r7.jsonType;
        if (r8 == null) goto L26;
        Class<? extends SerializeFilter>[] r9 = r8.serialzeFilters();
        int r4 = r9.length;
        int r5 = 0;
    L22:
        if (r5 >= r4) goto L35;
        addFilter(r9[r5].getConstructor(new Class[0]).newInstance(new Object[0]));     // Catch: Exception -> L27
    L25:
        r5 = r5 + 1;
        goto L22
    L35:
        return;
    L26:
        return;
    L9:
        this.getters = new FieldSerializer[r3.length];
        int r6 = 0;
    L11:
        if (r6 >= this.getters.length) goto L16;
        FieldSerializer r10 = getFieldSerializer(r7.fields[r6].name);
        if (r10 == null) goto L14;
        this.getters[r6] = r10;
        r6 = r6 + 1;
        goto L11
    L14:
        boolean r11 = true;
    L17:
        if (r11 == false) goto L19;
        FieldSerializer[] r12 = this.sortedGetters;
        System.arraycopy(r12, 0, this.getters, 0, r12.length);
        goto L19
    L16:
        r11 = false;
        goto L17
    }

    public JavaBeanSerializer(Class<?> r2) {
        this(r2, null);
    }

    public JavaBeanSerializer(Class<?> r2, Map<String, String> r3) {
        this(TypeUtils.buildBeanInfo(r2, r3, null));
    }

    public JavaBeanSerializer(Class<?> r1, String... r2) {
        this(r1, createAliasMap(r2));
    }

    static Map<String, String> createAliasMap(String... r4) {
        HashMap r0 = new HashMap();
        int r1 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        String r3 = r4[r2];
        r0.put(r3, r3);
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    protected boolean applyLabel(JSONSerializer r3, String r4) {
        List<LabelFilter> r5 = r3.labelFilters;
        if (r5 == null) goto L10;
        Iterator<LabelFilter> r6 = r5.iterator();
    L6:
        if (r6.hasNext() == false) goto L10;
        if (r6.next().apply(r4) == true) goto L6;
        return false;
    L10:
        List<LabelFilter> r7 = this.labelFilters;
        if (r7 == null) goto L18;
        Iterator<LabelFilter> r8 = r7.iterator();
    L14:
        if (r8.hasNext() == false) goto L26;
        if (r8.next().apply(r4) == true) goto L14;
        return false;
    L26:
        return true;
    L18:
        return true;
    }

    protected BeanContext getBeanContext(int r2) {
        return this.sortedGetters[r2].fieldContext;
    }

    public Set<String> getFieldNames(Object r7) {
        HashSet r0 = new HashSet();
        FieldSerializer[] r1 = this.sortedGetters;
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L8;
        FieldSerializer r4 = r1[r3];
        if (r4.getPropertyValueDirect(r7) == null) goto L7;
        r0.add(r4.fieldInfo.name);
    L7:
        r3 = r3 + 1;
        goto L3
    L8:
        return r0;
    }

    public FieldSerializer getFieldSerializer(long r13) {
        if (this.hashArray != null) goto L17;
        PropertyNamingStrategy[] r0 = PropertyNamingStrategy.values();
        long[] r3 = new long[this.sortedGetters.length * r0.length];
        int r4 = 0;
        int r5 = 0;
    L5:
        FieldSerializer[] r6 = this.sortedGetters;
        if (r4 >= r6.length) goto L16;
        String r7 = r6[r4].fieldInfo.name;
        r3[r5] = TypeUtils.fnv1a_64(r7);
        r5 = r5 + 1;
        int r8 = 0;
    L9:
        if (r8 >= r0.length) goto L15;
        String r9 = r0[r8].translate(r7);
        if (r7.equals(r9) == true) goto L14;
        r3[r5] = TypeUtils.fnv1a_64(r9);
        r5 = r5 + 1;
    L14:
        r8 = r8 + 1;
        goto L9
    L15:
        r4 = r4 + 1;
        goto L5
    L16:
        Arrays.sort(r3, 0, r5);
        this.hashArray = new long[r5];
        System.arraycopy(r3, 0, this.hashArray, 0, r5);
    L18:
        int r14 = Arrays.binarySearch(this.hashArray, r13);
        if (r14 >= 0) goto L22;
        return null;
    L22:
        if (this.hashArrayMapping != null) goto L43;
        if (r0 != null) goto L25;
        r0 = PropertyNamingStrategy.values();
    L25:
        short[] r15 = new short[this.hashArray.length];
        Arrays.fill(r15, -1);
        int r10 = 0;
    L26:
        FieldSerializer[] r11 = this.sortedGetters;
        if (r10 >= r11.length) goto L42;
        String r12 = r11[r10].fieldInfo.name;
        int r16 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(r12));
        if (r16 < 0) goto L31;
        r15[r16] = (short) r10;
    L31:
        int r17 = 0;
    L33:
        if (r17 >= r0.length) goto L41;
        String r18 = r0[r17].translate(r12);
        if (r12.equals(r18) == true) goto L40;
        int r19 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(r18));
        if (r19 < 0) goto L40;
        r15[r19] = (short) r10;
    L40:
        r17 = r17 + 1;
        goto L33
    L41:
        r10 = r10 + 1;
        goto L26
    L42:
        this.hashArrayMapping = r15;
    L43:
        short r110 = this.hashArrayMapping[r14];
        if (r110 != (-1)) goto L46;
        return null;
    L46:
        return this.sortedGetters[r110];
    L17:
        r0 = null;
        goto L18
    }

    public FieldSerializer getFieldSerializer(String r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        int r1 = 0;
        int r2 = this.sortedGetters.length - 1;
    L6:
        if (r1 > r2) goto L14;
        int r3 = (r1 + r2) >>> 1;
        int r4 = this.sortedGetters[r3].fieldInfo.name.compareTo(r6);
        if (r4 < 0) goto L9;
        if (r4 <= 0) goto L13;
        r2 = r3 - 1;
        goto L6
    L13:
        return this.sortedGetters[r3];
    L9:
        r1 = r3 + 1;
        goto L6
    L14:
        return null;
    }

    protected Type getFieldType(int r2) {
        return this.sortedGetters[r2].fieldInfo.fieldType;
    }

    public Object getFieldValue(Object r4, String r5) {
        FieldSerializer r1 = getFieldSerializer(r5);
        if (r1 == null) goto L13;
        return r1.getPropertyValue(r4);
    L6:
        e = move-exception;
        throw new JSONException("getFieldValue error." + r5, e);
    L9:
        e = move-exception;
        throw new JSONException("getFieldValue error." + r5, e);
    L13:
        throw new JSONException("field not found. " + r5);
    }

    public Object getFieldValue(Object r2, String r3, long r4, boolean r6) {
        FieldSerializer r5 = getFieldSerializer(r4);
        if (r5 != null) goto L17;
        if (r6 == true) goto L8;
        return null;
    L8:
        throw new JSONException("field not found. " + r3);
    L17:
        return r5.getPropertyValue(r2);
    L11:
        e = move-exception;
        throw new JSONException("getFieldValue error." + r3, e);
    L14:
        e = move-exception;
        throw new JSONException("getFieldValue error." + r3, e);
    }

    public List<Object> getFieldValues(Object r6) {
        ArrayList r0 = new ArrayList(this.sortedGetters.length);
        FieldSerializer[] r1 = this.sortedGetters;
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L5;
        r0.add(r1[r3].getPropertyValue(r6));
        r3 = r3 + 1;
        goto L3
    L5:
        return r0;
    }

    public Map<String, Object> getFieldValuesMap(Object r8) {
        LinkedHashMap r0 = new LinkedHashMap(this.sortedGetters.length);
        FieldSerializer[] r1 = this.sortedGetters;
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L19;
        FieldSerializer r4 = r1[r3];
        boolean r5 = SerializerFeature.isEnabled(r4.features, SerializerFeature.SkipTransientField);
        FieldInfo r6 = r4.fieldInfo;
        if (r5 == false) goto L11;
        if (r6 == null) goto L11;
        if (r6.fieldTransient == false) goto L11;
    L18:
        r3 = r3 + 1;
    L11:
        if (r6.unwrapped == false) goto L16;
        Object r7 = JSON.toJSON(r4.getPropertyValue(r8));
        if ((r7 instanceof Map) == false) goto L15;
        r0.putAll((Map) r7);
        goto L18
    L15:
        String r9 = r4.fieldInfo.name;
    L17:
        r0.put(r9, r4.getPropertyValue(r8));
        goto L18
    L16:
        r9 = r6.name;
        goto L17
    L19:
        return r0;
    }

    public List<Object> getObjectFieldValues(Object r8) {
        ArrayList r0 = new ArrayList(this.sortedGetters.length);
        FieldSerializer[] r1 = this.sortedGetters;
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L12;
        FieldSerializer r4 = r1[r3];
        Class<?> r5 = r4.fieldInfo.fieldClass;
        if (r5.isPrimitive() == true) goto L11;
        if (r5.getName().startsWith("java.lang.") == true) goto L11;
        r0.add(r4.getPropertyValue(r8));
    L11:
        r3 = r3 + 1;
        goto L3
    L12:
        return r0;
    }

    public int getSize(Object r6) {
        FieldSerializer[] r0 = this.sortedGetters;
        int r1 = r0.length;
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r1) goto L8;
        if (r0[r2].getPropertyValueDirect(r6) == null) goto L7;
        r3 = r3 + 1;
    L7:
        r2 = r2 + 1;
        goto L3
    L8:
        return r3;
    }

    public Class<?> getType() {
        return this.beanInfo.beanType;
    }

    protected boolean isWriteAsArray(JSONSerializer r2) {
        return isWriteAsArray(r2, 0);
    }

    protected boolean isWriteAsArray(JSONSerializer r3, int r4) {
        int r0 = SerializerFeature.BeanToArray.mask;
        if ((this.beanInfo.features & r0) == 0) goto L5;
    L10:
        return true;
    L5:
        if (r3.out.beanToArray == true) goto L10;
        if ((r4 & r0) != 0) goto L10;
        return false;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r8, Object r9, Object r10, Type r11, int r12) {
        write(r8, r9, r10, r11, r12, false);
    }

    protected void write(JSONSerializer r34, Object r35, Object r36, Type r37, int r38, boolean r39) {
        Object r10 = r35;
        Type r12 = r37;
        SerializeWriter r15 = r34.out;
        if (r10 != null) goto L7;
        r15.writeNull();
        return;
    L7:
        if (writeReference(r34, r10, r38) == false) goto L10;
        return;
    L10:
        if (r15.sortField == false) goto L12;
        FieldSerializer[] r0 = this.sortedGetters;
    L13:
        FieldSerializer[] r7 = r0;
        SerialContext r6 = r34.context;
        if (this.beanInfo.beanType.isEnum() == true) goto L17;
        r34.setContext(r6, r35, r36, this.beanInfo.features, r38);
    L17:
        boolean r16 = isWriteAsArray(r34, r38);
        if (r16 == false) goto L20;
        char r1 = '[';
    L21:
        if (r16 == false) goto L23;
        char r8 = ']';
    L24:
        Throwable r17 = null;
        if (r39 == true) goto L28;
        r15.append(r1);     // Catch: Throwable -> L377 Exception -> L379
    L379:
        e = e;
        SerialContext r3 = r6;
        FieldSerializer r2 = null;
    L381:
        FieldSerializer r13 = r2;
    L423:
        String r4 = "write javaBean error, fastjson version 1.2.74, class " + r35.getClass().getName();     // Catch: Throwable -> L408
        SerialContext r5 = r3;
        if (r36 == null) goto L388;
        StringBuilder r9 = new StringBuilder();     // Catch: Throwable -> L386
        r9.append(r4);     // Catch: Throwable -> L386
        r9.append(", fieldName : ");     // Catch: Throwable -> L386
        r9.append(r36);     // Catch: Throwable -> L386
    L396:
        r4 = r9.toString();     // Catch: Throwable -> L386
    L398:
        if (e.getMessage() == null) goto L401;
        r4 = r4 + ", " + e.getMessage();     // Catch: Throwable -> L386
    L401:
        if ((e instanceof InvocationTargetException) == false) goto L403;
        r17 = e.getCause();     // Catch: Throwable -> L386
    L403:
        if (r17 == null) goto L407;
        e = r17;
    L407:
        throw new JSONException(r4, e);     // Catch: Throwable -> L386
    L388:
        if (r13 == null) goto L398;
        FieldInfo r11 = r13.fieldInfo;     // Catch: Throwable -> L386
        if (r11 == null) goto L398;
        if (r11.method == null) goto L395;
        r9 = new StringBuilder();     // Catch: Throwable -> L386
        r9.append(r4);     // Catch: Throwable -> L386
        r9.append(", method : ");     // Catch: Throwable -> L386
        String r14 = r11.method.getName();     // Catch: Throwable -> L386
    L394:
        r9.append(r14);     // Catch: Throwable -> L386
        goto L396
    L395:
        r9 = new StringBuilder();     // Catch: Throwable -> L386
        r9.append(r4);     // Catch: Throwable -> L386
        r9.append(", fieldName : ");     // Catch: Throwable -> L386
        r14 = r13.fieldInfo.name;     // Catch: Throwable -> L386
    L386:
        th = th;
    L410:
        r34.context = r5;
        throw th;
    L408:
        th = th;
        r5 = r3;
    L377:
        th = th;
        r5 = r6;
    L28:
        if (r7.length > 0) goto L30;
    L32:
        int r18 = this.beanInfo.features;     // Catch: Throwable -> L377 Exception -> L379
        SerializerFeature r19 = SerializerFeature.WriteClassName;     // Catch: Throwable -> L377 Exception -> L379
        int r20 = r19.mask;     // Catch: Throwable -> L377 Exception -> L379
        if ((r18 & r20) == 0) goto L35;
    L38:
        Class<?> r21 = r35.getClass();     // Catch: Throwable -> L377 Exception -> L379
        if (r21 != r12) goto L41;
    L43:
        Type r22 = r12;
    L44:
        if (r21 == r22) goto L46;
        writeClassName(r34, this.beanInfo.typeKey, r10);     // Catch: Throwable -> L377 Exception -> L379
        boolean r23 = true;
    L48:
        if (r23 == false) goto L50;
        char r24 = ',';
    L51:
        boolean r110 = r15.isEnabled(r19);     // Catch: Throwable -> L377 Exception -> L379
        if (writeBefore(r34, r10, r24) != ',') goto L54;
        boolean r25 = true;
    L55:
        boolean r111 = r15.isEnabled(SerializerFeature.SkipTransientField);     // Catch: Throwable -> L377 Exception -> L379
        boolean r26 = r15.isEnabled(SerializerFeature.IgnoreNonFieldGetter);     // Catch: Throwable -> L377 Exception -> L379
        boolean r27 = r25;
        r2 = null;
        int r28 = 0;
    L434:
        if (r28 >= r7.length) goto L357;
        r13 = r7[r28];     // Catch: Exception -> L355 Throwable -> L377
        SerialContext r29 = r6;
        FieldInfo r112 = r13.fieldInfo;     // Catch: Exception -> L353 Throwable -> L370
        Field r30 = r112.field;     // Catch: Exception -> L353 Throwable -> L370
        FieldSerializer[] r210 = r7;
        String r31 = r112.name;     // Catch: Exception -> L353 Throwable -> L370
        char r211 = r8;
        Class<?> r32 = r112.fieldClass;     // Catch: Exception -> L353 Throwable -> L370
        boolean r212 = SerializerFeature.isEnabled(r15.features, r112.serialzeFeatures, SerializerFeature.UseSingleQuotes);     // Catch: Exception -> L353 Throwable -> L370
        if (r15.quoteFieldNames == false) goto L65;
        if (r212 == true) goto L65;
        boolean r213 = true;
    L66:
        if (r111 == true) goto L429;
    L72:
        if (r26 == false) goto L76;
        if (r30 != null) goto L76;
    L74:
        int r214 = r28;
        FieldSerializer[] r33 = r210;
        char r310 = r211;
    L352:
        r28 = r214 + 1;
        r10 = r35;
        r12 = r37;
        r6 = r29;
        r8 = r310;
        r7 = r33;
    L76:
        if (applyName(r34, r10, r31) == true) goto L78;
    L81:
        if (r16 == false) goto L74;
        boolean r40 = true;
    L83:
        String r41 = this.beanInfo.typeKey;     // Catch: Exception -> L353 Throwable -> L370
        if (r41 != null) goto L86;
    L90:
        if (r40 == false) goto L412;
        FieldSerializer r215 = r2;
    L92:
        Object r42 = null;
    L425:
        if (apply(r34, r10, r31, r42) == true) goto L104;
        r214 = r28;
        r33 = r210;
        r310 = r211;
    L345:
        r2 = r215;
        goto L352
    L104:
        if (r32 == String.class) goto L421;
    L112:
        String r43 = processKey(r34, r10, r31, r42);     // Catch: Exception -> L346 Throwable -> L370
        r214 = r28;
        r310 = r211;
        r33 = r210;
        Object r44 = processValue(r34, r13.fieldContext, r35, r31, r42, r38);     // Catch: Exception -> L346 Throwable -> L370
        if (r44 != null) goto L197;
        int r45 = r112.serialzeFeatures;     // Catch: Exception -> L346 Throwable -> L370
        JSONField r46 = r112.getAnnotation();     // Catch: Exception -> L346 Throwable -> L370
        JSONType r47 = this.beanInfo.jsonType;     // Catch: Exception -> L346 Throwable -> L370
        if (r47 == null) goto L118;
        r45 = r45 | SerializerFeature.of(r47.serialzeFeatures());     // Catch: Exception -> L346 Throwable -> L370
    L118:
        if (r46 == null) goto L123;
        if ("".equals(r46.defaultValue()) == true) goto L123;
        r44 = r46.defaultValue();     // Catch: Exception -> L346 Throwable -> L370
    L123:
        if (r32 != Boolean.class) goto L139;
        int r48 = SerializerFeature.WriteNullBooleanAsFalse.mask;     // Catch: Exception -> L346 Throwable -> L370
        int r49 = SerializerFeature.WriteMapNullValue.mask;     // Catch: Exception -> L346 Throwable -> L370
        int r50 = r48 | r49;     // Catch: Exception -> L346 Throwable -> L370
        if (r16 == true) goto L132;
        if ((r45 & r50) != 0) goto L132;
        if ((r50 & r15.features) == 0) goto L345;
    L132:
        if ((r45 & r48) == 0) goto L135;
    L138:
        r44 = Boolean.FALSE;     // Catch: Exception -> L346 Throwable -> L370
        goto L197
    L135:
        if ((r48 & r15.features) == 0) goto L197;
        if ((r45 & r49) != 0) goto L197;
    L139:
        if (r32 != String.class) goto L156;
        int r51 = SerializerFeature.WriteNullStringAsEmpty.mask;     // Catch: Exception -> L346 Throwable -> L370
        int r52 = SerializerFeature.WriteMapNullValue.mask;     // Catch: Exception -> L346 Throwable -> L370
        int r53 = r51 | r52;     // Catch: Exception -> L346 Throwable -> L370
        if (r16 == true) goto L148;
        if ((r45 & r53) != 0) goto L148;
        if ((r53 & r15.features) == 0) goto L345;
    L148:
        if ((r45 & r51) == 0) goto L151;
    L154:
        r44 = "";
        goto L197
    L151:
        if ((r51 & r15.features) == 0) goto L197;
        if ((r45 & r52) != 0) goto L197;
    L156:
        if (Number.class.isAssignableFrom(r32) == false) goto L173;
        int r54 = SerializerFeature.WriteNullNumberAsZero.mask;     // Catch: Exception -> L346 Throwable -> L370
        int r55 = SerializerFeature.WriteMapNullValue.mask;     // Catch: Exception -> L346 Throwable -> L370
        int r56 = r54 | r55;     // Catch: Exception -> L346 Throwable -> L370
        if (r16 == true) goto L165;
        if ((r45 & r56) != 0) goto L165;
        if ((r56 & r15.features) == 0) goto L345;
    L165:
        if ((r45 & r54) == 0) goto L168;
    L171:
        r44 = 0;     // Catch: Exception -> L346 Throwable -> L370
        goto L197
    L168:
        if ((r54 & r15.features) == 0) goto L197;
        if ((r45 & r55) != 0) goto L197;
    L173:
        if (Collection.class.isAssignableFrom(r32) == false) goto L189;
        int r57 = SerializerFeature.WriteNullListAsEmpty.mask;     // Catch: Exception -> L346 Throwable -> L370
        int r58 = SerializerFeature.WriteMapNullValue.mask;     // Catch: Exception -> L346 Throwable -> L370
        int r59 = r57 | r58;     // Catch: Exception -> L346 Throwable -> L370
        if (r16 == true) goto L182;
        if ((r45 & r59) != 0) goto L182;
        if ((r59 & r15.features) == 0) goto L345;
    L182:
        if ((r45 & r57) == 0) goto L185;
    L188:
        r44 = Collections.emptyList();     // Catch: Exception -> L346 Throwable -> L370
        goto L197
    L185:
        if ((r57 & r15.features) == 0) goto L197;
        if ((r45 & r58) != 0) goto L197;
    L189:
        if (r16 == true) goto L197;
        if (r13.writeNull == true) goto L197;
        SerializerFeature r60 = SerializerFeature.WriteMapNullValue;     // Catch: Exception -> L346 Throwable -> L370
        if (r15.isEnabled(r60.mask) == true) goto L197;
        if ((r45 & r60.mask) == 0) goto L345;
    L197:
        if (r44 != null) goto L199;
    L253:
        if (r27 == false) goto L266;
        if (r112.unwrapped == true) goto L257;
    L261:
        r15.write(44);     // Catch: Exception -> L346 Throwable -> L370
        if (r15.isEnabled(SerializerFeature.PrettyFormat) == false) goto L266;
        r34.println();     // Catch: Exception -> L346 Throwable -> L370
        goto L266
    L257:
        if ((r44 instanceof Map) == false) goto L261;
        if (((Map) r44).size() != 0) goto L261;
    L266:
        if (r43 == r31) goto L271;
        if (r16 == true) goto L274;
        r15.writeFieldName(r43, true);     // Catch: Exception -> L346 Throwable -> L370
    L274:
        r34.write(r44);     // Catch: Exception -> L346 Throwable -> L370
    L325:
        if (r112.unwrapped == true) goto L327;
    L342:
        boolean r61 = false;
    L343:
        if (r61 == true) goto L345;
        r2 = r215;
        r27 = true;
        goto L352
    L327:
        if ((r44 instanceof Map) == false) goto L342;
        Map r62 = (Map) r44;     // Catch: Exception -> L346 Throwable -> L370
        if (r62.size() != 0) goto L332;
    L341:
        r61 = true;
        goto L343
    L332:
        if (r34.isEnabled(SerializerFeature.WriteMapNullValue) == true) goto L342;
        Iterator r63 = r62.values().iterator();     // Catch: Exception -> L346 Throwable -> L370
    L335:
        if (r63.hasNext() == false) goto L339;
        if (r63.next() == null) goto L335;
        boolean r64 = true;
    L340:
        if (r64 == true) goto L342;
    L339:
        r64 = false;
        goto L340
    L271:
        if (r42 == r44) goto L275;
        if (r16 == true) goto L274;
        r13.writePrefix(r34);     // Catch: Exception -> L346 Throwable -> L370
        goto L274
    L275:
        if (r16 == true) goto L292;
        boolean r65 = Map.class.isAssignableFrom(r32);     // Catch: Exception -> L346 Throwable -> L370
        if (r32.isPrimitive() == true) goto L281;
        if (r32.getName().startsWith("java.") == true) goto L281;
    L282:
        boolean r66 = true;
    L284:
        if (r110 == false) goto L286;
    L289:
        if (r213 == false) goto L291;
        char[] r67 = r112.name_chars;     // Catch: Exception -> L346 Throwable -> L370
        char r68 = 0;
        r15.write(r67, 0, r67.length);     // Catch: Exception -> L346 Throwable -> L370
    L293:
        if (r16 == true) goto L323;
        JSONField r69 = r112.getAnnotation();     // Catch: Exception -> L346 Throwable -> L370
        if (r32 != String.class) goto L317;
        if (r69 != null) goto L298;
    L299:
        if (r44 != null) goto L312;
        int r70 = r13.features;     // Catch: Exception -> L346 Throwable -> L370
        JSONType r71 = this.beanInfo.jsonType;     // Catch: Exception -> L346 Throwable -> L370
        if (r71 == null) goto L303;
        r70 = r70 | SerializerFeature.of(r71.serialzeFeatures());     // Catch: Exception -> L346 Throwable -> L370
    L303:
        int r72 = r15.features;     // Catch: Exception -> L346 Throwable -> L370
        int r73 = SerializerFeature.WriteNullStringAsEmpty.mask;     // Catch: Exception -> L346 Throwable -> L370
        if ((r72 & r73) == 0) goto L309;
        if ((SerializerFeature.WriteMapNullValue.mask & r70) != 0) goto L309;
    L310:
        r15.writeString("");     // Catch: Exception -> L346 Throwable -> L370
    L309:
        if ((r70 & r73) != 0) goto L310;
        r15.writeNull();     // Catch: Exception -> L346 Throwable -> L370
        goto L325
    L312:
        String r74 = (String) r44;     // Catch: Exception -> L346 Throwable -> L370
        if (r212 == false) goto L315;
        r15.writeStringWithSingleQuote(r74);     // Catch: Exception -> L346 Throwable -> L370
        goto L325
    L315:
        r15.writeStringWithDoubleQuote(r74, r68);     // Catch: Exception -> L346 Throwable -> L370
        goto L325
    L298:
        if (r69.serializeUsing() == Void.class) goto L299;
    L317:
        if (r112.unwrapped == false) goto L323;
        if ((r44 instanceof Map) == false) goto L323;
        if (((Map) r44).size() != 0) goto L323;
        r2 = r215;
        r27 = false;
    L323:
        r13.writeValue(r34, r44);     // Catch: Exception -> L346 Throwable -> L370
        goto L325
    L291:
        r68 = 0;
        r13.writePrefix(r34);     // Catch: Exception -> L346 Throwable -> L370
        goto L293
    L286:
        if (r112.unwrapped == false) goto L289;
        if (r65 == true) goto L292;
        if (r66 == true) goto L292;
    L281:
        if (r32 == Object.class) goto L282;
        r66 = false;
    L292:
        r68 = 0;
        goto L293
    L199:
        if (r15.notWriteDefaultValue == true) goto L204;
        int r75 = r112.serialzeFeatures;     // Catch: Exception -> L346 Throwable -> L370
        int r76 = SerializerFeature.NotWriteDefaultValue.mask;     // Catch: Exception -> L346 Throwable -> L370
        if ((r75 & r76) != 0) goto L204;
        if ((this.beanInfo.features & r76) == 0) goto L253;
    L204:
        Class<?> r77 = r112.fieldClass;     // Catch: Exception -> L346 Throwable -> L370
        if (r77 != Byte.TYPE) goto L212;
        if ((r44 instanceof Byte) == false) goto L212;
        if (((Byte) r44).byteValue() == 0) goto L345;
    L212:
        if (r77 != Short.TYPE) goto L219;
        if ((r44 instanceof Short) == false) goto L219;
        if (((Short) r44).shortValue() == 0) goto L345;
    L219:
        if (r77 != Integer.TYPE) goto L226;
        if ((r44 instanceof Integer) == false) goto L226;
        if (((Integer) r44).intValue() == 0) goto L345;
    L226:
        if (r77 != Long.TYPE) goto L233;
        if ((r44 instanceof Long) == false) goto L233;
        if (((Long) r44).longValue() == 0) goto L345;
    L233:
        if (r77 != Float.TYPE) goto L240;
        if ((r44 instanceof Float) == false) goto L240;
        if (((Float) r44).floatValue() == 0.0f) goto L345;
    L240:
        if (r77 != Double.TYPE) goto L247;
        if ((r44 instanceof Double) == false) goto L247;
        if (((Double) r44).doubleValue() == 0.0d) goto L345;
    L247:
        if (r77 != Boolean.TYPE) goto L253;
        if ((r44 instanceof Boolean) == false) goto L253;
        if (((Boolean) r44).booleanValue() == true) goto L253;
    L421:
    L110:
        e = e;
    L348:
        r3 = r29;
        r2 = r215;
        goto L381
    L106:
        if ("trim".equals(r112.format) == false) goto L112;
        if (r42 == null) goto L112;
        r42 = ((String) r42).trim();     // Catch: Exception -> L110 Throwable -> L370
    L346:
        e = e;
        goto L348
    L412:
        r42 = r13.getPropertyValueDirect(r10);     // Catch: Exception -> L70 InvocationTargetException -> L95 Throwable -> L370
        r215 = r2;
    L95:
        e = move-exception;
    L350:
        e = e;
        r3 = r29;
        goto L423
    L98:
        if (r15.isEnabled(SerializerFeature.IgnoreErrorGetter) == false) goto L349;
        r215 = r13;
        goto L92
    L349:
        throw e;     // Catch: Exception -> L350 Throwable -> L370
    L86:
        if (r31.equals(r41) == false) goto L90;
        if (r34.isWriteClassName(r12, r10) == false) goto L90;
    L78:
        if (applyLabel(r34, r112.label) == false) goto L81;
        r40 = false;
        goto L83
    L429:
        if (r112.fieldTransient == false) goto L72;
    L70:
        e = e;
    L373:
        r3 = r29;
    L65:
        r213 = false;
    L370:
        th = th;
        r5 = r29;
    L353:
        e = e;
    L355:
        e = e;
    L376:
        r3 = r6;
        goto L381
    L357:
        char r311 = r8;
        FieldSerializer[] r312 = r7;
        r29 = r6;
        if (r27 == false) goto L360;
        char r78 = ',';
    L427:
        writeAfter(r34, r35, r78);     // Catch: Throwable -> L370 Exception -> L372
        if (r312.length > 0) goto L364;
    L366:
        if (r39 == true) goto L368;
        r15.append(r311);     // Catch: Throwable -> L370 Exception -> L372
    L368:
        r34.context = r29;
        return;
    L364:
        if (r15.isEnabled(SerializerFeature.PrettyFormat) == false) goto L366;
        r34.decrementIdent();     // Catch: Throwable -> L370 Exception -> L372
        r34.println();     // Catch: Throwable -> L370 Exception -> L372
    L372:
        e = e;
        goto L373
    L360:
        r78 = 0;
        goto L427
    L374:
        e = e;
        goto L376
    L54:
        r25 = false;
        goto L55
    L50:
        r24 = 0;
    L46:
        r23 = false;
        goto L48
    L41:
        if ((r12 instanceof WildcardType) == false) goto L43;
        r22 = TypeUtils.getClass(r37);     // Catch: Throwable -> L377 Exception -> L379
        goto L44
    L35:
        if ((r38 & r20) != 0) goto L38;
        if (r34.isWriteClassName(r12, r10) == false) goto L46;
    L30:
        if (r15.isEnabled(SerializerFeature.PrettyFormat) == false) goto L32;
        r34.incrementIndent();     // Catch: Throwable -> L377 Exception -> L379
        r34.println();     // Catch: Throwable -> L377 Exception -> L379
        goto L32
    L23:
        r8 = '}';
        goto L24
    L20:
        r1 = '{';
        goto L21
    L12:
        r0 = this.getters;
        goto L13
    }

    protected char writeAfter(JSONSerializer r3, Object r4, char r5) {
        List<AfterFilter> r0 = r3.afterFilters;
        if (r0 == null) goto L8;
        Iterator<AfterFilter> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        r5 = r1.next().writeAfter(r3, r4, r5);
    L8:
        List<AfterFilter> r2 = this.afterFilters;
        if (r2 == null) goto L14;
        Iterator<AfterFilter> r6 = r2.iterator();
    L12:
        if (r6.hasNext() == false) goto L14;
        r5 = r6.next().writeAfter(r3, r4, r5);
    L14:
        return r5;
    }

    public void writeAsArray(JSONSerializer r1, Object r2, Object r3, Type r4, int r5) {
        write(r1, r2, r3, r4, r5);
    }

    public void writeAsArrayNonContext(JSONSerializer r1, Object r2, Object r3, Type r4, int r5) {
        write(r1, r2, r3, r4, r5);
    }

    protected char writeBefore(JSONSerializer r3, Object r4, char r5) {
        List<BeforeFilter> r0 = r3.beforeFilters;
        if (r0 == null) goto L8;
        Iterator<BeforeFilter> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        r5 = r1.next().writeBefore(r3, r4, r5);
    L8:
        List<BeforeFilter> r2 = this.beforeFilters;
        if (r2 == null) goto L14;
        Iterator<BeforeFilter> r6 = r2.iterator();
    L12:
        if (r6.hasNext() == false) goto L14;
        r5 = r6.next().writeBefore(r3, r4, r5);
    L14:
        return r5;
    }

    protected void writeClassName(JSONSerializer r3, String r4, Object r5) {
        if (r4 != null) goto L4;
        r4 = r3.config.typeKey;
    L4:
        r3.out.writeFieldName(r4, false);
        String r6 = this.beanInfo.typeName;
        if (r6 != null) goto L10;
        Class<?> r7 = r5.getClass();
        if (TypeUtils.isProxy(r7) == false) goto L9;
        r7 = r7.getSuperclass();
    L9:
        r6 = r7.getName();
    L10:
        r3.write(r6);
    }

    public void writeDirectNonContext(JSONSerializer r1, Object r2, Object r3, Type r4, int r5) {
        write(r1, r2, r3, r4, r5);
    }

    public void writeNoneASM(JSONSerializer r8, Object r9, Object r10, Type r11, int r12) {
        write(r8, r9, r10, r11, r12, false);
    }

    public boolean writeReference(JSONSerializer r4, Object r5, int r6) {
        SerialContext r0 = r4.context;
        int r1 = SerializerFeature.DisableCircularReferenceDetect.mask;
        if (r0 != null) goto L5;
    L15:
        return false;
    L5:
        if ((r0.features & r1) != 0) goto L15;
        if ((r6 & r1) != 0) goto L15;
        IdentityHashMap<Object, SerialContext> r7 = r4.references;
        if (r7 == null) goto L15;
        if (r7.containsKey(r5) == false) goto L15;
        r4.writeReference(r5);
        return true;
    }
}
