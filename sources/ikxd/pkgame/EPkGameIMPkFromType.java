package ikxd.pkgame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EPkGameIMPkFromType extends Enum<EPkGameIMPkFromType> implements WireEnum {
    private static final /* synthetic */ EPkGameIMPkFromType[] $VALUES = null;
    public static final ProtoAdapter<EPkGameIMPkFromType> ADAPTER = null;
    public static final EPkGameIMPkFromType EPkGameIMPkFromTypeIm = null;
    public static final EPkGameIMPkFromType EPkGameIMPkFromTypeNoTargetUID = null;
    public static final EPkGameIMPkFromType EPkGameIMPkFromTypeResult = null;
    public static final EPkGameIMPkFromType EPkGameIMPkNone = null;
    public static final EPkGameIMPkFromType UNRECOGNIZED = null;
    private final int value;

    static {
        EPkGameIMPkFromType r0 = new EPkGameIMPkFromType("EPkGameIMPkNone", 0, 0);
        EPkGameIMPkNone = r0;
        EPkGameIMPkFromType r1 = new EPkGameIMPkFromType("EPkGameIMPkFromTypeIm", 1, 1);
        EPkGameIMPkFromTypeIm = r1;
        EPkGameIMPkFromType r3 = new EPkGameIMPkFromType("EPkGameIMPkFromTypeResult", 2, 2);
        EPkGameIMPkFromTypeResult = r3;
        EPkGameIMPkFromType r5 = new EPkGameIMPkFromType("EPkGameIMPkFromTypeNoTargetUID", 3, 3);
        EPkGameIMPkFromTypeNoTargetUID = r5;
        EPkGameIMPkFromType r7 = new EPkGameIMPkFromType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EPkGameIMPkFromType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EPkGameIMPkFromType.class);
    }

    private EPkGameIMPkFromType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EPkGameIMPkFromType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return EPkGameIMPkFromTypeNoTargetUID;
    L14:
        return EPkGameIMPkFromTypeResult;
    L16:
        return EPkGameIMPkFromTypeIm;
    L18:
        return EPkGameIMPkNone;
    }

    public static EPkGameIMPkFromType valueOf(String r1) {
        return (EPkGameIMPkFromType) Enum.valueOf(EPkGameIMPkFromType.class, r1);
    }

    public static EPkGameIMPkFromType[] values() {
        return (EPkGameIMPkFromType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
