package net.ihago.msg.api.msg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum DisturbSwitch extends Enum<DisturbSwitch> implements WireEnum {
    private static final /* synthetic */ DisturbSwitch[] $VALUES = null;
    public static final ProtoAdapter<DisturbSwitch> ADAPTER = null;
    public static final DisturbSwitch UNRECOGNIZED = null;
    public static final DisturbSwitch kDisturbSwitchOff = null;
    public static final DisturbSwitch kDisturbSwitchOn = null;
    private final int value;

    static {
        DisturbSwitch r0 = new DisturbSwitch("kDisturbSwitchOff", 0, 0);
        kDisturbSwitchOff = r0;
        DisturbSwitch r1 = new DisturbSwitch("kDisturbSwitchOn", 1, 1);
        kDisturbSwitchOn = r1;
        DisturbSwitch r3 = new DisturbSwitch("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new DisturbSwitch[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(DisturbSwitch.class);
    }

    private DisturbSwitch(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static DisturbSwitch fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return kDisturbSwitchOn;
    L10:
        return kDisturbSwitchOff;
    }

    public static DisturbSwitch valueOf(String r1) {
        return (DisturbSwitch) Enum.valueOf(DisturbSwitch.class, r1);
    }

    public static DisturbSwitch[] values() {
        return (DisturbSwitch[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
