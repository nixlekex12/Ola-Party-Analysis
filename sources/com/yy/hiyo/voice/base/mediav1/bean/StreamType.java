package com.yy.hiyo.voice.base.mediav1.bean;

/* JADX INFO: loaded from: classes9.dex */
public final enum StreamType extends Enum<StreamType> {
    private static final /* synthetic */ StreamType[] $VALUES = null;
    public static final StreamType STREAM_TYPE_CDN = null;
    public static final StreamType STREAM_TYPE_RTC = null;

    private static final /* synthetic */ StreamType[] $values() {
        return new StreamType[]{STREAM_TYPE_RTC, STREAM_TYPE_CDN};
    }

    static {
        STREAM_TYPE_RTC = new StreamType("STREAM_TYPE_RTC", 0);
        STREAM_TYPE_CDN = new StreamType("STREAM_TYPE_CDN", 1);
        $VALUES = $values();
    }

    private StreamType(String r1, int r2) {
        super(r1, r2);
    }

    public static StreamType valueOf(String r1) {
        return (StreamType) Enum.valueOf(StreamType.class, r1);
    }

    public static StreamType[] values() {
        return (StreamType[]) $VALUES.clone();
    }
}
