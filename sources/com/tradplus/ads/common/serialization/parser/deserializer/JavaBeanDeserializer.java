package com.tradplus.ads.common.serialization.parser.deserializer;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.JSONObject;
import com.tradplus.ads.common.serialization.annotation.JSONField;
import com.tradplus.ads.common.serialization.annotation.JSONType;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.JSONLexerBase;
import com.tradplus.ads.common.serialization.parser.ParseContext;
import com.tradplus.ads.common.serialization.parser.ParserConfig;
import com.tradplus.ads.common.serialization.util.FieldInfo;
import com.tradplus.ads.common.serialization.util.JavaBeanInfo;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
public class JavaBeanDeserializer implements ObjectDeserializer {
    private final Map<String, FieldDeserializer> alterNameFieldDeserializers;
    private final ParserConfig.AutoTypeCheckHandler autoTypeCheckHandler;
    public final JavaBeanInfo beanInfo;
    protected final Class<?> clazz;
    private ConcurrentMap<String, Object> extraFieldDeserializers;
    private Map<String, FieldDeserializer> fieldDeserializerMap;
    private final FieldDeserializer[] fieldDeserializers;
    private transient long[] hashArray;
    private transient short[] hashArrayMapping;
    private transient long[] smartMatchHashArray;
    private transient short[] smartMatchHashArrayMapping;
    protected final FieldDeserializer[] sortedFieldDeserializers;

    public JavaBeanDeserializer(ParserConfig r10, JavaBeanInfo r11) {
        this.clazz = r11.clazz;
        this.beanInfo = r11;
        JSONType r0 = r11.jsonType;
        HashMap r1 = null;
        if (r0 != null) goto L5;
    L8:
        ParserConfig.AutoTypeCheckHandler r2 = null;
    L9:
        this.autoTypeCheckHandler = r2;
        FieldInfo[] r3 = r11.sortedFields;
        this.sortedFieldDeserializers = new FieldDeserializer[r3.length];
        int r4 = r3.length;
        int r5 = 0;
        int r6 = 0;
    L10:
        if (r6 >= r4) goto L24;
        FieldInfo r7 = r11.sortedFields[r6];
        FieldDeserializer r8 = r10.createFieldDeserializer(r10, r11, r7);
        this.sortedFieldDeserializers[r6] = r8;
        if (r4 > 128) goto L14;
    L17:
        String[] r9 = r7.alternateNames;
        int r12 = r9.length;
        int r13 = 0;
    L18:
        if (r13 >= r12) goto L23;
        String r14 = r9[r13];
        if (r1 != null) goto L22;
        r1 = new HashMap();
    L22:
        r1.put(r14, r8);
        r13 = r13 + 1;
        goto L18
    L23:
        r6 = r6 + 1;
        goto L10
    L14:
        if (this.fieldDeserializerMap != null) goto L16;
        this.fieldDeserializerMap = new HashMap();
    L16:
        this.fieldDeserializerMap.put(r7.name, r8);
        goto L17
    L24:
        this.alterNameFieldDeserializers = r1;
        FieldInfo[] r15 = r11.fields;
        this.fieldDeserializers = new FieldDeserializer[r15.length];
        int r16 = r15.length;
    L25:
        if (r5 >= r16) goto L27;
        this.fieldDeserializers[r5] = getFieldDeserializer(r11.fields[r5].name);
        r5 = r5 + 1;
        goto L25
    L27:
        return;
    L5:
        if (r0.autoTypeCheckHandler() == ParserConfig.AutoTypeCheckHandler.class) goto L8;
        r2 = r11.jsonType.autoTypeCheckHandler().newInstance();     // Catch: Exception -> L28
        goto L9
    }

    public JavaBeanDeserializer(ParserConfig r1, Class<?> r2) {
        this(r1, r2, r2);
    }

    public JavaBeanDeserializer(ParserConfig r7, Class<?> r8, Type r9) {
        this(r7, JavaBeanInfo.build(r8, r9, r7.propertyNamingStrategy, r7.fieldBased, r7.compatibleWithJavaBean, r7.isJacksonCompatible()));
    }

    private Object createFactoryInstance(ParserConfig r3, Object r4) {
        return this.beanInfo.factoryMethod.invoke(null, new Object[]{r4});
    }

    protected static JavaBeanDeserializer getSeeAlso(ParserConfig r6, JavaBeanInfo r7, String r8) {
        JSONType r9 = r7.jsonType;
        if (r9 != null) goto L5;
        return null;
    L5:
        Class<?>[] r10 = r9.seeAlso();
        int r1 = r10.length;
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L16;
        ObjectDeserializer r3 = r6.getDeserializer(r10[r2]);
        if ((r3 instanceof JavaBeanDeserializer) == false) goto L15;
        JavaBeanDeserializer r4 = (JavaBeanDeserializer) r3;
        JavaBeanInfo r5 = r4.beanInfo;
        if (r5.typeName.equals(r8) == true) goto L11;
        JavaBeanDeserializer r11 = getSeeAlso(r6, r5, r8);
        if (r11 == null) goto L15;
        return r11;
    L11:
        return r4;
    L15:
        r2 = r2 + 1;
        goto L6
    L16:
        return null;
    }

    static boolean isSetFlag(int r3, int[] r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        int r1 = r3 / 32;
        int r5 = r3 % 32;
        if (r1 >= r4.length) goto L10;
        int r6 = 1 << r5;
        if ((r6 & r4[r1]) == 0) goto L10;
        return true;
    L10:
        return false;
    }

    protected static void parseArray(Collection r6, ObjectDeserializer r7, DefaultJSONParser r8, Type r9, Object r10) {
        JSONLexerBase r11 = (JSONLexerBase) r8.lexer;
        int r0 = r11.token();
        if (r0 != 8) goto L7;
        r11.nextToken(16);
        r11.token();
        return;
    L7:
        if (r0 == 14) goto L10;
        r8.throwException(r0);
    L10:
        if (r11.getCurrent() != '[') goto L12;
        r11.next();
        r11.setToken(14);
    L14:
        if (r11.token() != 15) goto L17;
        r11.nextToken();
        return;
    L17:
        int r1 = 0;
    L18:
        r6.add(r7.deserialze(r8, r9, Integer.valueOf(r1)));
        r1 = r1 + 1;
        if (r11.token() != 16) goto L24;
        if (r11.getCurrent() == '[') goto L22;
        r11.nextToken(14);
        goto L18
    L22:
        r11.next();
        r11.setToken(14);
        goto L18
    L24:
        int r12 = r11.token();
        if (r12 == 15) goto L28;
        r8.throwException(r12);
    L28:
        if (r11.getCurrent() != ',') goto L30;
        r11.next();
        r11.setToken(16);
        return;
    L30:
        r11.nextToken(16);
        return;
    L12:
        r11.nextToken(14);
        goto L14
    }

    protected void check(JSONLexer r1, int r2) {
        if (r1.token() != r2) goto L6;
        return;
    L6:
        throw new JSONException("syntax error");
    }

    public Object createInstance(DefaultJSONParser r11, Type r12) {
        int r3 = 0;
        if ((r12 instanceof Class) == true) goto L5;
    L8:
        JavaBeanInfo r1 = this.beanInfo;
        Constructor<?> r4 = r1.defaultConstructor;
        Object r5 = null;
        if (r4 == null) goto L11;
    L13:
        Method r6 = r1.factoryMethod;
        if (r6 != null) goto L16;
    L83:
    L79:
        e = move-exception;
        throw e;
    L76:
        e = move-exception;
        throw new JSONException("create instance error, class " + this.clazz.getName(), e);
    L19:
        if (r1.defaultConstructorParameterSize != 0) goto L23;
        if (r4 == null) goto L22;
        Object r13 = r4.newInstance(new Object[0]);     // Catch: Exception -> L76 JSONException -> L79
    L56:
        if (r11 != null) goto L58;
    L69:
        return r13;
    L58:
        if (r11.lexer.isEnabled(Feature.InitStringFieldAsEmpty) == false) goto L69;
        FieldInfo[] r14 = this.beanInfo.fields;
        int r2 = r14.length;
    L60:
        if (r3 >= r2) goto L69;
        FieldInfo r7 = r14[r3];
        if (r7.fieldClass != String.class) goto L68;
        r7.set(r13, "");     // Catch: Exception -> L65
    L65:
        e = move-exception;
        throw new JSONException("create instance error, class " + this.clazz.getName(), e);
    L68:
        r3 = r3 + 1;
        goto L60
    L22:
        r13 = r6.invoke(null, new Object[0]);     // Catch: Exception -> L76 JSONException -> L79
        goto L56
    L23:
        ParseContext r8 = r11.getContext();     // Catch: Exception -> L76 JSONException -> L79
        if (r8 == null) goto L75;
        if (r8.object == null) goto L75;
        if ((r12 instanceof Class) == false) goto L73;
        String r15 = ((Class) r12).getName();     // Catch: Exception -> L76 JSONException -> L79
        String r16 = r15.substring(0, r15.lastIndexOf(36));     // Catch: Exception -> L76 JSONException -> L79
        Object r9 = r8.object;     // Catch: Exception -> L76 JSONException -> L79
        String r10 = r9.getClass().getName();     // Catch: Exception -> L76 JSONException -> L79
        if (r10.equals(r16) == true) goto L49;
        ParseContext r17 = r8.parent;     // Catch: Exception -> L76 JSONException -> L79
        if (r17 == null) goto L49;
        if (r17.object == null) goto L49;
        if ("java.util.ArrayList".equals(r10) == true) goto L47;
        if ("java.util.List".equals(r10) == true) goto L47;
        if ("java.util.Collection".equals(r10) == true) goto L47;
        if ("java.util.Map".equals(r10) == true) goto L47;
        if ("java.util.HashMap".equals(r10) == false) goto L49;
    L47:
        if (r17.object.getClass().getName().equals(r16) == false) goto L50;
        r5 = r17.object;     // Catch: Exception -> L76 JSONException -> L79
    L50:
        if (r5 == null) goto L71;
        if ((r5 instanceof Collection) == true) goto L54;
    L55:
        r13 = r4.newInstance(new Object[]{r5});     // Catch: Exception -> L76 JSONException -> L79
        goto L56
    L54:
        if (((Collection) r5).isEmpty() == false) goto L55;
    L71:
        throw new JSONException("can't create non-static inner class instance.");     // Catch: Exception -> L76 JSONException -> L79
    L49:
        r5 = r9;
        goto L50
    L73:
        throw new JSONException("can't create non-static inner class instance.");     // Catch: Exception -> L76 JSONException -> L79
    L75:
        throw new JSONException("can't create non-static inner class instance.");     // Catch: Exception -> L76 JSONException -> L79
    L16:
        if (r1.defaultConstructorParameterSize <= 0) goto L83;
        return null;
    L11:
        if (r1.factoryMethod != null) goto L13;
        return null;
    L5:
        if (this.clazz.isInterface() == false) goto L8;
        return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{(Class) r12}, new JSONObject());
    }

    public Object createInstance(Map<String, Object> r13, ParserConfig r14) {
        JavaBeanInfo r0 = this.beanInfo;
        int r4 = 0;
        if (r0.creatorConstructor == null) goto L5;
    L93:
        FieldInfo[] r1 = r0.fields;
        int r2 = r1.length;
        Object[] r5 = new Object[r2];
        HashMap r7 = null;
        int r6 = 0;
    L94:
        if (r6 >= r2) goto L125;
        FieldInfo r8 = r1[r6];
        Object r9 = r13.get(r8.name);
        if (r9 != null) goto L124;
        Class<?> r10 = r8.fieldClass;
        if (r10 != Integer.TYPE) goto L101;
        r9 = 0;
    L121:
        if (r7 != null) goto L123;
        r7 = new HashMap();
    L123:
        r7.put(r8.name, Integer.valueOf(r6));
        goto L124
    L101:
        if (r10 != Long.TYPE) goto L104;
        r9 = 0L;
        goto L121
    L104:
        if (r10 != Short.TYPE) goto L107;
        r9 = (short) 0;
        goto L121
    L107:
        if (r10 != Byte.TYPE) goto L110;
        r9 = (byte) 0;
        goto L121
    L110:
        if (r10 != Float.TYPE) goto L113;
        r9 = Float.valueOf(0.0f);
        goto L121
    L113:
        if (r10 != Double.TYPE) goto L116;
        r9 = Double.valueOf(0.0d);
        goto L121
    L116:
        if (r10 != Character.TYPE) goto L119;
        r9 = '0';
        goto L121
    L119:
        if (r10 != Boolean.TYPE) goto L121;
        r9 = Boolean.FALSE;
    L124:
        r5[r6] = r9;
        r6 = r6 + 1;
        goto L94
    L125:
        if (r7 == null) goto L134;
        Iterator<Map.Entry<String, Object>> r15 = r13.entrySet().iterator();
    L128:
        if (r15.hasNext() == false) goto L134;
        Map.Entry<String, Object> r3 = r15.next();
        String r11 = r3.getKey();
        Object r12 = r3.getValue();
        FieldDeserializer r16 = smartMatch(r11);
        if (r16 == null) goto L128;
        Integer r17 = (Integer) r7.get(r16.fieldInfo.name);
        if (r17 == null) goto L128;
        r5[r17.intValue()] = r12;
    L134:
        JavaBeanInfo r18 = this.beanInfo;
        if (r18.creatorConstructor != null) goto L137;
        Method r19 = r18.factoryMethod;
        if (r19 != null) goto L186;
        return null;
    L186:
        return r19.invoke(null, r5);
    L180:
        e = move-exception;
        throw new JSONException("create factory method error, " + this.beanInfo.factoryMethod.toString(), e);
    L137:
        if (r18.f856kotlin == false) goto L153;
        int r110 = 0;
        boolean r20 = false;
    L139:
        if (r110 >= r2) goto L155;
        Object r21 = r5[r110];
        if (r21 != null) goto L149;
        FieldInfo[] r22 = this.beanInfo.fields;
        if (r22 == null) goto L152;
        if (r110 >= r22.length) goto L152;
        if (r22[r110].fieldClass != String.class) goto L152;
        r20 = true;
    L152:
        r110 = r110 + 1;
        goto L139
    L149:
        Class<?> r23 = r21.getClass();
        Class<?> r24 = this.beanInfo.fields[r110].fieldClass;
        if (r23 == r24) goto L152;
        r5[r110] = TypeUtils.cast(r21, r24, r14);
    L155:
        if (r20 == false) goto L188;
        Constructor<?> r111 = this.beanInfo.kotlinDefaultConstructor;
        if (r111 == null) goto L188;
        Object r25 = r111.newInstance(new Object[0]);     // Catch: Exception -> L168
    L159:
        if (r4 >= r2) goto L263;
        Object r112 = r5[r4];     // Catch: Exception -> L168
        if (r112 == null) goto L167;
        FieldInfo[] r26 = this.beanInfo.fields;     // Catch: Exception -> L168
        if (r26 == null) goto L167;
        if (r4 >= r26.length) goto L167;
        r26[r4].set(r25, r112);     // Catch: Exception -> L168
    L167:
        r4 = r4 + 1;
        goto L159
    L263:
        return r25;
    L168:
        e = move-exception;
        throw new JSONException("create instance error, " + this.beanInfo.creatorConstructor.toGenericString(), e);
    L188:
        return this.beanInfo.creatorConstructor.newInstance(r5);
    L173:
        e = move-exception;
        throw new JSONException("create instance error, " + this.beanInfo.creatorConstructor.toGenericString(), e);
    L153:
        r20 = false;
        goto L155
    L5:
        if (r0.factoryMethod != null) goto L93;
        Object r27 = createInstance(null, this.clazz);
        Iterator<Map.Entry<String, Object>> r113 = r13.entrySet().iterator();
    L8:
        if (r113.hasNext() == false) goto L85;
        Map.Entry<String, Object> r28 = r113.next();
        String r29 = r28.getKey();
        Object r30 = r28.getValue();
        FieldDeserializer r31 = smartMatch(r29);
        if (r31 == null) goto L8;
        FieldInfo r32 = r31.fieldInfo;
        Field r33 = r32.field;
        Type r34 = r32.fieldType;
        Class<?> r35 = r32.fieldClass;
        JSONField r114 = r32.getAnnotation();
        if (r32.declaringClass == null) goto L20;
        if (r35.isInstance(r30) == false) goto L19;
        if (r114 == null) goto L20;
        if (r114.deserializeUsing() == Void.class) goto L20;
    L19:
        r31.parseField(new DefaultJSONParser(JSON.toJSONString(r30)), r27, r34, null);
    L20:
        if (r33 == null) goto L69;
        if (r32.method != null) goto L69;
        Class<?> r36 = r33.getType();
        if (r36 == Boolean.TYPE) goto L26;
        if (r36 == Integer.TYPE) goto L34;
        if (r36 == Long.TYPE) goto L39;
        if (r36 == Float.TYPE) goto L44;
        if (r36 == Double.TYPE) goto L56;
        if (r30 == null) goto L69;
        if (r34 != r30.getClass()) goto L69;
        r33.set(r27, r30);
        goto L8
    L56:
        if ((r30 instanceof Number) == true) goto L57;
        if ((r30 instanceof String) == false) goto L69;
        String r37 = (String) r30;
        if (r37.length() > 10) goto L64;
        double r38 = TypeUtils.parseDouble(r37);
    L58:
        r33.setDouble(r27, r38);
        goto L8
    L64:
        r38 = Double.parseDouble(r37);
        goto L58
    L57:
        r38 = ((Number) r30).doubleValue();
        goto L58
    L44:
        if ((r30 instanceof Number) == true) goto L45;
        if ((r30 instanceof String) == false) goto L69;
        String r39 = (String) r30;
        if (r39.length() > 10) goto L52;
        float r40 = TypeUtils.parseFloat(r39);
    L46:
        r33.setFloat(r27, r40);
        goto L8
    L52:
        r40 = Float.parseFloat(r39);
        goto L46
    L45:
        r40 = ((Number) r30).floatValue();
        goto L46
    L39:
        if ((r30 instanceof Number) == false) goto L69;
        r33.setLong(r27, ((Number) r30).longValue());
        goto L8
    L34:
        if ((r30 instanceof Number) == false) goto L69;
        r33.setInt(r27, ((Number) r30).intValue());
        goto L8
    L26:
        if (r30 == Boolean.FALSE) goto L27;
        if (r30 != Boolean.TRUE) goto L69;
        r33.setBoolean(r27, true);
        goto L8
    L27:
        r33.setBoolean(r27, false);
    L69:
        String r41 = r32.format;
        if (r41 != null) goto L72;
    L74:
        if (r41 == null) goto L81;
        if ((r34 instanceof Class) == false) goto L81;
        if (((Class) r34).getName().equals("java.time.LocalDateTime") == false) goto L81;
        Object r42 = Jdk8DateCodec.castToLocalDateTime(r30, r41);
    L84:
        r31.setValue(r27, r42);
    L81:
        if ((r34 instanceof ParameterizedType) == false) goto L83;
        r42 = TypeUtils.cast(r30, (ParameterizedType) r34, r14);
        goto L84
    L83:
        r42 = TypeUtils.cast(r30, r34, r14);
        goto L84
    L72:
        if (r34 != Date.class) goto L74;
        r42 = TypeUtils.castToDate(r30, r41);
        goto L84
    L85:
        Method r115 = this.beanInfo.buildMethod;
        if (r115 != null) goto L190;
        return r27;
    L190:
        return r115.invoke(r27, new Object[0]);
    L89:
        e = move-exception;
        throw new JSONException("build object error", e);
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r2, Type r3, Object r4) {
        return (T) deserialze(r2, r3, r4, 0);
    }

    public <T> T deserialze(DefaultJSONParser r8, Type r9, Object r10, int r11) {
        return (T) deserialze(r8, r9, r10, null, r11, null);
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 24591. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:99)
        */
    protected <T> T deserialze(com.tradplus.ads.common.serialization.parser.DefaultJSONParser r36, java.lang.reflect.Type r37, java.lang.Object r38, java.lang.Object r39, int r40, int[] r41) {
        /*  JADX ERROR: Simple mode code generation failed
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0008: CONST_CLASS (r11v0 ?? I:java.lang.Class<java.lang.Integer>) =  A[DECLARE_VAR] java.lang.Integer.class in method: com.tradplus.ads.common.serialization.parser.deserializer.JavaBeanDeserializer.deserialze(com.tradplus.ads.common.serialization.parser.DefaultJSONParser, java.lang.reflect.Type, java.lang.Object, java.lang.Object, int, int[]):T, file: classes4.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:348)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.ArgType.getPrimitiveType()" because "type" is null
            	at jadx.core.codegen.ClassGen.useType(ClassGen.java:564)
            	at jadx.core.codegen.InsnGen.useType(InsnGen.java:269)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:166)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:159)
            	at jadx.core.codegen.InsnGen.assignVar(InsnGen.java:152)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:299)
            	... 31 more
            */
        /*
            Method dump skipped, instruction units count: 2459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tradplus.ads.common.serialization.parser.deserializer.JavaBeanDeserializer.deserialze(com.tradplus.ads.common.serialization.parser.DefaultJSONParser, java.lang.reflect.Type, java.lang.Object, java.lang.Object, int, int[]):java.lang.Object");
    }

    public <T> T deserialzeArrayMapping(DefaultJSONParser r10, Type r11, Object r12, Object r13) {
        JSONLexer r0 = r10.lexer;
        if (r0.token() != 14) goto L71;
        String r1 = r0.scanTypeName(r10.symbolTable);
        if (r1 == null) goto L13;
        ObjectDeserializer r3 = getSeeAlso(r10.getConfig(), this.beanInfo, r1);
        if (r3 != null) goto L10;
        r3 = r10.getConfig().getDeserializer(r10.getConfig().checkAutoType(r1, TypeUtils.getClass(r11), r0.getFeatures()));
    L10:
        if ((r3 instanceof JavaBeanDeserializer) == false) goto L13;
        return (T) ((JavaBeanDeserializer) r3).deserialzeArrayMapping(r10, r11, r12, r13);
    L13:
        T r14 = (T) createInstance(r10, r11);
        int r15 = 0;
        int r16 = this.sortedFieldDeserializers.length;
    L14:
        int r2 = 16;
        if (r15 >= r16) goto L68;
        if (r15 != (r16 - 1)) goto L19;
        char r4 = ']';
    L20:
        FieldDeserializer r5 = this.sortedFieldDeserializers[r15];
        Class<?> r6 = r5.fieldInfo.fieldClass;
        if (r6 != Integer.TYPE) goto L24;
        r5.setValue(r14, r0.scanInt(r4));
    L67:
        r15 = r15 + 1;
        goto L14
    L24:
        if (r6 != String.class) goto L27;
        r5.setValue(r14, r0.scanString(r4));
        goto L67
    L27:
        if (r6 != Long.TYPE) goto L30;
        r5.setValue(r14, r0.scanLong(r4));
        goto L67
    L30:
        if (r6.isEnum() == false) goto L44;
        char r7 = r0.getCurrent();
        if (r7 != '\"') goto L34;
    L42:
        Object r8 = r0.scanEnum(r6, r10.getSymbolTable(), r4);
    L49:
        r5.setValue(r14, r8);
        goto L67
    L34:
        if (r7 == 'n') goto L42;
        if (r7 >= '0') goto L39;
    L41:
        r8 = scanEnum(r0, r4);
        goto L49
    L39:
        if (r7 > '9') goto L41;
        r8 = ((EnumDeserializer) ((DefaultFieldDeserializer) r5).getFieldValueDeserilizer(r10.getConfig())).valueOf(r0.scanInt(r4));
        goto L49
    L44:
        if (r6 != Boolean.TYPE) goto L47;
        r5.setValue(r14, r0.scanBoolean(r4));
        goto L67
    L47:
        if (r6 != Float.TYPE) goto L51;
        r8 = Float.valueOf(r0.scanFloat(r4));
        goto L49
    L51:
        if (r6 != Double.TYPE) goto L54;
        r8 = Double.valueOf(r0.scanDouble(r4));
        goto L49
    L54:
        if (r6 != Date.class) goto L59;
        if (r0.getCurrent() != '1') goto L59;
        r8 = new Date(r0.scanLong(r4));
    L59:
        if (r6 != BigDecimal.class) goto L61;
        r8 = r0.scanDecimal(r4);
        goto L49
    L61:
        r0.nextToken(14);
        FieldInfo r9 = r5.fieldInfo;
        r5.setValue(r14, r10.parseObject(r9.fieldType, r9.name));
        if (r0.token() == 15) goto L68;
        if (r4 != ']') goto L66;
        r2 = 15;
    L66:
        check(r0, r2);
        goto L67
    L19:
        r4 = ',';
    L68:
        r0.nextToken(16);
        return r14;
    L71:
        throw new JSONException("error");
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 12;
    }

    public FieldDeserializer getFieldDeserializer(long r8) {
        int r1 = 0;
        if (this.hashArray != null) goto L9;
        long[] r0 = new long[this.sortedFieldDeserializers.length];
        int r2 = 0;
    L5:
        FieldDeserializer[] r3 = this.sortedFieldDeserializers;
        if (r2 >= r3.length) goto L8;
        r0[r2] = TypeUtils.fnv1a_64(r3[r2].fieldInfo.name);
        r2 = r2 + 1;
        goto L5
    L8:
        Arrays.sort(r0);
        this.hashArray = r0;
    L9:
        int r9 = Arrays.binarySearch(this.hashArray, r8);
        if (r9 >= 0) goto L13;
        return null;
    L13:
        if (this.hashArrayMapping != null) goto L22;
        short[] r4 = new short[this.hashArray.length];
        Arrays.fill(r4, -1);
    L15:
        FieldDeserializer[] r5 = this.sortedFieldDeserializers;
        if (r1 >= r5.length) goto L21;
        int r6 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(r5[r1].fieldInfo.name));
        if (r6 < 0) goto L20;
        r4[r6] = (short) r1;
    L20:
        r1 = r1 + 1;
        goto L15
    L21:
        this.hashArrayMapping = r4;
    L22:
        short r10 = this.hashArrayMapping[r9];
        if (r10 != (-1)) goto L25;
        return null;
    L25:
        return this.sortedFieldDeserializers[r10];
    }

    public FieldDeserializer getFieldDeserializer(String r2) {
        return getFieldDeserializer(r2, null);
    }

    public FieldDeserializer getFieldDeserializer(String r6, int[] r7) {
        if (r6 != null) goto L5;
        return null;
    L5:
        Map<String, FieldDeserializer> r1 = this.fieldDeserializerMap;
        if (r1 == null) goto L10;
        FieldDeserializer r2 = r1.get(r6);
        if (r2 == null) goto L10;
        return r2;
    L10:
        int r3 = 0;
        int r4 = this.sortedFieldDeserializers.length - 1;
    L11:
        if (r3 > r4) goto L22;
        int r5 = (r3 + r4) >>> 1;
        int r8 = this.sortedFieldDeserializers[r5].fieldInfo.name.compareTo(r6);
        if (r8 < 0) goto L14;
        if (r8 <= 0) goto L18;
        r4 = r5 - 1;
        goto L11
    L18:
        if (isSetFlag(r5, r7) == false) goto L21;
        return null;
    L21:
        return this.sortedFieldDeserializers[r5];
    L14:
        r3 = r5 + 1;
        goto L11
    L22:
        Map<String, FieldDeserializer> r9 = this.alterNameFieldDeserializers;
        if (r9 != null) goto L25;
        return null;
    L25:
        return r9.get(r6);
    }

    public Type getFieldType(int r2) {
        return this.sortedFieldDeserializers[r2].fieldInfo.fieldType;
    }

    public boolean parseField(DefaultJSONParser r8, String r9, Object r10, Type r11, Map<String, Object> r12) {
        return parseField(r8, r9, r10, r11, r12, null);
    }

    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    public boolean parseField(DefaultJSONParser r22, String r23, Object r24, Type r25, Map<String, Object> r26, int[] r27) {
        JSONLexer r10 = r22.lexer;
        int r2 = Feature.DisableFieldSmartMatch.mask;
        int r3 = Feature.InitStringFieldAsEmpty.mask;
        if (r10.isEnabled(r2) == false) goto L5;
    L14:
        FieldDeserializer r4 = getFieldDeserializer(r23);
    L15:
        int r5 = Feature.SupportNonPublicField.mask;
        if (r4 == null) goto L18;
    L55:
        FieldDeserializer r18 = r4;
    L56:
        ?? r17 = 1;
        FieldDeserializer r6 = r18;
    L58:
        if (r6 == null) goto L60;
        int r7 = 0;
    L112:
        FieldDeserializer[] r8 = this.sortedFieldDeserializers;
        if (r7 >= r8.length) goto L118;
        if (r8[r7] == r6) goto L119;
        r7 = r7 + 1;
    L119:
        if (r7 == (-1)) goto L127;
        if (r27 == null) goto L127;
        if (r23.startsWith("_") == false) goto L127;
        if (isSetFlag(r7, r27) == false) goto L127;
        r22.parseExtra(r24, r23);
        return false;
    L127:
        r10.nextTokenWithColon(r6.getFastMatchToken());
        r6.parseField(r22, r24, r25, r26);
        if (r27 == null) goto L130;
        int r0 = r7 / 32;
        r27[r0] = r27[r0] | (r17 << (r7 % 32));
    L130:
        return r17;
    L118:
        r7 = -1;
        goto L119
    L60:
        if (r10.isEnabled(Feature.IgnoreNotMatch) == false) goto L110;
        int r9 = 0;
        int r11 = -1;
    L62:
        FieldDeserializer[] r12 = this.sortedFieldDeserializers;
        if (r9 >= r12.length) goto L102;
        FieldDeserializer r13 = r12[r9];
        FieldInfo r14 = r13.fieldInfo;
        if (r14.unwrapped == false) goto L101;
        if ((r13 instanceof DefaultFieldDeserializer) == false) goto L101;
        if (r14.field == null) goto L94;
        DefaultFieldDeserializer r15 = (DefaultFieldDeserializer) r13;
        ObjectDeserializer r16 = r15.getFieldValueDeserilizer(r22.getConfig());
        if ((r16 instanceof JavaBeanDeserializer) == false) goto L83;
        FieldDeserializer r19 = ((JavaBeanDeserializer) r16).getFieldDeserializer(r23);
        if (r19 == null) goto L101;
        Object r20 = r14.field.get(r24);     // Catch: Exception -> L79
        if (r20 != null) goto L77;
        r20 = ((JavaBeanDeserializer) r16).createInstance(r22, r14.fieldType);     // Catch: Exception -> L79
        r13.setValue(r24, r20);     // Catch: Exception -> L79
    L77:
        r10.nextTokenWithColon(r15.getFastMatchToken());     // Catch: Exception -> L79
        r19.parseField(r22, r20, r25, r26);     // Catch: Exception -> L79
    L97:
        r11 = r9;
    L79:
        e = move-exception;
        throw new JSONException("parse unwrapped field error.", e);
    L83:
        if ((r16 instanceof MapDeserializer) == false) goto L101;
        MapDeserializer r21 = (MapDeserializer) r16;
        Map<Object, Object> r28 = (Map) r14.field.get(r24);     // Catch: Exception -> L90
        if (r28 != null) goto L88;
        r28 = r21.createMap(r14.fieldType);     // Catch: Exception -> L90
        r13.setValue(r24, r28);     // Catch: Exception -> L90
    L88:
        r10.nextTokenWithColon();     // Catch: Exception -> L90
        r28.put(r23, r22.parse(r23));     // Catch: Exception -> L90
    L90:
        e = move-exception;
        throw new JSONException("parse unwrapped field error.", e);
    L94:
        if (r14.method.getParameterTypes().length != 2) goto L101;
        r10.nextTokenWithColon();
        Object r29 = r22.parse(r23);
        Method r30 = r14.method;     // Catch: Exception -> L98
        Object[] r31 = new Object[2];     // Catch: Exception -> L98
        r31[0] = r23;     // Catch: Exception -> L98
        r31[r17] = r29;     // Catch: Exception -> L98
        r30.invoke(r24, r31);     // Catch: Exception -> L98
    L98:
        e = move-exception;
        throw new JSONException("parse unwrapped field error.", e);
    L101:
        r9 = r9 + 1;
        goto L62
    L102:
        if (r11 != (-1)) goto L104;
        r22.parseExtra(r24, r23);
        return false;
    L104:
        if (r27 == null) goto L106;
        int r1 = r11 / 32;
        r27[r1] = r27[r1] | (r17 << (r11 % 32));
    L106:
        return r17;
    L110:
        throw new JSONException("setter not found, class " + this.clazz.getName() + ", property " + r23);
    L18:
        if (r10.isEnabled(r5) == true) goto L22;
        if ((r5 & this.beanInfo.parserFeatures) == 0) goto L55;
    L22:
        if (this.extraFieldDeserializers != null) goto L48;
        ConcurrentHashMap r32 = new ConcurrentHashMap(1, 0.75f, 1);
        Class<?> r33 = this.clazz;
    L24:
        if (r33 == null) goto L47;
        if (r33 == Object.class) goto L47;
        Field[] r34 = r33.getDeclaredFields();
        int r35 = r34.length;
        int r36 = 0;
    L28:
        if (r36 >= r35) goto L46;
        Field r37 = r34[r36];
        String r38 = r37.getName();
        if (getFieldDeserializer(r38) != null) goto L44;
        int r110 = r37.getModifiers();
        if ((r110 & 16) != 0) goto L44;
        if ((r110 & 8) != 0) goto L44;
        JSONField r39 = (JSONField) TypeUtils.getAnnotation(r37, JSONField.class);
        if (r39 == null) goto L42;
        String r40 = r39.name();
        Field[] r111 = r34;
        if ("".equals(r40) == true) goto L43;
        r38 = r40;
    L43:
        r32.put(r38, r37);
    L45:
        r36 = r36 + 1;
        r4 = r4;
        r34 = r111;
        goto L28
    L42:
        r111 = r34;
    L44:
        r111 = r34;
        goto L45
    L46:
        r33 = r33.getSuperclass();
    L47:
        r18 = r4;
        this.extraFieldDeserializers = r32;
    L49:
        Object r41 = this.extraFieldDeserializers.get(r23);
        if (r41 == null) goto L56;
        if ((r41 instanceof FieldDeserializer) == false) goto L54;
        r6 = (FieldDeserializer) r41;
        r17 = 1;
        goto L58
    L54:
        Field r42 = (Field) r41;
        r42.setAccessible(true);
        r17 = 1;
        r6 = new DefaultFieldDeserializer(r22.getConfig(), this.clazz, new FieldInfo(r23, r42.getDeclaringClass(), r42.getType(), r42.getGenericType(), r42, 0, 0, 0));
        this.extraFieldDeserializers.put(r23, r6);
        goto L58
    L48:
        r18 = r4;
        goto L49
    L5:
        if ((r2 & this.beanInfo.parserFeatures) != 0) goto L14;
        if (r10.isEnabled(r3) == false) goto L10;
    L13:
        r4 = smartMatch(r23);
        goto L15
    L10:
        if ((this.beanInfo.parserFeatures & r3) != 0) goto L13;
        r4 = smartMatch(r23, r27);
        goto L15
    }

    protected Object parseRest(DefaultJSONParser r9, Type r10, Object r11, Object r12, int r13) {
        return parseRest(r9, r10, r11, r12, r13, new int[0]);
    }

    protected Object parseRest(DefaultJSONParser r1, Type r2, Object r3, Object r4, int r5, int[] r6) {
        return deserialze(r1, r2, r3, r4, r5, r6);
    }

    protected Enum<?> scanEnum(JSONLexer r3, char r4) {
        throw new JSONException("illegal enum. " + r3.info());
    }

    protected Enum scanEnum(JSONLexerBase r7, char[] r8, ObjectDeserializer r9) {
        if ((r9 instanceof EnumDeserializer) == false) goto L5;
        EnumDeserializer r10 = (EnumDeserializer) r9;
    L6:
        if (r10 != null) goto L9;
        r7.matchStat = -1;
        return null;
    L9:
        long r2 = r7.scanEnumSymbol(r8);
        if (r7.matchStat <= 0) goto L22;
        Enum r11 = r10.getEnumByHashCode(r2);
        if (r11 == null) goto L14;
    L21:
        return r11;
    L14:
        if (r2 != (-3750763034362895579L)) goto L17;
        return null;
    L17:
        if (r7.isEnabled(Feature.ErrorOnEnumNotMatch) == false) goto L21;
        throw new JSONException("not match enum value, " + r10.enumClass);
    L22:
        return null;
    L5:
        r10 = null;
        goto L6
    }

    public FieldDeserializer smartMatch(String r2) {
        return smartMatch(r2, null);
    }

    public FieldDeserializer smartMatch(String r11, int[] r12) {
        if (r11 != null) goto L5;
        return null;
    L5:
        FieldDeserializer r1 = getFieldDeserializer(r11, r12);
        if (r1 != null) goto L50;
        int r3 = 0;
        if (this.smartMatchHashArray != null) goto L14;
        long[] r2 = new long[this.sortedFieldDeserializers.length];
        int r4 = 0;
    L10:
        FieldDeserializer[] r5 = this.sortedFieldDeserializers;
        if (r4 >= r5.length) goto L13;
        r2[r4] = r5[r4].fieldInfo.nameHashCode;
        r4 = r4 + 1;
        goto L10
    L13:
        Arrays.sort(r2);
        this.smartMatchHashArray = r2;
    L14:
        long r6 = TypeUtils.fnv1a_64_lower(r11);
        int r7 = Arrays.binarySearch(this.smartMatchHashArray, r6);
        if (r7 >= 0) goto L17;
        long r8 = TypeUtils.fnv1a_64_extract(r11);
        r7 = Arrays.binarySearch(this.smartMatchHashArray, r8);
    L17:
        if (r7 >= 0) goto L21;
        boolean r9 = r11.startsWith("is");
        if (r9 == false) goto L22;
        long r10 = TypeUtils.fnv1a_64_extract(r11.substring(2));
        r7 = Arrays.binarySearch(this.smartMatchHashArray, r10);
    L22:
        if (r7 >= 0) goto L24;
    L38:
        if (r1 == null) goto L50;
        FieldInfo r13 = r1.fieldInfo;
        if ((r13.parserFeatures & Feature.DisableFieldSmartMatch.mask) == 0) goto L42;
        return null;
    L42:
        Class<?> r14 = r13.fieldClass;
        if (r9 == false) goto L50;
        if (r14 == Boolean.TYPE) goto L50;
        if (r14 == Boolean.class) goto L50;
        return null;
    L24:
        if (this.smartMatchHashArrayMapping != null) goto L33;
        short[] r15 = new short[this.smartMatchHashArray.length];
        Arrays.fill(r15, -1);
    L26:
        FieldDeserializer[] r16 = this.sortedFieldDeserializers;
        if (r3 >= r16.length) goto L32;
        int r17 = Arrays.binarySearch(this.smartMatchHashArray, r16[r3].fieldInfo.nameHashCode);
        if (r17 < 0) goto L31;
        r15[r17] = (short) r3;
    L31:
        r3 = r3 + 1;
        goto L26
    L32:
        this.smartMatchHashArrayMapping = r15;
    L33:
        short r18 = this.smartMatchHashArrayMapping[r7];
        if (r18 == (-1)) goto L38;
        if (isSetFlag(r18, r12) == true) goto L38;
        r1 = this.sortedFieldDeserializers[r18];
        goto L38
    L21:
        r9 = false;
    L50:
        return r1;
    }
}
