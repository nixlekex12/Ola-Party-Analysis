package com.facebook.appevents;

import android.content.Context;
import android.util.Log;
import com.facebook.internal.z0;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class d {

    @NotNull
    public static final d a = null;
    private static final String b = null;

    @Metadata
    private static final class a extends ObjectInputStream {

        @NotNull
        public static final C0317a a = null;

        /* JADX INFO: renamed from: com.facebook.appevents.d$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C0317a {
            private C0317a() {
            }

            public /* synthetic */ C0317a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            a = new C0317a(null);
        }

        public a(@Nullable InputStream r1) {
            super(r1);
        }

        @Override // java.io.ObjectInputStream
        @NotNull
        protected ObjectStreamClass readClassDescriptor() throws IOException, ClassNotFoundException {
            ObjectStreamClass r0 = super.readClassDescriptor();
            if (Intrinsics.c(r0.getName(), "com.facebook.appevents.AppEventsLogger$AccessTokenAppIdPair$SerializationProxyV1") == false) goto L7;
            Class r1 = AccessTokenAppIdPair.SerializationProxyV1.class;
        L5:
            r0 = ObjectStreamClass.lookup(r1);
        L9:
            Intrinsics.checkNotNullExpressionValue(r0, "resultClassDescriptor");
            return r0;
        L7:
            if (Intrinsics.c(r0.getName(), "com.facebook.appevents.AppEventsLogger$AppEvent$SerializationProxyV2") == false) goto L9;
            r1 = AppEvent.SerializationProxyV2.class;
            goto L5
        }
    }

    static {
        a = new d();
        b = d.class.getName();
    }

    private d() {
    }

    @JvmStatic
    @NotNull
    public static final synchronized PersistedEvents a() {
        monitor-enter(d.class);
        com.facebook.appevents.internal.g.b();     // Catch: Throwable -> L48
        Context r1 = com.facebook.w.l();     // Catch: Throwable -> L48
        PersistedEvents r2 = null;
        FileInputStream r3 = r1.openFileInput("AppEventsLogger.persistedevents");     // Catch: Throwable -> L20 Exception -> L22 FileNotFoundException -> L38
        Intrinsics.checkNotNullExpressionValue(r3, "context.openFileInput(PERSISTED_EVENTS_FILENAME)");     // Catch: Throwable -> L20 Exception -> L22 FileNotFoundException -> L38
        a r4 = new a(new BufferedInputStream(r3));     // Catch: Throwable -> L20 Exception -> L22 FileNotFoundException -> L38
        Object r5 = r4.readObject();     // Catch: Exception -> L18 Throwable -> L31 FileNotFoundException -> L51
        if (r5 == null) goto L17;
        PersistedEvents r6 = (PersistedEvents) r5;     // Catch: Exception -> L18 Throwable -> L31 FileNotFoundException -> L51
        z0.j(r4);     // Catch: Throwable -> L48
        r1.getFileStreamPath("AppEventsLogger.persistedevents").delete();     // Catch: Exception -> L13 Throwable -> L48
    L15:
        r2 = r6;
    L44:
        if (r2 != null) goto L46;
        r2 = new PersistedEvents();     // Catch: Throwable -> L48
    L46:
        monitor-exit(d.class);
        return r2;
    L13:
        e = move-exception;
        Log.w(b, "Got unexpected exception when removing events file: ", e);     // Catch: Throwable -> L48
        goto L15
    L17:
        throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.PersistedEvents");     // Catch: Exception -> L18 Throwable -> L31 FileNotFoundException -> L51
    L18:
        e = e;
    L24:
        Log.w(b, "Got unexpected exception while reading events: ", e);     // Catch: Throwable -> L31
        z0.j(r4);     // Catch: Throwable -> L48
        r1.getFileStreamPath("AppEventsLogger.persistedevents").delete();     // Catch: Exception -> L28 Throwable -> L48
    L28:
        e = e;
        String r7 = b;     // Catch: Throwable -> L48
        String r8 = "Got unexpected exception when removing events file: ";
    L30:
        Log.w(r7, r8, e);     // Catch: Throwable -> L48
    L39:
        z0.j(r4);     // Catch: Throwable -> L48
        r1.getFileStreamPath("AppEventsLogger.persistedevents").delete();     // Catch: Exception -> L42 Throwable -> L48
    L42:
        e = e;
        r7 = b;     // Catch: Throwable -> L48
        r8 = "Got unexpected exception when removing events file: ";
        goto L30
    L31:
        Throwable th = th;
    L32:
        z0.j(null);     // Catch: Throwable -> L48
        r1.getFileStreamPath("AppEventsLogger.persistedevents").delete();     // Catch: Exception -> L35 Throwable -> L48
    L37:
        throw th;     // Catch: Throwable -> L48
    L35:
        e = move-exception;
        Log.w(b, "Got unexpected exception when removing events file: ", e);     // Catch: Throwable -> L48
    L38:
        r4 = null;
    L22:
        e = e;
        r4 = null;
    L20:
        th = move-exception;
        th = th;
    L48:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    public static final void b(@Nullable PersistedEvents r6) {
        Context r1 = com.facebook.w.l();
        ObjectOutputStream r2 = null;
        ObjectOutputStream r3 = new ObjectOutputStream(new BufferedOutputStream(r1.openFileOutput("AppEventsLogger.persistedevents", 0)));     // Catch: Throwable -> L8
        r3.writeObject(r6);     // Catch: Throwable -> L6
        z0.j(r3);
        return;
    L6:
        th = th;
        r2 = r3;
    L21:
        Log.w(b, "Got unexpected exception while persisting events: ", th);     // Catch: Throwable -> L13
        r1.getFileStreamPath("AppEventsLogger.persistedevents").delete();     // Catch: Exception -> L16 Throwable -> L13
    L11:
        z0.j(r2);
        return;
    L13:
        th = move-exception;
        z0.j(r2);
        throw th;
    L8:
        th = th;
        goto L21
    }
}
