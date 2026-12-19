package net.ihago.ktv.api.search;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Quality extends Enum<Quality> implements WireEnum {
    private static final /* synthetic */ Quality[] $VALUES = null;
    public static final ProtoAdapter<Quality> ADAPTER = null;
    public static final Quality UNRECOGNIZED = null;
    public static final Quality kQuality1 = null;
    public static final Quality kQuality2 = null;
    public static final Quality kQuality3 = null;
    public static final Quality kQuality4 = null;
    public static final Quality kQualityUnknown = null;
    private final int value;

    static {
        Quality r0 = new Quality("kQualityUnknown", 0, 0);
        kQualityUnknown = r0;
        Quality r1 = new Quality("kQuality1", 1, 1);
        kQuality1 = r1;
        Quality r3 = new Quality("kQuality2", 2, 2);
        kQuality2 = r3;
        Quality r5 = new Quality("kQuality3", 3, 3);
        kQuality3 = r5;
        Quality r7 = new Quality("kQuality4", 4, 4);
        kQuality4 = r7;
        Quality r9 = new Quality("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new Quality[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(Quality.class);
    }

    private Quality(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Quality fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return kQuality4;
    L16:
        return kQuality3;
    L18:
        return kQuality2;
    L20:
        return kQuality1;
    L22:
        return kQualityUnknown;
    }

    public static Quality valueOf(String r1) {
        return (Quality) Enum.valueOf(Quality.class, r1);
    }

    public static Quality[] values() {
        return (Quality[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
