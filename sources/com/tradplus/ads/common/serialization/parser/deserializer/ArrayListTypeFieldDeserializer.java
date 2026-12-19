package com.tradplus.ads.common.serialization.parser.deserializer;

import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.ParseContext;
import com.tradplus.ads.common.serialization.parser.ParserConfig;
import com.tradplus.ads.common.serialization.util.FieldInfo;
import com.tradplus.ads.common.serialization.util.ParameterizedTypeImpl;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ArrayListTypeFieldDeserializer extends FieldDeserializer {
    private ObjectDeserializer deserializer;
    private int itemFastMatchToken;
    private final Type itemType;

    public ArrayListTypeFieldDeserializer(ParserConfig r3, Class<?> r4, FieldInfo r5) {
        super(r4, r5);
        Type r6 = r5.fieldType;
        if ((r6 instanceof ParameterizedType) == false) goto L9;
        Type r7 = ((ParameterizedType) r6).getActualTypeArguments()[0];
        if ((r7 instanceof WildcardType) == false) goto L10;
        Type[] r8 = ((WildcardType) r7).getUpperBounds();
        if (r8.length != 1) goto L10;
        r7 = r8[0];
    L10:
        this.itemType = r7;
        return;
    L9:
        r7 = Object.class;
        goto L10
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.FieldDeserializer
    public int getFastMatchToken() {
        return 14;
    }

    public final void parseArray(DefaultJSONParser r13, Type r14, Collection r15) {
        Type r0 = this.itemType;
        ObjectDeserializer r1 = this.deserializer;
        int r4 = 0;
        if ((r14 instanceof ParameterizedType) == false) goto L41;
        Class r5 = null;
        if ((r0 instanceof TypeVariable) == false) goto L22;
        TypeVariable r2 = (TypeVariable) r0;
        ParameterizedType r16 = (ParameterizedType) r14;
        if ((r16.getRawType() instanceof Class) == false) goto L9;
        r5 = (Class) r16.getRawType();
    L9:
        if (r5 == null) goto L16;
        int r3 = r5.getTypeParameters().length;
        int r7 = 0;
    L11:
        if (r7 >= r3) goto L16;
        if (r5.getTypeParameters()[r7].getName().equals(r2.getName()) == true) goto L17;
        r7 = r7 + 1;
    L17:
        if (r7 == (-1)) goto L52;
        r0 = r16.getActualTypeArguments()[r7];
        if (r0.equals(this.itemType) == true) goto L52;
        r1 = r13.getConfig().getDeserializer(r0);
    L52:
        JSONLexer r17 = r13.lexer;
        if (r17.token() != 14) goto L69;
        if (r1 != null) goto L56;
        r1 = r13.getConfig().getDeserializer(r0);
        this.deserializer = r1;
        this.itemFastMatchToken = r1.getFastMatchToken();
    L56:
        ObjectDeserializer r6 = r1;
        r17.nextToken(this.itemFastMatchToken);
    L58:
        if (r17.isEnabled(Feature.AllowArbitraryCommas) == false) goto L63;
    L60:
        if (r17.token() != 16) goto L63;
        r17.nextToken();
    L63:
        if (r17.token() == 15) goto L64;
        r15.add(r6.deserialze(r13, r0, Integer.valueOf(r4)));
        r13.checkListResolve(r15);
        if (r17.token() != 16) goto L68;
        r17.nextToken(this.itemFastMatchToken);
    L68:
        r4 = r4 + 1;
        goto L58
    L64:
        r17.nextToken(16);
        return;
    L69:
        if (r1 != null) goto L71;
        r1 = r13.getConfig().getDeserializer(r0);
        this.deserializer = r1;
    L71:
        r15.add(r1.deserialze(r13, r0, 0));
        r13.checkListResolve(r15);
        return;
    L16:
        r7 = -1;
        goto L17
    L22:
        if ((r0 instanceof ParameterizedType) == false) goto L52;
        ParameterizedType r8 = (ParameterizedType) r0;
        Type[] r9 = r8.getActualTypeArguments();
        if (r9.length != 1) goto L52;
        Type r10 = r9[0];
        if ((r10 instanceof TypeVariable) == false) goto L52;
        TypeVariable r11 = (TypeVariable) r10;
        ParameterizedType r18 = (ParameterizedType) r14;
        if ((r18.getRawType() instanceof Class) == false) goto L30;
        r5 = (Class) r18.getRawType();
    L30:
        if (r5 == null) goto L37;
        int r12 = r5.getTypeParameters().length;
        int r19 = 0;
    L32:
        if (r19 >= r12) goto L37;
        if (r5.getTypeParameters()[r19].getName().equals(r11.getName()) == true) goto L38;
        r19 = r19 + 1;
    L38:
        if (r19 == (-1)) goto L52;
        r9[0] = r18.getActualTypeArguments()[r19];
        r0 = new ParameterizedTypeImpl(r9, r8.getOwnerType(), r8.getRawType());
    L37:
        r19 = -1;
        goto L38
    L41:
        if ((r0 instanceof TypeVariable) == false) goto L52;
        if ((r14 instanceof Class) == false) goto L52;
        Class r110 = (Class) r14;
        TypeVariable r20 = (TypeVariable) r0;
        r110.getTypeParameters();
        int r21 = r110.getTypeParameters().length;
        int r22 = 0;
    L45:
        if (r22 >= r21) goto L52;
        TypeVariable r23 = r110.getTypeParameters()[r22];
        if (r23.getName().equals(r20.getName()) == true) goto L48;
        r22 = r22 + 1;
        goto L45
    L48:
        Type[] r111 = r23.getBounds();
        if (r111.length != 1) goto L52;
        r0 = r111[0];
        goto L52
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.FieldDeserializer
    public void parseField(DefaultJSONParser r4, Object r5, Type r6, Map<String, Object> r7) {
        JSONLexer r0 = r4.lexer;
        int r1 = r0.token();
        if (r1 == 8) goto L15;
        if (r1 == 4) goto L7;
    L9:
        ArrayList r2 = new ArrayList();
        ParseContext r3 = r4.getContext();
        r4.setContext(r3, r5, this.fieldInfo.name);
        parseArray(r4, r6, r2);
        r4.setContext(r3);
        if (r5 != null) goto L12;
        r7.put(this.fieldInfo.name, r2);
        return;
    L12:
        setValue(r5, r2);
        return;
    L7:
        if (r0.stringVal().length() != 0) goto L9;
    L15:
        if (r5 != null) goto L17;
        r7.put(this.fieldInfo.name, null);
        return;
    L17:
        setValue(r5, null);
    }
}
