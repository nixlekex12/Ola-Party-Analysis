package com.tradplus.ads.common.serialization.parser.deserializer;

import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.JSONPObject;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.JSONLexerBase;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public class JSONPDeserializer implements ObjectDeserializer {
    public static final JSONPDeserializer instance = null;

    static {
        instance = new JSONPDeserializer();
    }

    public JSONPDeserializer() {
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.tradplus.ads.common.serialization.JSONPObject] */
    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r4, Type r5, Object r6) {
        JSONLexerBase r7 = (JSONLexerBase) r4.getLexer();
        String r8 = r7.scanSymbolUnQuoted(r4.getSymbolTable());
        r7.nextToken();
        int r0 = r7.token();
        if (r0 != 25) goto L5;
        String r9 = r8 + ".";
        r8 = r9 + r7.scanSymbolUnQuoted(r4.getSymbolTable());
        r7.nextToken();
        r0 = r7.token();
    L5:
        ?? r1 = (T) new JSONPObject(r8);
        if (r0 != 10) goto L19;
    L7:
        r7.nextToken();
        r1.addParameter(r4.parse());
        int r10 = r7.token();
        if (r10 == 16) goto L7;
        if (r10 != 11) goto L17;
        r7.nextToken();
        if (r7.token() != 24) goto L15;
        r7.nextToken();
    L15:
        return r1;
    L17:
        throw new JSONException("illegal jsonp : " + r7.info());
    L19:
        throw new JSONException("illegal jsonp : " + r7.info());
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 0;
    }
}
