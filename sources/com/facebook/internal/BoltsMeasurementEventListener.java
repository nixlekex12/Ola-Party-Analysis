package com.facebook.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class BoltsMeasurementEventListener extends BroadcastReceiver {

    @NotNull
    public static final a b = null;

    @Nullable
    private static BoltsMeasurementEventListener c;

    @NotNull
    private static final String d = null;

    @NotNull
    private final Context a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @Nullable
        public final BoltsMeasurementEventListener a(@NotNull Context r3) {
            Intrinsics.checkNotNullParameter(r3, "context");
            if (BoltsMeasurementEventListener.a() != null) goto L5;
            BoltsMeasurementEventListener r0 = new BoltsMeasurementEventListener(r3, null);
            BoltsMeasurementEventListener.b(r0);
            BoltsMeasurementEventListener.c(r0);
            return BoltsMeasurementEventListener.a();
        L5:
            return BoltsMeasurementEventListener.a();
        }
    }

    static {
        b = new a(null);
        d = "com.parse.bolts.measurement_event";
    }

    private BoltsMeasurementEventListener(Context r2) {
        Context r3 = r2.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context.applicationContext");
        this.a = r3;
    }

    public /* synthetic */ BoltsMeasurementEventListener(Context r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static final /* synthetic */ BoltsMeasurementEventListener a() {
        if (com.facebook.internal.instrument.crashshield.a.d(BoltsMeasurementEventListener.class) == false) goto L10;
        return null;
    L10:
        return c;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, BoltsMeasurementEventListener.class);
        return null;
    }

    public static final /* synthetic */ void b(BoltsMeasurementEventListener r1) {
        if (com.facebook.internal.instrument.crashshield.a.d(BoltsMeasurementEventListener.class) == false) goto L10;
        return;
    L10:
        r1.e();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, BoltsMeasurementEventListener.class);
    }

    public static final /* synthetic */ void c(BoltsMeasurementEventListener r1) {
        if (com.facebook.internal.instrument.crashshield.a.d(BoltsMeasurementEventListener.class) == false) goto L10;
        return;
    L10:
        c = r1;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, BoltsMeasurementEventListener.class);
    }

    private final void d() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        androidx.localbroadcastmanager.content.a r0 = androidx.localbroadcastmanager.content.a.b(this.a);     // Catch: Throwable -> L7
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance(applicationContext)");     // Catch: Throwable -> L7
        r0.e(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private final void e() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        androidx.localbroadcastmanager.content.a r0 = androidx.localbroadcastmanager.content.a.b(this.a);     // Catch: Throwable -> L7
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance(applicationContext)");     // Catch: Throwable -> L7
        r0.c(this, new IntentFilter(d));     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final void finalize() throws Throwable {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        d();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable Context r9, @Nullable Intent r10) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L27;
        return;
    L27:
        com.facebook.appevents.c0 r1 = new com.facebook.appevents.c0(r9);     // Catch: Throwable -> L24
        Set<String> r2 = null;
        if (r10 != null) goto L8;
        String r3 = null;
    L9:
        String r11 = Intrinsics.o("bf_", r3);     // Catch: Throwable -> L24
        if (r10 != null) goto L12;
        Bundle r12 = null;
    L13:
        Bundle r4 = new Bundle();     // Catch: Throwable -> L24
        if (r12 == null) goto L17;
        r2 = r12.keySet();     // Catch: Throwable -> L24
    L17:
        if (r2 == null) goto L22;
        Iterator<String> r5 = r2.iterator();     // Catch: Throwable -> L24
    L20:
        if (r5.hasNext() == false) goto L22;
        String r6 = r5.next();     // Catch: Throwable -> L24
        Intrinsics.checkNotNullExpressionValue(r6, "key");     // Catch: Throwable -> L24
        r4.putString(new Regex("[ -]*$").replace(new Regex("^[ -]*").replace(new Regex("[^0-9a-zA-Z _-]").replace(r6, "-"), ""), ""), (String) r12.get(r6));     // Catch: Throwable -> L24
    L22:
        r1.d(r11, r4);     // Catch: Throwable -> L24
        return;
    L12:
        r12 = r10.getBundleExtra("event_args");     // Catch: Throwable -> L24
        goto L13
    L8:
        r3 = r10.getStringExtra("event_name");     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }
}
