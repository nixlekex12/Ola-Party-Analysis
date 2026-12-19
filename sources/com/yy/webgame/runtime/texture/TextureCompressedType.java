package com.yy.webgame.runtime.texture;

/* JADX INFO: loaded from: classes10.dex */
public final enum TextureCompressedType extends Enum<TextureCompressedType> {
    private static final /* synthetic */ TextureCompressedType[] $VALUES = null;
    public static final TextureCompressedType ASTC = null;
    public static final TextureCompressedType DEFAULT = null;
    public static final TextureCompressedType NONE = null;
    private final int value;

    static {
        TextureCompressedType r0 = new TextureCompressedType("DEFAULT", 0, -2);
        DEFAULT = r0;
        TextureCompressedType r1 = new TextureCompressedType("NONE", 1, -1);
        NONE = r1;
        TextureCompressedType r3 = new TextureCompressedType("ASTC", 2, 0);
        ASTC = r3;
        $VALUES = new TextureCompressedType[]{r0, r1, r3};
    }

    private TextureCompressedType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TextureCompressedType valueOf(String r1) {
        return (TextureCompressedType) Enum.valueOf(TextureCompressedType.class, r1);
    }

    public static TextureCompressedType[] values() {
        return (TextureCompressedType[]) $VALUES.clone();
    }

    public int getValue() {
        return this.value;
    }
}
