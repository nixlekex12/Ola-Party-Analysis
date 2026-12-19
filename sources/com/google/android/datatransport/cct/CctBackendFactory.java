package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import com.google.android.datatransport.runtime.backends.BackendFactory;
import com.google.android.datatransport.runtime.backends.CreationContext;
import com.google.android.datatransport.runtime.backends.TransportBackend;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class CctBackendFactory implements BackendFactory {
    public CctBackendFactory() {
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendFactory
    public TransportBackend create(CreationContext r4) {
        return new CctTransportBackend(r4.getApplicationContext(), r4.getWallClock(), r4.getMonotonicClock());
    }
}
