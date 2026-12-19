package com.yy.hiyo.wallet.base;

/* JADX INFO: loaded from: classes9.dex */
public final enum GiftChannel extends Enum<GiftChannel> {
    private static final /* synthetic */ GiftChannel[] $VALUES = null;
    public static final GiftChannel AUDIO_PK_CHANNEL = null;
    public static final GiftChannel CELEBRATE_CHANNEL = null;
    public static final GiftChannel CHESS_GAME_ROOM_USED_CHANNEL = null;
    public static final GiftChannel GAME_MLDZZ_ANDROID = null;
    public static final GiftChannel HAGO_GAME_KINGDOM_ANDROID = null;
    public static final GiftChannel IM_GIFT_CHANNEL = null;
    public static final GiftChannel IM_GIFT_CHANNEL_OLD = null;
    public static final GiftChannel KTV_ROOM_USED_CHANNEL = null;
    public static final GiftChannel MULTI_VIDEO_CHANNEL = null;
    public static final GiftChannel PARTY_3D_CHANNEL = null;
    public static final GiftChannel PICK_ME_ROOM_USED_CHANNEL = null;
    public static final GiftChannel RADIO_ROOM_USED_CHANNEL = null;
    public static final GiftChannel RADIO_VIDEO_USED_CHANNEL = null;
    public static final GiftChannel SHASHAXINGDONGDUI_XIUCHANG_ANDROID = null;
    public static final GiftChannel SHASHAXINGDONGDUI_YUYINFANG_ANDROID = null;
    public static final GiftChannel SHASHAZUQIUDUI_XIUCHANG_ANDROID = null;
    public static final GiftChannel SHASHAZUQIUDUI_YUYINFANG_ANDROID = null;
    public static final GiftChannel USER_ALL_CHANNEL = null;
    public static final GiftChannel VIDEO_PK_CHANNEL = null;
    public static final GiftChannel VOICE_GAME_ROOM_USED_CHANNEL = null;
    public static final GiftChannel VOICE_ROOM_USED_CHANNEL = null;
    private final int channel;

    private static final /* synthetic */ GiftChannel[] $values() {
        return new GiftChannel[]{VOICE_ROOM_USED_CHANNEL, VOICE_GAME_ROOM_USED_CHANNEL, CHESS_GAME_ROOM_USED_CHANNEL, IM_GIFT_CHANNEL_OLD, KTV_ROOM_USED_CHANNEL, PICK_ME_ROOM_USED_CHANNEL, RADIO_ROOM_USED_CHANNEL, RADIO_VIDEO_USED_CHANNEL, MULTI_VIDEO_CHANNEL, VIDEO_PK_CHANNEL, AUDIO_PK_CHANNEL, USER_ALL_CHANNEL, PARTY_3D_CHANNEL, CELEBRATE_CHANNEL, HAGO_GAME_KINGDOM_ANDROID, GAME_MLDZZ_ANDROID, SHASHAXINGDONGDUI_YUYINFANG_ANDROID, SHASHAZUQIUDUI_YUYINFANG_ANDROID, SHASHAXINGDONGDUI_XIUCHANG_ANDROID, SHASHAZUQIUDUI_XIUCHANG_ANDROID, IM_GIFT_CHANNEL};
    }

    static {
        VOICE_ROOM_USED_CHANNEL = new GiftChannel("VOICE_ROOM_USED_CHANNEL", 0, 1855);
        VOICE_GAME_ROOM_USED_CHANNEL = new GiftChannel("VOICE_GAME_ROOM_USED_CHANNEL", 1, 1857);
        CHESS_GAME_ROOM_USED_CHANNEL = new GiftChannel("CHESS_GAME_ROOM_USED_CHANNEL", 2, 1867);
        IM_GIFT_CHANNEL_OLD = new GiftChannel("IM_GIFT_CHANNEL_OLD", 3, 1864);
        KTV_ROOM_USED_CHANNEL = new GiftChannel("KTV_ROOM_USED_CHANNEL", 4, 1870);
        PICK_ME_ROOM_USED_CHANNEL = new GiftChannel("PICK_ME_ROOM_USED_CHANNEL", 5, 1997);
        RADIO_ROOM_USED_CHANNEL = new GiftChannel("RADIO_ROOM_USED_CHANNEL", 6, 1874);
        RADIO_VIDEO_USED_CHANNEL = new GiftChannel("RADIO_VIDEO_USED_CHANNEL", 7, 1876);
        MULTI_VIDEO_CHANNEL = new GiftChannel("MULTI_VIDEO_CHANNEL", 8, 1897);
        VIDEO_PK_CHANNEL = new GiftChannel("VIDEO_PK_CHANNEL", 9, 1974);
        AUDIO_PK_CHANNEL = new GiftChannel("AUDIO_PK_CHANNEL", 10, 1972);
        USER_ALL_CHANNEL = new GiftChannel("USER_ALL_CHANNEL", 11, 10002);
        PARTY_3D_CHANNEL = new GiftChannel("PARTY_3D_CHANNEL", 12, 3000);
        CELEBRATE_CHANNEL = new GiftChannel("CELEBRATE_CHANNEL", 13, 2047);
        HAGO_GAME_KINGDOM_ANDROID = new GiftChannel("HAGO_GAME_KINGDOM_ANDROID", 14, 2049);
        GAME_MLDZZ_ANDROID = new GiftChannel("GAME_MLDZZ_ANDROID", 15, 2053);
        SHASHAXINGDONGDUI_YUYINFANG_ANDROID = new GiftChannel("SHASHAXINGDONGDUI_YUYINFANG_ANDROID", 16, 2059);
        SHASHAZUQIUDUI_YUYINFANG_ANDROID = new GiftChannel("SHASHAZUQIUDUI_YUYINFANG_ANDROID", 17, 2061);
        SHASHAXINGDONGDUI_XIUCHANG_ANDROID = new GiftChannel("SHASHAXINGDONGDUI_XIUCHANG_ANDROID", 18, 2055);
        SHASHAZUQIUDUI_XIUCHANG_ANDROID = new GiftChannel("SHASHAZUQIUDUI_XIUCHANG_ANDROID", 19, 2057);
        IM_GIFT_CHANNEL = new GiftChannel("IM_GIFT_CHANNEL", 20, 3026);
        $VALUES = $values();
    }

    private GiftChannel(String r1, int r2, int r3) {
        super(r1, r2);
        this.channel = r3;
        v.b.add(Integer.valueOf(r3));
    }

    public static GiftChannel valueOf(String r1) {
        return (GiftChannel) Enum.valueOf(GiftChannel.class, r1);
    }

    public static GiftChannel[] values() {
        return (GiftChannel[]) $VALUES.clone();
    }

    public final int getChannel() {
        return this.channel;
    }
}
