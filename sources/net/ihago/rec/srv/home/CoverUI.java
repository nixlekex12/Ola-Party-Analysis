package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum CoverUI extends Enum<CoverUI> implements WireEnum {
    private static final /* synthetic */ CoverUI[] $VALUES = null;
    public static final ProtoAdapter<CoverUI> ADAPTER = null;
    public static final CoverUI COVERUINONE = null;
    public static final CoverUI COVERUIPICCOVER = null;
    public static final CoverUI UNRECOGNIZED = null;
    private final int value;

    static {
        CoverUI r0 = new CoverUI("COVERUINONE", 0, 0);
        COVERUINONE = r0;
        CoverUI r1 = new CoverUI("COVERUIPICCOVER", 1, 1);
        COVERUIPICCOVER = r1;
        CoverUI r3 = new CoverUI("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new CoverUI[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(CoverUI.class);
    }

    private CoverUI(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static CoverUI fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return COVERUIPICCOVER;
    L10:
        return COVERUINONE;
    }

    public static CoverUI valueOf(String r1) {
        return (CoverUI) Enum.valueOf(CoverUI.class, r1);
    }

    public static CoverUI[] values() {
        return (CoverUI[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
