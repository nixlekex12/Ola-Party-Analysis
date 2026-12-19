package com.yy.appbase.db.orm.wrapper;

import androidx.annotation.NonNull;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public abstract enum QueryFunction extends Enum<QueryFunction> {
    private static final /* synthetic */ QueryFunction[] $VALUES = null;
    public static final QueryFunction BOOLEAN = null;
    public static final QueryFunction BYTE = null;
    public static final QueryFunction DATE = null;
    public static final QueryFunction DOUBLE = null;
    private static final HashMap<Class<?>, QueryFunction> FUNCTIONS_CLS_MAP = null;
    public static final QueryFunction LONG = null;
    public static final QueryFunction STRING = null;
    public final Object defaultValue;

    @NonNull
    private final Class<?>[] mEntityClass;

    static {
        final int r1 = 1;
        final int r4 = 0;
        final Class[] r2 = {String.class};
        final String r3 = "STRING";
        final String r5 = "";
        QueryFunction r0 = new AnonymousClass1(r3, r4, r5, r2);
        STRING = r0;
        final long r6 = 0L;
        final int r7 = 4;
        final int r8 = 2;
        final int r9 = 3;
        final Class[] r10 = {Long.TYPE, Long.class, Integer.TYPE, Integer.class};
        final String r11 = "LONG";
        QueryFunction r12 = new AnonymousClass2(r11, r1, r6, r10);
        LONG = r12;
        final Double r13 = Double.valueOf(0.0d);
        final Class[] r14 = {Double.TYPE, Double.class, Float.TYPE, Float.class};
        final String r15 = "DOUBLE";
        QueryFunction r16 = new AnonymousClass3(r15, r8, r13, r14);
        DOUBLE = r16;
        final byte[] r17 = new byte[0];
        final Class[] r18 = {byte[].class};
        final String r19 = "BYTE";
        QueryFunction r20 = new AnonymousClass4(r19, r9, r17, r18);
        BYTE = r20;
        final Boolean r110 = Boolean.FALSE;
        final Class[] r111 = {Boolean.class, Boolean.TYPE};
        final String r112 = "BOOLEAN";
        QueryFunction r21 = new AnonymousClass5(r112, r7, r110, r111);
        BOOLEAN = r21;
        final Date r113 = new Date();
        final Class[] r114 = {Date.class};
        final String r115 = "DATE";
        final int r116 = 5;
        QueryFunction r117 = new AnonymousClass6(r115, r116, r113, r114);
        DATE = r117;
        $VALUES = new QueryFunction[]{r0, r12, r16, r20, r21, r117};
        FUNCTIONS_CLS_MAP = new HashMap();
        QueryFunction[] r22 = values();
        int r23 = r22.length;
        int r24 = 0;
    L3:
        if (r24 >= r23) goto L8;
        QueryFunction r25 = r22[r24];
        Class<?>[] r26 = r25.mEntityClass;
        int r27 = r26.length;
        int r28 = 0;
    L5:
        if (r28 >= r27) goto L7;
        FUNCTIONS_CLS_MAP.put(r26[r28], r25);
        r28 = r28 + 1;
        goto L5
    L7:
        r24 = r24 + 1;
        goto L3
    }

    private QueryFunction(@NonNull String r1, @NonNull int r2, Object r3, Class... r4) {
        super(r1, r2);
        this.mEntityClass = r4;
        this.defaultValue = r3;
    }

    /* synthetic */ QueryFunction(String r1, int r2, Object r3, Class[] r4, AnonymousClass1 r5) {
        this(r1, r2, r3, r4);
    }

    @NonNull
    public static QueryFunction getFunction(@NonNull Class<?> r1) {
        return FUNCTIONS_CLS_MAP.get(r1);
    }

    public static QueryFunction valueOf(String r1) {
        return (QueryFunction) Enum.valueOf(QueryFunction.class, r1);
    }

    public static QueryFunction[] values() {
        return (QueryFunction[]) $VALUES.clone();
    }

    public abstract <T> QueryBuilder<T> equal(@NonNull QueryBuilder<T> r1, @NonNull Property<T> r2, @NonNull Object r3);

    public abstract <T> QueryBuilder<T> greater(@NonNull QueryBuilder<T> r1, @NonNull Property<T> r2, @NonNull Object r3);

    public abstract <T> QueryBuilder<T> less(@NonNull QueryBuilder<T> r1, @NonNull Property<T> r2, @NonNull Object r3);

    public abstract <T> QueryBuilder<T> notEqual(@NonNull QueryBuilder<T> r1, @NonNull Property<T> r2, @NonNull Object r3);

    public abstract <T> Query<T> setParameter(@NonNull Query<T> r1, @NonNull Property<T> r2, @NonNull Object r3);
}
