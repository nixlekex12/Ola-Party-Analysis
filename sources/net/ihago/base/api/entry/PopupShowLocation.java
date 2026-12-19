package net.ihago.base.api.entry;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum PopupShowLocation extends Enum<PopupShowLocation> implements WireEnum {
    private static final /* synthetic */ PopupShowLocation[] $VALUES = null;
    public static final ProtoAdapter<PopupShowLocation> ADAPTER = null;
    public static final PopupShowLocation ESL_LUDO_FINISH_BACK = null;
    public static final PopupShowLocation ESL_NONE = null;
    public static final PopupShowLocation UNRECOGNIZED = null;
    private final int value;

    static {
        PopupShowLocation r0 = new PopupShowLocation("ESL_NONE", 0, 0);
        ESL_NONE = r0;
        PopupShowLocation r1 = new PopupShowLocation("ESL_LUDO_FINISH_BACK", 1, 1);
        ESL_LUDO_FINISH_BACK = r1;
        PopupShowLocation r3 = new PopupShowLocation("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new PopupShowLocation[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(PopupShowLocation.class);
    }

    private PopupShowLocation(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PopupShowLocation fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return ESL_LUDO_FINISH_BACK;
    L10:
        return ESL_NONE;
    }

    public static PopupShowLocation valueOf(String r1) {
        return (PopupShowLocation) Enum.valueOf(PopupShowLocation.class, r1);
    }

    public static PopupShowLocation[] values() {
        return (PopupShowLocation[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
