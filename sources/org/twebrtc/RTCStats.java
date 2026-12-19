package org.twebrtc;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class RTCStats {
    public final String id;
    public final Map<String, Object> members;
    public final long timestampUs;
    public final String type;

    public RTCStats(long r1, String r3, String r4, Map<String, Object> r5) {
        this.timestampUs = r1;
        this.type = r3;
        this.id = r4;
        this.members = r5;
    }

    public static void appendValue(StringBuilder r2, Object r3) {
        if ((r3 instanceof Object[]) == false) goto L12;
        Object[] r4 = (Object[]) r3;
        r2.append('[');
        int r0 = 0;
    L6:
        if (r0 >= r4.length) goto L10;
        if (r0 == 0) goto L9;
        r2.append(", ");
    L9:
        appendValue(r2, r4[r0]);
        r0 = r0 + 1;
        goto L6
    L10:
        r2.append(']');
        return;
    L12:
        if ((r3 instanceof String) == false) goto L14;
        r2.append('\"');
        r2.append(r3);
        r2.append('\"');
        return;
    L14:
        r2.append(r3);
    }

    @CalledByNative
    public static RTCStats create(long r7, String r9, String r10, Map r11) {
        return new RTCStats(r7, r9, r10, r11);
    }

    public String getId() {
        return this.id;
    }

    public Map<String, Object> getMembers() {
        return this.members;
    }

    public double getTimestampUs() {
        return this.timestampUs;
    }

    public String getType() {
        return this.type;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("{ timestampUs: ");
        r0.append(this.timestampUs);
        r0.append(", type: ");
        r0.append(this.type);
        r0.append(", id: ");
        r0.append(this.id);
        Iterator<Map.Entry<String, Object>> r1 = this.members.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        Map.Entry<String, Object> r2 = r1.next();
        r0.append(", ");
        r0.append(r2.getKey());
        r0.append(": ");
        appendValue(r0, r2.getValue());
        goto L4
    L6:
        r0.append(" }");
        return r0.toString();
    }
}
