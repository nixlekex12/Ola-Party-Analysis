package net.ihago.ymicro.srv.gamemall;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SkinStatus extends Enum<SkinStatus> implements WireEnum {
    private static final /* synthetic */ SkinStatus[] $VALUES = null;
    public static final ProtoAdapter<SkinStatus> ADAPTER = null;
    public static final SkinStatus ESS_HAS_ATTAINED = null;
    public static final SkinStatus ESS_NONE = null;
    public static final SkinStatus ESS_SAMPLE = null;
    public static final SkinStatus ESS_UNATTAINED = null;
    public static final SkinStatus UNRECOGNIZED = null;
    private final int value;

    static {
        SkinStatus r0 = new SkinStatus("ESS_NONE", 0, 0);
        ESS_NONE = r0;
        SkinStatus r1 = new SkinStatus("ESS_HAS_ATTAINED", 1, 1);
        ESS_HAS_ATTAINED = r1;
        SkinStatus r3 = new SkinStatus("ESS_SAMPLE", 2, 2);
        ESS_SAMPLE = r3;
        SkinStatus r5 = new SkinStatus("ESS_UNATTAINED", 3, 3);
        ESS_UNATTAINED = r5;
        SkinStatus r7 = new SkinStatus("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new SkinStatus[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(SkinStatus.class);
    }

    private SkinStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SkinStatus fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return ESS_UNATTAINED;
    L14:
        return ESS_SAMPLE;
    L16:
        return ESS_HAS_ATTAINED;
    L18:
        return ESS_NONE;
    }

    public static SkinStatus valueOf(String r1) {
        return (SkinStatus) Enum.valueOf(SkinStatus.class, r1);
    }

    public static SkinStatus[] values() {
        return (SkinStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
