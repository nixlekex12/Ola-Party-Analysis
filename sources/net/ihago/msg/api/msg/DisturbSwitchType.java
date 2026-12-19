package net.ihago.msg.api.msg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum DisturbSwitchType extends Enum<DisturbSwitchType> implements WireEnum {
    private static final /* synthetic */ DisturbSwitchType[] $VALUES = null;
    public static final ProtoAdapter<DisturbSwitchType> ADAPTER = null;
    public static final DisturbSwitchType UNRECOGNIZED = null;
    public static final DisturbSwitchType kDisturbSwitchTypeChannel = null;
    public static final DisturbSwitchType kDisturbSwitchTypeChat = null;
    public static final DisturbSwitchType kDisturbSwitchTypeInvite = null;
    public static final DisturbSwitchType kDisturbSwitchTypeMaster = null;
    public static final DisturbSwitchType kDisturbSwitchTypeNone = null;
    private final int value;

    static {
        DisturbSwitchType r0 = new DisturbSwitchType("kDisturbSwitchTypeNone", 0, 0);
        kDisturbSwitchTypeNone = r0;
        DisturbSwitchType r1 = new DisturbSwitchType("kDisturbSwitchTypeMaster", 1, 1);
        kDisturbSwitchTypeMaster = r1;
        DisturbSwitchType r3 = new DisturbSwitchType("kDisturbSwitchTypeChat", 2, 2);
        kDisturbSwitchTypeChat = r3;
        DisturbSwitchType r5 = new DisturbSwitchType("kDisturbSwitchTypeInvite", 3, 3);
        kDisturbSwitchTypeInvite = r5;
        DisturbSwitchType r7 = new DisturbSwitchType("kDisturbSwitchTypeChannel", 4, 4);
        kDisturbSwitchTypeChannel = r7;
        DisturbSwitchType r9 = new DisturbSwitchType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new DisturbSwitchType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(DisturbSwitchType.class);
    }

    private DisturbSwitchType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static DisturbSwitchType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return kDisturbSwitchTypeChannel;
    L16:
        return kDisturbSwitchTypeInvite;
    L18:
        return kDisturbSwitchTypeChat;
    L20:
        return kDisturbSwitchTypeMaster;
    L22:
        return kDisturbSwitchTypeNone;
    }

    public static DisturbSwitchType valueOf(String r1) {
        return (DisturbSwitchType) Enum.valueOf(DisturbSwitchType.class, r1);
    }

    public static DisturbSwitchType[] values() {
        return (DisturbSwitchType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
