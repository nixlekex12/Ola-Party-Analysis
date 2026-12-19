package tv.athena.live.component.business.roomInfov2;

import kotlin.Metadata;
import tv.athena.live.basesdk.liveroom.ApplicationStatus;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final /* synthetic */ class b {
    public static final /* synthetic */ int[] a = null;

    static {
        int[] r0 = new int[ApplicationStatus.Status.values().length];
        a = r0;
        r0[ApplicationStatus.Status.ONBACKGROUND.ordinal()] = 1;
        r0[ApplicationStatus.Status.ONFOREGROUND.ordinal()] = 2;
    }
}
