package com.tradplus.ads.common.serialization.parser.deserializer;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.JSONToken;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public class StackTraceElementDeserializer implements ObjectDeserializer {
    public static final StackTraceElementDeserializer instance = null;

    static {
        instance = new StackTraceElementDeserializer();
    }

    public StackTraceElementDeserializer() {
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r17, Type r18, Object r19) {
        JSONLexer r1 = r17.lexer;
        if (r1.token() != 8) goto L7;
        r1.nextToken();
        return null;
    L7:
        if (r1.token() != 12) goto L9;
    L13:
        String r5 = null;
        String r7 = null;
        String r8 = null;
        int r9 = 0;
    L14:
        String r10 = r1.scanSymbol(r17.getSymbolTable());
        if (r10 != null) goto L24;
        if (r1.token() == 13) goto L121;
        if (r1.token() != 16) goto L24;
        if (r1.isEnabled(Feature.AllowArbitraryCommas) == false) goto L24;
    L121:
        r1.nextToken(16);
        return (T) new StackTraceElement(r5, r7, r8, r9);
    L24:
        r1.nextTokenWithColon(4);
        if ("className".equals(r10) == false) goto L35;
        if (r1.token() != 8) goto L30;
        r5 = null;
    L120:
        if (r1.token() != 13) goto L14;
    L30:
        if (r1.token() != 4) goto L33;
        r5 = r1.stringVal();
        goto L120
    L33:
        throw new JSONException("syntax error");
    L35:
        if ("methodName".equals(r10) == false) goto L45;
        if (r1.token() != 8) goto L40;
        r7 = null;
        goto L120
    L40:
        if (r1.token() != 4) goto L43;
        r7 = r1.stringVal();
        goto L120
    L43:
        throw new JSONException("syntax error");
    L45:
        if ("fileName".equals(r10) == false) goto L55;
        if (r1.token() != 8) goto L50;
        r8 = null;
        goto L120
    L50:
        if (r1.token() != 4) goto L53;
        r8 = r1.stringVal();
        goto L120
    L53:
        throw new JSONException("syntax error");
    L55:
        if ("lineNumber".equals(r10) == false) goto L65;
        if (r1.token() != 8) goto L60;
        r9 = 0;
        goto L120
    L60:
        if (r1.token() != 2) goto L63;
        r9 = r1.intValue();
        goto L120
    L63:
        throw new JSONException("syntax error");
    L65:
        if ("nativeMethod".equals(r10) == false) goto L78;
        if (r1.token() != 8) goto L70;
    L74:
        r1.nextToken(16);
        goto L120
    L70:
        if (r1.token() == 6) goto L74;
        if (r1.token() == 7) goto L74;
        throw new JSONException("syntax error");
    L78:
        if (r10 != JSON.DEFAULT_TYPE_KEY) goto L92;
        if (r1.token() != 4) goto L87;
        String r11 = r1.stringVal();
        if (r11.equals("java.lang.StackTraceElement") == true) goto L120;
        throw new JSONException("syntax error : " + r11);
    L87:
        if (r1.token() == 8) goto L120;
        throw new JSONException("syntax error");
    L92:
        if ("moduleName".equals(r10) == false) goto L102;
        if (r1.token() == 8) goto L120;
        if (r1.token() != 4) goto L100;
    L118:
        r1.stringVal();
        goto L120
    L100:
        throw new JSONException("syntax error");
    L102:
        if ("moduleVersion".equals(r10) == false) goto L112;
        if (r1.token() == 8) goto L120;
        if (r1.token() == 4) goto L118;
        throw new JSONException("syntax error");
    L112:
        if ("classLoaderName".equals(r10) == false) goto L126;
        if (r1.token() == 8) goto L120;
        if (r1.token() == 4) goto L118;
        throw new JSONException("syntax error");
    L126:
        throw new JSONException("syntax error : " + r10);
    L9:
        if (r1.token() == 16) goto L13;
        throw new JSONException("syntax error: " + JSONToken.name(r1.token()));
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 12;
    }
}
