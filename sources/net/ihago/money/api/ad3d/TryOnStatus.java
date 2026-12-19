package net.ihago.money.api.ad3d;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TryOnStatus extends Enum<TryOnStatus> implements WireEnum {
    private static final /* synthetic */ TryOnStatus[] $VALUES = null;
    public static final ProtoAdapter<TryOnStatus> ADAPTER = null;
    public static final TryOnStatus TRYON_STATUS_NONE = null;
    public static final TryOnStatus TRYON_STATUS_NOT_TYRONED = null;
    public static final TryOnStatus TRYON_STATUS_TYRONED = null;
    public static final TryOnStatus UNRECOGNIZED = null;
    private final int value;

    static {
        TryOnStatus r0 = new TryOnStatus("TRYON_STATUS_NONE", 0, 0);
        TRYON_STATUS_NONE = r0;
        TryOnStatus r1 = new TryOnStatus("TRYON_STATUS_NOT_TYRONED", 1, 1);
        TRYON_STATUS_NOT_TYRONED = r1;
        TryOnStatus r3 = new TryOnStatus("TRYON_STATUS_TYRONED", 2, 2);
        TRYON_STATUS_TYRONED = r3;
        TryOnStatus r5 = new TryOnStatus("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new TryOnStatus[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(TryOnStatus.class);
    }

    private TryOnStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TryOnStatus fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return TRYON_STATUS_TYRONED;
    L12:
        return TRYON_STATUS_NOT_TYRONED;
    L14:
        return TRYON_STATUS_NONE;
    }

    public static TryOnStatus valueOf(String r1) {
        return (TryOnStatus) Enum.valueOf(TryOnStatus.class, r1);
    }

    public static TryOnStatus[] values() {
        return (TryOnStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
