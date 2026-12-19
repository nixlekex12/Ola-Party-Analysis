package com.yy.hiyo.wallet.base;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final enum ProductType extends Enum<ProductType> {
    private static final /* synthetic */ ProductType[] $VALUES = null;

    @NotNull
    public static final a Companion = null;
    public static final ProductType INAPP = null;
    public static final ProductType SUBS = null;
    private final int id;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @Nullable
        public final ProductType a(int r3) {
            ProductType r0 = ProductType.INAPP;
            if (r3 != r0.getId()) goto L5;
            return r0;
        L5:
            ProductType r1 = ProductType.SUBS;
            if (r3 != r1.getId()) goto L8;
            return r1;
        L8:
            return null;
        }
    }

    private static final /* synthetic */ ProductType[] $values() {
        return new ProductType[]{INAPP, SUBS};
    }

    static {
        INAPP = new ProductType("INAPP", 0, 0);
        SUBS = new ProductType("SUBS", 1, 1);
        $VALUES = $values();
        Companion = new a(null);
    }

    private ProductType(String r1, int r2, int r3) {
        super(r1, r2);
        this.id = r3;
    }

    @JvmStatic
    @Nullable
    public static final ProductType from(int r1) {
        return Companion.a(r1);
    }

    public static ProductType valueOf(String r1) {
        return (ProductType) Enum.valueOf(ProductType.class, r1);
    }

    public static ProductType[] values() {
        return (ProductType[]) $VALUES.clone();
    }

    public final int getId() {
        return this.id;
    }
}
