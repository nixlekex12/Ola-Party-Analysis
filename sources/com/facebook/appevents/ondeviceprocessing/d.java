package com.facebook.appevents.ondeviceprocessing;

import android.os.Bundle;
import com.facebook.appevents.AppEvent;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.t;
import com.facebook.internal.z0;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class d {

    @NotNull
    public static final d a = null;
    private static final String b = null;

    static {
        a = new d();
        b = RemoteServiceWrapper.class.getSimpleName();
    }

    private d() {
    }

    @JvmStatic
    @Nullable
    public static final Bundle a(@NotNull RemoteServiceWrapper.EventType r5, @NotNull String r6, @NotNull List<AppEvent> r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(d.class) == false) goto L15;
        return null;
    L15:
        Intrinsics.checkNotNullParameter(r5, "eventType");     // Catch: Throwable -> L12
        Intrinsics.checkNotNullParameter(r6, "applicationId");     // Catch: Throwable -> L12
        Intrinsics.checkNotNullParameter(r7, "appEvents");     // Catch: Throwable -> L12
        Bundle r1 = new Bundle();     // Catch: Throwable -> L12
        r1.putString("event", r5.toString());     // Catch: Throwable -> L12
        r1.putString(HiAnalyticsConstant.BI_KEY_APP_ID, r6);     // Catch: Throwable -> L12
        if (RemoteServiceWrapper.EventType.CUSTOM_APP_EVENTS != r5) goto L11;
        JSONArray r8 = a.b(r7, r6);     // Catch: Throwable -> L12
        if (r8.length() != 0) goto L10;
        return null;
    L10:
        r1.putString("custom_events", r8.toString());     // Catch: Throwable -> L12
    L11:
        return r1;
    L12:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, d.class);
        return null;
    }

    private final JSONArray b(List<AppEvent> r6, String r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L22;
        return null;
    L22:
        JSONArray r0 = new JSONArray();     // Catch: Throwable -> L19
        List r8 = r.X0(r6);     // Catch: Throwable -> L19
        com.facebook.appevents.eventdeactivation.a.d(r8);     // Catch: Throwable -> L19
        boolean r9 = c(r7);     // Catch: Throwable -> L19
        Iterator r10 = r8.iterator();     // Catch: Throwable -> L19
    L6:
        if (r10.hasNext() == false) goto L18;
        AppEvent r2 = (AppEvent) r10.next();     // Catch: Throwable -> L19
        if (r2.isChecksumValid() == true) goto L11;
        z0 r3 = z0.a;     // Catch: Throwable -> L19
        z0.l0(b, Intrinsics.o("Event with invalid checksum: ", r2));     // Catch: Throwable -> L19
        goto L6
    L11:
        if ((!r2.isImplicit()) == true) goto L15;
        if (r2.isImplicit() == false) goto L6;
        if (r9 == false) goto L6;
    L15:
        r0.put(r2.getJsonObject());     // Catch: Throwable -> L19
        goto L6
    L18:
        return r0;
    L19:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final boolean c(String r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L12;
        return false;
    L12:
        t r4 = FetchedAppSettingsManager.q(r3, false);     // Catch: Throwable -> L9
        if (r4 == null) goto L14;
        return r4.t();
    L14:
        return false;
    L9:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }
}
