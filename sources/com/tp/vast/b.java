package com.tp.vast;

import android.text.TextUtils;
import com.tp.adx.sdk.util.Preconditions;
import com.tp.adx.sdk.util.XmlUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public final Node a;

    public b(Node r1) {
        Preconditions.checkNotNull(r1);
        this.a = r1;
    }

    public List<c> a() {
        ArrayList r0 = new ArrayList();
        Node r1 = XmlUtils.getFirstMatchingChildNode(this.a, "Creatives");
        if (r1 != null) goto L5;
        return r0;
    L5:
        List<Node> r2 = XmlUtils.getMatchingChildNodes(r1, "Creative");
        if (r2 != null) goto L8;
        return r0;
    L8:
        Iterator<Node> r3 = r2.iterator();
    L10:
        if (r3.hasNext() == false) goto L21;
        Node r4 = XmlUtils.getFirstMatchingChildNode(r3.next(), "CompanionAds");
        if (r4 == null) goto L10;
        List<Node> r5 = XmlUtils.getMatchingChildNodes(r4, "Companion");
        if (r5 == null) goto L10;
        Iterator<Node> r6 = r5.iterator();
    L19:
        if (r6.hasNext() == false) goto L10;
        r0.add(new c(r6.next()));
        goto L19
    L21:
        return r0;
    }

    public List<VastTracker> b() {
        ArrayList r0 = new ArrayList();
        List<Node> r1 = XmlUtils.getMatchingChildNodes(this.a, "Error");
        if (r1 != null) goto L5;
        return r0;
    L5:
        Iterator<Node> r2 = r1.iterator();
    L7:
        if (r2.hasNext() == false) goto L11;
        String r3 = XmlUtils.getNodeValue(r2.next());
        if (TextUtils.isEmpty(r3) == true) goto L7;
        r0.add(new VastTracker.Builder(r3).isRepeatable(true).build());
        goto L7
    L11:
        return r0;
    }

    public List<VastTracker> c() {
        List<Node> r0 = XmlUtils.getMatchingChildNodes(this.a, "Impression");
        ArrayList r1 = new ArrayList();
        Iterator<Node> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        String r3 = XmlUtils.getNodeValue(r2.next());
        if (TextUtils.isEmpty(r3) == true) goto L4;
        r1.add(new VastTracker.Builder(r3).build());
        goto L4
    L8:
        return r1;
    }

    public List<d> d() {
        ArrayList r0 = new ArrayList();
        Node r1 = XmlUtils.getFirstMatchingChildNode(this.a, "Creatives");
        if (r1 != null) goto L5;
        return r0;
    L5:
        List<Node> r2 = XmlUtils.getMatchingChildNodes(r1, "Creative");
        if (r2 != null) goto L8;
        return r0;
    L8:
        Iterator<Node> r3 = r2.iterator();
    L10:
        if (r3.hasNext() == false) goto L14;
        Node r4 = XmlUtils.getFirstMatchingChildNode(r3.next(), "Linear");
        if (r4 == null) goto L10;
        r0.add(new d(r4));
        goto L10
    L14:
        return r0;
    }
}
