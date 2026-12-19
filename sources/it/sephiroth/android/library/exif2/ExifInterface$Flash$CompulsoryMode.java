package it.sephiroth.android.library.exif2;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes10.dex */
public final enum ExifInterface$Flash$CompulsoryMode extends Enum<ExifInterface$Flash$CompulsoryMode> {
    private static final /* synthetic */ ExifInterface$Flash$CompulsoryMode[] $VALUES = null;
    public static final ExifInterface$Flash$CompulsoryMode AUTO = null;
    public static final ExifInterface$Flash$CompulsoryMode FIRING = null;
    public static final ExifInterface$Flash$CompulsoryMode SUPPRESSION = null;
    public static final ExifInterface$Flash$CompulsoryMode UNKNOWN = null;

    static {
        ExifInterface$Flash$CompulsoryMode r0 = new ExifInterface$Flash$CompulsoryMode(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0);
        UNKNOWN = r0;
        ExifInterface$Flash$CompulsoryMode r1 = new ExifInterface$Flash$CompulsoryMode("FIRING", 1);
        FIRING = r1;
        ExifInterface$Flash$CompulsoryMode r3 = new ExifInterface$Flash$CompulsoryMode("SUPPRESSION", 2);
        SUPPRESSION = r3;
        ExifInterface$Flash$CompulsoryMode r5 = new ExifInterface$Flash$CompulsoryMode("AUTO", 3);
        AUTO = r5;
        $VALUES = new ExifInterface$Flash$CompulsoryMode[]{r0, r1, r3, r5};
    }

    private ExifInterface$Flash$CompulsoryMode(String r1, int r2) {
        super(r1, r2);
    }

    public static ExifInterface$Flash$CompulsoryMode valueOf(String r1) {
        return (ExifInterface$Flash$CompulsoryMode) Enum.valueOf(ExifInterface$Flash$CompulsoryMode.class, r1);
    }

    public static ExifInterface$Flash$CompulsoryMode[] values() {
        return (ExifInterface$Flash$CompulsoryMode[]) $VALUES.clone();
    }
}
