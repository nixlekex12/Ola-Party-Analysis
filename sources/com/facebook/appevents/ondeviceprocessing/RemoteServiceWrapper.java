package com.facebook.appevents.ondeviceprocessing;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.internal.g;
import com.facebook.internal.n;
import com.facebook.internal.z0;
import com.facebook.w;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class RemoteServiceWrapper {

    @NotNull
    public static final RemoteServiceWrapper a = null;
    private static final String b = null;

    @Nullable
    private static Boolean c;

    @Metadata
    public static final enum EventType extends Enum<EventType> {
        private static final /* synthetic */ EventType[] $VALUES = null;
        public static final EventType CUSTOM_APP_EVENTS = null;
        public static final EventType MOBILE_APP_INSTALL = null;

        @NotNull
        private final String eventType;

        private static final /* synthetic */ EventType[] $values() {
            return new EventType[]{MOBILE_APP_INSTALL, CUSTOM_APP_EVENTS};
        }

        static {
            MOBILE_APP_INSTALL = new EventType("MOBILE_APP_INSTALL", 0, "MOBILE_APP_INSTALL");
            CUSTOM_APP_EVENTS = new EventType("CUSTOM_APP_EVENTS", 1, "CUSTOM_APP_EVENTS");
            $VALUES = $values();
        }

        private EventType(String r1, int r2, String r3) {
            super(r1, r2);
            this.eventType = r3;
        }

        public static EventType valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (EventType) Enum.valueOf(EventType.class, r1);
        }

        public static EventType[] values() {
            EventType[] r0 = $VALUES;
            return (EventType[]) Arrays.copyOf(r0, r0.length);
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.eventType;
        }
    }

    @Metadata
    public static final enum ServiceResult extends Enum<ServiceResult> {
        private static final /* synthetic */ ServiceResult[] $VALUES = null;
        public static final ServiceResult OPERATION_SUCCESS = null;
        public static final ServiceResult SERVICE_ERROR = null;
        public static final ServiceResult SERVICE_NOT_AVAILABLE = null;

        private static final /* synthetic */ ServiceResult[] $values() {
            return new ServiceResult[]{OPERATION_SUCCESS, SERVICE_NOT_AVAILABLE, SERVICE_ERROR};
        }

        static {
            OPERATION_SUCCESS = new ServiceResult("OPERATION_SUCCESS", 0);
            SERVICE_NOT_AVAILABLE = new ServiceResult("SERVICE_NOT_AVAILABLE", 1);
            SERVICE_ERROR = new ServiceResult("SERVICE_ERROR", 2);
            $VALUES = $values();
        }

        private ServiceResult(String r1, int r2) {
            super(r1, r2);
        }

        public static ServiceResult valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (ServiceResult) Enum.valueOf(ServiceResult.class, r1);
        }

        public static ServiceResult[] values() {
            ServiceResult[] r0 = $VALUES;
            return (ServiceResult[]) Arrays.copyOf(r0, r0.length);
        }
    }

    @Metadata
    private static final class a implements ServiceConnection {

        @NotNull
        private final CountDownLatch a;

        @Nullable
        private IBinder b;

        public a() {
            this.a = new CountDownLatch(1);
        }

        @Nullable
        public final IBinder a() throws InterruptedException {
            this.a.await(5, TimeUnit.SECONDS);
            return this.b;
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(@NotNull ComponentName r2) {
            Intrinsics.checkNotNullParameter(r2, "name");
            this.a.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(@NotNull ComponentName r2, @NotNull IBinder r3) {
            Intrinsics.checkNotNullParameter(r2, "name");
            Intrinsics.checkNotNullParameter(r3, "serviceBinder");
            this.b = r3;
            this.a.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(@NotNull ComponentName r2) {
            Intrinsics.checkNotNullParameter(r2, "name");
        }
    }

    static {
        a = new RemoteServiceWrapper();
        b = RemoteServiceWrapper.class.getSimpleName();
    }

    private RemoteServiceWrapper() {
    }

    private final Intent a(Context r9) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L21;
        return null;
    L21:
        PackageManager r3 = r9.getPackageManager();     // Catch: Throwable -> L18
        if (r3 == null) goto L17;
        Intent r5 = new Intent("ReceiverService");     // Catch: Throwable -> L18
        r5.setPackage("com.facebook.katana");     // Catch: Throwable -> L18
        if (r3.resolveService(r5, 0) != null) goto L10;
    L12:
        Intent r1 = new Intent("ReceiverService");     // Catch: Throwable -> L18
        r1.setPackage("com.facebook.wakizashi");     // Catch: Throwable -> L18
        if (r3.resolveService(r1, 0) == null) goto L17;
        if (n.a(r9, "com.facebook.wakizashi") == false) goto L17;
        return r1;
    L10:
        if (n.a(r9, "com.facebook.katana") == false) goto L12;
        return r5;
    L17:
        return null;
    L18:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @JvmStatic
    public static final boolean b() {
        if (com.facebook.internal.instrument.crashshield.a.d(RemoteServiceWrapper.class) == false) goto L20;
        return false;
    L20:
    L17:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, RemoteServiceWrapper.class);
        return false;
    L6:
        if (c != null) goto L12;
        Context r1 = w.l();     // Catch: Throwable -> L17
        if (a.a(r1) == null) goto L10;
        boolean r2 = true;
    L11:
        c = Boolean.valueOf(r2);     // Catch: Throwable -> L17
        goto L12
    L10:
        r2 = false;
    L12:
        Boolean r3 = c;     // Catch: Throwable -> L17
        if (r3 == null) goto L22;
        return r3.booleanValue();
    L22:
        return false;
    }

    @JvmStatic
    @NotNull
    public static final ServiceResult c(@NotNull String r4, @NotNull List<AppEvent> r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(RemoteServiceWrapper.class) == false) goto L10;
        return null;
    L10:
        Intrinsics.checkNotNullParameter(r4, "applicationId");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r5, "appEvents");     // Catch: Throwable -> L7
        return a.d(EventType.CUSTOM_APP_EVENTS, r4, r5);
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, RemoteServiceWrapper.class);
        return null;
    }

    private final ServiceResult d(EventType r8, String r9, List<AppEvent> r10) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L35;
        return null;
    L35:
        ServiceResult r1 = ServiceResult.SERVICE_NOT_AVAILABLE;     // Catch: Throwable -> L32
        g.b();     // Catch: Throwable -> L32
        Context r3 = w.l();     // Catch: Throwable -> L32
        Intent r4 = a(r3);     // Catch: Throwable -> L32
        if (r4 == null) goto L39;
        a r5 = new a();     // Catch: Throwable -> L32
        if (r3.bindService(r4, r5, 1) == false) goto L31;
        IBinder r6 = r5.a();     // Catch: Throwable -> L18 RemoteException -> L20 InterruptedException -> L25
        if (r6 == null) goto L16;
        com.facebook.ppml.receiver.a r2 = com.facebook.ppml.receiver.a.AbstractBinderC0332a.Z(r6);     // Catch: Throwable -> L18 RemoteException -> L20 InterruptedException -> L25
        Bundle r11 = d.a(r8, r9, r10);     // Catch: Throwable -> L18 RemoteException -> L20 InterruptedException -> L25
        if (r11 == null) goto L14;
        r2.x(r11);     // Catch: Throwable -> L18 RemoteException -> L20 InterruptedException -> L25
        z0 r12 = z0.a;     // Catch: Throwable -> L18 RemoteException -> L20 InterruptedException -> L25
        z0.l0(b, Intrinsics.o("Successfully sent events to the remote service: ", r11));     // Catch: Throwable -> L18 RemoteException -> L20 InterruptedException -> L25
    L14:
        r1 = ServiceResult.OPERATION_SUCCESS;     // Catch: Throwable -> L18 RemoteException -> L20 InterruptedException -> L25
        goto L16
    L16:
        r3.unbindService(r5);     // Catch: Throwable -> L32
        z0 r13 = z0.a;     // Catch: Throwable -> L32
        z0.l0(b, "Unbound from the remote service");     // Catch: Throwable -> L32
        return r1;
    L20:
        e = move-exception;
        ServiceResult r7 = ServiceResult.SERVICE_ERROR;     // Catch: Throwable -> L18
        z0 r14 = z0.a;     // Catch: Throwable -> L18
        String r15 = b;     // Catch: Throwable -> L18
        z0.k0(r15, e);     // Catch: Throwable -> L18
        r3.unbindService(r5);     // Catch: Throwable -> L32
    L23:
        z0.l0(r15, "Unbound from the remote service");     // Catch: Throwable -> L32
        return r7;
    L25:
        e = move-exception;
        r7 = ServiceResult.SERVICE_ERROR;     // Catch: Throwable -> L18
        z0 r16 = z0.a;     // Catch: Throwable -> L18
        r15 = b;     // Catch: Throwable -> L18
        z0.k0(r15, e);     // Catch: Throwable -> L18
        r3.unbindService(r5);     // Catch: Throwable -> L32
        goto L23
    L31:
        return ServiceResult.SERVICE_ERROR;
    L18:
        th = move-exception;
        r3.unbindService(r5);     // Catch: Throwable -> L32
        z0 r17 = z0.a;     // Catch: Throwable -> L32
        z0.l0(b, "Unbound from the remote service");     // Catch: Throwable -> L32
        throw th;     // Catch: Throwable -> L32
    L39:
        return r1;
    L32:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final ServiceResult e(@NotNull String r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(RemoteServiceWrapper.class) == false) goto L10;
        return null;
    L10:
        Intrinsics.checkNotNullParameter(r5, "applicationId");     // Catch: Throwable -> L7
        return a.d(EventType.MOBILE_APP_INSTALL, r5, r.m());
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, RemoteServiceWrapper.class);
        return null;
    }
}
