package net.ihago.money.api.roommsg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ShapeType extends Enum<ShapeType> implements WireEnum {
    private static final /* synthetic */ ShapeType[] $VALUES = null;
    public static final ProtoAdapter<ShapeType> ADAPTER = null;
    public static final ShapeType UNRECOGNIZED = null;
    public static final ShapeType kShapeTypeCircular = null;
    public static final ShapeType kShapeTypeNone = null;
    public static final ShapeType kShapeTypeSquare = null;
    private final int value;

    static {
        ShapeType r0 = new ShapeType("kShapeTypeNone", 0, 0);
        kShapeTypeNone = r0;
        ShapeType r1 = new ShapeType("kShapeTypeCircular", 1, 1);
        kShapeTypeCircular = r1;
        ShapeType r3 = new ShapeType("kShapeTypeSquare", 2, 2);
        kShapeTypeSquare = r3;
        ShapeType r5 = new ShapeType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ShapeType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ShapeType.class);
    }

    private ShapeType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ShapeType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return kShapeTypeSquare;
    L12:
        return kShapeTypeCircular;
    L14:
        return kShapeTypeNone;
    }

    public static ShapeType valueOf(String r1) {
        return (ShapeType) Enum.valueOf(ShapeType.class, r1);
    }

    public static ShapeType[] values() {
        return (ShapeType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
