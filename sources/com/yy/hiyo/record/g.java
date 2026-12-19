package com.yy.hiyo.record;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.os.PowerManager;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.q1;
import com.yy.hiyo.record.base.AudioPlayInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class g {

    @NotNull
    private final AudioPlayInfo a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;
    private final int e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;
    private final AudioManager j;

    @Nullable
    private SensorManager k;

    @Nullable
    private Sensor l;

    @Nullable
    private SensorEventListener m;

    @Nullable
    private PowerManager n;

    @Nullable
    private PowerManager.WakeLock o;
    private int p;
    private int q;

    public static final class a implements SensorEventListener {
        final /* synthetic */ g a;
        final /* synthetic */ j b;

        a(g r1, j r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(g r0) {
            d(r0);
        }

        public static /* synthetic */ void b(g r0) {
            c(r0);
        }

        private static final void c(g r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r1.n();     // Catch: Exception -> L5
            g.l(r1);     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            com.yy.base.logger.m.e(g.i(r1), e);
        }

        private static final void d(g r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            g.c(r1);     // Catch: Exception -> L5
            g.k(r1);     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            com.yy.base.logger.m.e(g.i(r1), e);
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(@Nullable Sensor r1, int r2) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(@Nullable SensorEvent r11) {
            if (r11 == null) goto L4;
            float[] r12 = r11.values;
        L5:
            Intrinsics.e(r12);
            float r13 = r12[0];
            Sensor r1 = g.h(this.a);
            Intrinsics.e(r1);
            float r2 = r1.getMaximumRange();
            float r3 = r13 - r2;
            float r4 = Math.abs(r3);
            float r5 = d1.j(g.g(this.a), 1.0f);
            if (r4 != r5) goto L8;
            boolean r6 = true;
        L9:
            if (r6 == false) goto L11;
        L13:
            com.yy.base.logger.m.l(g.i(this.a), "startSensor value: %s, max: %s, spDif: %s, curState: %d", new Object[]{Float.valueOf(r13), Float.valueOf(r2), Float.valueOf(r5), Integer.valueOf(g.d(this.a))});
            if (r13 <= 0.01f) goto L25;
            if (r3 > (((double) r2) * 0.5d)) goto L20;
            if (r4 > r5) goto L25;
        L20:
            if (g.d(this.a) == g.f(this.a)) goto L30;
            com.yy.base.logger.m.l(g.i(this.a), "startSensor on", new Object[0]);
            g r14 = this.a;
            g.j(r14, g.f(r14));
            final g r15 = this.a;
            u.q(new e(r15));
            j r16 = this.b;
            if (r16 == null) goto L31;
            r16.a(true);
            return;
        L31:
            return;
        L30:
            return;
        L25:
            if (g.d(this.a) == g.e(this.a)) goto L33;
            com.yy.base.logger.m.l(g.i(this.a), "startSensor off", new Object[0]);
            g r17 = this.a;
            g.j(r17, g.e(r17));
            final g r18 = this.a;
            u.q(new f(r18));
            j r19 = this.b;
            if (r19 == null) goto L34;
            r19.a(false);
            return;
        L34:
            return;
        L33:
            return;
        L11:
            if (r4 >= 0.1f) goto L13;
            d1.v(g.g(this.a), 0.1f);
            r5 = r4;
            goto L13
        L8:
            r6 = false;
            goto L9
        L4:
            r12 = null;
            goto L5
        }
    }

    public g(@NotNull AudioPlayInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "audioInfo");
        this.a = r2;
        this.b = "hago:power_audio_player_tag";
        this.c = "sp_key_audio_player_dif";
        this.d = "AudioPlayerScene";
        this.e = 1;
        this.f = 2;
        this.g = 1;
        this.h = 2;
        this.i = 3;
        this.j = q1.e(com.yy.base.g.b);
        this.p = -1;
        this.q = -1;
    }

    public static /* synthetic */ void a(g r0, j r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void b(g r0) {
        u(r0);
    }

    public static final /* synthetic */ void c(g r0) {
        r0.m();
    }

    public static final /* synthetic */ int d(g r0) {
        return r0.p;
    }

    public static final /* synthetic */ int e(g r0) {
        return r0.f;
    }

    public static final /* synthetic */ int f(g r0) {
        return r0.e;
    }

    public static final /* synthetic */ String g(g r0) {
        return r0.c;
    }

    public static final /* synthetic */ Sensor h(g r0) {
        return r0.l;
    }

    public static final /* synthetic */ String i(g r0) {
        return r0.d;
    }

    public static final /* synthetic */ void j(g r0, int r1) {
        r0.p = r1;
    }

    public static final /* synthetic */ void k(g r0) {
        r0.o();
    }

    public static final /* synthetic */ void l(g r0) {
        r0.p();
    }

    private final void m() {
        com.yy.base.logger.m.l(this.d, "changeToReceiver audioMode: %d", new Object[]{Integer.valueOf(this.q)});
        int r0 = this.q;
        int r1 = this.i;
        if (r0 != r1) goto L5;
        return;
    L5:
        this.q = r1;
        this.j.setSpeakerphoneOn(false);
        this.j.setMode(3);
    }

    private final void o() {
        if (this.n != null) goto L5;
        this.n = q1.l(com.yy.base.g.b);
    L5:
        PowerManager r0 = this.n;
        Intrinsics.e(r0);
        boolean r1 = r0.isInteractive();
        com.yy.base.logger.m.l(this.d, "setScreenOff isInteractive: %s", new Object[]{Boolean.valueOf(r1)});
        if (r1 == true) goto L8;
        return;
    L8:
        if (this.o != null) goto L10;
        PowerManager r2 = this.n;
        Intrinsics.e(r2);
        PowerManager.WakeLock r3 = r2.newWakeLock(32, this.b);
        this.o = r3;
        Intrinsics.e(r3);
        r3.setReferenceCounted(false);
    L10:
        long r4 = this.a.getTotalTime() - this.a.getTime();
        PowerManager.WakeLock r5 = this.o;
        if (r5 == null) goto L15;
        r5.acquire(r4 + ((long) 500));
        return;
    }

    private final void p() {
        String r0 = this.d;
        boolean r1 = true;
        Object[] r2 = new Object[1];
        if (this.o == null) goto L6;
        r1 = false;
    L6:
        r2[0] = Boolean.valueOf(r1);
        com.yy.base.logger.m.l(r0, "setScreenOn %b", r2);
        PowerManager.WakeLock r3 = this.o;
        if (r3 == null) goto L9;
        r3.setReferenceCounted(false);
        r3.release();
    L9:
        this.o = null;
    }

    private static final void r(g r1, j r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.s(r2);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e(r1.d, e);
    }

    private final void s(j r4) {
        com.yy.base.logger.m.l(this.d, "startSensor", new Object[0]);
        if (this.k != null) goto L6;
        this.k = q1.m(com.yy.base.g.b);
    L6:
        if (this.l != null) goto L9;
        SensorManager r0 = this.k;
        Intrinsics.e(r0);
        this.l = r0.getDefaultSensor(8);
    L9:
        if (this.m != null) goto L11;
        this.m = new a(this, r4);
    L11:
        SensorManager r5 = this.k;
        Intrinsics.e(r5);
        r5.registerListener(this.m, this.l, 3);
    }

    private static final void u(g r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.v();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e(r1.d, e);
    }

    private final void v() {
        com.yy.base.logger.m.l(this.d, "stopSensor audioMode: %d", new Object[]{Integer.valueOf(this.q)});
        SensorManager r0 = this.k;
        if (r0 == null) goto L5;
        r0.unregisterListener(this.m);
    L5:
        this.m = null;
        this.k = null;
        int r1 = this.q;
        if (r1 != (-1)) goto L8;
        return;
    L8:
        if (r1 == this.g) goto L12;
        n();
        return;
    }

    public final void n() {
        com.yy.base.logger.m.l(this.d, "changeToSpeaker audioMode: %d", new Object[]{Integer.valueOf(this.q)});
        int r0 = this.q;
        int r2 = this.g;
        if (r0 != r2) goto L5;
        return;
    L5:
        this.q = r2;
        this.j.setMode(0);
        this.j.setSpeakerphoneOn(true);
    }

    public final void q(@Nullable final j r2) {
        u.q(new c(this, r2));
    }

    public final void t() {
        u.q(new d(this));
    }
}
