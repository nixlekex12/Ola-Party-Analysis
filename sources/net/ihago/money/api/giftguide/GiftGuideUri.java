package net.ihago.money.api.giftguide;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GiftGuideUri extends Enum<GiftGuideUri> implements WireEnum {
    private static final /* synthetic */ GiftGuideUri[] $VALUES = null;
    public static final ProtoAdapter<GiftGuideUri> ADAPTER = null;
    public static final GiftGuideUri UNRECOGNIZED = null;
    public static final GiftGuideUri kUriEgg = null;
    public static final GiftGuideUri kUriNone = null;
    public static final GiftGuideUri kUriReturn = null;
    public static final GiftGuideUri kUriSend = null;
    private final int value;

    static {
        GiftGuideUri r0 = new GiftGuideUri("kUriNone", 0, 0);
        kUriNone = r0;
        GiftGuideUri r1 = new GiftGuideUri("kUriEgg", 1, 1);
        kUriEgg = r1;
        GiftGuideUri r3 = new GiftGuideUri("kUriReturn", 2, 2);
        kUriReturn = r3;
        GiftGuideUri r5 = new GiftGuideUri("kUriSend", 3, 3);
        kUriSend = r5;
        GiftGuideUri r7 = new GiftGuideUri("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new GiftGuideUri[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(GiftGuideUri.class);
    }

    private GiftGuideUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GiftGuideUri fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kUriSend;
    L14:
        return kUriReturn;
    L16:
        return kUriEgg;
    L18:
        return kUriNone;
    }

    public static GiftGuideUri valueOf(String r1) {
        return (GiftGuideUri) Enum.valueOf(GiftGuideUri.class, r1);
    }

    public static GiftGuideUri[] values() {
        return (GiftGuideUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
