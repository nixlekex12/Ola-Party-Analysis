package com.yy.hiyo.channel.module.recommend.mixmodule;

import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final enum TabType extends Enum<TabType> {
    private static final /* synthetic */ TabType[] $VALUES = null;
    public static final TabType HISTORY = null;
    public static final TabType KTV_WORKS = null;
    public static final TabType MY_CHANNEL = null;

    @NotNull
    private final String title;

    private static final /* synthetic */ TabType[] $values() {
        return new TabType[]{MY_CHANNEL, HISTORY, KTV_WORKS};
    }

    static {
        String r1 = x0.k(R.string.title_my_groups);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.title_my_groups)");
        MY_CHANNEL = new TabType("MY_CHANNEL", 0, r1);
        String r2 = x0.k(R.string.title_voice_room_history_title);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.title_voice_room_history_title)");
        HISTORY = new TabType("HISTORY", 1, r2);
        String r3 = x0.k(R.string.ktv_works_title);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.ktv_works_title)");
        KTV_WORKS = new TabType("KTV_WORKS", 2, r3);
        $VALUES = $values();
    }

    private TabType(String r1, int r2, String r3) {
        super(r1, r2);
        this.title = r3;
    }

    public static TabType valueOf(String r1) {
        return (TabType) Enum.valueOf(TabType.class, r1);
    }

    public static TabType[] values() {
        return (TabType[]) $VALUES.clone();
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }
}
