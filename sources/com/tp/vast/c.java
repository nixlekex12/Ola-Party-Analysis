package com.tp.vast;

import android.text.TextUtils;
import com.tp.adx.sdk.util.Preconditions;
import com.tp.adx.sdk.util.XmlUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    public final Node a;
    public final VastResourceXmlManager b;

    public c(Node r2) {
        Preconditions.checkNotNull(r2, "companionNode cannot be null");
        this.a = r2;
        this.b = new VastResourceXmlManager(r2);
    }

    public List<VastTracker> a() {
        ArrayList r0 = new ArrayList();
        List<Node> r1 = XmlUtils.getMatchingChildNodes(this.a, "CompanionClickTracking");
        if (r1 != null) goto L5;
        return r0;
    L5:
        Iterator<Node> r2 = r1.iterator();
    L7:
        if (r2.hasNext() == false) goto L11;
        String r3 = XmlUtils.getNodeValue(r2.next());
        if (TextUtils.isEmpty(r3) == true) goto L7;
        r0.add(new VastTracker.Builder(r3).build());
        goto L7
    L11:
        return r0;
    }

    public List<VastTracker> b() {
        ArrayList r0 = new ArrayList();
        Node r1 = XmlUtils.getFirstMatchingChildNode(this.a, "TrackingEvents");
        if (r1 != null) goto L5;
        return r0;
    L5:
        Iterator<Node> r2 = XmlUtils.getMatchingChildNodes(r1, "Tracking", "event", Collections.singletonList("creativeView")).iterator();
    L7:
        if (r2.hasNext() == false) goto L11;
        String r3 = XmlUtils.getNodeValue(r2.next());
        if (r3 == null) goto L7;
        r0.add(new VastTracker.Builder(r3).build());
        goto L7
    L11:
        return r0;
    }
}
