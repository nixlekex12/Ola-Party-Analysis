package net.ihago.money.api.newcomerguide;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NewbieGuideUri extends Enum<NewbieGuideUri> implements WireEnum {
    private static final /* synthetic */ NewbieGuideUri[] $VALUES = null;
    public static final ProtoAdapter<NewbieGuideUri> ADAPTER = null;
    public static final NewbieGuideUri UNRECOGNIZED = null;
    public static final NewbieGuideUri kUriGiftPanelBubble = null;
    public static final NewbieGuideUri kUriGiftPanelIcon = null;
    public static final NewbieGuideUri kUriGiftPanelPopUp = null;
    public static final NewbieGuideUri kUriNone = null;
    public static final NewbieGuideUri kUriSendProp = null;
    private final int value;

    static {
        NewbieGuideUri r0 = new NewbieGuideUri("kUriNone", 0, 0);
        kUriNone = r0;
        NewbieGuideUri r1 = new NewbieGuideUri("kUriGiftPanelIcon", 1, 1);
        kUriGiftPanelIcon = r1;
        NewbieGuideUri r3 = new NewbieGuideUri("kUriSendProp", 2, 2);
        kUriSendProp = r3;
        NewbieGuideUri r5 = new NewbieGuideUri("kUriGiftPanelBubble", 3, 3);
        kUriGiftPanelBubble = r5;
        NewbieGuideUri r7 = new NewbieGuideUri("kUriGiftPanelPopUp", 4, 4);
        kUriGiftPanelPopUp = r7;
        NewbieGuideUri r9 = new NewbieGuideUri("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new NewbieGuideUri[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(NewbieGuideUri.class);
    }

    private NewbieGuideUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NewbieGuideUri fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return kUriGiftPanelPopUp;
    L16:
        return kUriGiftPanelBubble;
    L18:
        return kUriSendProp;
    L20:
        return kUriGiftPanelIcon;
    L22:
        return kUriNone;
    }

    public static NewbieGuideUri valueOf(String r1) {
        return (NewbieGuideUri) Enum.valueOf(NewbieGuideUri.class, r1);
    }

    public static NewbieGuideUri[] values() {
        return (NewbieGuideUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
