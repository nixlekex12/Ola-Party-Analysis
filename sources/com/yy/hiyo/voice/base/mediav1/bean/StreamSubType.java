package com.yy.hiyo.voice.base.mediav1.bean;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final enum StreamSubType extends Enum<StreamSubType> {
    private static final /* synthetic */ StreamSubType[] $VALUES = null;
    public static final StreamSubType STREAM_SUBTYPE_CDN_DASH = null;
    public static final StreamSubType STREAM_SUBTYPE_CDN_FLV = null;
    public static final StreamSubType STREAM_SUBTYPE_THUNDER_RAW = null;
    public static final StreamSubType STREAM_SUBTYPE_THUNDER_TRANS = null;
    public static final StreamSubType STREAM_SUBTYPE_UNKNOWN = null;

    @NotNull
    private final StreamType type;

    private static final /* synthetic */ StreamSubType[] $values() {
        return new StreamSubType[]{STREAM_SUBTYPE_UNKNOWN, STREAM_SUBTYPE_CDN_FLV, STREAM_SUBTYPE_CDN_DASH, STREAM_SUBTYPE_THUNDER_RAW, STREAM_SUBTYPE_THUNDER_TRANS};
    }

    static {
        StreamType r1 = StreamType.STREAM_TYPE_CDN;
        STREAM_SUBTYPE_UNKNOWN = new StreamSubType("STREAM_SUBTYPE_UNKNOWN", 0, r1);
        STREAM_SUBTYPE_CDN_FLV = new StreamSubType("STREAM_SUBTYPE_CDN_FLV", 1, r1);
        STREAM_SUBTYPE_CDN_DASH = new StreamSubType("STREAM_SUBTYPE_CDN_DASH", 2, r1);
        StreamType r2 = StreamType.STREAM_TYPE_RTC;
        STREAM_SUBTYPE_THUNDER_RAW = new StreamSubType("STREAM_SUBTYPE_THUNDER_RAW", 3, r2);
        STREAM_SUBTYPE_THUNDER_TRANS = new StreamSubType("STREAM_SUBTYPE_THUNDER_TRANS", 4, r2);
        $VALUES = $values();
    }

    private StreamSubType(String r1, int r2, StreamType r3) {
        super(r1, r2);
        this.type = r3;
    }

    public static StreamSubType valueOf(String r1) {
        return (StreamSubType) Enum.valueOf(StreamSubType.class, r1);
    }

    public static StreamSubType[] values() {
        return (StreamSubType[]) $VALUES.clone();
    }

    @NotNull
    public final StreamType getType() {
        return this.type;
    }
}
