package com.yy.hiyo.voice.base.mediav1.bean;

/* JADX INFO: loaded from: classes9.dex */
public final enum MediaRoomType extends Enum<MediaRoomType> {
    private static final /* synthetic */ MediaRoomType[] $VALUES = null;
    public static final MediaRoomType PureChatRoom = null;
    public static final MediaRoomType VoiceRoom = null;

    private static final /* synthetic */ MediaRoomType[] $values() {
        return new MediaRoomType[]{PureChatRoom, VoiceRoom};
    }

    static {
        PureChatRoom = new MediaRoomType("PureChatRoom", 0);
        VoiceRoom = new MediaRoomType("VoiceRoom", 1);
        $VALUES = $values();
    }

    private MediaRoomType(String r1, int r2) {
        super(r1, r2);
    }

    public static MediaRoomType valueOf(String r1) {
        return (MediaRoomType) Enum.valueOf(MediaRoomType.class, r1);
    }

    public static MediaRoomType[] values() {
        return (MediaRoomType[]) $VALUES.clone();
    }
}
