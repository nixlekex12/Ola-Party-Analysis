package com.yy.hiyo.wallet.base.floatplay;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final enum FloatPlayType extends Enum<FloatPlayType> {
    private static final /* synthetic */ FloatPlayType[] $VALUES = null;

    @NotNull
    public static final a Companion = null;
    public static final FloatPlayType GAME = null;
    public static final FloatPlayType GAME_WINDOW = null;
    public static final FloatPlayType UNKNOWN = null;
    public static final FloatPlayType Web = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FloatPlayType a(int r2) {
            if (r2 == 1) goto L12;
            if (r2 == 2) goto L15;
            if (r2 == 3) goto L14;
            return FloatPlayType.UNKNOWN;
        L14:
            return FloatPlayType.GAME_WINDOW;
        L15:
            return FloatPlayType.Web;
        L12:
            return FloatPlayType.GAME;
        }
    }

    private static final /* synthetic */ FloatPlayType[] $values() {
        return new FloatPlayType[]{UNKNOWN, GAME, Web, GAME_WINDOW};
    }

    static {
        UNKNOWN = new FloatPlayType(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0);
        GAME = new FloatPlayType("GAME", 1);
        Web = new FloatPlayType("Web", 2);
        GAME_WINDOW = new FloatPlayType("GAME_WINDOW", 3);
        $VALUES = $values();
        Companion = new a(null);
    }

    private FloatPlayType(String r1, int r2) {
        super(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final FloatPlayType from(int r1) {
        return Companion.a(r1);
    }

    public static FloatPlayType valueOf(String r1) {
        return (FloatPlayType) Enum.valueOf(FloatPlayType.class, r1);
    }

    public static FloatPlayType[] values() {
        return (FloatPlayType[]) $VALUES.clone();
    }
}
