package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONObject;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public class MapSerializer extends SerializeFilterable implements ObjectSerializer {
    private static final int NON_STRINGKEY_AS_STRING = 0;
    public static MapSerializer instance;

    static {
        instance = new MapSerializer();
        NON_STRINGKEY_AS_STRING = SerializerFeature.of(new SerializerFeature[]{SerializerFeature.BrowserCompatible, SerializerFeature.WriteNonStringKeyAsString, SerializerFeature.BrowserSecure});
    }

    public MapSerializer() {
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r8, Object r9, Object r10, Type r11, int r12) {
        write(r8, r9, r10, r11, r12, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void write(JSONSerializer r24, Object r25, Object r26, Type r27, int r28, boolean r29) {
        r25 = r25;
        SerializeWriter r12 = r24.out;
        if (r25 != null) goto L6;
        r12.writeNull();
        return;
    L6:
        Map<String, Object> r1 = (Map) r25;
        int r2 = SerializerFeature.MapSortField.mask;
        if ((r12.features & r2) != 0) goto L13;
        if ((r2 & r28) != 0) goto L13;
    L11:
        Map<String, Object> r13 = r1;
    L23:
        if (r24.containsReference(r25) == false) goto L26;
        r24.writeReference(r25);
        return;
    L26:
        SerialContext r14 = r24.context;
        r24.setContext(r14, r25, r26, 0);
        if (r29 == false) goto L224;
    L30:
        r24.incrementIndent();     // Catch: Throwable -> L219
        if (r12.isEnabled(SerializerFeature.WriteClassName) == false) goto L44;
        String r3 = r24.config.typeKey;     // Catch: Throwable -> L219
        Class<?> r4 = r13.getClass();     // Catch: Throwable -> L219
        if (r4 == JSONObject.class) goto L39;
        if (r4 == HashMap.class) goto L39;
        if (r4 == LinkedHashMap.class) goto L39;
    L41:
        boolean r5 = false;
    L42:
        if (r5 == true) goto L44;
        r12.writeFieldName(r3);     // Catch: Throwable -> L219
        r12.writeString(r25.getClass().getName());     // Catch: Throwable -> L219
        boolean r6 = false;
    L45:
        Iterator<Map.Entry<String, Object>> r16 = r13.entrySet().iterator();     // Catch: Throwable -> L219
        boolean r18 = r6;
        Class<?> r7 = null;
        ObjectSerializer r19 = null;
    L46:
        if (r16.hasNext() == false) goto L211;
        Map.Entry<String, Object> r8 = r16.next();     // Catch: Throwable -> L219
        Object r9 = r8.getValue();     // Catch: Throwable -> L219
        String r10 = r8.getKey();     // Catch: Throwable -> L219
        List<PropertyPreFilter> r11 = r24.propertyPreFilters;     // Catch: Throwable -> L219
        if (r11 != null) goto L51;
    L66:
        List<PropertyPreFilter> r15 = this.propertyPreFilters;     // Catch: Throwable -> L219
        if (r15 != null) goto L69;
    L84:
        List<PropertyFilter> r17 = r24.propertyFilters;     // Catch: Throwable -> L219
        if (r17 != null) goto L87;
    L102:
        List<PropertyFilter> r20 = this.propertyFilters;     // Catch: Throwable -> L219
        if (r20 != null) goto L105;
    L120:
        List<NameFilter> r21 = r24.nameFilters;     // Catch: Throwable -> L219
        if (r21 != null) goto L123;
    L135:
        List<NameFilter> r22 = this.nameFilters;     // Catch: Throwable -> L219
        if (r22 != null) goto L138;
    L150:
        String r23 = r10;
        if (r23 != null) goto L153;
    L165:
        String r110 = r23;
        boolean r0 = true;
        Object r30 = processValue(r24, null, r25, r110, r9, r28);     // Catch: Throwable -> L219
    L166:
        Object r31 = r30;
        ?? r32 = r0;
    L167:
        if (r31 != null) goto L172;
        if (SerializerFeature.isEnabled(r12.features, r28, SerializerFeature.WriteMapNullValue) == true) goto L172;
    L170:
        r25 = r25;
        r7 = r7;
    L172:
        if ((r110 instanceof String) == false) goto L180;
        String r33 = r110;     // Catch: Throwable -> L219
        if (r18 == true) goto L177;
        r12.write(44);     // Catch: Throwable -> L219
    L177:
        if (r12.isEnabled(SerializerFeature.PrettyFormat) == false) goto L179;
        r24.println();     // Catch: Throwable -> L219
    L179:
        r12.writeFieldName(r33, r32);     // Catch: Throwable -> L219
    L191:
        if (r31 != null) goto L194;
        r12.writeNull();     // Catch: Throwable -> L219
        r7 = r7;
    L193:
        r18 = false;
        goto L46
    L194:
        Class<?> r34 = r31.getClass();     // Catch: Throwable -> L219
        Class<?> r35 = r7;
        if (r34 == r35) goto L197;
        r19 = r24.getObjectWriter(r34);     // Catch: Throwable -> L219
        Class<?> r36 = r34;
    L198:
        ObjectSerializer r37 = r19;
        if (SerializerFeature.isEnabled(r28, SerializerFeature.WriteClassName) == true) goto L201;
    L209:
        r19 = r37;
        r19.write(r24, r31, r110, null, r28);     // Catch: Throwable -> L219
    L210:
        r7 = r36;
        goto L193
    L201:
        if ((r37 instanceof JavaBeanSerializer) == false) goto L209;
        if ((r27 instanceof ParameterizedType) == false) goto L207;
        Type[] r38 = ((ParameterizedType) r27).getActualTypeArguments();     // Catch: Throwable -> L219
        if (r38.length != 2) goto L207;
        Type r39 = r38[r32];     // Catch: Throwable -> L219
    L208:
        r19 = r37;
        ((JavaBeanSerializer) r37).writeNoneASM(r24, r31, r110, r39, r28);     // Catch: Throwable -> L219
    L207:
        r39 = null;
        goto L208
    L197:
        r36 = r35;
        goto L198
    L180:
        if (r18 == true) goto L183;
        r12.write(44);     // Catch: Throwable -> L219
    L183:
        if (r12.isEnabled(NON_STRINGKEY_AS_STRING) == true) goto L187;
        if (SerializerFeature.isEnabled(r28, SerializerFeature.WriteNonStringKeyAsString) == true) goto L187;
    L189:
        r24.write(r110);     // Catch: Throwable -> L219
    L190:
        r12.write(58);     // Catch: Throwable -> L219
    L187:
        if ((r110 instanceof Enum) == true) goto L189;
        r24.write(JSON.toJSONString(r110));     // Catch: Throwable -> L219
        goto L190
    L153:
        if ((r23 instanceof String) == true) goto L165;
        if ((r23 instanceof Map) == false) goto L158;
    L161:
        boolean r40 = true;
    L162:
        if (r40 == true) goto L164;
        r110 = r23;
        r0 = true;
        r30 = processValue(r24, null, r25, JSON.toJSONString(r23), r9, r28);     // Catch: Throwable -> L219
        goto L166
    L164:
        r110 = r23;
        r7 = r7;
        r32 = 1;
        r31 = r9;
        goto L167
    L158:
        if ((r23 instanceof Collection) == true) goto L161;
        r40 = false;
        goto L162
    L138:
        if (r22.size() <= 0) goto L150;
        if (r10 != null) goto L141;
    L148:
        String r41 = r10;     // Catch: Throwable -> L219
    L149:
        r10 = processKey(r24, r25, r41, r9);     // Catch: Throwable -> L219
        goto L150
    L141:
        if ((r10 instanceof String) == true) goto L148;
        if (r10.getClass().isPrimitive() == false) goto L146;
    L147:
        r41 = JSON.toJSONString(r10);     // Catch: Throwable -> L219
        goto L149
    L146:
        if ((r10 instanceof Number) == false) goto L150;
    L123:
        if (r21.size() <= 0) goto L135;
        if (r10 != null) goto L126;
    L133:
        String r42 = r10;     // Catch: Throwable -> L219
    L134:
        r10 = processKey(r24, r25, r42, r9);     // Catch: Throwable -> L219
        goto L135
    L126:
        if ((r10 instanceof String) == true) goto L133;
        if (r10.getClass().isPrimitive() == false) goto L131;
    L132:
        r42 = JSON.toJSONString(r10);     // Catch: Throwable -> L219
        goto L134
    L131:
        if ((r10 instanceof Number) == false) goto L135;
    L105:
        if (r20.size() <= 0) goto L120;
        if (r10 == null) goto L118;
        if ((r10 instanceof String) == true) goto L118;
        if (r10.getClass().isPrimitive() == true) goto L115;
        if ((r10 instanceof Number) == false) goto L120;
    L115:
        if (apply(r24, r25, JSON.toJSONString(r10), r9) == true) goto L120;
    L65:
        r7 = r7;
    L118:
        if (apply(r24, r25, r10, r9) == true) goto L120;
    L87:
        if (r17.size() <= 0) goto L102;
        if (r10 == null) goto L100;
        if ((r10 instanceof String) == true) goto L100;
        if (r10.getClass().isPrimitive() == true) goto L97;
        if ((r10 instanceof Number) == false) goto L102;
    L97:
        if (apply(r24, r25, JSON.toJSONString(r10), r9) == true) goto L102;
    L100:
        if (apply(r24, r25, r10, r9) == true) goto L102;
    L69:
        if (r15.size() <= 0) goto L84;
        if (r10 == null) goto L82;
        if ((r10 instanceof String) == true) goto L82;
        if (r10.getClass().isPrimitive() == true) goto L79;
        if ((r10 instanceof Number) == false) goto L84;
    L79:
        if (applyName(r24, r25, JSON.toJSONString(r10)) == true) goto L84;
    L82:
        if (applyName(r24, r25, r10) == true) goto L84;
    L51:
        if (r11.size() <= 0) goto L66;
        if (r10 == null) goto L64;
        if ((r10 instanceof String) == true) goto L64;
        if (r10.getClass().isPrimitive() == true) goto L61;
        if ((r10 instanceof Number) == false) goto L66;
    L61:
        if (applyName(r24, r25, JSON.toJSONString(r10)) == true) goto L66;
    L64:
        if (applyName(r24, r25, r10) == true) goto L66;
    L211:
        r24.context = r14;
        r24.decrementIdent();
        if (r12.isEnabled(SerializerFeature.PrettyFormat) == true) goto L214;
    L216:
        if (r29 == true) goto L241;
        r12.write(125);
        return;
    L241:
        return;
    L214:
        if (r13.size() <= 0) goto L216;
        r24.println();
    L219:
        th = move-exception;
        r24.context = r14;
        throw th;
    L39:
        if (r13.containsKey(r3) == false) goto L41;
        r5 = true;
    L44:
        r6 = true;
        goto L45
    L224:
        r12.write(123);     // Catch: Throwable -> L219
    L13:
        if ((r1 instanceof JSONObject) == false) goto L16;
        r1 = ((JSONObject) r1).getInnerMap();
    L16:
        if ((r1 instanceof SortedMap) == true) goto L11;
        if ((r1 instanceof LinkedHashMap) == true) goto L11;
        r13 = new TreeMap(r1);     // Catch: Exception -> L21
        goto L23
    }
}
