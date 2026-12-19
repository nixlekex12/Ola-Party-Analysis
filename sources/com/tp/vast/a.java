package com.tp.vast;

import com.tp.adx.sdk.util.XmlUtils;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public final Set<ViewabilityVendor> a;

    public a(Node r2) {
        this.a = new HashSet();
        if (r2 == null) goto L6;
        a(r2);
        return;
    }

    public final void a(Node r8) {
        List<Node> r9 = XmlUtils.getMatchingChildNodes(XmlUtils.getFirstMatchingChildNode(r8, "AdVerifications"), "Verification");
        if (r9 != null) goto L5;
        return;
    L5:
        if (r9.isEmpty() == true) goto L23;
        Iterator<Node> r10 = r9.iterator();
    L9:
        if (r10.hasNext() == false) goto L24;
        Node r0 = r10.next();
        Node r2 = XmlUtils.getFirstMatchingChildNode(r0, "JavaScriptResource", "apiFramework", Collections.singletonList("omid"));
        if (r2 == null) goto L9;
        Node r3 = XmlUtils.getFirstMatchingChildNode(XmlUtils.getFirstMatchingChildNode(r0, "TrackingEvents"), "Tracking", "event", Collections.singletonList("verificationNotExecuted"));
        Node r4 = XmlUtils.getFirstMatchingChildNode(r0, "VerificationParameters");
        ViewabilityVendor.Builder r5 = new ViewabilityVendor.Builder(XmlUtils.getNodeValue(r2));
        r5.withApiFramework("omid").withVendorKey(XmlUtils.getAttributeValue(r0, "vendor")).withVerificationParameters(XmlUtils.getNodeValue(r4)).withVerificationNotExecuted(XmlUtils.getNodeValue(r3));
        ViewabilityVendor r1 = r5.build();
        if (r1 == null) goto L9;
        this.a.add(r1);
        goto L9
    L24:
        return;
    }
}
