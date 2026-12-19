package org.conscrypt;

import java.util.Collections;
import java.util.List;
import javax.net.ssl.SNIHostName;
import javax.net.ssl.SNIServerName;

/* JADX INFO: loaded from: classes12.dex */
class Java8ExtendedSSLSession extends Java7ExtendedSSLSession {
    public Java8ExtendedSSLSession(ExternalSession r1) {
        super(r1);
    }

    public final List<SNIServerName> getRequestedServerNames() {
        String r0 = this.delegate.getRequestedServerName();
        if (r0 != null) goto L7;
        return null;
    L7:
        return Collections.singletonList(new SNIHostName(r0));
    }
}
