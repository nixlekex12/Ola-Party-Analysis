package org.twebrtc;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class RTCStatsReport {
    public final Map<String, RTCStats> stats;
    public final long timestampUs;

    public RTCStatsReport(long r1, Map<String, RTCStats> r3) {
        this.timestampUs = r1;
        this.stats = r3;
    }

    @CalledByNative
    public static RTCStatsReport create(long r1, Map r3) {
        return new RTCStatsReport(r1, r3);
    }

    public Map<String, RTCStats> getStatsMap() {
        return this.stats;
    }

    public double getTimestampUs() {
        return this.timestampUs;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("{ timestampUs: ");
        r0.append(this.timestampUs);
        r0.append(", stats: [\n");
        Iterator<RTCStats> r1 = this.stats.values().iterator();
        boolean r2 = true;
    L4:
        if (r1.hasNext() == false) goto L9;
        RTCStats r3 = r1.next();
        if (r2 == true) goto L8;
        r0.append(",\n");
    L8:
        r0.append(r3);
        r2 = false;
        goto L4
    L9:
        r0.append(" ] }");
        return r0.toString();
    }
}
