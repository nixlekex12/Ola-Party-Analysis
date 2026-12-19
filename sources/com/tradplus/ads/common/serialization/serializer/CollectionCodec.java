package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSONArray;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes4.dex */
public class CollectionCodec implements ObjectSerializer, ObjectDeserializer {
    public static final CollectionCodec instance = null;

    static {
        instance = new CollectionCodec();
    }

    public CollectionCodec() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, com.tradplus.ads.common.serialization.JSONArray, java.util.Collection] */
    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r3, Type r4, Object r5) {
        if (r3.lexer.token() != 8) goto L7;
        r3.lexer.nextToken(16);
        return null;
    L7:
        if (r4 != JSONArray.class) goto L10;
        ?? r6 = (T) new JSONArray();
        r3.parseArray(r6);
        return r6;
    L10:
        ?? r0 = (T) TypeUtils.createCollection(r4);
        r3.parseArray(TypeUtils.getCollectionItemType(r4), r0, r5);
        return r0;
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 14;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r11, Object r12, Object r13, Type r14, int r15) {
        SerializeWriter r0 = r11.out;
        if (r12 != null) goto L6;
        r0.writeNull(SerializerFeature.WriteNullListAsEmpty);
        return;
    L6:
        Type r1 = null;
        SerializerFeature r2 = SerializerFeature.WriteClassName;
        if (r0.isEnabled(r2) == false) goto L9;
    L10:
        r1 = TypeUtils.getCollectionItemType(r14);
    L11:
        Collection r16 = (Collection) r12;
        SerialContext r9 = r11.context;
        int r3 = 0;
        r11.setContext(r9, r12, r13, 0);
        if (r0.isEnabled(r2) == false) goto L50;
        if (HashSet.class.isAssignableFrom(r16.getClass()) == false) goto L18;
        String r17 = "Set";
    L16:
        r0.append(r17);
        goto L50
    L18:
        if (TreeSet.class != r16.getClass()) goto L50;
        r17 = "TreeSet";
    L50:
        r0.append('[');     // Catch: Throwable -> L47
        Iterator r18 = r16.iterator();     // Catch: Throwable -> L47
    L23:
        if (r18.hasNext() == false) goto L44;
        Object r5 = r18.next();     // Catch: Throwable -> L47
        int r19 = r3 + 1;     // Catch: Throwable -> L47
        if (r3 == 0) goto L27;
        r0.append(',');     // Catch: Throwable -> L47
    L27:
        if (r5 != null) goto L29;
        r0.writeNull();     // Catch: Throwable -> L47
    L43:
        r3 = r19;
        goto L23
    L29:
        Class<?> r110 = r5.getClass();     // Catch: Throwable -> L47
        if (r110 != Integer.class) goto L33;
        r0.writeInt(((Integer) r5).intValue());     // Catch: Throwable -> L47
        goto L43
    L33:
        if (r110 != Long.class) goto L37;
        r0.writeLong(((Long) r5).longValue());     // Catch: Throwable -> L47
        if (r0.isEnabled(SerializerFeature.WriteClassName) == false) goto L43;
        r0.write(76);     // Catch: Throwable -> L47
        goto L43
    L37:
        ObjectSerializer r4 = r11.getObjectWriter(r110);     // Catch: Throwable -> L47
        if (SerializerFeature.isEnabled(r15, SerializerFeature.WriteClassName) == true) goto L40;
    L42:
        r4.write(r11, r5, Integer.valueOf(r19 - 1), r1, r15);     // Catch: Throwable -> L47
        goto L43
    L40:
        if ((r4 instanceof JavaBeanSerializer) == false) goto L42;
        ((JavaBeanSerializer) r4).writeNoneASM(r11, r5, Integer.valueOf(r19 - 1), r1, r15);     // Catch: Throwable -> L47
        goto L43
    L44:
        r0.append(']');     // Catch: Throwable -> L47
        r11.context = r9;
        return;
    L47:
        th = move-exception;
        r11.context = r9;
        throw th;
    L9:
        if (SerializerFeature.isEnabled(r15, r2) == false) goto L11;
        goto L10
    }
}
