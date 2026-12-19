package com.tradplus.ads.common.serialization.util;

import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.PropertyNamingStrategy;
import com.tradplus.ads.common.serialization.annotation.JSONCreator;
import com.tradplus.ads.common.serialization.annotation.JSONField;
import com.tradplus.ads.common.serialization.annotation.JSONPOJOBuilder;
import com.tradplus.ads.common.serialization.annotation.JSONType;
import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.serialization.serializer.SerializerFeature;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class JavaBeanInfo {
    public final Method buildMethod;
    public final Class<?> builderClass;
    public final Class<?> clazz;
    public final Constructor<?> creatorConstructor;
    public Type[] creatorConstructorParameterTypes;
    public String[] creatorConstructorParameters;
    public final Constructor<?> defaultConstructor;
    public final int defaultConstructorParameterSize;
    public final Method factoryMethod;
    public final FieldInfo[] fields;
    public final JSONType jsonType;

    /* JADX INFO: renamed from: kotlin, reason: collision with root package name */
    public boolean f856kotlin;
    public Constructor<?> kotlinDefaultConstructor;
    public String[] orders;
    public final int parserFeatures;
    public final FieldInfo[] sortedFields;
    public final String typeKey;
    public final String typeName;

    public JavaBeanInfo(Class<?> r8, Class<?> r9, Constructor<?> r10, Constructor<?> r11, Method r12, Method r13, JSONType r14, List<FieldInfo> r15) {
        this.clazz = r8;
        this.builderClass = r9;
        this.defaultConstructor = r10;
        this.creatorConstructor = r11;
        this.factoryMethod = r12;
        this.parserFeatures = TypeUtils.getParserFeatures(r8);
        this.buildMethod = r13;
        this.jsonType = r14;
        if (r14 == null) goto L16;
        String r16 = r14.typeName();
        String r0 = r14.typeKey();
        if (r0.length() > 0) goto L8;
        r0 = null;
    L8:
        this.typeKey = r0;
        if (r16.length() != 0) goto L12;
        r16 = r8.getName();
    L12:
        this.typeName = r16;
        String[] r17 = r14.orders();
        if (r17.length != 0) goto L15;
        r17 = null;
    L15:
        this.orders = r17;
    L17:
        int r18 = r15.size();
        FieldInfo[] r19 = new FieldInfo[r18];
        this.fields = r19;
        r15.toArray(r19);
        FieldInfo[] r1 = new FieldInfo[r18];
        boolean r2 = false;
        if (this.orders == null) goto L32;
        LinkedHashMap r3 = new LinkedHashMap(r15.size());
        int r110 = 0;
    L20:
        if (r110 >= r18) goto L22;
        FieldInfo r4 = r19[r110];
        r3.put(r4.name, r4);
        r110 = r110 + 1;
        goto L20
    L22:
        String[] r111 = this.orders;
        int r112 = r111.length;
        int r113 = 0;
        int r5 = 0;
    L23:
        if (r113 >= r112) goto L28;
        String r6 = r111[r113];
        FieldInfo r7 = (FieldInfo) r3.get(r6);
        if (r7 == null) goto L27;
        r1[r5] = r7;
        r3.remove(r6);
        r5 = r5 + 1;
    L27:
        r113 = r113 + 1;
        goto L23
    L28:
        Iterator r114 = r3.values().iterator();
    L30:
        if (r114.hasNext() == false) goto L34;
        r1[r5] = (FieldInfo) r114.next();
        r5 = r5 + 1;
    L34:
        if (Arrays.equals(this.fields, r1) == false) goto L36;
        r1 = this.fields;
    L36:
        this.sortedFields = r1;
        if (r10 == null) goto L40;
        int r115 = r10.getParameterTypes().length;
    L39:
        this.defaultConstructorParameterSize = r115;
    L43:
        if (r11 == null) goto L98;
        this.creatorConstructorParameterTypes = r11.getParameterTypes();
        boolean r116 = TypeUtils.isKotlin(r8);
        this.f856kotlin = r116;
        if (r116 == false) goto L69;
        this.creatorConstructorParameters = TypeUtils.getKoltinConstructorParameters(r8);
        this.kotlinDefaultConstructor = r8.getConstructor(new Class[0]);     // Catch: Throwable -> L49
    L51:
        Annotation[][] r20 = TypeUtils.getParameterAnnotations(r11);
        int r117 = 0;
    L53:
        if (r117 >= this.creatorConstructorParameters.length) goto L100;
        if (r117 >= r20.length) goto L101;
        Annotation[] r118 = r20[r117];
        int r119 = r118.length;
        int r120 = 0;
    L57:
        if (r120 >= r119) goto L62;
        Annotation r121 = r118[r120];
        if ((r121 instanceof JSONField) == true) goto L60;
        r120 = r120 + 1;
        goto L57
    L60:
        JSONField r122 = (JSONField) r121;
    L63:
        if (r122 == null) goto L67;
        String r123 = r122.name();
        if (r123.length() <= 0) goto L67;
        this.creatorConstructorParameters[r117] = r123;
    L67:
        r117 = r117 + 1;
        goto L53
    L62:
        r122 = null;
        goto L63
    L101:
        return;
    L100:
        return;
    L49:
        th = move-exception;
        th.printStackTrace();
        goto L51
    L69:
        if (this.creatorConstructorParameterTypes.length != this.fields.length) goto L79;
        int r21 = 0;
    L72:
        Type[] r22 = this.creatorConstructorParameterTypes;
        if (r21 >= r22.length) goto L78;
        if (r22[r21] != this.fields[r21].fieldClass) goto L79;
        r21 = r21 + 1;
        goto L72
    L78:
        r2 = true;
    L79:
        if (r2 == true) goto L99;
        this.creatorConstructorParameters = ASMUtils.lookupParameterNames(r11);
        return;
    L99:
        return;
    L98:
        return;
    L40:
        if (r12 == null) goto L42;
        r115 = r12.getParameterTypes().length;
        goto L39
    L42:
        this.defaultConstructorParameterSize = 0;
        goto L43
    L32:
        System.arraycopy(r19, 0, r1, 0, r18);
        Arrays.sort(r1);
        goto L34
    L16:
        this.typeName = r8.getName();
        this.typeKey = null;
        this.orders = null;
        goto L17
    }

    static boolean add(List<FieldInfo> r5, FieldInfo r6) {
        int r0 = r5.size() - 1;
    L3:
        if (r0 < 0) goto L22;
        FieldInfo r2 = r5.get(r0);
        if (r2.name.equals(r6.name) == false) goto L21;
        if (r2.getOnly == false) goto L12;
        if (r6.getOnly == false) goto L21;
    L12:
        if (r2.fieldClass.isAssignableFrom(r6.fieldClass) == false) goto L16;
        r5.set(r0, r6);
        return true;
    L16:
        if (r2.compareTo2(r6) >= 0) goto L19;
        r5.set(r0, r6);
        return true;
    L19:
        return false;
    L21:
        r0 = r0 - 1;
        goto L3
    L22:
        r5.add(r6);
        return true;
    }

    public static JavaBeanInfo build(Class<?> r6, Type r7, PropertyNamingStrategy r8) {
        return build(r6, r7, r8, false, TypeUtils.compatibleWithJavaBean, false);
    }

    public static JavaBeanInfo build(Class<?> r6, Type r7, PropertyNamingStrategy r8, boolean r9, boolean r10) {
        return build(r6, r7, r8, r9, r10, false);
    }

    public static JavaBeanInfo build(Class<?> r51, Type r52, PropertyNamingStrategy r53, boolean r54, boolean r55, boolean r56) {
        Class<?> r13 = r51;
        boolean r9 = r56;
        Class<String> r15 = String.class;
        Class<?> r12 = Object.class;
        JSONType r11 = (JSONType) TypeUtils.getAnnotation(r13, JSONType.class);
        if (r11 == null) goto L9;
        PropertyNamingStrategy r0 = r11.naming();
        if (r0 == null) goto L9;
        if (r0 == PropertyNamingStrategy.CamelCase) goto L9;
        PropertyNamingStrategy r10 = r0;
    L10:
        Class<?> r8 = getBuilderClass(r13, r11);
        Field[] r7 = r51.getDeclaredFields();
        Method[] r6 = r51.getMethods();
        Map<TypeVariable, Type> r16 = buildGenericInfo(r51);
        boolean r17 = TypeUtils.isKotlin(r51);
        Constructor<?>[] r1 = r51.getDeclaredConstructors();
        if (r17 == true) goto L13;
    L16:
        if (r8 != null) goto L18;
        Constructor<?> r2 = getDefaultConstructor(r13, r1);
    L19:
        Constructor<?> r19 = r2;
    L20:
        Method r20 = null;
        Method r21 = null;
        ArrayList r4 = new ArrayList();
        if (r54 == false) goto L30;
        Class<?> r3 = r13;
    L23:
        if (r3 == null) goto L25;
        computeFields(r13, r52, r10, r4, r3.getDeclaredFields());
        r3 = r3.getSuperclass();
        goto L23
    L25:
        if (r19 == null) goto L28;
        TypeUtils.setAccessible(r19);
    L28:
        return new JavaBeanInfo(r51, r8, r19, null, null, null, r11, r4);
    L30:
        if (r51.isInterface() == false) goto L32;
    L35:
        boolean r5 = true;
    L36:
        PropertyNamingStrategy r57 = r10;
        if (r19 != null) goto L39;
        if (r8 != null) goto L39;
    L40:
        Constructor<?> r22 = getCreatorConstructor(r1);
        if (r22 == null) goto L80;
        if (r5 == true) goto L80;
        TypeUtils.setAccessible(r22);
        Class<?>[] r14 = r22.getParameterTypes();
        if (r14.length <= 0) goto L78;
        Annotation[][] r18 = TypeUtils.getParameterAnnotations(r22);
        String[] r23 = null;
        int r24 = 0;
    L47:
        if (r24 >= r14.length) goto L78;
        if (r24 >= r18.length) goto L78;
        Annotation[] r25 = r18[r24];
        int r26 = r25.length;
        int r27 = 0;
    L51:
        if (r27 >= r26) goto L56;
        Annotation r110 = r25[r27];
        Annotation[][] r58 = r18;
        if ((r110 instanceof JSONField) == true) goto L54;
        r27 = r27 + 1;
        r18 = r58;
        goto L51
    L54:
        JSONField r111 = (JSONField) r110;
    L57:
        Class<?> r28 = r14[r24];
        Type r29 = r22.getGenericParameterTypes()[r24];
        if (r111 == null) goto L60;
        Field r30 = TypeUtils.getField(r13, r111.name(), r7);
        int r31 = r111.ordinal();
        int r210 = SerializerFeature.of(r111.serialzeFeatures());
        int r211 = Feature.of(r111.parseFeatures());
        String r112 = r111.name();
        int r113 = r31;
        String r32 = r112;
    L61:
        if (r32 != null) goto L63;
    L64:
        if (r23 != null) goto L66;
        r23 = ASMUtils.lookupParameterNames(r22);
    L66:
        r32 = r23[r24];
    L67:
        if (r30 != null) goto L76;
        if (r23 != null) goto L72;
        if (r17 == false) goto L71;
        r23 = TypeUtils.getKoltinConstructorParameters(r51);
        goto L72
    L71:
        r23 = ASMUtils.lookupParameterNames(r22);
    L72:
        Field r212 = r30;
        ArrayList r33 = r4;
        String[] r34 = r23;
        if (r34.length <= r24) goto L75;
        r23 = r34;
        r212 = TypeUtils.getField(r13, r34[r24], r7);
    L77:
        ArrayList r114 = r33;
        Class<?> r213 = r12;
        Method[] r115 = r6;
        int r35 = r113;
        Field[] r116 = r7;
        int r36 = r210;
        add(r114, new FieldInfo(r32, r51, r28, r29, r212, r35, r36, r211));
        r24 = r24 + 1;
        r14 = r14;
        r7 = r116;
        r6 = r115;
        r4 = r114;
        r12 = r213;
        r8 = r8;
        r18 = r58;
        goto L47
    L75:
        r23 = r34;
        goto L77
    L76:
        r212 = r30;
        r33 = r4;
        goto L77
    L63:
        if (r32.length() != 0) goto L67;
    L60:
        r30 = null;
        r32 = null;
        r113 = 0;
        r210 = 0;
        r211 = 0;
        goto L61
    L56:
        r58 = r18;
        r111 = null;
    L78:
        ArrayList r117 = r4;
        Field[] r118 = r7;
        Class<?> r214 = r8;
        Class<?> r215 = r12;
        Method[] r119 = r6;
    L79:
        Class<?> r216 = r215;
    L214:
        if (r19 == null) goto L216;
        TypeUtils.setAccessible(r19);
    L216:
        String r37 = "set";
        Class<?> r38 = r214;
        if (r38 == null) goto L290;
        JSONPOJOBuilder r39 = (JSONPOJOBuilder) TypeUtils.getAnnotation(r38, JSONPOJOBuilder.class);
        if (r39 == null) goto L221;
        String r40 = r39.withPrefix();
    L222:
        if (r40 != null) goto L224;
        r40 = "with";
    L224:
        String r41 = r40;
        Method[] r42 = r38.getMethods();
        int r43 = r42.length;
        int r44 = 0;
    L225:
        if (r44 >= r43) goto L270;
        Method r45 = r42[r44];
        if (Modifier.isStatic(r45.getModifiers()) == false) goto L230;
    L228:
        r57 = r57;
        r44 = r44;
        r43 = r43;
        r42 = r42;
        String r217 = r41;
        r38 = r38;
        String r46 = r37;
        r118 = r118;
        r11 = r11;
        r119 = r119;
        Class<?> r50 = r216;
        r15 = r15;
        Class<?> r120 = r50;
    L269:
        r44 = r44 + 1;
        r119 = r119;
        r41 = r217;
        r11 = r11;
        r43 = r43;
        r42 = r42;
        r38 = r38;
        r118 = r118;
        r57 = r57;
        r37 = r46;
        r13 = r51;
        Class<String> r59 = r15;
        r216 = r120;
        r15 = r59;
        goto L225
    L230:
        if (r45.getReturnType().equals(r38) == false) goto L228;
        JSONField r47 = (JSONField) TypeUtils.getAnnotation(r45, JSONField.class);
        if (r47 != null) goto L235;
        r47 = TypeUtils.getSuperMethodAnnotation(r13, r45);
    L235:
        JSONField r218 = r47;
        if (r218 != null) goto L238;
        r120 = r216;
        int r48 = 0;
        int r49 = 0;
        int r60 = 0;
    L245:
        String r61 = r45.getName();
        String r121 = r37;
        if (r61.startsWith(r121) == false) goto L252;
        if (r61.length() <= 3) goto L252;
        StringBuilder r62 = new StringBuilder(r61.substring(3));
    L254:
        String r122 = r41;
    L263:
        char r63 = r62.charAt(0);
        if (r122.length() != 0) goto L266;
    L268:
        r62.setCharAt(0, Character.toLowerCase(r63));
        r217 = r122;
        r46 = r121;
        add(r117, new FieldInfo(r62.toString(), r45, null, r51, r52, r48, r49, r60, r218, null, null, r16));
        goto L269
    L266:
        if (Character.isUpperCase(r63) == true) goto L268;
    L258:
        r217 = r122;
        r46 = r121;
    L252:
        if (r41.length() != 0) goto L256;
        r62 = new StringBuilder(r61);
        goto L254
    L256:
        r122 = r41;
        if (r61.startsWith(r122) == false) goto L258;
        if (r61.length() <= r122.length()) goto L258;
        r62 = new StringBuilder(r61.substring(r122.length()));
        goto L263
    L238:
        if (r218.deserialize() == false) goto L228;
        int r219 = r218.ordinal();
        int r220 = SerializerFeature.of(r218.serialzeFeatures());
        int r221 = Feature.of(r218.parseFeatures());
        if (r218.name().length() == 0) goto L243;
        r44 = r44;
        r43 = r43;
        r42 = r42;
        r38 = r38;
        r57 = r57;
        r118 = r118;
        r11 = r11;
        r119 = r119;
        Class<?> r510 = r216;
        r15 = r15;
        r120 = r510;
        add(r117, new FieldInfo(r218.name(), r45, null, r51, r52, r219, r220, r221, r218, null, null, r16));
        r217 = r41;
        r46 = r37;
        goto L269
    L243:
        r120 = r216;
        r48 = r219;
        r49 = r220;
        r60 = r221;
        goto L245
    L270:
        PropertyNamingStrategy r410 = r57;
        String r411 = r37;
        Field[] r310 = r118;
        JSONType r222 = r11;
        Method[] r123 = r119;
        Class<?> r511 = r216;
        Class<String> r223 = r15;
        Class<?> r124 = r511;
        Class<?> r125 = r38;
        JSONPOJOBuilder r64 = (JSONPOJOBuilder) TypeUtils.getAnnotation(r125, JSONPOJOBuilder.class);
        if (r64 == null) goto L273;
        String r65 = r64.buildMethod();
    L274:
        if (r65 != null) goto L276;
    L277:
        r65 = "build";
    L278:
        char r126 = 0;
        r20 = r125.getMethod(r65, new Class[0]);     // Catch: Throwable -> L281
    L282:
        if (r20 == null) goto L495;
    L286:
        if (r20 == null) goto L289;
        TypeUtils.setAccessible(r20);
    L291:
        int r127 = r123.length;
        int r66 = 0;
    L292:
        String r67 = "get";
        if (r66 >= r127) goto L425;
        Method r68 = r123[r66];
        int r69 = 0;
        int r224 = 0;
        int r225 = 0;
        String r70 = r68.getName();
        if (Modifier.isStatic(r68.getModifiers()) == false) goto L297;
    L296:
        r66 = r66;
        r127 = r127;
        Method[] r128 = r123;
        r124 = r124;
        Class<String> r226 = r223;
        r310 = r310;
        r410 = r410;
        String r129 = r411;
        r125 = r125;
    L424:
        r66 = r66 + 1;
        r410 = r410;
        r125 = r125;
        r124 = r124;
        r223 = r226;
        r127 = r127;
        r123 = r128;
        r411 = r129;
        r310 = r310;
        r126 = 0;
        goto L292
    L297:
        Class<?> r71 = r68.getReturnType();
        if (r71.equals(Void.TYPE) == true) goto L303;
        if (r71.equals(r68.getDeclaringClass()) == false) goto L296;
    L303:
        if (r68.getDeclaringClass() == r124) goto L296;
        Class<?>[] r72 = r68.getParameterTypes();
        if (r72.length == 0) goto L296;
        if (r72.length > 2) goto L296;
        JSONField r227 = (JSONField) TypeUtils.getAnnotation(r68, JSONField.class);
        if (r227 != null) goto L313;
    L320:
        r226 = r223;
    L322:
        if (r72.length == 1) goto L326;
    L323:
        r128 = r123;
    L324:
        r124 = r124;
        r310 = r310;
        r410 = r410;
        r129 = r411;
        goto L424
    L326:
        Method[] r130 = r123;
        if (r227 != null) goto L329;
        JSONField r73 = TypeUtils.getSuperMethodAnnotation(r51, r68);
    L330:
        if (r73 == null) goto L332;
    L334:
        if (r73 != null) goto L336;
        int r131 = 1;
    L343:
        r129 = r411;
        if (r73 == null) goto L346;
    L350:
        if (r125 != 0) goto L348;
        char r74 = r70.charAt(3);
        if (r17 == false) goto L361;
        ArrayList r75 = new ArrayList();
        r128 = r130;
        int r76 = 0;
    L356:
        if (r76 >= r128.length) goto L363;
        if (r128[r76].getName().startsWith("get") == false) goto L360;
        r75.add(r128[r76].getName());
    L360:
        r76 = r76 + 1;
    L363:
        if (Character.isUpperCase(r74) == false) goto L365;
    L392:
        r310 = r310;
        if (r17 == false) goto L398;
        r70 = "g" + r70.substring(r131);
    L395:
        String r77 = TypeUtils.getPropertyNameByMethodName(r70);
    L396:
        Field r78 = null;
    L400:
        if (r78 != null) goto L403;
        r78 = TypeUtils.getField(r51, r77, r310);
    L403:
        if (r78 == null) goto L405;
    L407:
        if (r78 == null) goto L419;
        JSONField r228 = (JSONField) TypeUtils.getAnnotation(r78, JSONField.class);
        if (r228 != null) goto L411;
        int r79 = r224;
        int r80 = r225;
    L418:
        JSONField r132 = r228;
    L420:
        r410 = r410;
        if (r410 == null) goto L423;
        r77 = r410.translate(r77);
    L423:
        add(r117, new FieldInfo(r77, r68, r78, r51, r52, r69, r79, r80, r73, r132, null, r16));
        goto L424
    L411:
        if (r228.deserialize() == false) goto L391;
        r69 = r228.ordinal();
        r79 = SerializerFeature.of(r228.serialzeFeatures());
        int r229 = Feature.of(r228.parseFeatures());
        if (r228.name().length() == 0) goto L416;
        r310 = r310;
        r128 = r128;
        r129 = r129;
        add(r117, new FieldInfo(r228.name(), r68, r78, r51, r52, r69, r79, r229, r73, r228, null, r16));
        r410 = r410;
        goto L424
    L416:
        r80 = r229;
    L391:
        r310 = r310;
        r128 = r128;
        r129 = r129;
        r410 = r410;
        goto L424
    L419:
        r310 = r310;
        r128 = r128;
        r129 = r129;
        r132 = null;
        r79 = r224;
        r80 = r225;
        goto L420
    L405:
        if (r72[0] != Boolean.TYPE) goto L407;
        r78 = TypeUtils.getField(r51, "is" + Character.toUpperCase(r77.charAt(0)) + r77.substring(r131), r310);
        goto L407
    L398:
        if (TypeUtils.compatibleWithJavaBean == false) goto L395;
    L399:
        r77 = TypeUtils.decapitalize(r70.substring(3));
        goto L396
    L365:
        if (r74 > 512) goto L392;
        if (r74 != '_') goto L381;
        if (r17 == true) goto L371;
        r310 = r310;
        String r81 = r70.substring(4);
        Field r82 = TypeUtils.getField(r51, r81, r310);
        if (r82 != null) goto L379;
        r77 = r70.substring(3);
        r82 = TypeUtils.getField(r51, r77, r310);
        if (r82 == null) goto L379;
    L380:
        r78 = r82;
    L379:
        r77 = r81;
        goto L380
    L371:
        if (r75.contains("g" + r70.substring(r131)) == false) goto L373;
        r77 = r70.substring(3);
    L374:
        r310 = r310;
        r78 = TypeUtils.getField(r51, r77, r310);
        goto L400
    L373:
        r77 = "is" + r70.substring(3);
        goto L374
    L381:
        r310 = r310;
        if (r74 != 'f') goto L385;
        r77 = r70.substring(3);
        goto L396
    L385:
        if (r70.length() >= 5) goto L387;
    L389:
        r77 = r70.substring(3);
        r78 = TypeUtils.getField(r51, r77, r310);
        if (r78 != null) goto L400;
    L387:
        if (Character.isUpperCase(r70.charAt(4)) == false) goto L389;
    L361:
        r128 = r130;
        r75 = null;
    L348:
        r129 = r129;
    L349:
        r128 = r130;
        goto L424
    L346:
        if (r70.startsWith(r129) == false) goto L348;
    L336:
        if (r73.deserialize() == false) goto L333;
        r69 = r73.ordinal();
        int r133 = SerializerFeature.of(r73.serialzeFeatures());
        int r230 = Feature.of(r73.parseFeatures());
        if (r73.name().length() == 0) goto L341;
        r130 = r130;
        r124 = r124;
        add(r117, new FieldInfo(r73.name(), r68, null, r51, r52, r69, r133, r230, r73, null, null, r16));
        r129 = r411;
        goto L349
    L341:
        r131 = 1;
        r225 = r230;
        r224 = r133;
    L333:
        r128 = r130;
        goto L324
    L332:
        if (r70.length() >= 4) goto L334;
    L329:
        r73 = r227;
        goto L330
    L313:
        if (r72.length != 2) goto L320;
        Class<String> r83 = r223;
        if (r72[r126] == r83) goto L317;
    L319:
        r226 = r83;
        goto L322
    L317:
        if (r72[1] != r124) goto L319;
        r226 = r83;
        r66 = r66;
        r127 = r127;
        r125 = r125;
        add(r117, new FieldInfo("", r68, null, r51, r52, 0, 0, 0, r227, null, null, r16));
        goto L323
    L425:
        Class<?> r231 = r125;
        Field[] r412 = r310;
        PropertyNamingStrategy r134 = r410;
        computeFields(r51, r52, r134, r117, r51.getFields());
        Method[] r135 = r51.getMethods();
        int r136 = r135.length;
        int r84 = 0;
    L426:
        if (r84 >= r136) goto L481;
        Method r85 = r135[r84];
        String r86 = r85.getName();
        if (r86.length() >= 4) goto L432;
    L429:
        Field[] r413 = r412;
    L480:
        r84 = r84 + 1;
        r136 = r136;
        r67 = r67;
        r135 = r135;
        r412 = r413;
        goto L426
    L432:
        if (Modifier.isStatic(r85.getModifiers()) == true) goto L429;
        if (r231 != null) goto L429;
        if (r86.startsWith(r67) == false) goto L429;
        if (Character.isUpperCase(r86.charAt(3)) == false) goto L429;
        if (r85.getParameterTypes().length != 0) goto L429;
        if (Collection.class.isAssignableFrom(r85.getReturnType()) == false) goto L445;
    L452:
        JSONField r137 = (JSONField) TypeUtils.getAnnotation(r85, JSONField.class);
        if (r137 != null) goto L455;
    L457:
        if (r137 != null) goto L459;
    L461:
        String r87 = TypeUtils.getPropertyNameByMethodName(r86);
        Field[] r88 = r412;
        Field r89 = TypeUtils.getField(r51, r87, r88);
        if (r89 == null) goto L473;
        JSONField r90 = (JSONField) TypeUtils.getAnnotation(r89, JSONField.class);
        if (r90 == null) goto L469;
        if (r90.deserialize() == true) goto L469;
    L478:
        r413 = r88;
    L469:
        if (Collection.class.isAssignableFrom(r85.getReturnType()) == false) goto L471;
    L472:
        Field r91 = r89;
    L474:
        if (r134 == null) goto L476;
        r87 = r134.translate(r87);
    L476:
        String r92 = r87;
        if (getField(r117, r92) != null) goto L478;
        r413 = r88;
        r67 = r67;
        r84 = r84;
        r136 = r136;
        r135 = r135;
        add(r117, new FieldInfo(r92, r85, r91, r51, r52, 0, 0, 0, r137, null, null, r16));
        goto L480
    L471:
        if (Map.class.isAssignableFrom(r85.getReturnType()) == true) goto L472;
    L473:
        r91 = null;
        goto L474
    L459:
        if (r137.name().length() <= 0) goto L461;
        r87 = r137.name();
        r91 = null;
        r88 = r412;
        goto L474
    L455:
        if (r137.deserialize() == false) goto L457;
    L445:
        if (Map.class.isAssignableFrom(r85.getReturnType()) == true) goto L452;
        if (AtomicBoolean.class == r85.getReturnType()) goto L452;
        if (AtomicInteger.class == r85.getReturnType()) goto L452;
        if (AtomicLong.class != r85.getReturnType()) goto L429;
    L481:
        Field[] r414 = r412;
        if (r117.size() != 0) goto L492;
        if (TypeUtils.isXmlField(r51) == false) goto L486;
        boolean r415 = true;
    L487:
        if (r415 == false) goto L492;
        Class<?> r93 = r51;
    L489:
        if (r93 == null) goto L492;
        computeFields(r51, r52, r134, r117, r414);
        r93 = r93.getSuperclass();
        goto L489
    L486:
        r415 = r54;
    L492:
        return new JavaBeanInfo(r51, r231, r19, r22, r21, r20, r222, r117);
    L289:
        throw new JSONException("buildMethod not found.");
    L495:
        r20 = r125.getMethod("create", new Class[0]);     // Catch: Throwable -> L285
        goto L286
    L276:
        if (r65.length() != 0) goto L278;
    L273:
        r65 = null;
        goto L274
    L221:
        r40 = null;
        goto L222
    L290:
        r410 = r57;
        r411 = "set";
        r310 = r118;
        r222 = r11;
        r123 = r119;
        r126 = 0;
        r125 = r38;
        Class<?> r512 = r216;
        r223 = r15;
        r124 = r512;
    L80:
        r117 = r4;
        r118 = r7;
        r214 = r8;
        r215 = r12;
        r119 = r6;
        r21 = getFactoryMethod(r13, r119, r9);
        if (r21 == null) goto L115;
        TypeUtils.setAccessible(r21);
        Class<?>[] r94 = r21.getParameterTypes();
        if (r94.length <= 0) goto L79;
        Annotation[][] r138 = TypeUtils.getParameterAnnotations(r21);
        String[] r95 = null;
        int r139 = 0;
    L86:
        if (r139 >= r94.length) goto L114;
        Annotation[] r96 = r138[r139];
        int r97 = r96.length;
        int r98 = 0;
    L88:
        if (r98 >= r97) goto L93;
        Annotation r99 = r96[r98];
        if ((r99 instanceof JSONField) == true) goto L91;
        r98 = r98 + 1;
        goto L88
    L91:
        JSONField r100 = (JSONField) r99;
    L94:
        if (r100 != null) goto L101;
        if (r9 == false) goto L100;
        if (TypeUtils.isJacksonCreator(r21) == true) goto L101;
    L100:
        throw new JSONException("illegal json creator");
    L101:
        if (r100 == null) goto L103;
        String r101 = r100.name();
        int r102 = r100.ordinal();
        int r103 = r102;
        int r104 = SerializerFeature.of(r100.serialzeFeatures());
        int r140 = Feature.of(r100.parseFeatures());
    L104:
        if (r101 != null) goto L106;
    L109:
        if (r95 != null) goto L111;
        r95 = ASMUtils.lookupParameterNames(r21);
    L111:
        r101 = r95[r139];
    L108:
        String[] r141 = r95;
        add(r117, new FieldInfo(r101, r51, r94[r139], r21.getGenericParameterTypes()[r139], TypeUtils.getField(r13, r101, r118), r103, r104, r140));
        r139 = r139 + 1;
        r9 = r56;
        r95 = r141;
        r94 = r94;
        goto L86
    L106:
        if (r101.length() != 0) goto L108;
    L103:
        r101 = null;
        r103 = 0;
        r104 = 0;
        r140 = 0;
        goto L104
    L93:
        r100 = null;
        goto L94
    L114:
        return new JavaBeanInfo(r51, r214, null, null, r21, null, r11, r117);
    L115:
        if (r5 == true) goto L79;
        String r105 = r51.getName();
        if (r17 == true) goto L119;
    L123:
        int r106 = r1.length;
        String[] r107 = null;
        int r108 = 0;
    L124:
        if (r108 >= r106) goto L172;
        Constructor<?> r109 = r1[r108];
        Class<?>[] r142 = r109.getParameterTypes();
        if (r105.equals("org.springframework.security.web.authentication.WebAuthenticationDetails") == false) goto L137;
        if (r142.length == 2) goto L130;
    L134:
        Class<?> r143 = r215;
    L171:
        r108 = r108 + 1;
        r215 = r143;
        goto L124
    L130:
        if (r142[0] != r15) goto L134;
        if (r142[1] != r15) goto L134;
        r109.setAccessible(true);
        String[] r144 = ASMUtils.lookupParameterNames(r109);
        r22 = r109;
    L121:
        r143 = r215;
    L173:
        if (r144 == null) goto L175;
        Class<?>[] r145 = r22.getParameterTypes();
    L176:
        if (r144 == null) goto L212;
        if (r145.length != r144.length) goto L212;
        Annotation[][] r232 = TypeUtils.getParameterAnnotations(r22);
        int r146 = 0;
    L181:
        if (r146 >= r145.length) goto L205;
        Annotation[] r147 = r232[r146];
        String r148 = r144[r146];
        int r149 = r147.length;
        int r150 = 0;
    L183:
        if (r150 >= r149) goto L188;
        Annotation r151 = r147[r150];
        Annotation[] r513 = r147;
        if ((r151 instanceof JSONField) == true) goto L186;
        r150 = r150 + 1;
        r147 = r513;
        goto L183
    L186:
        JSONField r152 = (JSONField) r151;
    L189:
        Class<?> r153 = r145[r146];
        Type r233 = r22.getGenericParameterTypes()[r146];
        Field r154 = TypeUtils.getField(r13, r148, r118);
        if (r154 == null) goto L193;
        if (r152 != null) goto L193;
        r152 = (JSONField) TypeUtils.getAnnotation(r154, JSONField.class);
    L193:
        if (r152 == null) goto L195;
        String r155 = r152.name();
        if (r155.length() == 0) goto L203;
        r148 = r155;
    L203:
        int r156 = r152.ordinal();
        int r234 = SerializerFeature.of(r152.serialzeFeatures());
        int r311 = Feature.of(r152.parseFeatures());
        int r312 = r234;
        int r235 = r156;
    L204:
        add(r117, new FieldInfo(r148, r51, r153, r233, r154, r235, r312, r311));
        r146 = r146 + 1;
        r105 = r105;
        r143 = r143;
        r144 = r144;
        r145 = r145;
        goto L181
    L195:
        if ("org.springframework.security.core.userdetails.User".equals(r105) == true) goto L197;
    L199:
        r235 = 0;
        r312 = 0;
        r311 = 0;
        goto L204
    L197:
        if ("password".equals(r148) == false) goto L199;
        r311 = Feature.InitStringFieldAsEmpty.mask;
        r235 = 0;
        r312 = 0;
        goto L204
    L188:
        r152 = null;
        goto L189
    L205:
        r216 = r143;
        if (r17 == true) goto L214;
        if (r51.getName().equals("javax.servlet.http.Cookie") == true) goto L214;
        return new JavaBeanInfo(r51, r214, null, r22, null, null, r11, r117);
    L212:
        throw new JSONException("default constructor not found. " + r13);
    L175:
        r145 = null;
        goto L176
    L137:
        if (r105.equals("org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken") == true) goto L139;
        r143 = r215;
        if (r105.equals("org.springframework.security.core.authority.SimpleGrantedAuthority") == false) goto L155;
        if (r142.length != 1) goto L171;
        if (r142[0] != r15) goto L171;
        r144 = new String[]{"authority"};
        r22 = r109;
        goto L173
    L155:
        if ((r109.getModifiers() & 1) == 0) goto L157;
        boolean r157 = true;
    L158:
        if (r157 == false) goto L171;
        String[] r158 = ASMUtils.lookupParameterNames(r109);
        if (r158 == null) goto L171;
        if (r158.length == 0) goto L171;
        if (r22 == null) goto L170;
        if (r107 == null) goto L170;
        if (r158.length <= r107.length) goto L171;
    L170:
        r22 = r109;
        r107 = r158;
        goto L171
    L157:
        r157 = false;
        goto L158
    L139:
        if (r142.length != 3) goto L134;
        r143 = r215;
        if (r142[0] != r143) goto L171;
        if (r142[1] != r143) goto L171;
        if (r142[2] != Collection.class) goto L171;
        r109.setAccessible(true);
        r144 = new String[]{"principal", "credentials", "authorities"};
        r22 = r109;
        goto L173
    L172:
        r143 = r215;
        r144 = r107;
        goto L173
    L119:
        if (r1.length <= 0) goto L123;
        String[] r159 = TypeUtils.getKoltinConstructorParameters(r51);
        Constructor<?> r160 = TypeUtils.getKotlinConstructor(r1, r159);
        TypeUtils.setAccessible(r160);
        r22 = r160;
        r144 = r159;
    L39:
        if (r5 == true) goto L40;
        r117 = r4;
        r118 = r7;
        r214 = r8;
        r216 = r12;
        r119 = r6;
        r22 = null;
        goto L214
    L32:
        if (Modifier.isAbstract(r51.getModifiers()) == true) goto L35;
        r5 = false;
        goto L36
    L18:
        r2 = getDefaultConstructor(r8, r8.getDeclaredConstructors());
        goto L19
    L13:
        if (r1.length == 1) goto L16;
        r19 = null;
    L9:
        r10 = r53;
        goto L10
    }

    private static Map<TypeVariable, Type> buildGenericInfo(Class<?> r7) {
        Class<? super Object> r0 = r7.getSuperclass();
        HashMap r1 = null;
        if (r0 != null) goto L5;
        return null;
    L5:
        Class<? super Object> r6 = r0;
        Class<?> r2 = r7;
        r7 = r6;
        if (r7 == null) goto L22;
        if (r7 == Object.class) goto L22;
        if ((r2.getGenericSuperclass() instanceof ParameterizedType) == false) goto L21;
        Type[] r3 = ((ParameterizedType) r2.getGenericSuperclass()).getActualTypeArguments();
        TypeVariable<Class<?>>[] r4 = r7.getTypeParameters();
        int r5 = 0;
    L13:
        if (r5 >= r3.length) goto L21;
        if (r1 != null) goto L17;
        r1 = new HashMap();
    L17:
        if (r1.containsKey(r3[r5]) == false) goto L19;
        Type r8 = r1.get(r3[r5]);
        r1.put(r4[r5], r8);
    L20:
        r5 = r5 + 1;
        goto L13
    L19:
        r1.put(r4[r5], r3[r5]);
    L21:
        r0 = r7.getSuperclass();
    L22:
        return r1;
    }

    private static void computeFields(Class<?> r20, Type r21, PropertyNamingStrategy r22, List<FieldInfo> r23, Field[] r24) {
        Map<TypeVariable, Type> r15 = buildGenericInfo(r20);
        int r14 = r24.length;
        int r13 = 0;
    L3:
        if (r13 >= r14) goto L47;
        Field r5 = r24[r13];
        int r2 = r5.getModifiers();
        if ((r2 & 8) != 0) goto L46;
        boolean r3 = true;
        if ((r2 & 16) == 0) goto L24;
        Class<?> r4 = r5.getType();
        if (Map.class.isAssignableFrom(r4) == false) goto L12;
    L21:
        boolean r6 = true;
    L22:
        if (r6 == true) goto L24;
    L12:
        if (Collection.class.isAssignableFrom(r4) == true) goto L21;
        if (AtomicLong.class.equals(r4) == true) goto L21;
        if (AtomicInteger.class.equals(r4) == true) goto L21;
        if (AtomicBoolean.class.equals(r4) == true) goto L21;
        r6 = false;
    L24:
        Iterator<FieldInfo> r7 = r23.iterator();
    L26:
        if (r7.hasNext() == false) goto L30;
        if (r7.next().name.equals(r5.getName()) == false) goto L26;
    L31:
        if (r3 == true) goto L46;
        String r8 = r5.getName();
        JSONField r12 = (JSONField) TypeUtils.getAnnotation(r5, JSONField.class);
        if (r12 != null) goto L36;
        int r9 = 0;
        int r10 = 0;
        int r11 = 0;
    L43:
        if (r22 == null) goto L45;
        r8 = r22.translate(r8);
    L45:
        add(r23, new FieldInfo(r8, null, r5, r20, r21, r9, r10, r11, null, r12, null, r15));
        goto L46
    L36:
        if (r12.deserialize() == false) goto L46;
        int r16 = r12.ordinal();
        int r17 = SerializerFeature.of(r12.serialzeFeatures());
        int r18 = Feature.of(r12.parseFeatures());
        if (r12.name().length() == 0) goto L41;
        r8 = r12.name();
    L41:
        r9 = r16;
        r10 = r17;
        r11 = r18;
        goto L43
    L30:
        r3 = false;
    L46:
        r13 = r13 + 1;
        r14 = r14;
        goto L3
    }

    public static Class<?> getBuilderClass(JSONType r1) {
        return getBuilderClass(null, r1);
    }

    public static Class<?> getBuilderClass(Class<?> r1, JSONType r2) {
        if (r1 == null) goto L8;
        if (r1.getName().equals("org.springframework.security.web.savedrequest.DefaultSavedRequest") == false) goto L8;
        return TypeUtils.loadClass("org.springframework.security.web.savedrequest.DefaultSavedRequest$Builder");
    L8:
        if (r2 != null) goto L10;
        return null;
    L10:
        Class<?> r3 = r2.builder();
        if (r3 != Void.class) goto L13;
        return null;
    L13:
        return r3;
    }

    public static Constructor<?> getCreatorConstructor(Constructor[] r14) {
        int r0 = r14.length;
        Constructor r2 = null;
        int r3 = 0;
    L4:
        if (r3 >= r0) goto L12;
        Constructor r5 = r14[r3];
        if (((JSONCreator) r5.getAnnotation(JSONCreator.class)) == null) goto L11;
        if (r2 != null) goto L10;
        r2 = r5;
        goto L11
    L10:
        throw new JSONException("multi-JSONCreator");
    L11:
        r3 = r3 + 1;
        goto L4
    L12:
        if (r2 == null) goto L14;
        return r2;
    L14:
        int r1 = r14.length;
        int r4 = 0;
    L15:
        if (r4 >= r1) goto L38;
        Constructor r6 = r14[r4];
        Annotation[][] r7 = TypeUtils.getParameterAnnotations(r6);
        if (r7.length == 0) goto L37;
        int r8 = r7.length;
        int r9 = 0;
    L20:
        boolean r10 = true;
        if (r9 >= r8) goto L32;
        Annotation[] r11 = r7[r9];
        int r12 = r11.length;
        int r13 = 0;
    L23:
        if (r13 >= r12) goto L28;
        if ((r11[r13] instanceof JSONField) == true) goto L29;
        r13 = r13 + 1;
    L29:
        if (r10 == false) goto L30;
        r9 = r9 + 1;
        goto L20
    L30:
        r10 = false;
        goto L32
    L28:
        r10 = false;
    L32:
        if (r10 == false) goto L37;
        if (r2 != null) goto L36;
        r2 = r6;
        goto L37
    L36:
        throw new JSONException("multi-JSONCreator");
    L37:
        r4 = r4 + 1;
        goto L15
    L38:
        return r2;
    }

    static Constructor<?> getDefaultConstructor(Class<?> r8, Constructor<?>[] r9) {
        Constructor<?> r1 = null;
        if (Modifier.isAbstract(r8.getModifiers()) == false) goto L5;
        return null;
    L5:
        int r0 = r9.length;
        int r3 = 0;
    L6:
        if (r3 >= r0) goto L11;
        Constructor<?> r4 = r9[r3];
        if (r4.getParameterTypes().length == 0) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        r1 = r4;
    L11:
        if (r1 == null) goto L13;
        return r1;
    L13:
        if (r8.isMemberClass() == true) goto L15;
        return r1;
    L15:
        if (Modifier.isStatic(r8.getModifiers()) == true) goto L32;
        int r2 = r9.length;
        int r5 = 0;
    L17:
        if (r5 >= r2) goto L34;
        Constructor<?> r6 = r9[r5];
        Class<?>[] r7 = r6.getParameterTypes();
        if (r7.length != 1) goto L23;
        if (r7[0].equals(r8.getDeclaringClass()) == false) goto L23;
        return r6;
    L23:
        r5 = r5 + 1;
        goto L17
    L34:
        return r1;
    L32:
        return r1;
    }

    private static Method getFactoryMethod(Class<?> r6, Method[] r7, boolean r8) {
        int r0 = r7.length;
        int r1 = 0;
        Method r2 = null;
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L17;
        Method r4 = r7[r3];
        if (Modifier.isStatic(r4.getModifiers()) == false) goto L16;
        if (r6.isAssignableFrom(r4.getReturnType()) == false) goto L16;
        if (((JSONCreator) TypeUtils.getAnnotation(r4, JSONCreator.class)) == null) goto L16;
        if (r2 != null) goto L15;
        r2 = r4;
        goto L16
    L15:
        throw new JSONException("multi-JSONCreator");
    L16:
        r3 = r3 + 1;
        goto L3
    L17:
        if (r2 != null) goto L25;
        if (r8 == false) goto L34;
        int r9 = r7.length;
    L20:
        if (r1 >= r9) goto L36;
        Method r10 = r7[r1];
        if (TypeUtils.isJacksonCreator(r10) == true) goto L35;
        r1 = r1 + 1;
        goto L20
    L35:
        return r10;
    L36:
        return r2;
    L34:
        return r2;
    L25:
        return r2;
    }

    private static FieldInfo getField(List<FieldInfo> r3, String r4) {
        Iterator<FieldInfo> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L15;
        FieldInfo r0 = r5.next();
        if (r0.name.equals(r4) == true) goto L7;
        Field r1 = r0.field;
        if (r1 == null) goto L4;
        if (r0.getAnnotation() == null) goto L4;
        if (r1.getName().equals(r4) == false) goto L4;
        return r0;
    L7:
        return r0;
    L15:
        return null;
    }
}
