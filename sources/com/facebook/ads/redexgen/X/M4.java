package com.facebook.ads.redexgen.X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.SystemClock;
import android.widget.Toast;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class M4 implements SensorEventListener {
    public static byte[] A0A;
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public long A04;
    public long A05;
    public long A06;
    public SensorManager A07;
    public final C3780Yn A08;
    public final Set<M3> A09;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0A, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 79);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A0A = new byte[]{119, 65, 74, 87, 75, 86, 87, 4, 74, 75, 80, 4, 87, 81, 84, 84, 75, 86, 80, 65, 64, 17, 42, 35, 41, 43, 44, 37, 98, 44, 45, 54, 98, 49, 55, 50, 50, 45, 48, 54, 39, 38, 21, 3, 8, 21, 9, 20};
    }

    public M4(C3780Yn r2) {
        this.A03 = 0;
        this.A00 = -1.0f;
        this.A01 = -1.0f;
        this.A02 = -1.0f;
        this.A09 = new CopyOnWriteArraySet();
        this.A08 = r2;
    }

    private void A01() {
        SensorManager r0 = (SensorManager) this.A08.getSystemService(A00(42, 6, 41));
        this.A07 = r0;
        if (r0 != null) goto L5;
        Toast.makeText(this.A08, A00(0, 21, 107), 1).show();
    L5:
        boolean r4 = false;
        SensorManager r2 = this.A07;     // Catch: Exception -> L7
        r4 = r2.registerListener(this, r2.getDefaultSensor(1), 3);     // Catch: Exception -> L7
    L8:
        if (r4 == true) goto L15;
        SensorManager r1 = this.A07;
        if (r1 == null) goto L16;
        r1.unregisterListener(this);
        return;
    L16:
        return;
    L15:
        return;
    L7:
        Toast.makeText(this.A08, A00(21, 21, 13), 1).show();
        goto L8
    }

    public final void A03(M3 r2) {
        if (this.A09.isEmpty() == false) goto L8;
        A01();
    L5:
        this.A09.add(r2);
        return;
    L8:
        if (this.A09.contains(r2) == false) goto L5;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor r1, int r2) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent r13) {
        if (r13.sensor.getType() == 1) goto L5;
        return;
    L5:
        long now = SystemClock.elapsedRealtime();
        if ((now - this.A04) <= 500) goto L8;
        this.A03 = 0;
    L8:
        long r5 = this.A06;
        if ((now - r5) <= 100) goto L24;
        float speed = (Math.abs(((((r13.values[0] + r13.values[1]) + r13.values[2]) - this.A00) - this.A01) - this.A02) / (now - r5)) * 10000.0f;
        if (speed <= 800.0f) goto L21;
        int r1 = this.A03 + 1;
        this.A03 = r1;
        if (r1 >= 3) goto L15;
    L20:
        this.A04 = now;
        goto L21
    L15:
        if ((now - this.A05) <= 1000) goto L20;
        this.A05 = now;
        this.A03 = 0;
        Iterator<M3> r2 = this.A09.iterator();
    L18:
        if (r2.hasNext() == false) goto L20;
        r2.next().AD6();
    L21:
        this.A06 = now;
        this.A00 = r13.values[0];
        this.A01 = r13.values[1];
        this.A02 = r13.values[2];
        return;
    }
}
