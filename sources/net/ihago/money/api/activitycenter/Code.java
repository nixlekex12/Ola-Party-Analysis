package net.ihago.money.api.activitycenter;

import com.facebook.ads.AdError;
import com.google.android.gms.location.LocationRequest;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Code extends Enum<Code> implements WireEnum {
    private static final /* synthetic */ Code[] $VALUES = null;
    public static final ProtoAdapter<Code> ADAPTER = null;
    public static final Code FrequenceError = null;
    public static final Code MysqlCommitError = null;
    public static final Code MysqlDuplicateEntry = null;
    public static final Code MysqlOpError = null;
    public static final Code MysqlTransactionBegin = null;
    public static final Code Ok = null;
    public static final Code ParamError = null;
    public static final Code RecordNotExist = null;
    public static final Code S2sCallError = null;
    public static final Code ServerError = null;
    public static final Code UNRECOGNIZED = null;
    private final int value;

    static {
        Code r0 = new Code("Ok", 0, 0);
        Ok = r0;
        Code r1 = new Code("ServerError", 1, 100);
        ServerError = r1;
        Code r3 = new Code("FrequenceError", 2, 101);
        FrequenceError = r3;
        Code r5 = new Code("RecordNotExist", 3, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        RecordNotExist = r5;
        Code r7 = new Code("S2sCallError", 4, 103);
        S2sCallError = r7;
        Code r9 = new Code("ParamError", 5, LocationRequest.PRIORITY_LOW_POWER);
        ParamError = r9;
        Code r11 = new Code("MysqlDuplicateEntry", 6, 1062);
        MysqlDuplicateEntry = r11;
        Code r13 = new Code("MysqlTransactionBegin", 7, AdError.SERVER_ERROR_CODE);
        MysqlTransactionBegin = r13;
        Code r12 = new Code("MysqlCommitError", 8, AdError.INTERNAL_ERROR_CODE);
        MysqlCommitError = r12;
        Code r10 = new Code("MysqlOpError", 9, AdError.CACHE_ERROR_CODE);
        MysqlOpError = r10;
        Code r8 = new Code("UNRECOGNIZED", 10, -1);
        UNRECOGNIZED = r8;
        $VALUES = new Code[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(Code.class);
    }

    private Code(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Code fromValue(int r1) {
        if (r1 == 0) goto L28;
        if (r1 == 1062) goto L26;
        switch(r1) {
            case 100: goto L24;
            case 101: goto L22;
            case 102: goto L20;
            case 103: goto L18;
            case 104: goto L16;
            default: goto L6;
        };
    L6:
        switch(r1) {
            case 2000: goto L14;
            case 2001: goto L12;
            case 2002: goto L10;
            default: goto L8;
        };
    L8:
        return UNRECOGNIZED;
    L10:
        return MysqlOpError;
    L12:
        return MysqlCommitError;
    L14:
        return MysqlTransactionBegin;
    L16:
        return ParamError;
    L18:
        return S2sCallError;
    L20:
        return RecordNotExist;
    L22:
        return FrequenceError;
    L24:
        return ServerError;
    L26:
        return MysqlDuplicateEntry;
    L28:
        return Ok;
    }

    public static Code valueOf(String r1) {
        return (Code) Enum.valueOf(Code.class, r1);
    }

    public static Code[] values() {
        return (Code[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
