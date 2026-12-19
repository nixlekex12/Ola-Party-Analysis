package com.yy.hiyo.channel.base.bean;

import com.huawei.hms.android.HwBuildEx;

/* JADX INFO: loaded from: classes6.dex */
public final enum ToolsID extends Enum<ToolsID> {
    private static final /* synthetic */ ToolsID[] $VALUES = null;
    public static final ToolsID ATMOSPHERE = null;
    public static final ToolsID AUDIO_PK = null;
    public static final ToolsID BGM = null;
    public static final ToolsID CALCULATOR = null;
    public static final ToolsID CALL = null;
    public static final ToolsID CAMERA = null;
    public static final ToolsID CHANGE_SEAT = null;
    public static final ToolsID CHANNEL_ACTIVITY = null;
    public static final ToolsID DIY_PUSH = null;
    public static final ToolsID FACE = null;
    public static final ToolsID FAMILY_CALL = null;
    public static final ToolsID FAMILY_PARTY_NOTIFY = null;
    public static final ToolsID FLIP = null;
    public static final ToolsID FLOAT_WIN = null;
    public static final ToolsID GAME_CARD = null;
    public static final ToolsID GAME_RANK = null;
    public static final ToolsID IM_PANEL = null;
    public static final ToolsID INCOME = null;
    public static final ToolsID KTV = null;
    public static final ToolsID LIGHTING = null;
    public static final ToolsID LIKE = null;
    public static final ToolsID LOCK = null;
    public static final ToolsID MASK = null;
    public static final ToolsID MIRROR = null;
    public static final ToolsID MULTI_VIDEO = null;
    public static final ToolsID MULTI_VOICE = null;
    public static final ToolsID NONE = null;
    public static final ToolsID PAID_LIVE = null;
    public static final ToolsID PARTY_ENTRY = null;
    public static final ToolsID PHOTO = null;
    public static final ToolsID PK = null;
    public static final ToolsID PluginTools = null;
    public static final ToolsID RADIO_DEBUG = null;
    public static final ToolsID ROBOT = null;
    public static final ToolsID SCREENSHOT = null;
    public static final ToolsID SCREEN_LIVE = null;
    public static final ToolsID SCREEN_RECORD = null;
    public static final ToolsID SHARE_FAMILY = null;
    public static final ToolsID SHARE_ROOM = null;
    public static final ToolsID SING_VIDEO = null;
    public static final ToolsID SOUND = null;
    public static final ToolsID STICKER = null;
    public static final ToolsID TABLE = null;
    public static final ToolsID TEAMUP_CODE = null;
    public static final ToolsID THEME_ROOM = null;
    public static final ToolsID TurnTable = null;
    public static final ToolsID VIDEO_PK = null;
    public static final ToolsID VIDEO_QUALITY = null;
    public static final ToolsID VIDEO_VIEW_DEBUG = null;
    public static final ToolsID WAITING_SEAT = null;
    private final int id;

    private static final /* synthetic */ ToolsID[] $values() {
        return new ToolsID[]{NONE, PK, AUDIO_PK, CALCULATOR, CAMERA, THEME_ROOM, PHOTO, BGM, ROBOT, FAMILY_CALL, LIKE, TABLE, DIY_PUSH, FACE, MIRROR, FLIP, MASK, SING_VIDEO, SOUND, KTV, VIDEO_PK, VIDEO_QUALITY, STICKER, CALL, INCOME, SHARE_ROOM, PARTY_ENTRY, RADIO_DEBUG, MULTI_VIDEO, MULTI_VOICE, LOCK, LIGHTING, SCREEN_RECORD, ATMOSPHERE, FAMILY_PARTY_NOTIFY, GAME_CARD, CHANNEL_ACTIVITY, FLOAT_WIN, SCREENSHOT, TEAMUP_CODE, GAME_RANK, SCREEN_LIVE, TurnTable, CHANGE_SEAT, WAITING_SEAT, PAID_LIVE, SHARE_FAMILY, VIDEO_VIEW_DEBUG, IM_PANEL, PluginTools};
    }

    static {
        NONE = new ToolsID("NONE", 0, -1);
        PK = new ToolsID("PK", 1, 1);
        AUDIO_PK = new ToolsID("AUDIO_PK", 2, 2);
        CALCULATOR = new ToolsID("CALCULATOR", 3, 3);
        CAMERA = new ToolsID("CAMERA", 4, 4);
        THEME_ROOM = new ToolsID("THEME_ROOM", 5, 5);
        PHOTO = new ToolsID("PHOTO", 6, 6);
        BGM = new ToolsID("BGM", 7, 7);
        ROBOT = new ToolsID("ROBOT", 8, 8);
        FAMILY_CALL = new ToolsID("FAMILY_CALL", 9, 9);
        LIKE = new ToolsID("LIKE", 10, 10);
        TABLE = new ToolsID("TABLE", 11, 11);
        DIY_PUSH = new ToolsID("DIY_PUSH", 12, 12);
        FACE = new ToolsID("FACE", 13, 13);
        MIRROR = new ToolsID("MIRROR", 14, 14);
        FLIP = new ToolsID("FLIP", 15, 15);
        MASK = new ToolsID("MASK", 16, 16);
        SING_VIDEO = new ToolsID("SING_VIDEO", 17, 17);
        SOUND = new ToolsID("SOUND", 18, 18);
        KTV = new ToolsID("KTV", 19, 19);
        VIDEO_PK = new ToolsID("VIDEO_PK", 20, 20);
        VIDEO_QUALITY = new ToolsID("VIDEO_QUALITY", 21, 21);
        STICKER = new ToolsID("STICKER", 22, 22);
        CALL = new ToolsID("CALL", 23, 23);
        INCOME = new ToolsID("INCOME", 24, 24);
        SHARE_ROOM = new ToolsID("SHARE_ROOM", 25, 25);
        PARTY_ENTRY = new ToolsID("PARTY_ENTRY", 26, 26);
        RADIO_DEBUG = new ToolsID("RADIO_DEBUG", 27, 27);
        MULTI_VIDEO = new ToolsID("MULTI_VIDEO", 28, 28);
        MULTI_VOICE = new ToolsID("MULTI_VOICE", 29, 29);
        LOCK = new ToolsID("LOCK", 30, 30);
        LIGHTING = new ToolsID("LIGHTING", 31, 31);
        SCREEN_RECORD = new ToolsID("SCREEN_RECORD", 32, 32);
        ATMOSPHERE = new ToolsID("ATMOSPHERE", 33, 34);
        FAMILY_PARTY_NOTIFY = new ToolsID("FAMILY_PARTY_NOTIFY", 34, 35);
        GAME_CARD = new ToolsID("GAME_CARD", 35, 36);
        CHANNEL_ACTIVITY = new ToolsID("CHANNEL_ACTIVITY", 36, 37);
        FLOAT_WIN = new ToolsID("FLOAT_WIN", 37, 38);
        SCREENSHOT = new ToolsID("SCREENSHOT", 38, 39);
        TEAMUP_CODE = new ToolsID("TEAMUP_CODE", 39, 40);
        GAME_RANK = new ToolsID("GAME_RANK", 40, 41);
        SCREEN_LIVE = new ToolsID("SCREEN_LIVE", 41, 42);
        TurnTable = new ToolsID("TurnTable", 42, 43);
        CHANGE_SEAT = new ToolsID("CHANGE_SEAT", 43, 44);
        WAITING_SEAT = new ToolsID("WAITING_SEAT", 44, 45);
        PAID_LIVE = new ToolsID("PAID_LIVE", 45, 46);
        SHARE_FAMILY = new ToolsID("SHARE_FAMILY", 46, 47);
        VIDEO_VIEW_DEBUG = new ToolsID("VIDEO_VIEW_DEBUG", 47, 48);
        IM_PANEL = new ToolsID("IM_PANEL", 48, 49);
        PluginTools = new ToolsID("PluginTools", 49, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        $VALUES = $values();
    }

    private ToolsID(String r1, int r2, int r3) {
        super(r1, r2);
        this.id = r3;
    }

    public static ToolsID valueOf(String r1) {
        return (ToolsID) Enum.valueOf(ToolsID.class, r1);
    }

    public static ToolsID[] values() {
        return (ToolsID[]) $VALUES.clone();
    }

    public final int getId() {
        return this.id;
    }
}
