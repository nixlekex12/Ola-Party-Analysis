package com.tradplus.ads.common.serialization.util;

import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.framework.common.ExceptionCode;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONArray;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.JSONObject;
import com.tradplus.ads.common.serialization.JSONPObject;
import com.tradplus.ads.common.serialization.PropertyNamingStrategy;
import com.tradplus.ads.common.serialization.annotation.JSONField;
import com.tradplus.ads.common.serialization.annotation.JSONType;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.serialization.parser.JSONScanner;
import com.tradplus.ads.common.serialization.parser.ParserConfig;
import com.tradplus.ads.common.serialization.parser.deserializer.EnumDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.JavaBeanDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import com.tradplus.ads.common.serialization.serializer.CalendarCodec;
import com.tradplus.ads.common.serialization.serializer.SerializeBeanInfo;
import com.tradplus.ads.common.serialization.serializer.SerializerFeature;
import java.io.InputStream;
import java.io.Reader;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.AccessControlException;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.reflect.KParameter;
import kotlin.reflect.g;

/* JADX INFO: loaded from: classes4.dex */
public class TypeUtils {
    private static final Pattern NUMBER_WITH_TRAILING_ZEROS_PATTERN = null;
    private static volatile boolean classXmlAccessorType_error;
    private static volatile Class class_Clob;
    private static volatile boolean class_Clob_error;
    private static Class<? extends Annotation> class_JacksonCreator;
    private static boolean class_JacksonCreator_error;
    private static Class<? extends Annotation> class_ManyToMany;
    private static boolean class_ManyToMany_error;
    private static Class<? extends Annotation> class_OneToMany;
    private static boolean class_OneToMany_error;
    private static volatile Class class_XmlAccessType;
    private static volatile Class class_XmlAccessorType;
    private static Class class_deque;
    public static boolean compatibleWithFieldName;
    public static boolean compatibleWithJavaBean;
    private static volatile Field field_XmlAccessType_FIELD;
    private static volatile Object field_XmlAccessType_FIELD_VALUE;
    private static volatile Map<Class, String[]> kotlinIgnores;
    private static volatile boolean kotlinIgnores_error;
    private static volatile boolean kotlin_class_klass_error;
    private static volatile boolean kotlin_error;
    private static volatile Constructor kotlin_kclass_constructor;
    private static volatile Method kotlin_kclass_getConstructors;
    private static volatile Method kotlin_kfunction_getParameters;
    private static volatile Method kotlin_kparameter_getName;
    private static volatile Class kotlin_metadata;
    private static volatile boolean kotlin_metadata_error;
    private static ConcurrentMap<String, Class<?>> mappings;
    private static Method method_HibernateIsInitialized;
    private static boolean method_HibernateIsInitialized_error;
    private static volatile Method method_XmlAccessorType_value;
    private static Class<?> optionalClass;
    private static boolean optionalClassInited;
    private static Method oracleDateMethod;
    private static boolean oracleDateMethodInited;
    private static Method oracleTimestampMethod;
    private static boolean oracleTimestampMethodInited;
    private static Class<?> pathClass;
    private static boolean pathClass_error;
    private static boolean setAccessibleEnable;
    private static Class<? extends Annotation> transientClass;
    private static boolean transientClassInited;

    static {
        NUMBER_WITH_TRAILING_ZEROS_PATTERN = Pattern.compile("\\.0*$");
        compatibleWithJavaBean = false;
        compatibleWithFieldName = false;
        setAccessibleEnable = true;
        oracleTimestampMethodInited = false;
        oracleDateMethodInited = false;
        optionalClassInited = false;
        transientClassInited = false;
        class_OneToMany = null;
        class_OneToMany_error = false;
        class_ManyToMany = null;
        class_ManyToMany_error = false;
        method_HibernateIsInitialized = null;
        method_HibernateIsInitialized_error = false;
        mappings = new ConcurrentHashMap(256, 0.75f, 1);
        pathClass_error = false;
        class_JacksonCreator = null;
        class_JacksonCreator_error = false;
        class_Clob = null;
        class_Clob_error = false;
        class_XmlAccessType = null;
        class_XmlAccessorType = null;
        classXmlAccessorType_error = false;
        method_XmlAccessorType_value = null;
        field_XmlAccessType_FIELD = null;
        field_XmlAccessType_FIELD_VALUE = null;
        class_deque = null;
        compatibleWithJavaBean = "true".equals(IOUtils.getStringProperty("fastjson.compatibleWithJavaBean"));     // Catch: Throwable -> L5
        compatibleWithFieldName = "true".equals(IOUtils.getStringProperty("fastjson.compatibleWithFieldName"));     // Catch: Throwable -> L5
    L13:
        class_deque = Class.forName("java.util.Deque");     // Catch: Throwable -> L9
    L11:
        addBaseClassMappings();
        return;
    L9:
        th = move-exception;
        th.printStackTrace();
    L5:
        th = move-exception;
        th.printStackTrace();
        goto L13
    }

    public TypeUtils() {
    }

    private static void addBaseClassMappings() {
        mappings.put("byte", Byte.TYPE);
        mappings.put("short", Short.TYPE);
        mappings.put("int", Integer.TYPE);
        mappings.put("long", Long.TYPE);
        mappings.put("float", Float.TYPE);
        mappings.put("double", Double.TYPE);
        mappings.put("boolean", Boolean.TYPE);
        mappings.put("char", Character.TYPE);
        mappings.put("[byte", byte[].class);
        mappings.put("[short", short[].class);
        mappings.put("[int", int[].class);
        mappings.put("[long", long[].class);
        mappings.put("[float", float[].class);
        mappings.put("[double", double[].class);
        mappings.put("[boolean", boolean[].class);
        mappings.put("[char", char[].class);
        mappings.put("[B", byte[].class);
        mappings.put("[S", short[].class);
        mappings.put("[I", int[].class);
        mappings.put("[J", long[].class);
        mappings.put("[F", float[].class);
        mappings.put("[D", double[].class);
        mappings.put("[C", char[].class);
        mappings.put("[Z", boolean[].class);
        int r3 = 0;
        Class<?>[] r1 = {Object.class, Cloneable.class, loadClass("java.lang.AutoCloseable"), Exception.class, RuntimeException.class, IllegalAccessError.class, IllegalAccessException.class, IllegalArgumentException.class, IllegalMonitorStateException.class, IllegalStateException.class, IllegalThreadStateException.class, IndexOutOfBoundsException.class, InstantiationError.class, InstantiationException.class, InternalError.class, InterruptedException.class, LinkageError.class, NegativeArraySizeException.class, NoClassDefFoundError.class, NoSuchFieldError.class, NoSuchFieldException.class, NoSuchMethodError.class, NoSuchMethodException.class, NullPointerException.class, NumberFormatException.class, OutOfMemoryError.class, SecurityException.class, StackOverflowError.class, StringIndexOutOfBoundsException.class, TypeNotPresentException.class, VerifyError.class, StackTraceElement.class, HashMap.class, Hashtable.class, TreeMap.class, IdentityHashMap.class, WeakHashMap.class, LinkedHashMap.class, HashSet.class, LinkedHashSet.class, TreeSet.class, ArrayList.class, TimeUnit.class, ConcurrentHashMap.class, AtomicInteger.class, AtomicLong.class, Collections.EMPTY_MAP.getClass(), Boolean.class, Character.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class, Number.class, String.class, BigDecimal.class, BigInteger.class, BitSet.class, Calendar.class, Date.class, Locale.class, UUID.class, Time.class, java.sql.Date.class, Timestamp.class, SimpleDateFormat.class, JSONObject.class, JSONPObject.class, JSONArray.class};
    L3:
        if (r3 >= 71) goto L9;
        Class<?> r2 = r1[r3];
        if (r2 == null) goto L8;
        mappings.put(r2.getName(), r2);
    L8:
        r3 = r3 + 1;
        goto L3
    }

    public static void addMapping(String r1, Class<?> r2) {
        mappings.put(r1, r2);
    }

    public static SerializeBeanInfo buildBeanInfo(Class<?> r1, Map<String, String> r2, PropertyNamingStrategy r3) {
        return buildBeanInfo(r1, r2, r3, false);
    }

    public static SerializeBeanInfo buildBeanInfo(Class<?> r16, Map<String, String> r17, PropertyNamingStrategy r18, boolean r19) {
        JSONType r8 = (JSONType) getAnnotation(r16, JSONType.class);
        if (r8 == null) goto L35;
        String[] r2 = r8.orders();
        String r3 = r8.typeName();
        if (r3.length() != 0) goto L7;
        r3 = null;
    L7:
        PropertyNamingStrategy r4 = r8.naming();
        if (r4 != PropertyNamingStrategy.CamelCase) goto L11;
        r4 = r18;
    L11:
        int r5 = SerializerFeature.of(r8.serialzeFeatures());
        Class<? super Object> r9 = r16.getSuperclass();
        String r10 = null;
    L12:
        if (r9 == null) goto L22;
        if (r9 == Object.class) goto L22;
        JSONType r11 = (JSONType) getAnnotation(r9, JSONType.class);
        if (r11 == null) goto L22;
        r10 = r11.typeKey();
        if (r10.length() != 0) goto L22;
        r9 = r9.getSuperclass();
    L22:
        Class<?>[] r12 = r16.getInterfaces();
        int r13 = r12.length;
        int r14 = 0;
    L23:
        if (r14 >= r13) goto L30;
        JSONType r15 = (JSONType) getAnnotation(r12[r14], JSONType.class);
        if (r15 == null) goto L29;
        r10 = r15.typeKey();
        if (r10.length() != 0) goto L30;
    L29:
        r14 = r14 + 1;
    L30:
        if (r10 != null) goto L32;
    L34:
        String[] r20 = r2;
        PropertyNamingStrategy r110 = r4;
        int r111 = r5;
        String r112 = r10;
        String r113 = r3;
    L36:
        HashMap r114 = new HashMap();
        ParserConfig.parserAllFieldToCache(r16, r114);
        if (r19 == false) goto L39;
        List<FieldInfo> r0 = computeGettersWithFieldBase(r16, r17, false, r110);
    L40:
        FieldInfo[] r115 = new FieldInfo[r0.size()];
        r0.toArray(r115);
        if (r20 != null) goto L43;
    L47:
        ArrayList r1 = new ArrayList(r0);
        Collections.sort(r1);
        List<FieldInfo> r6 = r1;
    L48:
        FieldInfo[] r7 = new FieldInfo[r6.size()];
        r6.toArray(r7);
        if (Arrays.equals(r7, r115) == false) goto L51;
        FieldInfo[] r21 = r115;
    L53:
        return new SerializeBeanInfo(r16, r8, r113, r112, r111, r115, r21);
    L51:
        r21 = r7;
        goto L53
    L43:
        if (r20.length == 0) goto L47;
        if (r19 == false) goto L46;
        r6 = computeGettersWithFieldBase(r16, r17, true, r110);
        goto L48
    L46:
        r6 = computeGetters(r16, r8, r17, r114, true, r110);
        goto L48
    L39:
        r0 = computeGetters(r16, r8, r17, r114, false, r110);
        goto L40
    L32:
        if (r10.length() != 0) goto L34;
        r112 = null;
        r20 = r2;
        r113 = r3;
        r110 = r4;
        r111 = r5;
        goto L36
    L35:
        r110 = r18;
        r20 = null;
        r113 = null;
        r112 = null;
        r111 = 0;
        goto L36
    }

    public static byte byteValue(BigDecimal r2) {
        if (r2 != null) goto L5;
        return 0;
    L5:
        int r0 = r2.scale();
        if (r0 < (-100)) goto L12;
        if (r0 > 100) goto L12;
        return r2.byteValue();
    L12:
        return r2.byteValueExact();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T cast(Object r5, Class<T> r6, ParserConfig r7) {
        int r1 = 0;
        if (r5 == 0) goto L5;
        if (r6 == null) goto L198;
        if (r6 != r5.getClass()) goto L38;
        return r5;
    L38:
        if ((r5 instanceof Map) == false) goto L50;
        if (r6 != Map.class) goto L42;
        return r5;
    L42:
        Map r0 = (Map) r5;
        if (r6 != Object.class) goto L48;
        if (r0.containsKey(JSON.DEFAULT_TYPE_KEY) == true) goto L48;
        return r5;
    L48:
        return (T) castToJavaBean(r0, r6, r7);
    L50:
        if (r6.isArray() == false) goto L63;
        if ((r5 instanceof Collection) == false) goto L59;
        Collection r8 = (Collection) r5;
        T r2 = (T) Array.newInstance(r6.getComponentType(), r8.size());
        Iterator r9 = r8.iterator();
    L55:
        if (r9.hasNext() == false) goto L57;
        Array.set(r2, r1, cast(r9.next(), r6.getComponentType(), r7));
        r1 = r1 + 1;
        goto L55
    L57:
        return r2;
    L59:
        if (r6 != byte[].class) goto L63;
        return (T) castToBytes(r5);
    L63:
        if (r6.isAssignableFrom(r5.getClass()) == false) goto L66;
        return r5;
    L66:
        if (r6 == Boolean.TYPE) goto L196;
        if (r6 == Boolean.class) goto L196;
        if (r6 == Byte.TYPE) goto L194;
        if (r6 == Byte.class) goto L194;
        if (r6 == Character.TYPE) goto L192;
        if (r6 == Character.class) goto L192;
        if (r6 == Short.TYPE) goto L190;
        if (r6 == Short.class) goto L190;
        if (r6 == Integer.TYPE) goto L188;
        if (r6 == Integer.class) goto L188;
        if (r6 == Long.TYPE) goto L186;
        if (r6 == Long.class) goto L186;
        if (r6 == Float.TYPE) goto L184;
        if (r6 == Float.class) goto L184;
        if (r6 == Double.TYPE) goto L182;
        if (r6 == Double.class) goto L182;
        if (r6 != String.class) goto L110;
        return (T) castToString(r5);
    L110:
        if (r6 != BigDecimal.class) goto L114;
        return (T) castToBigDecimal(r5);
    L114:
        if (r6 != BigInteger.class) goto L118;
        return (T) castToBigInteger(r5);
    L118:
        if (r6 != Date.class) goto L122;
        return (T) castToDate(r5);
    L122:
        if (r6 != java.sql.Date.class) goto L126;
        return (T) castToSqlDate(r5);
    L126:
        if (r6 != Time.class) goto L130;
        return (T) castToSqlTime(r5);
    L130:
        if (r6 != Timestamp.class) goto L134;
        return (T) castToTimestamp(r5);
    L134:
        if (r6.isEnum() == false) goto L138;
        return (T) castToEnum(r5, r6, r7);
    L138:
        if (Calendar.class.isAssignableFrom(r6) == false) goto L149;
        Date r10 = castToDate(r5);
        if (r6 != Calendar.class) goto L199;
        Object r11 = (T) Calendar.getInstance(JSON.defaultTimeZone, JSON.defaultLocale);
    L144:
        ((Calendar) r11).setTime(r10);
        return (T) r11;
    L199:
        r11 = (T) ((Calendar) r6.newInstance());
    L146:
        e = move-exception;
        throw new JSONException("can not cast to : " + r6.getName(), e);
    L149:
        String r3 = r6.getName();
        if (r3.equals("javax.xml.datatype.XMLGregorianCalendar") == false) goto L154;
        Date r12 = castToDate(r5);
        Calendar r13 = Calendar.getInstance(JSON.defaultTimeZone, JSON.defaultLocale);
        r13.setTime(r12);
        return (T) CalendarCodec.instance.createXMLGregorianCalendar(r13);
    L154:
        if ((r5 instanceof String) == false) goto L176;
        String r4 = (String) r5;
        if (r4.length() != 0) goto L158;
    L174:
        return null;
    L158:
        if ("null".equals(r4) == true) goto L174;
        if ("NULL".equals(r4) == true) goto L174;
        if (r6 != Currency.class) goto L167;
        return (T) Currency.getInstance(r4);
    L167:
        if (r6 != Locale.class) goto L171;
        return (T) toLocale(r4);
    L171:
        if (r3.startsWith("java.time.") == false) goto L176;
        return (T) JSON.parseObject(JSON.toJSONString(r4), r6);
    L176:
        if (r7.get(r6) == null) goto L180;
        return (T) JSON.parseObject(JSON.toJSONString(r5), r6);
    L180:
        throw new JSONException("can not cast to : " + r6.getName());
    L182:
        return (T) castToDouble(r5);
    L184:
        return (T) castToFloat(r5);
    L186:
        return (T) castToLong(r5);
    L188:
        return (T) castToInt(r5);
    L190:
        return (T) castToShort(r5);
    L192:
        return (T) castToChar(r5);
    L194:
        return (T) castToByte(r5);
    L196:
        return (T) castToBoolean(r5);
    L198:
        throw new IllegalArgumentException("clazz is null");
    L5:
        if (r6 != Integer.TYPE) goto L9;
        return (T) 0;
    L9:
        if (r6 != Long.TYPE) goto L13;
        return (T) 0L;
    L13:
        if (r6 != Short.TYPE) goto L17;
        return (T) (short) 0;
    L17:
        if (r6 != Byte.TYPE) goto L21;
        return (T) (byte) 0;
    L21:
        if (r6 != Float.TYPE) goto L25;
        return (T) Float.valueOf(0.0f);
    L25:
        if (r6 != Double.TYPE) goto L29;
        return (T) Double.valueOf(0.0d);
    L29:
        if (r6 == Boolean.TYPE) goto L31;
        return null;
    L31:
        return (T) Boolean.FALSE;
    }

    /* JADX WARN: Type inference failed for: r6v13, types: [T, java.util.Map$Entry] */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v9, types: [T, java.util.HashMap, java.util.Map] */
    public static <T> T cast(Object r6, ParameterizedType r7, ParserConfig r8) {
        Type r0 = r7.getRawType();
        if (r0 != List.class) goto L5;
    L6:
        Type r1 = r7.getActualTypeArguments()[0];
        if ((r6 instanceof List) == false) goto L22;
        List r9 = (List) r6;
        ?? r10 = (T) new ArrayList(r9.size());
        int r2 = 0;
    L10:
        if (r2 >= r9.size()) goto L20;
        Object r3 = r9.get(r2);
        if ((r1 instanceof Class) == false) goto L18;
        if (r3 != null) goto L15;
    L17:
        Object r4 = cast(r3, (Class) r1, r8);
    L19:
        r10.add(r4);
        r2 = r2 + 1;
        goto L10
    L15:
        if (r3.getClass() != JSONObject.class) goto L17;
        r4 = ((JSONObject) r3).toJavaObject((Class) r1, r8, 0);
        goto L19
    L18:
        r4 = cast(r3, r1, r8);
        goto L19
    L20:
        return r10;
    L22:
        if (r0 != Set.class) goto L24;
    L33:
        Type r5 = r7.getActualTypeArguments()[0];
        if ((r6 instanceof Iterable) == true) goto L36;
    L59:
        if (r0 != Map.class) goto L61;
    L62:
        Type r11 = r7.getActualTypeArguments()[0];
        Type r12 = r7.getActualTypeArguments()[1];
        if ((r6 instanceof Map) == false) goto L70;
        ?? r13 = (T) new HashMap();
        Iterator r14 = ((Map) r6).entrySet().iterator();
    L66:
        if (r14.hasNext() == false) goto L68;
        Map.Entry r15 = (Map.Entry) r14.next();
        r13.put(cast(r15.getKey(), r11, r8), cast(r15.getValue(), r12, r8));
        goto L66
    L68:
        return r13;
    L70:
        if ((r6 instanceof String) == true) goto L72;
    L74:
        Type[] r16 = r7.getActualTypeArguments();
        if (r16.length != 1) goto L81;
        if ((r7.getActualTypeArguments()[0] instanceof WildcardType) == false) goto L81;
        return (T) cast(r6, r0, r8);
    L81:
        if (r0 != Map.Entry.class) goto L93;
        if ((r6 instanceof Map) == false) goto L93;
        Map r17 = (Map) r6;
        if (r17.size() != 1) goto L93;
        ?? r18 = (T) ((Map.Entry) r17.entrySet().iterator().next());
        Object r19 = r18.getValue();
        if (r16.length == 2) goto L89;
    L91:
        return r18;
    L89:
        if ((r19 instanceof Map) == false) goto L91;
        r18.setValue(cast(r19, r16[1], r8));
    L93:
        if ((r0 instanceof Class) == false) goto L101;
        if (r8 != null) goto L96;
        r8 = ParserConfig.global;
    L96:
        ObjectDeserializer r20 = r8.getDeserializer(r0);
        if (r20 == null) goto L101;
        return (T) r20.deserialze(new DefaultJSONParser(JSON.toJSONString(r6), r8), r7, null);
    L101:
        throw new JSONException("can not cast to : " + r7);
    L72:
        if (((String) r6).length() != 0) goto L74;
        return null;
    L61:
        if (r0 != HashMap.class) goto L70;
    L36:
        if (r0 != Set.class) goto L38;
    L44:
        T r21 = (T) new HashSet();
    L45:
        Iterator<T> r22 = ((Iterable) r6).iterator();
    L47:
        if (r22.hasNext() == false) goto L57;
        T r23 = r22.next();
        if ((r5 instanceof Class) == false) goto L55;
        if (r23 != null) goto L52;
    L54:
        Object r24 = cast(r23, (Class) r5, r8);
    L56:
        ((Collection) r21).add(r24);
        goto L47
    L52:
        if (r23.getClass() != JSONObject.class) goto L54;
        r24 = ((JSONObject) r23).toJavaObject((Class) r5, r8, 0);
        goto L56
    L55:
        r24 = cast(r23, r5, r8);
        goto L56
    L57:
        return r21;
    L38:
        if (r0 == HashSet.class) goto L44;
        if (r0 != TreeSet.class) goto L43;
        r21 = (T) new TreeSet();
        goto L45
    L43:
        r21 = (T) new ArrayList();
        goto L45
    L24:
        if (r0 == HashSet.class) goto L33;
        if (r0 == TreeSet.class) goto L33;
        if (r0 == Collection.class) goto L33;
        if (r0 == List.class) goto L33;
        if (r0 != ArrayList.class) goto L59;
    L5:
        if (r0 != ArrayList.class) goto L22;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T cast(Object r2, Type r3, ParserConfig r4) {
        if (r2 != 0) goto L6;
        return null;
    L6:
        if ((r3 instanceof Class) == false) goto L10;
        return (T) cast(r2, (Class) r3, r4);
    L10:
        if ((r3 instanceof ParameterizedType) == false) goto L14;
        return (T) cast(r2, (ParameterizedType) r3, r4);
    L14:
        if ((r2 instanceof String) == false) goto L23;
        String r5 = (String) r2;
        if (r5.length() != 0) goto L18;
    L21:
        return null;
    L18:
        if ("null".equals(r5) == true) goto L21;
        if ("NULL".equals(r5) == true) goto L21;
    L23:
        if ((r3 instanceof TypeVariable) == false) goto L26;
        return r2;
    L26:
        throw new JSONException("can not cast to : " + r3);
    }

    public static BigDecimal castToBigDecimal(Object r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if ((r4 instanceof Float) == false) goto L13;
        Float r1 = (Float) r4;
        if (Float.isNaN(r1.floatValue()) == false) goto L10;
    L11:
        return null;
    L10:
        if (Float.isInfinite(r1.floatValue()) == true) goto L11;
    L32:
        String r5 = r4.toString();
        if (r5.length() != 0) goto L35;
    L43:
        return null;
    L35:
        if (r5.equalsIgnoreCase("null") == true) goto L43;
        if (r5.length() > 65535) goto L42;
        return new BigDecimal(r5);
    L42:
        throw new JSONException("decimal overflow");
    L13:
        if ((r4 instanceof Double) == false) goto L20;
        Double r2 = (Double) r4;
        if (Double.isNaN(r2.doubleValue()) == false) goto L17;
    L18:
        return null;
    L17:
        if (Double.isInfinite(r2.doubleValue()) == false) goto L32;
    L20:
        if ((r4 instanceof BigDecimal) == false) goto L24;
        return (BigDecimal) r4;
    L24:
        if ((r4 instanceof BigInteger) == false) goto L28;
        return new BigDecimal((BigInteger) r4);
    L28:
        if ((r4 instanceof Map) == false) goto L32;
        if (((Map) r4).size() != 0) goto L32;
        return null;
    }

    public static BigInteger castToBigInteger(Object r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if ((r4 instanceof Float) == false) goto L17;
        Float r5 = (Float) r4;
        if (Float.isNaN(r5.floatValue()) == false) goto L10;
    L15:
        return null;
    L10:
        if (Float.isInfinite(r5.floatValue()) == true) goto L15;
        long r0 = r5.longValue();
    L14:
        return BigInteger.valueOf(r0);
    L17:
        if ((r4 instanceof Double) == false) goto L26;
        Double r6 = (Double) r4;
        if (Double.isNaN(r6.doubleValue()) == false) goto L21;
    L24:
        return null;
    L21:
        if (Double.isInfinite(r6.doubleValue()) == true) goto L24;
        r0 = r6.longValue();
        goto L14
    L26:
        if ((r4 instanceof BigInteger) == false) goto L30;
        return (BigInteger) r4;
    L30:
        if ((r4 instanceof BigDecimal) == false) goto L37;
        BigDecimal r1 = (BigDecimal) r4;
        int r2 = r1.scale();
        if (r2 <= (-1000)) goto L37;
        if (r2 >= 1000) goto L37;
        return r1.toBigInteger();
    L37:
        String r7 = r4.toString();
        if (r7.length() != 0) goto L40;
    L48:
        return null;
    L40:
        if (r7.equalsIgnoreCase("null") == true) goto L48;
        if (r7.length() > 65535) goto L47;
        return new BigInteger(r7);
    L47:
        throw new JSONException("decimal overflow");
    }

    public static Boolean castToBoolean(Object r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if ((r4 instanceof Boolean) == true) goto L8;
        boolean r2 = false;
        if ((r4 instanceof BigDecimal) == false) goto L17;
        if (intValue((BigDecimal) r4) != 1) goto L15;
        r2 = true;
    L15:
        return Boolean.valueOf(r2);
    L17:
        if ((r4 instanceof Number) == false) goto L24;
        if (((Number) r4).intValue() != 1) goto L22;
        r2 = true;
    L22:
        return Boolean.valueOf(r2);
    L24:
        if ((r4 instanceof String) == false) goto L61;
        String r1 = (String) r4;
        if (r1.length() != 0) goto L28;
    L59:
        return null;
    L28:
        if ("null".equals(r1) == true) goto L59;
        if ("NULL".equals(r1) == true) goto L59;
        if ("true".equalsIgnoreCase(r1) == true) goto L58;
        if ("1".equals(r1) == true) goto L58;
        if ("false".equalsIgnoreCase(r1) == true) goto L56;
        if ("0".equals(r1) == true) goto L56;
        if ("Y".equalsIgnoreCase(r1) == true) goto L54;
        if ("T".equals(r1) == true) goto L54;
        if ("F".equalsIgnoreCase(r1) == true) goto L52;
        if ("N".equals(r1) == false) goto L61;
    L52:
        return Boolean.FALSE;
    L54:
        return Boolean.TRUE;
    L56:
        return Boolean.FALSE;
    L58:
        return Boolean.TRUE;
    L61:
        throw new JSONException("can not cast to boolean, value : " + r4);
    L8:
        return (Boolean) r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Byte castToByte(Object r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if ((r3 instanceof BigDecimal) == false) goto L11;
        byte r4 = byteValue((BigDecimal) r3);
    L9:
        return Byte.valueOf(r4);
    L11:
        if ((r3 instanceof Number) == false) goto L14;
        r4 = ((Number) r3).byteValue();
        goto L9
    L14:
        if ((r3 instanceof String) == false) goto L25;
        String r5 = (String) r3;
        if (r5.length() != 0) goto L18;
    L23:
        return null;
    L18:
        if ("null".equals(r5) == true) goto L23;
        if ("NULL".equals(r5) == true) goto L23;
        r4 = Byte.parseByte(r5);
        goto L9
    L25:
        if ((r3 instanceof Boolean) == false) goto L28;
        r4 = ((Boolean) r3).booleanValue();
        goto L9
    L28:
        throw new JSONException("can not cast to byte, value : " + r3);
    }

    public static byte[] castToBytes(Object r3) {
        if ((r3 instanceof byte[]) == false) goto L7;
        return (byte[]) r3;
    L7:
        if ((r3 instanceof String) == false) goto L11;
        return IOUtils.ddb((String) r3);
    L11:
        throw new JSONException("can not cast to byte[], value : " + r3);
    }

    public static Character castToChar(Object r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if ((r4 instanceof Character) == false) goto L10;
        return (Character) r4;
    L10:
        if ((r4 instanceof String) == false) goto L21;
        String r1 = (String) r4;
        if (r1.length() != 0) goto L15;
        return null;
    L15:
        if (r1.length() != 1) goto L19;
        return Character.valueOf(r1.charAt(0));
    L19:
        throw new JSONException("can not cast to char, value : " + r4);
    L21:
        throw new JSONException("can not cast to char, value : " + r4);
    }

    public static Date castToDate(Object r1) {
        return castToDate(r1, null);
    }

    public static Date castToDate(Object r8, String r9) {
        if (r8 != null) goto L6;
        return null;
    L6:
        if ((r8 instanceof Date) == false) goto L10;
        return (Date) r8;
    L10:
        if ((r8 instanceof Calendar) == false) goto L14;
        return ((Calendar) r8).getTime();
    L14:
        if ((r8 instanceof BigDecimal) == false) goto L18;
        return new Date(longValue((BigDecimal) r8));
    L18:
        if ((r8 instanceof Number) == false) goto L25;
        long r0 = ((Number) r8).longValue();
        if ("unixtime".equals(r9) == false) goto L23;
        r0 = r0 * 1000;
    L23:
        return new Date(r0);
    L25:
        if ((r8 instanceof String) == false) goto L83;
        String r1 = (String) r8;
        JSONScanner r6 = new JSONScanner(r1);
    L80:
        th = move-exception;
        r6.close();
        throw th;
    L28:
        if (r6.scanISO8601DateIfMatch(false) == false) goto L32;
        Date r10 = r6.getCalendar().getTime();     // Catch: Throwable -> L80
        r6.close();
        return r10;
    L32:
        r6.close();
        if (r1.startsWith("/Date(") == false) goto L38;
        if (r1.endsWith(")/") == false) goto L38;
        r1 = r1.substring(6, r1.length() - 2);
    L38:
        if (r1.indexOf(45) <= 0) goto L40;
    L47:
        if (r9 == null) goto L49;
    L75:
        SimpleDateFormat r11 = new SimpleDateFormat(r9, JSON.defaultLocale);
        r11.setTimeZone(JSON.defaultTimeZone);
        return r11.parse(r1);
    L79:
        throw new JSONException("can not cast to Date, value : " + r1);
    L49:
        if (r1.length() != JSON.DEFFAULT_DATE_FORMAT.length()) goto L51;
    L74:
        r9 = JSON.DEFFAULT_DATE_FORMAT;
        goto L75
    L51:
        if (r1.length() != 22) goto L56;
        if (JSON.DEFFAULT_DATE_FORMAT.equals("yyyyMMddHHmmssSSSZ") == true) goto L74;
    L56:
        if (r1.length() != 10) goto L59;
        r9 = "yyyy-MM-dd";
        goto L75
    L59:
        if (r1.length() != 19) goto L62;
        r9 = "yyyy-MM-dd HH:mm:ss";
        goto L75
    L62:
        if (r1.length() != 29) goto L69;
        if (r1.charAt(26) != ':') goto L69;
        if (r1.charAt(28) != '0') goto L69;
        r9 = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX";
    L69:
        if (r1.length() == 23) goto L71;
    L73:
        r9 = "yyyy-MM-dd HH:mm:ss.SSS";
        goto L75
    L71:
        if (r1.charAt(19) != ',') goto L73;
        r9 = "yyyy-MM-dd HH:mm:ss,SSS";
        goto L75
    L40:
        if (r1.indexOf(43) > 0) goto L47;
        if (r9 != null) goto L47;
        if (r1.length() != 0) goto L46;
        return null;
    L46:
        long r2 = Long.parseLong(r1);
    L85:
        if (r2 != (-1)) goto L125;
        Class<?> r12 = r8.getClass();
        if ("oracle.sql.TIMESTAMP".equals(r12.getName()) == false) goto L105;
        if (oracleTimestampMethod == null) goto L91;
    L134:
        return (Date) oracleTimestampMethod.invoke(r8, new Object[0]);
    L101:
        e = move-exception;
        throw new JSONException("can not cast oracle.sql.TIMESTAMP to Date", e);
    L91:
        if (oracleTimestampMethodInited == true) goto L134;
        oracleTimestampMethod = r12.getMethod("toJdbc", new Class[0]);     // Catch: Throwable -> L94 NoSuchMethodException -> L126
    L94:
        th = move-exception;
        oracleTimestampMethodInited = true;
        throw th;
    L97:
        oracleTimestampMethodInited = true;
        goto L134
    L105:
        if ("oracle.sql.DATE".equals(r12.getName()) == false) goto L123;
        if (oracleDateMethod == null) goto L109;
    L130:
        return (Date) oracleDateMethod.invoke(r8, new Object[0]);
    L119:
        e = move-exception;
        throw new JSONException("can not cast oracle.sql.DATE to Date", e);
    L109:
        if (oracleDateMethodInited == true) goto L130;
        oracleDateMethod = r12.getMethod("toJdbc", new Class[0]);     // Catch: Throwable -> L112 NoSuchMethodException -> L127
    L112:
        th = move-exception;
        oracleDateMethodInited = true;
        throw th;
    L115:
        oracleDateMethodInited = true;
        goto L130
    L123:
        throw new JSONException("can not cast to Date, value : " + r8);
    L125:
        return new Date(r2);
    L83:
        r2 = -1;
        goto L85
    }

    public static Double castToDouble(Object r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if ((r3 instanceof Number) == false) goto L11;
        double r0 = ((Number) r3).doubleValue();
    L9:
        return Double.valueOf(r0);
    L11:
        if ((r3 instanceof String) == false) goto L25;
        String r4 = r3.toString();
        if (r4.length() != 0) goto L15;
    L23:
        return null;
    L15:
        if ("null".equals(r4) == true) goto L23;
        if ("NULL".equals(r4) == true) goto L23;
        if (r4.indexOf(44) == (-1)) goto L22;
        r4 = r4.replaceAll(",", "");
    L22:
        r0 = Double.parseDouble(r4);
        goto L9
    L25:
        if ((r3 instanceof Boolean) == false) goto L33;
        if (((Boolean) r3).booleanValue() == false) goto L29;
        double r1 = 1.0d;
    L31:
        return Double.valueOf(r1);
    L29:
        r1 = 0.0d;
        goto L31
    L33:
        throw new JSONException("can not cast to double, value : " + r3);
    }

    public static <T> T castToEnum(Object r3, Class<T> r4, ParserConfig r5) {
    L31:
        e = move-exception;
        throw new JSONException("can not cast to : " + r4.getName(), e);
    L4:
        if ((r3 instanceof String) == false) goto L18;
        String r6 = (String) r3;     // Catch: Exception -> L31
        if (r6.length() != 0) goto L9;
        return null;
    L9:
        if (r5 != null) goto L11;
        r5 = ParserConfig.getGlobalInstance();     // Catch: Exception -> L31
    L11:
        ObjectDeserializer r7 = r5.getDeserializer(r4);     // Catch: Exception -> L31
        if ((r7 instanceof EnumDeserializer) == false) goto L16;
        return (T) ((EnumDeserializer) r7).getEnumByHashCode(fnv1a_64(r6));
    L16:
        return (T) Enum.valueOf(r4, r6);
    L18:
        if ((r3 instanceof BigDecimal) == false) goto L24;
        int r8 = intValue((BigDecimal) r3);     // Catch: Exception -> L31
        T[] r1 = r4.getEnumConstants();     // Catch: Exception -> L31
        if (r8 >= r1.length) goto L24;
        return r1[r8];
    L24:
        if ((r3 instanceof Number) == false) goto L30;
        int r9 = ((Number) r3).intValue();     // Catch: Exception -> L31
        T[] r10 = r4.getEnumConstants();     // Catch: Exception -> L31
        if (r9 >= r10.length) goto L30;
        return r10[r9];
    L30:
        throw new JSONException("can not cast to : " + r4.getName());
    }

    public static Float castToFloat(Object r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if ((r3 instanceof Number) == false) goto L11;
        float r4 = ((Number) r3).floatValue();
    L9:
        return Float.valueOf(r4);
    L11:
        if ((r3 instanceof String) == false) goto L25;
        String r5 = r3.toString();
        if (r5.length() != 0) goto L15;
    L23:
        return null;
    L15:
        if ("null".equals(r5) == true) goto L23;
        if ("NULL".equals(r5) == true) goto L23;
        if (r5.indexOf(44) == (-1)) goto L22;
        r5 = r5.replaceAll(",", "");
    L22:
        r4 = Float.parseFloat(r5);
        goto L9
    L25:
        if ((r3 instanceof Boolean) == false) goto L33;
        if (((Boolean) r3).booleanValue() == false) goto L29;
        float r6 = 1.0f;
    L31:
        return Float.valueOf(r6);
    L29:
        r6 = 0.0f;
        goto L31
    L33:
        throw new JSONException("can not cast to float, value : " + r3);
    }

    public static Integer castToInt(Object r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if ((r3 instanceof Integer) == false) goto L10;
        return (Integer) r3;
    L10:
        if ((r3 instanceof BigDecimal) == false) goto L14;
        return Integer.valueOf(intValue((BigDecimal) r3));
    L14:
        if ((r3 instanceof Number) == false) goto L18;
        return Integer.valueOf(((Number) r3).intValue());
    L18:
        if ((r3 instanceof String) == false) goto L36;
        String r4 = (String) r3;
        if (r4.length() != 0) goto L22;
    L34:
        return null;
    L22:
        if ("null".equals(r4) == true) goto L34;
        if ("NULL".equals(r4) == true) goto L34;
        if (r4.indexOf(44) == (-1)) goto L29;
        r4 = r4.replaceAll(",", "");
    L29:
        Matcher r0 = NUMBER_WITH_TRAILING_ZEROS_PATTERN.matcher(r4);
        if (r0.find() == false) goto L33;
        r4 = r0.replaceAll("");
    L33:
        return Integer.valueOf(Integer.parseInt(r4));
    L36:
        if ((r3 instanceof Boolean) == false) goto L40;
        return Integer.valueOf(((Boolean) r3).booleanValue() ? 1 : 0);
    L40:
        if ((r3 instanceof Map) == false) goto L50;
        Map r1 = (Map) r3;
        if (r1.size() != 2) goto L50;
        if (r1.containsKey("andIncrement") == false) goto L50;
        if (r1.containsKey("andDecrement") == false) goto L50;
        Iterator r5 = r1.values().iterator();
        r5.next();
        return castToInt(r5.next());
    L50:
        throw new JSONException("can not cast to int, value : " + r3);
    }

    public static <T> T castToJavaBean(Object r1, Class<T> r2) {
        return (T) cast(r1, r2, ParserConfig.getGlobalInstance());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T castToJavaBean(Map<String, Object> r4, Class<T> r5, ParserConfig r6) {
        int r1 = 0;
        if (r5 != StackTraceElement.class) goto L14;
        String r7 = (String) r4.get("className");     // Catch: Exception -> L88
        String r8 = (String) r4.get("methodName");     // Catch: Exception -> L88
        String r0 = (String) r4.get("fileName");     // Catch: Exception -> L88
        Number r9 = (Number) r4.get("lineNumber");     // Catch: Exception -> L88
        if (r9 != null) goto L8;
    L13:
        return (T) new StackTraceElement(r7, r8, r0, r1);
    L8:
        if ((r9 instanceof BigDecimal) == false) goto L10;
        int r10 = ((BigDecimal) r9).intValueExact();     // Catch: Exception -> L88
    L11:
        r1 = r10;
        goto L13
    L10:
        r10 = r9.intValue();     // Catch: Exception -> L88
        goto L11
    L14:
        Object r2 = r4.get(JSON.DEFAULT_TYPE_KEY);     // Catch: Exception -> L88
        JavaBeanDeserializer r3 = null;
        if ((r2 instanceof String) == false) goto L28;
        String r11 = (String) r2;     // Catch: Exception -> L88
        if (r6 != null) goto L19;
        r6 = ParserConfig.global;     // Catch: Exception -> L88
    L19:
        Class<?> r12 = r6.checkAutoType(r11, null);     // Catch: Exception -> L88
        if (r12 == null) goto L26;
        if (r12.equals(r5) == true) goto L28;
        return (T) castToJavaBean(r4, r12, r6);
    L26:
        throw new ClassNotFoundException(r11 + " not found");     // Catch: Exception -> L88
    L28:
        if (r5.isInterface() == false) goto L42;
        if ((r4 instanceof JSONObject) == false) goto L32;
        JSONObject r13 = (JSONObject) r4;     // Catch: Exception -> L88
    L33:
        if (r6 != null) goto L36;
        r6 = ParserConfig.getGlobalInstance();     // Catch: Exception -> L88
    L36:
        if (r6.get(r5) == null) goto L40;
        return (T) JSON.parseObject(JSON.toJSONString(r13), r5);
    L40:
        return (T) Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{r5}, r13);
    L32:
        r13 = new JSONObject(r4);     // Catch: Exception -> L88
        goto L33
    L42:
        if (r5 != Locale.class) goto L53;
        Object r14 = r4.get("language");     // Catch: Exception -> L88
        Object r15 = r4.get("country");     // Catch: Exception -> L88
        if ((r14 instanceof String) == false) goto L53;
        String r16 = (String) r14;     // Catch: Exception -> L88
        if ((r15 instanceof String) == true) goto L48;
        if (r15 != null) goto L53;
        return (T) new Locale(r16);
    L48:
        return (T) new Locale(r16, (String) r15);
    L53:
        if (r5 != String.class) goto L59;
        if ((r4 instanceof JSONObject) == false) goto L59;
        return (T) r4.toString();
    L59:
        if (r5 != JSON.class) goto L64;
        if ((r4 instanceof JSONObject) == false) goto L64;
        return r4;
    L64:
        if (r5 != LinkedHashMap.class) goto L72;
        if ((r4 instanceof JSONObject) == false) goto L72;
        T r17 = (T) ((JSONObject) r4).getInnerMap();
        if ((r17 instanceof LinkedHashMap) == false) goto L70;
        return r17;
    L70:
        new LinkedHashMap().putAll(r17);     // Catch: Exception -> L88
    L72:
        if (r5.isInstance(r4) == false) goto L75;
        return r4;
    L75:
        if (r5 == JSONObject.class) goto L77;
        if (r6 != null) goto L80;
        r6 = ParserConfig.getGlobalInstance();     // Catch: Exception -> L88
    L80:
        ObjectDeserializer r18 = r6.getDeserializer(r5);     // Catch: Exception -> L88
        if ((r18 instanceof JavaBeanDeserializer) == false) goto L83;
        r3 = (JavaBeanDeserializer) r18;     // Catch: Exception -> L88
    L83:
        if (r3 == null) goto L87;
        return (T) r3.createInstance(r4, r6);
    L87:
        throw new JSONException("can not get javaBeanDeserializer. " + r5.getName());     // Catch: Exception -> L88
    L77:
        return (T) new JSONObject(r4);
    L88:
        e = move-exception;
        throw new JSONException(e.getMessage(), e);
    }

    public static Long castToLong(Object r4) {
        Calendar r0 = null;
        if (r4 != null) goto L6;
        return null;
    L6:
        if ((r4 instanceof BigDecimal) == false) goto L10;
        return Long.valueOf(longValue((BigDecimal) r4));
    L10:
        if ((r4 instanceof Number) == false) goto L14;
        return Long.valueOf(((Number) r4).longValue());
    L14:
        if ((r4 instanceof String) == false) goto L36;
        String r1 = (String) r4;
        if (r1.length() != 0) goto L18;
    L34:
        return null;
    L18:
        if ("null".equals(r1) == true) goto L34;
        if ("NULL".equals(r1) == true) goto L34;
        if (r1.indexOf(44) == (-1)) goto L55;
        r1 = r1.replaceAll(",", "");
    L55:
        return Long.valueOf(Long.parseLong(r1));
    L27:
        JSONScanner r2 = new JSONScanner(r1);
        if (r2.scanISO8601DateIfMatch(false) == false) goto L30;
        r0 = r2.getCalendar();
    L30:
        r2.close();
        if (r0 == null) goto L36;
        return Long.valueOf(r0.getTimeInMillis());
    L36:
        if ((r4 instanceof Map) == false) goto L46;
        Map r3 = (Map) r4;
        if (r3.size() != 2) goto L46;
        if (r3.containsKey("andIncrement") == false) goto L46;
        if (r3.containsKey("andDecrement") == false) goto L46;
        Iterator r5 = r3.values().iterator();
        r5.next();
        return castToLong(r5.next());
    L46:
        if ((r4 instanceof Boolean) == false) goto L54;
        if (((Boolean) r4).booleanValue() == false) goto L50;
        long r6 = 1;
    L52:
        return Long.valueOf(r6);
    L50:
        r6 = 0;
        goto L52
    L54:
        throw new JSONException("can not cast to long, value : " + r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Short castToShort(Object r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if ((r3 instanceof BigDecimal) == false) goto L11;
        short r4 = shortValue((BigDecimal) r3);
    L9:
        return Short.valueOf(r4);
    L11:
        if ((r3 instanceof Number) == false) goto L14;
        r4 = ((Number) r3).shortValue();
        goto L9
    L14:
        if ((r3 instanceof String) == false) goto L25;
        String r5 = (String) r3;
        if (r5.length() != 0) goto L18;
    L23:
        return null;
    L18:
        if ("null".equals(r5) == true) goto L23;
        if ("NULL".equals(r5) == true) goto L23;
        r4 = Short.parseShort(r5);
        goto L9
    L25:
        if ((r3 instanceof Boolean) == false) goto L28;
        r4 = ((Boolean) r3).booleanValue();
        goto L9
    L28:
        throw new JSONException("can not cast to short, value : " + r3);
    }

    public static java.sql.Date castToSqlDate(Object r6) {
        if (r6 != null) goto L6;
        return null;
    L6:
        if ((r6 instanceof java.sql.Date) == false) goto L10;
        return (java.sql.Date) r6;
    L10:
        if ((r6 instanceof Date) == false) goto L14;
        return new java.sql.Date(((Date) r6).getTime());
    L14:
        if ((r6 instanceof Calendar) == false) goto L18;
        return new java.sql.Date(((Calendar) r6).getTimeInMillis());
    L18:
        if ((r6 instanceof BigDecimal) == false) goto L21;
        long r4 = longValue((BigDecimal) r6);
    L25:
        if ((r6 instanceof String) == false) goto L43;
        String r1 = (String) r6;
        if (r1.length() != 0) goto L29;
    L41:
        return null;
    L29:
        if ("null".equals(r1) == true) goto L41;
        if ("NULL".equals(r1) == true) goto L41;
        if (isNumber(r1) == false) goto L36;
        r4 = Long.parseLong(r1);
        goto L43
    L36:
        JSONScanner r0 = new JSONScanner(r1);
        if (r0.scanISO8601DateIfMatch(false) == false) goto L40;
        r4 = r0.getCalendar().getTime().getTime();
        goto L43
    L40:
        throw new JSONException("can not cast to Timestamp, value : " + r1);
    L43:
        if (r4 <= 0) goto L47;
        return new java.sql.Date(r4);
    L47:
        throw new JSONException("can not cast to Date, value : " + r6);
    L21:
        if ((r6 instanceof Number) == false) goto L23;
        r4 = ((Number) r6).longValue();
        goto L25
    L23:
        r4 = 0;
        goto L25
    }

    public static Time castToSqlTime(Object r6) {
        if (r6 != null) goto L6;
        return null;
    L6:
        if ((r6 instanceof Time) == false) goto L10;
        return (Time) r6;
    L10:
        if ((r6 instanceof Date) == false) goto L14;
        return new Time(((Date) r6).getTime());
    L14:
        if ((r6 instanceof Calendar) == false) goto L18;
        return new Time(((Calendar) r6).getTimeInMillis());
    L18:
        if ((r6 instanceof BigDecimal) == false) goto L21;
        long r4 = longValue((BigDecimal) r6);
    L25:
        if ((r6 instanceof String) == false) goto L41;
        String r1 = (String) r6;
        if (r1.length() != 0) goto L29;
    L39:
        return null;
    L29:
        if ("null".equalsIgnoreCase(r1) == true) goto L39;
        if (isNumber(r1) == false) goto L34;
        r4 = Long.parseLong(r1);
        goto L41
    L34:
        JSONScanner r0 = new JSONScanner(r1);
        if (r0.scanISO8601DateIfMatch(false) == false) goto L38;
        r4 = r0.getCalendar().getTime().getTime();
        goto L41
    L38:
        throw new JSONException("can not cast to Timestamp, value : " + r1);
    L41:
        if (r4 <= 0) goto L45;
        return new Time(r4);
    L45:
        throw new JSONException("can not cast to Date, value : " + r6);
    L21:
        if ((r6 instanceof Number) == false) goto L23;
        r4 = ((Number) r6).longValue();
        goto L25
    L23:
        r4 = 0;
        goto L25
    }

    public static String castToString(Object r0) {
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.toString();
    }

    public static Timestamp castToTimestamp(Object r22) {
        if (r22 != null) goto L6;
        return null;
    L6:
        if ((r22 instanceof Calendar) == false) goto L10;
        return new Timestamp(((Calendar) r22).getTimeInMillis());
    L10:
        if ((r22 instanceof Timestamp) == false) goto L14;
        return (Timestamp) r22;
    L14:
        if ((r22 instanceof Date) == false) goto L18;
        return new Timestamp(((Date) r22).getTime());
    L18:
        if ((r22 instanceof BigDecimal) == false) goto L21;
        long r5 = longValue((BigDecimal) r22);
    L25:
        if ((r22 instanceof String) == false) goto L66;
        String r2 = (String) r22;
        if (r2.length() != 0) goto L29;
    L64:
        return null;
    L29:
        if ("null".equals(r2) == true) goto L64;
        if ("NULL".equals(r2) == true) goto L64;
        if (r2.endsWith(".000000000") == false) goto L38;
        int r1 = r2.length() - 10;
    L36:
        r2 = r2.substring(0, r1);
    L41:
        if (r2.length() != 29) goto L57;
        if (r2.charAt(4) != '-') goto L57;
        if (r2.charAt(7) != '-') goto L57;
        if (r2.charAt(10) != ' ') goto L57;
        if (r2.charAt(13) != ':') goto L57;
        if (r2.charAt(16) != ':') goto L57;
        if (r2.charAt(19) != '.') goto L57;
        int r0 = num(r2.charAt(0), r2.charAt(1), r2.charAt(2), r2.charAt(3));
        return new Timestamp(r0 - 1900, num(r2.charAt(5), r2.charAt(6)) - 1, num(r2.charAt(8), r2.charAt(9)), num(r2.charAt(11), r2.charAt(12)), num(r2.charAt(14), r2.charAt(15)), num(r2.charAt(17), r2.charAt(18)), num(r2.charAt(20), r2.charAt(21), r2.charAt(22), r2.charAt(23), r2.charAt(24), r2.charAt(25), r2.charAt(26), r2.charAt(27), r2.charAt(28)));
    L57:
        if (isNumber(r2) == false) goto L59;
        r5 = Long.parseLong(r2);
        goto L66
    L59:
        JSONScanner r3 = new JSONScanner(r2);
        if (r3.scanISO8601DateIfMatch(false) == false) goto L63;
        r5 = r3.getCalendar().getTime().getTime();
        goto L66
    L63:
        throw new JSONException("can not cast to Timestamp, value : " + r2);
    L38:
        if (r2.endsWith(".000000") == false) goto L41;
        r1 = r2.length() - 7;
    L66:
        if (r5 < 0) goto L70;
        return new Timestamp(r5);
    L70:
        throw new JSONException("can not cast to Timestamp, value : " + r22);
    L21:
        if ((r22 instanceof Number) == false) goto L23;
        r5 = ((Number) r22).longValue();
        goto L25
    L23:
        r5 = 0;
        goto L25
    }

    public static Type checkPrimitiveArray(GenericArrayType r3) {
        Type r0 = r3.getGenericComponentType();
        String r1 = "[";
    L4:
        if ((r0 instanceof GenericArrayType) == false) goto L7;
        r0 = ((GenericArrayType) r0).getGenericComponentType();
        r1 = r1 + r1;
        goto L4
    L7:
        if ((r0 instanceof Class) == false) goto L41;
        Class r2 = (Class) r0;
        if (r2.isPrimitive() == false) goto L42;
        if (r2 != Boolean.TYPE) goto L15;
        StringBuilder r4 = new StringBuilder();     // Catch: ClassNotFoundException -> L37
        r4.append(r1);     // Catch: ClassNotFoundException -> L37
        String r5 = "Z";
    L13:
        r4.append(r5);     // Catch: ClassNotFoundException -> L37
        return Class.forName(r4.toString());
    L15:
        if (r2 != Character.TYPE) goto L18;
        r4 = new StringBuilder();     // Catch: ClassNotFoundException -> L37
        r4.append(r1);     // Catch: ClassNotFoundException -> L37
        r5 = "C";
        goto L13
    L18:
        if (r2 != Byte.TYPE) goto L21;
        r4 = new StringBuilder();     // Catch: ClassNotFoundException -> L37
        r4.append(r1);     // Catch: ClassNotFoundException -> L37
        r5 = "B";
        goto L13
    L21:
        if (r2 != Short.TYPE) goto L24;
        r4 = new StringBuilder();     // Catch: ClassNotFoundException -> L37
        r4.append(r1);     // Catch: ClassNotFoundException -> L37
        r5 = "S";
        goto L13
    L24:
        if (r2 != Integer.TYPE) goto L27;
        r4 = new StringBuilder();     // Catch: ClassNotFoundException -> L37
        r4.append(r1);     // Catch: ClassNotFoundException -> L37
        r5 = "I";
        goto L13
    L27:
        if (r2 != Long.TYPE) goto L30;
        r4 = new StringBuilder();     // Catch: ClassNotFoundException -> L37
        r4.append(r1);     // Catch: ClassNotFoundException -> L37
        r5 = "J";
        goto L13
    L30:
        if (r2 != Float.TYPE) goto L33;
        r4 = new StringBuilder();     // Catch: ClassNotFoundException -> L37
        r4.append(r1);     // Catch: ClassNotFoundException -> L37
        r5 = "F";
        goto L13
    L33:
        if (r2 != Double.TYPE) goto L43;
        r4 = new StringBuilder();     // Catch: ClassNotFoundException -> L37
        r4.append(r1);     // Catch: ClassNotFoundException -> L37
        r5 = "D";
        goto L13
    L43:
        return r3;
    L44:
        return r3;
    L42:
        return r3;
    L41:
        return r3;
    }

    public static void clearClassMapping() {
        mappings.clear();
        addBaseClassMappings();
    }

    private static void computeFields(Class<?> r21, Map<String, String> r22, PropertyNamingStrategy r23, Map<String, FieldInfo> r24, Field[] r25) {
        int r4 = r25.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L30;
        Field r10 = r25[r6];
        if (Modifier.isStatic(r10.getModifiers()) == true) goto L29;
        JSONField r17 = (JSONField) getAnnotation(r10, JSONField.class);
        String r7 = r10.getName();
        String r8 = null;
        if (r17 != null) goto L10;
        String r18 = null;
        int r13 = 0;
        int r14 = 0;
        int r15 = 0;
    L20:
        if (r22 == null) goto L24;
        r7 = r22.get(r7);
        if (r7 == null) goto L29;
    L24:
        if (r23 == null) goto L26;
        r7 = r23.translate(r7);
    L26:
        String r12 = r7;
        if (r24.containsKey(r12) == true) goto L29;
        r24.put(r12, new FieldInfo(r12, null, r10, r21, null, r13, r14, r15, null, r17, r18));
        goto L29
    L10:
        if (r17.serialize() == false) goto L29;
        int r9 = r17.ordinal();
        int r11 = SerializerFeature.of(r17.serialzeFeatures());
        int r16 = Feature.of(r17.parseFeatures());
        if (r17.name().length() == 0) goto L16;
        r7 = r17.name();
    L16:
        if (r17.label().length() == 0) goto L18;
        r8 = r17.label();
    L18:
        r18 = r8;
        r13 = r9;
        r14 = r11;
        r15 = r16;
    L29:
        r6 = r6 + 1;
        goto L3
    }

    public static List<FieldInfo> computeGetters(Class<?> r40, JSONType r41, Map<String, String> r42, Map<String, Field> r43, boolean r44, PropertyNamingStrategy r45) {
        r40 = r40;
        Map<String, String> r13 = r42;
        PropertyNamingStrategy r15 = r45;
        LinkedHashMap r11 = new LinkedHashMap();
        boolean r16 = isKotlin(r40);
        Method[] r10 = r40.getMethods();
        int r9 = r10.length;
        Constructor<?>[] r0 = null;
        String[] r1 = null;
        short[] r2 = null;
        Annotation[][] r3 = null;
        int r7 = 0;
    L3:
        if (r7 >= r9) goto L271;
        Method r6 = r10[r7];
        String r5 = r6.getName();
        String r18 = null;
        if (Modifier.isStatic(r6.getModifiers()) == false) goto L8;
    L6:
        String[] r19 = r1;
    L7:
        int r25 = r7;
        r9 = r9;
        r10 = r10;
        LinkedHashMap r4 = r11;
    L270:
        r7 = r25 + 1;
        r11 = r4;
        r1 = r19;
        r9 = r9;
        r10 = r10;
        goto L3
    L8:
        Class<?> r8 = r6.getReturnType();
        if (r8.equals(Void.TYPE) == true) goto L6;
        if (r6.getParameterTypes().length != 0) goto L6;
        if (r8 == ClassLoader.class) goto L6;
        if (r8 == InputStream.class) goto L6;
        if (r8 == Reader.class) goto L6;
        if (r5.equals("getMetaClass") == false) goto L26;
        r19 = r1;
        if (r8.getName().equals("groovy.lang.MetaClass") == true) goto L7;
    L28:
        if (r5.equals("getSuppressed") == true) goto L30;
    L32:
        if (r16 == true) goto L34;
    L36:
        Boolean r12 = Boolean.FALSE;
        JSONField r14 = (JSONField) getAnnotation(r6, JSONField.class);
        if (r14 != null) goto L39;
        r14 = getSuperMethodAnnotation(r40, r6);
    L39:
        Boolean r20 = r12;
        LinkedHashMap r21 = r11;
        if (r14 != null) goto L87;
        if (r16 == false) goto L87;
        if (r0 != null) goto L54;
        r0 = r40.getDeclaredConstructors();
        Constructor r22 = getKotlinConstructor(r0);
        if (r22 == null) goto L54;
        r3 = getParameterAnnotations(r22);
        String[] r17 = getKoltinConstructorParameters(r40);
        if (r17 == null) goto L55;
        String[] r23 = new String[r17.length];
        short r24 = 0;
        System.arraycopy(r17, 0, r23, 0, r17.length);
        Arrays.sort(r23);
        short[] r26 = new short[r17.length];
    L49:
        if (r24 >= r17.length) goto L51;
        r26[Arrays.binarySearch(r23, r17[r24])] = r24;
        r24 = (short) (r24 + 1);
        goto L49
    L51:
        r17 = r23;
        r3 = r3;
        r2 = r26;
        r0 = r0;
    L55:
        if (r17 == null) goto L84;
        if (r2 == null) goto L84;
        if (r5.startsWith("get") == false) goto L84;
        String r27 = decapitalize(r5.substring(3));
        int r110 = Arrays.binarySearch(r17, r27);
        Constructor<?>[] r28 = r0;
        r25 = r7;
        if (r110 >= 0) goto L68;
        int r29 = 0;
    L63:
        if (r29 >= r17.length) goto L68;
        if (r27.equalsIgnoreCase(r17[r29]) == true) goto L66;
        r29 = r29 + 1;
        goto L63
    L66:
        r110 = r29;
    L68:
        if (r110 < 0) goto L83;
        Annotation[] r30 = r3[r2[r110]];
        if (r30 == null) goto L78;
        int r31 = r30.length;
        short[] r111 = r2;
        int r32 = 0;
    L72:
        Annotation[][] r210 = r3;
        if (r32 >= r31) goto L79;
        Annotation r33 = r30[r32];
        Annotation[] r211 = r30;
        if ((r33 instanceof JSONField) == true) goto L76;
        r32 = r32 + 1;
        r3 = r210;
        r30 = r211;
        goto L72
    L76:
        r14 = (JSONField) r33;
    L79:
        if (r14 != null) goto L85;
        Field r34 = ParserConfig.getFieldFromCache(r27, r43);
        if (r34 == null) goto L85;
        JSONField r212 = (JSONField) getAnnotation(r34, JSONField.class);
    L86:
        Annotation[][] r213 = r210;
        short[] r214 = r111;
        r19 = r17;
    L88:
        if (r212 != null) goto L90;
        int r35 = 0;
        int r36 = 0;
        int r112 = 0;
    L106:
        if (r5.startsWith("get") == true) goto L108;
        LinkedHashMap r113 = r21;
        int r114 = 3;
    L196:
        if (r5.startsWith("is") == true) goto L198;
    L265:
        r40 = r40;
    L266:
        r13 = r42;
    L267:
        r15 = r45;
    L268:
        r4 = r113;
    L269:
        r0 = r28;
        r2 = r214;
        r3 = r213;
        goto L270
    L198:
        if (r5.length() < r114) goto L265;
        if (r8 != Boolean.TYPE) goto L203;
    L205:
        char r37 = r5.charAt(2);
        if (Character.isUpperCase(r37) == false) goto L213;
        if (compatibleWithJavaBean == false) goto L210;
        String r38 = decapitalize(r5.substring(2));
    L211:
        String r39 = getPropertyNameByCompatibleFieldName(r43, r5, r38, 2);
    L222:
        Field r46 = null;
    L228:
        if (isJSONTypeIgnore(r40, r39) == true) goto L266;
        if (r46 != null) goto L232;
        r46 = ParserConfig.getFieldFromCache(r39, r43);
    L232:
        if (r46 != null) goto L234;
        r46 = ParserConfig.getFieldFromCache(r5, r43);
    L234:
        if (r46 == null) goto L253;
        JSONField r47 = (JSONField) getAnnotation(r46, JSONField.class);
        if (r47 != null) goto L238;
        r13 = r42;
        int r48 = r35;
        int r49 = r36;
        int r50 = r112;
        JSONField r115 = r47;
    L254:
        if (r13 == null) goto L258;
        r39 = r13.get(r39);
        if (r39 == null) goto L267;
    L258:
        r15 = r45;
        if (r15 == null) goto L261;
        r39 = r15.translate(r39);
    L261:
        String r51 = r39;
        if (r113.containsKey(r51) == true) goto L268;
        r4 = r113;
        r4.put(r51, new FieldInfo(r51, r6, r46, r40, null, r49, r48, r50, r212, r115, r18));
        goto L269
    L238:
        if (r47.serialize() == false) goto L266;
        int r52 = r47.ordinal();
        int r53 = SerializerFeature.of(r47.serialzeFeatures());
        int r54 = Feature.of(r47.parseFeatures());
        if (r47.name().length() == 0) goto L247;
        r39 = r47.name();
        r13 = r42;
        if (r13 == null) goto L249;
        r39 = r13.get(r39);
        if (r39 == null) goto L267;
    L249:
        if (r47.label().length() == 0) goto L251;
        r115 = r47;
        r48 = r53;
        r50 = r54;
        r18 = r47.label();
        r49 = r52;
        goto L254
    L251:
        r49 = r52;
        r115 = r47;
        r48 = r53;
        r50 = r54;
        goto L254
    L247:
        r13 = r42;
        goto L249
    L253:
        r13 = r42;
        r48 = r35;
        r49 = r36;
        r50 = r112;
        r115 = null;
        goto L254
    L210:
        r38 = Character.toLowerCase(r5.charAt(2)) + r5.substring(r114);
        goto L211
    L213:
        if (r37 != '_') goto L220;
        String r55 = r5.substring(r114);
        r46 = r43.get(r55);
        if (r46 != null) goto L219;
        r39 = r5.substring(2);
        r46 = ParserConfig.getFieldFromCache(r39, r43);
        if (r46 != null) goto L228;
        r39 = r55;
        goto L228
    L219:
        r39 = r55;
        goto L228
    L220:
        r39 = r5.substring(2);
        if (r37 == 'f') goto L222;
        r46 = ParserConfig.getFieldFromCache(r39, r43);
        if (r46 != null) goto L228;
    L203:
        if (r8 == Boolean.class) goto L205;
    L108:
        if (r5.length() >= 4) goto L111;
    L109:
        r4 = r21;
        r15 = r45;
        goto L269
    L111:
        if (r5.equals("getClass") == true) goto L109;
        if (r5.equals("getDeclaringClass") == true) goto L116;
    L118:
        char r56 = r5.charAt(3);
        if (Character.isUpperCase(r56) == true) goto L143;
        if (r56 > 512) goto L143;
        if (r56 != '_') goto L131;
        String r57 = r5.substring(3);
        Field r58 = r43.get(r57);
        if (r58 != null) goto L149;
        String r59 = r5.substring(4);
        Field r60 = ParserConfig.getFieldFromCache(r59, r43);
        if (r60 == null) goto L141;
        r57 = r59;
    L141:
        r58 = r60;
    L149:
        if (isJSONTypeIgnore(r40, r57) == true) goto L109;
        if (r58 != null) goto L153;
        r58 = ParserConfig.getFieldFromCache(r57, r43);
    L153:
        if (r58 != null) goto L162;
        if (r57.length() <= 1) goto L162;
        char r61 = r57.charAt(1);
        if (r61 < 'A') goto L162;
        if (r61 > 'Z') goto L162;
        r58 = ParserConfig.getFieldFromCache(decapitalize(r5.substring(3)), r43);
    L162:
        Field r62 = r58;
        if (r62 == null) goto L182;
        JSONField r63 = (JSONField) getAnnotation(r62, JSONField.class);
        if (r63 != null) goto L167;
        JSONField r116 = r63;
    L183:
        int r215 = r36;
    L184:
        if (r13 == null) goto L189;
        r57 = r13.get(r57);
        if (r57 == null) goto L109;
    L189:
        if (r45 != null) goto L191;
    L193:
        r114 = 3;
        r113 = r21;
        r113.put(r57, new FieldInfo(r57, r6, r62, r40, null, r215, r35, r112, r212, r116, r18));
        r35 = r35;
        r36 = r215;
        r112 = r112;
        r18 = r18;
        goto L196
    L191:
        if (r20.booleanValue() == true) goto L193;
        r57 = r45.translate(r57);
        goto L193
    L167:
        if (r63.serialize() == false) goto L109;
        int r64 = r63.ordinal();
        int r65 = SerializerFeature.of(r63.serialzeFeatures());
        int r66 = Feature.of(r63.parseFeatures());
        if (r63.name().length() == 0) goto L176;
        Boolean r67 = Boolean.TRUE;
        String r117 = r63.name();
        if (r13 == null) goto L178;
        r117 = r13.get(r117);
        if (r117 == null) goto L109;
    L178:
        if (r63.label().length() == 0) goto L180;
        r18 = r63.label();
    L180:
        r215 = r64;
        r112 = r66;
        r18 = r18;
        r35 = r65;
        String r310 = r117;
        r116 = r63;
        r20 = r67;
        r57 = r310;
        goto L184
    L176:
        r117 = r57;
        r67 = r20;
        goto L178
    L182:
        r116 = null;
        goto L183
    L131:
        if (r56 != 'f') goto L134;
        r57 = r5.substring(3);
    L147:
        r58 = null;
        goto L149
    L134:
        if (r5.length() >= 5) goto L136;
    L138:
        r57 = r5.substring(3);
        r60 = ParserConfig.getFieldFromCache(r57, r43);
        if (r60 != null) goto L141;
    L136:
        if (Character.isUpperCase(r5.charAt(4)) == false) goto L138;
        r57 = decapitalize(r5.substring(3));
    L143:
        if (compatibleWithJavaBean == false) goto L145;
        String r68 = decapitalize(r5.substring(3));
    L146:
        r57 = getPropertyNameByCompatibleFieldName(r43, r5, r68, 3);
        goto L147
    L145:
        r68 = getPropertyNameByMethodName(r5);
        goto L146
    L116:
        if (r40.isEnum() == false) goto L118;
    L90:
        if (r212.serialize() == true) goto L92;
    L91:
        r9 = r9;
        r10 = r10;
        r4 = r21;
        goto L269
    L92:
        int r69 = r212.ordinal();
        int r70 = SerializerFeature.of(r212.serialzeFeatures());
        r112 = Feature.of(r212.parseFeatures());
        if (r212.name().length() == 0) goto L101;
        String r71 = r212.name();
        if (r13 == null) goto L99;
        r71 = r13.get(r71);
        if (r71 == null) goto L91;
    L99:
        String r72 = r71;
        r9 = r9;
        r10 = r10;
        r21 = r21;
        r21.put(r72, new FieldInfo(r72, r6, null, r40, null, r69, r70, r112, r212, null, null));
        goto L109
    L101:
        if (r212.label().length() == 0) goto L103;
        r18 = r212.label();
    L103:
        r35 = r70;
        r36 = r69;
    L85:
        r212 = r14;
        goto L86
    L78:
        r111 = r2;
        r210 = r3;
        goto L79
    L83:
        r111 = r2;
        r210 = r3;
    L84:
        r28 = r0;
        r111 = r2;
        r210 = r3;
        r25 = r7;
    L54:
        r17 = r19;
    L87:
        r8 = r8;
        r25 = r7;
        r28 = r0;
        r214 = r2;
        r213 = r3;
        r212 = r14;
        goto L88
    L34:
        if (isKotlinIgnore(r40, r5) == false) goto L36;
    L30:
        if (r6.getDeclaringClass() != Throwable.class) goto L32;
    L26:
        r19 = r1;
        goto L28
    L271:
        LinkedHashMap r73 = r11;
        computeFields(r40, r13, r15, r73, r40.getFields());
        return getFieldInfos(r40, r44, r73);
    }

    public static List<FieldInfo> computeGetters(Class<?> r1, Map<String, String> r2) {
        return computeGetters(r1, r2, true);
    }

    public static List<FieldInfo> computeGetters(Class<?> r7, Map<String, String> r8, boolean r9) {
        JSONType r2 = (JSONType) getAnnotation(r7, JSONType.class);
        HashMap r4 = new HashMap();
        ParserConfig.parserAllFieldToCache(r7, r4);
        return computeGetters(r7, r2, r8, r4, r9, PropertyNamingStrategy.CamelCase);
    }

    public static List<FieldInfo> computeGettersWithFieldBase(Class<?> r3, Map<String, String> r4, boolean r5, PropertyNamingStrategy r6) {
        LinkedHashMap r0 = new LinkedHashMap();
        Class<?> r1 = r3;
    L3:
        if (r1 == null) goto L6;
        computeFields(r1, r4, r6, r0, r1.getDeclaredFields());
        r1 = r1.getSuperclass();
        goto L3
    L6:
        return getFieldInfos(r3, r5, r0);
    }

    private static Map<TypeVariable, Type> createActualTypeMap(TypeVariable[] r5, Type[] r6) {
        int r0 = r5.length;
        HashMap r1 = new HashMap(r0);
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1.put(r5[r2], r6[r2]);
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    public static Collection createCollection(Type r3) {
        Class<?> r0 = getRawClass(r3);
        if (r0 == AbstractCollection.class) goto L39;
        if (r0 == Collection.class) goto L39;
        if (r0.isAssignableFrom(HashSet.class) == false) goto L11;
        return new HashSet();
    L11:
        if (r0.isAssignableFrom(LinkedHashSet.class) == false) goto L14;
        return new LinkedHashSet();
    L14:
        if (r0.isAssignableFrom(TreeSet.class) == false) goto L17;
        return new TreeSet();
    L17:
        if (r0.isAssignableFrom(ArrayList.class) == false) goto L20;
        return new ArrayList();
    L20:
        if (r0.isAssignableFrom(EnumSet.class) == false) goto L27;
        if ((r3 instanceof ParameterizedType) == false) goto L24;
        Type r4 = ((ParameterizedType) r3).getActualTypeArguments()[0];
    L46:
        return EnumSet.noneOf((Class) r4);
    L24:
        r4 = Object.class;
        goto L46
    L27:
        if (r0.isAssignableFrom(Queue.class) == true) goto L47;
        Class<?> r5 = class_deque;
        if (r5 != null) goto L31;
    L40:
        return (Collection) r0.newInstance();
    L36:
        throw new JSONException("create instance error, class " + r0.getName());
    L31:
        if (r0.isAssignableFrom(r5) == false) goto L40;
    L47:
        return new LinkedList();
    L39:
        return new ArrayList();
    }

    public static String decapitalize(String r3) {
        if (r3 != null) goto L4;
    L15:
        return r3;
    L4:
        if (r3.length() == 0) goto L15;
        if (r3.length() > 1) goto L9;
    L13:
        char[] r4 = r3.toCharArray();
        r4[0] = Character.toLowerCase(r4[0]);
        return new String(r4);
    L9:
        if (Character.isUpperCase(r3.charAt(1)) == false) goto L13;
        if (Character.isUpperCase(r3.charAt(0)) == false) goto L13;
        return r3;
    }

    public static long fnv1a_64(String r5) {
        long r0 = -3750763034362895579L;
        int r2 = 0;
    L4:
        if (r2 >= r5.length()) goto L6;
        r0 = (r0 ^ ((long) r5.charAt(r2))) * 1099511628211L;
        r2 = r2 + 1;
        goto L4
    L6:
        return r0;
    }

    public static long fnv1a_64_extract(String r5) {
        long r0 = -3750763034362895579L;
        int r2 = 0;
    L4:
        if (r2 >= r5.length()) goto L17;
        char r3 = r5.charAt(r2);
        if (r3 == '_') goto L16;
        if (r3 == '-') goto L16;
        if (r3 >= 'A') goto L13;
    L15:
        r0 = (r0 ^ ((long) r3)) * 1099511628211L;
        goto L16
    L13:
        if (r3 > 'Z') goto L15;
        r3 = (char) (r3 + ' ');
    L16:
        r2 = r2 + 1;
        goto L4
    L17:
        return r0;
    }

    public static long fnv1a_64_lower(String r5) {
        long r0 = -3750763034362895579L;
        int r2 = 0;
    L4:
        if (r2 >= r5.length()) goto L11;
        char r3 = r5.charAt(r2);
        if (r3 < 'A') goto L10;
        if (r3 > 'Z') goto L10;
        r3 = (char) (r3 + ' ');
    L10:
        r0 = (r0 ^ ((long) r3)) * 1099511628211L;
        r2 = r2 + 1;
        goto L4
    L11:
        return r0;
    }

    private static Type getActualType(Type r1, Map<TypeVariable, Type> r2) {
        if ((r1 instanceof TypeVariable) == false) goto L7;
        return r2.get(r1);
    L7:
        if ((r1 instanceof ParameterizedType) == false) goto L11;
        return makeParameterizedType(getRawClass(r1), ((ParameterizedType) r1).getActualTypeArguments(), r2);
    L11:
        if ((r1 instanceof GenericArrayType) == true) goto L13;
        return r1;
    L13:
        return new GenericArrayTypeImpl(getActualType(((GenericArrayType) r1).getGenericComponentType(), r2));
    }

    public static <A extends Annotation> A getAnnotation(Class<?> r6, Class<A> r7) {
        A r0 = (A) r6.getAnnotation(r7);
        Type r1 = JSON.getMixInAnnotations(r6);
        if ((r1 instanceof Class) == false) goto L5;
        Class r2 = (Class) r1;
    L6:
        int r3 = 0;
        if (r2 == null) goto L20;
        A r4 = (A) r2.getAnnotation(r7);
        Annotation[] r5 = r2.getAnnotations();
        if (r4 == null) goto L11;
    L18:
        if (r4 == null) goto L20;
        return r4;
    L11:
        if (r5.length <= 0) goto L18;
        int r8 = r5.length;
        int r9 = 0;
    L13:
        if (r9 >= r8) goto L18;
        r4 = (A) r5[r9].annotationType().getAnnotation(r7);
        if (r4 != null) goto L18;
        r9 = r9 + 1;
    L20:
        Annotation[] r10 = r6.getAnnotations();
        if (r0 == null) goto L23;
    L30:
        return r0;
    L23:
        if (r10.length <= 0) goto L30;
        int r11 = r10.length;
    L25:
        if (r3 >= r11) goto L30;
        r0 = (A) r10[r3].annotationType().getAnnotation(r7);
        if (r0 != null) goto L30;
        r3 = r3 + 1;
        goto L25
    L5:
        r2 = null;
        goto L6
    }

    public static <A extends Annotation> A getAnnotation(Field r4, Class<A> r5) {
        A r0 = (A) r4.getAnnotation(r5);
        Type r1 = JSON.getMixInAnnotations(r4.getDeclaringClass());
        Field r3 = null;
        if ((r1 instanceof Class) == false) goto L5;
        Class r2 = (Class) r1;
    L6:
        if (r2 == null) goto L19;
        String r6 = r4.getName();
    L8:
        if (r2 == null) goto L14;
        if (r2 == Object.class) goto L14;
        r3 = r2.getDeclaredField(r6);     // Catch: NoSuchFieldException -> L13
    L13:
        r2 = r2.getSuperclass();
    L14:
        if (r3 != null) goto L16;
        return r0;
    L16:
        A r7 = (A) r3.getAnnotation(r5);
        if (r7 == null) goto L19;
        return r7;
    L19:
        return r0;
    L5:
        r2 = null;
        goto L6
    }

    public static <A extends Annotation> A getAnnotation(Method r5, Class<A> r6) {
        A r0 = (A) r5.getAnnotation(r6);
        Type r1 = JSON.getMixInAnnotations(r5.getDeclaringClass());
        Method r3 = null;
        if ((r1 instanceof Class) == false) goto L5;
        Class r2 = (Class) r1;
    L6:
        if (r2 == null) goto L19;
        String r4 = r5.getName();
        Class<?>[] r7 = r5.getParameterTypes();
    L8:
        if (r2 == null) goto L14;
        if (r2 == Object.class) goto L14;
        r3 = r2.getDeclaredMethod(r4, r7);     // Catch: NoSuchMethodException -> L13
    L13:
        r2 = r2.getSuperclass();
    L14:
        if (r3 != null) goto L16;
        return r0;
    L16:
        A r8 = (A) r3.getAnnotation(r6);
        if (r8 == null) goto L19;
        return r8;
    L19:
        return r0;
    L5:
        r2 = null;
        goto L6
    }

    public static Class<?> getClass(Type r3) {
        if (r3.getClass() != Class.class) goto L7;
        return (Class) r3;
    L7:
        if ((r3 instanceof ParameterizedType) == false) goto L12;
        Type r4 = ((ParameterizedType) r3).getRawType();
    L10:
        return getClass(r4);
    L12:
        if ((r3 instanceof TypeVariable) == false) goto L20;
        Type r5 = ((TypeVariable) r3).getBounds()[0];
        if ((r5 instanceof Class) == false) goto L18;
        return (Class) r5;
    L18:
        return getClass(r5);
    L20:
        if ((r3 instanceof WildcardType) == false) goto L24;
        Type[] r6 = ((WildcardType) r3).getUpperBounds();
        if (r6.length != 1) goto L26;
        r4 = r6[0];
        goto L10
    L26:
        return Object.class;
    L24:
        return Object.class;
    }

    public static Class<?> getClassFromMapping(String r1) {
        return mappings.get(r1);
    }

    public static Class<?> getCollectionItemClass(Type r4) {
        if ((r4 instanceof ParameterizedType) == false) goto L18;
        Type r5 = ((ParameterizedType) r4).getActualTypeArguments()[0];
        if ((r5 instanceof WildcardType) == false) goto L10;
        Type[] r1 = ((WildcardType) r5).getUpperBounds();
        if (r1.length != 1) goto L10;
        r5 = r1[0];
    L10:
        if ((r5 instanceof Class) == false) goto L17;
        Class<?> r6 = (Class) r5;
        if (Modifier.isPublic(r6.getModifiers()) == false) goto L15;
        return r6;
    L15:
        throw new JSONException("can not create ASMParser");
    L17:
        throw new JSONException("can not create ASMParser");
    L18:
        return Object.class;
    }

    private static Type getCollectionItemType(Class<?> r2) {
        if (r2.getName().startsWith("java.") == false) goto L6;
        return Object.class;
    L6:
        return getCollectionItemType(getCollectionSuperType(r2));
    }

    private static Type getCollectionItemType(ParameterizedType r3) {
        Type r0 = r3.getRawType();
        Type[] r4 = r3.getActualTypeArguments();
        if (r0 == Collection.class) goto L5;
        Class r1 = (Class) r0;
        Map<TypeVariable, Type> r5 = createActualTypeMap(r1.getTypeParameters(), r4);
        Type r2 = getCollectionSuperType(r1);
        if ((r2 instanceof ParameterizedType) == false) goto L14;
        Class<?> r6 = getRawClass(r2);
        Type[] r7 = ((ParameterizedType) r2).getActualTypeArguments();
        if (r7.length <= 0) goto L12;
        return getCollectionItemType(makeParameterizedType(r6, r7, r5));
    L12:
        return getCollectionItemType(r6);
    L14:
        return getCollectionItemType((Class) r2);
    L5:
        return getWildcardTypeUpperBounds(r4[0]);
    }

    public static Type getCollectionItemType(Type r1) {
        if ((r1 instanceof ParameterizedType) == false) goto L7;
        return getCollectionItemType((ParameterizedType) r1);
    L7:
        if ((r1 instanceof Class) == true) goto L9;
        return Object.class;
    L9:
        return getCollectionItemType((Class) r1);
    }

    private static Type getCollectionSuperType(Class<?> r7) {
        Type[] r0 = r7.getGenericInterfaces();
        int r1 = r0.length;
        Type r2 = null;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L11;
        Type r4 = r0[r3];
        Class<?> r5 = getRawClass(r4);
        if (r5 == Collection.class) goto L6;
        if (Collection.class.isAssignableFrom(r5) == false) goto L10;
        r2 = r4;
    L10:
        r3 = r3 + 1;
        goto L3
    L6:
        return r4;
    L11:
        if (r2 == null) goto L13;
        return r2;
    L13:
        return r7.getGenericSuperclass();
    }

    public static Field getField(Class<?> r7, String r8, Field[] r9) {
        int r0 = r9.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L21;
        Field r3 = r9[r2];
        String r4 = r3.getName();
        if (r8.equals(r4) == true) goto L6;
        if (r8.length() <= 2) goto L20;
        char r5 = r8.charAt(0);
        if (r5 < 'a') goto L20;
        if (r5 > 'z') goto L20;
        char r6 = r8.charAt(1);
        if (r6 < 'A') goto L20;
        if (r6 > 'Z') goto L20;
        if (r8.equalsIgnoreCase(r4) == false) goto L20;
        return r3;
    L20:
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L21:
        Class<? super Object> r10 = r7.getSuperclass();
        if (r10 != null) goto L24;
        return null;
    L24:
        if (r10 != Object.class) goto L26;
        return null;
    L26:
        return getField(r10, r8, r10.getDeclaredFields());
    }

    private static List<FieldInfo> getFieldInfos(Class<?> r4, boolean r5, Map<String, FieldInfo> r6) {
        ArrayList r0 = new ArrayList();
        JSONType r7 = (JSONType) getAnnotation(r4, JSONType.class);
        if (r7 == null) goto L5;
        String[] r8 = r7.orders();
    L6:
        if (r8 != null) goto L8;
    L23:
        Iterator<FieldInfo> r9 = r6.values().iterator();
    L25:
        if (r9.hasNext() == false) goto L27;
        r0.add(r9.next());
        goto L25
    L27:
        if (r5 == false) goto L29;
        Collections.sort(r0);
    L29:
        return r0;
    L8:
        if (r8.length <= 0) goto L23;
        LinkedHashMap r10 = new LinkedHashMap(r0.size());
        Iterator<FieldInfo> r11 = r6.values().iterator();
    L11:
        if (r11.hasNext() == false) goto L13;
        FieldInfo r1 = r11.next();
        r10.put(r1.name, r1);
        goto L11
    L13:
        int r12 = r8.length;
        int r2 = 0;
    L14:
        if (r2 >= r12) goto L19;
        String r3 = r8[r2];
        FieldInfo r13 = (FieldInfo) r10.get(r3);
        if (r13 == null) goto L18;
        r0.add(r13);
        r10.remove(r3);
    L18:
        r2 = r2 + 1;
        goto L14
    L19:
        Iterator r14 = r10.values().iterator();
    L21:
        if (r14.hasNext() == false) goto L29;
        r0.add((FieldInfo) r14.next());
        goto L21
    L5:
        r8 = null;
        goto L6
    }

    public static Type getGenericParamType(Type r1) {
        if ((r1 instanceof ParameterizedType) == false) goto L6;
        return r1;
    L6:
        if ((r1 instanceof Class) == true) goto L8;
        return r1;
    L8:
        return getGenericParamType(((Class) r1).getGenericSuperclass());
    }

    public static String[] getKoltinConstructorParameters(Class r8) {
        if (kotlin_kclass_constructor != null) goto L10;
        if (kotlin_class_klass_error == true) goto L10;
        kotlin_kclass_constructor = Class.forName("kotlin.reflect.jvm.internal.KClassImpl").getConstructor(new Class[]{Class.class});     // Catch: Throwable -> L8
    L8:
        kotlin_class_klass_error = true;
    L10:
        if (kotlin_kclass_constructor != null) goto L13;
        return null;
    L13:
        if (kotlin_kclass_getConstructors != null) goto L20;
        if (kotlin_class_klass_error == true) goto L20;
        kotlin_kclass_getConstructors = Class.forName("kotlin.reflect.jvm.internal.KClassImpl").getMethod("getConstructors", new Class[0]);     // Catch: Throwable -> L18
    L18:
        kotlin_class_klass_error = true;
    L20:
        if (kotlin_kfunction_getParameters != null) goto L27;
        if (kotlin_class_klass_error == true) goto L27;
        kotlin_kfunction_getParameters = g.class.getMethod("getParameters", new Class[0]);     // Catch: Throwable -> L25
    L25:
        kotlin_class_klass_error = true;
    L27:
        if (kotlin_kparameter_getName != null) goto L34;
        if (kotlin_class_klass_error == true) goto L34;
        kotlin_kparameter_getName = KParameter.class.getMethod("getName", new Class[0]);     // Catch: Throwable -> L32
    L32:
        kotlin_class_klass_error = true;
    L34:
        if (kotlin_error == false) goto L59;
        return null;
    L59:
        Iterator r9 = ((Iterable) kotlin_kclass_getConstructors.invoke(kotlin_kclass_constructor.newInstance(new Object[]{r8}), new Object[0])).iterator();     // Catch: Throwable -> L54
        Object r0 = null;
    L38:
        if (r9.hasNext() == false) goto L46;
        Object r1 = r9.next();     // Catch: Throwable -> L54
        List r5 = (List) kotlin_kfunction_getParameters.invoke(r1, new Object[0]);     // Catch: Throwable -> L54
        if (r0 != null) goto L42;
    L44:
        r0 = r1;
    L45:
        r9.hasNext();     // Catch: Throwable -> L54
        goto L38
    L42:
        if (r5.size() != 0) goto L44;
    L46:
        if (r0 != null) goto L48;
        return null;
    L48:
        List r10 = (List) kotlin_kfunction_getParameters.invoke(r0, new Object[0]);     // Catch: Throwable -> L54
        String[] r2 = new String[r10.size()];     // Catch: Throwable -> L54
        int r3 = 0;
    L49:
        if (r3 >= r10.size()) goto L53;
        r2[r3] = (String) kotlin_kparameter_getName.invoke(r10.get(r3), new Object[0]);     // Catch: Throwable -> L54
        r3 = r3 + 1;
        goto L49
    L53:
        return r2;
    L54:
        th = move-exception;
        th.printStackTrace();
        kotlin_error = true;
        return null;
    }

    public static Constructor getKotlinConstructor(Constructor[] r1) {
        return getKotlinConstructor(r1, null);
    }

    public static Constructor getKotlinConstructor(Constructor[] r7, String[] r8) {
        int r0 = r7.length;
        Constructor r1 = null;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L20;
        Constructor r3 = r7[r2];
        Class<?>[] r4 = r3.getParameterTypes();
        if (r8 == null) goto L10;
        if (r4.length == r8.length) goto L10;
    L19:
        r2 = r2 + 1;
    L10:
        if (r4.length > 0) goto L12;
    L14:
        if (r1 != null) goto L16;
    L18:
        r1 = r3;
        goto L19
    L16:
        if (r1.getParameterTypes().length < r4.length) goto L18;
    L12:
        if (r4[r4.length - 1].getName().equals("kotlin.jvm.internal.DefaultConstructorMarker") == false) goto L14;
    L20:
        return r1;
    }

    public static Annotation[][] getParameterAnnotations(Constructor r10) {
        Annotation[][] r0 = r10.getParameterAnnotations();
        Type r1 = JSON.getMixInAnnotations(r10.getDeclaringClass());
        Constructor r3 = null;
        if ((r1 instanceof Class) == false) goto L5;
        Class r2 = (Class) r1;
    L6:
        if (r2 == null) goto L27;
        Class<?>[] r11 = r10.getParameterTypes();
        ArrayList r4 = new ArrayList(2);
        Class<?> r5 = r2.getEnclosingClass();
    L8:
        if (r5 == null) goto L10;
        r4.add(r5);
        r5 = r5.getEnclosingClass();
        goto L8
    L10:
        int r6 = r4.size();
        Class r7 = r2;
    L11:
        if (r7 == null) goto L22;
        if (r7 == Object.class) goto L22;
        if (r6 == 0) goto L19;
        Class<?>[] r8 = new Class[r11.length + r6];     // Catch: NoSuchMethodException -> L21
        System.arraycopy(r11, 0, r8, r6, r11.length);     // Catch: NoSuchMethodException -> L21
        int r9 = r6;
    L16:
        if (r9 <= 0) goto L18;
        int r12 = r9 - 1;     // Catch: NoSuchMethodException -> L21
        r8[r12] = (Class) r4.get(r12);     // Catch: NoSuchMethodException -> L21
        r9 = r9 - 1;     // Catch: NoSuchMethodException -> L21
        goto L16
    L18:
        Constructor r13 = r2.getDeclaredConstructor(r8);     // Catch: NoSuchMethodException -> L21
    L20:
        r3 = r13;
        goto L22
    L19:
        r13 = r2.getDeclaredConstructor(r11);     // Catch: NoSuchMethodException -> L21
    L21:
        r6 = r6 - 1;
        r7 = r7.getSuperclass();
    L22:
        if (r3 != null) goto L24;
        return r0;
    L24:
        Annotation[][] r14 = r3.getParameterAnnotations();
        if (r14 == null) goto L27;
        return r14;
    L27:
        return r0;
    L5:
        r2 = null;
        goto L6
    }

    public static Annotation[][] getParameterAnnotations(Method r5) {
        Annotation[][] r0 = r5.getParameterAnnotations();
        Type r1 = JSON.getMixInAnnotations(r5.getDeclaringClass());
        Method r3 = null;
        if ((r1 instanceof Class) == false) goto L5;
        Class r2 = (Class) r1;
    L6:
        if (r2 == null) goto L19;
        String r4 = r5.getName();
        Class<?>[] r6 = r5.getParameterTypes();
    L8:
        if (r2 == null) goto L14;
        if (r2 == Object.class) goto L14;
        r3 = r2.getDeclaredMethod(r4, r6);     // Catch: NoSuchMethodException -> L13
    L13:
        r2 = r2.getSuperclass();
    L14:
        if (r3 != null) goto L16;
        return r0;
    L16:
        Annotation[][] r7 = r3.getParameterAnnotations();
        if (r7 == null) goto L19;
        return r7;
    L19:
        return r0;
    L5:
        r2 = null;
        goto L6
    }

    public static int getParserFeatures(Class<?> r1) {
        JSONType r2 = (JSONType) getAnnotation(r1, JSONType.class);
        if (r2 != null) goto L7;
        return 0;
    L7:
        return Feature.of(r2.parseFeatures());
    }

    private static String getPropertyNameByCompatibleFieldName(Map<String, Field> r1, String r2, String r3, int r4) {
        if (compatibleWithFieldName == true) goto L5;
        return r3;
    L5:
        if (r1.containsKey(r3) == true) goto L11;
        String r5 = r2.substring(r4);
        if (r1.containsKey(r5) == true) goto L9;
        return r3;
    L9:
        return r5;
    L11:
        return r3;
    }

    public static String getPropertyNameByMethodName(String r2) {
        return Character.toLowerCase(r2.charAt(3)) + r2.substring(4);
    }

    public static Class<?> getRawClass(Type r3) {
        if ((r3 instanceof Class) == false) goto L7;
        return (Class) r3;
    L7:
        if ((r3 instanceof ParameterizedType) == false) goto L12;
        Type r4 = ((ParameterizedType) r3).getRawType();
    L10:
        return getRawClass(r4);
    L12:
        if ((r3 instanceof WildcardType) == false) goto L19;
        Type[] r5 = ((WildcardType) r3).getUpperBounds();
        if (r5.length != 1) goto L17;
        r4 = r5[0];
        goto L10
    L17:
        throw new JSONException("TODO");
    L19:
        throw new JSONException("TODO");
    }

    public static int getSerializeFeatures(Class<?> r1) {
        JSONType r2 = (JSONType) getAnnotation(r1, JSONType.class);
        if (r2 != null) goto L7;
        return 0;
    L7:
        return SerializerFeature.of(r2.serialzeFeatures());
    }

    public static JSONField getSuperMethodAnnotation(Class<?> r14, Method r15) {
        Class<?>[] r0 = r14.getInterfaces();
        if (r0.length <= 0) goto L29;
        Class<?>[] r1 = r15.getParameterTypes();
        int r4 = r0.length;
        int r5 = 0;
    L5:
        if (r5 >= r4) goto L29;
        Method[] r6 = r0[r5].getMethods();
        int r7 = r6.length;
        int r8 = 0;
    L7:
        if (r8 >= r7) goto L28;
        Method r9 = r6[r8];
        Class<?>[] r10 = r9.getParameterTypes();
        if (r10.length != r1.length) goto L27;
        if (r9.getName().equals(r15.getName()) == false) goto L27;
        int r11 = 0;
    L16:
        if (r11 >= r1.length) goto L21;
        if (r10[r11].equals(r1[r11]) == false) goto L19;
        r11 = r11 + 1;
        goto L16
    L19:
        boolean r12 = false;
    L22:
        if (r12 == false) goto L27;
        JSONField r13 = (JSONField) getAnnotation(r9, JSONField.class);
        if (r13 == null) goto L27;
        return r13;
    L21:
        r12 = true;
    L27:
        r8 = r8 + 1;
        goto L7
    L28:
        r5 = r5 + 1;
    L29:
        Class<? super Object> r16 = r14.getSuperclass();
        if (r16 != null) goto L33;
        return null;
    L33:
        if (Modifier.isAbstract(r16.getModifiers()) == false) goto L56;
        Class<?>[] r2 = r15.getParameterTypes();
        Method[] r17 = r16.getMethods();
        int r18 = r17.length;
        int r19 = 0;
    L35:
        if (r19 >= r18) goto L56;
        Method r20 = r17[r19];
        Class<?>[] r21 = r20.getParameterTypes();
        if (r21.length != r2.length) goto L55;
        if (r20.getName().equals(r15.getName()) == false) goto L55;
        int r22 = 0;
    L44:
        if (r22 >= r2.length) goto L49;
        if (r21[r22].equals(r2[r22]) == false) goto L47;
        r22 = r22 + 1;
        goto L44
    L47:
        boolean r23 = false;
    L50:
        if (r23 == false) goto L55;
        JSONField r24 = (JSONField) getAnnotation(r20, JSONField.class);
        if (r24 == null) goto L55;
        return r24;
    L49:
        r23 = true;
    L55:
        r19 = r19 + 1;
    L56:
        return null;
    }

    private static Type getWildcardTypeUpperBounds(Type r1) {
        if ((r1 instanceof WildcardType) == false) goto L9;
        Type[] r2 = ((WildcardType) r1).getUpperBounds();
        if (r2.length > 0) goto L10;
        return Object.class;
    L10:
        return r2[0];
    L9:
        return r1;
    }

    public static Annotation getXmlAccessorType(Class r1) {
        if (class_XmlAccessorType != null) goto L10;
        if (classXmlAccessorType_error == true) goto L10;
        class_XmlAccessorType = Class.forName("javax.xml.bind.annotation.XmlAccessorType");     // Catch: Throwable -> L8
    L8:
        classXmlAccessorType_error = true;
    L10:
        if (class_XmlAccessorType != null) goto L14;
        return null;
    L14:
        return getAnnotation(r1, class_XmlAccessorType);
    }

    public static int intValue(BigDecimal r2) {
        if (r2 != null) goto L5;
        return 0;
    L5:
        int r0 = r2.scale();
        if (r0 < (-100)) goto L12;
        if (r0 > 100) goto L12;
        return r2.intValue();
    L12:
        return r2.intValueExact();
    }

    public static boolean isAnnotationPresentManyToMany(Method r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (class_ManyToMany != null) goto L13;
        if (class_ManyToMany_error == true) goto L13;
        class_ManyToMany = Class.forName("javax.persistence.ManyToMany");     // Catch: Throwable -> L11
    L11:
        class_ManyToMany_error = true;
    L13:
        if (class_ManyToMany != null) goto L15;
        return false;
    L15:
        if (r3.isAnnotationPresent(class_OneToMany) == false) goto L17;
    L18:
        return true;
    L17:
        if (r3.isAnnotationPresent(class_ManyToMany) == true) goto L18;
        return false;
    }

    public static boolean isAnnotationPresentOneToMany(Method r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (class_OneToMany == null) goto L8;
    L12:
        Class<? extends Annotation> r1 = class_OneToMany;
        if (r1 != null) goto L15;
        return false;
    L15:
        if (r3.isAnnotationPresent(r1) == false) goto L21;
        return true;
    L21:
        return false;
    L8:
        if (class_OneToMany_error == true) goto L12;
        class_OneToMany = Class.forName("javax.persistence.OneToMany");     // Catch: Throwable -> L11
    L11:
        class_OneToMany_error = true;
        goto L12
    }

    public static boolean isClob(Class r1) {
        if (class_Clob != null) goto L10;
        if (class_Clob_error == true) goto L10;
        class_Clob = Class.forName("java.sql.Clob");     // Catch: Throwable -> L8
    L8:
        class_Clob_error = true;
    L10:
        if (class_Clob != null) goto L14;
        return false;
    L14:
        return class_Clob.isAssignableFrom(r1);
    }

    public static boolean isGenericParamType(Type r3) {
        if ((r3 instanceof ParameterizedType) == false) goto L6;
        return true;
    L6:
        if ((r3 instanceof Class) == false) goto L14;
        Type r4 = ((Class) r3).getGenericSuperclass();
        if (r4 != Object.class) goto L10;
    L12:
        return false;
    L10:
        if (isGenericParamType(r4) == false) goto L12;
        return true;
    L14:
        return false;
    }

    public static boolean isHibernateInitialized(Object r6) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if (method_HibernateIsInitialized == null) goto L8;
    L12:
        Method r1 = method_HibernateIsInitialized;
        if (r1 != null) goto L21;
    L17:
        return true;
    L21:
        return ((Boolean) r1.invoke(null, new Object[]{r6})).booleanValue();
    L8:
        if (method_HibernateIsInitialized_error == true) goto L12;
        method_HibernateIsInitialized = Class.forName("org.hibernate.Hibernate").getMethod("isInitialized", new Class[]{Object.class});     // Catch: Throwable -> L11
    L11:
        method_HibernateIsInitialized_error = true;
        goto L12
    }

    private static boolean isJSONTypeIgnore(Class<?> r5, String r6) {
        JSONType r0 = (JSONType) getAnnotation(r5, JSONType.class);
        if (r0 == null) goto L22;
        String[] r2 = r0.includes();
        if (r2.length <= 0) goto L14;
        int r7 = 0;
    L8:
        if (r7 >= r2.length) goto L13;
        if (r6.equals(r2[r7]) == true) goto L11;
        r7 = r7 + 1;
        goto L8
    L11:
        return false;
    L13:
        return true;
    L14:
        String[] r1 = r0.ignores();
        int r3 = 0;
    L16:
        if (r3 >= r1.length) goto L22;
        if (r6.equals(r1[r3]) == true) goto L19;
        r3 = r3 + 1;
        goto L16
    L19:
        return true;
    L22:
        if (r5.getSuperclass() != Object.class) goto L24;
    L27:
        return false;
    L24:
        if (r5.getSuperclass() == null) goto L27;
        return isJSONTypeIgnore(r5.getSuperclass(), r6);
    }

    public static boolean isJacksonCreator(Method r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (class_JacksonCreator == null) goto L8;
    L12:
        Class<? extends Annotation> r1 = class_JacksonCreator;
        if (r1 != null) goto L15;
        return false;
    L15:
        if (r3.isAnnotationPresent(r1) == false) goto L21;
        return true;
    L21:
        return false;
    L8:
        if (class_JacksonCreator_error == true) goto L12;
        class_JacksonCreator = Class.forName("com.fasterxml.jackson.annotation.JsonCreator");     // Catch: Throwable -> L11
    L11:
        class_JacksonCreator_error = true;
        goto L12
    }

    public static boolean isKotlin(Class r2) {
        if (kotlin_metadata != null) goto L10;
        if (kotlin_metadata_error == true) goto L10;
        kotlin_metadata = Class.forName("kotlin.Metadata");     // Catch: Throwable -> L8
    L8:
        kotlin_metadata_error = true;
    L10:
        if (kotlin_metadata != null) goto L12;
    L14:
        return false;
    L12:
        if (r2.isAnnotationPresent(kotlin_metadata) == false) goto L14;
        return true;
    }

    private static boolean isKotlinIgnore(Class r6, String r7) {
        if (kotlinIgnores != null) goto L10;
        if (kotlinIgnores_error == true) goto L10;
        HashMap r2 = new HashMap();     // Catch: Throwable -> L8
        r2.put(Class.forName("kotlin.ranges.c"), new String[]{"getEndInclusive", "isEmpty"});     // Catch: Throwable -> L8
        r2.put(Class.forName("kotlin.ranges.IntRange"), new String[]{"getEndInclusive", "isEmpty"});     // Catch: Throwable -> L8
        r2.put(Class.forName("kotlin.ranges.k"), new String[]{"getEndInclusive", "isEmpty"});     // Catch: Throwable -> L8
        r2.put(Class.forName("kotlin.ranges.e"), new String[]{"getEndInclusive", "isEmpty"});     // Catch: Throwable -> L8
        r2.put(Class.forName("kotlin.ranges.d"), new String[]{"getEndInclusive", "isEmpty"});     // Catch: Throwable -> L8
        kotlinIgnores = r2;     // Catch: Throwable -> L8
    L8:
        kotlinIgnores_error = true;
    L10:
        if (kotlinIgnores != null) goto L12;
        return false;
    L12:
        String[] r8 = kotlinIgnores.get(r6);
        if (r8 != null) goto L15;
    L17:
        return false;
    L15:
        if (Arrays.binarySearch(r8, r7) < 0) goto L17;
        return true;
    }

    public static boolean isNumber(String r4) {
        int r1 = 0;
    L4:
        if (r1 >= r4.length()) goto L18;
        char r2 = r4.charAt(r1);
        if (r2 != '+') goto L8;
    L15:
        if (r1 == 0) goto L17;
        return false;
    L17:
        r1 = r1 + 1;
        goto L4
    L8:
        if (r2 == '-') goto L15;
        if (r2 < '0') goto L14;
        if (r2 <= '9') goto L17;
    L14:
        return false;
    L18:
        return true;
    }

    public static boolean isPath(Class<?> r1) {
        if (pathClass == null) goto L5;
    L9:
        Class<?> r0 = pathClass;
        if (r0 != null) goto L12;
        return false;
    L12:
        return r0.isAssignableFrom(r1);
    L5:
        if (pathClass_error == true) goto L9;
        pathClass = Class.forName("java.nio.file.Path");     // Catch: Throwable -> L8
    L8:
        pathClass_error = true;
        goto L9
    }

    public static boolean isProxy(Class<?> r6) {
        Class<?>[] r7 = r6.getInterfaces();
        int r0 = r7.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L19;
        String r3 = r7[r2].getName();
        if (r3.equals("net.sf.cglib.proxy.Factory") == true) goto L18;
        if (r3.equals("org.springframework.cglib.proxy.Factory") == true) goto L18;
        if (r3.equals("javassist.util.proxy.ProxyObject") == true) goto L18;
        if (r3.equals("org.apache.ibatis.javassist.util.proxy.ProxyObject") == true) goto L18;
        if (r3.equals("org.hibernate.proxy.HibernateProxy") == true) goto L16;
        r2 = r2 + 1;
        goto L3
    L16:
        return true;
    L18:
        return true;
    L19:
        return false;
    }

    public static boolean isTransient(Method r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (transientClassInited == false) goto L20;
    L13:
        Class<? extends Annotation> r1 = transientClass;
        if (r1 != null) goto L16;
        return false;
    L16:
        if (getAnnotation(r3, r1) == null) goto L23;
        return true;
    L23:
        return false;
    L20:
        transientClass = Class.forName("java.beans.Transient");     // Catch: Throwable -> L9 Exception -> L19
    L9:
        th = move-exception;
        transientClassInited = true;
        throw th;
    L12:
        transientClassInited = true;
        goto L13
    }

    public static boolean isXmlField(Class r5) {
        if (class_XmlAccessorType != null) goto L10;
        if (classXmlAccessorType_error == true) goto L10;
        class_XmlAccessorType = Class.forName("javax.xml.bind.annotation.XmlAccessorType");     // Catch: Throwable -> L8
    L8:
        classXmlAccessorType_error = true;
    L10:
        if (class_XmlAccessorType != null) goto L12;
        return false;
    L12:
        Annotation r6 = getAnnotation(r5, class_XmlAccessorType);
        if (r6 != null) goto L16;
        return false;
    L16:
        if (method_XmlAccessorType_value != null) goto L23;
        if (classXmlAccessorType_error == true) goto L23;
        method_XmlAccessorType_value = class_XmlAccessorType.getMethod("value", new Class[0]);     // Catch: Throwable -> L21
    L21:
        classXmlAccessorType_error = true;
    L23:
        if (method_XmlAccessorType_value != null) goto L26;
        return false;
    L26:
        if (classXmlAccessorType_error == false) goto L51;
    L30:
        Object r7 = null;
    L31:
        if (r7 != null) goto L34;
        return false;
    L34:
        if (class_XmlAccessType != null) goto L41;
        if (classXmlAccessorType_error == true) goto L41;
        class_XmlAccessType = Class.forName("javax.xml.bind.annotation.XmlAccessType");     // Catch: Throwable -> L39
        field_XmlAccessType_FIELD = class_XmlAccessType.getField("FIELD");     // Catch: Throwable -> L39
        field_XmlAccessType_FIELD_VALUE = field_XmlAccessType_FIELD.get(null);     // Catch: Throwable -> L39
    L39:
        classXmlAccessorType_error = true;
    L41:
        if (r7 == field_XmlAccessType_FIELD_VALUE) goto L53;
        return false;
    L53:
        return true;
    L51:
        r7 = method_XmlAccessorType_value.invoke(r6, new Object[0]);     // Catch: Throwable -> L29
    L29:
        classXmlAccessorType_error = true;
        goto L30
    }

    public static Class<?> loadClass(String r1) {
        return loadClass(r1, null);
    }

    public static Class<?> loadClass(String r1, ClassLoader r2) {
        return loadClass(r1, r2, false);
    }

    public static Class<?> loadClass(String r5, ClassLoader r6, boolean r7) {
        if (r5 != null) goto L4;
        return null;
    L4:
        if (r5.length() != 0) goto L6;
        return null;
    L6:
        if (r5.length() > 128) goto L50;
        Class<?> r0 = mappings.get(r5);
        if (r0 == null) goto L12;
        return r0;
    L12:
        if (r5.charAt(0) != '[') goto L16;
        return Array.newInstance(loadClass(r5.substring(1), r6), 0).getClass();
    L16:
        if (r5.startsWith("L") == true) goto L18;
    L21:
        if (r6 != null) goto L45;
    L43:
        ClassLoader r1 = Thread.currentThread().getContextClassLoader();     // Catch: Throwable -> L41
        if (r1 == null) goto L47;
        if (r1 == r6) goto L47;
        r0 = r1.loadClass(r5);     // Catch: Throwable -> L41
        if (r7 == false) goto L34;
        mappings.put(r5, r0);     // Catch: Throwable -> L41
    L34:
        return r0;
    L47:
        r0 = Class.forName(r5);     // Catch: Throwable -> L42
        if (r7 == false) goto L38;
        mappings.put(r5, r0);     // Catch: Throwable -> L42
    L38:
        return r0;
    L45:
        r0 = r6.loadClass(r5);     // Catch: Throwable -> L26
        if (r7 == false) goto L25;
        mappings.put(r5, r0);     // Catch: Throwable -> L26
    L25:
        return r0;
    L26:
        th = move-exception;
        th.printStackTrace();
        goto L43
    L18:
        if (r5.endsWith(";") == false) goto L21;
        return loadClass(r5.substring(1, r5.length() - 1), r6);
    L50:
        return null;
    }

    public static long longExtractValue(Number r2) {
        if ((r2 instanceof BigDecimal) == false) goto L7;
        return ((BigDecimal) r2).longValueExact();
    L7:
        return r2.longValue();
    }

    public static long longValue(BigDecimal r2) {
        if (r2 != null) goto L5;
        return 0;
    L5:
        int r0 = r2.scale();
        if (r0 < (-100)) goto L12;
        if (r0 > 100) goto L12;
        return r2.longValue();
    L12:
        return r2.longValueExact();
    }

    private static ParameterizedType makeParameterizedType(Class<?> r4, Type[] r5, Map<TypeVariable, Type> r6) {
        int r0 = r5.length;
        Type[] r1 = new Type[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L6;
        r1[r2] = getActualType(r5[r2], r6);
        r2 = r2 + 1;
        goto L3
    L6:
        return new ParameterizedTypeImpl(r1, null, r4);
    }

    static int num(char r2, char r3) {
        if (r2 >= '0') goto L5;
        return -1;
    L5:
        if (r2 > '9') goto L12;
        if (r3 < '0') goto L13;
        if (r3 <= '9') goto L9;
        return -1;
    L9:
        return ((r2 - '0') * 10) + (r3 - '0');
    L13:
        return -1;
    L12:
        return -1;
    }

    static int num(char r2, char r3, char r4, char r5) {
        if (r2 >= '0') goto L5;
        return -1;
    L5:
        if (r2 > '9') goto L16;
        if (r3 < '0') goto L17;
        if (r3 > '9') goto L18;
        if (r4 < '0') goto L19;
        if (r4 > '9') goto L20;
        if (r5 < '0') goto L21;
        if (r5 <= '9') goto L13;
        return -1;
    L13:
        return ((((r2 - '0') * 1000) + ((r3 - '0') * 100)) + ((r4 - '0') * 10)) + (r5 - '0');
    L21:
        return -1;
    L20:
        return -1;
    L19:
        return -1;
    L18:
        return -1;
    L17:
        return -1;
    L16:
        return -1;
    }

    static int num(char r2, char r3, char r4, char r5, char r6, char r7, char r8, char r9, char r10) {
        if (r2 >= '0') goto L5;
        return -1;
    L5:
        if (r2 > '9') goto L26;
        if (r3 < '0') goto L27;
        if (r3 > '9') goto L28;
        if (r4 < '0') goto L29;
        if (r4 > '9') goto L30;
        if (r5 < '0') goto L31;
        if (r5 > '9') goto L32;
        if (r6 < '0') goto L33;
        if (r6 > '9') goto L34;
        if (r7 < '0') goto L35;
        if (r7 > '9') goto L36;
        if (r8 < '0') goto L37;
        if (r8 > '9') goto L38;
        if (r9 < '0') goto L39;
        if (r9 > '9') goto L40;
        if (r10 < '0') goto L41;
        if (r10 <= '9') goto L23;
        return -1;
    L23:
        return (((((((((r2 - '0') * 100000000) + ((r3 - '0') * ExceptionCode.CRASH_EXCEPTION)) + ((r4 - '0') * 1000000)) + ((r5 - '0') * 100000)) + ((r6 - '0') * HwBuildEx.VersionCodes.CUR_DEVELOPMENT)) + ((r7 - '0') * 1000)) + ((r8 - '0') * 100)) + ((r9 - '0') * 10)) + (r10 - '0');
    L41:
        return -1;
    L40:
        return -1;
    L39:
        return -1;
    L38:
        return -1;
    L37:
        return -1;
    L36:
        return -1;
    L35:
        return -1;
    L34:
        return -1;
    L33:
        return -1;
    L32:
        return -1;
    L31:
        return -1;
    L30:
        return -1;
    L29:
        return -1;
    L28:
        return -1;
    L27:
        return -1;
    L26:
        return -1;
    }

    public static double parseDouble(String r9) {
        int r0 = r9.length();
        if (r0 > 10) goto L5;
        long r1 = 0;
        int r3 = 0;
        boolean r4 = false;
        int r5 = 0;
    L7:
        if (r3 >= r0) goto L26;
        char r6 = r9.charAt(r3);
        if (r6 != '-') goto L13;
        if (r3 != 0) goto L13;
        r4 = true;
    L23:
        r3 = r3 + 1;
    L13:
        if (r6 != '.') goto L19;
        if (r5 != 0) goto L16;
        r5 = (r0 - r3) - 1;
        goto L23
    L16:
        return Double.parseDouble(r9);
    L19:
        if (r6 < '0') goto L25;
        if (r6 > '9') goto L25;
        r1 = (r1 * 10) + ((long) (r6 - '0'));
    L25:
        return Double.parseDouble(r9);
    L26:
        if (r4 == false) goto L28;
        r1 = -r1;
    L28:
        switch(r5) {
            case 0: goto L43;
            case 1: goto L41;
            case 2: goto L40;
            case 3: goto L39;
            case 4: goto L38;
            case 5: goto L37;
            case 6: goto L36;
            case 7: goto L35;
            case 8: goto L34;
            case 9: goto L31;
            default: goto L30;
        };
    L31:
        double r2 = r1;
        double r7 = 1.0E9d;
    L33:
        return r2 / r7;
    L34:
        r2 = r1;
        r7 = 1.0E8d;
        goto L33
    L35:
        r2 = r1;
        r7 = 1.0E7d;
        goto L33
    L36:
        r2 = r1;
        r7 = 1000000.0d;
        goto L33
    L37:
        r2 = r1;
        r7 = 100000.0d;
        goto L33
    L38:
        r2 = r1;
        r7 = 10000.0d;
        goto L33
    L39:
        r2 = r1;
        r7 = 1000.0d;
        goto L33
    L40:
        r2 = r1;
        r7 = 100.0d;
        goto L33
    L41:
        r2 = r1;
        r7 = 10.0d;
        goto L33
    L30:
        return Double.parseDouble(r9);
    L43:
        return r1;
    L5:
        return Double.parseDouble(r9);
    }

    public static float parseFloat(String r9) {
        int r0 = r9.length();
        if (r0 >= 10) goto L5;
        long r1 = 0;
        int r3 = 0;
        boolean r4 = false;
        int r5 = 0;
    L7:
        if (r3 >= r0) goto L26;
        char r6 = r9.charAt(r3);
        if (r6 != '-') goto L13;
        if (r3 != 0) goto L13;
        r4 = true;
    L23:
        r3 = r3 + 1;
    L13:
        if (r6 != '.') goto L19;
        if (r5 != 0) goto L16;
        r5 = (r0 - r3) - 1;
        goto L23
    L16:
        return Float.parseFloat(r9);
    L19:
        if (r6 < '0') goto L25;
        if (r6 > '9') goto L25;
        r1 = (r1 * 10) + ((long) (r6 - '0'));
    L25:
        return Float.parseFloat(r9);
    L26:
        if (r4 == false) goto L28;
        r1 = -r1;
    L28:
        switch(r5) {
            case 0: goto L43;
            case 1: goto L41;
            case 2: goto L40;
            case 3: goto L39;
            case 4: goto L38;
            case 5: goto L37;
            case 6: goto L36;
            case 7: goto L35;
            case 8: goto L34;
            case 9: goto L31;
            default: goto L30;
        };
    L31:
        float r10 = r1;
        float r2 = 1.0E9f;
    L33:
        return r10 / r2;
    L34:
        r10 = r1;
        r2 = 1.0E8f;
        goto L33
    L35:
        r10 = r1;
        r2 = 1.0E7f;
        goto L33
    L36:
        r10 = r1;
        r2 = 1000000.0f;
        goto L33
    L37:
        r10 = r1;
        r2 = 100000.0f;
        goto L33
    L38:
        r10 = r1;
        r2 = 10000.0f;
        goto L33
    L39:
        r10 = r1;
        r2 = 1000.0f;
        goto L33
    L40:
        r10 = r1;
        r2 = 100.0f;
        goto L33
    L41:
        r10 = r1;
        r2 = 10.0f;
        goto L33
    L30:
        return Float.parseFloat(r9);
    L43:
        return r1;
    L5:
        return Float.parseFloat(r9);
    }

    static void setAccessible(AccessibleObject r1) {
        if (setAccessibleEnable == true) goto L6;
        return;
    L6:
        if (r1.isAccessible() == false) goto L13;
        return;
    L13:
        r1.setAccessible(true);     // Catch: AccessControlException -> L11
        return;
    L11:
        setAccessibleEnable = false;
    }

    public static short shortValue(BigDecimal r2) {
        if (r2 != null) goto L5;
        return 0;
    L5:
        int r0 = r2.scale();
        if (r0 < (-100)) goto L12;
        if (r0 > 100) goto L12;
        return r2.shortValue();
    L12:
        return r2.shortValueExact();
    }

    public static Locale toLocale(String r4) {
        String[] r5 = r4.split("_");
        if (r5.length != 1) goto L7;
        return new Locale(r5[0]);
    L7:
        if (r5.length != 2) goto L11;
        return new Locale(r5[0], r5[1]);
    L11:
        return new Locale(r5[0], r5[1], r5[2]);
    }

    public static Type unwrapOptional(Type r3) {
        if (optionalClassInited == true) goto L12;
        optionalClass = Class.forName("java.util.Optional");     // Catch: Throwable -> L7 Exception -> L17
    L7:
        th = move-exception;
        optionalClassInited = true;
        throw th;
    L10:
        optionalClassInited = true;
    L12:
        if ((r3 instanceof ParameterizedType) == false) goto L20;
        ParameterizedType r0 = (ParameterizedType) r3;
        if (r0.getRawType() == optionalClass) goto L16;
        return r3;
    L16:
        return r0.getActualTypeArguments()[0];
    L20:
        return r3;
    }
}
