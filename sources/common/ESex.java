package common;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ESex extends Enum<ESex> implements WireEnum {
    private static final /* synthetic */ ESex[] $VALUES = null;
    public static final ProtoAdapter<ESex> ADAPTER = null;
    public static final ESex UNRECOGNIZED = null;
    public static final ESex kSexAll = null;
    public static final ESex kSexFemale = null;
    public static final ESex kSexMale = null;
    private final int value;

    static {
        ESex r0 = new ESex("kSexFemale", 0, 0);
        kSexFemale = r0;
        ESex r1 = new ESex("kSexMale", 1, 1);
        kSexMale = r1;
        ESex r3 = new ESex("kSexAll", 2, 2);
        kSexAll = r3;
        ESex r5 = new ESex("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ESex[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ESex.class);
    }

    private ESex(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ESex fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return kSexAll;
    L12:
        return kSexMale;
    L14:
        return kSexFemale;
    }

    public static ESex valueOf(String r1) {
        return (ESex) Enum.valueOf(ESex.class, r1);
    }

    public static ESex[] values() {
        return (ESex[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
