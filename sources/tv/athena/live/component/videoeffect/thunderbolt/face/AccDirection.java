package tv.athena.live.component.videoeffect.thunderbolt.face;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* JADX INFO: loaded from: classes12.dex */
public class AccDirection {
    private static CLOCKWISE_ANGLE d;
    private SensorManager a;
    private boolean b;
    private SensorEventListener c;

    public static final enum CLOCKWISE_ANGLE extends Enum<CLOCKWISE_ANGLE> {
        private static final /* synthetic */ CLOCKWISE_ANGLE[] $VALUES = null;
        public static final CLOCKWISE_ANGLE Deg0 = null;
        public static final CLOCKWISE_ANGLE Deg180 = null;
        public static final CLOCKWISE_ANGLE Deg270 = null;
        public static final CLOCKWISE_ANGLE Deg90 = null;
        private int value;

        static {
            CLOCKWISE_ANGLE r0 = new CLOCKWISE_ANGLE("Deg0", 0, 0);
            Deg0 = r0;
            CLOCKWISE_ANGLE r1 = new CLOCKWISE_ANGLE("Deg90", 1, 1);
            Deg90 = r1;
            CLOCKWISE_ANGLE r3 = new CLOCKWISE_ANGLE("Deg180", 2, 2);
            Deg180 = r3;
            CLOCKWISE_ANGLE r5 = new CLOCKWISE_ANGLE("Deg270", 3, 3);
            Deg270 = r5;
            $VALUES = new CLOCKWISE_ANGLE[]{r0, r1, r3, r5};
        }

        private CLOCKWISE_ANGLE(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static CLOCKWISE_ANGLE valueOf(String r1) {
            return (CLOCKWISE_ANGLE) Enum.valueOf(CLOCKWISE_ANGLE.class, r1);
        }

        public static CLOCKWISE_ANGLE[] values() {
            return (CLOCKWISE_ANGLE[]) $VALUES.clone();
        }

        public int getValue() {
            return this.value;
        }
    }

    class a implements SensorEventListener {
        final /* synthetic */ AccDirection a;

        a(AccDirection r1) {
            this.a = r1;
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor r1, int r2) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent r5) {
            if (r5.sensor.getType() != 1) goto L20;
            float[] r6 = r5.values;
            float r0 = r6[0];
            float r1 = r6[1];
            float r7 = r6[2];
            if (Math.abs(r0) > 3.0f) goto L9;
            if (Math.abs(r1) > 3.0f) goto L9;
            return;
        L9:
            if (Math.abs(r0) <= Math.abs(r1)) goto L15;
            if (r0 <= 0.0f) goto L13;
            CLOCKWISE_ANGLE r8 = CLOCKWISE_ANGLE.Deg0;
        L18:
            AccDirection.a(r8);
            return;
        L13:
            r8 = CLOCKWISE_ANGLE.Deg180;
            goto L18
        L15:
            if (r1 <= 0.0f) goto L17;
            r8 = CLOCKWISE_ANGLE.Deg90;
            goto L18
        L17:
            r8 = CLOCKWISE_ANGLE.Deg270;
            goto L18
        }
    }

    public AccDirection(Context r2) {
        this.c = new a(this);
        this.a = (SensorManager) r2.getSystemService("sensor");
        d = CLOCKWISE_ANGLE.Deg90;
    }

    static /* synthetic */ CLOCKWISE_ANGLE a(CLOCKWISE_ANGLE r0) {
        d = r0;
        return r0;
    }

    public static int b() {
        return d.getValue();
    }

    public void c() {
        if (this.b == false) goto L5;
        return;
    L5:
        this.b = true;
        d = CLOCKWISE_ANGLE.Deg90;
        SensorManager r1 = this.a;
        r1.registerListener(this.c, r1.getDefaultSensor(1), 3);
    }

    public void d() {
        if (this.b == true) goto L5;
        return;
    L5:
        this.b = false;
        this.a.unregisterListener(this.c);
    }
}
