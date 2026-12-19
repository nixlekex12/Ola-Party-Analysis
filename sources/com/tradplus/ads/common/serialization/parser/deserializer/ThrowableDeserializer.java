package com.tradplus.ads.common.serialization.parser.deserializer;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.ParserConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ThrowableDeserializer extends JavaBeanDeserializer {
    public ThrowableDeserializer(ParserConfig r1, Class<?> r2) {
        super(r1, r2, r2);
    }

    private Throwable createException(String r15, Throwable r16, Class<?> r17) {
        Constructor<?>[] r1 = r17.getConstructors();
        int r2 = r1.length;
        Constructor<?> r6 = null;
        Constructor<?> r7 = null;
        Constructor<?> r8 = null;
        int r5 = 0;
    L4:
        if (r5 >= r2) goto L21;
        Constructor<?> r11 = r1[r5];
        Class<?>[] r12 = r11.getParameterTypes();
        if (r12.length != 0) goto L9;
        r8 = r11;
    L20:
        r5 = r5 + 1;
        goto L4
    L9:
        if (r12.length != 1) goto L14;
        if (r12[0] != String.class) goto L14;
        r7 = r11;
    L14:
        if (r12.length != 2) goto L20;
        if (r12[0] != String.class) goto L20;
        if (r12[1] != Throwable.class) goto L20;
        r6 = r11;
        goto L20
    L21:
        if (r6 == null) goto L25;
        Object r0 = r6.newInstance(new Object[]{r15, r16});
    L24:
        return (Throwable) r0;
    L25:
        if (r7 == null) goto L27;
        r0 = r7.newInstance(new Object[]{r15});
        goto L24
    L27:
        if (r8 == null) goto L29;
        r0 = r8.newInstance(new Object[0]);
        goto L24
    L29:
        return null;
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.JavaBeanDeserializer, com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r13, Type r14, Object r15) {
        JSONLexer r16 = r13.lexer;
        JavaBeanDeserializer r2 = null;
        if (r16.token() != 8) goto L7;
        r16.nextToken();
        return null;
    L7:
        if (r13.getResolveStatus() != 2) goto L10;
        r13.setResolveStatus(0);
    L11:
        if (r14 != null) goto L13;
    L17:
        Class<?> r17 = null;
    L18:
        HashMap r0 = null;
        String r3 = null;
        Throwable r5 = null;
        StackTraceElement[] r6 = null;
    L19:
        String r7 = r16.scanSymbol(r13.getSymbolTable());
        if (r7 != null) goto L29;
        if (r16.token() == 13) goto L58;
        if (r16.token() != 16) goto L29;
        if (r16.isEnabled(Feature.AllowArbitraryCommas) == false) goto L29;
    L58:
        r16.nextToken(16);
        if (r17 != null) goto L62;
        Object r18 = (T) new Exception(r3, r5);
    L66:
        if (r6 == null) goto L68;
        ((Throwable) r18).setStackTrace(r6);
    L68:
        if (r0 == null) goto L83;
        if (r17 != null) goto L71;
    L76:
        if (r2 == null) goto L83;
        Iterator r19 = r0.entrySet().iterator();
    L79:
        if (r19.hasNext() == false) goto L83;
        Map.Entry r110 = (Map.Entry) r19.next();
        String r1 = (String) r110.getKey();
        Object r111 = r110.getValue();
        FieldDeserializer r4 = r2.getFieldDeserializer(r1);
        if (r4 == null) goto L79;
        r4.setValue(r18, r111);
        goto L79
    L71:
        if (r17 != this.clazz) goto L73;
        r2 = this;
        goto L76
    L73:
        ObjectDeserializer r112 = r13.getConfig().getDeserializer(r17);
        if ((r112 instanceof JavaBeanDeserializer) == false) goto L76;
        r2 = (JavaBeanDeserializer) r112;
    L83:
        return (T) r18;
    L62:
        if (Throwable.class.isAssignableFrom(r17) == false) goto L88;
        r18 = (T) createException(r3, r5, r17);
        if (r18 != null) goto L66;
        r18 = (T) new Exception(r3, r5);
    L84:
        e = move-exception;
        throw new JSONException("create instance error", e);
    L88:
        throw new JSONException("type not match, not Throwable. " + r17.getName());
    L29:
        r16.nextTokenWithColon(4);
        if (JSON.DEFAULT_TYPE_KEY.equals(r7) == false) goto L37;
        if (r16.token() != 4) goto L35;
        r17 = r13.getConfig().checkAutoType(r16.stringVal(), Throwable.class, r16.getFeatures());
        r16.nextToken(16);
    L57:
        if (r16.token() != 13) goto L19;
    L35:
        throw new JSONException("syntax error");
    L37:
        if (CrashHianalyticsData.MESSAGE.equals(r7) == false) goto L48;
        if (r16.token() != 8) goto L42;
        r3 = null;
    L44:
        r16.nextToken();
        goto L57
    L42:
        if (r16.token() != 4) goto L46;
        r3 = r16.stringVal();
        goto L44
    L46:
        throw new JSONException("syntax error");
    L48:
        if ("cause".equals(r7) == false) goto L51;
        r5 = (Throwable) deserialze(r13, null, "cause");
        goto L57
    L51:
        if ("stackTrace".equals(r7) == false) goto L53;
        r6 = (StackTraceElement[]) r13.parseObject(StackTraceElement[].class);
        goto L57
    L53:
        if (r0 != null) goto L55;
        r0 = new HashMap();
    L55:
        r0.put(r7, r13.parse());
        goto L57
    L13:
        if ((r14 instanceof Class) == false) goto L17;
        r17 = (Class) r14;
        if (Throwable.class.isAssignableFrom(r17) == false) goto L17;
    L10:
        if (r16.token() == 12) goto L11;
        throw new JSONException("syntax error");
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.JavaBeanDeserializer, com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 12;
    }
}
