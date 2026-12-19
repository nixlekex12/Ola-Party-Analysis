package com.tradplus.ads.common.serialization;

import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.JSONScanner;
import com.tradplus.ads.common.serialization.parser.ParserConfig;
import com.tradplus.ads.common.serialization.parser.deserializer.ExtraProcessor;
import com.tradplus.ads.common.serialization.parser.deserializer.ExtraTypeProvider;
import com.tradplus.ads.common.serialization.parser.deserializer.FieldTypeResolver;
import com.tradplus.ads.common.serialization.parser.deserializer.ParseProcess;
import com.tradplus.ads.common.serialization.serializer.JSONSerializable;
import com.tradplus.ads.common.serialization.serializer.JSONSerializer;
import com.tradplus.ads.common.serialization.serializer.JavaBeanSerializer;
import com.tradplus.ads.common.serialization.serializer.ObjectSerializer;
import com.tradplus.ads.common.serialization.serializer.SerializeConfig;
import com.tradplus.ads.common.serialization.serializer.SerializeFilter;
import com.tradplus.ads.common.serialization.serializer.SerializeWriter;
import com.tradplus.ads.common.serialization.serializer.SerializerFeature;
import com.tradplus.ads.common.serialization.util.IOUtils;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Writer;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class JSON implements JSONStreamAware, JSONAware {
    public static int DEFAULT_GENERATE_FEATURE;
    public static int DEFAULT_PARSER_FEATURE;
    public static String DEFAULT_TYPE_KEY;
    public static String DEFFAULT_DATE_FORMAT;
    private static final ThreadLocal<byte[]> bytesLocal = null;
    private static final ThreadLocal<char[]> charsLocal = null;
    public static Locale defaultLocale;
    public static TimeZone defaultTimeZone;
    static final SerializeFilter[] emptyFilters = null;
    private static final ConcurrentHashMap<Type, Type> mixInsMapper = null;

    static {
        defaultTimeZone = TimeZone.getDefault();
        defaultLocale = Locale.getDefault();
        DEFAULT_TYPE_KEY = "@type";
        emptyFilters = new SerializeFilter[0];
        DEFFAULT_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
        mixInsMapper = new ConcurrentHashMap(16);
        DEFAULT_PARSER_FEATURE = (((((((Feature.AutoCloseSource.getMask() | 0) | Feature.InternFieldNames.getMask()) | Feature.UseBigDecimal.getMask()) | Feature.AllowUnQuotedFieldNames.getMask()) | Feature.AllowSingleQuotes.getMask()) | Feature.AllowArbitraryCommas.getMask()) | Feature.SortFeidFastMatch.getMask()) | Feature.IgnoreNotMatch.getMask();
        DEFAULT_GENERATE_FEATURE = (((0 | SerializerFeature.QuoteFieldNames.getMask()) | SerializerFeature.SkipTransientField.getMask()) | SerializerFeature.WriteEnumUsingName.getMask()) | SerializerFeature.SortField.getMask();
        config(IOUtils.DEFAULT_PROPERTIES);
        bytesLocal = new ThreadLocal();
        charsLocal = new ThreadLocal();
    }

    public JSON() {
    }

    public static void addMixInAnnotations(Type r1, Type r2) {
        if (r1 == null) goto L6;
        if (r2 == null) goto L7;
        mixInsMapper.put(r1, r2);
        return;
    L7:
        return;
    }

    private static byte[] allocateBytes(int r2) {
        ThreadLocal<byte[]> r0 = bytesLocal;
        byte[] r1 = r0.get();
        if (r1 != null) goto L8;
        if (r2 > 65536) goto L10;
        byte[] r3 = new byte[65536];
        r0.set(r3);
        return r3;
    L10:
        return new byte[r2];
    L8:
        if (r1.length < r2) goto L10;
        return r1;
    }

    private static char[] allocateChars(int r2) {
        ThreadLocal<char[]> r0 = charsLocal;
        char[] r1 = r0.get();
        if (r1 != null) goto L8;
        if (r2 > 65536) goto L10;
        char[] r3 = new char[65536];
        r0.set(r3);
        return r3;
    L10:
        return new char[r2];
    L8:
        if (r1.length < r2) goto L10;
        return r1;
    }

    public static void clearMixInAnnotations() {
        mixInsMapper.clear();
    }

    private static void config(Properties r5) {
        String r0 = r5.getProperty("fastjson.serializerFeatures.MapSortField");
        int r1 = SerializerFeature.MapSortField.getMask();
        if ("true".equals(r0) == false) goto L7;
        int r2 = DEFAULT_GENERATE_FEATURE | r1;
    L5:
        DEFAULT_GENERATE_FEATURE = r2;
    L10:
        if ("true".equals(r5.getProperty("parser.features.NonStringKeyAsString")) == false) goto L13;
        DEFAULT_PARSER_FEATURE |= Feature.NonStringKeyAsString.getMask();
    L13:
        if ("true".equals(r5.getProperty("parser.features.ErrorOnEnumNotMatch")) == false) goto L15;
    L16:
        DEFAULT_PARSER_FEATURE |= Feature.ErrorOnEnumNotMatch.getMask();
    L18:
        if ("false".equals(r5.getProperty("fastjson.asmEnable")) == false) goto L21;
        ParserConfig.getGlobalInstance().setAsmEnable(false);
        SerializeConfig.getGlobalInstance().setAsmEnable(false);
        return;
    L21:
        return;
    L15:
        if ("true".equals(r5.getProperty("fastjson.parser.features.ErrorOnEnumNotMatch")) == false) goto L18;
    L7:
        if ("false".equals(r0) == false) goto L10;
        r2 = DEFAULT_GENERATE_FEATURE & (~r1);
        goto L5
    }

    public static Type getMixInAnnotations(Type r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        return mixInsMapper.get(r1);
    }

    public static <T> void handleResovleTask(DefaultJSONParser r0, T r1) {
        r0.handleResovleTask(r1);
    }

    public static boolean isValid(String r4) {
        boolean r0 = false;
        if (r4 != null) goto L5;
    L34:
        return false;
    L5:
        if (r4.length() == 0) goto L34;
        JSONScanner r1 = new JSONScanner(r4);
        r1.nextToken();     // Catch: Throwable -> L30 Exception -> L33
        int r5 = r1.token();     // Catch: Throwable -> L30 Exception -> L33
        if (r5 == 12) goto L20;
        if (r5 == 14) goto L17;
        switch(r5) {
            case 2: goto L16;
            case 3: goto L16;
            case 4: goto L16;
            case 5: goto L16;
            case 6: goto L16;
            case 7: goto L16;
            case 8: goto L16;
            default: goto L14;
        };
    L14:
        r1.close();
        return false;
    L16:
        r1.nextToken();     // Catch: Throwable -> L30 Exception -> L33
    L24:
    L26:
        if (r1.token() != 20) goto L28;
        r0 = true;
    L28:
        r1.close();
        return r0;
    L17:
        r1.skipArray(true);     // Catch: Throwable -> L30 Exception -> L33
        goto L24
    L20:
        if (r1.getCurrent() != 26) goto L23;
        r1.close();
        return false;
    L23:
        r1.skipObject(true);     // Catch: Throwable -> L30 Exception -> L33
    L33:
        r1.close();
    L30:
        th = move-exception;
        r1.close();
        throw th;
    }

    public static boolean isValidArray(String r4) {
        boolean r0 = false;
        if (r4 != null) goto L5;
    L22:
        return false;
    L5:
        if (r4.length() == 0) goto L22;
        JSONScanner r1 = new JSONScanner(r4);
        r1.nextToken();     // Catch: Throwable -> L18 Exception -> L21
        if (r1.token() != 14) goto L16;
        r1.skipArray(true);     // Catch: Throwable -> L18 Exception -> L21
    L12:
        if (r1.token() != 20) goto L14;
        r0 = true;
    L14:
        r1.close();
        return r0;
    L16:
        r1.close();
        return false;
    L21:
        r1.close();
    L18:
        th = move-exception;
        r1.close();
        throw th;
    }

    public static boolean isValidObject(String r4) {
        boolean r0 = false;
        if (r4 != null) goto L5;
    L28:
        return false;
    L5:
        if (r4.length() == 0) goto L28;
        JSONScanner r1 = new JSONScanner(r4);
        r1.nextToken();     // Catch: Throwable -> L24 Exception -> L27
        if (r1.token() == 12) goto L12;
        r1.close();
        return false;
    L12:
        if (r1.getCurrent() != 26) goto L16;
        r1.close();
        return false;
    L16:
        r1.skipObject(true);     // Catch: Throwable -> L24 Exception -> L27
    L18:
        if (r1.token() != 20) goto L20;
        r0 = true;
    L20:
        r1.close();
        return r0;
    L27:
        r1.close();
    L24:
        th = move-exception;
        r1.close();
        throw th;
    }

    public static Object parse(String r1) {
        return parse(r1, DEFAULT_PARSER_FEATURE);
    }

    public static Object parse(String r1, int r2) {
        return parse(r1, ParserConfig.getGlobalInstance(), r2);
    }

    public static Object parse(String r1, ParserConfig r2) {
        return parse(r1, r2, DEFAULT_PARSER_FEATURE);
    }

    public static Object parse(String r1, ParserConfig r2, int r3) {
        if (r1 != null) goto L5;
        return null;
    L5:
        DefaultJSONParser r0 = new DefaultJSONParser(r1, r2, r3);
        Object r4 = r0.parse();
        r0.handleResovleTask(r4);
        r0.close();
        return r4;
    }

    public static Object parse(String r5, ParserConfig r6, Feature... r7) {
        int r0 = DEFAULT_PARSER_FEATURE;
        int r1 = r7.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L6;
        r0 = Feature.jsonCfg(r0, r7[r2], true);
        r2 = r2 + 1;
        goto L3
    L6:
        return parse(r5, r6, r0);
    }

    public static Object parse(String r5, Feature... r6) {
        int r0 = DEFAULT_PARSER_FEATURE;
        int r1 = r6.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L6;
        r0 = Feature.jsonCfg(r0, r6[r2], true);
        r2 = r2 + 1;
        goto L3
    L6:
        return parse(r5, r0);
    }

    public static Object parse(byte[] r4, int r5, int r6, CharsetDecoder r7, int r8) {
        r7.reset();
        char[] r0 = allocateChars((int) (((double) r6) * ((double) r7.maxCharsPerByte())));
        ByteBuffer r9 = ByteBuffer.wrap(r4, r5, r6);
        CharBuffer r10 = CharBuffer.wrap(r0);
        IOUtils.dd(r7, r9, r10);
        DefaultJSONParser r11 = new DefaultJSONParser(r0, r10.position(), ParserConfig.getGlobalInstance(), r8);
        Object r12 = r11.parse();
        r11.handleResovleTask(r12);
        r11.close();
        return r12;
    }

    public static Object parse(byte[] r5, int r6, int r7, CharsetDecoder r8, Feature... r9) {
        if (r5 != null) goto L4;
        return null;
    L4:
        if (r5.length == 0) goto L14;
        int r0 = DEFAULT_PARSER_FEATURE;
        int r1 = r9.length;
        int r2 = 0;
    L7:
        if (r2 >= r1) goto L10;
        r0 = Feature.jsonCfg(r0, r9[r2], true);
        r2 = r2 + 1;
        goto L7
    L10:
        return parse(r5, r6, r7, r8, r0);
    L14:
        return null;
    }

    public static Object parse(byte[] r3, Feature... r4) {
        char[] r0 = allocateChars(r3.length);
        int r5 = IOUtils.ddu(r3, 0, r3.length, r0);
        if (r5 >= 0) goto L7;
        return null;
    L7:
        return parse(new String(r0, 0, r5), r4);
    }

    public static JSONArray parseArray(String r1) {
        return parseArray(r1, ParserConfig.global);
    }

    public static JSONArray parseArray(String r3, ParserConfig r4) {
        JSONArray r0 = null;
        if (r3 != null) goto L5;
        return null;
    L5:
        DefaultJSONParser r1 = new DefaultJSONParser(r3, r4);
        JSONLexer r5 = r1.lexer;
        if (r5.token() != 8) goto L9;
        r5.nextToken();
    L12:
        r1.close();
        return r0;
    L9:
        if (r5.token() == 20) goto L12;
        r0 = new JSONArray();
        r1.parseArray(r0);
        r1.handleResovleTask(r0);
        goto L12
    }

    public static <T> List<T> parseArray(String r1, Class<T> r2) {
        return parseArray(r1, r2, ParserConfig.global);
    }

    public static <T> List<T> parseArray(String r3, Class<T> r4, ParserConfig r5) {
        ArrayList r0 = null;
        if (r3 != null) goto L5;
        return null;
    L5:
        DefaultJSONParser r1 = new DefaultJSONParser(r3, r5);
        JSONLexer r6 = r1.lexer;
        int r7 = r6.token();
        if (r7 != 8) goto L9;
        r6.nextToken();
    L14:
        r1.close();
        return r0;
    L9:
        if (r7 == 20) goto L11;
    L13:
        r0 = new ArrayList();
        r1.parseArray(r4, r0);
        r1.handleResovleTask(r0);
        goto L14
    L11:
        if (r6.isBlankInput() == false) goto L13;
        goto L13
    }

    public static List<Object> parseArray(String r1, Type[] r2) {
        return parseArray(r1, r2, ParserConfig.global);
    }

    public static List<Object> parseArray(String r2, Type[] r3, ParserConfig r4) {
        List<Object> r0 = null;
        if (r2 != null) goto L5;
        return null;
    L5:
        DefaultJSONParser r1 = new DefaultJSONParser(r2, r4);
        Object[] r5 = r1.parseArray(r3);
        if (r5 == null) goto L9;
        r0 = Arrays.asList(r5);
    L9:
        r1.handleResovleTask(r0);
        r1.close();
        return r0;
    }

    public static JSONObject parseObject(String r2) {
        Object r3 = parse(r2);
        if ((r3 instanceof JSONObject) == true) goto L5;
        return (JSONObject) toJSON(r3);
    L8:
        e = move-exception;
        throw new JSONException("can not cast to JSONObject.", e);
    L5:
        return (JSONObject) r3;
    }

    public static JSONObject parseObject(String r0, Feature... r1) {
        return (JSONObject) parse(r0, r1);
    }

    public static <T> T parseObject(InputStream r1, Type r2, Feature... r3) {
        return (T) parseObject(r1, IOUtils.UTF8, r2, r3);
    }

    public static <T> T parseObject(InputStream r9, Charset r10, Type r11, ParserConfig r12, ParseProcess r13, int r14, Feature... r15) {
        if (r10 != null) goto L4;
        r10 = IOUtils.UTF8;
    L4:
        Charset r3 = r10;
        byte[] r16 = allocateBytes(65536);
        int r2 = 0;
    L5:
        int r1 = r9.read(r16, r2, r16.length - r2);
        if (r1 == (-1)) goto L8;
        r2 = r2 + r1;
        if (r2 != r16.length) goto L5;
        byte[] r4 = new byte[(r16.length * 3) / 2];
        System.arraycopy(r16, 0, r4, 0, r16.length);
        r16 = r4;
        goto L5
    L8:
        return (T) parseObject(r16, 0, r2, r3, r11, r12, r13, r14, r15);
    }

    public static <T> T parseObject(InputStream r7, Charset r8, Type r9, ParserConfig r10, Feature... r11) {
        return (T) parseObject(r7, r8, r9, r10, null, DEFAULT_PARSER_FEATURE, r11);
    }

    public static <T> T parseObject(InputStream r1, Charset r2, Type r3, Feature... r4) {
        return (T) parseObject(r1, r2, r3, ParserConfig.global, r4);
    }

    public static <T> T parseObject(String r2, TypeReference<T> r3, Feature... r4) {
        return (T) parseObject(r2, r3.type, ParserConfig.global, DEFAULT_PARSER_FEATURE, r4);
    }

    public static <T> T parseObject(String r1, Class<T> r2) {
        return (T) parseObject(r1, r2, new Feature[0]);
    }

    public static <T> T parseObject(String r6, Class<T> r7, ParseProcess r8, Feature... r9) {
        return (T) parseObject(r6, r7, ParserConfig.global, r8, DEFAULT_PARSER_FEATURE, r9);
    }

    public static <T> T parseObject(String r6, Class<T> r7, Feature... r8) {
        return (T) parseObject(r6, r7, ParserConfig.global, null, DEFAULT_PARSER_FEATURE, r8);
    }

    public static <T> T parseObject(String r4, Type r5, int r6, Feature... r7) {
        if (r4 != null) goto L5;
        return null;
    L5:
        int r0 = r7.length;
        int r1 = 0;
    L6:
        if (r1 >= r0) goto L8;
        r6 = Feature.jsonCfg(r6, r7[r1], true);
        r1 = r1 + 1;
        goto L6
    L8:
        DefaultJSONParser r8 = new DefaultJSONParser(r4, ParserConfig.getGlobalInstance(), r6);
        T r9 = (T) r8.parseObject(r5);
        r8.handleResovleTask(r9);
        r8.close();
        return r9;
    }

    public static <T> T parseObject(String r6, Type r7, ParserConfig r8, int r9, Feature... r10) {
        return (T) parseObject(r6, r7, r8, null, r9, r10);
    }

    public static <T> T parseObject(String r4, Type r5, ParserConfig r6, ParseProcess r7, int r8, Feature... r9) {
        if (r4 != null) goto L5;
    L24:
        return null;
    L5:
        if (r4.length() == 0) goto L24;
        if (r9 == null) goto L11;
        int r1 = r9.length;
        int r2 = 0;
    L9:
        if (r2 >= r1) goto L11;
        r8 = r8 | r9[r2].mask;
        r2 = r2 + 1;
    L11:
        DefaultJSONParser r10 = new DefaultJSONParser(r4, r6, r8);
        if (r7 != null) goto L14;
    L22:
        T r11 = (T) r10.parseObject(r5, null);
        r10.handleResovleTask(r11);
        r10.close();
        return r11;
    L14:
        if ((r7 instanceof ExtraTypeProvider) == false) goto L17;
        r10.getExtraTypeProviders().add((ExtraTypeProvider) r7);
    L17:
        if ((r7 instanceof ExtraProcessor) == false) goto L20;
        r10.getExtraProcessors().add((ExtraProcessor) r7);
    L20:
        if ((r7 instanceof FieldTypeResolver) == false) goto L22;
        r10.setFieldTypeResolver((FieldTypeResolver) r7);
        goto L22
    }

    public static <T> T parseObject(String r6, Type r7, ParserConfig r8, Feature... r9) {
        return (T) parseObject(r6, r7, r8, null, DEFAULT_PARSER_FEATURE, r9);
    }

    public static <T> T parseObject(String r6, Type r7, ParseProcess r8, Feature... r9) {
        return (T) parseObject(r6, r7, ParserConfig.global, r8, DEFAULT_PARSER_FEATURE, r9);
    }

    public static <T> T parseObject(String r2, Type r3, Feature... r4) {
        return (T) parseObject(r2, r3, ParserConfig.global, DEFAULT_PARSER_FEATURE, r4);
    }

    public static <T> T parseObject(byte[] r7, int r8, int r9, Charset r10, Type r11, ParserConfig r12, ParseProcess r13, int r14, Feature... r15) {
        if (r10 != null) goto L5;
        r10 = IOUtils.UTF8;
    L5:
        if (r10 != IOUtils.UTF8) goto L10;
        char[] r16 = allocateChars(r7.length);
        int r17 = IOUtils.ddu(r7, r8, r9, r16);
        if (r17 >= 0) goto L9;
        return null;
    L9:
        String r1 = new String(r16, 0, r17);
    L14:
        return (T) parseObject(r1, r11, r12, r13, r14, r15);
    L10:
        if (r9 >= 0) goto L12;
        return null;
    L12:
        r1 = new String(r7, r8, r9, r10);
        goto L14
    }

    public static <T> T parseObject(byte[] r9, int r10, int r11, Charset r12, Type r13, Feature... r14) {
        return (T) parseObject(r9, r10, r11, r12, r13, ParserConfig.global, null, DEFAULT_PARSER_FEATURE, r14);
    }

    public static <T> T parseObject(byte[] r4, int r5, int r6, CharsetDecoder r7, Type r8, Feature... r9) {
        r7.reset();
        char[] r0 = allocateChars((int) (((double) r6) * ((double) r7.maxCharsPerByte())));
        ByteBuffer r10 = ByteBuffer.wrap(r4, r5, r6);
        CharBuffer r11 = CharBuffer.wrap(r0);
        IOUtils.dd(r7, r10, r11);
        return (T) parseObject(r0, r11.position(), r8, r9);
    }

    public static <T> T parseObject(byte[] r6, Type r7, Feature... r8) {
        return (T) parseObject(r6, 0, r6.length, IOUtils.UTF8, r7, r8);
    }

    public static <T> T parseObject(byte[] r9, Charset r10, Type r11, ParserConfig r12, ParseProcess r13, int r14, Feature... r15) {
        return (T) parseObject(r9, 0, r9.length, r10, r11, r12, r13, r14, r15);
    }

    public static <T> T parseObject(char[] r5, int r6, Type r7, Feature... r8) {
        if (r5 != null) goto L4;
        return null;
    L4:
        if (r5.length == 0) goto L14;
        int r0 = DEFAULT_PARSER_FEATURE;
        int r1 = r8.length;
        int r2 = 0;
    L7:
        if (r2 >= r1) goto L9;
        r0 = Feature.jsonCfg(r0, r8[r2], true);
        r2 = r2 + 1;
        goto L7
    L9:
        DefaultJSONParser r9 = new DefaultJSONParser(r5, r6, ParserConfig.getGlobalInstance(), r0);
        T r10 = (T) r9.parseObject(r7);
        r9.handleResovleTask(r10);
        r9.close();
        return r10;
    L14:
        return null;
    }

    public static void removeMixInAnnotations(Type r1) {
        if (r1 == null) goto L5;
        mixInsMapper.remove(r1);
        return;
    }

    public static void setDefaultTypeKey(String r7) {
        DEFAULT_TYPE_KEY = r7;
        ParserConfig.global.symbolTable.addSymbol(r7, 0, r7.length(), r7.hashCode(), true);
    }

    public static Object toJSON(Object r1) {
        return toJSON(r1, SerializeConfig.globalInstance);
    }

    public static Object toJSON(Object r0, ParserConfig r1) {
        return toJSON(r0, SerializeConfig.globalInstance);
    }

    public static Object toJSON(Object r3, SerializeConfig r4) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if ((r3 instanceof JSON) == false) goto L9;
        return r3;
    L9:
        if ((r3 instanceof Map) == false) goto L23;
        Map r5 = (Map) r3;
        int r0 = r5.size();
        if ((r5 instanceof LinkedHashMap) == false) goto L14;
        Map r1 = new LinkedHashMap(r0);
    L17:
        JSONObject r2 = new JSONObject(r1);
        Iterator r6 = r5.entrySet().iterator();
    L19:
        if (r6.hasNext() == false) goto L21;
        Map.Entry r7 = (Map.Entry) r6.next();
        r2.put2(TypeUtils.castToString(r7.getKey()), toJSON(r7.getValue(), r4));
        goto L19
    L21:
        return r2;
    L14:
        if ((r5 instanceof TreeMap) == false) goto L16;
        r1 = new TreeMap();
        goto L17
    L16:
        r1 = new HashMap(r0);
        goto L17
    L23:
        if ((r3 instanceof Collection) == false) goto L30;
        Collection r8 = (Collection) r3;
        JSONArray r9 = new JSONArray(r8.size());
        Iterator r10 = r8.iterator();
    L26:
        if (r10.hasNext() == false) goto L28;
        r9.add(toJSON(r10.next(), r4));
        goto L26
    L28:
        return r9;
    L30:
        if ((r3 instanceof JSONSerializable) == true) goto L32;
        Class<?> r11 = r3.getClass();
        if (r11.isEnum() == true) goto L36;
        int r12 = 0;
        if (r11.isArray() == false) goto L44;
        int r13 = Array.getLength(r3);
        JSONArray r14 = new JSONArray(r13);
    L40:
        if (r12 >= r13) goto L42;
        r14.add(toJSON(Array.get(r3, r12)));
        r12 = r12 + 1;
        goto L40
    L42:
        return r14;
    L44:
        if (ParserConfig.isPrimitive2(r11) == false) goto L46;
        return r3;
    L46:
        ObjectSerializer r15 = r4.getObjectWriter(r11);
        if ((r15 instanceof JavaBeanSerializer) == false) goto L59;
        JavaBeanSerializer r16 = (JavaBeanSerializer) r15;
        JSONObject r17 = new JSONObject();
        Iterator<Map.Entry<String, Object>> r18 = r16.getFieldValuesMap(r3).entrySet().iterator();     // Catch: Exception -> L55
    L51:
        if (r18.hasNext() == false) goto L54;
        Map.Entry<String, Object> r19 = r18.next();     // Catch: Exception -> L55
        r17.put2(r19.getKey(), toJSON(r19.getValue(), r4));     // Catch: Exception -> L55
        goto L51
    L54:
        return r17;
    L55:
        e = move-exception;
        throw new JSONException("toJSON error", e);
    L59:
        return parse(toJSONString(r3, r4, new SerializerFeature[0]));
    L36:
        return ((Enum) r3).name();
    L32:
        return parse(toJSONString(r3));
    }

    public static byte[] toJSONBytes(Object r1, int r2, SerializerFeature... r3) {
        return toJSONBytes(r1, SerializeConfig.globalInstance, r2, r3);
    }

    public static byte[] toJSONBytes(Object r1, SerializeConfig r2, int r3, SerializerFeature... r4) {
        return toJSONBytes(r1, r2, emptyFilters, r3, r4);
    }

    public static byte[] toJSONBytes(Object r2, SerializeConfig r3, SerializeFilter r4, SerializerFeature... r5) {
        return toJSONBytes(r2, r3, new SerializeFilter[]{r4}, DEFAULT_GENERATE_FEATURE, r5);
    }

    public static byte[] toJSONBytes(Object r6, SerializeConfig r7, SerializeFilter[] r8, int r9, SerializerFeature... r10) {
        return toJSONBytes(r6, r7, r8, null, r9, r10);
    }

    public static byte[] toJSONBytes(Object r7, SerializeConfig r8, SerializeFilter[] r9, String r10, int r11, SerializerFeature... r12) {
        return toJSONBytes(IOUtils.UTF8, r7, r8, r9, r10, r11, r12);
    }

    public static byte[] toJSONBytes(Object r2, SerializeConfig r3, SerializerFeature... r4) {
        return toJSONBytes(r2, r3, emptyFilters, DEFAULT_GENERATE_FEATURE, r4);
    }

    public static byte[] toJSONBytes(Object r3, SerializeFilter r4, SerializerFeature... r5) {
        return toJSONBytes(r3, SerializeConfig.globalInstance, new SerializeFilter[]{r4}, DEFAULT_GENERATE_FEATURE, r5);
    }

    public static byte[] toJSONBytes(Object r2, SerializeFilter[] r3, SerializerFeature... r4) {
        return toJSONBytes(r2, SerializeConfig.globalInstance, r3, DEFAULT_GENERATE_FEATURE, r4);
    }

    public static byte[] toJSONBytes(Object r1, SerializerFeature... r2) {
        return toJSONBytes(r1, DEFAULT_GENERATE_FEATURE, r2);
    }

    public static byte[] toJSONBytes(Charset r2, Object r3, SerializeConfig r4, SerializeFilter[] r5, String r6, int r7, SerializerFeature... r8) {
        SerializeWriter r0 = new SerializeWriter(null, r7, r8);
        JSONSerializer r9 = new JSONSerializer(r0, r4);     // Catch: Throwable -> L15
        if (r6 != null) goto L6;
    L8:
        if (r5 == null) goto L12;
        int r10 = r5.length;     // Catch: Throwable -> L15
        int r11 = 0;
    L10:
        if (r11 >= r10) goto L12;
        r9.addFilter(r5[r11]);     // Catch: Throwable -> L15
        r11 = r11 + 1;     // Catch: Throwable -> L15
    L12:
        r9.write(r3);     // Catch: Throwable -> L15
        byte[] r12 = r0.toBytes(r2);     // Catch: Throwable -> L15
        r0.close();
        return r12;
    L6:
        if (r6.length() == 0) goto L8;
        r9.setDateFormat(r6);     // Catch: Throwable -> L15
        r9.jsonCfg(SerializerFeature.WriteDateUseDateFormat, true);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        r0.close();
        throw th;
    }

    public static byte[] toJSONBytesWithFastJsonConfig(Charset r2, Object r3, SerializeConfig r4, SerializeFilter[] r5, String r6, int r7, SerializerFeature... r8) {
        SerializeWriter r0 = new SerializeWriter(null, r7, r8);
        JSONSerializer r9 = new JSONSerializer(r0, r4);     // Catch: Throwable -> L15
        if (r6 != null) goto L6;
    L8:
        if (r5 == null) goto L12;
        int r10 = r5.length;     // Catch: Throwable -> L15
        int r11 = 0;
    L10:
        if (r11 >= r10) goto L12;
        r9.addFilter(r5[r11]);     // Catch: Throwable -> L15
        r11 = r11 + 1;     // Catch: Throwable -> L15
    L12:
        r9.write(r3);     // Catch: Throwable -> L15
        byte[] r12 = r0.toBytes(r2);     // Catch: Throwable -> L15
        r0.close();
        return r12;
    L6:
        if (r6.length() == 0) goto L8;
        r9.setFastJsonConfigDateFormatPattern(r6);     // Catch: Throwable -> L15
        r9.jsonCfg(SerializerFeature.WriteDateUseDateFormat, true);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        r0.close();
        throw th;
    }

    public static String toJSONString(Object r2) {
        return toJSONString(r2, emptyFilters, new SerializerFeature[0]);
    }

    public static String toJSONString(Object r2, int r3, SerializerFeature... r4) {
        SerializeWriter r0 = new SerializeWriter(null, r3, r4);
        new JSONSerializer(r0).write(r2);     // Catch: Throwable -> L6
        String r5 = r0.toString();     // Catch: Throwable -> L6
        r0.close();
        return r5;
    L6:
        th = move-exception;
        r0.close();
        throw th;
    }

    public static String toJSONString(Object r7, SerializeConfig r8, SerializeFilter r9, SerializerFeature... r10) {
        return toJSONString(r7, r8, new SerializeFilter[]{r9}, null, DEFAULT_GENERATE_FEATURE, r10);
    }

    public static String toJSONString(Object r2, SerializeConfig r3, SerializeFilter[] r4, String r5, int r6, SerializerFeature... r7) {
        SerializeWriter r0 = new SerializeWriter(null, r6, r7);
        JSONSerializer r8 = new JSONSerializer(r0, r3);     // Catch: Throwable -> L15
        if (r5 != null) goto L6;
    L8:
        if (r4 == null) goto L12;
        int r9 = r4.length;     // Catch: Throwable -> L15
        int r10 = 0;
    L10:
        if (r10 >= r9) goto L12;
        r8.addFilter(r4[r10]);     // Catch: Throwable -> L15
        r10 = r10 + 1;     // Catch: Throwable -> L15
    L12:
        r8.write(r2);     // Catch: Throwable -> L15
        String r11 = r0.toString();     // Catch: Throwable -> L15
        r0.close();
        return r11;
    L6:
        if (r5.length() == 0) goto L8;
        r8.setDateFormat(r5);     // Catch: Throwable -> L15
        r8.jsonCfg(SerializerFeature.WriteDateUseDateFormat, true);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        r0.close();
        throw th;
    }

    public static String toJSONString(Object r6, SerializeConfig r7, SerializeFilter[] r8, SerializerFeature... r9) {
        return toJSONString(r6, r7, r8, null, DEFAULT_GENERATE_FEATURE, r9);
    }

    public static String toJSONString(Object r1, SerializeConfig r2, SerializerFeature... r3) {
        return toJSONString(r1, r2, null, r3);
    }

    public static String toJSONString(Object r6, SerializeFilter r7, SerializerFeature... r8) {
        return toJSONString(r6, SerializeConfig.globalInstance, new SerializeFilter[]{r7}, null, DEFAULT_GENERATE_FEATURE, r8);
    }

    public static String toJSONString(Object r2, boolean r3) {
        if (r3 == true) goto L6;
        return toJSONString(r2);
    L6:
        return toJSONString(r2, new SerializerFeature[]{SerializerFeature.PrettyFormat});
    }

    public static String toJSONString(Object r6, SerializeFilter[] r7, SerializerFeature... r8) {
        return toJSONString(r6, SerializeConfig.globalInstance, r7, null, DEFAULT_GENERATE_FEATURE, r8);
    }

    public static String toJSONString(Object r1, SerializerFeature... r2) {
        return toJSONString(r1, DEFAULT_GENERATE_FEATURE, r2);
    }

    public static String toJSONStringWithDateFormat(Object r6, String r7, SerializerFeature... r8) {
        return toJSONString(r6, SerializeConfig.globalInstance, null, r7, DEFAULT_GENERATE_FEATURE, r8);
    }

    public static String toJSONStringZ(Object r6, SerializeConfig r7, SerializerFeature... r8) {
        return toJSONString(r6, r7, emptyFilters, null, 0, r8);
    }

    public static <T> T toJavaObject(JSON r1, Class<T> r2) {
        return (T) TypeUtils.cast(r1, r2, ParserConfig.getGlobalInstance());
    }

    public static final int writeJSONString(OutputStream r8, Object r9, int r10, SerializerFeature... r11) {
        return writeJSONString(r8, IOUtils.UTF8, r9, SerializeConfig.globalInstance, null, null, r10, r11);
    }

    public static final int writeJSONString(OutputStream r1, Object r2, SerializerFeature... r3) {
        return writeJSONString(r1, r2, DEFAULT_GENERATE_FEATURE, r3);
    }

    public static final int writeJSONString(OutputStream r2, Charset r3, Object r4, SerializeConfig r5, SerializeFilter[] r6, String r7, int r8, SerializerFeature... r9) {
        SerializeWriter r0 = new SerializeWriter(null, r8, r9);
        JSONSerializer r10 = new JSONSerializer(r0, r5);     // Catch: Throwable -> L15
        if (r7 != null) goto L6;
    L8:
        if (r6 == null) goto L12;
        int r11 = r6.length;     // Catch: Throwable -> L15
        int r12 = 0;
    L10:
        if (r12 >= r11) goto L12;
        r10.addFilter(r6[r12]);     // Catch: Throwable -> L15
        r12 = r12 + 1;     // Catch: Throwable -> L15
    L12:
        r10.write(r4);     // Catch: Throwable -> L15
        int r13 = r0.writeToEx(r2, r3);     // Catch: Throwable -> L15
        r0.close();
        return r13;
    L6:
        if (r7.length() == 0) goto L8;
        r10.setDateFormat(r7);     // Catch: Throwable -> L15
        r10.jsonCfg(SerializerFeature.WriteDateUseDateFormat, true);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        r0.close();
        throw th;
    }

    public static final int writeJSONString(OutputStream r8, Charset r9, Object r10, SerializerFeature... r11) {
        return writeJSONString(r8, r9, r10, SerializeConfig.globalInstance, null, null, DEFAULT_GENERATE_FEATURE, r11);
    }

    public static void writeJSONString(Writer r1, Object r2, int r3, SerializerFeature... r4) {
        SerializeWriter r0 = new SerializeWriter(r1, r3, r4);
        new JSONSerializer(r0).write(r2);     // Catch: Throwable -> L6
        r0.close();
        return;
    L6:
        th = move-exception;
        r0.close();
        throw th;
    }

    public static void writeJSONString(Writer r1, Object r2, SerializerFeature... r3) {
        writeJSONString(r1, r2, DEFAULT_GENERATE_FEATURE, r3);
    }

    public static void writeJSONStringTo(Object r0, Writer r1, SerializerFeature... r2) {
        writeJSONString(r1, r0, r2);
    }

    public static final int writeJSONStringWithFastJsonConfig(OutputStream r2, Charset r3, Object r4, SerializeConfig r5, SerializeFilter[] r6, String r7, int r8, SerializerFeature... r9) {
        SerializeWriter r0 = new SerializeWriter(null, r8, r9);
        JSONSerializer r10 = new JSONSerializer(r0, r5);     // Catch: Throwable -> L15
        if (r7 != null) goto L6;
    L8:
        if (r6 == null) goto L12;
        int r11 = r6.length;     // Catch: Throwable -> L15
        int r12 = 0;
    L10:
        if (r12 >= r11) goto L12;
        r10.addFilter(r6[r12]);     // Catch: Throwable -> L15
        r12 = r12 + 1;     // Catch: Throwable -> L15
    L12:
        r10.write(r4);     // Catch: Throwable -> L15
        int r13 = r0.writeToEx(r2, r3);     // Catch: Throwable -> L15
        r0.close();
        return r13;
    L6:
        if (r7.length() == 0) goto L8;
        r10.setFastJsonConfigDateFormatPattern(r7);     // Catch: Throwable -> L15
        r10.jsonCfg(SerializerFeature.WriteDateUseDateFormat, true);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        r0.close();
        throw th;
    }

    @Override // com.tradplus.ads.common.serialization.JSONAware
    public String toJSONString() {
        SerializeWriter r0 = new SerializeWriter();
        new JSONSerializer(r0).write(this);     // Catch: Throwable -> L6
        String r1 = r0.toString();     // Catch: Throwable -> L6
        r0.close();
        return r1;
    L6:
        th = move-exception;
        r0.close();
        throw th;
    }

    public <T> T toJavaObject(TypeReference r2) {
        if (r2 == null) goto L4;
        Type r3 = r2.getType();
    L6:
        return (T) TypeUtils.cast(this, r3, ParserConfig.getGlobalInstance());
    L4:
        r3 = null;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T toJavaObject(Class<T> r2) {
        if (r2 != JSONArray.class) goto L5;
    L13:
        return this;
    L5:
        if (r2 == JSON.class) goto L13;
        if (r2 == Collection.class) goto L13;
        if (r2 == List.class) goto L13;
        return (T) TypeUtils.cast(this, r2, ParserConfig.getGlobalInstance());
    }

    public <T> T toJavaObject(Type r2) {
        return (T) TypeUtils.cast(this, r2, ParserConfig.getGlobalInstance());
    }

    public String toString() {
        return toJSONString();
    }

    public String toString(SerializerFeature... r4) {
        SerializeWriter r0 = new SerializeWriter(null, DEFAULT_GENERATE_FEATURE, r4);
        new JSONSerializer(r0).write(this);     // Catch: Throwable -> L6
        String r5 = r0.toString();     // Catch: Throwable -> L6
        r0.close();
        return r5;
    L6:
        th = move-exception;
        r0.close();
        throw th;
    }

    @Override // com.tradplus.ads.common.serialization.JSONStreamAware
    public void writeJSONString(Appendable r4) {
        SerializeWriter r0 = new SerializeWriter();
        new JSONSerializer(r0).write(this);     // Catch: Throwable -> L6 IOException -> L8
        r4.append(r0.toString());     // Catch: Throwable -> L6 IOException -> L8
        r0.close();
        return;
    L8:
        e = move-exception;
        throw new JSONException(e.getMessage(), e);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        r0.close();
        throw th;
    }
}
