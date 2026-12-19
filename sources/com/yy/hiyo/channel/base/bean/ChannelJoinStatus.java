package com.yy.hiyo.channel.base.bean;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes6.dex */
public final enum ChannelJoinStatus extends Enum<ChannelJoinStatus> {
    private static final /* synthetic */ ChannelJoinStatus[] $VALUES = null;
    public static final ChannelJoinStatus JOINED = null;
    public static final ChannelJoinStatus NOT_JOINED = null;
    public static final ChannelJoinStatus UNKNOWN = null;
    public static final ChannelJoinStatus VERIFYING = null;

    private static final /* synthetic */ ChannelJoinStatus[] $values() {
        return new ChannelJoinStatus[]{JOINED, NOT_JOINED, VERIFYING, UNKNOWN};
    }

    static {
        JOINED = new ChannelJoinStatus("JOINED", 0);
        NOT_JOINED = new ChannelJoinStatus("NOT_JOINED", 1);
        VERIFYING = new ChannelJoinStatus("VERIFYING", 2);
        UNKNOWN = new ChannelJoinStatus(GrsBaseInfo.CountryCodeSource.UNKNOWN, 3);
        $VALUES = $values();
    }

    private ChannelJoinStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static ChannelJoinStatus valueOf(String r1) {
        return (ChannelJoinStatus) Enum.valueOf(ChannelJoinStatus.class, r1);
    }

    public static ChannelJoinStatus[] values() {
        return (ChannelJoinStatus[]) $VALUES.clone();
    }
}
