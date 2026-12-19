package com.yy.appbase.data.relation;

import io.objectbox.converter.PropertyConverter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class RelationConverter implements PropertyConverter<Relation, Integer> {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Relation.values().length];
            r0[Relation.FOLLOW.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[Relation.FAN.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[Relation.FRIEND.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public RelationConverter() {
    }

    @NotNull
    /* JADX INFO: renamed from: convertToDatabaseValue, reason: avoid collision after fix types in other method */
    public Integer convertToDatabaseValue2(@Nullable Relation r4) {
        if (r4 != null) goto L4;
        int r5 = -1;
    L5:
        int r0 = 3;
        if (r5 == 1) goto L11;
        if (r5 == 2) goto L10;
        if (r5 == 3) goto L13;
        r0 = 0;
    L13:
        return Integer.valueOf(r0);
    L10:
        r0 = 2;
        goto L13
    L11:
        r0 = 1;
        goto L13
    L4:
        r5 = a.a[r4.ordinal()];
        goto L5
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ Integer convertToDatabaseValue(Relation r1) {
        return convertToDatabaseValue2(r1);
    }

    @NotNull
    /* JADX INFO: renamed from: convertToEntityProperty, reason: avoid collision after fix types in other method */
    public Relation convertToEntityProperty2(@Nullable Integer r3) {
        if (r3 == null) goto L8;
        if (r3.intValue() != 1) goto L8;
        return Relation.FOLLOW;
    L8:
        if (r3 == null) goto L14;
        if (r3.intValue() != 2) goto L14;
        return Relation.FAN;
    L14:
        if (r3 == null) goto L20;
        if (r3.intValue() != 3) goto L20;
        return Relation.FRIEND;
    L20:
        return Relation.NONE;
    }

    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ Relation convertToEntityProperty(Integer r1) {
        return convertToEntityProperty2(r1);
    }
}
