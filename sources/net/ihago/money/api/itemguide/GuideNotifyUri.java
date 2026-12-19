package net.ihago.money.api.itemguide;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GuideNotifyUri extends Enum<GuideNotifyUri> implements WireEnum {
    private static final /* synthetic */ GuideNotifyUri[] $VALUES = null;
    public static final ProtoAdapter<GuideNotifyUri> ADAPTER = null;
    public static final GuideNotifyUri UNRECOGNIZED = null;
    public static final GuideNotifyUri UriGuideCrystalNotify = null;
    public static final GuideNotifyUri UriGuideCrystalShareNotify = null;
    public static final GuideNotifyUri UriGuideFirstReceiveNotify = null;
    public static final GuideNotifyUri UriGuidePropEntryTipsNotify = null;
    public static final GuideNotifyUri UriGuideReceivePropShareNotify = null;
    public static final GuideNotifyUri UriNone = null;
    private final int value;

    static {
        GuideNotifyUri r0 = new GuideNotifyUri("UriNone", 0, 0);
        UriNone = r0;
        GuideNotifyUri r1 = new GuideNotifyUri("UriGuidePropEntryTipsNotify", 1, 1);
        UriGuidePropEntryTipsNotify = r1;
        GuideNotifyUri r3 = new GuideNotifyUri("UriGuideFirstReceiveNotify", 2, 2);
        UriGuideFirstReceiveNotify = r3;
        GuideNotifyUri r5 = new GuideNotifyUri("UriGuideCrystalNotify", 3, 3);
        UriGuideCrystalNotify = r5;
        GuideNotifyUri r7 = new GuideNotifyUri("UriGuideCrystalShareNotify", 4, 4);
        UriGuideCrystalShareNotify = r7;
        GuideNotifyUri r9 = new GuideNotifyUri("UriGuideReceivePropShareNotify", 5, 5);
        UriGuideReceivePropShareNotify = r9;
        GuideNotifyUri r11 = new GuideNotifyUri("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new GuideNotifyUri[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(GuideNotifyUri.class);
    }

    private GuideNotifyUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GuideNotifyUri fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return UriGuideReceivePropShareNotify;
    L18:
        return UriGuideCrystalShareNotify;
    L20:
        return UriGuideCrystalNotify;
    L22:
        return UriGuideFirstReceiveNotify;
    L24:
        return UriGuidePropEntryTipsNotify;
    L26:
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
