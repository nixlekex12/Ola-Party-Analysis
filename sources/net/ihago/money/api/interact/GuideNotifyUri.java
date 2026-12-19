package net.ihago.money.api.interact;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GuideNotifyUri extends Enum<GuideNotifyUri> implements WireEnum {
    private static final /* synthetic */ GuideNotifyUri[] $VALUES = null;
    public static final ProtoAdapter<GuideNotifyUri> ADAPTER = null;
    public static final GuideNotifyUri UNRECOGNIZED = null;
    public static final GuideNotifyUri UriGuideKtvGiftNotify = null;
    public static final GuideNotifyUri UriGuideKtvTriggerNotify = null;
    public static final GuideNotifyUri UriHoldSeatNotify = null;
    public static final GuideNotifyUri UriNone = null;
    private final int value;

    static {
        GuideNotifyUri r0 = new GuideNotifyUri("UriNone", 0, 0);
        UriNone = r0;
        GuideNotifyUri r1 = new GuideNotifyUri("UriGuideKtvGiftNotify", 1, 1);
        UriGuideKtvGiftNotify = r1;
        GuideNotifyUri r3 = new GuideNotifyUri("UriHoldSeatNotify", 2, 2);
        UriHoldSeatNotify = r3;
        GuideNotifyUri r5 = new GuideNotifyUri("UriGuideKtvTriggerNotify", 3, 3);
        UriGuideKtvTriggerNotify = r5;
        GuideNotifyUri r7 = new GuideNotifyUri("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new GuideNotifyUri[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(GuideNotifyUri.class);
    }

    private GuideNotifyUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GuideNotifyUri fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return UriGuideKtvTriggerNotify;
    L14:
        return UriHoldSeatNotify;
    L16:
        return UriGuideKtvGiftNotify;
    L18:
        return UriNone;
    }

    public static GuideNotifyUri valueOf(String r1) {
        return (GuideNotifyUri) Enum.valueOf(GuideNotifyUri.class, r1);
    }

    public static GuideNotifyUri[] values() {
        return (GuideNotifyUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
