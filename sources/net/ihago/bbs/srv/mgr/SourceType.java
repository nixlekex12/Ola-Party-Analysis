package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum SourceType extends Enum<SourceType> implements WireEnum {
    private static final /* synthetic */ SourceType[] $VALUES = null;
    public static final ProtoAdapter<SourceType> ADAPTER = null;
    public static final SourceType BBS_Source = null;
    public static final SourceType GAME_Source = null;
    public static final SourceType KTV_Source = null;
    public static final SourceType MTV_Source = null;
    public static final SourceType UNRECOGNIZED = null;
    private final int value;

    static {
        SourceType r0 = new SourceType("BBS_Source", 0, 0);
        BBS_Source = r0;
        SourceType r1 = new SourceType("KTV_Source", 1, 1);
        KTV_Source = r1;
        SourceType r3 = new SourceType("GAME_Source", 2, 2);
        GAME_Source = r3;
        SourceType r5 = new SourceType("MTV_Source", 3, 3);
        MTV_Source = r5;
        SourceType r7 = new SourceType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new SourceType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(SourceType.class);
    }

    private SourceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SourceType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return MTV_Source;
    L14:
        return GAME_Source;
    L16:
        return KTV_Source;
    L18:
        return BBS_Source;
    }

    public static SourceType valueOf(String r1) {
        return (SourceType) Enum.valueOf(SourceType.class, r1);
    }

    public static SourceType[] values() {
        return (SourceType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
