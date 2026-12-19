package com.duowan.hiyo.dress.innner.business.coupons.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class DressCouponsData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_coupons")
    @NotNull
    private List<? extends DressCouponItem> coupons;
    private long newCount;

    @KvoFieldAnnotation(name = "kvo_stage")
    @NotNull
    private Stage stage;

    public static final enum Stage extends Enum<Stage> {
        private static final /* synthetic */ Stage[] $VALUES = null;
        public static final Stage COMPLETE = null;
        public static final Stage DRESS_COMPLETE = null;
        public static final Stage DRESS_START = null;
        public static final Stage META_COMPLETE = null;
        public static final Stage META_START = null;
        public static final Stage NONE = null;
        private final int value;

        private static final /* synthetic */ Stage[] $values() {
            return new Stage[]{NONE, DRESS_START, DRESS_COMPLETE, META_START, META_COMPLETE, COMPLETE};
        }

        static {
            NONE = new Stage("NONE", 0, 0);
            DRESS_START = new Stage("DRESS_START", 1, 10);
            DRESS_COMPLETE = new Stage("DRESS_COMPLETE", 2, 11);
            META_START = new Stage("META_START", 3, 20);
            META_COMPLETE = new Stage("META_COMPLETE", 4, 21);
            COMPLETE = new Stage("COMPLETE", 5, 100);
            $VALUES = $values();
        }

        private Stage(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static Stage valueOf(String r1) {
            return (Stage) Enum.valueOf(Stage.class, r1);
        }

        public static Stage[] values() {
            return (Stage[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public DressCouponsData() {
        this.coupons = r.m();
        this.stage = Stage.NONE;
    }

    @NotNull
    public final List<DressCouponItem> getCoupons() {
        return this.coupons;
    }

    public final long getNewCount() {
        return this.newCount;
    }

    @NotNull
    public final Stage getStage() {
        return this.stage;
    }

    public final void setCoupons(@NotNull List<? extends DressCouponItem> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_coupons", r2);
    }

    public final void setNewCount(long r1) {
        this.newCount = r1;
    }

    public final void setStage(@NotNull Stage r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_stage", r2);
    }
}
