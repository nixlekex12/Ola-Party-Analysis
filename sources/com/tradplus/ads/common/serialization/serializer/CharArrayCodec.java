package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class CharArrayCodec implements ObjectDeserializer {
    public CharArrayCodec() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T deserialze(DefaultJSONParser r5) {
        JSONLexer r0 = r5.lexer;
        if (r0.token() != 4) goto L8;
        String r6 = r0.stringVal();
        r0.nextToken(16);
    L6:
        return (T) r6.toCharArray();
    L8:
        if (r0.token() != 2) goto L10;
        Number r7 = r0.integerValue();
        r0.nextToken(16);
        r6 = r7.toString();
        goto L6
    L10:
        Object r8 = r5.parse();
        if ((r8 instanceof String) == false) goto L14;
        r6 = (String) r8;
        goto L6
    L14:
        if ((r8 instanceof Collection) == false) goto L31;
        Collection r9 = (Collection) r8;
        Iterator r1 = r9.iterator();
    L16:
        boolean r3 = true;
        if (r1.hasNext() == false) goto L23;
        Object r2 = r1.next();
        if ((r2 instanceof String) == false) goto L16;
        if (((String) r2).length() == 1) goto L16;
        r3 = false;
    L23:
        if (r3 == false) goto L30;
        char[] r4 = new char[r9.size()];
        Iterator r10 = r9.iterator();
        int r11 = 0;
    L26:
        if (r10.hasNext() == false) goto L28;
        r4[r11] = ((String) r10.next()).charAt(0);
        r11 = r11 + 1;
        goto L26
    L28:
        return r4;
    L30:
        throw new JSONException("can not cast to char[]");
    L31:
        if (r8 != null) goto L34;
        return null;
    L34:
        return (T) JSON.toJSONString(r8).toCharArray();
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r1, Type r2, Object r3) {
        return (T) deserialze(r1);
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 4;
    }
}
