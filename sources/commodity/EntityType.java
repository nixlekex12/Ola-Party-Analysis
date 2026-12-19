package commodity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EntityType extends Enum<EntityType> implements WireEnum {
    private static final /* synthetic */ EntityType[] $VALUES = null;
    public static final ProtoAdapter<EntityType> ADAPTER = null;
    public static final EntityType EntityTypeChannel = null;
    public static final EntityType EntityTypeMember = null;
    public static final EntityType EntityTypeNone = null;
    public static final EntityType EntityTypeOpenID = null;
    public static final EntityType EntityTypeSystem = null;
    public static final EntityType EntityTypeUser = null;
    public static final EntityType UNRECOGNIZED = null;
    private final int value;

    static {
        EntityType r0 = new EntityType("EntityTypeNone", 0, 0);
        EntityTypeNone = r0;
        EntityType r1 = new EntityType("EntityTypeUser", 1, 1);
        EntityTypeUser = r1;
        EntityType r3 = new EntityType("EntityTypeChannel", 2, 2);
        EntityTypeChannel = r3;
        EntityType r5 = new EntityType("EntityTypeOpenID", 3, 3);
        EntityTypeOpenID = r5;
        EntityType r7 = new EntityType("EntityTypeSystem", 4, 4);
        EntityTypeSystem = r7;
        EntityType r9 = new EntityType("EntityTypeMember", 5, 5);
        EntityTypeMember = r9;
        EntityType r11 = new EntityType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new EntityType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(EntityType.class);
    }

    private EntityType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EntityType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return EntityTypeMember;
    L18:
        return EntityTypeSystem;
    L20:
        return EntityTypeOpenID;
    L22:
        return EntityTypeChannel;
    L24:
        return EntityTypeUser;
    L26:
        return EntityTypeNone;
    }

    public static EntityType valueOf(String r1) {
        return (EntityType) Enum.valueOf(EntityType.class, r1);
    }

    public static EntityType[] values() {
        return (EntityType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
