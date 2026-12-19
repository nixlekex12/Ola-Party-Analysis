package com.facebook.appevents;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.facebook.AccessToken;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class AppEventsLogger {

    @NotNull
    public static final a b = null;
    private static final String c = null;

    @NotNull
    private final o a;

    @Metadata
    public static final enum FlushBehavior extends Enum<FlushBehavior> {
        private static final /* synthetic */ FlushBehavior[] $VALUES = null;
        public static final FlushBehavior AUTO = null;
        public static final FlushBehavior EXPLICIT_ONLY = null;

        private static final /* synthetic */ FlushBehavior[] $values() {
            return new FlushBehavior[]{AUTO, EXPLICIT_ONLY};
        }

        static {
            AUTO = new FlushBehavior("AUTO", 0);
            EXPLICIT_ONLY = new FlushBehavior("EXPLICIT_ONLY", 1);
            $VALUES = $values();
        }

        private FlushBehavior(String r1, int r2) {
            super(r1, r2);
        }

        public static FlushBehavior valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (FlushBehavior) Enum.valueOf(FlushBehavior.class, r1);
        }

        public static FlushBehavior[] values() {
            FlushBehavior[] r0 = $VALUES;
            return (FlushBehavior[]) Arrays.copyOf(r0, r0.length);
        }
    }

    @Metadata
    public static final enum ProductAvailability extends Enum<ProductAvailability> {
        private static final /* synthetic */ ProductAvailability[] $VALUES = null;
        public static final ProductAvailability AVALIABLE_FOR_ORDER = null;
        public static final ProductAvailability DISCONTINUED = null;
        public static final ProductAvailability IN_STOCK = null;
        public static final ProductAvailability OUT_OF_STOCK = null;
        public static final ProductAvailability PREORDER = null;

        private static final /* synthetic */ ProductAvailability[] $values() {
            return new ProductAvailability[]{IN_STOCK, OUT_OF_STOCK, PREORDER, AVALIABLE_FOR_ORDER, DISCONTINUED};
        }

        static {
            IN_STOCK = new ProductAvailability("IN_STOCK", 0);
            OUT_OF_STOCK = new ProductAvailability("OUT_OF_STOCK", 1);
            PREORDER = new ProductAvailability("PREORDER", 2);
            AVALIABLE_FOR_ORDER = new ProductAvailability("AVALIABLE_FOR_ORDER", 3);
            DISCONTINUED = new ProductAvailability("DISCONTINUED", 4);
            $VALUES = $values();
        }

        private ProductAvailability(String r1, int r2) {
            super(r1, r2);
        }

        public static ProductAvailability valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (ProductAvailability) Enum.valueOf(ProductAvailability.class, r1);
        }

        public static ProductAvailability[] values() {
            ProductAvailability[] r0 = $VALUES;
            return (ProductAvailability[]) Arrays.copyOf(r0, r0.length);
        }
    }

    @Metadata
    public static final enum ProductCondition extends Enum<ProductCondition> {
        private static final /* synthetic */ ProductCondition[] $VALUES = null;
        public static final ProductCondition NEW = null;
        public static final ProductCondition REFURBISHED = null;
        public static final ProductCondition USED = null;

        private static final /* synthetic */ ProductCondition[] $values() {
            return new ProductCondition[]{NEW, REFURBISHED, USED};
        }

        static {
            NEW = new ProductCondition("NEW", 0);
            REFURBISHED = new ProductCondition("REFURBISHED", 1);
            USED = new ProductCondition("USED", 2);
            $VALUES = $values();
        }

        private ProductCondition(String r1, int r2) {
            super(r1, r2);
        }

        public static ProductCondition valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (ProductCondition) Enum.valueOf(ProductCondition.class, r1);
        }

        public static ProductCondition[] values() {
            ProductCondition[] r0 = $VALUES;
            return (ProductCondition[]) Arrays.copyOf(r0, r0.length);
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull Application r2, @Nullable String r3) {
            Intrinsics.checkNotNullParameter(r2, "application");
            o.c.f(r2, r3);
        }

        @JvmStatic
        @NotNull
        public final String b(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return o.c.i(r2);
        }

        @JvmStatic
        @Nullable
        public final FlushBehavior c() {
            return o.c.j();
        }

        @JvmStatic
        @Nullable
        public final String d() {
            return b.b();
        }

        @JvmStatic
        public final void e(@NotNull Context r2, @Nullable String r3) {
            Intrinsics.checkNotNullParameter(r2, "context");
            o.c.m(r2, r3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        @NotNull
        public final AppEventsLogger f(@NotNull Context r3) {
            Intrinsics.checkNotNullParameter(r3, "context");
            return new AppEventsLogger(r3, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
        }

        @JvmStatic
        public final void g() {
            o.c.s();
        }
    }

    static {
        b = new a(null);
        c = AppEventsLogger.class.getCanonicalName();
    }

    private AppEventsLogger(Context r2, String r3, AccessToken r4) {
        this.a = new o(r2, r3, r4);
    }

    public /* synthetic */ AppEventsLogger(Context r1, String r2, AccessToken r3, DefaultConstructorMarker r4) {
        this(r1, r2, r3);
    }

    @JvmStatic
    @NotNull
    public static final String b(@NotNull Context r1) {
        return b.b(r1);
    }

    public final void a() {
        this.a.j();
    }

    public final void c(@Nullable String r2, @Nullable Bundle r3) {
        this.a.l(r2, r3);
    }
}
