package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum UGCFilterMode extends Enum<UGCFilterMode> implements WireEnum {
    private static final /* synthetic */ UGCFilterMode[] $VALUES = null;
    public static final ProtoAdapter<UGCFilterMode> ADAPTER = null;
    public static final UGCFilterMode UGCFilterModeAll = null;
    public static final UGCFilterMode UGCFilterModeNoUGC = null;
    public static final UGCFilterMode UGCFilterModeNone = null;
    public static final UGCFilterMode UGCFilterModeOnlyUGC = null;
    public static final UGCFilterMode UNRECOGNIZED = null;
    private final int value;

    static {
        UGCFilterMode r0 = new UGCFilterMode("UGCFilterModeNone", 0, 0);
        UGCFilterModeNone = r0;
        UGCFilterMode r1 = new UGCFilterMode("UGCFilterModeNoUGC", 1, 1);
        UGCFilterModeNoUGC = r1;
        UGCFilterMode r3 = new UGCFilterMode("UGCFilterModeOnlyUGC", 2, 2);
        UGCFilterModeOnlyUGC = r3;
        UGCFilterMode r5 = new UGCFilterMode("UGCFilterModeAll", 3, 3);
        UGCFilterModeAll = r5;
        UGCFilterMode r7 = new UGCFilterMode("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new UGCFilterMode[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(UGCFilterMode.class);
    }

    private UGCFilterMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static UGCFilterMode fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return UGCFilterModeAll;
    L14:
        return UGCFilterModeOnlyUGC;
    L16:
        return UGCFilterModeNoUGC;
    L18:
        return UGCFilterModeNone;
    }

    public static UGCFilterMode valueOf(String r1) {
        return (UGCFilterMode) Enum.valueOf(UGCFilterMode.class, r1);
    }

    public static UGCFilterMode[] values() {
        return (UGCFilterMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
