package com.tradplus.ads.common.serialization;

import com.tradplus.ads.common.serialization.annotation.JSONField;
import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.serialization.parser.ParserConfig;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.io.NotActiveException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Timestamp;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class JSONObject extends JSON implements Map<String, Object>, Cloneable, Serializable, InvocationHandler {
    private static final long serialVersionUID = 1;
    private final Map<String, Object> map;

    static class SecureObjectInputStream extends ObjectInputStream {
        static Field[] fields;
        static volatile boolean fields_error;

        public SecureObjectInputStream(ObjectInputStream r4) {
            super(r4);
            int r0 = 0;
        L9:
            Field[] r1 = fields;     // Catch: IllegalAccessException -> L7
            if (r0 >= r1.length) goto L12;
            Field r2 = r1[r0];     // Catch: IllegalAccessException -> L7
            r2.set(this, r2.get(r4));     // Catch: IllegalAccessException -> L7
            r0 = r0 + 1;
            goto L9
        L12:
            return;
        L7:
            fields_error = true;
        }

        static void ensureFields() {
            if (fields == null) goto L5;
            return;
        L5:
            if (fields_error == false) goto L15;
            return;
        L15:
            Field[] r1 = ObjectInputStream.class.getDeclaredFields();     // Catch: Throwable -> L12
            String[] r3 = {"bin", "passHandle", "handles", "curContext"};     // Catch: Throwable -> L12
            Field[] r4 = new Field[4];     // Catch: Throwable -> L12
            int r5 = 0;
        L8:
            if (r5 >= 4) goto L10;
            Field r6 = TypeUtils.getField(ObjectInputStream.class, r3[r5], r1);     // Catch: Throwable -> L12
            r6.setAccessible(true);     // Catch: Throwable -> L12
            r4[r5] = r6;     // Catch: Throwable -> L12
            r5 = r5 + 1;     // Catch: Throwable -> L12
            goto L8
        L10:
            fields = r4;     // Catch: Throwable -> L12
            return;
        L12:
            th = move-exception;
            fields_error = true;
            th.printStackTrace();
        }

        @Override // java.io.ObjectInputStream
        protected void readStreamHeader() {
        }

        @Override // java.io.ObjectInputStream
        protected Class<?> resolveClass(ObjectStreamClass r6) {
            String r0 = r6.getName();
            if (r0.length() <= 2) goto L18;
            int r1 = r0.lastIndexOf(91);
            if (r1 == (-1)) goto L8;
            r0 = r0.substring(r1 + 1);
        L8:
            if (r0.length() <= 2) goto L15;
            if (r0.charAt(0) != 'L') goto L15;
            if (r0.charAt(r0.length() - 1) != ';') goto L15;
            r0 = r0.substring(1, r0.length() - 1);
        L15:
            if (TypeUtils.getClassFromMapping(r0) != null) goto L18;
            ParserConfig.global.checkAutoType(r0, null, Feature.SupportAutoType.mask);
        L18:
            return super.resolveClass(r6);
        }

        @Override // java.io.ObjectInputStream
        protected Class<?> resolveProxyClass(String[] r6) {
            int r0 = r6.length;
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L9;
            String r2 = r6[r1];
            if (TypeUtils.getClassFromMapping(r2) != null) goto L7;
            ParserConfig.global.checkAutoType(r2, null);
        L7:
            r1 = r1 + 1;
            goto L3
        L9:
            return super.resolveProxyClass(r6);
        }
    }

    public JSONObject() {
        this(16, false);
    }

    public JSONObject(int r2) {
        this(r2, false);
    }

    public JSONObject(int r1, boolean r2) {
        if (r2 == false) goto L5;
        Map<String, Object> r3 = new LinkedHashMap(r1);
    L6:
        this.map = r3;
        return;
    L5:
        r3 = new HashMap(r1);
        goto L6
    }

    public JSONObject(Map<String, Object> r2) {
        if (r2 == null) goto L7;
        this.map = r2;
        return;
    L7:
        throw new IllegalArgumentException("map is null.");
    }

    public JSONObject(boolean r2) {
        this(16, r2);
    }

    private void readObject(ObjectInputStream r4) {
        SecureObjectInputStream.ensureFields();
        if (SecureObjectInputStream.fields != null) goto L5;
    L9:
        r4.defaultReadObject();
        Iterator<Map.Entry<String, Object>> r5 = this.map.entrySet().iterator();
    L11:
        if (r5.hasNext() == false) goto L18;
        Map.Entry<String, Object> r0 = r5.next();
        String r1 = r0.getKey();
        if (r1 == null) goto L15;
        ParserConfig.global.checkAutoType(r1.getClass());
    L15:
        Object r2 = r0.getValue();
        if (r2 == null) goto L11;
        ParserConfig.global.checkAutoType(r2.getClass());
        goto L11
    L18:
        return;
    L5:
        if (SecureObjectInputStream.fields_error == true) goto L9;
        new SecureObjectInputStream(r4).defaultReadObject();     // Catch: NotActiveException -> L19
    }

    @Override // java.util.Map
    public void clear() {
        this.map.clear();
    }

    public Object clone() {
        if ((this.map instanceof LinkedHashMap) == false) goto L5;
        Map r1 = new LinkedHashMap(this.map);
    L7:
        return new JSONObject(r1);
    L5:
        r1 = new HashMap(this.map);
        goto L7
    }

    @Override // java.util.Map
    public boolean containsKey(Object r3) {
        boolean r0 = this.map.containsKey(r3);
        if (r0 == false) goto L5;
        return r0;
    L5:
        if ((r3 instanceof Number) == true) goto L13;
        if ((r3 instanceof Character) == true) goto L13;
        if ((r3 instanceof Boolean) == true) goto L13;
        if ((r3 instanceof UUID) == true) goto L13;
        return r0;
    L13:
        return this.map.containsKey(r3.toString());
    }

    @Override // java.util.Map
    public boolean containsValue(Object r2) {
        return this.map.containsValue(r2);
    }

    @Override // java.util.Map
    public Set<Map.Entry<String, Object>> entrySet() {
        return this.map.entrySet();
    }

    @Override // java.util.Map
    public boolean equals(Object r2) {
        return this.map.equals(r2);
    }

    public JSONObject fluentClear() {
        this.map.clear();
        return this;
    }

    public JSONObject fluentPut(String r2, Object r3) {
        this.map.put(r2, r3);
        return this;
    }

    public JSONObject fluentPutAll(Map<? extends String, ?> r2) {
        this.map.putAll(r2);
        return this;
    }

    public JSONObject fluentRemove(Object r2) {
        this.map.remove(r2);
        return this;
    }

    @Override // java.util.Map
    public Object get(Object r3) {
        Object r0 = this.map.get(r3);
        if (r0 == null) goto L5;
        return r0;
    L5:
        if ((r3 instanceof Number) == true) goto L13;
        if ((r3 instanceof Character) == true) goto L13;
        if ((r3 instanceof Boolean) == true) goto L13;
        if ((r3 instanceof UUID) == true) goto L13;
        return r0;
    L13:
        return this.map.get(r3.toString());
    }

    public BigDecimal getBigDecimal(String r1) {
        return TypeUtils.castToBigDecimal(get(r1));
    }

    public BigInteger getBigInteger(String r1) {
        return TypeUtils.castToBigInteger(get(r1));
    }

    public Boolean getBoolean(String r1) {
        Object r2 = get(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return TypeUtils.castToBoolean(r2);
    }

    public boolean getBooleanValue(String r1) {
        Boolean r2 = TypeUtils.castToBoolean(get(r1));
        if (r2 != null) goto L7;
        return false;
    L7:
        return r2.booleanValue();
    }

    public Byte getByte(String r1) {
        return TypeUtils.castToByte(get(r1));
    }

    public byte getByteValue(String r1) {
        Byte r2 = TypeUtils.castToByte(get(r1));
        if (r2 != null) goto L7;
        return 0;
    L7:
        return r2.byteValue();
    }

    public byte[] getBytes(String r1) {
        Object r2 = get(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return TypeUtils.castToBytes(r2);
    }

    public Date getDate(String r1) {
        return TypeUtils.castToDate(get(r1));
    }

    public Double getDouble(String r1) {
        return TypeUtils.castToDouble(get(r1));
    }

    public double getDoubleValue(String r3) {
        Double r4 = TypeUtils.castToDouble(get(r3));
        if (r4 != null) goto L7;
        return 0.0d;
    L7:
        return r4.doubleValue();
    }

    public Float getFloat(String r1) {
        return TypeUtils.castToFloat(get(r1));
    }

    public float getFloatValue(String r1) {
        Float r2 = TypeUtils.castToFloat(get(r1));
        if (r2 != null) goto L7;
        return 0.0f;
    L7:
        return r2.floatValue();
    }

    public Map<String, Object> getInnerMap() {
        return this.map;
    }

    public int getIntValue(String r1) {
        Integer r2 = TypeUtils.castToInt(get(r1));
        if (r2 != null) goto L7;
        return 0;
    L7:
        return r2.intValue();
    }

    public Integer getInteger(String r1) {
        return TypeUtils.castToInt(get(r1));
    }

    public JSONArray getJSONArray(String r2) {
        Object r3 = this.map.get(r2);
        if ((r3 instanceof JSONArray) == false) goto L7;
        return (JSONArray) r3;
    L7:
        if ((r3 instanceof List) == false) goto L11;
        return new JSONArray((List) r3);
    L11:
        if ((r3 instanceof String) == false) goto L15;
        Object r4 = JSON.parse((String) r3);
    L14:
        return (JSONArray) r4;
    L15:
        r4 = JSON.toJSON(r3);
        goto L14
    }

    public JSONObject getJSONObject(String r2) {
        Object r3 = this.map.get(r2);
        if ((r3 instanceof JSONObject) == false) goto L7;
        return (JSONObject) r3;
    L7:
        if ((r3 instanceof Map) == false) goto L11;
        return new JSONObject((Map) r3);
    L11:
        if ((r3 instanceof String) == false) goto L15;
        return JSON.parseObject((String) r3);
    L15:
        return (JSONObject) JSON.toJSON(r3);
    }

    public Long getLong(String r1) {
        return TypeUtils.castToLong(get(r1));
    }

    public long getLongValue(String r3) {
        Long r4 = TypeUtils.castToLong(get(r3));
        if (r4 != null) goto L7;
        return 0;
    L7:
        return r4.longValue();
    }

    public <T> T getObject(String r2, TypeReference r3) {
        T r4 = (T) this.map.get(r2);
        if (r3 != null) goto L6;
        return r4;
    L6:
        return (T) TypeUtils.cast(r4, r3.getType(), ParserConfig.getGlobalInstance());
    }

    public <T> T getObject(String r2, Class<T> r3) {
        return (T) TypeUtils.castToJavaBean(this.map.get(r2), r3);
    }

    public <T> T getObject(String r2, Type r3) {
        return (T) TypeUtils.cast(this.map.get(r2), r3, ParserConfig.getGlobalInstance());
    }

    public Short getShort(String r1) {
        return TypeUtils.castToShort(get(r1));
    }

    public short getShortValue(String r1) {
        Short r2 = TypeUtils.castToShort(get(r1));
        if (r2 != null) goto L7;
        return 0;
    L7:
        return r2.shortValue();
    }

    public java.sql.Date getSqlDate(String r1) {
        return TypeUtils.castToSqlDate(get(r1));
    }

    public String getString(String r1) {
        Object r2 = get(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.toString();
    }

    public Timestamp getTimestamp(String r1) {
        return TypeUtils.castToTimestamp(get(r1));
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.map.hashCode();
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object r7, Method r8, Object[] r9) {
        Class<?>[] r10 = r8.getParameterTypes();
        String r2 = null;
        if (r10.length != 1) goto L31;
        if (r8.getName().equals("equals") == false) goto L9;
        return Boolean.valueOf(equals(r9[0]));
    L9:
        if (r8.getReturnType() != Void.TYPE) goto L29;
        JSONField r11 = (JSONField) TypeUtils.getAnnotation(r8, JSONField.class);
        if (r11 != null) goto L13;
    L15:
        String r12 = null;
    L16:
        if (r12 != null) goto L26;
        String r13 = r8.getName();
        if (r13.startsWith("set") == false) goto L25;
        String r14 = r13.substring(3);
        if (r14.length() == 0) goto L23;
        r12 = Character.toLowerCase(r14.charAt(0)) + r14.substring(1);
        goto L26
    L23:
        throw new JSONException("illegal setter");
    L25:
        throw new JSONException("illegal setter");
    L26:
        this.map.put(r12, r9[0]);
        return null;
    L13:
        if (r11.name().length() == 0) goto L15;
        r12 = r11.name();
        goto L16
    L29:
        throw new JSONException("illegal setter");
    L31:
        if (r10.length != 0) goto L70;
        if (r8.getReturnType() == Void.TYPE) goto L68;
        JSONField r15 = (JSONField) TypeUtils.getAnnotation(r8, JSONField.class);
        if (r15 != null) goto L37;
    L39:
        if (r2 != null) goto L66;
        String r16 = r8.getName();
        if (r16.startsWith("get") == false) goto L49;
        String r17 = r16.substring(3);
        if (r17.length() == 0) goto L47;
        StringBuilder r18 = new StringBuilder();
    L45:
        r18.append(Character.toLowerCase(r17.charAt(0)));
        r18.append(r17.substring(1));
        r2 = r18.toString();
        goto L66
    L47:
        throw new JSONException("illegal getter");
    L49:
        if (r16.startsWith("is") == false) goto L56;
        r17 = r16.substring(2);
        if (r17.length() == 0) goto L54;
        r18 = new StringBuilder();
        goto L45
    L54:
        throw new JSONException("illegal getter");
    L56:
        if (r16.startsWith("hashCode") == false) goto L60;
        return Integer.valueOf(hashCode());
    L60:
        if (r16.startsWith("toString") == false) goto L64;
        return toString();
    L64:
        throw new JSONException("illegal getter");
    L66:
        return TypeUtils.cast(this.map.get(r2), r8.getGenericReturnType(), ParserConfig.getGlobalInstance());
    L37:
        if (r15.name().length() == 0) goto L39;
        r2 = r15.name();
        goto L39
    L68:
        throw new JSONException("illegal getter");
    L70:
        throw new UnsupportedOperationException(r8.toGenericString());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.util.Map
    public Set<String> keySet() {
        return this.map.keySet();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object put(String r1, Object r2) {
        return put2(r1, r2);
    }

    /* JADX INFO: renamed from: put, reason: avoid collision after fix types in other method */
    public Object put2(String r2, Object r3) {
        return this.map.put(r2, r3);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends Object> r2) {
        this.map.putAll(r2);
    }

    @Override // java.util.Map
    public Object remove(Object r2) {
        return this.map.remove(r2);
    }

    @Override // java.util.Map
    public int size() {
        return this.map.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tradplus.ads.common.serialization.JSON
    public <T> T toJavaObject(Class<T> r2) {
        if (r2 != Map.class) goto L5;
    L16:
        return this;
    L5:
        if (r2 == JSONObject.class) goto L16;
        if (r2 == JSON.class) goto L16;
        if (r2 != Object.class) goto L15;
        if (containsKey(JSON.DEFAULT_TYPE_KEY) == true) goto L15;
        return this;
    L15:
        return (T) TypeUtils.castToJavaBean(this, r2, ParserConfig.getGlobalInstance());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T toJavaObject(Class<T> r1, ParserConfig r2, int r3) {
        if (r1 != Map.class) goto L6;
        return this;
    L6:
        if (r1 != Object.class) goto L11;
        if (containsKey(JSON.DEFAULT_TYPE_KEY) == true) goto L11;
        return this;
    L11:
        return (T) TypeUtils.castToJavaBean(this, r1, r2);
    }

    @Override // java.util.Map
    public Collection<Object> values() {
        return this.map.values();
    }
}
