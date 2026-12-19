package net.ihago.money.api.anchortask;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GiftTaskStatus extends Enum<GiftTaskStatus> implements WireEnum {
    private static final /* synthetic */ GiftTaskStatus[] $VALUES = null;
    public static final ProtoAdapter<GiftTaskStatus> ADAPTER = null;
    public static final GiftTaskStatus UNRECOGNIZED = null;
    public static final GiftTaskStatus kStatusChaim = null;
    public static final GiftTaskStatus kStatusChaimed = null;
    public static final GiftTaskStatus kStatusDofinished = null;
    public static final GiftTaskStatus kStatusUnfinished = null;
    private final int value;

    static {
        GiftTaskStatus r0 = new GiftTaskStatus("kStatusUnfinished", 0, 0);
        kStatusUnfinished = r0;
        GiftTaskStatus r1 = new GiftTaskStatus("kStatusChaim", 1, 1);
        kStatusChaim = r1;
        GiftTaskStatus r3 = new GiftTaskStatus("kStatusChaimed", 2, 2);
        kStatusChaimed = r3;
        GiftTaskStatus r5 = new GiftTaskStatus("kStatusDofinished", 3, 3);
        kStatusDofinished = r5;
        GiftTaskStatus r7 = new GiftTaskStatus("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new GiftTaskStatus[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(GiftTaskStatus.class);
    }

    private GiftTaskStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GiftTaskStatus fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kStatusDofinished;
    L14:
        return kStatusChaimed;
    L16:
        return kStatusChaim;
    L18:
        return kStatusUnfinished;
    }

    public static GiftTaskStatus valueOf(String r1) {
        return (GiftTaskStatus) Enum.valueOf(GiftTaskStatus.class, r1);
    }

    public static GiftTaskStatus[] values() {
        return (GiftTaskStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
