package com.tp.ads;

import com.tp.adx.sdk.util.Preconditions;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes4.dex */
public class m {
    public final Node a;

    public m(Node r2) {
        Preconditions.checkNotNull(r2, "mediaNode cannot be null");
        this.a = r2;
    }
}
