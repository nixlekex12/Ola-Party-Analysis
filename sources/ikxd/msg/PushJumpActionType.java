package ikxd.msg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum PushJumpActionType extends Enum<PushJumpActionType> implements WireEnum {
    private static final /* synthetic */ PushJumpActionType[] $VALUES = null;
    public static final ProtoAdapter<PushJumpActionType> ADAPTER = null;
    public static final PushJumpActionType ActionAIInvite = null;
    public static final PushJumpActionType ActionMatchPlanet = null;
    public static final PushJumpActionType ActionUnknown = null;
    public static final PushJumpActionType UNRECOGNIZED = null;
    private final int value;

    static {
        PushJumpActionType r0 = new PushJumpActionType("ActionUnknown", 0, 0);
        ActionUnknown = r0;
        PushJumpActionType r1 = new PushJumpActionType("ActionAIInvite", 1, 1);
        ActionAIInvite = r1;
        PushJumpActionType r3 = new PushJumpActionType("ActionMatchPlanet", 2, 2);
        ActionMatchPlanet = r3;
        PushJumpActionType r5 = new PushJumpActionType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new PushJumpActionType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(PushJumpActionType.class);
    }

    private PushJumpActionType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PushJumpActionType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return ActionMatchPlanet;
    L12:
        return ActionAIInvite;
    L14:
        return ActionUnknown;
    }

    public static PushJumpActionType valueOf(String r1) {
        return (PushJumpActionType) Enum.valueOf(PushJumpActionType.class, r1);
    }

    public static PushJumpActionType[] values() {
        return (PushJumpActionType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
