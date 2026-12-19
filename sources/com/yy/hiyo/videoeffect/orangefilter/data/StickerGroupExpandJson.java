package com.yy.hiyo.videoeffect.orangefilter.data;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class StickerGroupExpandJson {
    public StickerType type;

    public static final enum StickerType extends Enum<StickerType> {
        private static final /* synthetic */ StickerType[] $VALUES = null;

        @SerializedName("Graffiti")
        public static final StickerType GRAFFITI = null;

        @SerializedName("Stickers")
        public static final StickerType STICKER = null;

        static {
            StickerType r0 = new StickerType("STICKER", 0);
            STICKER = r0;
            StickerType r1 = new StickerType("GRAFFITI", 1);
            GRAFFITI = r1;
            $VALUES = new StickerType[]{r0, r1};
        }

        private StickerType(String r1, int r2) {
            super(r1, r2);
        }

        public static StickerType valueOf(String r1) {
            return (StickerType) Enum.valueOf(StickerType.class, r1);
        }

        public static StickerType[] values() {
            return (StickerType[]) $VALUES.clone();
        }
    }

    public StickerGroupExpandJson() {
        this.type = StickerType.GRAFFITI;
    }
}
