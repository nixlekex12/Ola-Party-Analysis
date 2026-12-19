package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportFactory;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class TransportFactoryImpl implements TransportFactory {
    private final Set<Encoding> supportedPayloadEncodings;
    private final TransportContext transportContext;
    private final TransportInternal transportInternal;

    TransportFactoryImpl(Set<Encoding> r1, TransportContext r2, TransportInternal r3) {
        this.supportedPayloadEncodings = r1;
        this.transportContext = r2;
        this.transportInternal = r3;
    }

    @Override // com.google.android.datatransport.TransportFactory
    public <T> Transport<T> getTransport(String r7, Class<T> r8, Encoding r9, Transformer<T, byte[]> r10) {
        if (this.supportedPayloadEncodings.contains(r9) == false) goto L7;
        return new TransportImpl(this.transportContext, r7, r9, r10, this.transportInternal);
    L7:
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", new Object[]{r9, this.supportedPayloadEncodings}));
    }

    @Override // com.google.android.datatransport.TransportFactory
    public <T> Transport<T> getTransport(String r2, Class<T> r3, Transformer<T, byte[]> r4) {
        return getTransport(r2, r3, Encoding.of("proto"), r4);
    }
}
