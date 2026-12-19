package com.yy.hiyo.im.session.base.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ChannelLastMsg extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_last_msg_type")
    @NotNull
    private Type type;

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type ATME = null;
        public static final Type NONE = null;
        public static final Type NORMAL = null;
        public static final Type NOTICE = null;

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{NONE, NORMAL, ATME, NOTICE};
        }

        static {
            NONE = new Type("NONE", 0);
            NORMAL = new Type("NORMAL", 1);
            ATME = new Type("ATME", 2);
            NOTICE = new Type("NOTICE", 3);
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

    public ChannelLastMsg() {
        this.type = Type.NONE;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    public final void setType(@NotNull Type r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_last_msg_type", r2);
    }

    public final void updateType(boolean r1, boolean r2) {
        if (r1 == false) goto L5;
        Type r3 = Type.ATME;
    L4:
        setType(r3);
        return;
    L5:
        if (r2 == false) goto L8;
        r3 = Type.NOTICE;
        goto L4
    }
}
