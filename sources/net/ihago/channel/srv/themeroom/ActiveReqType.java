package net.ihago.channel.srv.themeroom;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ActiveReqType extends Enum<ActiveReqType> implements WireEnum {
    private static final /* synthetic */ ActiveReqType[] $VALUES = null;
    public static final ActiveReqType ACTIVE_REQ_TYPE_AGREE = null;
    public static final ActiveReqType ACTIVE_REQ_TYPE_APPLY = null;
    public static final ActiveReqType ACTIVE_REQ_TYPE_NONE = null;
    public static final ProtoAdapter<ActiveReqType> ADAPTER = null;
    public static final ActiveReqType UNRECOGNIZED = null;
    private final int value;

    static {
        ActiveReqType r0 = new ActiveReqType("ACTIVE_REQ_TYPE_NONE", 0, 0);
        ACTIVE_REQ_TYPE_NONE = r0;
        ActiveReqType r1 = new ActiveReqType("ACTIVE_REQ_TYPE_APPLY", 1, 1);
        ACTIVE_REQ_TYPE_APPLY = r1;
        ActiveReqType r3 = new ActiveReqType("ACTIVE_REQ_TYPE_AGREE", 2, 2);
        ACTIVE_REQ_TYPE_AGREE = r3;
        ActiveReqType r5 = new ActiveReqType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ActiveReqType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ActiveReqType.class);
    }

    private ActiveReqType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ActiveReqType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return ACTIVE_REQ_TYPE_AGREE;
    L12:
        return ACTIVE_REQ_TYPE_APPLY;
    L14:
        return ACTIVE_REQ_TYPE_NONE;
    }

    public static ActiveReqType valueOf(String r1) {
        return (ActiveReqType) Enum.valueOf(ActiveReqType.class, r1);
    }

    public static ActiveReqType[] values() {
        return (ActiveReqType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
