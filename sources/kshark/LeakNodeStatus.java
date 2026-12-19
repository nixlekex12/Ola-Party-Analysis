package kshark;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final enum LeakNodeStatus extends Enum<LeakNodeStatus> {
    private static final /* synthetic */ LeakNodeStatus[] $VALUES = null;
    public static final LeakNodeStatus LEAKING = null;
    public static final LeakNodeStatus NOT_LEAKING = null;
    public static final LeakNodeStatus UNKNOWN = null;

    private static final /* synthetic */ LeakNodeStatus[] $values() {
        return new LeakNodeStatus[]{NOT_LEAKING, LEAKING, UNKNOWN};
    }

    static {
        NOT_LEAKING = new LeakNodeStatus("NOT_LEAKING", 0);
        LEAKING = new LeakNodeStatus("LEAKING", 1);
        UNKNOWN = new LeakNodeStatus(GrsBaseInfo.CountryCodeSource.UNKNOWN, 2);
        $VALUES = $values();
    }

    private LeakNodeStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static LeakNodeStatus valueOf(String r1) {
        return (LeakNodeStatus) Enum.valueOf(LeakNodeStatus.class, r1);
    }

    public static LeakNodeStatus[] values() {
        return (LeakNodeStatus[]) $VALUES.clone();
    }
}
