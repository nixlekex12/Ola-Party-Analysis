package com.facebook.appevents;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class PersistedEvents implements Serializable {

    @NotNull
    public static final a Companion = null;
    private static final long serialVersionUID = 20160629001L;

    @NotNull
    private final HashMap<AccessTokenAppIdPair, List<AppEvent>> events;

    @Metadata
    public static final class SerializationProxyV1 implements Serializable {

        @NotNull
        public static final a Companion = null;
        private static final long serialVersionUID = 20160629001L;

        @NotNull
        private final HashMap<AccessTokenAppIdPair, List<AppEvent>> proxyEvents;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            Companion = new a(null);
        }

        public SerializationProxyV1(@NotNull HashMap<AccessTokenAppIdPair, List<AppEvent>> r2) {
            Intrinsics.checkNotNullParameter(r2, "proxyEvents");
            this.proxyEvents = r2;
        }

        private final Object readResolve() throws ObjectStreamException {
            return new PersistedEvents(this.proxyEvents);
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public PersistedEvents() {
        this.events = new HashMap();
    }

    public PersistedEvents(@NotNull HashMap<AccessTokenAppIdPair, List<AppEvent>> r2) {
        Intrinsics.checkNotNullParameter(r2, "appEventMap");
        HashMap<AccessTokenAppIdPair, List<AppEvent>> r0 = new HashMap();
        this.events = r0;
        r0.putAll(r2);
    }

    private final Object writeReplace() throws ObjectStreamException {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return null;
    L10:
        return new SerializationProxyV1(this.events);
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    public final void addEvents(@NotNull AccessTokenAppIdPair r2, @NotNull List<AppEvent> r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L17;
        return;
    L17:
        Intrinsics.checkNotNullParameter(r2, "accessTokenAppIdPair");     // Catch: Throwable -> L14
        Intrinsics.checkNotNullParameter(r3, "appEvents");     // Catch: Throwable -> L14
        if (this.events.containsKey(r2) == true) goto L9;
        this.events.put(r2, kotlin.collections.r.X0(r3));     // Catch: Throwable -> L14
        return;
    L9:
        List<AppEvent> r4 = this.events.get(r2);     // Catch: Throwable -> L14
        if (r4 == null) goto L18;
        r4.addAll(r3);     // Catch: Throwable -> L14
        return;
    L18:
        return;
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final boolean containsKey(@NotNull AccessTokenAppIdPair r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return false;
    L10:
        Intrinsics.checkNotNullParameter(r3, "accessTokenAppIdPair");     // Catch: Throwable -> L7
        return this.events.containsKey(r3);
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }

    @NotNull
    public final Set<Map.Entry<AccessTokenAppIdPair, List<AppEvent>>> entrySet() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return null;
    L10:
        Set<Map.Entry<AccessTokenAppIdPair, List<AppEvent>>> r0 = this.events.entrySet();     // Catch: Throwable -> L7
        Intrinsics.checkNotNullExpressionValue(r0, "events.entries");     // Catch: Throwable -> L7
        return r0;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @Nullable
    public final List<AppEvent> get(@NotNull AccessTokenAppIdPair r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return null;
    L10:
        Intrinsics.checkNotNullParameter(r3, "accessTokenAppIdPair");     // Catch: Throwable -> L7
        return this.events.get(r3);
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @NotNull
    public final Set<AccessTokenAppIdPair> keySet() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return null;
    L10:
        Set<AccessTokenAppIdPair> r0 = this.events.keySet();     // Catch: Throwable -> L7
        Intrinsics.checkNotNullExpressionValue(r0, "events.keys");     // Catch: Throwable -> L7
        return r0;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }
}
