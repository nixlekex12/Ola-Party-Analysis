package tv.athena.live.api.wath;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final enum AudienceCDNStatus extends Enum<AudienceCDNStatus> {
    private static final /* synthetic */ AudienceCDNStatus[] $VALUES = null;
    public static final AudienceCDNStatus END = null;
    public static final AudienceCDNStatus READY = null;
    public static final AudienceCDNStatus WAIT = null;

    static {
        AudienceCDNStatus r1 = new AudienceCDNStatus("END", 0);
        END = r1;
        AudienceCDNStatus r2 = new AudienceCDNStatus("WAIT", 1);
        WAIT = r2;
        AudienceCDNStatus r3 = new AudienceCDNStatus("READY", 2);
        READY = r3;
        $VALUES = new AudienceCDNStatus[]{r1, r2, r3};
    }

    private AudienceCDNStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static AudienceCDNStatus valueOf(String r1) {
        return (AudienceCDNStatus) Enum.valueOf(AudienceCDNStatus.class, r1);
    }

    public static AudienceCDNStatus[] values() {
        return (AudienceCDNStatus[]) $VALUES.clone();
    }
}
