package net.ihago.base.srv.switchs;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ESwitchState extends Enum<ESwitchState> implements WireEnum {
    private static final /* synthetic */ ESwitchState[] $VALUES = null;
    public static final ProtoAdapter<ESwitchState> ADAPTER = null;
    public static final ESwitchState UNRECOGNIZED = null;
    public static final ESwitchState kSSOff = null;
    public static final ESwitchState kSSOn = null;
    public static final ESwitchState kSSUnknown = null;
    private final int value;

    static {
        ESwitchState r0 = new ESwitchState("kSSUnknown", 0, 0);
        kSSUnknown = r0;
        ESwitchState r1 = new ESwitchState("kSSOn", 1, 1);
        kSSOn = r1;
        ESwitchState r3 = new ESwitchState("kSSOff", 2, 2);
        kSSOff = r3;
        ESwitchState r5 = new ESwitchState("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ESwitchState[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ESwitchState.class);
    }

    private ESwitchState(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ESwitchState fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return kSSOff;
    L12:
        return kSSOn;
    L14:
        return kSSUnknown;
    }

    public static ESwitchState valueOf(String r1) {
        return (ESwitchState) Enum.valueOf(ESwitchState.class, r1);
    }

    public static ESwitchState[] values() {
        return (ESwitchState[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
