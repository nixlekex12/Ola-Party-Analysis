package net.ihago.show.api.pk;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EPkResult extends Enum<EPkResult> implements WireEnum {
    private static final /* synthetic */ EPkResult[] $VALUES = null;
    public static final ProtoAdapter<EPkResult> ADAPTER = null;
    public static final EPkResult EPK_RESULT_LOSE = null;
    public static final EPkResult EPK_RESULT_NONE = null;
    public static final EPkResult EPK_RESULT_TIE = null;
    public static final EPkResult EPK_RESULT_WIN = null;
    public static final EPkResult UNRECOGNIZED = null;
    private final int value;

    static {
        EPkResult r0 = new EPkResult("EPK_RESULT_NONE", 0, 0);
        EPK_RESULT_NONE = r0;
        EPkResult r1 = new EPkResult("EPK_RESULT_WIN", 1, 1);
        EPK_RESULT_WIN = r1;
        EPkResult r3 = new EPkResult("EPK_RESULT_LOSE", 2, 2);
        EPK_RESULT_LOSE = r3;
        EPkResult r5 = new EPkResult("EPK_RESULT_TIE", 3, 3);
        EPK_RESULT_TIE = r5;
        EPkResult r7 = new EPkResult("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EPkResult[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EPkResult.class);
    }

    private EPkResult(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EPkResult fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return EPK_RESULT_TIE;
    L14:
        return EPK_RESULT_LOSE;
    L16:
        return EPK_RESULT_WIN;
    L18:
        return EPK_RESULT_NONE;
    }

    public static EPkResult valueOf(String r1) {
        return (EPkResult) Enum.valueOf(EPkResult.class, r1);
    }

    public static EPkResult[] values() {
        return (EPkResult[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
