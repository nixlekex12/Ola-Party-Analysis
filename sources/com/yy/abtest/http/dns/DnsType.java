package com.yy.abtest.http.dns;

/* JADX INFO: loaded from: classes5.dex */
public final enum DnsType extends Enum<DnsType> {
    private static final /* synthetic */ DnsType[] $VALUES = null;
    public static final DnsType ASYNC = null;
    public static final DnsType SYNC = null;

    static {
        DnsType r0 = new DnsType("ASYNC", 0);
        ASYNC = r0;
        DnsType r1 = new DnsType("SYNC", 1);
        SYNC = r1;
        $VALUES = new DnsType[]{r0, r1};
    }

    private DnsType(String r1, int r2) {
        super(r1, r2);
    }

    public static DnsType valueOf(String r1) {
        return (DnsType) Enum.valueOf(DnsType.class, r1);
    }

    public static DnsType[] values() {
        return (DnsType[]) $VALUES.clone();
    }
}
