package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PopupOperType extends Enum<PopupOperType> implements WireEnum {
    private static final /* synthetic */ PopupOperType[] $VALUES = null;
    public static final ProtoAdapter<PopupOperType> ADAPTER = null;
    public static final PopupOperType EPOT_AUTO_DISTRIBUTE = null;
    public static final PopupOperType EPOT_DEEPLINK = null;
    public static final PopupOperType EPOT_NONE = null;
    public static final PopupOperType EPOT_NORMAL = null;
    public static final PopupOperType UNRECOGNIZED = null;
    private final int value;

    static {
        PopupOperType r0 = new PopupOperType("EPOT_NONE", 0, 0);
        EPOT_NONE = r0;
        PopupOperType r1 = new PopupOperType("EPOT_NORMAL", 1, 1);
        EPOT_NORMAL = r1;
        PopupOperType r3 = new PopupOperType("EPOT_DEEPLINK", 2, 2);
        EPOT_DEEPLINK = r3;
        PopupOperType r5 = new PopupOperType("EPOT_AUTO_DISTRIBUTE", 3, 3);
        EPOT_AUTO_DISTRIBUTE = r5;
        PopupOperType r7 = new PopupOperType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new PopupOperType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(PopupOperType.class);
    }

    private PopupOperType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PopupOperType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return EPOT_AUTO_DISTRIBUTE;
    L14:
        return EPOT_DEEPLINK;
    L16:
        return EPOT_NORMAL;
    L18:
        return EPOT_NONE;
    }

    public static PopupOperType valueOf(String r1) {
        return (PopupOperType) Enum.valueOf(PopupOperType.class, r1);
    }

    public static PopupOperType[] values() {
        return (PopupOperType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
