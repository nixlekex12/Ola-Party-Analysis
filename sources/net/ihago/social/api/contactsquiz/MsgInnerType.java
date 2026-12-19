package net.ihago.social.api.contactsquiz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MsgInnerType extends Enum<MsgInnerType> implements WireEnum {
    private static final /* synthetic */ MsgInnerType[] $VALUES = null;
    public static final ProtoAdapter<MsgInnerType> ADAPTER = null;
    public static final MsgInnerType M_DO_NOT_USE = null;
    public static final MsgInnerType M_OFFICIAL_WELCOME = null;
    public static final MsgInnerType M_REGISTER_NOTIFY = null;
    public static final MsgInnerType UNRECOGNIZED = null;
    private final int value;

    static {
        MsgInnerType r0 = new MsgInnerType("M_DO_NOT_USE", 0, 0);
        M_DO_NOT_USE = r0;
        MsgInnerType r1 = new MsgInnerType("M_REGISTER_NOTIFY", 1, 27);
        M_REGISTER_NOTIFY = r1;
        MsgInnerType r3 = new MsgInnerType("M_OFFICIAL_WELCOME", 2, 28);
        M_OFFICIAL_WELCOME = r3;
        MsgInnerType r5 = new MsgInnerType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new MsgInnerType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(MsgInnerType.class);
    }

    private MsgInnerType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MsgInnerType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 27) goto L12;
        if (r1 == 28) goto L10;
        return UNRECOGNIZED;
    L10:
        return M_OFFICIAL_WELCOME;
    L12:
        return M_REGISTER_NOTIFY;
    L14:
        return M_DO_NOT_USE;
    }

    public static MsgInnerType valueOf(String r1) {
        return (MsgInnerType) Enum.valueOf(MsgInnerType.class, r1);
    }

    public static MsgInnerType[] values() {
        return (MsgInnerType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
