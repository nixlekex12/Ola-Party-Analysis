package io.objectbox;

import io.objectbox.annotation.apihint.Internal;
import io.objectbox.converter.PropertyConverter;
import io.objectbox.exception.DbException;
import io.objectbox.query.PropertyQueryConditionImpl;
import io.objectbox.query.QueryBuilder;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class Property<ENTITY> implements Serializable {
    private static final long serialVersionUID = 8613291105982758093L;
    public final Class<? extends PropertyConverter> converterClass;
    public final Class<?> customType;
    public final String dbName;
    public final EntityInfo<ENTITY> entity;
    public final int id;
    private boolean idVerified;
    public final boolean isId;
    public final boolean isVirtual;
    public final String name;
    public final int ordinal;
    public final Class<?> type;

    public Property(EntityInfo<ENTITY> r11, int r12, int r13, Class<?> r14, String r15) {
        this(r11, r12, r13, r14, r15, false, r15, null, null);
    }

    public Property(EntityInfo<ENTITY> r12, int r13, int r14, Class<?> r15, String r16, boolean r17) {
        this(r12, r13, r14, r15, r16, false, r17, r16, null, null);
    }

    public Property(EntityInfo<ENTITY> r11, int r12, int r13, Class<?> r14, String r15, boolean r16, @Nullable String r17) {
        this(r11, r12, r13, r14, r15, r16, r17, null, null);
    }

    public Property(EntityInfo<ENTITY> r12, int r13, int r14, Class<?> r15, String r16, boolean r17, @Nullable String r18, @Nullable Class<? extends PropertyConverter> r19, @Nullable Class<?> r20) {
        this(r12, r13, r14, r15, r16, r17, false, r18, r19, r20);
    }

    public Property(EntityInfo<ENTITY> r1, int r2, int r3, Class<?> r4, String r5, boolean r6, boolean r7, @Nullable String r8, @Nullable Class<? extends PropertyConverter> r9, @Nullable Class<?> r10) {
        this.entity = r1;
        this.ordinal = r2;
        this.id = r3;
        this.type = r4;
        this.name = r5;
        this.isId = r6;
        this.isVirtual = r7;
        this.dbName = r8;
        this.converterClass = r9;
        this.customType = r10;
    }

    private void checkNotStringArray() {
        if (String[].class == this.type) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("For a String[] property use containsElement() instead.");
    }

    public io.objectbox.query.b<ENTITY> between(double r9, double r11) {
        return new PropertyQueryConditionImpl.DoubleDoubleCondition(this, PropertyQueryConditionImpl.DoubleDoubleCondition.Operation.BETWEEN, r9, r11);
    }

    public io.objectbox.query.b<ENTITY> between(int r3, int r4) {
        return between(r3, r4);
    }

    public io.objectbox.query.b<ENTITY> between(long r9, long r11) {
        return new PropertyQueryConditionImpl.LongLongCondition(this, PropertyQueryConditionImpl.LongLongCondition.Operation.BETWEEN, r9, r11);
    }

    public io.objectbox.query.b<ENTITY> between(Date r3, Date r4) {
        return new PropertyQueryConditionImpl.LongLongCondition(this, PropertyQueryConditionImpl.LongLongCondition.Operation.BETWEEN, r3, r4);
    }

    public io.objectbox.query.b<ENTITY> between(short r3, short r4) {
        return between(r3, r4);
    }

    public io.objectbox.query.b<ENTITY> contains(String r3) {
        checkNotStringArray();
        return new PropertyQueryConditionImpl.StringCondition(this, PropertyQueryConditionImpl.StringCondition.Operation.CONTAINS, r3);
    }

    public io.objectbox.query.b<ENTITY> contains(String r3, QueryBuilder.StringOrder r4) {
        checkNotStringArray();
        return new PropertyQueryConditionImpl.StringCondition(this, PropertyQueryConditionImpl.StringCondition.Operation.CONTAINS, r3, r4);
    }

    public io.objectbox.query.b<ENTITY> containsElement(String r3) {
        return new PropertyQueryConditionImpl.StringCondition(this, PropertyQueryConditionImpl.StringCondition.Operation.CONTAINS_ELEMENT, r3);
    }

    public io.objectbox.query.b<ENTITY> containsElement(String r3, QueryBuilder.StringOrder r4) {
        return new PropertyQueryConditionImpl.StringCondition(this, PropertyQueryConditionImpl.StringCondition.Operation.CONTAINS_ELEMENT, r3, r4);
    }

    public io.objectbox.query.b<ENTITY> containsKeyValue(String r8, String r9) {
        return new PropertyQueryConditionImpl.StringStringCondition(this, PropertyQueryConditionImpl.StringStringCondition.Operation.CONTAINS_KEY_VALUE, r8, r9, QueryBuilder.StringOrder.CASE_SENSITIVE);
    }

    public io.objectbox.query.b<ENTITY> containsKeyValue(String r8, String r9, QueryBuilder.StringOrder r10) {
        return new PropertyQueryConditionImpl.StringStringCondition(this, PropertyQueryConditionImpl.StringStringCondition.Operation.CONTAINS_KEY_VALUE, r8, r9, r10);
    }

    public io.objectbox.query.b<ENTITY> endsWith(String r3) {
        return new PropertyQueryConditionImpl.StringCondition(this, PropertyQueryConditionImpl.StringCondition.Operation.ENDS_WITH, r3);
    }

    public io.objectbox.query.b<ENTITY> endsWith(String r3, QueryBuilder.StringOrder r4) {
        return new PropertyQueryConditionImpl.StringCondition(this, PropertyQueryConditionImpl.StringCondition.Operation.ENDS_WITH, r3, r4);
    }

    @Deprecated
    public io.objectbox.query.b<ENTITY> eq(Object r3) {
        if ((r3 instanceof Long) == false) goto L7;
        return equal(((Long) r3).longValue());
    L7:
        if ((r3 instanceof Integer) == false) goto L11;
        return equal(((Integer) r3).intValue());
    L11:
        if ((r3 instanceof String) == false) goto L15;
        return equal((String) r3);
    L15:
        throw new IllegalArgumentException("Only LONG, INTEGER or STRING values are supported.");
    }

    public io.objectbox.query.b<ENTITY> equal(double r9, double r11) {
        return new PropertyQueryConditionImpl.DoubleDoubleCondition(this, PropertyQueryConditionImpl.DoubleDoubleCondition.Operation.BETWEEN, r9 - r11, r9 + r11);
    }

    public io.objectbox.query.b<ENTITY> equal(int r3) {
        return equal(r3);
    }

    public io.objectbox.query.b<ENTITY> equal(long r3) {
        return new PropertyQueryConditionImpl.LongCondition(this, PropertyQueryConditionImpl.LongCondition.Operation.EQUAL, r3);
    }

    public io.objectbox.query.b<ENTITY> equal(String r3) {
        return new PropertyQueryConditionImpl.StringCondition(this, PropertyQueryConditionImpl.StringCondition.Operation.EQUAL, r3);
    }

    public io.objectbox.query.b<ENTITY> equal(String r3, QueryBuilder.StringOrder r4) {
        return new PropertyQueryConditionImpl.StringCondition(this, PropertyQueryConditionImpl.StringCondition.Operation.EQUAL, r3, r4);
    }

    public io.objectbox.query.b<ENTITY> equal(Date r3) {
        return new PropertyQueryConditionImpl.LongCondition(this, PropertyQueryConditionImpl.LongCondition.Operation.EQUAL, r3);
    }

    public io.objectbox.query.b<ENTITY> equal(short r3) {
        return equal(r3);
    }

    public io.objectbox.query.b<ENTITY> equal(boolean r3) {
        return new PropertyQueryConditionImpl.LongCondition(this, PropertyQueryConditionImpl.LongCondition.Operation.EQUAL, r3);
    }

    public io.objectbox.query.b<ENTITY> equal(byte[] r3) {
        return new PropertyQueryConditionImpl.ByteArrayCondition(this, PropertyQueryConditionImpl.ByteArrayCondition.Operation.EQUAL, r3);
    }

    @Internal
    public int getEntityId() {
        return this.entity.getEntityId();
    }

    @Internal
    public int getId() {
        int r0 = this.id;
        if (r0 <= 0) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Illegal property ID " + this.id + " for " + this);
    }

    public io.objectbox.query.b<ENTITY> greater(double r3) {
        return new PropertyQueryConditionImpl.DoubleCondition(this, PropertyQueryConditionImpl.DoubleCondition.Operation.GREATER, r3);
    }

    public io.objectbox.query.b<ENTITY> greater(int r3) {
        return greater(r3);
    }

    public io.objectbox.query.b<ENTITY> greater(long r3) {
        return new PropertyQueryConditionImpl.LongCondition(this, PropertyQueryConditionImpl.LongCondition.Operation.GREATER, r3);
    }

    public io.objectbox.query.b<ENTITY> greater(String r3) {
        return new PropertyQueryConditionImpl.StringCondition(this, PropertyQueryConditionImpl.StringCondition.Operation.GREATER, r3);
    }

    public io.objectbox.query.b<ENTITY> greater(String r3, QueryBuilder.StringOrder r4) {
        return new PropertyQueryConditionImpl.StringCondition(this, PropertyQueryConditionImpl.StringCondition.Operation.GREATER, r3, r4);
    }

    public io.objectbox.query.b<ENTITY> greater(Date r3) {
        return new PropertyQueryConditionImpl.LongCondition(this, PropertyQueryConditionImpl.LongCondition.Operation.GREATER, r3);
    }

    public io.objectbox.query.b<ENTITY> greater(short r3) {
        return greater(r3);
    }

    public io.objectbox.query.b<ENTITY> greater(byte[] r3) {
        return new PropertyQueryConditionImpl.ByteArrayCondition(this, PropertyQueryConditionImpl.ByteArrayCondition.Operation.GREATER, r3);
    }

    public io.objectbox.query.b<ENTITY> greaterOrEqual(double r3) {
        return new PropertyQueryConditionImpl.DoubleCondition(this, PropertyQueryConditionImpl.DoubleCondition.Operation.GREATER_OR_EQUAL, r3);
    }

    public io.objectbox.query.b<ENTITY> greaterOrEqual(int r3) {
        return greaterOrEqual(r3);
    }

    public io.objectbox.query.b<ENTITY> greaterOrEqual(long r3) {
        return new PropertyQueryConditionImpl.LongCondition(this, PropertyQueryConditionImpl.LongCondition.Operation.GREATER_OR_EQUAL, r3);
    }

    public io.objectbox.query.b<ENTITY> greaterOrEqual(String r3, QueryBuilder.StringOrder r4) {
        return new PropertyQueryConditionImpl.StringCondition(this, PropertyQueryConditionImpl.StringCondition.Operation.GREATER_OR_EQUAL, r3, r4);
    }

    public io.objectbox.query.b<ENTITY> greaterOrEqual(Date r3) {
        return new PropertyQueryConditionImpl.LongCondition(this, PropertyQueryConditionImpl.LongCondition.Operation.GREATER_OR_EQUAL, r3);
    }

    public io.objectbox.query.b<ENTITY> greaterOrEqual(short r3) {
        return greaterOrEqual(r3);
    }

    public io.objectbox.query.b<ENTITY> greaterOrEqual(byte[] r3) {
        return new PropertyQueryConditionImpl.ByteArrayCondition(this, PropertyQueryConditionImpl.ByteArrayCondition.Operation.GREATER_OR_EQUAL, r3);
    }

    @Deprecated
    public io.objectbox.query.b<ENTITY> gt(Object r3) {
        if ((r3 instanceof Long) == false) goto L7;
        return greater(((Long) r3).longValue());
    L7:
        if ((r3 instanceof Integer) == false) goto L11;
        return greater(((Integer) r3).intValue());
    L11:
        if ((r3 instanceof Double) == false) goto L15;
        return greater(((Double) r3).doubleValue());
    L15:
        if ((r3 instanceof Float) == false) goto L19;
        return greater(((Float) r3).floatValue());
    L19:
        throw new IllegalArgumentException("Only LONG, INTEGER, DOUBLE or FLOAT values are supported.");
    }

    @Deprecated
    public io.objectbox.query.b<ENTITY> in(Collection<?> r1) {
        return in(r1.toArray());
    }

    @Deprecated
    public io.objectbox.query.b<ENTITY> in(Object... r5) {
        int r0 = 0;
        Object r1 = r5[0];
        if ((r1 instanceof Long) == false) goto L11;
        long[] r2 = new long[r5.length];
    L6:
        if (r0 >= r5.length) goto L9;
        r2[r0] = ((Long) r5[r0]).longValue();
        r0 = r0 + 1;
        goto L6
    L9:
        return oneOf(r2);
    L11:
        if ((r1 instanceof Integer) == false) goto L19;
        int[] r3 = new int[r5.length];
    L14:
        if (r0 >= r5.length) goto L17;
        r3[r0] = ((Integer) r5[r0]).intValue();
        r0 = r0 + 1;
        goto L14
    L17:
        return oneOf(r3);
    L19:
        throw new IllegalArgumentException("The IN condition only supports LONG or INTEGER values.");
    }

    boolean isIdVerified() {
        return this.idVerified;
    }

    @Deprecated
    public io.objectbox.query.b<ENTITY> isNotNull() {
        return notNull();
    }

    public io.objectbox.query.b<ENTITY> isNull() {
        return new PropertyQueryConditionImpl.NullCondition(this, PropertyQueryConditionImpl.NullCondition.Operation.IS_NULL);
    }

    public io.objectbox.query.b<ENTITY> less(double r3) {
        return new PropertyQueryConditionImpl.DoubleCondition(this, PropertyQueryConditionImpl.DoubleCondition.Operation.LESS, r3);
    }

    public io.objectbox.query.b<ENTITY> less(int r3) {
        return less(r3);
    }

    public io.objectbox.query.b<ENTITY> less(long r3) {
        return new PropertyQueryConditionImpl.LongCondition(this, PropertyQueryConditionImpl.LongCondition.Operation.LESS, r3);
    }

    public io.objectbox.query.b<ENTITY> less(String r3) {
        return new PropertyQueryConditionImpl.StringCondition(this, PropertyQueryConditionImpl.StringCondition.Operation.LESS, r3);
    }

    public io.objectbox.query.b<ENTITY> less(String r3, QueryBuilder.StringOrder r4) {
        return new PropertyQueryConditionImpl.StringCondition(this, PropertyQueryConditionImpl.StringCondition.Operation.LESS, r3, r4);
    }

    public io.objectbox.query.b<ENTITY> less(Date r3) {
        return new PropertyQueryConditionImpl.LongCondition(this, PropertyQueryConditionImpl.LongCondition.Operation.LESS, r3);
    }

    public io.objectbox.query.b<ENTITY> less(short r3) {
        return less(r3);
    }

    public io.objectbox.query.b<ENTITY> less(byte[] r3) {
        return new PropertyQueryConditionImpl.ByteArrayCondition(this, PropertyQueryConditionImpl.ByteArrayCondition.Operation.LESS, r3);
    }

    public io.objectbox.query.b<ENTITY> lessOrEqual(double r3) {
        return new PropertyQueryConditionImpl.DoubleCondition(this, PropertyQueryConditionImpl.DoubleCondition.Operation.LESS_OR_EQUAL, r3);
    }

    public io.objectbox.query.b<ENTITY> lessOrEqual(int r3) {
        return lessOrEqual(r3);
    }

    public io.objectbox.query.b<ENTITY> lessOrEqual(long r3) {
        return new PropertyQueryConditionImpl.LongCondition(this, PropertyQueryConditionImpl.LongCondition.Operation.LESS_OR_EQUAL, r3);
    }

    public io.objectbox.query.b<ENTITY> lessOrEqual(String r3, QueryBuilder.StringOrder r4) {
        return new PropertyQueryConditionImpl.StringCondition(this, PropertyQueryConditionImpl.StringCondition.Operation.LESS_OR_EQUAL, r3, r4);
    }

    public io.objectbox.query.b<ENTITY> lessOrEqual(Date r3) {
        return new PropertyQueryConditionImpl.LongCondition(this, PropertyQueryConditionImpl.LongCondition.Operation.LESS_OR_EQUAL, r3);
    }

    public io.objectbox.query.b<ENTITY> lessOrEqual(short r3) {
        return lessOrEqual(r3);
    }

    public io.objectbox.query.b<ENTITY> lessOrEqual(byte[] r3) {
        return new PropertyQueryConditionImpl.ByteArrayCondition(this, PropertyQueryConditionImpl.ByteArrayCondition.Operation.LESS_OR_EQUAL, r3);
    }

    @Deprecated
    public io.objectbox.query.b<ENTITY> lt(Object r3) {
        if ((r3 instanceof Long) == false) goto L7;
        return less(((Long) r3).longValue());
    L7:
        if ((r3 instanceof Integer) == false) goto L11;
        return less(((Integer) r3).intValue());
    L11:
        if ((r3 instanceof Double) == false) goto L15;
        return less(((Double) r3).doubleValue());
    L15:
        if ((r3 instanceof Float) == false) goto L19;
        return less(((Float) r3).floatValue());
    L19:
        throw new IllegalArgumentException("Only LONG, INTEGER, DOUBLE or FLOAT values are supported.");
    }

    @Deprecated
    public io.objectbox.query.b<ENTITY> notEq(Object r3) {
        if ((r3 instanceof Long) == false) goto L7;
        return notEqual(((Long) r3).longValue());
    L7:
        if ((r3 instanceof Integer) == false) goto L11;
        return notEqual(((Integer) r3).intValue());
    L11:
        if ((r3 instanceof String) == false) goto L15;
        return notEqual((String) r3);
    L15:
        throw new IllegalArgumentException("Only LONG, INTEGER or STRING values are supported.");
    }

    public io.objectbox.query.b<ENTITY> notEqual(int r3) {
        return notEqual(r3);
    }

    public io.objectbox.query.b<ENTITY> notEqual(long r3) {
        return new PropertyQueryConditionImpl.LongCondition(this, PropertyQueryConditionImpl.LongCondition.Operation.NOT_EQUAL, r3);
    }

    public io.objectbox.query.b<ENTITY> notEqual(String r3) {
        return new PropertyQueryConditionImpl.StringCondition(this, PropertyQueryConditionImpl.StringCondition.Operation.NOT_EQUAL, r3);
    }

    public io.objectbox.query.b<ENTITY> notEqual(String r3, QueryBuilder.StringOrder r4) {
        return new PropertyQueryConditionImpl.StringCondition(this, PropertyQueryConditionImpl.StringCondition.Operation.NOT_EQUAL, r3, r4);
    }

    public io.objectbox.query.b<ENTITY> notEqual(Date r3) {
        return new PropertyQueryConditionImpl.LongCondition(this, PropertyQueryConditionImpl.LongCondition.Operation.NOT_EQUAL, r3);
    }

    public io.objectbox.query.b<ENTITY> notEqual(short r3) {
        return notEqual(r3);
    }

    public io.objectbox.query.b<ENTITY> notEqual(boolean r3) {
        return new PropertyQueryConditionImpl.LongCondition(this, PropertyQueryConditionImpl.LongCondition.Operation.NOT_EQUAL, r3);
    }

    public io.objectbox.query.b<ENTITY> notNull() {
        return new PropertyQueryConditionImpl.NullCondition(this, PropertyQueryConditionImpl.NullCondition.Operation.NOT_NULL);
    }

    public io.objectbox.query.b<ENTITY> notOneOf(int[] r3) {
        return new PropertyQueryConditionImpl.IntArrayCondition(this, PropertyQueryConditionImpl.IntArrayCondition.Operation.NOT_IN, r3);
    }

    public io.objectbox.query.b<ENTITY> notOneOf(long[] r3) {
        return new PropertyQueryConditionImpl.LongArrayCondition(this, PropertyQueryConditionImpl.LongArrayCondition.Operation.NOT_IN, r3);
    }

    public io.objectbox.query.b<ENTITY> oneOf(int[] r3) {
        return new PropertyQueryConditionImpl.IntArrayCondition(this, PropertyQueryConditionImpl.IntArrayCondition.Operation.IN, r3);
    }

    public io.objectbox.query.b<ENTITY> oneOf(long[] r3) {
        return new PropertyQueryConditionImpl.LongArrayCondition(this, PropertyQueryConditionImpl.LongArrayCondition.Operation.IN, r3);
    }

    public io.objectbox.query.b<ENTITY> oneOf(String[] r3) {
        return new PropertyQueryConditionImpl.StringArrayCondition(this, PropertyQueryConditionImpl.StringArrayCondition.Operation.IN, r3);
    }

    public io.objectbox.query.b<ENTITY> oneOf(String[] r3, QueryBuilder.StringOrder r4) {
        return new PropertyQueryConditionImpl.StringArrayCondition(this, PropertyQueryConditionImpl.StringArrayCondition.Operation.IN, r3, r4);
    }

    public io.objectbox.query.b<ENTITY> startsWith(String r3) {
        return new PropertyQueryConditionImpl.StringCondition(this, PropertyQueryConditionImpl.StringCondition.Operation.STARTS_WITH, r3);
    }

    public io.objectbox.query.b<ENTITY> startsWith(String r3, QueryBuilder.StringOrder r4) {
        return new PropertyQueryConditionImpl.StringCondition(this, PropertyQueryConditionImpl.StringCondition.Operation.STARTS_WITH, r3, r4);
    }

    public String toString() {
        return "Property \"" + this.name + "\" (ID: " + this.id + ")";
    }

    void verifyId(int r4) {
        int r0 = this.id;
        if (r0 <= 0) goto L10;
        if (r0 != r4) goto L8;
        this.idVerified = true;
        return;
    L8:
        throw new DbException(this + " does not match ID in DB: " + r4);
    L10:
        throw new IllegalStateException("Illegal property ID " + this.id + " for " + this);
    }
}
