package com.yy.appbase.abtest;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final enum ABType extends Enum<ABType> {
    private static final /* synthetic */ ABType[] $VALUES = null;

    @NotNull
    public static final a Companion = null;
    public static final ABType LOCAL = null;
    public static final ABType NEW = null;
    public static final ABType NONE = null;
    public static final ABType OLD = null;
    private final int value;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final ABType a(int r3) {
            ABType r0 = ABType.OLD;
            if (r3 == ABType.access$getValue$p(r0)) goto L13;
            ABType r1 = ABType.NEW;
            if (r3 == ABType.access$getValue$p(r1)) goto L14;
            ABType r2 = ABType.LOCAL;
            if (r3 != ABType.access$getValue$p(r2)) goto L12;
            return r2;
        L12:
            return ABType.NONE;
        L14:
            return r1;
        L13:
            return r0;
        }
    }

    private static final /* synthetic */ ABType[] $values() {
        return new ABType[]{NONE, OLD, NEW, LOCAL};
    }

    static {
        NONE = new ABType("NONE", 0, 0);
        OLD = new ABType("OLD", 1, 1);
        NEW = new ABType("NEW", 2, 2);
        LOCAL = new ABType("LOCAL", 3, 100);
        $VALUES = $values();
        Companion = new a(null);
    }

    private ABType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static final /* synthetic */ int access$getValue$p(ABType r0) {
        return r0.value;
    }

    @JvmStatic
    @NotNull
    public static final ABType of(int r1) {
        return Companion.a(r1);
    }

    public static ABType valueOf(String r1) {
        return (ABType) Enum.valueOf(ABType.class, r1);
    }

    public static ABType[] values() {
        return (ABType[]) $VALUES.clone();
    }

    public final int value() {
        return this.value;
    }
}
