package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum CarouselCoverStyle extends Enum<CarouselCoverStyle> implements WireEnum {
    private static final /* synthetic */ CarouselCoverStyle[] $VALUES = null;
    public static final ProtoAdapter<CarouselCoverStyle> ADAPTER = null;
    public static final CarouselCoverStyle COVER_STYLE_NONE = null;
    public static final CarouselCoverStyle PURE_ANCHOR_PROFILE = null;
    public static final CarouselCoverStyle SMALL_ANCHOR_PROFILE = null;
    public static final CarouselCoverStyle UNRECOGNIZED = null;
    private final int value;

    static {
        CarouselCoverStyle r0 = new CarouselCoverStyle("COVER_STYLE_NONE", 0, 0);
        COVER_STYLE_NONE = r0;
        CarouselCoverStyle r1 = new CarouselCoverStyle("SMALL_ANCHOR_PROFILE", 1, 1);
        SMALL_ANCHOR_PROFILE = r1;
        CarouselCoverStyle r3 = new CarouselCoverStyle("PURE_ANCHOR_PROFILE", 2, 2);
        PURE_ANCHOR_PROFILE = r3;
        CarouselCoverStyle r5 = new CarouselCoverStyle("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new CarouselCoverStyle[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(CarouselCoverStyle.class);
    }

    private CarouselCoverStyle(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static CarouselCoverStyle fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return PURE_ANCHOR_PROFILE;
    L12:
        return SMALL_ANCHOR_PROFILE;
    L14:
        return COVER_STYLE_NONE;
    }

    public static CarouselCoverStyle valueOf(String r1) {
        return (CarouselCoverStyle) Enum.valueOf(CarouselCoverStyle.class, r1);
    }

    public static CarouselCoverStyle[] values() {
        return (CarouselCoverStyle[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
