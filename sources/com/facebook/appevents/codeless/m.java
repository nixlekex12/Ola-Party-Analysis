package com.facebook.appevents.codeless;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class m implements SensorEventListener {

    @NotNull
    public static final a b = null;

    @Nullable
    private b a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public interface b {
        void a();
    }

    static {
        b = new a(null);
    }

    public m() {
    }

    public final void a(@Nullable b r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        this.a = r2;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(@NotNull Sensor r1, int r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r1, "sensor");     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(@NotNull SensorEvent r9) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L15;
        return;
    L15:
        Intrinsics.checkNotNullParameter(r9, "event");     // Catch: Throwable -> L12
        b r0 = this.a;     // Catch: Throwable -> L12
        if (r0 == null) goto L17;
        float[] r10 = r9.values;     // Catch: Throwable -> L12
        float r1 = r10[0];     // Catch: Throwable -> L12
        double r4 = r1 / 9.80665f;     // Catch: Throwable -> L12
        double r2 = r10[1] / 9.80665f;     // Catch: Throwable -> L12
        double r6 = r10[2] / 9.80665f;     // Catch: Throwable -> L12
        if (Math.sqrt(((r4 * r4) + (r2 * r2)) + (r6 * r6)) <= 2.3d) goto L18;
        r0.a();     // Catch: Throwable -> L12
        return;
    L18:
        return;
    L17:
        return;
    L12:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }
}
