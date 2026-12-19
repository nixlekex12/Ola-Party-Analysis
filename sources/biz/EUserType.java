package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum EUserType extends Enum<EUserType> implements WireEnum {
    private static final /* synthetic */ EUserType[] $VALUES = null;
    public static final ProtoAdapter<EUserType> ADAPTER = null;
    public static final EUserType UNRECOGNIZED = null;
    public static final EUserType USER_AI_CHAT = null;
    public static final EUserType USER_NORMAL = null;
    private final int value;

    static {
        EUserType r0 = new EUserType("USER_NORMAL", 0, 0);
        USER_NORMAL = r0;
        EUserType r1 = new EUserType("USER_AI_CHAT", 1, 1);
        USER_AI_CHAT = r1;
        EUserType r3 = new EUserType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EUserType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EUserType.class);
    }

    private EUserType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EUserType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return USER_AI_CHAT;
    L10:
        return USER_NORMAL;
    }

    public static EUserType valueOf(String r1) {
        return (EUserType) Enum.valueOf(EUserType.class, r1);
    }

    public static EUserType[] values() {
        return (EUserType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
