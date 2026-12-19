package net.ihago.diamond.srv.share;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ETaskType extends Enum<ETaskType> implements WireEnum {
    private static final /* synthetic */ ETaskType[] $VALUES = null;
    public static final ProtoAdapter<ETaskType> ADAPTER = null;
    public static final ETaskType EInstall = null;
    public static final ETaskType EShare = null;
    public static final ETaskType UNRECOGNIZED = null;
    private final int value;

    static {
        ETaskType r0 = new ETaskType("EShare", 0, 0);
        EShare = r0;
        ETaskType r1 = new ETaskType("EInstall", 1, 1);
        EInstall = r1;
        ETaskType r3 = new ETaskType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ETaskType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ETaskType.class);
    }

    private ETaskType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ETaskType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return EInstall;
    L10:
        return EShare;
    }

    public static ETaskType valueOf(String r1) {
        return (ETaskType) Enum.valueOf(ETaskType.class, r1);
    }

    public static ETaskType[] values() {
        return (ETaskType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
