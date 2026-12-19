package ikxd.pkgame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum RoomTemplate extends Enum<RoomTemplate> implements WireEnum {
    private static final /* synthetic */ RoomTemplate[] $VALUES = null;
    public static final ProtoAdapter<RoomTemplate> ADAPTER = null;
    public static final RoomTemplate UNRECOGNIZED = null;
    public static final RoomTemplate k_room_template_default = null;
    public static final RoomTemplate k_room_template_diy = null;
    public static final RoomTemplate k_room_template_none = null;
    public static final RoomTemplate k_room_template_team = null;
    private final int value;

    static {
        RoomTemplate r0 = new RoomTemplate("k_room_template_none", 0, 0);
        k_room_template_none = r0;
        RoomTemplate r1 = new RoomTemplate("k_room_template_default", 1, 1);
        k_room_template_default = r1;
        RoomTemplate r3 = new RoomTemplate("k_room_template_diy", 2, 2);
        k_room_template_diy = r3;
        RoomTemplate r5 = new RoomTemplate("k_room_template_team", 3, 3);
        k_room_template_team = r5;
        RoomTemplate r7 = new RoomTemplate("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new RoomTemplate[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(RoomTemplate.class);
    }

    private RoomTemplate(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RoomTemplate fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return k_room_template_team;
    L14:
        return k_room_template_diy;
    L16:
        return k_room_template_default;
    L18:
        return k_room_template_none;
    }

    public static RoomTemplate valueOf(String r1) {
        return (RoomTemplate) Enum.valueOf(RoomTemplate.class, r1);
    }

    public static RoomTemplate[] values() {
        return (RoomTemplate[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
