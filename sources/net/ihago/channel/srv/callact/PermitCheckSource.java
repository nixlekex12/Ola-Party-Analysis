package net.ihago.channel.srv.callact;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum PermitCheckSource extends Enum<PermitCheckSource> implements WireEnum {
    private static final /* synthetic */ PermitCheckSource[] $VALUES = null;
    public static final ProtoAdapter<PermitCheckSource> ADAPTER = null;
    public static final PermitCheckSource PCS_ACTIVE_RECOMMEND = null;
    public static final PermitCheckSource PCS_ACTIVE_RECOMMEND_CLICK = null;
    public static final PermitCheckSource PCS_DDL_CREATE = null;
    public static final PermitCheckSource PCS_NONE = null;
    public static final PermitCheckSource PCS_ROOM = null;
    public static final PermitCheckSource PCS_ROOM_CREATE = null;
    public static final PermitCheckSource UNRECOGNIZED = null;
    private final int value;

    static {
        PermitCheckSource r0 = new PermitCheckSource("PCS_NONE", 0, 0);
        PCS_NONE = r0;
        PermitCheckSource r1 = new PermitCheckSource("PCS_ROOM", 1, 1);
        PCS_ROOM = r1;
        PermitCheckSource r3 = new PermitCheckSource("PCS_ACTIVE_RECOMMEND", 2, 2);
        PCS_ACTIVE_RECOMMEND = r3;
        PermitCheckSource r5 = new PermitCheckSource("PCS_DDL_CREATE", 3, 3);
        PCS_DDL_CREATE = r5;
        PermitCheckSource r7 = new PermitCheckSource("PCS_ACTIVE_RECOMMEND_CLICK", 4, 4);
        PCS_ACTIVE_RECOMMEND_CLICK = r7;
        PermitCheckSource r9 = new PermitCheckSource("PCS_ROOM_CREATE", 5, 5);
        PCS_ROOM_CREATE = r9;
        PermitCheckSource r11 = new PermitCheckSource("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new PermitCheckSource[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(PermitCheckSource.class);
    }

    private PermitCheckSource(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PermitCheckSource fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return PCS_ROOM_CREATE;
    L18:
        return PCS_ACTIVE_RECOMMEND_CLICK;
    L20:
        return PCS_DDL_CREATE;
    L22:
        return PCS_ACTIVE_RECOMMEND;
    L24:
        return PCS_ROOM;
    L26:
        return PCS_NONE;
    }

    public static PermitCheckSource valueOf(String r1) {
        return (PermitCheckSource) Enum.valueOf(PermitCheckSource.class, r1);
    }

    public static PermitCheckSource[] values() {
        return (PermitCheckSource[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
