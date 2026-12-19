package com.tp.vast;

import com.tp.adx.sdk.util.Preconditions;
import com.tp.adx.sdk.util.XmlUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes4.dex */
public class VastExtensionParentXmlManager {
    public final Node a;

    public VastExtensionParentXmlManager(Node r1) {
        Preconditions.checkNotNull(r1);
        this.a = r1;
    }

    public List<VastExtensionXmlManager> a() {
        ArrayList r0 = new ArrayList();
        List<Node> r1 = XmlUtils.getMatchingChildNodes(this.a, "Extension");
        if (r1 != null) goto L5;
        return r0;
    L5:
        Iterator<Node> r2 = r1.iterator();
    L7:
        if (r2.hasNext() == false) goto L9;
        r0.add(new VastExtensionXmlManager(r2.next()));
        goto L7
    L9:
        return r0;
    }
}
