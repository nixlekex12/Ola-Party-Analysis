package net.ihago.base.api.aggregate;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum AggregateGetErrCode extends Enum<AggregateGetErrCode> implements WireEnum {
    private static final /* synthetic */ AggregateGetErrCode[] $VALUES = null;
    public static final ProtoAdapter<AggregateGetErrCode> ADAPTER = null;
    public static final AggregateGetErrCode AGGREGATE_GET_ERR_CODE_FAIL = null;
    public static final AggregateGetErrCode AGGREGATE_GET_ERR_CODE_OK = null;
    public static final AggregateGetErrCode AGGREGATE_GET_ERR_CODE_PARTIAL = null;
    public static final AggregateGetErrCode UNRECOGNIZED = null;
    private final int value;

    static {
        AggregateGetErrCode r0 = new AggregateGetErrCode("AGGREGATE_GET_ERR_CODE_OK", 0, 0);
        AGGREGATE_GET_ERR_CODE_OK = r0;
        AggregateGetErrCode r1 = new AggregateGetErrCode("AGGREGATE_GET_ERR_CODE_PARTIAL", 1, 1001);
        AGGREGATE_GET_ERR_CODE_PARTIAL = r1;
        AggregateGetErrCode r3 = new AggregateGetErrCode("AGGREGATE_GET_ERR_CODE_FAIL", 2, 1002);
        AGGREGATE_GET_ERR_CODE_FAIL = r3;
        AggregateGetErrCode r5 = new AggregateGetErrCode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new AggregateGetErrCode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(AggregateGetErrCode.class);
    }

    private AggregateGetErrCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AggregateGetErrCode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1001) goto L12;
        if (r1 == 1002) goto L10;
        return UNRECOGNIZED;
    L10:
        return AGGREGATE_GET_ERR_CODE_FAIL;
    L12:
        return AGGREGATE_GET_ERR_CODE_PARTIAL;
    L14:
        return AGGREGATE_GET_ERR_CODE_OK;
    }

    public static AggregateGetErrCode valueOf(String r1) {
        return (AggregateGetErrCode) Enum.valueOf(AggregateGetErrCode.class, r1);
    }

    public static AggregateGetErrCode[] values() {
        return (AggregateGetErrCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
