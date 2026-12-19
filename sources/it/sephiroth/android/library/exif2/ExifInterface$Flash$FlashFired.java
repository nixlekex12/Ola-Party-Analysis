package it.sephiroth.android.library.exif2;

/* JADX INFO: loaded from: classes10.dex */
public final enum ExifInterface$Flash$FlashFired extends Enum<ExifInterface$Flash$FlashFired> {
    private static final /* synthetic */ ExifInterface$Flash$FlashFired[] $VALUES = null;
    public static final ExifInterface$Flash$FlashFired NO = null;
    public static final ExifInterface$Flash$FlashFired YES = null;

    static {
        ExifInterface$Flash$FlashFired r0 = new ExifInterface$Flash$FlashFired("NO", 0);
        NO = r0;
        ExifInterface$Flash$FlashFired r1 = new ExifInterface$Flash$FlashFired("YES", 1);
        YES = r1;
        $VALUES = new ExifInterface$Flash$FlashFired[]{r0, r1};
    }

    private ExifInterface$Flash$FlashFired(String r1, int r2) {
        super(r1, r2);
    }

    public static ExifInterface$Flash$FlashFired valueOf(String r1) {
        return (ExifInterface$Flash$FlashFired) Enum.valueOf(ExifInterface$Flash$FlashFired.class, r1);
    }

    public static ExifInterface$Flash$FlashFired[] values() {
        return (ExifInterface$Flash$FlashFired[]) $VALUES.clone();
    }
}
