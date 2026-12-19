package com.yy.hiyo.tools.revenue.roomnotify;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ihago.money.api.floatingmsg.StyleType;
import net.ihago.money.api.roomnotify.FloatingMsgType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final enum UiType extends Enum<UiType> {
    private static final /* synthetic */ UiType[] $VALUES = null;

    @NotNull
    public static final a Companion = null;
    public static final UiType FAMILY = null;
    public static final UiType RANK = null;
    private final int value;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a(int r2) {
            if (r2 != FloatingMsgType.kFloatingMsgRank.getValue()) goto L6;
            return UiType.RANK.getValue();
        L6:
            return StyleType.StyleSendGift.getValue();
        }
    }

    private static final /* synthetic */ UiType[] $values() {
        return new UiType[]{RANK, FAMILY};
    }

    static {
        RANK = new UiType("RANK", 0, 1001);
        FAMILY = new UiType("FAMILY", 1, 1002);
        $VALUES = $values();
        Companion = new a(null);
    }

    private UiType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static UiType valueOf(String r1) {
        return (UiType) Enum.valueOf(UiType.class, r1);
    }

    public static UiType[] values() {
        return (UiType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
