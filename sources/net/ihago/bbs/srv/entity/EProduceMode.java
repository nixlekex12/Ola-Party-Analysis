package net.ihago.bbs.srv.entity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EProduceMode extends Enum<EProduceMode> implements WireEnum {
    private static final /* synthetic */ EProduceMode[] $VALUES = null;
    public static final ProtoAdapter<EProduceMode> ADAPTER = null;
    public static final EProduceMode EProduceModeNone = null;
    public static final EProduceMode EProduceModeSelfie = null;
    public static final EProduceMode EProduceModeUpload = null;
    public static final EProduceMode UNRECOGNIZED = null;
    private final int value;

    static {
        EProduceMode r0 = new EProduceMode("EProduceModeNone", 0, 0);
        EProduceModeNone = r0;
        EProduceMode r1 = new EProduceMode("EProduceModeUpload", 1, 1);
        EProduceModeUpload = r1;
        EProduceMode r3 = new EProduceMode("EProduceModeSelfie", 2, 2);
        EProduceModeSelfie = r3;
        EProduceMode r5 = new EProduceMode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EProduceMode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EProduceMode.class);
    }

    private EProduceMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EProduceMode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return EProduceModeSelfie;
    L12:
        return EProduceModeUpload;
    L14:
        return EProduceModeNone;
    }

    public static EProduceMode valueOf(String r1) {
        return (EProduceMode) Enum.valueOf(EProduceMode.class, r1);
    }

    public static EProduceMode[] values() {
        return (EProduceMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
