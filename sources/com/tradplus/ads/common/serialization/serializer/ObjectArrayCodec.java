package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSONArray;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes4.dex */
public class ObjectArrayCodec implements ObjectSerializer, ObjectDeserializer {
    public static final ObjectArrayCodec instance = null;

    static {
        instance = new ObjectArrayCodec();
    }

    public ObjectArrayCodec() {
    }

    private <T> T toObjectArray(DefaultJSONParser r12, Class<?> r13, JSONArray r14) {
        if (r14 != null) goto L5;
        return null;
    L5:
        int r1 = r14.size();
        T r2 = (T) Array.newInstance(r13, r1);
        int r4 = 0;
    L6:
        if (r4 >= r1) goto L32;
        Object r5 = r14.get(r4);
        if (r5 != r14) goto L11;
        Array.set(r2, r4, r2);
    L31:
        r4 = r4 + 1;
        goto L6
    L11:
        if (r13.isArray() == false) goto L18;
        if (r13.isInstance(r5) == true) goto L16;
        r5 = toObjectArray(r12, r13, (JSONArray) r5);
    L16:
        Array.set(r2, r4, r5);
        goto L31
    L18:
        if ((r5 instanceof JSONArray) == false) goto L27;
        JSONArray r6 = (JSONArray) r5;
        int r7 = r6.size();
        int r8 = 0;
        boolean r9 = false;
    L20:
        if (r8 >= r7) goto L25;
        if (r6.get(r8) != r14) goto L24;
        r6.set(r4, r2);
        r9 = true;
    L24:
        r8 = r8 + 1;
        goto L20
    L25:
        if (r9 == false) goto L27;
        Object r10 = r6.toArray();
    L28:
        if (r10 != null) goto L30;
        r10 = TypeUtils.cast(r5, r13, r12.getConfig());
    L30:
        Array.set(r2, r4, r10);
    L27:
        r10 = null;
        goto L28
    L32:
        r14.setRelatedArray(r2);
        r14.setComponentType(r13);
        return r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, byte[]] */
    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r8, Type r9, Object r10) {
        JSONLexer r0 = r8.lexer;
        int r1 = r0.token();
        Type r3 = null;
        if (r1 != 8) goto L7;
        r0.nextToken(16);
        return null;
    L7:
        if (r1 != 4) goto L9;
    L35:
        ?? r11 = (T) r0.bytesValue();
        r0.nextToken(16);
        if (r11.length == 0) goto L38;
    L40:
        return r11;
    L38:
        if (r9 == byte[].class) goto L40;
        return null;
    L9:
        if (r1 == 26) goto L35;
        if ((r9 instanceof GenericArrayType) == false) goto L32;
        Type r12 = ((GenericArrayType) r9).getGenericComponentType();
        if ((r12 instanceof TypeVariable) == false) goto L31;
        TypeVariable r2 = (TypeVariable) r12;
        Type r4 = r8.getContext().type;
        int r5 = 0;
        if ((r4 instanceof ParameterizedType) == false) goto L30;
        ParameterizedType r6 = (ParameterizedType) r4;
        Type r7 = r6.getRawType();
        if ((r7 instanceof Class) == false) goto L27;
        TypeVariable<Class<T>>[] r13 = ((Class) r7).getTypeParameters();
    L21:
        if (r5 >= r13.length) goto L27;
        if (r13[r5].getName().equals(r2.getName()) == false) goto L25;
        r3 = r6.getActualTypeArguments()[r5];
    L25:
        r5 = r5 + 1;
    L27:
        if ((r3 instanceof Class) == false) goto L29;
        Class r14 = (Class) r3;
    L33:
        JSONArray r15 = new JSONArray();
        r8.parseArray(r12, r15, r10);
        return (T) toObjectArray(r8, r14, r15);
    L29:
        r14 = Object.class;
        goto L33
    L30:
        r14 = TypeUtils.getClass(r2.getBounds()[0]);
        goto L33
    L31:
        r14 = TypeUtils.getClass(r12);
        goto L33
    L32:
        r12 = ((Class) r9).getComponentType();
        r14 = r12;
        goto L33
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 14;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public final void write(JSONSerializer r18, Object r19, Object r20, Type r21, int r22) {
        SerializeWriter r8 = r18.out;
        Object[] r9 = (Object[]) r19;
        if (r19 != null) goto L6;
        r8.writeNull(SerializerFeature.WriteNullListAsEmpty);
        return;
    L6:
        int r1 = r9.length;
        int r10 = r1 - 1;
        if (r10 != (-1)) goto L10;
        r8.append("[]");
        return;
    L10:
        SerialContext r11 = r18.context;
        int r2 = 0;
        r18.setContext(r11, r19, r20, 0);
        r8.append('[');     // Catch: Throwable -> L45
        if (r8.isEnabled(SerializerFeature.PrettyFormat) == false) goto L21;
        r18.incrementIndent();     // Catch: Throwable -> L45
        r18.println();     // Catch: Throwable -> L45
    L14:
        if (r2 >= r1) goto L18;
        if (r2 == 0) goto L17;
        r8.write(44);     // Catch: Throwable -> L45
        r18.println();     // Catch: Throwable -> L45
    L17:
        r18.write(r9[r2]);     // Catch: Throwable -> L45
        r2 = r2 + 1;     // Catch: Throwable -> L45
        goto L14
    L18:
        r18.decrementIdent();     // Catch: Throwable -> L45
        r18.println();     // Catch: Throwable -> L45
        r8.write(93);     // Catch: Throwable -> L45
        r18.context = r11;
        return;
    L21:
        Class<?> r0 = null;
        ObjectSerializer r14 = null;
        int r15 = 0;
    L22:
        if (r15 >= r10) goto L35;
        Object r3 = r9[r15];     // Catch: Throwable -> L45
        if (r3 != null) goto L27;
        r8.append("null,");     // Catch: Throwable -> L45
    L34:
        r15 = r15 + 1;     // Catch: Throwable -> L45
        goto L22
    L27:
        if (r18.containsReference(r3) == false) goto L29;
        r18.writeReference(r3);     // Catch: Throwable -> L45
    L33:
        r8.append(',');     // Catch: Throwable -> L45
        goto L34
    L29:
        Class<?> r6 = r3.getClass();     // Catch: Throwable -> L45
        if (r6 != r0) goto L32;
        r14.write(r18, r3, Integer.valueOf(r15), null, 0);     // Catch: Throwable -> L45
        goto L33
    L32:
        r14 = r18.getObjectWriter(r6);     // Catch: Throwable -> L45
        r14.write(r18, r3, Integer.valueOf(r15), null, 0);     // Catch: Throwable -> L45
        r0 = r6;
        goto L33
    L35:
        Object r4 = r9[r10];     // Catch: Throwable -> L45
        if (r4 != null) goto L39;
        r8.append("null]");     // Catch: Throwable -> L45
    L43:
        r18.context = r11;
        return;
    L39:
        if (r18.containsReference(r4) == false) goto L41;
        r18.writeReference(r4);     // Catch: Throwable -> L45
    L42:
        r8.append(']');     // Catch: Throwable -> L45
        goto L43
    L41:
        r18.writeWithFieldName(r4, Integer.valueOf(r10));     // Catch: Throwable -> L45
    L45:
        th = move-exception;
        r18.context = r11;
        throw th;
    }
}
