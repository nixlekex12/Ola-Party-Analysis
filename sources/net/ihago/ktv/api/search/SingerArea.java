package net.ihago.ktv.api.search;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SingerArea extends Enum<SingerArea> implements WireEnum {
    private static final /* synthetic */ SingerArea[] $VALUES = null;
    public static final ProtoAdapter<SingerArea> ADAPTER = null;
    public static final SingerArea UNRECOGNIZED = null;
    public static final SingerArea kSingerAreaEuropeAndAmerica = null;
    public static final SingerArea kSingerAreaIndonesian = null;
    private final int value;

    static {
        SingerArea r0 = new SingerArea("kSingerAreaIndonesian", 0, 0);
        kSingerAreaIndonesian = r0;
        SingerArea r1 = new SingerArea("kSingerAreaEuropeAndAmerica", 1, 1);
        kSingerAreaEuropeAndAmerica = r1;
        SingerArea r3 = new SingerArea("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new SingerArea[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(SingerArea.class);
    }

    private SingerArea(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SingerArea fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return kSingerAreaEuropeAndAmerica;
    L10:
        return kSingerAreaIndonesian;
    }

    public static SingerArea valueOf(String r1) {
        return (SingerArea) Enum.valueOf(SingerArea.class, r1);
    }

    public static SingerArea[] values() {
        return (SingerArea[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
