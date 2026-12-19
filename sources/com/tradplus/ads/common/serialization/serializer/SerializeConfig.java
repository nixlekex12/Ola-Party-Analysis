package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONAware;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.JSONStreamAware;
import com.tradplus.ads.common.serialization.PropertyNamingStrategy;
import com.tradplus.ads.common.serialization.annotation.JSONField;
import com.tradplus.ads.common.serialization.annotation.JSONType;
import com.tradplus.ads.common.serialization.parser.deserializer.Jdk8DateCodec;
import com.tradplus.ads.common.serialization.parser.deserializer.OptionalCodec;
import com.tradplus.ads.common.serialization.spi.Module;
import com.tradplus.ads.common.serialization.util.ASMUtils;
import com.tradplus.ads.common.serialization.util.FieldInfo;
import com.tradplus.ads.common.serialization.util.IdentityHashMap;
import com.tradplus.ads.common.serialization.util.ServiceLoader;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.io.File;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import javax.xml.datatype.XMLGregorianCalendar;
import okio.Segment;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes4.dex */
public class SerializeConfig {
    private static boolean awtError;
    public static final SerializeConfig globalInstance = null;
    private static boolean guavaError;
    private static boolean jdk8Error;
    private static boolean jodaError;
    private static boolean jsonnullError;
    private static boolean jsonobjectError;
    private static boolean oracleJdbcError;
    private static boolean springfoxError;
    private boolean asm;
    private ASMSerializerFactory asmFactory;
    private long[] denyClasses;
    private final boolean fieldBased;
    private final IdentityHashMap<Type, IdentityHashMap<Type, ObjectSerializer>> mixInSerializers;
    private List<Module> modules;
    public PropertyNamingStrategy propertyNamingStrategy;
    private final IdentityHashMap<Type, ObjectSerializer> serializers;
    protected String typeKey;

    static {
        globalInstance = new SerializeConfig();
        awtError = false;
        jdk8Error = false;
        oracleJdbcError = false;
        springfoxError = false;
        guavaError = false;
        jsonnullError = false;
        jsonobjectError = false;
        jodaError = false;
    }

    public SerializeConfig() {
        this(Segment.SIZE);
    }

    public SerializeConfig(int r2) {
        this(r2, false);
    }

    public SerializeConfig(int r2, boolean r3) {
        this.asm = !ASMUtils.IS_ANDROID;
        this.typeKey = JSON.DEFAULT_TYPE_KEY;
        this.denyClasses = new long[]{4165360493669296979L, 4446674157046724083L};
        this.modules = new ArrayList();
        this.fieldBased = r3;
        this.serializers = new IdentityHashMap(r2);
        this.mixInSerializers = new IdentityHashMap(16);
    L7:
        this.asm = false;
    L8:
        initSerializers();
        return;
    L4:
        if (this.asm == false) goto L8;
        this.asmFactory = new ASMSerializerFactory();     // Catch: Throwable -> L7
        goto L8
    }

    public SerializeConfig(boolean r2) {
        this(Segment.SIZE, r2);
    }

    private final JavaBeanSerializer createASMSerializer(SerializeBeanInfo r5) {
        JavaBeanSerializer r6 = this.asmFactory.createJavaBeanSerializer(r5);
        int r1 = 0;
    L3:
        FieldSerializer[] r2 = r6.sortedGetters;
        if (r1 >= r2.length) goto L11;
        Class<?> r3 = r2[r1].fieldInfo.fieldClass;
        if (r3.isEnum() == false) goto L10;
        if ((getObjectWriter(r3) instanceof EnumSerializer) == true) goto L10;
        r6.writeDirect = false;
    L10:
        r1 = r1 + 1;
        goto L3
    L11:
        return r6;
    }

    private static Member getEnumValueField(Class r9) {
        Method[] r0 = r9.getMethods();
        int r1 = r0.length;
        int r2 = 0;
        Field r5 = null;
        int r4 = 0;
    L3:
        if (r4 >= r1) goto L13;
        Method r6 = r0[r4];
        if (r6.getReturnType() == Void.class) goto L12;
        if (((JSONField) r6.getAnnotation(JSONField.class)) == null) goto L12;
        if (r5 != null) goto L10;
        r5 = r6;
        goto L12
    L10:
        return null;
    L12:
        r4 = r4 + 1;
        goto L3
    L13:
        Field[] r10 = r9.getFields();
        int r3 = r10.length;
    L14:
        if (r2 >= r3) goto L21;
        Field r7 = r10[r2];
        if (((JSONField) r7.getAnnotation(JSONField.class)) == null) goto L20;
        if (r5 != null) goto L18;
        r5 = r7;
        goto L20
    L18:
        return null;
    L20:
        r2 = r2 + 1;
        goto L14
    L21:
        return r5;
    }

    public static SerializeConfig getGlobalInstance() {
        return globalInstance;
    }

    private void initSerializers() {
        put(Boolean.class, BooleanCodec.instance);
        put(Character.class, CharacterCodec.instance);
        put(Byte.class, IntegerCodec.instance);
        put(Short.class, IntegerCodec.instance);
        put(Integer.class, IntegerCodec.instance);
        put(Long.class, LongCodec.instance);
        put(Float.class, FloatCodec.instance);
        put(Double.class, DoubleSerializer.instance);
        put(BigDecimal.class, BigDecimalCodec.instance);
        put(BigInteger.class, BigIntegerCodec.instance);
        put(String.class, StringCodec.instance);
        put(byte[].class, PrimitiveArraySerializer.instance);
        put(short[].class, PrimitiveArraySerializer.instance);
        put(int[].class, PrimitiveArraySerializer.instance);
        put(long[].class, PrimitiveArraySerializer.instance);
        put(float[].class, PrimitiveArraySerializer.instance);
        put(double[].class, PrimitiveArraySerializer.instance);
        put(boolean[].class, PrimitiveArraySerializer.instance);
        put(char[].class, PrimitiveArraySerializer.instance);
        put(Object[].class, ObjectArrayCodec.instance);
        MiscCodec r0 = MiscCodec.instance;
        put(Class.class, r0);
        put(SimpleDateFormat.class, r0);
        put(Currency.class, new MiscCodec());
        put(TimeZone.class, r0);
        put(InetAddress.class, r0);
        put(Inet4Address.class, r0);
        put(Inet6Address.class, r0);
        put(InetSocketAddress.class, r0);
        put(File.class, r0);
        AppendableSerializer r1 = AppendableSerializer.instance;
        put(Appendable.class, r1);
        put(StringBuffer.class, r1);
        put(StringBuilder.class, r1);
        ToStringSerializer r2 = ToStringSerializer.instance;
        put(Charset.class, r2);
        put(Pattern.class, r2);
        put(Locale.class, r2);
        put(URI.class, r2);
        put(URL.class, r2);
        put(UUID.class, r2);
        AtomicCodec r3 = AtomicCodec.instance;
        put(AtomicBoolean.class, r3);
        put(AtomicInteger.class, r3);
        put(AtomicLong.class, r3);
        ReferenceCodec r4 = ReferenceCodec.instance;
        put(AtomicReference.class, r4);
        put(AtomicIntegerArray.class, r3);
        put(AtomicLongArray.class, r3);
        put(WeakReference.class, r4);
        put(SoftReference.class, r4);
        put(LinkedList.class, CollectionCodec.instance);
    }

    public void addFilter(Class<?> r3, SerializeFilter r4) {
        Object r0 = getObjectWriter(r3);
        if ((r0 instanceof SerializeFilterable) == false) goto L12;
        SerializeFilterable r1 = (SerializeFilterable) r0;
        if (this != globalInstance) goto L7;
    L10:
        r1.addFilter(r4);
        return;
    L7:
        if (r1 != MapSerializer.instance) goto L10;
        MapSerializer r2 = new MapSerializer();
        put(r3, r2);
        r2.addFilter(r4);
        return;
    }

    public void cfgEnumAsJavaBean(Class<? extends Enum>... r5) {
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        Class<? extends Enum> r2 = r5[r1];
        put(r2, createJavaBeanSerializer(r2));
        r1 = r1 + 1;
        goto L3
    }

    public void clearSerializers() {
        this.serializers.clear();
        initSerializers();
    }

    public ObjectSerializer createJavaBeanSerializer(SerializeBeanInfo r14) {
        JSONType r0 = r14.jsonType;
        boolean r2 = false;
        if (this.asm == true) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r0 == null) goto L38;
        Class<?> r3 = r0.serializer();
        if (r3 == Void.class) goto L18;
        Object r4 = r3.newInstance();     // Catch: Throwable -> L15
        if ((r4 instanceof ObjectSerializer) == false) goto L18;
        return (ObjectSerializer) r4;
    L15:
        th = move-exception;
        th.printStackTrace();
    L18:
        if (r0.asm() == true) goto L20;
        r1 = false;
    L20:
        if (r1 == false) goto L34;
        SerializerFeature[] r5 = r0.serialzeFeatures();
        int r6 = r5.length;
        int r7 = 0;
    L22:
        if (r7 >= r6) goto L34;
        SerializerFeature r8 = r5[r7];
        if (SerializerFeature.WriteNonStringValueAsString == r8) goto L33;
        if (SerializerFeature.WriteEnumUsingToString == r8) goto L33;
        if (SerializerFeature.NotWriteDefaultValue == r8) goto L33;
        if (SerializerFeature.BrowserCompatible == r8) goto L33;
        r7 = r7 + 1;
    L33:
        r1 = false;
    L34:
        if (r1 == false) goto L38;
        if (r0.serialzeFilters().length == 0) goto L38;
        r1 = false;
    L38:
        Class<?> r9 = r14.beanType;
        if (Modifier.isPublic(r9.getModifiers()) == false) goto L41;
        if (r1 == false) goto L46;
        if (this.asmFactory.classLoader.isExternalClass(r9) == false) goto L46;
    L49:
        r1 = false;
    L50:
        if (r1 == true) goto L52;
    L54:
        if (r1 == true) goto L56;
    L58:
        if (r1 == false) goto L120;
        FieldInfo[] r10 = r14.fields;
        int r11 = r10.length;
        int r12 = 0;
    L60:
        if (r12 >= r11) goto L120;
        FieldInfo r13 = r10[r12];
        Field r15 = r13.field;
        if (r15 != null) goto L64;
    L66:
        Method r16 = r13.method;
        if (r16 == null) goto L72;
        if (r16.getReturnType().equals(r13.fieldClass) == true) goto L72;
    L121:
        if (r2 == false) goto L134;
        JavaBeanSerializer r17 = createASMSerializer(r14);     // Catch: Throwable -> L125 OutOfMemoryError -> L128 Throwable -> L135
        if (r17 == null) goto L134;
        return r17;
    L128:
        e = move-exception;
        if (e.getMessage().indexOf("Metaspace") == (-1)) goto L134;
        throw e;
    L125:
        th = move-exception;
        throw new JSONException("create asm serializer error, verson 1.2.74, class " + r9, th);
    L134:
        return new JavaBeanSerializer(r14);
    L72:
        if (r13.fieldClass.isEnum() == true) goto L74;
    L76:
        JSONField r18 = r13.getAnnotation();
        if (r18 == null) goto L119;
        String r19 = r18.format();
        if (r19.length() == 0) goto L86;
        if (r13.fieldClass != String.class) goto L121;
        if ("trim".equals(r19) == false) goto L121;
    L86:
        if (ASMUtils.checkName(r18.name()) == false) goto L121;
        if (r18.jsonDirect() == true) goto L121;
        if (r18.serializeUsing() != Void.class) goto L121;
        if (r18.unwrapped() == true) goto L121;
        SerializerFeature[] r20 = r18.serialzeFeatures();
        int r21 = r20.length;
        int r110 = 0;
    L95:
        if (r110 >= r21) goto L110;
        SerializerFeature r111 = r20[r110];
        if (SerializerFeature.WriteNonStringValueAsString == r111) goto L108;
        if (SerializerFeature.WriteEnumUsingToString == r111) goto L108;
        if (SerializerFeature.NotWriteDefaultValue == r111) goto L108;
        if (SerializerFeature.BrowserCompatible == r111) goto L108;
        if (SerializerFeature.WriteClassName == r111) goto L108;
        r110 = r110 + 1;
    L108:
        r1 = false;
    L110:
        if (TypeUtils.isAnnotationPresentOneToMany(r16) == true) goto L121;
        if (TypeUtils.isAnnotationPresentManyToMany(r16) == true) goto L121;
        if (r18.defaultValue() == null) goto L119;
        if ("".equals(r18.defaultValue()) == false) goto L121;
    L119:
        r12 = r12 + 1;
        goto L60
    L74:
        if (get(r13.fieldClass) == EnumSerializer.instance) goto L76;
    L64:
        if (r15.getType().equals(r13.fieldClass) == true) goto L66;
    L120:
        r2 = r1;
        goto L121
    L56:
        if (r14.beanType.isInterface() == false) goto L58;
        r1 = false;
        goto L58
    L52:
        if (ASMUtils.checkName(r9.getSimpleName()) == true) goto L54;
        r1 = false;
    L46:
        if (r9 == Serializable.class) goto L49;
        if (r9 != Object.class) goto L50;
    L41:
        return new JavaBeanSerializer(r14);
    L5:
        if (this.fieldBased == true) goto L7;
        r1 = true;
        goto L8
    }

    public final ObjectSerializer createJavaBeanSerializer(Class<?> r5) {
        String r0 = r5.getName();
        if (Arrays.binarySearch(this.denyClasses, TypeUtils.fnv1a_64(r0)) >= 0) goto L13;
        SerializeBeanInfo r1 = TypeUtils.buildBeanInfo(r5, null, this.propertyNamingStrategy, this.fieldBased);
        if (r1.fields.length != 0) goto L11;
        if (Iterable.class.isAssignableFrom(r5) == false) goto L11;
        return MiscCodec.instance;
    L11:
        return createJavaBeanSerializer(r1);
    L13:
        throw new JSONException("not support class : " + r0);
    }

    public final ObjectSerializer get(Type r3) {
        Type r0 = JSON.getMixInAnnotations(r3);
        if (r0 != null) goto L7;
        ObjectSerializer r4 = this.serializers.get(r3);
    L6:
        return r4;
    L7:
        IdentityHashMap<Type, ObjectSerializer> r5 = this.mixInSerializers.get(r3);
        if (r5 != null) goto L11;
        return null;
    L11:
        r4 = r5.get(r0);
        goto L6
    }

    protected ObjectSerializer getEnumSerializer() {
        return EnumSerializer.instance;
    }

    public ObjectSerializer getObjectWriter(Class<?> r2) {
        return getObjectWriter(r2, true);
    }

    public ObjectSerializer getObjectWriter(Class<?> r24, boolean r25) {
        ObjectSerializer r5 = get(r24);
        if (r5 == null) goto L240;
        return r5;
    L240:
        Iterator r6 = ServiceLoader.load(AutowiredObjectSerializer.class, Thread.currentThread().getContextClassLoader()).iterator();     // Catch: ClassCastException -> L16
    L7:
        if (r6.hasNext() == false) goto L17;
        Object r7 = r6.next();     // Catch: ClassCastException -> L16
        if ((r7 instanceof AutowiredObjectSerializer) == false) goto L7;
        AutowiredObjectSerializer r8 = (AutowiredObjectSerializer) r7;     // Catch: ClassCastException -> L16
        Iterator<Type> r9 = r8.getAutowiredFor().iterator();     // Catch: ClassCastException -> L16
    L13:
        if (r9.hasNext() == false) goto L7;
        put(r9.next(), r8);     // Catch: ClassCastException -> L16
    L17:
        ObjectSerializer r10 = get(r24);
        if (r10 != null) goto L33;
        ClassLoader r11 = JSON.class.getClassLoader();
        if (r11 == Thread.currentThread().getContextClassLoader()) goto L33;
        Iterator r4 = ServiceLoader.load(AutowiredObjectSerializer.class, r11).iterator();     // Catch: ClassCastException -> L232
    L23:
        if (r4.hasNext() == false) goto L32;
        Object r12 = r4.next();     // Catch: ClassCastException -> L232
        if ((r12 instanceof AutowiredObjectSerializer) == false) goto L23;
        AutowiredObjectSerializer r13 = (AutowiredObjectSerializer) r12;     // Catch: ClassCastException -> L232
        Iterator<Type> r14 = r13.getAutowiredFor().iterator();     // Catch: ClassCastException -> L232
    L29:
        if (r14.hasNext() == false) goto L23;
        put(r14.next(), r13);     // Catch: ClassCastException -> L232
    L32:
        r10 = get(r24);
    L33:
        Iterator<Module> r15 = this.modules.iterator();
    L35:
        if (r15.hasNext() == false) goto L40;
        r10 = r15.next().createSerializer(this, r24);
        if (r10 == null) goto L35;
        put(r24, r10);
        return r10;
    L40:
        if (r10 != null) goto L275;
        String r16 = r24.getName();
        if (Map.class.isAssignableFrom(r24) == false) goto L46;
        ObjectSerializer r2 = MapSerializer.instance;
    L44:
        put(r24, r2);
        r10 = r2;
    L229:
        if (r10 == null) goto L231;
        return r10;
    L231:
        return get(r24);
    L46:
        if (List.class.isAssignableFrom(r24) == false) goto L49;
        r2 = ListSerializer.instance;
        goto L44
    L49:
        if (Collection.class.isAssignableFrom(r24) == false) goto L52;
        r2 = CollectionCodec.instance;
        goto L44
    L52:
        if (Date.class.isAssignableFrom(r24) == false) goto L55;
        r2 = DateCodec.instance;
        goto L44
    L55:
        if (JSONAware.class.isAssignableFrom(r24) == false) goto L58;
        r2 = JSONAwareSerializer.instance;
        goto L44
    L58:
        if (JSONSerializable.class.isAssignableFrom(r24) == false) goto L61;
        r2 = JSONSerializableSerializer.instance;
        goto L44
    L61:
        if (JSONStreamAware.class.isAssignableFrom(r24) == true) goto L228;
        Class<?> r17 = null;
        Member r18 = null;
        r18 = null;
        r18 = null;
        if (r24.isEnum() == false) goto L85;
        Class r3 = (Class) JSON.getMixInAnnotations(r24);
        if (r3 == null) goto L68;
        Annotation r19 = TypeUtils.getAnnotation(r3, JSONType.class);
    L69:
        JSONType r20 = (JSONType) r19;
        if (r20 != null) goto L72;
    L74:
        if (r3 == null) goto L82;
        Member r21 = getEnumValueField(r3);
        if (r21 != null) goto L238;
    L83:
        if (r18 == null) goto L94;
        r2 = new EnumSerializer(r18);
    L94:
        r2 = getEnumSerializer();
        goto L44
    L238:
        if ((r21 instanceof Method) == false) goto L83;
        Method r22 = (Method) r21;     // Catch: Exception -> L81
        r18 = r24.getMethod(r22.getName(), r22.getParameterTypes());     // Catch: Exception -> L81
        goto L83
    L82:
        r18 = getEnumValueField(r24);
        goto L83
    L72:
        if (r20.serializeEnumAsJavaBean() == false) goto L74;
    L93:
        r2 = createJavaBeanSerializer(r24);
        goto L44
    L68:
        r19 = TypeUtils.getAnnotation(r24, JSONType.class);
        goto L69
    L85:
        Class<? super Object> r23 = r24.getSuperclass();
        if (r23 == null) goto L96;
        if (r23.isEnum() == false) goto L96;
        JSONType r26 = (JSONType) TypeUtils.getAnnotation(r23, JSONType.class);
        if (r26 == null) goto L94;
        if (r26.serializeEnumAsJavaBean() == false) goto L94;
    L96:
        if (r24.isArray() == false) goto L99;
        Class<?> r27 = r24.getComponentType();
        ObjectSerializer r28 = new ArraySerializer(r27, getObjectWriter(r27));
        put(r24, r28);
        r10 = r28;
        goto L229
    L99:
        if (Throwable.class.isAssignableFrom(r24) == false) goto L102;
        SerializeBeanInfo r29 = TypeUtils.buildBeanInfo(r24, null, this.propertyNamingStrategy);
        r29.features |= SerializerFeature.WriteClassName.mask;
        ObjectSerializer r30 = new JavaBeanSerializer(r29);
        put(r24, r30);
        r10 = r30;
        goto L229
    L102:
        if (TimeZone.class.isAssignableFrom(r24) == true) goto L228;
        if (Map.Entry.class.isAssignableFrom(r24) == true) goto L228;
        if (Appendable.class.isAssignableFrom(r24) == false) goto L110;
        r2 = AppendableSerializer.instance;
        goto L44
    L110:
        if (Charset.class.isAssignableFrom(r24) == false) goto L113;
    L125:
        r2 = ToStringSerializer.instance;
        goto L44
    L113:
        if (Enumeration.class.isAssignableFrom(r24) == false) goto L116;
        r2 = EnumerationSerializer.instance;
        goto L44
    L116:
        if (Calendar.class.isAssignableFrom(r24) == false) goto L118;
    L227:
        r2 = CalendarCodec.instance;
        goto L44
    L118:
        if (XMLGregorianCalendar.class.isAssignableFrom(r24) == true) goto L227;
        if (TypeUtils.isClob(r24) == false) goto L124;
        r2 = ClobSeriliazer.instance;
        goto L44
    L124:
        if (TypeUtils.isPath(r24) == true) goto L125;
        if (Iterator.class.isAssignableFrom(r24) == true) goto L228;
        if (Node.class.isAssignableFrom(r24) == true) goto L228;
        int r31 = 0;
        if (jdk8Error == true) goto L166;
        if (r16.startsWith("java.time.") == true) goto L237;
        if (r16.startsWith("java.util.Optional") == true) goto L237;
        if (r16.equals("java.util.concurrent.atomic.LongAdder") == true) goto L237;
        if (r16.equals("java.util.concurrent.atomic.DoubleAdder") == false) goto L166;
    L237:
        String[] r110 = {"java.time.LocalDateTime", "java.time.LocalDate", "java.time.LocalTime", "java.time.ZonedDateTime", "java.time.OffsetDateTime", "java.time.OffsetTime", "java.time.ZoneOffset", "java.time.ZoneRegion", "java.time.Period", "java.time.Duration", "java.time.Instant"};     // Catch: Throwable -> L164
        int r111 = 0;
    L144:
        if (r111 >= 11) goto L150;
        String r112 = r110[r111];     // Catch: Throwable -> L164
        if (r112.equals(r16) == true) goto L147;
        r111 = r111 + 1;     // Catch: Throwable -> L164
        goto L144
    L147:
        Type r32 = Class.forName(r112);     // Catch: Throwable -> L164
        ObjectSerializer r33 = Jdk8DateCodec.instance;     // Catch: Throwable -> L164
        put(r32, r33);     // Catch: Throwable -> L164
        return r33;
    L150:
        String[] r113 = {"java.util.Optional", "java.util.OptionalDouble", "java.util.OptionalInt", "java.util.OptionalLong"};     // Catch: Throwable -> L164
        int r114 = 0;
    L151:
        if (r114 >= 4) goto L157;
        String r115 = r113[r114];     // Catch: Throwable -> L164
        if (r115.equals(r16) == true) goto L154;
        r114 = r114 + 1;     // Catch: Throwable -> L164
        goto L151
    L154:
        Type r34 = Class.forName(r115);     // Catch: Throwable -> L164
        ObjectSerializer r35 = OptionalCodec.instance;     // Catch: Throwable -> L164
        put(r34, r35);     // Catch: Throwable -> L164
        return r35;
    L157:
        String[] r36 = {"java.util.concurrent.atomic.LongAdder", "java.util.concurrent.atomic.DoubleAdder"};     // Catch: Throwable -> L164
        int r116 = 0;
    L158:
        if (r116 >= 2) goto L166;
        String r117 = r36[r116];     // Catch: Throwable -> L164
        if (r117.equals(r16) == true) goto L161;
        r116 = r116 + 1;
        goto L158
    L161:
        Type r37 = Class.forName(r117);     // Catch: Throwable -> L164
        ObjectSerializer r38 = AdderSerializer.instance;     // Catch: Throwable -> L164
        put(r37, r38);     // Catch: Throwable -> L164
        return r38;
    L164:
        jdk8Error = true;
    L166:
        if (oracleJdbcError == true) goto L178;
        if (r16.startsWith("oracle.sql.") == false) goto L178;
        String[] r39 = {"oracle.sql.DATE", "oracle.sql.TIMESTAMP"};     // Catch: Throwable -> L176
        int r118 = 0;
    L170:
        if (r118 >= 2) goto L178;
        String r119 = r39[r118];     // Catch: Throwable -> L176
        if (r119.equals(r16) == true) goto L173;
        r118 = r118 + 1;
        goto L170
    L173:
        Type r40 = Class.forName(r119);     // Catch: Throwable -> L176
        r10 = DateCodec.instance;     // Catch: Throwable -> L176
        put(r40, r10);     // Catch: Throwable -> L176
        return r10;
    L176:
        oracleJdbcError = true;
    L178:
        if (jsonnullError == true) goto L185;
        if (r16.equals("net.sf.json.JSONNull") == false) goto L185;
        Type r41 = Class.forName("net.sf.json.JSONNull");     // Catch: ClassNotFoundException -> L183
        r10 = MiscCodec.instance;     // Catch: ClassNotFoundException -> L183
        put(r41, r10);     // Catch: ClassNotFoundException -> L183
        return r10;
    L183:
        jsonnullError = true;
    L185:
        if (jsonobjectError == true) goto L192;
        if (r16.equals("org.json.JSONObject") == false) goto L192;
        Type r42 = Class.forName("org.json.JSONObject");     // Catch: ClassNotFoundException -> L190
        r10 = JSONObjectCodec.instance;     // Catch: ClassNotFoundException -> L190
        put(r42, r10);     // Catch: ClassNotFoundException -> L190
        return r10;
    L190:
        jsonobjectError = true;
    L192:
        if ("java.nio.HeapByteBuffer".equals(r16) == false) goto L197;
        ObjectSerializer r43 = ByteBufferCodec.instance;
    L194:
        put(r24, r43);
        return r43;
    L197:
        if ("com.google.protobuf.Descriptors$FieldDescriptor".equals(r16) == false) goto L199;
        r43 = ToStringSerializer.instance;
        goto L194
    L199:
        Class<?>[] r44 = r24.getInterfaces();
        if (r44.length != 1) goto L206;
        if (r44[0].isAnnotation() == false) goto L206;
        put(r24, AnnotationSerializer.instance);
        return AnnotationSerializer.instance;
    L206:
        if (TypeUtils.isProxy(r24) == false) goto L209;
        r43 = getObjectWriter(r24.getSuperclass());
        goto L194
    L209:
        if (Proxy.isProxyClass(r24) == true) goto L211;
    L225:
        if (r25 == false) goto L229;
        r2 = createJavaBeanSerializer(r24);
        goto L44
    L211:
        if (r44.length != 2) goto L213;
        r17 = r44[1];
    L223:
        if (r17 == null) goto L225;
        r43 = getObjectWriter(r17);
        goto L194
    L213:
        int r45 = r44.length;
        Class<?> r46 = null;
    L214:
        if (r31 >= r45) goto L222;
        Class<?> r47 = r44[r31];
        if (r47.getName().startsWith("org.springframework.aop.") == true) goto L221;
        if (r46 != null) goto L223;
        r46 = r47;
    L221:
        r31 = r31 + 1;
        goto L214
    L222:
        r17 = r46;
    L228:
        r2 = MiscCodec.instance;
        goto L44
    L275:
        return r10;
    }

    public String getTypeKey() {
        return this.typeKey;
    }

    public boolean isAsmEnable() {
        return this.asm;
    }

    public void jsonCfg(Class<?> r4, SerializerFeature r5, boolean r6) {
        ObjectSerializer r0 = getObjectWriter(r4, false);
        if (r0 != null) goto L11;
        SerializeBeanInfo r1 = TypeUtils.buildBeanInfo(r4, null, this.propertyNamingStrategy);
        if (r6 == false) goto L7;
        int r7 = r1.features;
        int r8 = r5.mask | r7;
    L8:
        r1.features = r8;
        put(r4, createJavaBeanSerializer(r1));
        return;
    L7:
        int r9 = r1.features;
        r8 = (~r5.mask) & r9;
        goto L8
    L11:
        if ((r0 instanceof JavaBeanSerializer) == false) goto L23;
        SerializeBeanInfo r2 = ((JavaBeanSerializer) r0).beanInfo;
        int r3 = r2.features;
        int r10 = r5.mask;
        if (r6 == false) goto L15;
        int r11 = r10 | r3;
    L16:
        r2.features = r11;
        if (r3 != r2.features) goto L20;
        return;
    L20:
        if (r0.getClass() == JavaBeanSerializer.class) goto L24;
        put(r4, createJavaBeanSerializer(r2));
        return;
    L24:
        return;
    L15:
        r11 = (~r10) & r3;
        goto L16
    }

    public boolean put(Object r1, Object r2) {
        return put((Type) r1, (ObjectSerializer) r2);
    }

    public boolean put(Type r4, ObjectSerializer r5) {
        Type r0 = JSON.getMixInAnnotations(r4);
        if (r0 == null) goto L10;
        IdentityHashMap<Type, ObjectSerializer> r1 = this.mixInSerializers.get(r4);
        if (r1 != null) goto L8;
        r1 = new IdentityHashMap(4);
        this.mixInSerializers.put(r4, r1);
    L8:
        return r1.put(r0, r5);
    L10:
        return this.serializers.put(r4, r5);
    }

    public void register(Module r2) {
        this.modules.add(r2);
    }

    public void setAsmEnable(boolean r2) {
        if (ASMUtils.IS_ANDROID == false) goto L5;
        return;
    L5:
        this.asm = r2;
    }

    public void setPropertyNamingStrategy(PropertyNamingStrategy r1) {
        this.propertyNamingStrategy = r1;
    }

    public void setTypeKey(String r1) {
        this.typeKey = r1;
    }
}
