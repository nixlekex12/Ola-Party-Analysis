package com.yy.appbase.permission.checker;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.annotation.RequiresApi;
import com.yy.base.utils.q1;

/* JADX INFO: loaded from: classes5.dex */
class p implements k {
    private static final SensorEventListener b = null;
    private Context a;

    class a implements SensorEventListener {
        a() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor r1, int r2) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent r1) {
        }
    }

    static {
        b = new a();
    }

    p(Context r1) {
        this.a = r1;
    }

    @Override // com.yy.appbase.permission.checker.k
    @RequiresApi
    public boolean a() throws Throwable {
        Sensor r0 = q1.m(this.a).getDefaultSensor(21);
        if (r0 == null) goto L7;
        SensorManager r1 = q1.m(this.a);
        SensorEventListener r2 = b;
        r1.registerListener(r2, r0, 3);
        q1.m(this.a).unregisterListener(r2);
        return true;
    L7:
        return true;
    }
}
