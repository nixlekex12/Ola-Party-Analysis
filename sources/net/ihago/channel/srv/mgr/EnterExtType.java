package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EnterExtType extends Enum<EnterExtType> implements WireEnum {
    private static final /* synthetic */ EnterExtType[] $VALUES = null;
    public static final ProtoAdapter<EnterExtType> ADAPTER = null;
    public static final EnterExtType EET_IM_PAGE_RECOMMEND = null;
    public static final EnterExtType EET_NONE = null;
    public static final EnterExtType UNRECOGNIZED = null;
    private final int value;

    static {
        EnterExtType r0 = new EnterExtType("EET_NONE", 0, 0);
        EET_NONE = r0;
        EnterExtType r1 = new EnterExtType("EET_IM_PAGE_RECOMMEND", 1, 1);
        EET_IM_PAGE_RECOMMEND = r1;
        EnterExtType r3 = new EnterExtType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EnterExtType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EnterExtType.class);
    }

    private EnterExtType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EnterExtType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return EET_IM_PAGE_RECOMMEND;
    L10:
        return EET_NONE;
    }

    public static EnterExtType valueOf(String r1) {
        return (EnterExtType) Enum.valueOf(EnterExtType.class, r1);
    }

    public static EnterExtType[] values() {
        return (EnterExtType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
