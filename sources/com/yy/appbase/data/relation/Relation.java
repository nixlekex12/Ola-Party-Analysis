package com.yy.appbase.data.relation;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final enum Relation extends Enum<Relation> {
    private static final /* synthetic */ Relation[] $VALUES = null;

    @NotNull
    public static final a Companion = null;
    public static final Relation FAN = null;
    public static final Relation FOLLOW = null;
    public static final Relation FRIEND = null;
    public static final Relation NONE = null;
    private final int value;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final Relation a(int r2) {
            if (r2 == 1) goto L12;
            if (r2 == 2) goto L15;
            if (r2 == 3) goto L14;
            return Relation.NONE;
        L14:
            return Relation.FRIEND;
        L15:
            return Relation.FAN;
        L12:
            return Relation.FOLLOW;
        }
    }

    private static final /* synthetic */ Relation[] $values() {
        return new Relation[]{NONE, FOLLOW, FAN, FRIEND};
    }

    static {
        NONE = new Relation("NONE", 0, 0);
        FOLLOW = new Relation("FOLLOW", 1, 1);
        FAN = new Relation("FAN", 2, 2);
        FRIEND = new Relation("FRIEND", 3, 3);
        $VALUES = $values();
        Companion = new a(null);
    }

    private Relation(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Relation valueOf(String r1) {
        return (Relation) Enum.valueOf(Relation.class, r1);
    }

    public static Relation[] values() {
        return (Relation[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
