package com.tradplus.ads.common.serialization.parser;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONArray;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.JSONObject;
import com.tradplus.ads.common.serialization.JSONPObject;
import com.tradplus.ads.common.serialization.JSONPath;
import com.tradplus.ads.common.serialization.PropertyNamingStrategy;
import com.tradplus.ads.common.serialization.TypeReference;
import com.tradplus.ads.common.serialization.annotation.JSONCreator;
import com.tradplus.ads.common.serialization.annotation.JSONField;
import com.tradplus.ads.common.serialization.annotation.JSONType;
import com.tradplus.ads.common.serialization.asm.ClassReader;
import com.tradplus.ads.common.serialization.asm.TypeCollector;
import com.tradplus.ads.common.serialization.parser.deserializer.ASMDeserializerFactory;
import com.tradplus.ads.common.serialization.parser.deserializer.ArrayListTypeFieldDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.AutowiredObjectDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.DefaultFieldDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.EnumCreatorDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.EnumDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.FieldDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.JSONPDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.JavaBeanDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.JavaObjectDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.Jdk8DateCodec;
import com.tradplus.ads.common.serialization.parser.deserializer.MapDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.NumberDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.OptionalCodec;
import com.tradplus.ads.common.serialization.parser.deserializer.PropertyProcessable;
import com.tradplus.ads.common.serialization.parser.deserializer.PropertyProcessableDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.SqlDateDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.StackTraceElementDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.ThrowableDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.TimeDeserializer;
import com.tradplus.ads.common.serialization.serializer.AtomicCodec;
import com.tradplus.ads.common.serialization.serializer.BigDecimalCodec;
import com.tradplus.ads.common.serialization.serializer.BigIntegerCodec;
import com.tradplus.ads.common.serialization.serializer.BooleanCodec;
import com.tradplus.ads.common.serialization.serializer.ByteBufferCodec;
import com.tradplus.ads.common.serialization.serializer.CalendarCodec;
import com.tradplus.ads.common.serialization.serializer.CharArrayCodec;
import com.tradplus.ads.common.serialization.serializer.CharacterCodec;
import com.tradplus.ads.common.serialization.serializer.CollectionCodec;
import com.tradplus.ads.common.serialization.serializer.DateCodec;
import com.tradplus.ads.common.serialization.serializer.FloatCodec;
import com.tradplus.ads.common.serialization.serializer.IntegerCodec;
import com.tradplus.ads.common.serialization.serializer.LongCodec;
import com.tradplus.ads.common.serialization.serializer.MiscCodec;
import com.tradplus.ads.common.serialization.serializer.ObjectArrayCodec;
import com.tradplus.ads.common.serialization.serializer.ReferenceCodec;
import com.tradplus.ads.common.serialization.serializer.StringCodec;
import com.tradplus.ads.common.serialization.spi.Module;
import com.tradplus.ads.common.serialization.util.ASMClassLoader;
import com.tradplus.ads.common.serialization.util.ASMUtils;
import com.tradplus.ads.common.serialization.util.FieldInfo;
import com.tradplus.ads.common.serialization.util.IOUtils;
import com.tradplus.ads.common.serialization.util.IdentityHashMap;
import com.tradplus.ads.common.serialization.util.JavaBeanInfo;
import com.tradplus.ads.common.serialization.util.ParameterizedTypeImpl;
import com.tradplus.ads.common.serialization.util.ServiceLoader;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import javax.sql.DataSource;
import javax.sql.RowSet;
import javax.xml.datatype.XMLGregorianCalendar;

/* JADX INFO: loaded from: classes4.dex */
public class ParserConfig {
    public static final boolean AUTO_SUPPORT = false;
    private static final String[] AUTO_TYPE_ACCEPT_LIST = null;
    public static final String[] DENYS = null;
    public static final String[] DENYS_INTERNAL = null;
    private static final long[] INTERNAL_WHITELIST_HASHCODES = null;
    public static final boolean SAFE_MODE = false;
    private static boolean awtError;
    public static ParserConfig global;
    private static boolean guavaError;
    private static boolean jdk8Error;
    private static boolean jodaError;
    private long[] acceptHashCodes;
    private boolean asmEnable;
    protected ASMDeserializerFactory asmFactory;
    private volatile List<AutoTypeCheckHandler> autoTypeCheckHandlers;
    private boolean autoTypeSupport;
    public boolean compatibleWithJavaBean;
    protected ClassLoader defaultClassLoader;
    private long[] denyHashCodes;
    private final IdentityHashMap<Type, ObjectDeserializer> deserializers;
    public final boolean fieldBased;
    private long[] internalDenyHashCodes;
    private boolean jacksonCompatible;
    private final IdentityHashMap<Type, IdentityHashMap<Type, ObjectDeserializer>> mixInDeserializers;
    private List<Module> modules;
    public PropertyNamingStrategy propertyNamingStrategy;
    private boolean safeMode;
    public final SymbolTable symbolTable;
    private final ConcurrentMap<String, Class<?>> typeMapping;

    public interface AutoTypeCheckHandler {
        Class<?> handler(String r1, Class<?> r2, int r3);
    }

    static {
        DENYS_INTERNAL = splitItemsFormProperty(IOUtils.getStringProperty("fastjson.parser.deny.internal"));
        DENYS = splitItemsFormProperty(IOUtils.getStringProperty("fastjson.parser.deny"));
        AUTO_SUPPORT = "true".equals(IOUtils.getStringProperty("fastjson.parser.autoTypeSupport"));
        SAFE_MODE = "true".equals(IOUtils.getStringProperty("fastjson.parser.safeMode"));
        String[] r0 = splitItemsFormProperty(IOUtils.getStringProperty("fastjson.parser.autoTypeAccept"));
        if (r0 != null) goto L5;
        r0 = new String[0];
    L5:
        AUTO_TYPE_ACCEPT_LIST = r0;
        INTERNAL_WHITELIST_HASHCODES = new long[]{-9013707057526259810L, -8773806119481270567L, -8421588593326113468L, -8070393259084821111L, -7858127399773263546L, -7043543676283957292L, -6976602508726000783L, -6293031534589903644L, -6081111809668363619L, -5779433778261875721L, -5399450433995651784L, -4540135604787511831L, -4207865850564917696L, -3950343444501679205L, -3714900953609113456L, -3393714734093696063L, -3378497329992063044L, -2631228350337215662L, -2551988546877734201L, -2473987886800209058L, -2265617974881722705L, -1759511109484434299L, -1477946458560579955L, -816725787720647462L, -520183782617964618L, 59775428743665658L, 484499585846206473L, 532945107123976213L, 711449177569584898L, 829148494126372070L, 956883420092542580L, 1233162291719202522L, 1696465274354442213L, 1863557081881630420L, 2238472697200138595L, 2380202963256720577L, 2643099543618286743L, 2793877891138577121L, 3804572268889088203L, 4567982875926242015L, 4784070066737926537L, 4960004821520561233L, 5348524593377618456L, 5454920836284873808L, 5695987590363189151L, 6073645722991901167L, 6114875255374330593L, 6137737446243999215L, 6160752908990493848L, 6939315124833099497L, 7048426940343117278L, 7267793227937552092L, 8331868837379820532L, 8357451534615459155L, 8890227807433646566L, 9166532985682478006L, 9215131087512669423L};
        global = new ParserConfig();
        awtError = false;
        jdk8Error = false;
        jodaError = false;
        guavaError = false;
    }

    public ParserConfig() {
        this(false);
    }

    public ParserConfig(ASMDeserializerFactory r3) {
        this(r3, null, false);
    }

    private ParserConfig(ASMDeserializerFactory r6, ClassLoader r7, boolean r8) {
        this.deserializers = new IdentityHashMap();
        this.mixInDeserializers = new IdentityHashMap(16);
        this.typeMapping = new ConcurrentHashMap(16, 0.75f, 1);
        this.asmEnable = !ASMUtils.IS_ANDROID;
        this.symbolTable = new SymbolTable(4096);
        this.autoTypeSupport = AUTO_SUPPORT;
        this.jacksonCompatible = false;
        this.compatibleWithJavaBean = TypeUtils.compatibleWithJavaBean;
        this.modules = new ArrayList();
        this.safeMode = SAFE_MODE;
        this.denyHashCodes = new long[]{-9164606388214699518L, -8720046426850100497L, -8649961213709896794L, -8165637398350707645L, -8109300701639721088L, -7966123100503199569L, -7921218830998286408L, -7775351613326101303L, -7768608037458185275L, -7766605818834748097L, -6835437086156813536L, -6316154655839304624L, -6179589609550493385L, -6149093380703242441L, -6025144546313590215L, -5939269048541779808L, -5885964883385605994L, -5764804792063216819L, -5472097725414717105L, -5194641081268104286L, -5076846148177416215L, -4837536971810737970L, -4703320437989596122L, -4608341446948126581L, -4537258998789938600L, -4438775680185074100L, -4314457471973557243L, -4150995715611818742L, -4082057040235125754L, -3975378478825053783L, -3935185854875733362L, -3319207949486691020L, -3077205613010077203L, -3053747177772160511L, -2995060141064716555L, -2825378362173150292L, -2533039401923731906L, -2439930098895578154L, -2378990704010641148L, -2364987994247679115L, -2262244760619952081L, -2192804397019347313L, -2095516571388852610L, -1872417015366588117L, -1650485814983027158L, -1589194880214235129L, -965955008570215305L, -905177026366752536L, -831789045734283466L, -582813228520337988L, -254670111376247151L, -219577392946377768L, -190281065685395680L, -26639035867733124L, -9822483067882491L, 4750336058574309L, 33238344207745342L, 156405680656087946L, 218512992947536312L, 313864100207897507L, 386461436234701831L, 823641066473609950L, 1073634739308289776L, 1153291637701043748L, 1203232727967308606L, 1214780596910349029L, 1459860845934817624L, 1502845958873959152L, 1534439610567445754L, 1698504441317515818L, 1818089308493370394L, 2078113382421334967L, 2164696723069287854L, 2622551729063269307L, 2653453629929770569L, 2660670623866180977L, 2731823439467737506L, 2836431254737891113L, 2930861374593775110L, 3085473968517218653L, 3089451460101527857L, 3114862868117605599L, 3129395579983849527L, 3256258368248066264L, 3452379460455804429L, 3547627781654598988L, 3637939656440441093L, 3688179072722109200L, 3718352661124136681L, 3730752432285826863L, 3794316665763266033L, 4000049462512838776L, 4046190361520671643L, 4147696707147271408L, 4193204392725694463L, 4241163808635564644L, 4254584350247334433L, 4814658433570175913L, 4841947709850912914L, 4904007817188630457L, 5100336081510080343L, 5274044858141538265L, 5347909877633654828L, 5450448828334921485L, 5474268165959054640L, 5545425291794704408L, 5596129856135573697L, 5688200883751798389L, 5751393439502795295L, 5944107969236155580L, 6007332606592876737L, 6280357960959217660L, 6456855723474196908L, 6511035576063254270L, 6534946468240507089L, 6584624952928234050L, 6734240326434096246L, 6742705432718011780L, 6854854816081053523L, 7045245923763966215L, 7123326897294507060L, 7179336928365889465L, 7240293012336844478L, 7347653049056829645L, 7375862386996623731L, 7442624256860549330L, 7617522210483516279L, 7658177784286215602L, 8055461369741094911L, 8389032537095247355L, 8409640769019589119L, 8488266005336625107L, 8537233257283452655L, 8838294710098435315L, 9140390920032557669L, 9140416208800006522L};
        long[] r1 = new long[AUTO_TYPE_ACCEPT_LIST.length];
        int r2 = 0;
    L3:
        String[] r3 = AUTO_TYPE_ACCEPT_LIST;
        if (r2 >= r3.length) goto L6;
        r1[r2] = TypeUtils.fnv1a_64(r3[r2]);
        r2 = r2 + 1;
        goto L3
    L6:
        Arrays.sort(r1);
        this.acceptHashCodes = r1;
        this.fieldBased = r8;
        if (r6 == null) goto L9;
    L15:
        this.asmFactory = r6;
        if (r6 != null) goto L18;
        this.asmEnable = false;
    L18:
        initDeserializers();
        addItemsToDeny(DENYS);
        addItemsToDeny0(DENYS_INTERNAL);
        addItemsToAccept(AUTO_TYPE_ACCEPT_LIST);
        return;
    L9:
        if (ASMUtils.IS_ANDROID == true) goto L15;
        if (r7 != null) goto L13;
        r6 = new ASMDeserializerFactory(new ASMClassLoader());     // Catch: Throwable -> L14
    L20:
        goto L15
    L13:
        r6 = new ASMDeserializerFactory(r7);     // Catch: Throwable -> L14
        goto L20
    }

    public ParserConfig(ClassLoader r3) {
        this(null, r3, false);
    }

    public ParserConfig(boolean r2) {
        this(null, null, r2);
    }

    private void addItemsToAccept(String[] r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        int r0 = 0;
    L6:
        if (r0 >= r3.length) goto L8;
        addAccept(r3[r0]);
        r0 = r0 + 1;
        goto L6
    }

    private void addItemsToDeny(String[] r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        int r0 = 0;
    L6:
        if (r0 >= r3.length) goto L8;
        addDeny(r3[r0]);
        r0 = r0 + 1;
        goto L6
    }

    private void addItemsToDeny0(String[] r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        int r0 = 0;
    L6:
        if (r0 >= r3.length) goto L8;
        addDenyInternal(r3[r0]);
        r0 = r0 + 1;
        goto L6
    }

    private static Method getEnumCreator(Class r5, Class r6) {
        Method[] r7 = r5.getMethods();
        int r0 = r7.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L14;
        Method r2 = r7[r1];
        if (Modifier.isStatic(r2.getModifiers()) == false) goto L13;
        if (r2.getReturnType() != r6) goto L13;
        if (r2.getParameterTypes().length != 1) goto L13;
        if (((JSONCreator) r2.getAnnotation(JSONCreator.class)) == null) goto L13;
        return r2;
    L13:
        r1 = r1 + 1;
        goto L3
    L14:
        return null;
    }

    public static Field getFieldFromCache(String r7, Map<String, Field> r8) {
        Field r0 = r8.get(r7);
        if (r0 != null) goto L5;
        r0 = r8.get("_" + r7);
    L5:
        if (r0 != null) goto L7;
        r0 = r8.get("m_" + r7);
    L7:
        if (r0 != null) goto L32;
        char r2 = r7.charAt(0);
        if (r2 < 'a') goto L13;
        if (r2 > 'z') goto L13;
        char[] r1 = r7.toCharArray();
        r1[0] = (char) (r1[0] - ' ');
        r0 = r8.get(new String(r1));
    L13:
        if (r7.length() <= 2) goto L33;
        char r3 = r7.charAt(1);
        if (r7.length() <= 2) goto L34;
        if (r2 < 'a') goto L35;
        if (r2 <= 'z') goto L19;
        return r0;
    L19:
        if (r3 >= 'A') goto L21;
        return r0;
    L21:
        if (r3 > 'Z') goto L38;
        Iterator<Map.Entry<String, Field>> r9 = r8.entrySet().iterator();
    L24:
        if (r9.hasNext() == false) goto L39;
        Map.Entry<String, Field> r4 = r9.next();
        if (r7.equalsIgnoreCase(r4.getKey()) == false) goto L24;
        return r4.getValue();
    L39:
        return r0;
    L38:
        return r0;
    L35:
        return r0;
    L34:
        return r0;
    L33:
        return r0;
    L32:
        return r0;
    }

    public static ParserConfig getGlobalInstance() {
        return global;
    }

    private void initDeserializers() {
        IdentityHashMap<Type, ObjectDeserializer> r0 = this.deserializers;
        MiscCodec r1 = MiscCodec.instance;
        r0.put(SimpleDateFormat.class, r1);
        this.deserializers.put(Timestamp.class, SqlDateDeserializer.instance_timestamp);
        this.deserializers.put(Date.class, SqlDateDeserializer.instance);
        this.deserializers.put(Time.class, TimeDeserializer.instance);
        this.deserializers.put(java.util.Date.class, DateCodec.instance);
        IdentityHashMap<Type, ObjectDeserializer> r2 = this.deserializers;
        CalendarCodec r3 = CalendarCodec.instance;
        r2.put(Calendar.class, r3);
        this.deserializers.put(XMLGregorianCalendar.class, r3);
        this.deserializers.put(JSONObject.class, MapDeserializer.instance);
        IdentityHashMap<Type, ObjectDeserializer> r4 = this.deserializers;
        CollectionCodec r5 = CollectionCodec.instance;
        r4.put(JSONArray.class, r5);
        this.deserializers.put(Map.class, MapDeserializer.instance);
        this.deserializers.put(HashMap.class, MapDeserializer.instance);
        this.deserializers.put(LinkedHashMap.class, MapDeserializer.instance);
        this.deserializers.put(TreeMap.class, MapDeserializer.instance);
        this.deserializers.put(ConcurrentMap.class, MapDeserializer.instance);
        this.deserializers.put(ConcurrentHashMap.class, MapDeserializer.instance);
        this.deserializers.put(Collection.class, r5);
        this.deserializers.put(List.class, r5);
        this.deserializers.put(ArrayList.class, r5);
        IdentityHashMap<Type, ObjectDeserializer> r6 = this.deserializers;
        JavaObjectDeserializer r7 = JavaObjectDeserializer.instance;
        r6.put(Object.class, r7);
        this.deserializers.put(String.class, StringCodec.instance);
        this.deserializers.put(StringBuffer.class, StringCodec.instance);
        this.deserializers.put(StringBuilder.class, StringCodec.instance);
        IdentityHashMap<Type, ObjectDeserializer> r8 = this.deserializers;
        Class r9 = Character.TYPE;
        CharacterCodec r10 = CharacterCodec.instance;
        r8.put(r9, r10);
        this.deserializers.put(Character.class, r10);
        IdentityHashMap<Type, ObjectDeserializer> r11 = this.deserializers;
        Class r12 = Byte.TYPE;
        NumberDeserializer r13 = NumberDeserializer.instance;
        r11.put(r12, r13);
        this.deserializers.put(Byte.class, r13);
        this.deserializers.put(Short.TYPE, r13);
        this.deserializers.put(Short.class, r13);
        this.deserializers.put(Integer.TYPE, IntegerCodec.instance);
        this.deserializers.put(Integer.class, IntegerCodec.instance);
        this.deserializers.put(Long.TYPE, LongCodec.instance);
        this.deserializers.put(Long.class, LongCodec.instance);
        this.deserializers.put(BigInteger.class, BigIntegerCodec.instance);
        this.deserializers.put(BigDecimal.class, BigDecimalCodec.instance);
        this.deserializers.put(Float.TYPE, FloatCodec.instance);
        this.deserializers.put(Float.class, FloatCodec.instance);
        this.deserializers.put(Double.TYPE, r13);
        this.deserializers.put(Double.class, r13);
        IdentityHashMap<Type, ObjectDeserializer> r14 = this.deserializers;
        Class r15 = Boolean.TYPE;
        BooleanCodec r16 = BooleanCodec.instance;
        r14.put(r15, r16);
        this.deserializers.put(Boolean.class, r16);
        this.deserializers.put(Class.class, r1);
        this.deserializers.put(char[].class, new CharArrayCodec());
        this.deserializers.put(AtomicBoolean.class, r16);
        this.deserializers.put(AtomicInteger.class, IntegerCodec.instance);
        this.deserializers.put(AtomicLong.class, LongCodec.instance);
        IdentityHashMap<Type, ObjectDeserializer> r17 = this.deserializers;
        ReferenceCodec r18 = ReferenceCodec.instance;
        r17.put(AtomicReference.class, r18);
        this.deserializers.put(WeakReference.class, r18);
        this.deserializers.put(SoftReference.class, r18);
        this.deserializers.put(UUID.class, r1);
        this.deserializers.put(TimeZone.class, r1);
        this.deserializers.put(Locale.class, r1);
        this.deserializers.put(Currency.class, r1);
        this.deserializers.put(Inet4Address.class, r1);
        this.deserializers.put(Inet6Address.class, r1);
        this.deserializers.put(InetSocketAddress.class, r1);
        this.deserializers.put(File.class, r1);
        this.deserializers.put(URI.class, r1);
        this.deserializers.put(URL.class, r1);
        this.deserializers.put(Pattern.class, r1);
        this.deserializers.put(Charset.class, r1);
        this.deserializers.put(JSONPath.class, r1);
        this.deserializers.put(Number.class, r13);
        IdentityHashMap<Type, ObjectDeserializer> r19 = this.deserializers;
        AtomicCodec r20 = AtomicCodec.instance;
        r19.put(AtomicIntegerArray.class, r20);
        this.deserializers.put(AtomicLongArray.class, r20);
        this.deserializers.put(StackTraceElement.class, StackTraceElementDeserializer.instance);
        this.deserializers.put(Serializable.class, r7);
        this.deserializers.put(Cloneable.class, r7);
        this.deserializers.put(Comparable.class, r7);
        this.deserializers.put(Closeable.class, r7);
        this.deserializers.put(JSONPObject.class, new JSONPDeserializer());
    }

    public static boolean isPrimitive2(Class<?> r1) {
        if (r1.isPrimitive() == false) goto L5;
    L38:
        return true;
    L5:
        if (r1 == Boolean.class) goto L38;
        if (r1 == Character.class) goto L38;
        if (r1 == Byte.class) goto L38;
        if (r1 == Short.class) goto L38;
        if (r1 == Integer.class) goto L38;
        if (r1 == Long.class) goto L38;
        if (r1 == Float.class) goto L38;
        if (r1 == Double.class) goto L38;
        if (r1 == BigInteger.class) goto L38;
        if (r1 == BigDecimal.class) goto L38;
        if (r1 == String.class) goto L38;
        if (r1 == java.util.Date.class) goto L38;
        if (r1 == Date.class) goto L38;
        if (r1 == Time.class) goto L38;
        if (r1 == Timestamp.class) goto L38;
        if (r1.isEnum() == true) goto L38;
        return false;
    }

    public static void parserAllFieldToCache(Class<?> r6, Map<String, Field> r7) {
        Field[] r0 = r6.getDeclaredFields();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        Field r3 = r0[r2];
        String r4 = r3.getName();
        if (r7.containsKey(r4) == true) goto L7;
        r7.put(r4, r3);
    L7:
        r2 = r2 + 1;
        goto L3
    L9:
        if (r6.getSuperclass() != null) goto L11;
        return;
    L11:
        if (r6.getSuperclass() == Object.class) goto L18;
        parserAllFieldToCache(r6.getSuperclass(), r7);
        return;
    }

    private static String[] splitItemsFormProperty(String r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        if (r1.length() > 0) goto L6;
        return null;
    L6:
        return r1.split(",");
    }

    public void addAccept(String r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.length() == 0) goto L12;
        long r0 = TypeUtils.fnv1a_64(r5);
        if (Arrays.binarySearch(this.acceptHashCodes, r0) < 0) goto L9;
        return;
    L9:
        long[] r6 = this.acceptHashCodes;
        int r2 = r6.length + 1;
        long[] r3 = new long[r2];
        r3[r2 - 1] = r0;
        System.arraycopy(r6, 0, r3, 0, r6.length);
        Arrays.sort(r3);
        this.acceptHashCodes = r3;
        return;
    }

    public void addAutoTypeCheckHandler(AutoTypeCheckHandler r2) {
        List r0 = this.autoTypeCheckHandlers;
        if (r0 != null) goto L5;
        r0 = new CopyOnWriteArrayList();
        this.autoTypeCheckHandlers = r0;
    L5:
        r0.add(r2);
    }

    public void addDeny(String r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.length() == 0) goto L12;
        long r0 = TypeUtils.fnv1a_64(r5);
        if (Arrays.binarySearch(this.denyHashCodes, r0) < 0) goto L9;
        return;
    L9:
        long[] r6 = this.denyHashCodes;
        int r2 = r6.length + 1;
        long[] r3 = new long[r2];
        r3[r2 - 1] = r0;
        System.arraycopy(r6, 0, r3, 0, r6.length);
        Arrays.sort(r3);
        this.denyHashCodes = r3;
        return;
    }

    public void addDenyInternal(String r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.length() == 0) goto L16;
        long r0 = TypeUtils.fnv1a_64(r7);
        long[] r8 = this.internalDenyHashCodes;
        if (r8 != null) goto L11;
        this.internalDenyHashCodes = new long[]{r0};
        return;
    L11:
        if (Arrays.binarySearch(r8, r0) < 0) goto L13;
        return;
    L13:
        long[] r9 = this.internalDenyHashCodes;
        int r4 = r9.length + 1;
        long[] r5 = new long[r4];
        r5[r4 - 1] = r0;
        System.arraycopy(r9, 0, r5, 0, r9.length);
        Arrays.sort(r5);
        this.internalDenyHashCodes = r5;
        return;
    }

    public void cfgFromPropety(Properties r2) {
        addItemsToDeny(splitItemsFormProperty(r2.getProperty("fastjson.parser.deny")));
        addItemsToAccept(splitItemsFormProperty(r2.getProperty("fastjson.parser.autoTypeAccept")));
        String r3 = r2.getProperty("fastjson.parser.autoTypeSupport");
        if ("true".equals(r3) == false) goto L7;
        boolean r4 = true;
    L5:
        this.autoTypeSupport = r4;
        return;
    L7:
        if ("false".equals(r3) == false) goto L10;
        r4 = false;
        goto L5
    }

    public Class<?> checkAutoType(Class r3) {
        if (get(r3) == null) goto L6;
        return r3;
    L6:
        return checkAutoType(r3.getName(), null, JSON.DEFAULT_PARSER_FEATURE);
    }

    public Class<?> checkAutoType(String r2, Class<?> r3) {
        return checkAutoType(r2, r3, JSON.DEFAULT_PARSER_FEATURE);
    }

    public Class<?> checkAutoType(String r24, Class<?> r25, int r26) {
        if (r24 != null) goto L6;
        return null;
    L6:
        if (this.autoTypeCheckHandlers == null) goto L13;
        Iterator<AutoTypeCheckHandler> r5 = this.autoTypeCheckHandlers.iterator();
    L9:
        if (r5.hasNext() == false) goto L13;
        Class<?> r6 = r5.next().handler(r24, r25, r26);
        if (r6 == null) goto L9;
        return r6;
    L13:
        int r7 = Feature.SafeMode.mask;
        if (this.safeMode == false) goto L16;
    L21:
        boolean r8 = true;
    L22:
        if (r8 == true) goto L216;
        if (r24.length() >= 192) goto L214;
        if (r24.length() < 3) goto L214;
        if (r25 == null) goto L51;
        long r10 = TypeUtils.fnv1a_64(r25.getName());
        if (r10 == (-8024746738719829346L)) goto L51;
        if (r10 == 3247277300971823414L) goto L51;
        if (r10 == (-5811778396720452501L)) goto L51;
        if (r10 == (-1368967840069965882L)) goto L51;
        if (r10 == 2980334044947851925L) goto L51;
        if (r10 == 5183404141909004468L) goto L51;
        if (r10 == 7222019943667248779L) goto L51;
        if (r10 == (-2027296626235911549L)) goto L51;
        if (r10 == (-2114196234051346931L)) goto L51;
        if (r10 == (-2939497380989775398L)) goto L51;
        boolean r9 = true;
    L52:
        String r11 = r24.replace('$', '.');
        long r12 = (((long) r11.charAt(0)) ^ (-3750763034362895579L)) * 1099511628211L;
        if (r12 == (-5808493101479473382L)) goto L212;
        if (((((long) r11.charAt(r11.length() - 1)) ^ r12) * 1099511628211L) == 655701488918567152L) goto L210;
        long r13 = (((((((long) r11.charAt(0)) ^ (-3750763034362895579L)) * 1099511628211L) ^ ((long) r11.charAt(1))) * 1099511628211L) ^ ((long) r11.charAt(2))) * 1099511628211L;
        long r14 = TypeUtils.fnv1a_64(r11);
        if (Arrays.binarySearch(INTERNAL_WHITELIST_HASHCODES, r14) < 0) goto L59;
        boolean r4 = true;
    L61:
        if (this.internalDenyHashCodes == null) goto L71;
        long r21 = r13;
        int r15 = 3;
    L64:
        if (r15 >= r11.length()) goto L71;
        long r16 = (r21 ^ ((long) r11.charAt(r15))) * 1099511628211L;
        if (Arrays.binarySearch(this.internalDenyHashCodes, r16) >= 0) goto L69;
        r15 = r15 + 1;
        r21 = r16;
        goto L64
    L69:
        throw new JSONException("autoType is not support. " + r24);
    L71:
        if (r4 == false) goto L73;
    L93:
        long r22 = r13;
        Class<?> r17 = TypeUtils.getClassFromMapping(r24);
        if (r17 != null) goto L96;
        r17 = this.deserializers.findClass(r24);
    L96:
        if (r17 != null) goto L98;
        r17 = this.typeMapping.get(r24);
    L98:
        if (r4 == false) goto L101;
        r17 = TypeUtils.loadClass(r24, this.defaultClassLoader, true);
    L101:
        if (r17 == null) goto L112;
        if (r25 != null) goto L104;
    L110:
        return r17;
    L104:
        if (r17 == HashMap.class) goto L110;
        if (r25.isAssignableFrom(r17) == true) goto L110;
        throw new JSONException("type not match. " + r24 + " -> " + r25.getName());
    L112:
        if (this.autoTypeSupport == true) goto L223;
        int r18 = 3;
    L115:
        if (r18 >= r11.length()) goto L223;
        long r19 = (r22 ^ ((long) r11.charAt(r18))) * 1099511628211L;
        if (Arrays.binarySearch(this.denyHashCodes, r19) >= 0) goto L132;
        if (Arrays.binarySearch(this.acceptHashCodes, r19) >= 0) goto L120;
        r18 = r18 + 1;
        r22 = r19;
        goto L115
    L120:
        Class<?> r3 = TypeUtils.loadClass(r24, this.defaultClassLoader, true);
        if (r3 != null) goto L123;
        return r25;
    L123:
        if (r25 != null) goto L125;
    L129:
        return r3;
    L125:
        if (r25.isAssignableFrom(r3) == false) goto L129;
        throw new JSONException("type not match. " + r24 + " -> " + r25.getName());
    L132:
        throw new JSONException("autoType is not support. " + r24);
    L223:
        String r20 = r24.replace('.', '/') + ".class";     // Catch: Throwable -> L152 Exception -> L156
        ClassLoader r110 = this.defaultClassLoader;     // Catch: Throwable -> L152 Exception -> L156
        if (r110 != null) goto L226;
        InputStream r23 = ParserConfig.class.getClassLoader().getResourceAsStream(r20);     // Catch: Throwable -> L152 Exception -> L156
    L139:
        if (r23 == null) goto L159;
        ClassReader r111 = new ClassReader(r23, true);     // Catch: Throwable -> L146 Exception -> L218
        TypeCollector r112 = new TypeCollector("<clinit>", new Class[0]);     // Catch: Throwable -> L146 Exception -> L217
        r111.accept(r112);     // Catch: Throwable -> L146 Exception -> L217
        boolean r113 = r112.hasJsonType();     // Catch: Throwable -> L146 Exception -> L217
    L160:
        IOUtils.close(r23);
        int r27 = Feature.SupportAutoType.mask;
        if (this.autoTypeSupport == false) goto L163;
    L168:
        boolean r28 = true;
    L169:
        if (r28 == true) goto L172;
        if (r113 == true) goto L172;
        if (r9 == true) goto L172;
    L178:
        if (r17 == null) goto L203;
        if (r113 == false) goto L183;
        TypeUtils.addMapping(r24, r17);
        return r17;
    L183:
        if (ClassLoader.class.isAssignableFrom(r17) == true) goto L202;
        if (DataSource.class.isAssignableFrom(r17) == true) goto L202;
        if (RowSet.class.isAssignableFrom(r17) == true) goto L202;
        if (r25 == null) goto L196;
        if (r25.isAssignableFrom(r17) == false) goto L194;
        TypeUtils.addMapping(r24, r17);
        return r17;
    L194:
        throw new JSONException("type not match. " + r24 + " -> " + r25.getName());
    L196:
        if (JavaBeanInfo.build(r17, r17, this.propertyNamingStrategy).creatorConstructor == null) goto L203;
        if (r28 == false) goto L203;
        throw new JSONException("autoType is not support. " + r24);
    L202:
        throw new JSONException("autoType is not support. " + r24);
    L203:
        if (r28 == false) goto L208;
        if (r17 == null) goto L206;
        TypeUtils.addMapping(r24, r17);
    L206:
        return r17;
    L208:
        throw new JSONException("autoType is not support. " + r24);
    L172:
        if (r28 == true) goto L176;
        if (r113 == true) goto L176;
        boolean r29 = false;
    L177:
        r17 = TypeUtils.loadClass(r24, this.defaultClassLoader, r29);
    L176:
        r29 = true;
        goto L177
    L163:
        if ((r26 & r27) != 0) goto L168;
        if ((JSON.DEFAULT_PARSER_FEATURE & r27) != 0) goto L168;
        r28 = false;
        goto L169
    L146:
        th = th;
        InputStream r30 = r23;
    L154:
        IOUtils.close(r30);
        throw th;
    L150:
        InputStream r114 = r23;
    L158:
        r23 = r114;
    L159:
        r113 = false;
        goto L160
    L226:
        r23 = r110.getResourceAsStream(r20);     // Catch: Exception -> L137 Throwable -> L152
    L152:
        th = th;
        r30 = null;
    L157:
        r114 = null;
        goto L158
    L73:
        if (this.autoTypeSupport == true) goto L75;
        if (r9 == false) goto L93;
    L75:
        long r115 = r13;
        int r31 = 3;
    L77:
        if (r31 >= r11.length()) goto L93;
        long r210 = r13;
        r115 = (((long) r11.charAt(r31)) ^ r115) * 1099511628211L;
        if (Arrays.binarySearch(this.acceptHashCodes, r115) < 0) goto L84;
        Class<?> r32 = TypeUtils.loadClass(r24, this.defaultClassLoader, true);
        if (r32 == null) goto L84;
        return r32;
    L84:
        if (Arrays.binarySearch(this.denyHashCodes, r115) < 0) goto L92;
        if (TypeUtils.getClassFromMapping(r24) != null) goto L92;
        if (Arrays.binarySearch(this.acceptHashCodes, r14) >= 0) goto L92;
        throw new JSONException("autoType is not support. " + r24);
    L92:
        r31 = r31 + 1;
        r13 = r210;
        goto L77
    L59:
        r4 = false;
        goto L61
    L210:
        throw new JSONException("autoType is not support. " + r24);
    L212:
        throw new JSONException("autoType is not support. " + r24);
    L51:
        r9 = false;
    L214:
        throw new JSONException("autoType is not support. " + r24);
    L216:
        throw new JSONException("safeMode not support autoType : " + r24);
    L16:
        if ((r26 & r7) != 0) goto L21;
        if ((r7 & JSON.DEFAULT_PARSER_FEATURE) != 0) goto L21;
        r8 = false;
        goto L22
    }

    public void clearDeserializers() {
        this.deserializers.clear();
        initDeserializers();
    }

    public FieldDeserializer createFieldDeserializer(ParserConfig r5, JavaBeanInfo r6, FieldInfo r7) {
        Class<?> r8 = r6.clazz;
        Class<?> r0 = r7.fieldClass;
        JSONField r1 = r7.getAnnotation();
        Class<?> r2 = null;
        if (r1 == null) goto L8;
        Class<?> r3 = r1.deserializeUsing();
        if (r3 == Void.class) goto L8;
        r2 = r3;
    L8:
        if (r2 != null) goto L16;
        if (r0 == List.class) goto L14;
        if (r0 != ArrayList.class) goto L16;
    L14:
        return new ArrayListTypeFieldDeserializer(r5, r8, r7);
    L16:
        return new DefaultFieldDeserializer(r5, r8, r7);
    }

    public ObjectDeserializer createJavaBeanDeserializer(Class<?> r12, Type r13) {
        boolean r0 = this.asmEnable & (!this.fieldBased);
        boolean r1 = false;
        if (r0 == false) goto L31;
        JSONType r3 = (JSONType) TypeUtils.getAnnotation(r12, JSONType.class);
        if (r3 == null) goto L20;
        Class<?> r2 = r3.deserializer();
        if (r2 == Void.class) goto L15;
        Object r4 = r2.newInstance();     // Catch: Throwable -> L12
        if ((r4 instanceof ObjectDeserializer) == false) goto L15;
        return (ObjectDeserializer) r4;
    L12:
        th = move-exception;
        th.printStackTrace();
    L15:
        if (r3.asm() == true) goto L17;
    L19:
        r0 = false;
        goto L20
    L17:
        if (r3.parseFeatures().length != 0) goto L19;
        r0 = true;
    L20:
        if (r0 == false) goto L31;
        Class<?> r5 = JavaBeanInfo.getBuilderClass(r12, r3);
        if (r5 != null) goto L25;
        r5 = r12;
    L25:
        if (Modifier.isPublic(r5.getModifiers()) == false) goto L26;
        r5 = r5.getSuperclass();
        if (r5 == Object.class) goto L31;
        if (r5 != null) goto L25;
    L26:
        r0 = false;
    L31:
        if (r12.getTypeParameters().length == 0) goto L33;
        r0 = false;
    L33:
        if (r0 == false) goto L39;
        ASMDeserializerFactory r6 = this.asmFactory;
        if (r6 == null) goto L39;
        if (r6.classLoader.isExternalClass(r12) == false) goto L39;
        r0 = false;
    L39:
        if (r0 == false) goto L41;
        r0 = ASMUtils.checkName(r12.getSimpleName());
    L41:
        if (r0 == true) goto L43;
    L97:
        if (r0 == true) goto L99;
    L103:
        if (r0 == true) goto L105;
    L107:
        r1 = r0;
    L108:
        if (r1 == false) goto L110;
        JavaBeanInfo r7 = JavaBeanInfo.build(r12, r13, this.propertyNamingStrategy);
        return this.asmFactory.createJavaBeanDeserializer(this, r7);
    L114:
        e = move-exception;
        throw new JSONException("create asm deserializer error, " + r12.getName(), e);
    L118:
        return new JavaBeanDeserializer(this, r7);
    L120:
        return new JavaBeanDeserializer(this, r12, r13);
    L110:
        return new JavaBeanDeserializer(this, r12, r13);
    L105:
        if (TypeUtils.isXmlField(r12) == false) goto L107;
    L99:
        if (r12.isMemberClass() == false) goto L103;
        if (Modifier.isStatic(r12.getModifiers()) == true) goto L103;
        r0 = false;
        goto L103
    L43:
        if (r12.isInterface() == false) goto L45;
        r0 = false;
    L45:
        JavaBeanInfo r8 = JavaBeanInfo.build(r12, r13, this.propertyNamingStrategy, false, TypeUtils.compatibleWithJavaBean, this.jacksonCompatible);
        if (r0 == true) goto L48;
    L50:
        Constructor<?> r9 = r8.defaultConstructor;
        if (r0 == false) goto L56;
        if (r9 != null) goto L56;
        if (r12.isInterface() == true) goto L56;
        r0 = false;
    L56:
        FieldInfo[] r10 = r8.fields;
        int r11 = r10.length;
        int r14 = 0;
    L57:
        if (r14 >= r11) goto L97;
        FieldInfo r15 = r10[r14];
        if (r15.getOnly == true) goto L95;
        Class<?> r16 = r15.fieldClass;
        if (Modifier.isPublic(r16.getModifiers()) == false) goto L95;
        if (r16.isMemberClass() == false) goto L70;
        if (Modifier.isStatic(r16.getModifiers()) == false) goto L95;
    L70:
        if (r15.getMember() != null) goto L72;
    L74:
        JSONField r17 = r15.getAnnotation();
        if (r17 != null) goto L77;
    L86:
        Method r18 = r15.method;
        if (r18 == null) goto L92;
        if (r18.getParameterTypes().length > 1) goto L95;
    L92:
        if (r16.isEnum() == false) goto L96;
        if ((getDeserializer(r16) instanceof EnumDeserializer) == false) goto L95;
    L96:
        r14 = r14 + 1;
        goto L57
    L77:
        if (ASMUtils.checkName(r17.name()) == false) goto L95;
        if (r17.format().length() != 0) goto L95;
        if (r17.deserializeUsing() != Void.class) goto L95;
        if (r17.parseFeatures().length != 0) goto L95;
        if (r17.unwrapped() == true) goto L95;
    L72:
        if (ASMUtils.checkName(r15.getMember().getName()) == true) goto L74;
    L95:
        r0 = false;
        goto L97
    L48:
        if (r8.fields.length <= 200) goto L50;
        r0 = false;
        goto L50
    }

    public ObjectDeserializer get(Type r3) {
        Type r0 = JSON.getMixInAnnotations(r3);
        if (r0 != null) goto L7;
        ObjectDeserializer r4 = this.deserializers.get(r3);
    L6:
        return r4;
    L7:
        IdentityHashMap<Type, ObjectDeserializer> r5 = this.mixInDeserializers.get(r3);
        if (r5 != null) goto L11;
        return null;
    L11:
        r4 = r5.get(r0);
        goto L6
    }

    public ClassLoader getDefaultClassLoader() {
        return this.defaultClassLoader;
    }

    public IdentityHashMap<Type, ObjectDeserializer> getDerializers() {
        return this.deserializers;
    }

    public ObjectDeserializer getDeserializer(FieldInfo r2) {
        return getDeserializer(r2.fieldClass, r2.fieldType);
    }

    public ObjectDeserializer getDeserializer(Class<?> r21, Type r22) {
        ObjectDeserializer r4 = get(r22);
        if (r4 == null) goto L5;
    L7:
        if (r4 == null) goto L9;
        return r4;
    L9:
        if (r22 != null) goto L11;
        Type r5 = r21;
    L12:
        ObjectDeserializer r0 = get(r5);
        if (r0 == null) goto L15;
        return r0;
    L15:
        JSONType r6 = (JSONType) TypeUtils.getAnnotation(r21, JSONType.class);
        if (r6 == null) goto L22;
        Class<?> r7 = r6.mappingTo();
        if (r7 == Void.class) goto L22;
        return getDeserializer(r7, r7);
    L22:
        if ((r5 instanceof WildcardType) == false) goto L24;
    L27:
        r0 = get(r21);
    L28:
        if (r0 == null) goto L30;
        return r0;
    L30:
        Iterator<Module> r8 = this.modules.iterator();
    L32:
        if (r8.hasNext() == false) goto L37;
        r0 = r8.next().createDeserializer(this, r21);
        if (r0 == null) goto L32;
        putDeserializer(r5, r0);
        return r0;
    L37:
        String r9 = r21.getName().replace('$', '.');
        int r10 = 0;
        if (jdk8Error == true) goto L59;
    L57:
        jdk8Error = true;
        goto L59
    L40:
        if (r9.startsWith("java.time.") == false) goto L49;
        String[] r11 = {"java.time.LocalDateTime", "java.time.LocalDate", "java.time.LocalTime", "java.time.ZonedDateTime", "java.time.OffsetDateTime", "java.time.OffsetTime", "java.time.ZoneOffset", "java.time.ZoneRegion", "java.time.ZoneId", "java.time.Period", "java.time.Duration", "java.time.Instant"};     // Catch: Throwable -> L57
        int r12 = 0;
    L42:
        if (r12 >= 12) goto L59;
        String r13 = r11[r12];     // Catch: Throwable -> L57
        if (r13.equals(r9) == true) goto L45;
        r12 = r12 + 1;     // Catch: Throwable -> L57
        goto L42
    L45:
        Type r3 = Class.forName(r13);     // Catch: Throwable -> L57
        ObjectDeserializer r1 = Jdk8DateCodec.instance;     // Catch: Throwable -> L57
        putDeserializer(r3, r1);     // Catch: Throwable -> L57
        return r1;
    L49:
        if (r9.startsWith("java.util.Optional") == false) goto L59;
        String[] r14 = {"java.util.Optional", "java.util.OptionalDouble", "java.util.OptionalInt", "java.util.OptionalLong"};     // Catch: Throwable -> L57
        int r15 = 0;
    L51:
        if (r15 >= 4) goto L59;
        String r16 = r14[r15];     // Catch: Throwable -> L57
        if (r16.equals(r9) == true) goto L54;
        r15 = r15 + 1;
        goto L51
    L54:
        Type r17 = Class.forName(r16);     // Catch: Throwable -> L57
        ObjectDeserializer r2 = OptionalCodec.instance;     // Catch: Throwable -> L57
        putDeserializer(r17, r2);     // Catch: Throwable -> L57
        return r2;
    L59:
        if (r9.equals("java.nio.ByteBuffer") == false) goto L62;
        r0 = ByteBufferCodec.instance;
        putDeserializer(r21, r0);
    L62:
        if (r9.equals("java.nio.file.Path") == false) goto L65;
        r0 = MiscCodec.instance;
        putDeserializer(r21, r0);
    L65:
        if (r21 != Map.Entry.class) goto L150;
        r0 = MiscCodec.instance;
        putDeserializer(r21, r0);
    L150:
        Iterator r18 = ServiceLoader.load(AutowiredObjectDeserializer.class, Thread.currentThread().getContextClassLoader()).iterator();     // Catch: Exception -> L76
    L70:
        if (r18.hasNext() == false) goto L77;
        AutowiredObjectDeserializer r19 = (AutowiredObjectDeserializer) r18.next();     // Catch: Exception -> L76
        Iterator<Type> r20 = r19.getAutowiredFor().iterator();     // Catch: Exception -> L76
    L73:
        if (r20.hasNext() == false) goto L70;
        putDeserializer(r20.next(), r19);     // Catch: Exception -> L76
    L77:
        if (r0 != null) goto L79;
        r0 = get(r5);
    L79:
        if (r0 == null) goto L82;
        return r0;
    L82:
        if (r21.isEnum() == false) goto L116;
        if (this.jacksonCompatible == false) goto L92;
        Method[] r23 = r21.getMethods();
        int r24 = r23.length;
    L86:
        if (r10 >= r24) goto L92;
        if (TypeUtils.isJacksonCreator(r23[r10]) == true) goto L89;
        r10 = r10 + 1;
        goto L86
    L89:
        ObjectDeserializer r25 = createJavaBeanDeserializer(r21, r5);
        putDeserializer(r5, r25);
        return r25;
    L92:
        Class<?> r26 = (Class) JSON.getMixInAnnotations(r21);
        if (r26 == null) goto L95;
        Class<?> r27 = r26;
    L96:
        JSONType r28 = (JSONType) TypeUtils.getAnnotation(r27, JSONType.class);
        if (r28 != null) goto L148;
    L103:
        Method r29 = null;
        if (r26 == null) goto L110;
        Method r30 = getEnumCreator(r26, r21);
        if (r30 != null) goto L153;
    L111:
        if (r29 == null) goto L114;
        ObjectDeserializer r31 = new EnumCreatorDeserializer(r29);
        putDeserializer(r21, r31);
        return r31;
    L114:
        ObjectDeserializer r32 = getEnumDeserializer(r21);
    L146:
        putDeserializer(r5, r32);
        return r32;
    L153:
        r29 = r21.getMethod(r30.getName(), r30.getParameterTypes());     // Catch: Exception -> L109
        goto L111
    L110:
        r29 = getEnumCreator(r21, r21);
        goto L111
    L148:
        ObjectDeserializer r33 = (ObjectDeserializer) r28.deserializer().newInstance();     // Catch: Throwable -> L101
        putDeserializer(r21, r33);     // Catch: Throwable -> L101
        return r33;
    L101:
        th = move-exception;
        th.printStackTrace();
        goto L103
    L95:
        r27 = r21;
        goto L96
    L116:
        if (r21.isArray() == false) goto L119;
        r32 = ObjectArrayCodec.instance;
        goto L146
    L119:
        if (r21 != Set.class) goto L121;
    L145:
        r32 = CollectionCodec.instance;
        goto L146
    L121:
        if (r21 == HashSet.class) goto L145;
        if (r21 == Collection.class) goto L145;
        if (r21 == List.class) goto L145;
        if (r21 == ArrayList.class) goto L145;
        if (Collection.class.isAssignableFrom(r21) == true) goto L145;
        if (Map.class.isAssignableFrom(r21) == false) goto L136;
        r32 = MapDeserializer.instance;
        goto L146
    L136:
        if (Throwable.class.isAssignableFrom(r21) == false) goto L139;
        r32 = new ThrowableDeserializer(this, r21);
        goto L146
    L139:
        if (PropertyProcessable.class.isAssignableFrom(r21) == false) goto L142;
        r32 = new PropertyProcessableDeserializer(r21);
        goto L146
    L142:
        if (r21 != InetAddress.class) goto L144;
        r32 = MiscCodec.instance;
        goto L146
    L144:
        r32 = createJavaBeanDeserializer(r21, r5);
        goto L146
    L24:
        if ((r5 instanceof TypeVariable) == true) goto L27;
        if ((r5 instanceof ParameterizedType) == false) goto L28;
    L11:
        r5 = r22;
        goto L12
    L5:
        if ((r22 instanceof ParameterizedTypeImpl) == false) goto L7;
        r4 = get(TypeReference.intern((ParameterizedTypeImpl) r22));
        goto L7
    }

    public ObjectDeserializer getDeserializer(Type r3) {
        ObjectDeserializer r0 = get(r3);
        if (r0 == null) goto L6;
        return r0;
    L6:
        if ((r3 instanceof Class) == false) goto L10;
        return getDeserializer((Class) r3, r3);
    L10:
        if ((r3 instanceof ParameterizedType) == false) goto L18;
        Type r1 = ((ParameterizedType) r3).getRawType();
        if ((r1 instanceof Class) == false) goto L16;
        return getDeserializer((Class) r1, r3);
    L16:
        return getDeserializer(r1);
    L18:
        if ((r3 instanceof WildcardType) == false) goto L24;
        Type[] r4 = ((WildcardType) r3).getUpperBounds();
        if (r4.length != 1) goto L24;
        return getDeserializer(r4[0]);
    L24:
        return JavaObjectDeserializer.instance;
    }

    public IdentityHashMap<Type, ObjectDeserializer> getDeserializers() {
        return this.deserializers;
    }

    protected ObjectDeserializer getEnumDeserializer(Class<?> r2) {
        return new EnumDeserializer(r2);
    }

    public void initJavaBeanDeserializers(Class<?>... r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        int r0 = r5.length;
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L11;
        Class<?> r2 = r5[r1];
        if (r2 == null) goto L10;
        putDeserializer(r2, createJavaBeanDeserializer(r2, r2));
    L10:
        r1 = r1 + 1;
        goto L5
    }

    public boolean isAsmEnable() {
        return this.asmEnable;
    }

    public boolean isAutoTypeSupport() {
        return this.autoTypeSupport;
    }

    public boolean isJacksonCompatible() {
        return this.jacksonCompatible;
    }

    public boolean isPrimitive(Class<?> r1) {
        return isPrimitive2(r1);
    }

    public boolean isSafeMode() {
        return this.safeMode;
    }

    public void putDeserializer(Type r4, ObjectDeserializer r5) {
        Type r0 = JSON.getMixInAnnotations(r4);
        if (r0 == null) goto L8;
        IdentityHashMap<Type, ObjectDeserializer> r1 = this.mixInDeserializers.get(r4);
        if (r1 != null) goto L7;
        r1 = new IdentityHashMap(4);
        this.mixInDeserializers.put(r4, r1);
    L7:
        r1.put(r0, r5);
        return;
    L8:
        this.deserializers.put(r4, r5);
    }

    public void register(Module r2) {
        this.modules.add(r2);
    }

    public void register(String r2, Class r3) {
        this.typeMapping.putIfAbsent(r2, r3);
    }

    public void setAsmEnable(boolean r1) {
        this.asmEnable = r1;
    }

    public void setAutoTypeSupport(boolean r1) {
        this.autoTypeSupport = r1;
    }

    public void setDefaultClassLoader(ClassLoader r1) {
        this.defaultClassLoader = r1;
    }

    public void setJacksonCompatible(boolean r1) {
        this.jacksonCompatible = r1;
    }

    public void setSafeMode(boolean r1) {
        this.safeMode = r1;
    }
}
