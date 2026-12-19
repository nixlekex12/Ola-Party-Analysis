package it.sephiroth.android.library.exif2;

/* JADX INFO: loaded from: classes10.dex */
public final enum ExifInterface$Flash$StrobeLightDetection extends Enum<ExifInterface$Flash$StrobeLightDetection> {
    private static final /* synthetic */ ExifInterface$Flash$StrobeLightDetection[] $VALUES = null;
    public static final ExifInterface$Flash$StrobeLightDetection LIGHT_DETECTED = null;
    public static final ExifInterface$Flash$StrobeLightDetection LIGHT_NOT_DETECTED = null;
    public static final ExifInterface$Flash$StrobeLightDetection NO_DETECTION = null;
    public static final ExifInterface$Flash$StrobeLightDetection RESERVED = null;

    static {
        ExifInterface$Flash$StrobeLightDetection r0 = new ExifInterface$Flash$StrobeLightDetection("NO_DETECTION", 0);
        NO_DETECTION = r0;
        ExifInterface$Flash$StrobeLightDetection r1 = new ExifInterface$Flash$StrobeLightDetection("RESERVED", 1);
        RESERVED = r1;
        ExifInterface$Flash$StrobeLightDetection r3 = new ExifInterface$Flash$StrobeLightDetection("LIGHT_NOT_DETECTED", 2);
        LIGHT_NOT_DETECTED = r3;
        ExifInterface$Flash$StrobeLightDetection r5 = new ExifInterface$Flash$StrobeLightDetection("LIGHT_DETECTED", 3);
        LIGHT_DETECTED = r5;
        $VALUES = new ExifInterface$Flash$StrobeLightDetection[]{r0, r1, r3, r5};
    }

    private ExifInterface$Flash$StrobeLightDetection(String r1, int r2) {
        super(r1, r2);
    }

    public static ExifInterface$Flash$StrobeLightDetection valueOf(String r1) {
        return (ExifInterface$Flash$StrobeLightDetection) Enum.valueOf(ExifInterface$Flash$StrobeLightDetection.class, r1);
    }

    public static ExifInterface$Flash$StrobeLightDetection[] values() {
        return (ExifInterface$Flash$StrobeLightDetection[]) $VALUES.clone();
    }
}
