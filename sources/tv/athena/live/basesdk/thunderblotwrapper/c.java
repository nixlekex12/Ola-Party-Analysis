package tv.athena.live.basesdk.thunderblotwrapper;

import kotlin.Metadata;
import tv.athena.service.transport.ATHCustomTransportState;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final /* synthetic */ class c {
    public static final /* synthetic */ int[] a = null;

    static {
        int[] r0 = new int[ATHCustomTransportState.values().length];
        a = r0;
        r0[ATHCustomTransportState.CONNECTED.ordinal()] = 1;
        r0[ATHCustomTransportState.CONNECTING.ordinal()] = 2;
        r0[ATHCustomTransportState.DISCONNECTED.ordinal()] = 3;
    }
}
