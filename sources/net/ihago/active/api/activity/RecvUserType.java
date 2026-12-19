package net.ihago.active.api.activity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum RecvUserType extends Enum<RecvUserType> implements WireEnum {
    private static final /* synthetic */ RecvUserType[] $VALUES = null;
    public static final ProtoAdapter<RecvUserType> ADAPTER = null;
    public static final RecvUserType Attention = null;
    public static final RecvUserType Friend = null;
    public static final RecvUserType NoUser = null;
    public static final RecvUserType UNRECOGNIZED = null;
    private final int value;

    static {
        RecvUserType r0 = new RecvUserType("NoUser", 0, 0);
        NoUser = r0;
        RecvUserType r1 = new RecvUserType("Friend", 1, 1);
        Friend = r1;
        RecvUserType r3 = new RecvUserType("Attention", 2, 2);
        Attention = r3;
        RecvUserType r5 = new RecvUserType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new RecvUserType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(RecvUserType.class);
    }

    private RecvUserType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RecvUserType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return Attention;
    L12:
        return Friend;
    L14:
        return NoUser;
    }

    public static RecvUserType valueOf(String r1) {
        return (RecvUserType) Enum.valueOf(RecvUserType.class, r1);
    }

    public static RecvUserType[] values() {
        return (RecvUserType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
