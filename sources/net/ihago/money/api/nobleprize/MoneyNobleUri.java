package net.ihago.money.api.nobleprize;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MoneyNobleUri extends Enum<MoneyNobleUri> implements WireEnum {
    private static final /* synthetic */ MoneyNobleUri[] $VALUES = null;
    public static final ProtoAdapter<MoneyNobleUri> ADAPTER = null;
    public static final MoneyNobleUri UNRECOGNIZED = null;
    public static final MoneyNobleUri kUriIssueShout = null;
    public static final MoneyNobleUri kUriNone = null;
    public static final MoneyNobleUri kUriShoutMsg = null;
    private final int value;

    static {
        MoneyNobleUri r0 = new MoneyNobleUri("kUriNone", 0, 0);
        kUriNone = r0;
        MoneyNobleUri r1 = new MoneyNobleUri("kUriShoutMsg", 1, 1);
        kUriShoutMsg = r1;
        MoneyNobleUri r3 = new MoneyNobleUri("kUriIssueShout", 2, 2);
        kUriIssueShout = r3;
        MoneyNobleUri r5 = new MoneyNobleUri("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new MoneyNobleUri[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(MoneyNobleUri.class);
    }

    private MoneyNobleUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MoneyNobleUri fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return kUriIssueShout;
    L12:
        return kUriShoutMsg;
    L14:
        return kUriNone;
    }

    public static MoneyNobleUri valueOf(String r1) {
        return (MoneyNobleUri) Enum.valueOf(MoneyNobleUri.class, r1);
    }

    public static MoneyNobleUri[] values() {
        return (MoneyNobleUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
