package net.ihago.social.api.contactsquiz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PushPayloadType extends Enum<PushPayloadType> implements WireEnum {
    private static final /* synthetic */ PushPayloadType[] $VALUES = null;
    public static final ProtoAdapter<PushPayloadType> ADAPTER = null;
    public static final PushPayloadType P_DO_NOT_USE = null;
    public static final PushPayloadType P_OFFICIAL_WELCOME = null;
    public static final PushPayloadType P_REGISTER_NOTIFY = null;
    public static final PushPayloadType UNRECOGNIZED = null;
    private final int value;

    static {
        PushPayloadType r0 = new PushPayloadType("P_DO_NOT_USE", 0, 0);
        P_DO_NOT_USE = r0;
        PushPayloadType r1 = new PushPayloadType("P_REGISTER_NOTIFY", 1, 16);
        P_REGISTER_NOTIFY = r1;
        PushPayloadType r3 = new PushPayloadType("P_OFFICIAL_WELCOME", 2, 17);
        P_OFFICIAL_WELCOME = r3;
        PushPayloadType r5 = new PushPayloadType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new PushPayloadType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(PushPayloadType.class);
    }

    private PushPayloadType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PushPayloadType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 16) goto L12;
        if (r1 == 17) goto L10;
        return UNRECOGNIZED;
    L10:
        return P_OFFICIAL_WELCOME;
    L12:
        return P_REGISTER_NOTIFY;
    L14:
        return P_DO_NOT_USE;
    }

    public static PushPayloadType valueOf(String r1) {
        return (PushPayloadType) Enum.valueOf(PushPayloadType.class, r1);
    }

    public static PushPayloadType[] values() {
        return (PushPayloadType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
