package com.yy.hiyo.im.base;

/* JADX INFO: loaded from: classes8.dex */
public final enum ImFileType extends Enum<ImFileType> {
    private static final /* synthetic */ ImFileType[] $VALUES = null;
    public static final ImFileType Audio = null;
    public static final ImFileType Image = null;
    public static final ImFileType Video = null;

    static {
        ImFileType r0 = new ImFileType("Image", 0);
        Image = r0;
        ImFileType r1 = new ImFileType("Audio", 1);
        Audio = r1;
        ImFileType r3 = new ImFileType("Video", 2);
        Video = r3;
        $VALUES = new ImFileType[]{r0, r1, r3};
    }

    private ImFileType(String r1, int r2) {
        super(r1, r2);
    }

    public static ImFileType valueOf(String r1) {
        return (ImFileType) Enum.valueOf(ImFileType.class, r1);
    }

    public static ImFileType[] values() {
        return (ImFileType[]) $VALUES.clone();
    }
}
