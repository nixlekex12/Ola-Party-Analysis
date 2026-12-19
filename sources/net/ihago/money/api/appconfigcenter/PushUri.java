package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PushUri extends Enum<PushUri> implements WireEnum {
    private static final /* synthetic */ PushUri[] $VALUES = null;
    public static final ProtoAdapter<PushUri> ADAPTER = null;
    public static final PushUri UNRECOGNIZED = null;
    public static final PushUri UriNotUse = null;
    public static final PushUri UriRoomDynamicBannerBubble = null;
    public static final PushUri UriRoomDynamicBannerGift = null;
    public static final PushUri UriRoomDynamicBannerGiftAndBubble = null;
    public static final PushUri UriRoomDynamicBannerNotify = null;
    public static final PushUri UriRoomDynamicBannerShake = null;
    public static final PushUri UriRoomRightBannerNotify = null;
    private final int value;

    static {
        PushUri r0 = new PushUri("UriNotUse", 0, 0);
        UriNotUse = r0;
        PushUri r1 = new PushUri("UriRoomRightBannerNotify", 1, 3);
        UriRoomRightBannerNotify = r1;
        PushUri r3 = new PushUri("UriRoomDynamicBannerNotify", 2, 4);
        UriRoomDynamicBannerNotify = r3;
        PushUri r6 = new PushUri("UriRoomDynamicBannerShake", 3, 5);
        UriRoomDynamicBannerShake = r6;
        PushUri r9 = new PushUri("UriRoomDynamicBannerBubble", 4, 6);
        UriRoomDynamicBannerBubble = r9;
        PushUri r11 = new PushUri("UriRoomDynamicBannerGift", 5, 7);
        UriRoomDynamicBannerGift = r11;
        PushUri r13 = new PushUri("UriRoomDynamicBannerGiftAndBubble", 6, 8);
        UriRoomDynamicBannerGiftAndBubble = r13;
        PushUri r15 = new PushUri("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r15;
        $VALUES = new PushUri[]{r0, r1, r3, r6, r9, r11, r13, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(PushUri.class);
    }

    private PushUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PushUri fromValue(int r0) {
        if (r0 == 0) goto L19;
        switch(r0) {
            case 3: goto L17;
            case 4: goto L15;
            case 5: goto L13;
            case 6: goto L11;
            case 7: goto L9;
            case 8: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return UriRoomDynamicBannerGiftAndBubble;
    L9:
        return UriRoomDynamicBannerGift;
    L11:
        return UriRoomDynamicBannerBubble;
    L13:
        return UriRoomDynamicBannerShake;
    L15:
        return UriRoomDynamicBannerNotify;
    L17:
        return UriRoomRightBannerNotify;
    L19:
        return UriNotUse;
    }

    public static PushUri valueOf(String r1) {
        return (PushUri) Enum.valueOf(PushUri.class, r1);
    }

    public static PushUri[] values() {
        return (PushUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
