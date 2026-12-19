package com.yy.hiyo.im.session.base;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class RedPoint extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_red_point_count")
    private int redCount;

    @KvoFieldAnnotation(name = "kvo_show_red_point")
    private boolean showRedPoint;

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

    public final int getCount() {
        if (this.type != Type.COUNT) goto L11;
        int r0 = this.redCount;
        if (r0 <= 0) goto L8;
        return r0;
    L8:
        if (this.showRedPoint == false) goto L16;
    L9:
        return 0;
    L16:
        return -1;
    L11:
        if (this.redCount > 0) goto L9;
        if (this.showRedPoint == true) goto L9;
        return -1;
    }

    public final int getRedCount() {
        return this.redCount;
    }

    public final boolean getShowRedPoint() {
        return this.showRedPoint;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    public final void setRedCount(int r2) {
        setValue("kvo_red_point_count", Integer.valueOf(r2));
    }

    public final void setShowRedPoint(boolean r2) {
        setValue("kvo_show_red_point", Boolean.valueOf(r2));
    }

    public final void setType(@NotNull Type r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_red_point_type", r2);
    }
}
