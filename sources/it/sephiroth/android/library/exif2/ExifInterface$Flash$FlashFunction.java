package it.sephiroth.android.library.exif2;

/* JADX INFO: loaded from: classes10.dex */
public final enum ExifInterface$Flash$FlashFunction extends Enum<ExifInterface$Flash$FlashFunction> {
    private static final /* synthetic */ ExifInterface$Flash$FlashFunction[] $VALUES = null;
    public static final ExifInterface$Flash$FlashFunction FUNCTION_NOR_PRESENT = null;
    public static final ExifInterface$Flash$FlashFunction FUNCTION_PRESENT = null;

    static {
        ExifInterface$Flash$FlashFunction r0 = new ExifInterface$Flash$FlashFunction("FUNCTION_PRESENT", 0);
        FUNCTION_PRESENT = r0;
        ExifInterface$Flash$FlashFunction r1 = new ExifInterface$Flash$FlashFunction("FUNCTION_NOR_PRESENT", 1);
        FUNCTION_NOR_PRESENT = r1;
        $VALUES = new ExifInterface$Flash$FlashFunction[]{r0, r1};
    }

    private ExifInterface$Flash$FlashFunction(String r1, int r2) {
        super(r1, r2);
    }

    public static ExifInterface$Flash$FlashFunction valueOf(String r1) {
        return (ExifInterface$Flash$FlashFunction) Enum.valueOf(ExifInterface$Flash$FlashFunction.class, r1);
    }

    public static ExifInterface$Flash$FlashFunction[] values() {
        return (ExifInterface$Flash$FlashFunction[]) $VALUES.clone();
    }
}
