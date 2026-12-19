package com.tradplus.ads.common.serialization;

import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.serialization.parser.ParserConfig;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.io.NotActiveException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public class JSONArray extends JSON implements List<Object>, Cloneable, RandomAccess, Serializable {
    private static final long serialVersionUID = 1;
    protected transient Type componentType;
    private final List<Object> list;
    protected transient Object relatedArray;

    public JSONArray() {
        this.list = new ArrayList();
    }

    public JSONArray(int r2) {
        this.list = new ArrayList(r2);
    }

    public JSONArray(List<Object> r2) {
        if (r2 == null) goto L7;
        this.list = r2;
        return;
    L7:
        throw new IllegalArgumentException("list is null.");
    }

    private void readObject(ObjectInputStream r4) {
        JSONObject.SecureObjectInputStream.ensureFields();
        if (JSONObject.SecureObjectInputStream.fields != null) goto L5;
    L9:
        r4.defaultReadObject();
        Iterator<Object> r5 = this.list.iterator();
    L11:
        if (r5.hasNext() == false) goto L18;
        Object r0 = r5.next();
        if (r0 == null) goto L11;
        String r1 = r0.getClass().getName();
        if (TypeUtils.getClassFromMapping(r1) != null) goto L11;
        ParserConfig.global.checkAutoType(r1, null);
        goto L11
    L18:
        return;
    L5:
        if (JSONObject.SecureObjectInputStream.fields_error == true) goto L9;
        new JSONObject.SecureObjectInputStream(r4).defaultReadObject();     // Catch: NotActiveException -> L19
    }

    @Override // java.util.List
    public void add(int r2, Object r3) {
        this.list.add(r2, r3);
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object r2) {
        return this.list.add(r2);
    }

    @Override // java.util.List
    public boolean addAll(int r2, Collection<? extends Object> r3) {
        return this.list.addAll(r2, r3);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<?> r2) {
        return this.list.addAll(r2);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.list.clear();
    }

    public Object clone() {
        return new JSONArray(new ArrayList(this.list));
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object r2) {
        return this.list.contains(r2);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> r2) {
        return this.list.containsAll(r2);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object r2) {
        return this.list.equals(r2);
    }

    public JSONArray fluentAdd(int r2, Object r3) {
        this.list.add(r2, r3);
        return this;
    }

    public JSONArray fluentAdd(Object r2) {
        this.list.add(r2);
        return this;
    }

    public JSONArray fluentAddAll(int r2, Collection<?> r3) {
        this.list.addAll(r2, r3);
        return this;
    }

    public JSONArray fluentAddAll(Collection<?> r2) {
        this.list.addAll(r2);
        return this;
    }

    public JSONArray fluentClear() {
        this.list.clear();
        return this;
    }

    public JSONArray fluentRemove(int r2) {
        this.list.remove(r2);
        return this;
    }

    public JSONArray fluentRemove(Object r2) {
        this.list.remove(r2);
        return this;
    }

    public JSONArray fluentRemoveAll(Collection<?> r2) {
        this.list.removeAll(r2);
        return this;
    }

    public JSONArray fluentRetainAll(Collection<?> r2) {
        this.list.retainAll(r2);
        return this;
    }

    public JSONArray fluentSet(int r1, Object r2) {
        set(r1, r2);
        return this;
    }

    @Override // java.util.List
    public Object get(int r2) {
        return this.list.get(r2);
    }

    public BigDecimal getBigDecimal(int r1) {
        return TypeUtils.castToBigDecimal(get(r1));
    }

    public BigInteger getBigInteger(int r1) {
        return TypeUtils.castToBigInteger(get(r1));
    }

    public Boolean getBoolean(int r1) {
        Object r2 = get(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return TypeUtils.castToBoolean(r2);
    }

    public boolean getBooleanValue(int r1) {
        Object r2 = get(r1);
        if (r2 != null) goto L7;
        return false;
    L7:
        return TypeUtils.castToBoolean(r2).booleanValue();
    }

    public Byte getByte(int r1) {
        return TypeUtils.castToByte(get(r1));
    }

    public byte getByteValue(int r1) {
        Byte r2 = TypeUtils.castToByte(get(r1));
        if (r2 != null) goto L7;
        return 0;
    L7:
        return r2.byteValue();
    }

    public Type getComponentType() {
        return this.componentType;
    }

    public Date getDate(int r1) {
        return TypeUtils.castToDate(get(r1));
    }

    public Double getDouble(int r1) {
        return TypeUtils.castToDouble(get(r1));
    }

    public double getDoubleValue(int r3) {
        Double r4 = TypeUtils.castToDouble(get(r3));
        if (r4 != null) goto L7;
        return 0.0d;
    L7:
        return r4.doubleValue();
    }

    public Float getFloat(int r1) {
        return TypeUtils.castToFloat(get(r1));
    }

    public float getFloatValue(int r1) {
        Float r2 = TypeUtils.castToFloat(get(r1));
        if (r2 != null) goto L7;
        return 0.0f;
    L7:
        return r2.floatValue();
    }

    public int getIntValue(int r1) {
        Integer r2 = TypeUtils.castToInt(get(r1));
        if (r2 != null) goto L7;
        return 0;
    L7:
        return r2.intValue();
    }

    public Integer getInteger(int r1) {
        return TypeUtils.castToInt(get(r1));
    }

    public JSONArray getJSONArray(int r2) {
        Object r3 = this.list.get(r2);
        if ((r3 instanceof JSONArray) == false) goto L7;
        return (JSONArray) r3;
    L7:
        if ((r3 instanceof List) == false) goto L11;
        return new JSONArray((List) r3);
    L11:
        return (JSONArray) JSON.toJSON(r3);
    }

    public JSONObject getJSONObject(int r2) {
        Object r3 = this.list.get(r2);
        if ((r3 instanceof JSONObject) == false) goto L7;
        return (JSONObject) r3;
    L7:
        if ((r3 instanceof Map) == false) goto L11;
        return new JSONObject((Map) r3);
    L11:
        return (JSONObject) JSON.toJSON(r3);
    }

    public Long getLong(int r1) {
        return TypeUtils.castToLong(get(r1));
    }

    public long getLongValue(int r3) {
        Long r4 = TypeUtils.castToLong(get(r3));
        if (r4 != null) goto L7;
        return 0;
    L7:
        return r4.longValue();
    }

    public <T> T getObject(int r2, Class<T> r3) {
        return (T) TypeUtils.castToJavaBean(this.list.get(r2), r3);
    }

    public <T> T getObject(int r2, Type r3) {
        Object r4 = this.list.get(r2);
        if ((r3 instanceof Class) == false) goto L7;
        return (T) TypeUtils.castToJavaBean(r4, (Class) r3);
    L7:
        return (T) JSON.parseObject(JSON.toJSONString(r4), r3, new Feature[0]);
    }

    public Object getRelatedArray() {
        return this.relatedArray;
    }

    public Short getShort(int r1) {
        return TypeUtils.castToShort(get(r1));
    }

    public short getShortValue(int r1) {
        Short r2 = TypeUtils.castToShort(get(r1));
        if (r2 != null) goto L7;
        return 0;
    L7:
        return r2.shortValue();
    }

    public java.sql.Date getSqlDate(int r1) {
        return TypeUtils.castToSqlDate(get(r1));
    }

    public String getString(int r1) {
        return TypeUtils.castToString(get(r1));
    }

    public Timestamp getTimestamp(int r1) {
        return TypeUtils.castToTimestamp(get(r1));
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.list.hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object r2) {
        return this.list.indexOf(r2);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.list.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<Object> iterator() {
        return this.list.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object r2) {
        return this.list.lastIndexOf(r2);
    }

    @Override // java.util.List
    public ListIterator<Object> listIterator() {
        return this.list.listIterator();
    }

    @Override // java.util.List
    public ListIterator<Object> listIterator(int r2) {
        return this.list.listIterator(r2);
    }

    @Override // java.util.List
    public Object remove(int r2) {
        return this.list.remove(r2);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object r2) {
        return this.list.remove(r2);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> r2) {
        return this.list.removeAll(r2);
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> r2) {
        return this.list.retainAll(r2);
    }

    @Override // java.util.List
    public Object set(int r4, Object r5) {
        if (r4 != (-1)) goto L7;
    L4:
        this.list.add(r5);
        return null;
    L7:
        if (this.list.size() > r4) goto L12;
        int r1 = this.list.size();
    L9:
        if (r1 >= r4) goto L4;
        this.list.add(null);
        r1 = r1 + 1;
        goto L9
    L12:
        return this.list.set(r4, r5);
    }

    public void setComponentType(Type r1) {
        this.componentType = r1;
    }

    public void setRelatedArray(Object r1) {
        this.relatedArray = r1;
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.list.size();
    }

    @Override // java.util.List
    public List<Object> subList(int r2, int r3) {
        return this.list.subList(r2, r3);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.list.toArray();
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] r2) {
        return (T[]) this.list.toArray(r2);
    }

    public <T> List<T> toJavaList(Class<T> r5) {
        ArrayList r0 = new ArrayList(size());
        ParserConfig r1 = ParserConfig.getGlobalInstance();
        Iterator<Object> r2 = iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        r0.add(TypeUtils.cast(r2.next(), r5, r1));
        goto L4
    L6:
        return r0;
    }
}
