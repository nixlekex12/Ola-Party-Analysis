package com.yy.hiyo.channel.base;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final enum FirstEntType extends Enum<FirstEntType> {
    private static final /* synthetic */ FirstEntType[] $VALUES = null;
    public static final FirstEntType BIG_PROFILE_CARD = null;
    public static final FirstEntType BUY = null;
    public static final FirstEntType CREATE_CHANNEL = null;

    @NotNull
    public static final a Companion = null;
    public static final FirstEntType DDL = null;
    public static final FirstEntType DISCOVER_TAB = null;
    public static final FirstEntType DRESS_SAVE_GUIDE = null;
    public static final FirstEntType FAMILY = null;
    public static final FirstEntType FIND_CHANNEL = null;
    public static final FirstEntType FOLLOWING = null;
    public static final FirstEntType FRIENDS = null;
    public static final FirstEntType GAME = null;
    public static final FirstEntType GAME_DOWNLOAD_STORAGE = null;
    public static final FirstEntType GAME_HISTORY_PAGE = null;
    public static final FirstEntType GAME_TAB = null;
    public static final FirstEntType H5 = null;
    public static final FirstEntType HISTORY = null;
    public static final FirstEntType IM = null;
    public static final FirstEntType INSIDE_CHANNEL = null;
    public static final FirstEntType LIVE_TAB = null;
    public static final FirstEntType MATCH_GAME = null;
    public static final FirstEntType ME_PAGE = null;
    public static final FirstEntType MY_CHANNEL = null;
    public static final FirstEntType OTHER_ROOM_LIST = null;
    public static final FirstEntType PARTY_TAB = null;
    public static final FirstEntType PLAY_WITH_FRIENDS = null;
    public static final FirstEntType PUSH = null;
    public static final FirstEntType SEARCH = null;
    public static final FirstEntType SHARE = null;
    public static final FirstEntType SUB_WINDOW = null;
    public static final FirstEntType TODAY_TAB = null;
    public static final FirstEntType UNKNOWN = null;
    public static final FirstEntType V5_CHANNEL_LIST = null;
    private final int value;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FirstEntType a(int r7) {
            FirstEntType[] r0 = FirstEntType.values();
            int r1 = r0.length;
            int r3 = 0;
        L3:
            if (r3 >= r1) goto L11;
            FirstEntType r4 = r0[r3];
            if (r4.getValue() != r7) goto L7;
            boolean r5 = true;
        L8:
            if (r5 == true) goto L12;
            r3 = r3 + 1;
        L12:
            if (r4 == null) goto L14;
            return r4;
        L14:
            return FirstEntType.UNKNOWN;
        L7:
            r5 = false;
            goto L8
        L11:
            r4 = null;
            goto L12
        }
    }

    private static final /* synthetic */ FirstEntType[] $values() {
        return new FirstEntType[]{UNKNOWN, TODAY_TAB, GAME_TAB, PARTY_TAB, LIVE_TAB, FRIENDS, IM, CREATE_CHANNEL, H5, SUB_WINDOW, BIG_PROFILE_CARD, INSIDE_CHANNEL, SEARCH, FOLLOWING, HISTORY, MY_CHANNEL, FIND_CHANNEL, PUSH, SHARE, DDL, GAME, FAMILY, OTHER_ROOM_LIST, PLAY_WITH_FRIENDS, MATCH_GAME, V5_CHANNEL_LIST, DISCOVER_TAB, ME_PAGE, BUY, DRESS_SAVE_GUIDE, GAME_HISTORY_PAGE, GAME_DOWNLOAD_STORAGE};
    }

    static {
        UNKNOWN = new FirstEntType(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, -1);
        TODAY_TAB = new FirstEntType("TODAY_TAB", 1, 1);
        GAME_TAB = new FirstEntType("GAME_TAB", 2, 2);
        PARTY_TAB = new FirstEntType("PARTY_TAB", 3, 3);
        LIVE_TAB = new FirstEntType("LIVE_TAB", 4, 4);
        FRIENDS = new FirstEntType("FRIENDS", 5, 5);
        IM = new FirstEntType("IM", 6, 6);
        CREATE_CHANNEL = new FirstEntType("CREATE_CHANNEL", 7, 7);
        H5 = new FirstEntType("H5", 8, 8);
        SUB_WINDOW = new FirstEntType("SUB_WINDOW", 9, 9);
        BIG_PROFILE_CARD = new FirstEntType("BIG_PROFILE_CARD", 10, 10);
        INSIDE_CHANNEL = new FirstEntType("INSIDE_CHANNEL", 11, 11);
        SEARCH = new FirstEntType("SEARCH", 12, 12);
        FOLLOWING = new FirstEntType("FOLLOWING", 13, 13);
        HISTORY = new FirstEntType("HISTORY", 14, 14);
        MY_CHANNEL = new FirstEntType("MY_CHANNEL", 15, 15);
        FIND_CHANNEL = new FirstEntType("FIND_CHANNEL", 16, 16);
        PUSH = new FirstEntType("PUSH", 17, 18);
        SHARE = new FirstEntType("SHARE", 18, 19);
        DDL = new FirstEntType("DDL", 19, 20);
        GAME = new FirstEntType("GAME", 20, 24);
        FAMILY = new FirstEntType("FAMILY", 21, 25);
        OTHER_ROOM_LIST = new FirstEntType("OTHER_ROOM_LIST", 22, 26);
        PLAY_WITH_FRIENDS = new FirstEntType("PLAY_WITH_FRIENDS", 23, 27);
        MATCH_GAME = new FirstEntType("MATCH_GAME", 24, 28);
        V5_CHANNEL_LIST = new FirstEntType("V5_CHANNEL_LIST", 25, 29);
        DISCOVER_TAB = new FirstEntType("DISCOVER_TAB", 26, 30);
        ME_PAGE = new FirstEntType("ME_PAGE", 27, 31);
        BUY = new FirstEntType("BUY", 28, 32);
        DRESS_SAVE_GUIDE = new FirstEntType("DRESS_SAVE_GUIDE", 29, 33);
        GAME_HISTORY_PAGE = new FirstEntType("GAME_HISTORY_PAGE", 30, 34);
        GAME_DOWNLOAD_STORAGE = new FirstEntType("GAME_DOWNLOAD_STORAGE", 31, 35);
        $VALUES = $values();
        Companion = new a(null);
    }

    private FirstEntType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    @JvmStatic
    @NotNull
    public static final FirstEntType getByValue(int r1) {
        return Companion.a(r1);
    }

    public static FirstEntType valueOf(String r1) {
        return (FirstEntType) Enum.valueOf(FirstEntType.class, r1);
    }

    public static FirstEntType[] values() {
        return (FirstEntType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
