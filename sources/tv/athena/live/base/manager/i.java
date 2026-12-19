package tv.athena.live.base.manager;

import kotlin.Metadata;
import tv.athena.live.base.LiveRoomBzMode;
import tv.athena.live.basesdk.liveroom.ApplicationStatus;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final /* synthetic */ class i {
    public static final /* synthetic */ int[] a = null;
    public static final /* synthetic */ int[] b = null;

    static {
        int[] r0 = new int[LiveRoomBzMode.values().length];
        a = r0;
        r0[LiveRoomBzMode.PURESDK.ordinal()] = 1;
        r0[LiveRoomBzMode.NORMAL.ordinal()] = 2;
        int[] r1 = new int[ApplicationStatus.Status.values().length];
        b = r1;
        r1[ApplicationStatus.Status.ONBACKGROUND.ordinal()] = 1;
        r1[ApplicationStatus.Status.ONFOREGROUND.ordinal()] = 2;
    }
}
