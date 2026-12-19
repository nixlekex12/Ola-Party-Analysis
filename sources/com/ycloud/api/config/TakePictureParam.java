package com.ycloud.api.config;

/* JADX INFO: loaded from: classes4.dex */
public class TakePictureParam {
    public int a;
    public String b;
    public String c;
    public int d;
    public PictureCodingType e;
    public boolean f;
    public AspectRatioType g;
    public boolean h;

    public static final enum PictureCodingType extends Enum<PictureCodingType> {
        private static final /* synthetic */ PictureCodingType[] $VALUES = null;
        public static final PictureCodingType PICTURE_CODING_TYPE_JPEG = null;
        public static final PictureCodingType PICTURE_CODING_TYPE_PNG = null;

        static {
            PictureCodingType r0 = new PictureCodingType("PICTURE_CODING_TYPE_JPEG", 0);
            PICTURE_CODING_TYPE_JPEG = r0;
            PictureCodingType r1 = new PictureCodingType("PICTURE_CODING_TYPE_PNG", 1);
            PICTURE_CODING_TYPE_PNG = r1;
            $VALUES = new PictureCodingType[]{r0, r1};
        }

        private PictureCodingType(String r1, int r2) {
            super(r1, r2);
        }

        public static PictureCodingType valueOf(String r1) {
            return (PictureCodingType) Enum.valueOf(PictureCodingType.class, r1);
        }

        public static PictureCodingType[] values() {
            return (PictureCodingType[]) $VALUES.clone();
        }
    }

    public TakePictureParam() {
        this.a = 100;
        this.e = PictureCodingType.PICTURE_CODING_TYPE_PNG;
    }
}
