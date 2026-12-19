package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum SceneType extends Enum<SceneType> implements WireEnum {
    private static final /* synthetic */ SceneType[] $VALUES = null;
    public static final ProtoAdapter<SceneType> ADAPTER = null;
    public static final SceneType PT_25D = null;
    public static final SceneType PT_3D = null;
    public static final SceneType PT_NONE = null;
    public static final SceneType UNRECOGNIZED = null;
    private final int value;

    static {
        SceneType r0 = new SceneType("PT_NONE", 0, 0);
        PT_NONE = r0;
        SceneType r1 = new SceneType("PT_3D", 1, 1);
        PT_3D = r1;
        SceneType r3 = new SceneType("PT_25D", 2, 2);
        PT_25D = r3;
        SceneType r5 = new SceneType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new SceneType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(SceneType.class);
    }

    private SceneType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SceneType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return PT_25D;
    L12:
        return PT_3D;
    L14:
        return PT_NONE;
    }

    public static SceneType valueOf(String r1) {
        return (SceneType) Enum.valueOf(SceneType.class, r1);
    }

    public static SceneType[] values() {
        return (SceneType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
