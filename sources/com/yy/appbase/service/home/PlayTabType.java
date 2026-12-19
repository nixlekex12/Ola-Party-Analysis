package com.yy.appbase.service.home;

import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final enum PlayTabType extends Enum<PlayTabType> {
    private static final /* synthetic */ PlayTabType[] $VALUES = null;

    @NotNull
    public static final a Companion = null;
    public static final PlayTabType GAME = null;
    public static final PlayTabType LIVE = null;
    public static final PlayTabType NONE = null;
    public static final PlayTabType PARTY = null;
    public static final PlayTabType TODAY = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final PlayTabType a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "name");
            Locale r0 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(r0, "ENGLISH");
            String r4 = r3.toLowerCase(r0);
            Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).toLowerCase(locale)");
            switch(r4.hashCode()) {
                case 3165170: goto L18;
                case 3322092: goto L14;
                case 106437350: goto L10;
                case 110534465: goto L6;
                default: goto L22;
            };
        L6:
            if (r4.equals("today") == false) goto L22;
            return PlayTabType.TODAY;
        L10:
            if (r4.equals("party") == false) goto L22;
            return PlayTabType.PARTY;
        L14:
            if (r4.equals("live") == false) goto L22;
            return PlayTabType.LIVE;
        L18:
            if (r4.equals("game") == false) goto L22;
            return PlayTabType.GAME;
        L22:
            return PlayTabType.NONE;
        }
    }

    private static final /* synthetic */ PlayTabType[] $values() {
        return new PlayTabType[]{NONE, TODAY, PARTY, LIVE, GAME};
    }

    static {
        NONE = new PlayTabType("NONE", 0);
        TODAY = new PlayTabType("TODAY", 1);
        PARTY = new PlayTabType("PARTY", 2);
        LIVE = new PlayTabType("LIVE", 3);
        GAME = new PlayTabType("GAME", 4);
        $VALUES = $values();
        Companion = new a(null);
    }

    private PlayTabType(String r1, int r2) {
        super(r1, r2);
    }

    public static PlayTabType valueOf(String r1) {
        return (PlayTabType) Enum.valueOf(PlayTabType.class, r1);
    }

    public static PlayTabType[] values() {
        return (PlayTabType[]) $VALUES.clone();
    }
}
