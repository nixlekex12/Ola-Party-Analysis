package org.conscrypt;

import javax.net.ssl.SNIMatcher;
import javax.net.ssl.SNIServerName;

/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class d {
    public static /* bridge */ /* synthetic */ boolean a(SNIMatcher r0, SNIServerName r1) {
        return r0.matches(r1);
    }
}
