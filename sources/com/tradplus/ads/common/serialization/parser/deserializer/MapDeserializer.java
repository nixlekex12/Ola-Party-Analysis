package com.tradplus.ads.common.serialization.parser.deserializer;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONArray;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.JSONObject;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.JSONToken;
import com.tradplus.ads.common.serialization.parser.ParseContext;
import com.tradplus.ads.common.serialization.parser.ParserConfig;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
public class MapDeserializer extends ContextObjectDeserializer {
    public static MapDeserializer instance;

    static {
        instance = new MapDeserializer();
    }

    public MapDeserializer() {
    }

    public static Object parseMap(DefaultJSONParser r9, Map<Object, Object> r10, Type r11, Type r12, Object r13) {
        JSONLexer r14 = r9.lexer;
        if (r14.token() != 12) goto L5;
    L9:
        ObjectDeserializer r0 = r9.getConfig().getDeserializer(r11);
        ObjectDeserializer r2 = r9.getConfig().getDeserializer(r12);
        r14.nextToken(r0.getFastMatchToken());
        ParseContext r3 = r9.getContext();
    L73:
    L70:
        th = move-exception;
        r9.setContext(r3);
        throw th;
    L11:
        if (r14.token() == 13) goto L12;
        Object r6 = null;
        if (r14.token() != 4) goto L44;
        if (r14.isRef() == false) goto L44;
        if (r14.isEnabled(Feature.DisableSpecialKeyDetect) == true) goto L44;
        r14.nextTokenWithColon(4);     // Catch: Throwable -> L70
        if (r14.token() != 4) goto L42;
        String r15 = r14.stringVal();     // Catch: Throwable -> L70
        if ("..".equals(r15) == false) goto L28;
        ParseContext r16 = r3.parent;     // Catch: Throwable -> L70
    L26:
        r6 = r16.object;     // Catch: Throwable -> L70
    L34:
        r14.nextToken(13);     // Catch: Throwable -> L70
        if (r14.token() != 13) goto L40;
        r14.nextToken(16);     // Catch: Throwable -> L70
        r9.setContext(r3);
        return r6;
    L40:
        throw new JSONException("illegal ref");     // Catch: Throwable -> L70
    L28:
        if ("$".equals(r15) == false) goto L33;
        r16 = r3;
    L30:
        ParseContext r17 = r16.parent;     // Catch: Throwable -> L70
        if (r17 == null) goto L26;
        r16 = r17;
        goto L30
    L33:
        r9.addResolveTask(new DefaultJSONParser.ResolveTask(r3, r15));     // Catch: Throwable -> L70
        r9.setResolveStatus(1);     // Catch: Throwable -> L70
        goto L34
    L42:
        throw new JSONException("illegal ref, " + JSONToken.name(r14.token()));     // Catch: Throwable -> L70
    L44:
        if (r10.size() != 0) goto L58;
        if (r14.token() != 4) goto L58;
        if (JSON.DEFAULT_TYPE_KEY.equals(r14.stringVal()) == false) goto L58;
        if (r14.isEnabled(Feature.DisableSpecialKeyDetect) == true) goto L58;
        r14.nextTokenWithColon(4);     // Catch: Throwable -> L70
        r14.nextToken(16);     // Catch: Throwable -> L70
        if (r14.token() == 13) goto L53;
        r14.nextToken(r0.getFastMatchToken());     // Catch: Throwable -> L70
        goto L58
    L53:
        r14.nextToken();     // Catch: Throwable -> L70
        r9.setContext(r3);
        return r10;
    L58:
        if (r14.token() == 4) goto L60;
    L62:
        Object r4 = r0.deserialze(r9, r11, null);     // Catch: Throwable -> L70
    L64:
        if (r14.token() != 17) goto L69;
        r14.nextToken(r2.getFastMatchToken());     // Catch: Throwable -> L70
        Object r5 = r2.deserialze(r9, r12, r4);     // Catch: Throwable -> L70
        r9.checkMapResolve(r10, r4);     // Catch: Throwable -> L70
        r10.put(r4, r5);     // Catch: Throwable -> L70
        if (r14.token() != 16) goto L73;
        r14.nextToken(r0.getFastMatchToken());     // Catch: Throwable -> L70
        goto L73
    L69:
        throw new JSONException("syntax error, expect :, actual " + r14.token());     // Catch: Throwable -> L70
    L60:
        if ((r0 instanceof JavaBeanDeserializer) == false) goto L62;
        String r7 = r14.stringVal();     // Catch: Throwable -> L70
        r14.nextToken();     // Catch: Throwable -> L70
        DefaultJSONParser r8 = new DefaultJSONParser(r7, r9.getConfig(), r9.getLexer().getFeatures());     // Catch: Throwable -> L70
        r8.setDateFormat(r9.getDateFomartPattern());     // Catch: Throwable -> L70
        r4 = r0.deserialze(r8, r11, null);     // Catch: Throwable -> L70
        goto L64
    L12:
        r14.nextToken(16);     // Catch: Throwable -> L70
        r9.setContext(r3);
        return r10;
    L5:
        if (r14.token() == 16) goto L9;
        throw new JSONException("syntax error, expect {, actual " + r14.tokenName());
    }

    public static Map parseMap(DefaultJSONParser r1, Map<String, Object> r2, Type r3, Object r4) {
        return parseMap(r1, r2, r3, r4, 0);
    }

    public static Map parseMap(DefaultJSONParser r10, Map<String, Object> r11, Type r12, Object r13, int r14) {
        JSONLexer r0 = r10.lexer;
        int r1 = r0.token();
        int r2 = 0;
        if (r1 == 12) goto L17;
        String r15 = "syntax error, expect {, actual " + r0.tokenName();
        if ((r13 instanceof String) == false) goto L7;
        r15 = (r15 + ", fieldName ") + r13;
    L7:
        String r16 = (r15 + ", ") + r0.info();
        if (r1 == 4) goto L16;
        JSONArray r17 = new JSONArray();
        r10.parseArray(r17, r13);
        if (r17.size() != 1) goto L16;
        Object r18 = r17.get(0);
        if ((r18 instanceof JSONObject) == false) goto L16;
        return (JSONObject) r18;
    L16:
        throw new JSONException(r16);
    L17:
        ParseContext r3 = r10.getContext();
    L102:
        r0.skipWhitespace();     // Catch: Throwable -> L99
        char r4 = r0.getCurrent();     // Catch: Throwable -> L99
        if (r0.isEnabled(Feature.AllowArbitraryCommas) == false) goto L25;
    L21:
        if (r4 != ',') goto L25;
        r0.next();     // Catch: Throwable -> L99
        r0.skipWhitespace();     // Catch: Throwable -> L99
        r4 = r0.getCurrent();     // Catch: Throwable -> L99
    L25:
        if (r4 != '\"') goto L32;
        String r5 = r0.scanSymbol(r10.getSymbolTable(), '\"');     // Catch: Throwable -> L99
        r0.skipWhitespace();     // Catch: Throwable -> L99
        if (r0.getCurrent() != ':') goto L30;
    L51:
        r0.next();     // Catch: Throwable -> L99
        r0.skipWhitespace();     // Catch: Throwable -> L99
        r0.getCurrent();     // Catch: Throwable -> L99
        r0.resetStringPosition();     // Catch: Throwable -> L99
        Object r8 = null;
        if (r5 != JSON.DEFAULT_TYPE_KEY) goto L76;
        Feature r6 = Feature.DisableSpecialKeyDetect;     // Catch: Throwable -> L99
        if (r0.isEnabled(r6) == true) goto L76;
        if (Feature.isEnabled(r14, r6) == true) goto L76;
        String r7 = r0.scanSymbol(r10.getSymbolTable(), '\"');     // Catch: Throwable -> L99
        ParserConfig r9 = r10.getConfig();     // Catch: Throwable -> L99
        if (r7.equals("java.util.HashMap") == false) goto L60;
        Class<?> r19 = HashMap.class;
    L62:
        if (Map.class.isAssignableFrom(r19) == false) goto L68;
        r0.nextToken(16);     // Catch: Throwable -> L99
        if (r0.token() != 13) goto L92;
        r0.nextToken(16);     // Catch: Throwable -> L99
        r10.setContext(r3);
        return r11;
    L92:
        r2 = r2 + 1;
        goto L102
    L68:
        ObjectDeserializer r110 = r9.getDeserializer(r19);     // Catch: Throwable -> L99
        r0.nextToken(16);     // Catch: Throwable -> L99
        r10.setResolveStatus(2);     // Catch: Throwable -> L99
        if (r3 != null) goto L71;
    L73:
        Map r111 = (Map) r110.deserialze(r10, r19, r13);     // Catch: Throwable -> L99
        r10.setContext(r3);
        return r111;
    L71:
        if ((r13 instanceof Integer) == true) goto L73;
        r10.popContext();     // Catch: Throwable -> L99
        goto L73
    L60:
        r19 = r9.checkAutoType(r7, null, r0.getFeatures());     // Catch: Throwable -> L99
    L76:
        r0.nextToken();     // Catch: Throwable -> L99
        if (r2 == 0) goto L80;
        r10.setContext(r3);     // Catch: Throwable -> L99
    L80:
        if (r0.token() != 8) goto L82;
        r0.nextToken();     // Catch: Throwable -> L99
    L83:
        r11.put(r5, r8);     // Catch: Throwable -> L99
        r10.checkMapResolve(r11, r5);     // Catch: Throwable -> L99
        r10.setContext(r3, r8, r5);     // Catch: Throwable -> L99
        r10.setContext(r3);     // Catch: Throwable -> L99
        int r20 = r0.token();     // Catch: Throwable -> L99
        if (r20 == 20) goto L93;
        if (r20 == 15) goto L93;
        if (r20 != 13) goto L92;
        r0.nextToken();     // Catch: Throwable -> L99
        r10.setContext(r3);
        return r11;
    L93:
        r10.setContext(r3);
        return r11;
    L82:
        r8 = r10.parseObject(r12, r5);     // Catch: Throwable -> L99
        goto L83
    L30:
        throw new JSONException("expect ':' at " + r0.pos());     // Catch: Throwable -> L99
    L32:
        if (r4 == '}') goto L33;
        if (r4 != '\'') goto L48;
        if (r0.isEnabled(Feature.AllowSingleQuotes) == false) goto L46;
        r5 = r0.scanSymbol(r10.getSymbolTable(), '\'');     // Catch: Throwable -> L99
        r0.skipWhitespace();     // Catch: Throwable -> L99
        if (r0.getCurrent() == ':') goto L51;
        throw new JSONException("expect ':' at " + r0.pos());     // Catch: Throwable -> L99
    L46:
        throw new JSONException("syntax error");     // Catch: Throwable -> L99
    L48:
        if (r0.isEnabled(Feature.AllowUnQuotedFieldNames) == false) goto L98;
        r5 = r0.scanSymbolUnQuoted(r10.getSymbolTable());     // Catch: Throwable -> L99
        r0.skipWhitespace();     // Catch: Throwable -> L99
        char r21 = r0.getCurrent();     // Catch: Throwable -> L99
        if (r21 == ':') goto L51;
        throw new JSONException("expect ':' at " + r0.pos() + ", actual " + r21);     // Catch: Throwable -> L99
    L98:
        throw new JSONException("syntax error");     // Catch: Throwable -> L99
    L33:
        r0.next();     // Catch: Throwable -> L99
        r0.resetStringPosition();     // Catch: Throwable -> L99
        r0.nextToken(16);     // Catch: Throwable -> L99
        r10.setContext(r3);
        return r11;
    L99:
        th = move-exception;
        r10.setContext(r3);
        throw th;
    }

    public Map<Object, Object> createMap(Type r2) {
        return createMap(r2, JSON.DEFAULT_GENERATE_FEATURE);
    }

    public Map<Object, Object> createMap(Type r4, int r5) {
        if (r4 != Properties.class) goto L7;
        return new Properties();
    L7:
        if (r4 != Hashtable.class) goto L11;
        return new Hashtable();
    L11:
        if (r4 != IdentityHashMap.class) goto L15;
        return new IdentityHashMap();
    L15:
        if (r4 == SortedMap.class) goto L63;
        if (r4 == TreeMap.class) goto L63;
        if (r4 == ConcurrentMap.class) goto L61;
        if (r4 == ConcurrentHashMap.class) goto L61;
        if (r4 != Map.class) goto L32;
        if ((Feature.OrderedField.mask & r5) == 0) goto L30;
        return new LinkedHashMap();
    L30:
        return new HashMap();
    L32:
        if (r4 != HashMap.class) goto L36;
        return new HashMap();
    L36:
        if (r4 != LinkedHashMap.class) goto L40;
        return new LinkedHashMap();
    L40:
        if ((r4 instanceof ParameterizedType) == false) goto L47;
        ParameterizedType r6 = (ParameterizedType) r4;
        Type r0 = r6.getRawType();
        if (EnumMap.class.equals(r0) == false) goto L46;
        return new EnumMap((Class) r6.getActualTypeArguments()[0]);
    L46:
        return createMap(r0, r5);
    L47:
        Class r7 = (Class) r4;
        if (r7.isInterface() == true) goto L59;
        if ("java.util.Collections$UnmodifiableMap".equals(r7.getName()) == true) goto L52;
        return (Map) r7.newInstance();
    L55:
        e = move-exception;
        throw new JSONException("unsupport type " + r4, e);
    L52:
        return new HashMap();
    L59:
        throw new JSONException("unsupport type " + r4);
    L61:
        return new ConcurrentHashMap();
    L63:
        return new TreeMap();
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ContextObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r8, Type r9, Object r10, String r11, int r12) {
        if (r9 == JSONObject.class) goto L5;
    L8:
        JSONLexer r13 = r8.lexer;
        if (r13.token() != 8) goto L13;
        r13.nextToken(16);
        return null;
    L13:
        if ((r9 instanceof Class) == true) goto L15;
    L17:
        boolean r0 = false;
    L19:
        if ((r13.getFeatures() & Feature.OrderedField.mask) == 0) goto L21;
        Map<Object, Object> r14 = createMap(r9, r13.getFeatures());
    L22:
        Map<Object, Object> r5 = r14;
        ParseContext r15 = r8.getContext();
        r8.setContext(r15, r5, r10);     // Catch: Throwable -> L28
        Map r16 = (T) deserialze(r8, r9, r10, r5, r12);
        if (r0 == false) goto L26;
        r16 = (T) Collections.unmodifiableMap(r16);
    L26:
        r8.setContext(r15);
        return (T) r16;
    L28:
        th = move-exception;
        r8.setContext(r15);
        throw th;
    L21:
        r14 = createMap(r9);
        goto L22
    L15:
        if ("java.util.Collections$UnmodifiableMap".equals(((Class) r9).getName()) == false) goto L17;
        r0 = true;
        goto L19
    L5:
        if (r8.getFieldTypeResolver() != null) goto L8;
        return (T) r8.parseObject();
    }

    protected Object deserialze(DefaultJSONParser r7, Type r8, Object r9, Map r10) {
        return deserialze(r7, r8, r9, r10, 0);
    }

    protected Object deserialze(DefaultJSONParser r4, Type r5, Object r6, Map r7, int r8) {
        if ((r5 instanceof ParameterizedType) == false) goto L15;
        ParameterizedType r9 = (ParameterizedType) r5;
        Type r0 = r9.getActualTypeArguments()[0];
        if (r7.getClass().getName().equals("org.springframework.util.LinkedMultiValueMap") == false) goto L7;
        Type r10 = List.class;
    L9:
        if (String.class != r0) goto L13;
        return parseMap(r4, r7, r10, r6, r8);
    L13:
        return parseMap(r4, r7, r0, r10, r6);
    L7:
        r10 = r9.getActualTypeArguments()[1];
        goto L9
    L15:
        return r4.parseObject(r7, r6);
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 12;
    }
}
