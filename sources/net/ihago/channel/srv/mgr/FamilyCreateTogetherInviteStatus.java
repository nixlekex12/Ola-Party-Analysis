package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum FamilyCreateTogetherInviteStatus extends Enum<FamilyCreateTogetherInviteStatus> implements WireEnum {
    private static final /* synthetic */ FamilyCreateTogetherInviteStatus[] $VALUES = null;
    public static final ProtoAdapter<FamilyCreateTogetherInviteStatus> ADAPTER = null;
    public static final FamilyCreateTogetherInviteStatus FCTIS_ACCEPTED = null;
    public static final FamilyCreateTogetherInviteStatus FCTIS_CANCELED = null;
    public static final FamilyCreateTogetherInviteStatus FCTIS_NONE = null;
    public static final FamilyCreateTogetherInviteStatus FCTIS_SENT = null;
    public static final FamilyCreateTogetherInviteStatus UNRECOGNIZED = null;
    private final int value;

    static {
        FamilyCreateTogetherInviteStatus r0 = new FamilyCreateTogetherInviteStatus("FCTIS_NONE", 0, 0);
        FCTIS_NONE = r0;
        FamilyCreateTogetherInviteStatus r1 = new FamilyCreateTogetherInviteStatus("FCTIS_SENT", 1, 1);
        FCTIS_SENT = r1;
        FamilyCreateTogetherInviteStatus r3 = new FamilyCreateTogetherInviteStatus("FCTIS_ACCEPTED", 2, 2);
        FCTIS_ACCEPTED = r3;
        FamilyCreateTogetherInviteStatus r5 = new FamilyCreateTogetherInviteStatus("FCTIS_CANCELED", 3, 3);
        FCTIS_CANCELED = r5;
        FamilyCreateTogetherInviteStatus r7 = new FamilyCreateTogetherInviteStatus("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new FamilyCreateTogetherInviteStatus[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(FamilyCreateTogetherInviteStatus.class);
    }

    private FamilyCreateTogetherInviteStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FamilyCreateTogetherInviteStatus fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return FCTIS_CANCELED;
    L14:
        return FCTIS_ACCEPTED;
    L16:
        return FCTIS_SENT;
    L18:
        return FCTIS_NONE;
    }

    public static FamilyCreateTogetherInviteStatus valueOf(String r1) {
        return (FamilyCreateTogetherInviteStatus) Enum.valueOf(FamilyCreateTogetherInviteStatus.class, r1);
    }

    public static FamilyCreateTogetherInviteStatus[] values() {
        return (FamilyCreateTogetherInviteStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
