package com.yy.voice.debug;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final enum MediaDebugInfoKey extends Enum<MediaDebugInfoKey> {
    private static final /* synthetic */ MediaDebugInfoKey[] $VALUES = null;
    public static final MediaDebugInfoKey CODEC_TYPE = null;
    public static final MediaDebugInfoKey CONFIG_ENCODE_RATE = null;
    public static final MediaDebugInfoKey CONFIG_FRAME_RATE = null;
    public static final MediaDebugInfoKey CONFIG_RESOLUTION = null;
    public static final MediaDebugInfoKey DECODE_RATE = null;
    public static final MediaDebugInfoKey DECODE_TYPE = null;
    public static final MediaDebugInfoKey ENCODE_RATE = null;
    public static final MediaDebugInfoKey ENCODE_RESOLUTION = null;
    public static final MediaDebugInfoKey ENCODE_TYPE = null;
    public static final MediaDebugInfoKey FRAME_RATE = null;
    public static final MediaDebugInfoKey IDENTITY = null;
    public static final MediaDebugInfoKey NICK = null;
    public static final MediaDebugInfoKey RESOLUTION = null;
    public static final MediaDebugInfoKey SEND_ENCODE_RATE = null;
    public static final MediaDebugInfoKey SEND_FRAME_RATE = null;
    public static final MediaDebugInfoKey STREAM_DEFINITION = null;
    public static final MediaDebugInfoKey STREAM_RESOLUTION = null;
    public static final MediaDebugInfoKey STREAM_TYPE = null;
    public static final MediaDebugInfoKey STREAM_URL = null;
    public static final MediaDebugInfoKey UID = null;
    public static final MediaDebugInfoKey VALUE = null;

    @NotNull
    private final String keyName;

    private static final /* synthetic */ MediaDebugInfoKey[] $values() {
        return new MediaDebugInfoKey[]{IDENTITY, UID, NICK, RESOLUTION, CONFIG_RESOLUTION, ENCODE_RESOLUTION, STREAM_RESOLUTION, CONFIG_ENCODE_RATE, SEND_ENCODE_RATE, ENCODE_RATE, DECODE_RATE, CONFIG_FRAME_RATE, SEND_FRAME_RATE, FRAME_RATE, ENCODE_TYPE, DECODE_TYPE, CODEC_TYPE, STREAM_TYPE, STREAM_URL, STREAM_DEFINITION, VALUE};
    }

    static {
        IDENTITY = new MediaDebugInfoKey("IDENTITY", 0, "Identity");
        UID = new MediaDebugInfoKey("UID", 1, "Uid");
        NICK = new MediaDebugInfoKey("NICK", 2, "Nick");
        RESOLUTION = new MediaDebugInfoKey("RESOLUTION", 3, "分辨率");
        CONFIG_RESOLUTION = new MediaDebugInfoKey("CONFIG_RESOLUTION", 4, "配置分辨率");
        ENCODE_RESOLUTION = new MediaDebugInfoKey("ENCODE_RESOLUTION", 5, "编码分辨率");
        STREAM_RESOLUTION = new MediaDebugInfoKey("STREAM_RESOLUTION", 6, "流分辨率");
        CONFIG_ENCODE_RATE = new MediaDebugInfoKey("CONFIG_ENCODE_RATE", 7, "配置编码码率");
        SEND_ENCODE_RATE = new MediaDebugInfoKey("SEND_ENCODE_RATE", 8, "发送编码码率");
        ENCODE_RATE = new MediaDebugInfoKey("ENCODE_RATE", 9, "编码码率");
        DECODE_RATE = new MediaDebugInfoKey("DECODE_RATE", 10, "解码码率");
        CONFIG_FRAME_RATE = new MediaDebugInfoKey("CONFIG_FRAME_RATE", 11, "配置帧率");
        SEND_FRAME_RATE = new MediaDebugInfoKey("SEND_FRAME_RATE", 12, "发送帧率");
        FRAME_RATE = new MediaDebugInfoKey("FRAME_RATE", 13, "帧率");
        ENCODE_TYPE = new MediaDebugInfoKey("ENCODE_TYPE", 14, "编码方式");
        DECODE_TYPE = new MediaDebugInfoKey("DECODE_TYPE", 15, "解码方式");
        CODEC_TYPE = new MediaDebugInfoKey("CODEC_TYPE", 16, "编解码格式");
        STREAM_TYPE = new MediaDebugInfoKey("STREAM_TYPE", 17, "流类型");
        STREAM_URL = new MediaDebugInfoKey("STREAM_URL", 18, "流地址");
        STREAM_DEFINITION = new MediaDebugInfoKey("STREAM_DEFINITION", 19, "流清晰度");
        VALUE = new MediaDebugInfoKey("VALUE", 20, "值");
        $VALUES = $values();
    }

    private MediaDebugInfoKey(String r1, int r2, String r3) {
        super(r1, r2);
        this.keyName = r3;
    }

    public static MediaDebugInfoKey valueOf(String r1) {
        return (MediaDebugInfoKey) Enum.valueOf(MediaDebugInfoKey.class, r1);
    }

    public static MediaDebugInfoKey[] values() {
        return (MediaDebugInfoKey[]) $VALUES.clone();
    }

    @NotNull
    public final String getKeyName() {
        return this.keyName;
    }
}
