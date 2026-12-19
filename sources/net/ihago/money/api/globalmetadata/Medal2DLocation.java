package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Medal2DLocation extends Enum<Medal2DLocation> implements WireEnum {
    private static final /* synthetic */ Medal2DLocation[] $VALUES = null;
    public static final ProtoAdapter<Medal2DLocation> ADAPTER = null;
    public static final Medal2DLocation Medal2DDefineText = null;
    public static final Medal2DLocation Medal2DLocationActivity = null;
    public static final Medal2DLocation Medal2DLocationLevel = null;
    public static final Medal2DLocation Medal2DLocationNone = null;
    public static final Medal2DLocation Medal2DLocationOperate = null;
    public static final Medal2DLocation UNRECOGNIZED = null;
    private final int value;

    static {
        Medal2DLocation r0 = new Medal2DLocation("Medal2DLocationNone", 0, 0);
        Medal2DLocationNone = r0;
        Medal2DLocation r1 = new Medal2DLocation("Medal2DLocationLevel", 1, 1);
        Medal2DLocationLevel = r1;
        Medal2DLocation r3 = new Medal2DLocation("Medal2DLocationOperate", 2, 2);
        Medal2DLocationOperate = r3;
        Medal2DLocation r5 = new Medal2DLocation("Medal2DLocationActivity", 3, 3);
        Medal2DLocationActivity = r5;
        Medal2DLocation r7 = new Medal2DLocation("Medal2DDefineText", 4, 4);
        Medal2DDefineText = r7;
        Medal2DLocation r9 = new Medal2DLocation("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new Medal2DLocation[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(Medal2DLocation.class);
    }

    private Medal2DLocation(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Medal2DLocation fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return Medal2DDefineText;
    L16:
        return Medal2DLocationActivity;
    L18:
        return Medal2DLocationOperate;
    L20:
        return Medal2DLocationLevel;
    L22:
        return Medal2DLocationNone;
    }

    public static Medal2DLocation valueOf(String r1) {
        return (Medal2DLocation) Enum.valueOf(Medal2DLocation.class, r1);
    }

    public static Medal2DLocation[] values() {
        return (Medal2DLocation[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
