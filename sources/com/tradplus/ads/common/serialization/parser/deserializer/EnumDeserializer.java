package com.tradplus.ads.common.serialization.parser.deserializer;

import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.annotation.JSONField;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class EnumDeserializer implements ObjectDeserializer {
    protected final Class<?> enumClass;
    protected long[] enumNameHashCodes;
    protected final Enum[] enums;
    protected final Enum[] ordinalEnums;

    public EnumDeserializer(Class<?> r22) {
        this.enumClass = r22;
        this.ordinalEnums = (Enum[]) r22.getEnumConstants();
        HashMap r2 = new HashMap();
        int r4 = 0;
    L3:
        Enum[] r5 = this.ordinalEnums;
        if (r4 >= r5.length) goto L41;
        Enum r6 = r5[r4];
        String r7 = r6.name();
        JSONField r8 = null;
        JSONField r9 = (JSONField) TypeUtils.getAnnotation(r22.getField(r7), JSONField.class);     // Catch: Exception -> L50
        if (r9 != null) goto L53;
    L15:
        int r10 = 0;
        long r11 = -3750763034362895579L;
        long r13 = -3750763034362895579L;
    L17:
        if (r10 >= r7.length()) goto L24;
        int r15 = r7.charAt(r10);
        long r12 = ((long) r15) ^ r11;
        if (r15 < 65) goto L23;
        if (r15 > 90) goto L23;
        r15 = r15 + 32;
    L23:
        r13 = (((long) r15) ^ r13) * 1099511628211L;
        r10 = r10 + 1;
        r11 = r12 * 1099511628211L;
        goto L17
    L24:
        r2.put(Long.valueOf(r11), r6);
        if (r11 == r13) goto L27;
        r2.put(Long.valueOf(r13), r6);
    L27:
        if (r9 == null) goto L40;
        String[] r14 = r9.alternateNames();
        int r16 = r14.length;
        int r17 = 0;
    L29:
        if (r17 >= r16) goto L40;
        String r18 = r14[r17];
        int r19 = 0;
        long r110 = -3750763034362895579L;
    L32:
        if (r19 >= r18.length()) goto L34;
        r110 = (r110 ^ ((long) r18.charAt(r19))) * 1099511628211L;
        r19 = r19 + 1;
        r4 = r4;
        goto L32
    L34:
        int r20 = r4;
        if (r110 == r11) goto L39;
        if (r110 == r13) goto L39;
        r2.put(Long.valueOf(r110), r6);
    L39:
        r17 = r17 + 1;
        r4 = r20;
    L40:
        r4 = r4 + 1;
        goto L3
    L53:
        String r21 = r9.name();     // Catch: Exception -> L13
        if (r21 == null) goto L15;
        if (r21.length() <= 0) goto L15;
        r7 = r21;
    L13:
        r8 = r9;
    L14:
        r9 = r8;
        goto L15
    L41:
        this.enumNameHashCodes = new long[r2.size()];
        Iterator r1 = r2.keySet().iterator();
        int r3 = 0;
    L43:
        if (r1.hasNext() == false) goto L45;
        Long r23 = (Long) r1.next();
        this.enumNameHashCodes[r3] = r23.longValue();
        r3 = r3 + 1;
        goto L43
    L45:
        Arrays.sort(this.enumNameHashCodes);
        this.enums = new Enum[this.enumNameHashCodes.length];
        int r24 = 0;
    L46:
        long[] r25 = this.enumNameHashCodes;
        if (r24 >= r25.length) goto L49;
        Enum r26 = (Enum) r2.get(Long.valueOf(r25[r24]));
        this.enums[r24] = r26;
        r24 = r24 + 1;
        goto L46
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r8, Type r9, Object r10) {
        JSONLexer r11 = r8.lexer;     // Catch: Exception -> L45 JSONException -> L48
        int r12 = r11.token();     // Catch: Exception -> L45 JSONException -> L48
        if (r12 != 2) goto L14;
        int r13 = r11.intValue();     // Catch: Exception -> L45 JSONException -> L48
        r11.nextToken(16);     // Catch: Exception -> L45 JSONException -> L48
        if (r13 < 0) goto L12;
        Object[] r14 = this.ordinalEnums;     // Catch: Exception -> L45 JSONException -> L48
        if (r13 >= r14.length) goto L12;
        return (T) r14[r13];
    L12:
        throw new JSONException("parse enum " + this.enumClass.getName() + " error, value : " + r13);     // Catch: Exception -> L45 JSONException -> L48
    L14:
        if (r12 != 4) goto L40;
        String r15 = r11.stringVal();     // Catch: Exception -> L45 JSONException -> L48
        r11.nextToken(16);     // Catch: Exception -> L45 JSONException -> L48
        if (r15.length() != 0) goto L18;
        return null;
    L18:
        int r16 = 0;
        long r0 = -3750763034362895579L;
        long r2 = -3750763034362895579L;
    L20:
        if (r16 >= r15.length()) goto L27;
        int r4 = r15.charAt(r16);     // Catch: Exception -> L45 JSONException -> L48
        long r1 = r0 ^ ((long) r4);     // Catch: Exception -> L45 JSONException -> L48
        if (r4 < 65) goto L26;
        if (r4 > 90) goto L26;
        r4 = r4 + 32;     // Catch: Exception -> L45 JSONException -> L48
    L26:
        r0 = r1 * 1099511628211L;     // Catch: Exception -> L45 JSONException -> L48
        r2 = (r2 ^ ((long) r4)) * 1099511628211L;     // Catch: Exception -> L45 JSONException -> L48
        r16 = r16 + 1;     // Catch: Exception -> L45 JSONException -> L48
        goto L20
    L27:
        T r17 = (T) getEnumByHashCode(r0);
        if (r17 == null) goto L30;
    L32:
        if (r17 == null) goto L34;
    L38:
        return r17;
    L34:
        if (r11.isEnabled(Feature.ErrorOnEnumNotMatch) == false) goto L38;
        throw new JSONException("not match enum value, " + this.enumClass.getName() + " : " + r15);     // Catch: Exception -> L45 JSONException -> L48
    L30:
        if (r2 == r0) goto L32;
        r17 = (T) getEnumByHashCode(r2);
        goto L32
    L40:
        if (r12 != 8) goto L44;
        r11.nextToken(16);     // Catch: Exception -> L45 JSONException -> L48
        return null;
    L44:
        throw new JSONException("parse enum " + this.enumClass.getName() + " error, value : " + r8.parse());     // Catch: Exception -> L45 JSONException -> L48
    L48:
        e = move-exception;
        throw e;
    L45:
        e = move-exception;
        throw new JSONException(e.getMessage(), e);
    }

    public Enum getEnumByHashCode(long r3) {
        if (this.enums != null) goto L5;
        return null;
    L5:
        int r4 = Arrays.binarySearch(this.enumNameHashCodes, r3);
        if (r4 >= 0) goto L9;
        return null;
    L9:
        return this.enums[r4];
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 2;
    }

    public Enum<?> valueOf(int r2) {
        return this.ordinalEnums[r2];
    }
}
