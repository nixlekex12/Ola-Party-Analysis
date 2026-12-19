package com.hiyo.hgimage;

/* JADX INFO: loaded from: classes.dex */
public final enum HGImageModuleDef extends Enum<HGImageModuleDef> {
    private static final /* synthetic */ HGImageModuleDef[] $VALUES = null;
    public static final HGImageModuleDef GIF = null;
    public static final HGImageModuleDef GRACE = null;
    public static final HGImageModuleDef HEIF = null;
    public static final HGImageModuleDef WEBP_ANIM = null;

    private static final /* synthetic */ HGImageModuleDef[] $values() {
        return new HGImageModuleDef[]{WEBP_ANIM, HEIF, GIF, GRACE};
    }

    static {
        WEBP_ANIM = new HGImageModuleDef("WEBP_ANIM", 0);
        HEIF = new HGImageModuleDef("HEIF", 1);
        GIF = new HGImageModuleDef("GIF", 2);
        GRACE = new HGImageModuleDef("GRACE", 3);
        $VALUES = $values();
    }

    private HGImageModuleDef(String r1, int r2) {
        super(r1, r2);
    }

    public static HGImageModuleDef valueOf(String r1) {
        return (HGImageModuleDef) Enum.valueOf(HGImageModuleDef.class, r1);
    }

    public static HGImageModuleDef[] values() {
        return (HGImageModuleDef[]) $VALUES.clone();
    }
}
