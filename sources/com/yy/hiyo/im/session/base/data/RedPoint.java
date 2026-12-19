package com.yy.hiyo.im.session.base.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class RedPoint extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_red_point_count")
    private int redCount;

    @KvoFieldAnnotation(name = "kvo_red_point_type")
    @NotNull
    private Type type;

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type COUNT = null;
        public static final Type RED_POINT = null;

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{COUNT, RED_POINT};
        }

        static {
            COUNT = new Type("COUNT", 0);
            RED_POINT = new Type("RED_POINT", 1);
            $VALUES = $values();
        }

        private Type(String r1, int r2) {
            super(r1, r2);
        }

        public static Type valueOf(String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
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

    public RedPoint() {
        this.type = Type.COUNT;
    }

    public final int getRedCount() {
        return this.redCount;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    public final void setRedCount(int r2) {
        setValue("kvo_red_point_count", Integer.valueOf(r2));
    }

    public final void setType(@NotNull Type r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_red_point_type", r2);
    }
}
