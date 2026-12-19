package net.ihago.base.api.entry;

import com.inmobi.commons.core.configs.CrashConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EEntryLoc extends Enum<EEntryLoc> implements WireEnum {
    private static final /* synthetic */ EEntryLoc[] $VALUES = null;
    public static final ProtoAdapter<EEntryLoc> ADAPTER = null;
    public static final EEntryLoc EEL_ICON_GAME = null;
    public static final EEntryLoc EEL_MULTI_ICON_PARTY = null;
    public static final EEntryLoc EEL_NONE = null;
    public static final EEntryLoc EEL_POP_GAME = null;
    public static final EEntryLoc EEL_POP_PARTY = null;
    public static final EEntryLoc UNRECOGNIZED = null;
    private final int value;

    static {
        EEntryLoc r0 = new EEntryLoc("EEL_NONE", 0, 0);
        EEL_NONE = r0;
        EEntryLoc r1 = new EEntryLoc("EEL_POP_PARTY", 1, 1);
        EEL_POP_PARTY = r1;
        EEntryLoc r3 = new EEntryLoc("EEL_POP_GAME", 2, 2);
        EEL_POP_GAME = r3;
        EEntryLoc r5 = new EEntryLoc("EEL_ICON_GAME", 3, 101);
        EEL_ICON_GAME = r5;
        EEntryLoc r7 = new EEntryLoc("EEL_MULTI_ICON_PARTY", 4, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        EEL_MULTI_ICON_PARTY = r7;
        EEntryLoc r9 = new EEntryLoc("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new EEntryLoc[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(EEntryLoc.class);
    }

    private EEntryLoc(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EEntryLoc fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 101) goto L16;
        if (r1 == 200) goto L14;
        return UNRECOGNIZED;
    L14:
        return EEL_MULTI_ICON_PARTY;
    L16:
        return EEL_ICON_GAME;
    L18:
        return EEL_POP_GAME;
    L20:
        return EEL_POP_PARTY;
    L22:
        return EEL_NONE;
    }

    public static EEntryLoc valueOf(String r1) {
        return (EEntryLoc) Enum.valueOf(EEntryLoc.class, r1);
    }

    public static EEntryLoc[] values() {
        return (EEntryLoc[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
