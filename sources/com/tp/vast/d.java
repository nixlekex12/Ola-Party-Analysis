package com.tp.vast;

import com.tp.adx.sdk.util.Preconditions;
import com.tp.adx.sdk.util.XmlUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    public final Node a;

    public d(Node r1) {
        Preconditions.checkNotNull(r1);
        this.a = r1;
    }

    public final List<String> a(String r5) {
        Preconditions.checkNotNull(r5);
        ArrayList r0 = new ArrayList();
        Node r1 = XmlUtils.getFirstMatchingChildNode(this.a, "TrackingEvents");
        if (r1 != null) goto L5;
        return r0;
    L5:
        Iterator<Node> r6 = XmlUtils.getMatchingChildNodes(r1, "Tracking", "event", Collections.singletonList(r5)).iterator();
    L7:
        if (r6.hasNext() == false) goto L11;
        String r2 = XmlUtils.getNodeValue(r6.next());
        if (r2 == null) goto L7;
        r0.add(r2);
        goto L7
    L11:
        return r0;
    }

    public final void a(List<VastFractionalProgressTracker> r3, List<String> r4, float r5) {
        Preconditions.checkNotNull(r3, "trackers cannot be null");
        Preconditions.checkNotNull(r4, "urls cannot be null");
        Iterator<String> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r3.add(new VastFractionalProgressTracker.Builder(r6.next(), r5).build());
        goto L4
    }

    public final List<VastTracker> b(String r4) {
        ArrayList r5 = (ArrayList) a(r4);
        ArrayList r0 = new ArrayList(r5.size());
        Iterator r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r0.add(new VastTracker.Builder((String) r6.next()).build());
        goto L4
    L6:
        return r0;
    }
}
