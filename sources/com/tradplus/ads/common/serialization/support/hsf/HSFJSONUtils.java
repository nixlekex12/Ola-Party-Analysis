package com.tradplus.ads.common.serialization.support.hsf;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONArray;
import com.tradplus.ads.common.serialization.JSONObject;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.JSONLexerBase;
import com.tradplus.ads.common.serialization.parser.ParseContext;
import com.tradplus.ads.common.serialization.parser.SymbolTable;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class HSFJSONUtils {
    static final char[] fieldName_argsObjs = null;
    static final char[] fieldName_argsTypes = null;
    static final char[] fieldName_type = null;
    static final SymbolTable typeSymbolTable = null;

    static {
        typeSymbolTable = new SymbolTable(Segment.SHARE_MINIMUM);
        fieldName_argsTypes = "\"argsTypes\"".toCharArray();
        fieldName_argsObjs = "\"argsObjs\"".toCharArray();
        fieldName_type = "\"@type\":".toCharArray();
    }

    public HSFJSONUtils() {
    }

    public static Object[] parseInvocationArguments(String r12, MethodLocator r13) {
        DefaultJSONParser r0 = new DefaultJSONParser(r12);
        JSONLexerBase r1 = (JSONLexerBase) r0.getLexer();
        Object[] r2 = null;
        ParseContext r3 = r0.setContext(null, null);
        int r4 = r1.token();
        int r5 = 0;
        if (r4 != 12) goto L28;
        char[] r6 = fieldName_argsTypes;
        SymbolTable r8 = typeSymbolTable;
        String[] r9 = r1.scanFieldStringArray(r6, -1, r8);
        if (r9 == null) goto L7;
    L11:
        Method r7 = r13.findMethod(r9);
        if (r7 != null) goto L20;
        r1.close();
        JSONObject r14 = JSON.parseObject(r12);
        Method r15 = r13.findMethod((String[]) r14.getObject("argsTypes", String[].class));
        JSONArray r16 = r14.getJSONArray("argsObjs");
        if (r16 == null) goto L50;
        Type[] r17 = r15.getGenericParameterTypes();
        Object[] r10 = new Object[r17.length];
    L18:
        if (r5 >= r17.length) goto L51;
        r10[r5] = r16.getObject(r5, r17[r5]);
        r5 = r5 + 1;
        goto L18
    L51:
        return r10;
    L50:
        return null;
    L20:
        Type[] r18 = r7.getGenericParameterTypes();
        r1.skipWhitespace();
        if (r1.getCurrent() != ',') goto L24;
        r1.next();
    L24:
        if (r1.matchField2(fieldName_argsObjs) == false) goto L26;
        r1.nextToken();
        ParseContext r19 = r0.setContext(r3, null, "argsObjs");
        Object[] r110 = r0.parseArray(r18);
        r19.object = r110;
        r0.accept(13);
        r0.handleResovleTask(null);
        r2 = r110;
    L26:
        r0.close();
        return r2;
    L7:
        if (r1.matchStat != (-2)) goto L11;
        if ("com.tradplus.ads.common.serialization.JSONObject".equals(r1.scanFieldString(fieldName_type)) == false) goto L11;
        r9 = r1.scanFieldStringArray(r6, -1, r8);
        goto L11
    L28:
        if (r4 != 14) goto L49;
        String[] r11 = r1.scanFieldStringArray(null, -1, typeSymbolTable);
        r1.skipWhitespace();
        char r20 = r1.getCurrent();
        if (r20 != ']') goto L40;
        Type[] r111 = r13.findMethod(null).getGenericParameterTypes();
        Object[] r112 = new Object[r11.length];
    L33:
        if (r5 >= r11.length) goto L39;
        Type r21 = r111[r5];
        String r22 = r11[r5];
        if (r21 == String.class) goto L37;
        r112[r5] = TypeUtils.cast(r22, r21, r0.getConfig());
    L38:
        r5 = r5 + 1;
        goto L33
    L37:
        r112[r5] = r22;
        goto L38
    L39:
        return r112;
    L40:
        if (r20 != ',') goto L42;
        r1.next();
        r1.skipWhitespace();
    L42:
        r1.nextToken(14);
        Object[] r23 = r0.parseArray(r13.findMethod(r11).getGenericParameterTypes());
        r1.close();
        return r23;
    L49:
        return null;
    }
}
