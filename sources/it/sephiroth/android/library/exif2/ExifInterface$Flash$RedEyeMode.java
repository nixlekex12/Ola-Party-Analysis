package it.sephiroth.android.library.exif2;

/* JADX INFO: loaded from: classes10.dex */
public final enum ExifInterface$Flash$RedEyeMode extends Enum<ExifInterface$Flash$RedEyeMode> {
    private static final /* synthetic */ ExifInterface$Flash$RedEyeMode[] $VALUES = null;
    public static final ExifInterface$Flash$RedEyeMode NONE = null;
    public static final ExifInterface$Flash$RedEyeMode SUPPORTED = null;

    static {
        ExifInterface$Flash$RedEyeMode r0 = new ExifInterface$Flash$RedEyeMode("NONE", 0);
        NONE = r0;
        ExifInterface$Flash$RedEyeMode r1 = new ExifInterface$Flash$RedEyeMode("SUPPORTED", 1);
        SUPPORTED = r1;
        $VALUES = new ExifInterface$Flash$RedEyeMode[]{r0, r1};
    }

    private ExifInterface$Flash$RedEyeMode(String r1, int r2) {
        super(r1, r2);
    }

    public static ExifInterface$Flash$RedEyeMode valueOf(String r1) {
        return (ExifInterface$Flash$RedEyeMode) Enum.valueOf(ExifInterface$Flash$RedEyeMode.class, r1);
    }

    public static ExifInterface$Flash$RedEyeMode[] values() {
        return (ExifInterface$Flash$RedEyeMode[]) $VALUES.clone();
    }
}
