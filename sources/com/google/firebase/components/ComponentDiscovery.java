package com.google.firebase.components;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.inject.Provider;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
public final class ComponentDiscovery<T> {
    private final T context;
    private final RegistrarNameRetriever<T> retriever;

    /* JADX INFO: renamed from: com.google.firebase.components.ComponentDiscovery$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class MetadataRegistrarNameRetriever implements RegistrarNameRetriever<Context> {
        private final Class<? extends Service> discoveryService;

        private MetadataRegistrarNameRetriever(Class<? extends Service> r1) {
            this.discoveryService = r1;
        }

        /* synthetic */ MetadataRegistrarNameRetriever(Class r1, AnonymousClass1 r2) {
            this(r1);
        }

        private Bundle getMetadata(Context r6) {
            PackageManager r2 = r6.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L13
            if (r2 != null) goto L7;
            Log.w("ComponentDiscovery", "Context has no PackageManager.");     // Catch: PackageManager.NameNotFoundException -> L13
            return null;
        L7:
            ServiceInfo r7 = r2.getServiceInfo(new ComponentName(r6, this.discoveryService), TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L13
            if (r7 != null) goto L12;
            Log.w("ComponentDiscovery", this.discoveryService + " has no service info.");     // Catch: PackageManager.NameNotFoundException -> L13
            return null;
        L12:
            return r7.metaData;
        L13:
            Log.w("ComponentDiscovery", "Application info not found.");
            return null;
        }

        /* JADX INFO: renamed from: retrieve, reason: avoid collision after fix types in other method */
        public List<String> retrieve2(Context r6) {
            Bundle r7 = getMetadata(r6);
            if (r7 != null) goto L6;
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            return Collections.emptyList();
        L6:
            ArrayList r0 = new ArrayList();
            Iterator<String> r1 = r7.keySet().iterator();
        L8:
            if (r1.hasNext() == false) goto L14;
            String r2 = r1.next();
            if ("com.google.firebase.components.ComponentRegistrar".equals(r7.get(r2)) == false) goto L8;
            if (r2.startsWith("com.google.firebase.components:") == false) goto L8;
            r0.add(r2.substring(31));
            goto L8
        L14:
            return r0;
        }

        @Override // com.google.firebase.components.ComponentDiscovery.RegistrarNameRetriever
        public /* bridge */ /* synthetic */ List retrieve(Context r1) {
            return retrieve2(r1);
        }
    }

    @VisibleForTesting
    interface RegistrarNameRetriever<T> {
        List<String> retrieve(T r1);
    }

    @VisibleForTesting
    ComponentDiscovery(T r1, RegistrarNameRetriever<T> r2) {
        this.context = r1;
        this.retriever = r2;
    }

    public static /* synthetic */ ComponentRegistrar a(String r0) {
        return lambda$discoverLazy$0(r0);
    }

    public static ComponentDiscovery<Context> forContext(Context r3, Class<? extends Service> r4) {
        return new ComponentDiscovery(r3, new MetadataRegistrarNameRetriever(r4, null));
    }

    @Nullable
    private static ComponentRegistrar instantiate(String r8) {
        Class<?> r4 = Class.forName(r8);     // Catch: InvocationTargetException -> L9 NoSuchMethodException -> L12 InstantiationException -> L15 IllegalAccessException -> L18 ClassNotFoundException -> L21
        if (ComponentRegistrar.class.isAssignableFrom(r4) == false) goto L8;
        return (ComponentRegistrar) r4.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
    L8:
        throw new InvalidRegistrarException(String.format("Class %s is not an instance of %s", new Object[]{r8, "com.google.firebase.components.ComponentRegistrar"}));     // Catch: InvocationTargetException -> L9 NoSuchMethodException -> L12 InstantiationException -> L15 IllegalAccessException -> L18 ClassNotFoundException -> L21
    L21:
        Log.w("ComponentDiscovery", String.format("Class %s is not an found.", new Object[]{r8}));
        return null;
    L18:
        e = move-exception;
        throw new InvalidRegistrarException(String.format("Could not instantiate %s.", new Object[]{r8}), e);
    L15:
        e = move-exception;
        throw new InvalidRegistrarException(String.format("Could not instantiate %s.", new Object[]{r8}), e);
    L12:
        e = move-exception;
        throw new InvalidRegistrarException(String.format("Could not instantiate %s", new Object[]{r8}), e);
    L9:
        e = move-exception;
        throw new InvalidRegistrarException(String.format("Could not instantiate %s", new Object[]{r8}), e);
    }

    private static /* synthetic */ ComponentRegistrar lambda$discoverLazy$0(String r0) {
        return instantiate(r0);
    }

    @Deprecated
    public List<ComponentRegistrar> discover() {
        ArrayList r0 = new ArrayList();
        Iterator<String> r1 = this.retriever.retrieve(this.context).iterator();
    L4:
        if (r1.hasNext() == false) goto L12;
        ComponentRegistrar r2 = instantiate(r1.next());     // Catch: InvalidRegistrarException -> L10
        if (r2 == null) goto L4;
        r0.add(r2);     // Catch: InvalidRegistrarException -> L10
    L10:
        e = move-exception;
        Log.w("ComponentDiscovery", "Invalid component registrar.", e);
        goto L4
    L12:
        return r0;
    }

    public List<Provider<ComponentRegistrar>> discoverLazy() {
        ArrayList r0 = new ArrayList();
        Iterator<String> r1 = this.retriever.retrieve(this.context).iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        final String r2 = r1.next();
        r0.add(new g(r2));
        goto L4
    L6:
        return r0;
    }
}
