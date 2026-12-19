package net.ihago.money.api.broadcast;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum JumpType extends Enum<JumpType> implements WireEnum {
    private static final /* synthetic */ JumpType[] $VALUES = null;
    public static final ProtoAdapter<JumpType> ADAPTER = null;
    public static final JumpType None = null;
    public static final JumpType ROOM = null;
    public static final JumpType UNRECOGNIZED = null;
    public static final JumpType URL = null;
    private final int value;

    static {
        JumpType r0 = new JumpType("None", 0, 0);
        None = r0;
        JumpType r1 = new JumpType("ROOM", 1, 1);
        ROOM = r1;
        JumpType r3 = new JumpType("URL", 2, 2);
        URL = r3;
        JumpType r5 = new JumpType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new JumpType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(JumpType.class);
    }

    private JumpType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static JumpType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return URL;
    L12:
        return ROOM;
    L14:
        return None;
    }

    public static JumpType valueOf(String r1) {
        return (JumpType) Enum.valueOf(JumpType.class, r1);
    }

    public static JumpType[] values() {
        return (JumpType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
