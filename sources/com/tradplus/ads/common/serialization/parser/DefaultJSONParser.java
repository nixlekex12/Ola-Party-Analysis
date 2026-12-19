package com.tradplus.ads.common.serialization.parser;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONArray;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.JSONObject;
import com.tradplus.ads.common.serialization.JSONPath;
import com.tradplus.ads.common.serialization.JSONPathException;
import com.tradplus.ads.common.serialization.parser.deserializer.ExtraProcessable;
import com.tradplus.ads.common.serialization.parser.deserializer.ExtraProcessor;
import com.tradplus.ads.common.serialization.parser.deserializer.ExtraTypeProvider;
import com.tradplus.ads.common.serialization.parser.deserializer.FieldDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.FieldTypeResolver;
import com.tradplus.ads.common.serialization.parser.deserializer.JavaBeanDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.MapDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.PropertyProcessable;
import com.tradplus.ads.common.serialization.parser.deserializer.ResolveFieldDeserializer;
import com.tradplus.ads.common.serialization.parser.deserializer.ThrowableDeserializer;
import com.tradplus.ads.common.serialization.serializer.BeanContext;
import com.tradplus.ads.common.serialization.serializer.IntegerCodec;
import com.tradplus.ads.common.serialization.serializer.LongCodec;
import com.tradplus.ads.common.serialization.serializer.StringCodec;
import com.tradplus.ads.common.serialization.util.FieldInfo;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.io.Closeable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultJSONParser implements Closeable {
    private static final Set<Class<?>> primitiveClasses = null;
    private String[] autoTypeAccept;
    private boolean autoTypeEnable;
    protected ParserConfig config;
    protected ParseContext context;
    private ParseContext[] contextArray;
    private int contextArrayIndex;
    private DateFormat dateFormat;
    private String dateFormatPattern;
    private List<ExtraProcessor> extraProcessors;
    private List<ExtraTypeProvider> extraTypeProviders;
    protected FieldTypeResolver fieldTypeResolver;
    public final Object input;
    protected transient BeanContext lastBeanContext;
    public final JSONLexer lexer;
    private int objectKeyLevel;
    public int resolveStatus;
    private List<ResolveTask> resolveTaskList;
    public final SymbolTable symbolTable;

    public static class ResolveTask {
        public final ParseContext context;
        public FieldDeserializer fieldDeserializer;
        public ParseContext ownerContext;
        public final String referenceValue;

        public ResolveTask(ParseContext r1, String r2) {
            this.context = r1;
            this.referenceValue = r2;
        }
    }

    static {
        primitiveClasses = new HashSet();
        int r3 = 0;
        Class<?>[] r1 = {Boolean.TYPE, Byte.TYPE, Short.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE, Boolean.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class, BigInteger.class, BigDecimal.class, String.class};
    L3:
        if (r3 >= 17) goto L5;
        primitiveClasses.add(r1[r3]);
        r3 = r3 + 1;
        goto L3
    }

    public DefaultJSONParser(JSONLexer r2) {
        this(r2, ParserConfig.getGlobalInstance());
    }

    public DefaultJSONParser(JSONLexer r2, ParserConfig r3) {
        this(null, r2, r3);
    }

    public DefaultJSONParser(Object r3, JSONLexer r4, ParserConfig r5) {
        this.dateFormatPattern = JSON.DEFFAULT_DATE_FORMAT;
        this.contextArrayIndex = 0;
        this.resolveStatus = 0;
        this.extraTypeProviders = null;
        this.extraProcessors = null;
        this.fieldTypeResolver = null;
        this.objectKeyLevel = 0;
        this.autoTypeAccept = null;
        this.lexer = r4;
        this.input = r3;
        this.config = r5;
        this.symbolTable = r5.symbolTable;
        char r6 = r4.getCurrent();
        if (r6 != '{') goto L7;
        r4.next();
        JSONLexerBase r7 = (JSONLexerBase) r4;
        int r8 = 12;
    L5:
        r7.token = r8;
        return;
    L7:
        if (r6 != '[') goto L9;
        r4.next();
        r7 = (JSONLexerBase) r4;
        r8 = 14;
        goto L5
    L9:
        r4.nextToken();
    }

    public DefaultJSONParser(String r3) {
        this(r3, ParserConfig.getGlobalInstance(), JSON.DEFAULT_PARSER_FEATURE);
    }

    public DefaultJSONParser(String r3, ParserConfig r4) {
        this(r3, new JSONScanner(r3, JSON.DEFAULT_PARSER_FEATURE), r4);
    }

    public DefaultJSONParser(String r2, ParserConfig r3, int r4) {
        this(r2, new JSONScanner(r2, r4), r3);
    }

    public DefaultJSONParser(char[] r2, int r3, ParserConfig r4, int r5) {
        this(r2, new JSONScanner(r2, r3, r5), r4);
    }

    private void addContext(ParseContext r6) {
        int r0 = this.contextArrayIndex;
        this.contextArrayIndex = r0 + 1;
        ParseContext[] r1 = this.contextArray;
        if (r1 != null) goto L6;
        this.contextArray = new ParseContext[8];
    L8:
        this.contextArray[r0] = r6;
        return;
    L6:
        if (r0 < r1.length) goto L8;
        ParseContext[] r2 = new ParseContext[(r1.length * 3) / 2];
        System.arraycopy(r1, 0, r2, 0, r1.length);
        this.contextArray = r2;
        goto L8
    }

    public final void accept(int r5) {
        JSONLexer r0 = this.lexer;
        if (r0.token() != r5) goto L7;
        r0.nextToken();
        return;
    L7:
        throw new JSONException("syntax error, expect " + JSONToken.name(r5) + ", actual " + JSONToken.name(r0.token()));
    }

    public final void accept(int r3, int r4) {
        JSONLexer r0 = this.lexer;
        if (r0.token() != r3) goto L5;
        r0.nextToken(r4);
        return;
    L5:
        throwException(r3);
    }

    public void acceptType(String r5) {
        JSONLexer r0 = this.lexer;
        r0.nextTokenWithColon();
        if (r0.token() != 4) goto L13;
        if (r5.equals(r0.stringVal()) == false) goto L11;
        r0.nextToken();
        if (r0.token() != 16) goto L14;
        r0.nextToken();
        return;
    L14:
        return;
    L11:
        throw new JSONException("type not match error");
    L13:
        throw new JSONException("type not match error");
    }

    public void addResolveTask(ResolveTask r3) {
        if (this.resolveTaskList != null) goto L5;
        this.resolveTaskList = new ArrayList(2);
    L5:
        this.resolveTaskList.add(r3);
    }

    public void checkListResolve(Collection r5) {
        if (this.resolveStatus == 1) goto L5;
        return;
    L5:
        if ((r5 instanceof List) == false) goto L7;
        int r0 = r5.size() - 1;
        ResolveTask r1 = getLastResolveTask();
        r1.fieldDeserializer = new ResolveFieldDeserializer(this, (List) r5, r0);
        r1.ownerContext = this.context;
    L8:
        setResolveStatus(0);
        return;
    L7:
        ResolveTask r2 = getLastResolveTask();
        r2.fieldDeserializer = new ResolveFieldDeserializer(r5);
        r2.ownerContext = this.context;
        goto L8
    }

    public void checkMapResolve(Map r3, Object r4) {
        if (this.resolveStatus != 1) goto L6;
        ResolveFieldDeserializer r0 = new ResolveFieldDeserializer(r3, r4);
        ResolveTask r5 = getLastResolveTask();
        r5.fieldDeserializer = r0;
        r5.ownerContext = this.context;
        setResolveStatus(0);
        return;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        JSONLexer r0 = this.lexer;
    L12:
        th = move-exception;
        r0.close();
        throw th;
    L4:
        if (r0.isEnabled(Feature.AutoCloseSource) == true) goto L6;
    L10:
        r0.close();
        return;
    L6:
        if (r0.token() == 20) goto L10;
        throw new JSONException("not close json text, token : " + JSONToken.name(r0.token()));     // Catch: Throwable -> L12
    }

    public ParserConfig getConfig() {
        return this.config;
    }

    public ParseContext getContext() {
        return this.context;
    }

    public String getDateFomartPattern() {
        return this.dateFormatPattern;
    }

    public DateFormat getDateFormat() {
        if (this.dateFormat != null) goto L6;
        SimpleDateFormat r0 = new SimpleDateFormat(this.dateFormatPattern, this.lexer.getLocale());
        this.dateFormat = r0;
        r0.setTimeZone(this.lexer.getTimeZone());
    L6:
        return this.dateFormat;
    }

    public List<ExtraProcessor> getExtraProcessors() {
        if (this.extraProcessors != null) goto L6;
        this.extraProcessors = new ArrayList(2);
    L6:
        return this.extraProcessors;
    }

    public List<ExtraTypeProvider> getExtraTypeProviders() {
        if (this.extraTypeProviders != null) goto L6;
        this.extraTypeProviders = new ArrayList(2);
    L6:
        return this.extraTypeProviders;
    }

    public FieldTypeResolver getFieldTypeResolver() {
        return this.fieldTypeResolver;
    }

    public String getInput() {
        Object r0 = this.input;
        if ((r0 instanceof char[]) == false) goto L7;
        return new String((char[]) r0);
    L7:
        return r0.toString();
    }

    public ResolveTask getLastResolveTask() {
        List<ResolveTask> r0 = this.resolveTaskList;
        return r0.get(r0.size() - 1);
    }

    public JSONLexer getLexer() {
        return this.lexer;
    }

    public Object getObject(String r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.contextArrayIndex) goto L10;
        if (r3.equals(this.contextArray[r0].toString()) == true) goto L8;
        r0 = r0 + 1;
        goto L4
    L8:
        return this.contextArray[r0].object;
    L10:
        return null;
    }

    public int getResolveStatus() {
        return this.resolveStatus;
    }

    public List<ResolveTask> getResolveTaskList() {
        if (this.resolveTaskList != null) goto L6;
        this.resolveTaskList = new ArrayList(2);
    L6:
        return this.resolveTaskList;
    }

    public SymbolTable getSymbolTable() {
        return this.symbolTable;
    }

    public void handleResovleTask(Object r10) {
        List<ResolveTask> r0 = this.resolveTaskList;
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = r0.size();
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L34;
        ResolveTask r3 = this.resolveTaskList.get(r2);
        String r4 = r3.referenceValue;
        Object r5 = null;
        ParseContext r6 = r3.ownerContext;
        if (r6 == null) goto L11;
        r5 = r6.object;
    L11:
        if (r4.startsWith("$") == false) goto L19;
        Object r7 = getObject(r4);
        if (r7 == null) goto L35;
    L20:
        FieldDeserializer r8 = r3.fieldDeserializer;
        if (r8 == null) goto L33;
        if (r7 != null) goto L24;
    L32:
        r8.setValue(r5, r7);
        goto L33
    L24:
        if (r7.getClass() != JSONObject.class) goto L32;
        FieldInfo r9 = r8.fieldInfo;
        if (r9 == null) goto L32;
        if (Map.class.isAssignableFrom(r9.fieldClass) == true) goto L32;
        Object r11 = this.contextArray[0].object;
        JSONPath r12 = JSONPath.compile(r4);
        if (r12.isRef() == false) goto L32;
        r7 = r12.eval(r11);
    L33:
        r2 = r2 + 1;
        goto L6
    L35:
        JSONPath r13 = JSONPath.compile(r4);     // Catch: JSONPathException -> L18
        if (r13.isRef() == false) goto L20;
        r7 = r13.eval(r10);     // Catch: JSONPathException -> L18
        goto L20
    L19:
        r7 = r3.context.object;
        goto L20
    }

    public boolean isEnabled(Feature r2) {
        return this.lexer.isEnabled(r2);
    }

    public void jsonCfg(Feature r2, boolean r3) {
        this.lexer.jsonCfg(r2, r3);
    }

    public Object parse() {
        return parse(null);
    }

    public Object parse(PropertyProcessable r11, Object r12) {
        int r1 = 0;
        if (this.lexer.token() == 12) goto L15;
        String r13 = "syntax error, expect {, actual " + this.lexer.tokenName();
        if ((r12 instanceof String) == false) goto L7;
        r13 = (r13 + ", fieldName ") + r12;
    L7:
        String r14 = (r13 + ", ") + this.lexer.info();
        JSONArray r0 = new JSONArray();
        parseArray(r0, r12);
        if (r0.size() != 1) goto L14;
        Object r15 = r0.get(0);
        if ((r15 instanceof JSONObject) == false) goto L14;
        return (JSONObject) r15;
    L14:
        throw new JSONException(r14);
    L15:
        ParseContext r2 = this.context;
    L94:
        this.lexer.skipWhitespace();     // Catch: Throwable -> L91
        char r3 = this.lexer.getCurrent();     // Catch: Throwable -> L91
        if (this.lexer.isEnabled(Feature.AllowArbitraryCommas) == false) goto L23;
    L19:
        if (r3 != ',') goto L23;
        this.lexer.next();     // Catch: Throwable -> L91
        this.lexer.skipWhitespace();     // Catch: Throwable -> L91
        r3 = this.lexer.getCurrent();     // Catch: Throwable -> L91
    L23:
        if (r3 != '\"') goto L30;
        String r4 = this.lexer.scanSymbol(this.symbolTable, '\"');     // Catch: Throwable -> L91
        this.lexer.skipWhitespace();     // Catch: Throwable -> L91
        if (this.lexer.getCurrent() != ':') goto L28;
    L49:
        this.lexer.next();     // Catch: Throwable -> L91
        this.lexer.skipWhitespace();     // Catch: Throwable -> L91
        this.lexer.getCurrent();     // Catch: Throwable -> L91
        this.lexer.resetStringPosition();     // Catch: Throwable -> L91
        Object r7 = null;
        if (r4 == JSON.DEFAULT_TYPE_KEY) goto L52;
    L68:
        this.lexer.nextToken();     // Catch: Throwable -> L91
        if (r1 == 0) goto L71;
        setContext(r2);     // Catch: Throwable -> L91
    L71:
        Type r5 = r11.getType(r4);     // Catch: Throwable -> L91
        if (this.lexer.token() != 8) goto L74;
        this.lexer.nextToken();     // Catch: Throwable -> L91
    L75:
        r11.apply(r4, r7);     // Catch: Throwable -> L91
        setContext(r2, r7, r4);     // Catch: Throwable -> L91
        setContext(r2);     // Catch: Throwable -> L91
        int r6 = this.lexer.token();     // Catch: Throwable -> L91
        if (r6 == 20) goto L85;
        if (r6 == 15) goto L85;
        if (r6 != 13) goto L84;
        this.lexer.nextToken();     // Catch: Throwable -> L91
        setContext(r2);
        return r11;
    L84:
        r1 = r1 + 1;
    L85:
        setContext(r2);
        return r11;
    L74:
        r7 = parseObject(r5, r4);     // Catch: Throwable -> L91
        goto L75
    L52:
        if (this.lexer.isEnabled(Feature.DisableSpecialKeyDetect) == true) goto L68;
        Class<?> r8 = this.config.checkAutoType(this.lexer.scanSymbol(this.symbolTable, '\"'), null, this.lexer.getFeatures());     // Catch: Throwable -> L91
        if (Map.class.isAssignableFrom(r8) == false) goto L60;
        this.lexer.nextToken(16);     // Catch: Throwable -> L91
        if (this.lexer.token() != 13) goto L84;
        this.lexer.nextToken(16);     // Catch: Throwable -> L91
        setContext(r2);
        return r11;
    L60:
        ObjectDeserializer r16 = this.config.getDeserializer(r8);     // Catch: Throwable -> L91
        this.lexer.nextToken(16);     // Catch: Throwable -> L91
        setResolveStatus(2);     // Catch: Throwable -> L91
        if (r2 != null) goto L63;
    L65:
        Map r17 = (Map) r16.deserialze(this, r8, r12);     // Catch: Throwable -> L91
        setContext(r2);
        return r17;
    L63:
        if ((r12 instanceof Integer) == true) goto L65;
        popContext();     // Catch: Throwable -> L91
        goto L65
    L28:
        throw new JSONException("expect ':' at " + this.lexer.pos());     // Catch: Throwable -> L91
    L30:
        if (r3 == '}') goto L31;
        if (r3 != '\'') goto L46;
        if (this.lexer.isEnabled(Feature.AllowSingleQuotes) == false) goto L44;
        r4 = this.lexer.scanSymbol(this.symbolTable, '\'');     // Catch: Throwable -> L91
        this.lexer.skipWhitespace();     // Catch: Throwable -> L91
        if (this.lexer.getCurrent() == ':') goto L49;
        throw new JSONException("expect ':' at " + this.lexer.pos());     // Catch: Throwable -> L91
    L44:
        throw new JSONException("syntax error");     // Catch: Throwable -> L91
    L46:
        if (this.lexer.isEnabled(Feature.AllowUnQuotedFieldNames) == false) goto L90;
        r4 = this.lexer.scanSymbolUnQuoted(this.symbolTable);     // Catch: Throwable -> L91
        this.lexer.skipWhitespace();     // Catch: Throwable -> L91
        char r9 = this.lexer.getCurrent();     // Catch: Throwable -> L91
        if (r9 == ':') goto L49;
        throw new JSONException("expect ':' at " + this.lexer.pos() + ", actual " + r9);     // Catch: Throwable -> L91
    L90:
        throw new JSONException("syntax error");     // Catch: Throwable -> L91
    L31:
        this.lexer.next();     // Catch: Throwable -> L91
        this.lexer.resetStringPosition();     // Catch: Throwable -> L91
        this.lexer.nextToken(16);     // Catch: Throwable -> L91
        setContext(r2);
        return r11;
    L91:
        th = move-exception;
        setContext(r2);
        throw th;
    }

    public Object parse(Object r8) {
        JSONLexer r0 = this.lexer;
        int r1 = r0.token();
        if (r1 != 2) goto L5;
        Number r9 = r0.integerValue();
        r0.nextToken();
        return r9;
    L5:
        if (r1 != 3) goto L7;
        Number r10 = r0.decimalValue(r0.isEnabled(Feature.UseBigDecimal));
        r0.nextToken();
        return r10;
    L7:
        if (r1 != 4) goto L9;
        String r11 = r0.stringVal();
        r0.nextToken(16);
        if (r0.isEnabled(Feature.AllowISO8601DateFormat) == false) goto L70;
        JSONScanner r2 = new JSONScanner(r11);
    L67:
        th = move-exception;
        r2.close();
        throw th;
    L62:
        if (r2.scanISO8601DateIfMatch() == false) goto L66;
        Date r12 = r2.getCalendar().getTime();     // Catch: Throwable -> L67
        r2.close();
        return r12;
    L66:
        r2.close();
    L70:
        return r11;
    L9:
        if (r1 == 12) goto L57;
        if (r1 != 14) goto L13;
        JSONArray r3 = new JSONArray();
        parseArray(r3, r8);
        if (r0.isEnabled(Feature.UseObjectArray) == true) goto L54;
        return r3;
    L54:
        return r3.toArray();
    L13:
        if (r1 == 18) goto L46;
        if (r1 == 26) goto L43;
        switch(r1) {
            case 6: goto L41;
            case 7: goto L39;
            case 8: goto L37;
            case 9: goto L31;
            default: goto L17;
        };
    L17:
        switch(r1) {
            case 20: goto L27;
            case 21: goto L25;
            case 22: goto L22;
            case 23: goto L20;
            default: goto L19;
        };
    L20:
        r0.nextToken();
        return null;
    L22:
        r0.nextToken();
        Collection r4 = new TreeSet();
    L23:
        parseArray(r4, r8);
        return r4;
    L25:
        r0.nextToken();
        r4 = new HashSet();
        goto L23
    L19:
        throw new JSONException("syntax error, " + r0.info());
    L27:
        if (r0.isBlankInput() == false) goto L30;
        return null;
    L30:
        throw new JSONException("unterminated json string, " + r0.info());
    L31:
        r0.nextToken(18);
        if (r0.token() != 18) goto L36;
        r0.nextToken(10);
        accept(10);
        long r5 = r0.integerValue().longValue();
        accept(2);
        accept(11);
        return new Date(r5);
    L36:
        throw new JSONException("syntax error");
    L37:
        r0.nextToken();
        return null;
    L39:
        r0.nextToken();
        return Boolean.FALSE;
    L41:
        r0.nextToken();
        return Boolean.TRUE;
    L43:
        byte[] r13 = r0.bytesValue();
        r0.nextToken();
        return r13;
    L46:
        if ("NaN".equals(r0.stringVal()) == false) goto L50;
        r0.nextToken();
        return null;
    L50:
        throw new JSONException("syntax error, " + r0.info());
    L57:
        return parseObject(new JSONObject(r0.isEnabled(Feature.OrderedField)), r8);
    }

    public <T> List<T> parseArray(Class<T> r2) {
        ArrayList r0 = new ArrayList();
        parseArray(r2, r0);
        return r0;
    }

    public void parseArray(Class<?> r1, Collection r2) {
        parseArray(r1, r2);
    }

    public void parseArray(Type r2, Collection r3) {
        parseArray(r2, r3, null);
    }

    public void parseArray(Type r9, Collection r10, Object r11) {
        int r1 = this.lexer.token();
        if (r1 != 21) goto L5;
    L6:
        this.lexer.nextToken();
        r1 = this.lexer.token();
    L8:
        if (r1 != 14) goto L52;
        if (Integer.TYPE != r9) goto L13;
        ObjectDeserializer r2 = IntegerCodec.instance;
        JSONLexer r3 = this.lexer;
        int r4 = 2;
    L12:
        r3.nextToken(r4);
    L16:
        ParseContext r5 = this.context;
        setContext(r10, r11);
        int r12 = 0;
    L53:
        if (this.lexer.isEnabled(Feature.AllowArbitraryCommas) == false) goto L24;
    L20:
        if (this.lexer.token() != 16) goto L24;
        this.lexer.nextToken();     // Catch: Throwable -> L48
    L24:
        if (this.lexer.token() == 15) goto L25;
        Object r6 = null;
        if (Integer.TYPE != r9) goto L30;
        r10.add(IntegerCodec.instance.deserialze(this, null, null));     // Catch: Throwable -> L48
    L45:
        if (this.lexer.token() != 16) goto L47;
        this.lexer.nextToken(r2.getFastMatchToken());     // Catch: Throwable -> L48
    L47:
        r12 = r12 + 1;
        goto L53
    L30:
        if (String.class != r9) goto L40;
        if (this.lexer.token() != 4) goto L34;
        r6 = this.lexer.stringVal();     // Catch: Throwable -> L48
        this.lexer.nextToken(16);     // Catch: Throwable -> L48
    L38:
        r10.add(r6);     // Catch: Throwable -> L48
        goto L45
    L34:
        Object r7 = parse();     // Catch: Throwable -> L48
        if (r7 == null) goto L38;
        r6 = r7.toString();     // Catch: Throwable -> L48
        goto L38
    L40:
        if (this.lexer.token() != 8) goto L42;
        this.lexer.nextToken();     // Catch: Throwable -> L48
    L43:
        r10.add(r6);     // Catch: Throwable -> L48
        checkListResolve(r10);     // Catch: Throwable -> L48
        goto L45
    L42:
        r6 = r2.deserialze(this, r9, Integer.valueOf(r12));     // Catch: Throwable -> L48
        goto L43
    L25:
        setContext(r5);
        this.lexer.nextToken(16);
        return;
    L48:
        th = move-exception;
        setContext(r5);
        throw th;
    L13:
        if (String.class != r9) goto L15;
        r2 = StringCodec.instance;
        this.lexer.nextToken(4);
        goto L16
    L15:
        r2 = this.config.getDeserializer(r9);
        r3 = this.lexer;
        r4 = r2.getFastMatchToken();
        goto L12
    L52:
        throw new JSONException("expect '[', but " + JSONToken.name(r1) + ", " + this.lexer.info());
    L5:
        if (r1 != 22) goto L8;
        goto L6
    }

    public final void parseArray(Collection r2) {
        parseArray(r2, null);
    }

    public final void parseArray(Collection r10, Object r11) {
        JSONLexer r0 = this.lexer;
        if (r0.token() != 21) goto L5;
    L6:
        r0.nextToken();
    L8:
        if (r0.token() != 14) goto L75;
        r0.nextToken(4);
        ParseContext r3 = this.context;
        if (r3 != null) goto L12;
    L16:
        setContext(r10, r11);
        int r4 = 0;
    L76:
    L71:
        th = move-exception;
        setContext(r3);
        throw th;
    L18:
        if (r0.isEnabled(Feature.AllowArbitraryCommas) == true) goto L20;
    L22:
        int r5 = r0.token();     // Catch: Throwable -> L71
        if (r5 != 2) goto L25;
        Object r6 = r0.integerValue();     // Catch: Throwable -> L71
    L65:
        r0.nextToken(16);     // Catch: Throwable -> L71
        Object r7 = r6;
    L67:
        r10.add(r7);     // Catch: Throwable -> L71
        checkListResolve(r10);     // Catch: Throwable -> L71
        if (r0.token() != 16) goto L70;
        r0.nextToken(4);     // Catch: Throwable -> L71
    L70:
        r4 = r4 + 1;
        goto L76
    L25:
        if (r5 == 3) goto L62;
        if (r5 != 4) goto L28;
        String r8 = r0.stringVal();     // Catch: Throwable -> L71
        r0.nextToken(16);     // Catch: Throwable -> L71
        r7 = r8;
        if (r0.isEnabled(Feature.AllowISO8601DateFormat) == false) goto L67;
        JSONScanner r9 = new JSONScanner(r8);     // Catch: Throwable -> L71
        Object r12 = r8;
        if (r9.scanISO8601DateIfMatch() == false) goto L60;
        r12 = r9.getCalendar().getTime();     // Catch: Throwable -> L71
    L60:
        r9.close();     // Catch: Throwable -> L71
        r7 = r12;
        goto L67
    L28:
        if (r5 != 6) goto L30;
        r6 = Boolean.TRUE;     // Catch: Throwable -> L71
        goto L65
    L30:
        if (r5 != 7) goto L32;
        r6 = Boolean.FALSE;     // Catch: Throwable -> L71
        goto L65
    L32:
        if (r5 != 8) goto L34;
    L52:
        r7 = null;
        r0.nextToken(4);     // Catch: Throwable -> L71
        goto L67
    L34:
        if (r5 != 12) goto L36;
        r7 = parseObject(new JSONObject(r0.isEnabled(Feature.OrderedField)), Integer.valueOf(r4));     // Catch: Throwable -> L71
        goto L67
    L36:
        if (r5 == 20) goto L50;
        if (r5 == 23) goto L52;
        if (r5 != 14) goto L41;
        JSONArray r13 = new JSONArray();     // Catch: Throwable -> L71
        parseArray(r13, Integer.valueOf(r4));     // Catch: Throwable -> L71
        r7 = r13;
        if (r0.isEnabled(Feature.UseObjectArray) == false) goto L67;
        r7 = r13.toArray();     // Catch: Throwable -> L71
        goto L67
    L41:
        if (r5 == 15) goto L43;
        r7 = parse();     // Catch: Throwable -> L71
        goto L67
    L43:
        r0.nextToken(16);     // Catch: Throwable -> L71
        setContext(r3);
        return;
    L50:
        throw new JSONException("unclosed jsonArray");     // Catch: Throwable -> L71
    L62:
        if (r0.isEnabled(Feature.UseBigDecimal) == false) goto L64;
        r6 = r0.decimalValue(true);     // Catch: Throwable -> L71
        goto L65
    L64:
        r6 = r0.decimalValue(false);     // Catch: Throwable -> L71
    L20:
        if (r0.token() != 16) goto L22;
        r0.nextToken();     // Catch: Throwable -> L71
        goto L20
    L12:
        if (r3.level <= 512) goto L16;
        throw new JSONException("array level > 512");
    L75:
        throw new JSONException("syntax error, expect [, actual " + JSONToken.name(r0.token()) + ", pos " + r0.pos() + ", fieldName " + r11);
    L5:
        if (r0.token() != 22) goto L8;
        goto L6
    }

    public Object[] parseArray(Type[] r17) {
        int r3 = 8;
        if (this.lexer.token() != 8) goto L6;
        this.lexer.nextToken(16);
        return null;
    L6:
        int r6 = 14;
        if (this.lexer.token() != 14) goto L82;
        Object[] r2 = new Object[r17.length];
        if (r17.length != 0) goto L16;
        this.lexer.nextToken(15);
        if (this.lexer.token() != 15) goto L15;
        this.lexer.nextToken(16);
        return new Object[0];
    L15:
        throw new JSONException("syntax error");
    L16:
        this.lexer.nextToken(2);
        int r7 = 0;
    L18:
        if (r7 >= r17.length) goto L76;
        if (this.lexer.token() != r3) goto L22;
        this.lexer.nextToken(16);
        Object r12 = null;
    L63:
        r2[r7] = r12;
        if (this.lexer.token() == 15) goto L76;
        if (this.lexer.token() != 16) goto L74;
        if (r7 != (r17.length - 1)) goto L71;
        this.lexer.nextToken(15);
    L72:
        r7 = r7 + 1;
        r3 = 8;
        r6 = 14;
        goto L18
    L71:
        this.lexer.nextToken(2);
        goto L72
    L74:
        throw new JSONException("syntax error :" + JSONToken.name(this.lexer.token()));
    L22:
        Type r13 = r17[r7];
        if (r13 == Integer.TYPE) goto L59;
        if (r13 == Integer.class) goto L59;
        if (r13 != String.class) goto L33;
        if (this.lexer.token() != 4) goto L61;
        r12 = this.lexer.stringVal();
        this.lexer.nextToken(16);
    L61:
        Object r4 = parse();
    L62:
        r12 = TypeUtils.cast(r4, r13, this.config);
        goto L63
    L33:
        if (r7 == (r17.length - 1)) goto L35;
    L43:
        Class<?> r14 = null;
        boolean r5 = false;
    L44:
        if (r5 == true) goto L46;
    L57:
        r12 = this.config.getDeserializer(r13).deserialze(this, r13, Integer.valueOf(r7));
        goto L63
    L46:
        if (this.lexer.token() == r6) goto L57;
        ArrayList r8 = new ArrayList();
        ObjectDeserializer r15 = this.config.getDeserializer(r14);
        int r16 = r15.getFastMatchToken();
        r4 = r8;
        if (this.lexer.token() == 15) goto L62;
    L49:
        r8.add(r15.deserialze(this, r13, null));
        if (this.lexer.token() != 16) goto L52;
        this.lexer.nextToken(r16);
        goto L49
    L52:
        r4 = r8;
        if (this.lexer.token() == 15) goto L62;
        throw new JSONException("syntax error :" + JSONToken.name(this.lexer.token()));
    L35:
        if ((r13 instanceof Class) == false) goto L43;
        Class r18 = (Class) r13;
        if (r18 == byte[].class) goto L41;
        if (r18 == char[].class) goto L41;
    L42:
        r5 = r18.isArray();
        r14 = r18.getComponentType();
    L41:
        if (this.lexer.token() == 4) goto L43;
    L59:
        if (this.lexer.token() != 2) goto L61;
        r12 = Integer.valueOf(this.lexer.intValue());
        this.lexer.nextToken(16);
    L76:
        if (this.lexer.token() != 15) goto L80;
        this.lexer.nextToken(16);
        return r2;
    L80:
        throw new JSONException("syntax error");
    L82:
        throw new JSONException("syntax error : " + this.lexer.tokenName());
    }

    public Object parseArrayWithType(Type r7) {
        if (this.lexer.token() != 8) goto L6;
        this.lexer.nextToken();
        return null;
    L6:
        Type[] r0 = ((ParameterizedType) r7).getActualTypeArguments();
        if (r0.length != 1) goto L41;
        Type r1 = r0[0];
        if ((r1 instanceof Class) == false) goto L13;
        ArrayList r8 = new ArrayList();
        parseArray((Class) r1, r8);
        return r8;
    L13:
        if ((r1 instanceof WildcardType) == false) goto L25;
        WildcardType r2 = (WildcardType) r1;
        Type r3 = r2.getUpperBounds()[0];
        if (Object.class.equals(r3) == true) goto L17;
        ArrayList r9 = new ArrayList();
        parseArray((Class) r3, r9);
        return r9;
    L17:
        if (r2.getLowerBounds().length != 0) goto L21;
        return parse();
    L21:
        throw new JSONException("not support type : " + r7);
    L25:
        if ((r1 instanceof TypeVariable) == false) goto L35;
        TypeVariable r4 = (TypeVariable) r1;
        Type[] r5 = r4.getBounds();
        if (r5.length != 1) goto L33;
        Type r6 = r5[0];
        if ((r6 instanceof Class) == false) goto L35;
        ArrayList r10 = new ArrayList();
        parseArray((Class) r6, r10);
        return r10;
    L33:
        throw new JSONException("not support : " + r4);
    L35:
        if ((r1 instanceof ParameterizedType) == false) goto L39;
        ArrayList r11 = new ArrayList();
        parseArray((ParameterizedType) r1, r11);
        return r11;
    L39:
        throw new JSONException("TODO : " + r7);
    L41:
        throw new JSONException("not support type " + r7);
    }

    public void parseExtra(Object r4, String r5) {
        this.lexer.nextTokenWithColon();
        List<ExtraTypeProvider> r0 = this.extraTypeProviders;
        Type r1 = null;
        if (r0 == null) goto L8;
        Iterator<ExtraTypeProvider> r2 = r0.iterator();
    L6:
        if (r2.hasNext() == false) goto L8;
        r1 = r2.next().getExtraType(r4, r5);
    L8:
        if (r1 != null) goto L10;
        Object r3 = parse();
    L12:
        if ((r4 instanceof ExtraProcessable) == false) goto L15;
        ((ExtraProcessable) r4).processExtra(r5, r3);
        return;
    L15:
        List<ExtraProcessor> r6 = this.extraProcessors;
        if (r6 == null) goto L22;
        Iterator<ExtraProcessor> r7 = r6.iterator();
    L19:
        if (r7.hasNext() == false) goto L22;
        r7.next().processExtra(r4, r5, r3);
    L22:
        if (this.resolveStatus != 1) goto L27;
        this.resolveStatus = 0;
        return;
    L27:
        return;
    L10:
        r3 = parseObject(r1);
        goto L12
    }

    public Object parseKey() {
        if (this.lexer.token() != 18) goto L7;
        String r0 = this.lexer.stringVal();
        this.lexer.nextToken(16);
        return r0;
    L7:
        return parse(null);
    }

    public JSONObject parseObject() {
        Object r0 = parseObject(new JSONObject(this.lexer.isEnabled(Feature.OrderedField)));
        if ((r0 instanceof JSONObject) == true) goto L5;
        if (r0 != null) goto L10;
        return null;
    L10:
        return new JSONObject((Map) r0);
    L5:
        return (JSONObject) r0;
    }

    public <T> T parseObject(Class<T> r2) {
        return (T) parseObject(r2, null);
    }

    public <T> T parseObject(Type r2) {
        return (T) parseObject(r2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T parseObject(Type r4, Object r5) {
        int r0 = this.lexer.token();
        if (r0 != 8) goto L7;
        this.lexer.nextToken();
        return null;
    L7:
        if (r0 == 4) goto L9;
    L16:
        ObjectDeserializer r1 = this.config.getDeserializer(r4);
    L33:
        e = move-exception;
        throw e;
    L30:
        th = move-exception;
        throw new JSONException(th.getMessage(), th);
    L18:
        if (r1.getClass() != JavaBeanDeserializer.class) goto L29;
        if (this.lexer.token() == 12) goto L27;
        if (this.lexer.token() == 14) goto L27;
        throw new JSONException("syntax error,except start with { or [,but actually start with " + this.lexer.tokenName());     // Catch: Throwable -> L30 JSONException -> L33
    L27:
        return (T) ((JavaBeanDeserializer) r1).deserialze(this, r4, r5, 0);
    L29:
        return (T) r1.deserialze(this, r4, r5);
    L9:
        if (r4 != byte[].class) goto L13;
        T r6 = (T) this.lexer.bytesValue();
        this.lexer.nextToken();
        return r6;
    L13:
        if (r4 != char[].class) goto L16;
        String r7 = this.lexer.stringVal();
        this.lexer.nextToken();
        return (T) r7.toCharArray();
    }

    public Object parseObject(Map r2) {
        return parseObject(r2, null);
    }

    public final Object parseObject(Map r18, Object r19) {
        JSONLexer r4 = this.lexer;
        if (r4.token() != 8) goto L7;
        r4.nextToken();
        return null;
    L7:
        if (r4.token() != 13) goto L11;
        r4.nextToken();
        return r18;
    L11:
        if (r4.token() != 4) goto L17;
        if (r4.stringVal().length() != 0) goto L17;
        r4.nextToken();
        return r18;
    L17:
        if (r4.token() != 12) goto L19;
    L23:
        ParseContext r5 = this.context;
        boolean r9 = r18 instanceof JSONObject;     // Catch: Throwable -> L379
        if (r9 == false) goto L27;
        Map r11 = ((JSONObject) r18).getInnerMap();     // Catch: Throwable -> L379
    L28:
        boolean r13 = false;
    L29:
        r4.skipWhitespace();     // Catch: Throwable -> L379
        char r14 = r4.getCurrent();     // Catch: Throwable -> L379
        if (r4.isEnabled(Feature.AllowArbitraryCommas) == false) goto L34;
    L31:
        if (r14 != ',') goto L34;
        r4.next();     // Catch: Throwable -> L379
        r4.skipWhitespace();     // Catch: Throwable -> L379
        r14 = r4.getCurrent();     // Catch: Throwable -> L379
    L34:
        boolean r10 = true;
        if (r14 != '\"') goto L42;
        Object r15 = r4.scanSymbol(this.symbolTable, '\"');     // Catch: Throwable -> L379
        r4.skipWhitespace();     // Catch: Throwable -> L379
        if (r4.getCurrent() != ':') goto L40;
    L38:
        boolean r7 = false;
    L114:
        if (r7 == true) goto L116;
        r4.next();     // Catch: Throwable -> L379
        r4.skipWhitespace();     // Catch: Throwable -> L379
    L116:
        char r8 = r4.getCurrent();     // Catch: Throwable -> L379
        r4.resetStringPosition();     // Catch: Throwable -> L379
        if (r15 != JSON.DEFAULT_TYPE_KEY) goto L192;
        if (r4.isEnabled(Feature.DisableSpecialKeyDetect) == true) goto L192;
        String r6 = r4.scanSymbol(this.symbolTable, '\"');     // Catch: Throwable -> L379
        if (r4.isEnabled(Feature.IgnoreAutoType) == true) goto L29;
        if (r18 != null) goto L125;
    L127:
        int r12 = 0;
    L129:
        if (r12 >= r6.length()) goto L137;
        char r16 = r6.charAt(r12);     // Catch: Throwable -> L379
        if (r16 < '0') goto L136;
        if (r16 > '9') goto L136;
        r12 = r12 + 1;     // Catch: Throwable -> L379
    L136:
        r10 = false;
    L137:
        if (r10 == true) goto L139;
        Object r17 = null;
        Class<?> r20 = this.config.checkAutoType(r6, null, r4.getFeatures());     // Catch: Throwable -> L379
    L140:
        if (r20 != null) goto L142;
        r11.put(JSON.DEFAULT_TYPE_KEY, r6);     // Catch: Throwable -> L379
        goto L29
    L142:
        r4.nextToken(16);     // Catch: Throwable -> L379
        if (r4.token() != 13) goto L165;
        r4.nextToken(16);     // Catch: Throwable -> L379
    L162:
        e = move-exception;
        throw new JSONException("create instance error", e);     // Catch: Throwable -> L379
    L146:
        if ((this.config.getDeserializer(r20) instanceof JavaBeanDeserializer) == false) goto L148;
        Object r0 = TypeUtils.cast(r18, r20, this.config);     // Catch: Exception -> L162 Throwable -> L379
    L149:
        if (r0 == null) goto L151;
    L160:
        setContext(r5);
        return r0;
    L151:
        if (r20 != Cloneable.class) goto L154;
        r0 = new HashMap();     // Catch: Exception -> L162 Throwable -> L379
        goto L160
    L154:
        if ("java.util.Collections$EmptyMap".equals(r6) == false) goto L157;
        r0 = Collections.emptyMap();     // Catch: Exception -> L162 Throwable -> L379
        goto L160
    L157:
        if ("java.util.Collections$UnmodifiableMap".equals(r6) == false) goto L159;
        r0 = Collections.unmodifiableMap(new HashMap());     // Catch: Exception -> L162 Throwable -> L379
        goto L160
    L159:
        r0 = r20.newInstance();     // Catch: Exception -> L162 Throwable -> L379
        goto L160
    L148:
        r0 = r17;
        goto L149
    L165:
        setResolveStatus(2);     // Catch: Throwable -> L379
        ParseContext r3 = this.context;     // Catch: Throwable -> L379
        if (r3 == null) goto L174;
        if (r19 == null) goto L174;
        if ((r19 instanceof Integer) == true) goto L174;
        if ((r3.fieldName instanceof Integer) == true) goto L174;
        popContext();     // Catch: Throwable -> L379
    L174:
        if (r18.size() <= 0) goto L178;
        Object r1 = TypeUtils.cast(r18, r20, this.config);     // Catch: Throwable -> L379
        setResolveStatus(0);     // Catch: Throwable -> L379
        parseObject(r1);     // Catch: Throwable -> L379
        setContext(r5);
        return r1;
    L178:
        ObjectDeserializer r2 = this.config.getDeserializer(r20);     // Catch: Throwable -> L379
        Class<?> r21 = r2.getClass();     // Catch: Throwable -> L379
        if (JavaBeanDeserializer.class.isAssignableFrom(r21) == false) goto L186;
        if (r21 == JavaBeanDeserializer.class) goto L186;
        if (r21 == ThrowableDeserializer.class) goto L186;
    L187:
        setResolveStatus(0);     // Catch: Throwable -> L379
    L188:
        Object r22 = r2.deserialze(this, r20, r19);     // Catch: Throwable -> L379
        setContext(r5);
        return r22;
    L186:
        if ((r2 instanceof MapDeserializer) == false) goto L188;
    L139:
        r17 = null;
        r20 = null;
        goto L140
    L125:
        if (r18.getClass().getName().equals(r6) == false) goto L127;
        r20 = r18.getClass();     // Catch: Throwable -> L379
        r17 = null;
    L192:
        if (r15 != "$ref") goto L251;
        if (r5 == null) goto L251;
        if (r18 == null) goto L198;
        if (r18.size() != 0) goto L251;
    L198:
        if (r4.isEnabled(Feature.DisableSpecialKeyDetect) == true) goto L251;
        r4.nextToken(4);     // Catch: Throwable -> L379
        if (r4.token() != 4) goto L249;
        String r23 = r4.stringVal();     // Catch: Throwable -> L379
        r4.nextToken(13);     // Catch: Throwable -> L379
        if (r4.token() != 16) goto L206;
        r11.put(r15, r23);     // Catch: Throwable -> L379
        goto L29
    L206:
        if ("@".equals(r23) == false) goto L219;
        ParseContext r24 = this.context;     // Catch: Throwable -> L379
        if (r24 == null) goto L239;
        Object r25 = r24.object;     // Catch: Throwable -> L379
        if ((r25 instanceof Object[]) == false) goto L212;
    L217:
        Object r26 = r25;
    L242:
        if (r4.token() != 13) goto L247;
        r4.nextToken(16);     // Catch: Throwable -> L379
        setContext(r5);
        return r26;
    L247:
        throw new JSONException("syntax error, " + r4.info());     // Catch: Throwable -> L379
    L212:
        if ((r25 instanceof Collection) == true) goto L217;
        ParseContext r27 = r24.parent;     // Catch: Throwable -> L379
        if (r27 == null) goto L239;
        r26 = r27.object;     // Catch: Throwable -> L379
    L239:
        r26 = null;
        goto L242
    L219:
        if ("..".equals(r23) == false) goto L226;
        Object r28 = r5.object;     // Catch: Throwable -> L379
        if (r28 == null) goto L223;
        r26 = r28;
        goto L242
    L223:
        ResolveTask r29 = new ResolveTask(r5, r23);     // Catch: Throwable -> L379
    L224:
        addResolveTask(r29);     // Catch: Throwable -> L379
    L238:
        setResolveStatus(1);     // Catch: Throwable -> L379
        goto L239
    L226:
        if ("$".equals(r23) == false) goto L236;
        ParseContext r30 = r5;
    L228:
        ParseContext r31 = r30.parent;     // Catch: Throwable -> L379
        if (r31 == null) goto L231;
        r30 = r31;
        goto L228
    L231:
        r25 = r30.object;     // Catch: Throwable -> L379
        if (r25 != null) goto L217;
        addResolveTask(new ResolveTask(r30, r23));     // Catch: Throwable -> L379
        goto L238
    L236:
        if (JSONPath.compile(r23).isRef() == false) goto L240;
        r29 = new ResolveTask(r5, r23);     // Catch: Throwable -> L379
        goto L224
    L240:
        r26 = new JSONObject().fluentPut("$ref", r23);     // Catch: Throwable -> L379
        goto L242
    L249:
        throw new JSONException("illegal ref, " + JSONToken.name(r4.token()));     // Catch: Throwable -> L379
    L251:
        if (r13 == true) goto L264;
        ParseContext r110 = this.context;     // Catch: Throwable -> L379
        if (r110 != null) goto L255;
    L259:
        ParseContext r111 = setContext(r18, r19);     // Catch: Throwable -> L379
        if (r5 != null) goto L262;
        r5 = r111;
    L262:
        r13 = true;
        goto L264
    L255:
        if (r19 != r110.fieldName) goto L259;
        if (r18 != r110.object) goto L259;
        r5 = r110;
    L264:
        if (r18.getClass() != JSONObject.class) goto L268;
        if (r15 != null) goto L268;
        r15 = "null";
    L268:
        if (r8 != '\"') goto L276;
        r4.scanString();     // Catch: Throwable -> L379
        String r32 = r4.stringVal();     // Catch: Throwable -> L379
        Object r33 = r32;
        if (r4.isEnabled(Feature.AllowISO8601DateFormat) == false) goto L285;
        JSONScanner r34 = new JSONScanner(r32);     // Catch: Throwable -> L379
        Object r35 = r32;
        if (r34.scanISO8601DateIfMatch() == false) goto L274;
        r35 = r34.getCalendar().getTime();     // Catch: Throwable -> L379
    L274:
        r34.close();     // Catch: Throwable -> L379
        r33 = r35;
    L285:
        r11.put(r15, r33);     // Catch: Throwable -> L379
        r4.skipWhitespace();     // Catch: Throwable -> L379
        char r36 = r4.getCurrent();     // Catch: Throwable -> L379
        if (r36 != ',') goto L290;
        r4.next();     // Catch: Throwable -> L379
        goto L29
    L290:
        if (r36 != '}') goto L295;
        r4.next();     // Catch: Throwable -> L379
        r4.resetStringPosition();     // Catch: Throwable -> L379
        r4.nextToken();     // Catch: Throwable -> L379
        setContext(r33, r15);     // Catch: Throwable -> L379
        setContext(r5);
        return r18;
    L295:
        throw new JSONException("syntax error, position at " + r4.pos() + ", name " + r15);     // Catch: Throwable -> L379
    L276:
        if (r8 < '0') goto L280;
        if (r8 > '9') goto L280;
    L281:
        r4.scanNumber();     // Catch: Throwable -> L379
        if (r4.token() != 2) goto L284;
        r33 = r4.integerValue();     // Catch: Throwable -> L379
        goto L285
    L284:
        r33 = r4.decimalValue(r4.isEnabled(Feature.UseBigDecimal));     // Catch: Throwable -> L379
    L280:
        if (r8 == '-') goto L281;
        if (r8 != '[') goto L315;
        r4.nextToken();     // Catch: Throwable -> L379
        JSONArray r37 = new JSONArray();     // Catch: Throwable -> L379
        if (r19 != null) goto L301;
        setContext(r5);     // Catch: Throwable -> L379
    L301:
        parseArray(r37, r15);     // Catch: Throwable -> L379
        JSONArray r38 = r37;
        if (r4.isEnabled(Feature.UseObjectArray) == false) goto L304;
        r38 = r37.toArray();     // Catch: Throwable -> L379
    L304:
        r11.put(r15, r38);     // Catch: Throwable -> L379
        if (r4.token() == 13) goto L306;
        if (r4.token() == 16) goto L29;
        throw new JSONException("syntax error");     // Catch: Throwable -> L379
    L306:
        r4.nextToken();     // Catch: Throwable -> L379
        setContext(r5);
        return r18;
    L315:
        if (r8 != '{') goto L363;
        r4.nextToken();     // Catch: Throwable -> L379
        if (r19 != null) goto L319;
    L321:
        boolean r39 = false;
    L323:
        if (r4.isEnabled(Feature.CustomMapDeserializer) == false) goto L328;
        MapDeserializer r40 = (MapDeserializer) this.config.getDeserializer(Map.class);     // Catch: Throwable -> L379
        if ((r4.getFeatures() & Feature.OrderedField.mask) == 0) goto L327;
        Map r41 = r40.createMap(Map.class, r4.getFeatures());     // Catch: Throwable -> L379
    L329:
        if (r39 == true) goto L331;
        ParseContext r42 = setContext(r5, r41, r15);     // Catch: Throwable -> L379
    L333:
        if (this.fieldTypeResolver == null) goto L340;
        if (r15 == null) goto L336;
        String r112 = r15.toString();     // Catch: Throwable -> L379
    L337:
        Type r113 = this.fieldTypeResolver.resolve(r18, r112);     // Catch: Throwable -> L379
        if (r113 == null) goto L340;
        Object r114 = this.config.getDeserializer(r113).deserialze(this, r113, r15);     // Catch: Throwable -> L379
        boolean r115 = true;
    L341:
        if (r115 == true) goto L343;
        r114 = parseObject(r41, r15);     // Catch: Throwable -> L379
    L343:
        if (r42 == null) goto L346;
        if (r41 == r114) goto L346;
        r42.object = r18;     // Catch: Throwable -> L379
    L346:
        if (r15 == null) goto L348;
        checkMapResolve(r18, r15.toString());     // Catch: Throwable -> L379
    L348:
        r11.put(r15, r114);     // Catch: Throwable -> L379
        if (r39 == false) goto L352;
        setContext(r114, r15);     // Catch: Throwable -> L379
    L352:
        if (r4.token() == 13) goto L353;
        if (r4.token() != 16) goto L362;
        if (r39 == false) goto L360;
        popContext();     // Catch: Throwable -> L379
        goto L29
    L360:
        setContext(r5);     // Catch: Throwable -> L379
        goto L29
    L362:
        throw new JSONException("syntax error, " + r4.tokenName());     // Catch: Throwable -> L379
    L353:
        r4.nextToken();     // Catch: Throwable -> L379
        setContext(r5);     // Catch: Throwable -> L379
        setContext(r5);
        return r18;
    L336:
        r112 = null;
    L340:
        r115 = false;
        r114 = null;
        goto L341
    L331:
        r42 = null;
        goto L333
    L327:
        r41 = r40.createMap(Map.class);     // Catch: Throwable -> L379
        goto L329
    L328:
        r41 = new JSONObject(r4.isEnabled(Feature.OrderedField));     // Catch: Throwable -> L379
        goto L329
    L319:
        if (r19.getClass() != Integer.class) goto L321;
        r39 = true;
        goto L323
    L363:
        r4.nextToken();     // Catch: Throwable -> L379
        r11.put(r15, parse());     // Catch: Throwable -> L379
        if (r4.token() == 13) goto L365;
        if (r4.token() == 16) goto L29;
        throw new JSONException("syntax error, position at " + r4.pos() + ", name " + r15);     // Catch: Throwable -> L379
    L365:
        r4.nextToken();     // Catch: Throwable -> L379
        setContext(r5);
        return r18;
    L40:
        throw new JSONException("expect ':' at " + r4.pos() + ", name " + r15);     // Catch: Throwable -> L379
    L42:
        if (r14 == '}') goto L43;
        if (r14 != '\'') goto L69;
        if (r4.isEnabled(Feature.AllowSingleQuotes) == false) goto L67;
        r15 = r4.scanSymbol(this.symbolTable, '\'');     // Catch: Throwable -> L379
        r4.skipWhitespace();     // Catch: Throwable -> L379
        if (r4.getCurrent() == ':') goto L38;
        throw new JSONException("expect ':' at " + r4.pos());     // Catch: Throwable -> L379
    L67:
        throw new JSONException("syntax error");     // Catch: Throwable -> L379
    L69:
        if (r14 == 26) goto L378;
        if (r14 == ',') goto L376;
        if (r14 < '0') goto L77;
        if (r14 > '9') goto L77;
    L78:
        r4.resetStringPosition();     // Catch: Throwable -> L379
        r4.scanNumber();     // Catch: Throwable -> L379
        if (r4.token() != 2) goto L82;
        Object r43 = r4.integerValue();     // Catch: NumberFormatException -> L95 Throwable -> L379
    L84:
        if (r4.isEnabled(Feature.NonStringKeyAsString) == true) goto L88;
        if (r9 == true) goto L88;
    L87:
        r15 = r43;
        if (r4.getCurrent() == ':') goto L38;
        throw new JSONException("parse number key error" + r4.info());     // Catch: Throwable -> L379
    L88:
        r43 = r43.toString();     // Catch: NumberFormatException -> L95 Throwable -> L379
        goto L87
    L82:
        r43 = r4.decimalValue(true);     // Catch: NumberFormatException -> L95 Throwable -> L379
        goto L84
    L96:
        throw new JSONException("parse number key error" + r4.info());     // Catch: Throwable -> L379
    L77:
        if (r14 == '-') goto L78;
        if (r14 != '{') goto L100;
    L111:
        int r44 = this.objectKeyLevel;     // Catch: Throwable -> L379
        this.objectKeyLevel = r44 + 1;     // Catch: Throwable -> L379
        if (r44 > 512) goto L374;
        r4.nextToken();     // Catch: Throwable -> L379
        r15 = parse();     // Catch: Throwable -> L379
        r7 = true;
        goto L114
    L374:
        throw new JSONException("object key level > 512");     // Catch: Throwable -> L379
    L100:
        if (r14 == '[') goto L111;
        if (r4.isEnabled(Feature.AllowUnQuotedFieldNames) == false) goto L110;
        r15 = r4.scanSymbolUnQuoted(this.symbolTable);     // Catch: Throwable -> L379
        r4.skipWhitespace();     // Catch: Throwable -> L379
        char r45 = r4.getCurrent();     // Catch: Throwable -> L379
        if (r45 == ':') goto L38;
        throw new JSONException("expect ':' at " + r4.pos() + ", actual " + r45);     // Catch: Throwable -> L379
    L110:
        throw new JSONException("syntax error");     // Catch: Throwable -> L379
    L376:
        throw new JSONException("syntax error");     // Catch: Throwable -> L379
    L378:
        throw new JSONException("syntax error");     // Catch: Throwable -> L379
    L43:
        r4.next();     // Catch: Throwable -> L379
        r4.resetStringPosition();     // Catch: Throwable -> L379
        r4.nextToken();     // Catch: Throwable -> L379
        if (r13 == true) goto L55;
        ParseContext r46 = this.context;     // Catch: Throwable -> L379
        if (r46 != null) goto L48;
    L52:
        ParseContext r47 = setContext(r18, r19);     // Catch: Throwable -> L379
        if (r5 != null) goto L55;
        r5 = r47;
        goto L55
    L48:
        if (r19 != r46.fieldName) goto L52;
        if (r18 != r46.object) goto L52;
        r5 = r46;
    L55:
        setContext(r5);
        return r18;
    L27:
        r11 = r18;
    L379:
        th = move-exception;
        setContext(r5);
        throw th;
    L19:
        if (r4.token() == 16) goto L23;
        throw new JSONException("syntax error, expect {, actual " + r4.tokenName() + ", " + r4.info());
    }

    public void parseObject(Object r11) {
        Class<?> r0 = r11.getClass();
        ObjectDeserializer r1 = this.config.getDeserializer(r0);
        if ((r1 instanceof JavaBeanDeserializer) == false) goto L5;
        JavaBeanDeserializer r2 = (JavaBeanDeserializer) r1;
    L7:
        if (this.lexer.token() == 12) goto L13;
        if (this.lexer.token() == 16) goto L13;
        throw new JSONException("syntax error, expect {, actual " + this.lexer.tokenName());
    L13:
        String r3 = this.lexer.scanSymbol(this.symbolTable);
        if (r3 != null) goto L24;
        if (this.lexer.token() == 13) goto L17;
        if (this.lexer.token() != 16) goto L24;
        if (this.lexer.isEnabled(Feature.AllowArbitraryCommas) == false) goto L24;
    L17:
        this.lexer.nextToken(16);
        return;
    L24:
        if (r2 == null) goto L26;
        FieldDeserializer r6 = r2.getFieldDeserializer(r3);
    L27:
        if (r6 == null) goto L29;
        FieldInfo r4 = r6.fieldInfo;
        Class<?> r7 = r4.fieldClass;
        Type r5 = r4.fieldType;
        if (r7 != Integer.TYPE) goto L40;
        this.lexer.nextTokenWithColon(2);
        Object r8 = IntegerCodec.instance.deserialze(this, r5, null);
    L46:
        r6.setValue(r11, r8);
        if (this.lexer.token() == 16) goto L13;
        if (this.lexer.token() != 13) goto L13;
        this.lexer.nextToken(16);
        return;
    L40:
        if (r7 != String.class) goto L43;
        this.lexer.nextTokenWithColon(4);
        r8 = StringCodec.deserialze(this);
        goto L46
    L43:
        if (r7 != Long.TYPE) goto L45;
        this.lexer.nextTokenWithColon(2);
        r8 = LongCodec.instance.deserialze(this, r5, null);
        goto L46
    L45:
        ObjectDeserializer r9 = this.config.getDeserializer(r7, r5);
        this.lexer.nextTokenWithColon(r9.getFastMatchToken());
        r8 = r9.deserialze(this, r5, null);
        goto L46
    L29:
        if (this.lexer.isEnabled(Feature.IgnoreNotMatch) == false) goto L35;
        this.lexer.nextTokenWithColon();
        parse();
        if (this.lexer.token() != 13) goto L13;
        this.lexer.nextToken();
        return;
    L35:
        throw new JSONException("setter not found, class " + r0.getName() + ", property " + r3);
    L26:
        r6 = null;
        goto L27
    L5:
        r2 = null;
        goto L7
    }

    public void popContext() {
        if (this.lexer.isEnabled(Feature.DisableCircularReferenceDetect) == false) goto L5;
        return;
    L5:
        this.context = this.context.parent;
        int r0 = this.contextArrayIndex;
        if (r0 > 0) goto L8;
        return;
    L8:
        int r1 = r0 - 1;
        this.contextArrayIndex = r1;
        this.contextArray[r1] = null;
    }

    public Object resolveReference(String r5) {
        if (this.contextArray != null) goto L5;
        return null;
    L5:
        int r0 = 0;
    L6:
        ParseContext[] r2 = this.contextArray;
        if (r0 >= r2.length) goto L15;
        if (r0 >= this.contextArrayIndex) goto L15;
        ParseContext r3 = r2[r0];
        if (r3.toString().equals(r5) == true) goto L13;
        r0 = r0 + 1;
        goto L6
    L13:
        return r3.object;
    L15:
        return null;
    }

    public void setConfig(ParserConfig r1) {
        this.config = r1;
    }

    public ParseContext setContext(ParseContext r3, Object r4, Object r5) {
        if (this.lexer.isEnabled(Feature.DisableCircularReferenceDetect) == false) goto L6;
        return null;
    L6:
        ParseContext r0 = new ParseContext(r3, r4, r5);
        this.context = r0;
        addContext(r0);
        return this.context;
    }

    public ParseContext setContext(Object r3, Object r4) {
        if (this.lexer.isEnabled(Feature.DisableCircularReferenceDetect) == false) goto L7;
        return null;
    L7:
        return setContext(this.context, r3, r4);
    }

    public void setContext(ParseContext r3) {
        if (this.lexer.isEnabled(Feature.DisableCircularReferenceDetect) == false) goto L5;
        return;
    L5:
        this.context = r3;
    }

    public void setDateFomrat(DateFormat r1) {
        this.dateFormat = r1;
    }

    public void setDateFormat(String r1) {
        this.dateFormatPattern = r1;
        this.dateFormat = null;
    }

    public void setFieldTypeResolver(FieldTypeResolver r1) {
        this.fieldTypeResolver = r1;
    }

    public void setResolveStatus(int r1) {
        this.resolveStatus = r1;
    }

    public void throwException(int r4) {
        throw new JSONException("syntax error, expect " + JSONToken.name(r4) + ", actual " + JSONToken.name(this.lexer.token()));
    }
}
