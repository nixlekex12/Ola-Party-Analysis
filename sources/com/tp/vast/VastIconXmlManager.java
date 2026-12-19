package com.tp.vast;

import com.tp.adx.sdk.util.Preconditions;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes4.dex */
public class VastIconXmlManager {
    public final Node a;
    public final VastResourceXmlManager b;

    public VastIconXmlManager(Node r2) {
        Preconditions.checkNotNull(r2);
        this.a = r2;
        this.b = new VastResourceXmlManager(r2);
    }
}
