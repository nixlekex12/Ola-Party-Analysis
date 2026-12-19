package com.hago.android.discover.data;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final enum DiscoverRankListType extends Enum<DiscoverRankListType> {
    private static final /* synthetic */ DiscoverRankListType[] $VALUES = null;

    @NotNull
    public static final a Companion = null;
    public static final DiscoverRankListType GAME = null;
    public static final DiscoverRankListType KTV = null;
    public static final DiscoverRankListType NONE = null;
    public static final DiscoverRankListType PARTY = null;
    public static final DiscoverRankListType RankTypeActivity = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private static final /* synthetic */ DiscoverRankListType[] $values() {
        return new DiscoverRankListType[]{NONE, GAME, PARTY, KTV, RankTypeActivity};
    }

    static {
        NONE = new DiscoverRankListType("NONE", 0);
        GAME = new DiscoverRankListType("GAME", 1);
        PARTY = new DiscoverRankListType("PARTY", 2);
        KTV = new DiscoverRankListType("KTV", 3);
        RankTypeActivity = new DiscoverRankListType("RankTypeActivity", 4);
        $VALUES = $values();
        Companion = new a(null);
    }

    private DiscoverRankListType(String r1, int r2) {
        super(r1, r2);
    }

    public static DiscoverRankListType valueOf(String r1) {
        return (DiscoverRankListType) Enum.valueOf(DiscoverRankListType.class, r1);
    }

    public static DiscoverRankListType[] values() {
        return (DiscoverRankListType[]) $VALUES.clone();
    }
}
