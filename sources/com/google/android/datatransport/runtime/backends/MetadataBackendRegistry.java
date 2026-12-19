package com.google.android.datatransport.runtime.backends;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Singleton
class MetadataBackendRegistry implements BackendRegistry {
    private final BackendFactoryProvider backendFactoryProvider;
    private final Map<String, TransportBackend> backends;
    private final CreationContextFactory creationContextFactory;

    static class BackendFactoryProvider {
        private final Context applicationContext;
        private Map<String, String> backendProviders;

        BackendFactoryProvider(Context r1) {
            this.applicationContext = r1;
        }

        private Map<String, String> discover(Context r9) {
            Bundle r10 = getMetadata(r9);
            if (r10 != null) goto L6;
            Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
            return Collections.emptyMap();
        L6:
            HashMap r0 = new HashMap();
            Iterator<String> r1 = r10.keySet().iterator();
        L8:
            if (r1.hasNext() == false) goto L20;
            String r2 = r1.next();
            Object r3 = r10.get(r2);
            if ((r3 instanceof String) == false) goto L8;
            if (r2.startsWith("backend:") == false) goto L8;
            String[] r4 = ((String) r3).split(",", -1);
            int r5 = r4.length;
            int r6 = 0;
        L14:
            if (r6 >= r5) goto L8;
            String r7 = r4[r6].trim();
            if (r7.isEmpty() == true) goto L19;
            r0.put(r7, r2.substring(8));
        L19:
            r6 = r6 + 1;
            goto L14
        L20:
            return r0;
        }

        private Map<String, String> getBackendProviders() {
            if (this.backendProviders != null) goto L6;
            this.backendProviders = discover(this.applicationContext);
        L6:
            return this.backendProviders;
        }

        private static Bundle getMetadata(Context r5) {
            PackageManager r2 = r5.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L13
            if (r2 != null) goto L7;
            Log.w("BackendRegistry", "Context has no PackageManager.");     // Catch: PackageManager.NameNotFoundException -> L13
            return null;
        L7:
            ServiceInfo r6 = r2.getServiceInfo(new ComponentName(r5, TransportBackendDiscovery.class), TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L13
            if (r6 != null) goto L12;
            Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");     // Catch: PackageManager.NameNotFoundException -> L13
            return null;
        L12:
            return r6.metaData;
        L13:
            Log.w("BackendRegistry", "Application info not found.");
            return null;
        }

        @Nullable
        BackendFactory get(String r9) {
            String r10 = getBackendProviders().get(r9);
            if (r10 != null) goto L21;
            return null;
        L21:
            return (BackendFactory) Class.forName(r10).asSubclass(BackendFactory.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        L17:
            e = e;
            String r11 = String.format("Class %s is not found.", new Object[]{r10});
        L19:
            Log.w("BackendRegistry", r11, e);
        L20:
            return null;
        L15:
            e = e;
            r11 = String.format("Could not instantiate %s.", new Object[]{r10});
        L13:
            e = e;
            r11 = String.format("Could not instantiate %s.", new Object[]{r10});
        L10:
            e = e;
            String r12 = String.format("Could not instantiate %s", new Object[]{r10});
        L12:
            Log.w("BackendRegistry", r12, e);
        L8:
            e = e;
            r12 = String.format("Could not instantiate %s", new Object[]{r10});
            goto L12
        }
    }

    @Inject
    MetadataBackendRegistry(Context r2, CreationContextFactory r3) {
        this(new BackendFactoryProvider(r2), r3);
    }

    MetadataBackendRegistry(BackendFactoryProvider r2, CreationContextFactory r3) {
        this.backends = new HashMap();
        this.backendFactoryProvider = r2;
        this.creationContextFactory = r3;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendRegistry
    @Nullable
    public synchronized TransportBackend get(String r3) {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.backends.containsKey(r3) == false) goto L8;
        TransportBackend r4 = this.backends.get(r3);     // Catch: Throwable -> L16
        monitor-exit(this);
        return r4;
    L8:
        BackendFactory r0 = this.backendFactoryProvider.get(r3);     // Catch: Throwable -> L16
        if (r0 == null) goto L11;
        TransportBackend r1 = r0.create(this.creationContextFactory.create(r3));     // Catch: Throwable -> L16
        this.backends.put(r3, r1);     // Catch: Throwable -> L16
        monitor-exit(this);
        return r1;
    L11:
        monitor-exit(this);
        return null;
    }
}
