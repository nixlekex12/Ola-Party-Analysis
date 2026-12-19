package net.ihago.money.api.anchorlevel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECharmViewerUpdateType extends Enum<ECharmViewerUpdateType> implements WireEnum {
    private static final /* synthetic */ ECharmViewerUpdateType[] $VALUES = null;
    public static final ProtoAdapter<ECharmViewerUpdateType> ADAPTER = null;
    public static final ECharmViewerUpdateType UNRECOGNIZED = null;
    public static final ECharmViewerUpdateType UPDATE_INCR = null;
    public static final ECharmViewerUpdateType UPDATE_NOTHING = null;
    public static final ECharmViewerUpdateType UPDATE_OVERRIDE = null;
    public static final ECharmViewerUpdateType UPDATE_REGET = null;
    private final int value;

    static {
        ECharmViewerUpdateType r0 = new ECharmViewerUpdateType("UPDATE_NOTHING", 0, 0);
        UPDATE_NOTHING = r0;
        ECharmViewerUpdateType r1 = new ECharmViewerUpdateType("UPDATE_REGET", 1, 1);
        UPDATE_REGET = r1;
        ECharmViewerUpdateType r3 = new ECharmViewerUpdateType("UPDATE_OVERRIDE", 2, 2);
        UPDATE_OVERRIDE = r3;
        ECharmViewerUpdateType r5 = new ECharmViewerUpdateType("UPDATE_INCR", 3, 3);
        UPDATE_INCR = r5;
        ECharmViewerUpdateType r7 = new ECharmViewerUpdateType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ECharmViewerUpdateType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECharmViewerUpdateType.class);
    }

    private ECharmViewerUpdateType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECharmViewerUpdateType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return UPDATE_INCR;
    L14:
        return UPDATE_OVERRIDE;
    L16:
        return UPDATE_REGET;
    L18:
        return UPDATE_NOTHING;
    }

    public static ECharmViewerUpdateType valueOf(String r1) {
        return (ECharmViewerUpdateType) Enum.valueOf(ECharmViewerUpdateType.class, r1);
    }

    public static ECharmViewerUpdateType[] values() {
        return (ECharmViewerUpdateType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
