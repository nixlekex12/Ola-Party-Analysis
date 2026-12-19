package com.yy.hiyo.channel.paidlive;

/* JADX INFO: loaded from: classes7.dex */
public final enum PaidLiveConfigType extends Enum<PaidLiveConfigType> {
    private static final /* synthetic */ PaidLiveConfigType[] $VALUES = null;
    public static final PaidLiveConfigType Number = null;
    public static final PaidLiveConfigType Price = null;

    private static final /* synthetic */ PaidLiveConfigType[] $values() {
        return new PaidLiveConfigType[]{Number, Price};
    }

    static {
        Number = new PaidLiveConfigType("Number", 0);
        Price = new PaidLiveConfigType("Price", 1);
        $VALUES = $values();
    }

    private PaidLiveConfigType(String r1, int r2) {
        super(r1, r2);
    }

    public static PaidLiveConfigType valueOf(String r1) {
        return (PaidLiveConfigType) Enum.valueOf(PaidLiveConfigType.class, r1);
    }

    public static PaidLiveConfigType[] values() {
        return (PaidLiveConfigType[]) $VALUES.clone();
    }
}
