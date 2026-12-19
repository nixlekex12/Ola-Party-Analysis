package org.conscrypt;

import java.util.List;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes12.dex */
public abstract class ApplicationProtocolSelector {
    public ApplicationProtocolSelector() {
    }

    public abstract String selectApplicationProtocol(SSLEngine r1, List<String> r2);

    public abstract String selectApplicationProtocol(SSLSocket r1, List<String> r2);
}
