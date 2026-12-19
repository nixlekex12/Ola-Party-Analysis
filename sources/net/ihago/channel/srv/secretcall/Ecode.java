package net.ihago.channel.srv.secretcall;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Ecode extends Enum<Ecode> implements WireEnum {
    private static final /* synthetic */ Ecode[] $VALUES = null;
    public static final ProtoAdapter<Ecode> ADAPTER = null;
    public static final Ecode ECODE_INVITER_WAS_TALKING = null;
    public static final Ecode ECODE_MATCH_INVALID_NOT_ALLOWED = null;
    public static final Ecode ECODE_OK = null;
    public static final Ecode ECODE_OVER_MATCH_COUNT = null;
    public static final Ecode UNRECOGNIZED = null;
    private final int value;

    static {
        Ecode r0 = new Ecode("ECODE_OK", 0, 0);
        ECODE_OK = r0;
        Ecode r1 = new Ecode("ECODE_OVER_MATCH_COUNT", 1, 1000);
        ECODE_OVER_MATCH_COUNT = r1;
        Ecode r3 = new Ecode("ECODE_MATCH_INVALID_NOT_ALLOWED", 2, 1001);
        ECODE_MATCH_INVALID_NOT_ALLOWED = r3;
        Ecode r5 = new Ecode("ECODE_INVITER_WAS_TALKING", 3, 1002);
        ECODE_INVITER_WAS_TALKING = r5;
        Ecode r7 = new Ecode("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new Ecode[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(Ecode.class);
    }

    private Ecode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Ecode fromValue(int r0) {
        if (r0 == 0) goto L13;
        switch(r0) {
            case 1000: goto L11;
            case 1001: goto L9;
            case 1002: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return ECODE_INVITER_WAS_TALKING;
    L9:
        return ECODE_MATCH_INVALID_NOT_ALLOWED;
    L11:
        return ECODE_OVER_MATCH_COUNT;
    L13:
        return ECODE_OK;
    }

    public static Ecode valueOf(String r1) {
        return (Ecode) Enum.valueOf(Ecode.class, r1);
    }

    public static Ecode[] values() {
        return (Ecode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
