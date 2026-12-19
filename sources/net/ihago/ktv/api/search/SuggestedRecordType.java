package net.ihago.ktv.api.search;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SuggestedRecordType extends Enum<SuggestedRecordType> implements WireEnum {
    private static final /* synthetic */ SuggestedRecordType[] $VALUES = null;
    public static final ProtoAdapter<SuggestedRecordType> ADAPTER = null;
    public static final SuggestedRecordType UNRECOGNIZED = null;
    public static final SuggestedRecordType kSuggestedIsSinger = null;
    public static final SuggestedRecordType kSuggestedIsSong = null;
    private final int value;

    static {
        SuggestedRecordType r0 = new SuggestedRecordType("kSuggestedIsSong", 0, 0);
        kSuggestedIsSong = r0;
        SuggestedRecordType r1 = new SuggestedRecordType("kSuggestedIsSinger", 1, 1);
        kSuggestedIsSinger = r1;
        SuggestedRecordType r3 = new SuggestedRecordType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new SuggestedRecordType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(SuggestedRecordType.class);
    }

    private SuggestedRecordType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SuggestedRecordType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return kSuggestedIsSinger;
    L10:
        return kSuggestedIsSong;
    }

    public static SuggestedRecordType valueOf(String r1) {
        return (SuggestedRecordType) Enum.valueOf(SuggestedRecordType.class, r1);
    }

    public static SuggestedRecordType[] values() {
        return (SuggestedRecordType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
