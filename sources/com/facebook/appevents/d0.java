package com.facebook.appevents;

import android.content.Context;
import android.os.Bundle;
import com.facebook.GraphRequest;
import com.facebook.appevents.internal.AppEventsLoggerUtility;
import com.facebook.internal.z0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class d0 {

    @NotNull
    public static final a f = null;
    private static final String g = null;
    private static final int h = 0;

    @NotNull
    private final com.facebook.internal.b a;

    @NotNull
    private final String b;

    @NotNull
    private List<AppEvent> c;

    @NotNull
    private final List<AppEvent> d;
    private int e;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
        g = d0.class.getSimpleName();
        h = 1000;
    }

    public d0(@NotNull com.facebook.internal.b r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "attributionIdentifiers");
        Intrinsics.checkNotNullParameter(r3, "anonymousAppDeviceGUID");
        this.a = r2;
        this.b = r3;
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    private final void f(GraphRequest r4, Context r5, int r6, JSONArray r7, boolean r8) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
        return;
    L18:
        AppEventsLoggerUtility r0 = AppEventsLoggerUtility.a;     // Catch: Throwable -> L9 JSONException -> L11
        JSONObject r9 = AppEventsLoggerUtility.a(AppEventsLoggerUtility.GraphAPIActivityType.CUSTOM_APP_EVENTS, this.a, this.b, r8, r5);     // Catch: Throwable -> L9 JSONException -> L11
        if (this.e <= 0) goto L12;
        r9.put("num_skipped_events", r6);     // Catch: Throwable -> L9 JSONException -> L11
    L12:
        r4.H(r9);     // Catch: Throwable -> L9
        Bundle r10 = r4.u();     // Catch: Throwable -> L9
        String r11 = r7.toString();     // Catch: Throwable -> L9
        Intrinsics.checkNotNullExpressionValue(r11, "events.toString()");     // Catch: Throwable -> L9
        r10.putString("custom_events", r11);     // Catch: Throwable -> L9
        r4.K(r11);     // Catch: Throwable -> L9
        r4.J(r10);     // Catch: Throwable -> L9
        return;
    L11:
        r9 = new JSONObject();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final synchronized void a(@NotNull AppEvent r3) {
        monitor-enter(this);
    L17:
        th = move-exception;
        throw th;
    L4:
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L21;
        monitor-exit(this);
        return;
    L21:
        Intrinsics.checkNotNullParameter(r3, "event");     // Catch: Throwable -> L13
        if ((this.c.size() + this.d.size()) < h) goto L10;
        this.e++;     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);
        return;
    L10:
        this.c.add(r3);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L17
    }

    public final synchronized void b(boolean r2) {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        if (r2 == true) goto L20;
    L9:
        this.d.clear();     // Catch: Throwable -> L12
        this.e = 0;     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L16
        return;
    L20:
        this.c.addAll(this.d);     // Catch: Throwable -> L12
        goto L9
    }

    public final synchronized int c() {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
        monitor-exit(this);
        return 0;
    L18:
        int r0 = this.c.size();     // Catch: Throwable -> L11
        monitor-exit(this);
        return r0;
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L15
        return 0;
    }

    @NotNull
    public final synchronized List<AppEvent> d() {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
        monitor-exit(this);
        return null;
    L18:
        List<AppEvent> r0 = this.c;     // Catch: Throwable -> L11
        this.c = new ArrayList();     // Catch: Throwable -> L11
        monitor-exit(this);
        return r0;
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L15
        return null;
    }

    public final int e(@NotNull GraphRequest r9, @NotNull Context r10, boolean r11, boolean r12) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L33;
        return 0;
    L33:
        Intrinsics.checkNotNullParameter(r9, "request");     // Catch: Throwable -> L28
        Intrinsics.checkNotNullParameter(r10, "applicationContext");     // Catch: Throwable -> L28
        monitor-enter(this);     // Catch: Throwable -> L28
        int r5 = this.e;     // Catch: Throwable -> L25
        com.facebook.appevents.eventdeactivation.a r0 = com.facebook.appevents.eventdeactivation.a.a;     // Catch: Throwable -> L25
        com.facebook.appevents.eventdeactivation.a.d(this.c);     // Catch: Throwable -> L25
        this.d.addAll(this.c);     // Catch: Throwable -> L25
        this.c.clear();     // Catch: Throwable -> L25
        JSONArray r1 = new JSONArray();     // Catch: Throwable -> L25
        Iterator<AppEvent> r2 = this.d.iterator();     // Catch: Throwable -> L25
    L9:
        if (r2.hasNext() == false) goto L18;
        AppEvent r3 = r2.next();     // Catch: Throwable -> L25
        if (r3.isChecksumValid() == true) goto L12;
        z0 r4 = z0.a;     // Catch: Throwable -> L25
        z0.l0(g, Intrinsics.o("Event with invalid checksum: ", r3));     // Catch: Throwable -> L25
        goto L9
    L12:
        if (r11 == true) goto L15;
        if (r3.isImplicit() == true) goto L9;
    L15:
        r1.put(r3.getJsonObject());     // Catch: Throwable -> L25
        goto L9
    L18:
        if (r1.length() != 0) goto L21;
        monitor-exit(this);     // Catch: Throwable -> L28
        return 0;
    L21:
        Unit r13 = Unit.a;     // Catch: Throwable -> L25
        monitor-exit(this);     // Catch: Throwable -> L28
        f(r9, r10, r5, r1, r12);     // Catch: Throwable -> L28
        return r1.length();
    L25:
        th = move-exception;
        throw th;     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return 0;
    }
}
