package net.ihago.im.api.proxy;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RevokeOption extends Enum<RevokeOption> implements WireEnum {
    private static final /* synthetic */ RevokeOption[] $VALUES = null;
    public static final ProtoAdapter<RevokeOption> ADAPTER = null;
    public static final RevokeOption UNRECOGNIZED = null;
    public static final RevokeOption kMarkMessage = null;
    public static final RevokeOption kRemoveMessage = null;
    private final int value;

    static {
        RevokeOption r0 = new RevokeOption("kRemoveMessage", 0, 0);
        kRemoveMessage = r0;
        RevokeOption r1 = new RevokeOption("kMarkMessage", 1, 1);
        kMarkMessage = r1;
        RevokeOption r3 = new RevokeOption("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new RevokeOption[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(RevokeOption.class);
    }

    private RevokeOption(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RevokeOption fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return kMarkMessage;
    L10:
        return kRemoveMessage;
    }

    public static RevokeOption valueOf(String r1) {
        return (RevokeOption) Enum.valueOf(RevokeOption.class, r1);
    }

    public static RevokeOption[] values() {
        return (RevokeOption[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
