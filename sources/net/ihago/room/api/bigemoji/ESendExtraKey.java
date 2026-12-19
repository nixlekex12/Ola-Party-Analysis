package net.ihago.room.api.bigemoji;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ESendExtraKey extends Enum<ESendExtraKey> implements WireEnum {
    private static final /* synthetic */ ESendExtraKey[] $VALUES = null;
    public static final ProtoAdapter<ESendExtraKey> ADAPTER = null;
    public static final ESendExtraKey EKeyNone = null;
    public static final ESendExtraKey EKeySequence = null;
    public static final ESendExtraKey UNRECOGNIZED = null;
    private final int value;

    static {
        ESendExtraKey r0 = new ESendExtraKey("EKeyNone", 0, 0);
        EKeyNone = r0;
        ESendExtraKey r1 = new ESendExtraKey("EKeySequence", 1, 1);
        EKeySequence = r1;
        ESendExtraKey r3 = new ESendExtraKey("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ESendExtraKey[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ESendExtraKey.class);
    }

    private ESendExtraKey(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ESendExtraKey fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return EKeySequence;
    L10:
        return EKeyNone;
    }

    public static ESendExtraKey valueOf(String r1) {
        return (ESendExtraKey) Enum.valueOf(ESendExtraKey.class, r1);
    }

    public static ESendExtraKey[] values() {
        return (ESendExtraKey[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
