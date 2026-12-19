package com.ycloud.api.config;

/* JADX INFO: loaded from: classes4.dex */
public class TakePictureConfig {
    public com.ycloud.api.videorecord.g a;
    public ResolutionSetType b;
    public AspectRatioType c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;

    public static final enum ResolutionSetType extends Enum<ResolutionSetType> {
        private static final /* synthetic */ ResolutionSetType[] $VALUES = null;
        public static final ResolutionSetType AUTO_RESOLUTION = null;
        public static final ResolutionSetType SET_RESOLUTION = null;

        static {
            ResolutionSetType r0 = new ResolutionSetType("SET_RESOLUTION", 0);
            SET_RESOLUTION = r0;
            ResolutionSetType r1 = new ResolutionSetType("AUTO_RESOLUTION", 1);
            AUTO_RESOLUTION = r1;
            $VALUES = new ResolutionSetType[]{r0, r1};
        }

        private ResolutionSetType(String r1, int r2) {
            super(r1, r2);
        }

        public static ResolutionSetType valueOf(String r1) {
            return (ResolutionSetType) Enum.valueOf(ResolutionSetType.class, r1);
        }

        public static ResolutionSetType[] values() {
            return (ResolutionSetType[]) $VALUES.clone();
        }
    }

    public TakePictureConfig() {
        this.b = ResolutionSetType.SET_RESOLUTION;
        this.c = AspectRatioType.ASPECT_RATIO_4_3;
        this.d = 1080;
        this.e = 1440;
        this.g = true;
        this.f = true;
    }
}
