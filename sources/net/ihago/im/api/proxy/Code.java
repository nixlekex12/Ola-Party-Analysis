package net.ihago.im.api.proxy;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Code extends Enum<Code> implements WireEnum {
    private static final /* synthetic */ Code[] $VALUES = null;
    public static final ProtoAdapter<Code> ADAPTER = null;
    public static final Code UNRECOGNIZED = null;
    public static final Code kInternalServerError = null;
    public static final Code kOk = null;
    public static final Code kServiceUnavailable = null;
    private final int value;

    static {
        Code r0 = new Code("kOk", 0, 0);
        kOk = r0;
        Code r1 = new Code("kInternalServerError", 1, 4000);
        kInternalServerError = r1;
        Code r3 = new Code("kServiceUnavailable", 2, 4001);
        kServiceUnavailable = r3;
        Code r5 = new Code("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new Code[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(Code.class);
    }

    private Code(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Code fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 4000) goto L12;
        if (r1 == 4001) goto L10;
        return UNRECOGNIZED;
    L10:
        return kServiceUnavailable;
    L12:
        return kInternalServerError;
    L14:
        return kOk;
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
