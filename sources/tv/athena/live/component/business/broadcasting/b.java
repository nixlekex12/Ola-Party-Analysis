package tv.athena.live.component.business.broadcasting;

import kotlin.Metadata;
import tv.athena.live.api.wath.MediaType;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final /* synthetic */ class b {
    public static final /* synthetic */ int[] a = null;

    static {
        int[] r0 = new int[MediaType.values().length];
        a = r0;
        r0[MediaType.MT_VIDEO.ordinal()] = 1;
        r0[MediaType.MT_AUDIO.ordinal()] = 2;
        r0[MediaType.MT_AV.ordinal()] = 3;
        r0[MediaType.NONE.ordinal()] = 4;
    }
}
