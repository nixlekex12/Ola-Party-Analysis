package androidx.constraintlayout.motion.widget;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class e {
    HashMap<Object, HashMap<String, float[]>> a;

    public e() {
        this.a = new HashMap();
    }

    float a(Object r3, String r4, int r5) {
        if (this.a.containsKey(r3) == true) goto L5;
        return Float.NaN;
    L5:
        HashMap<String, float[]> r6 = this.a.get(r3);
        if (r6.containsKey(r4) == true) goto L8;
        return Float.NaN;
    L8:
        float[] r7 = r6.get(r4);
        if (r7.length > r5) goto L11;
        return Float.NaN;
    L11:
        return r7[r5];
    }

    void b(Object r3, String r4, int r5, float r6) {
        if (this.a.containsKey(r3) == true) goto L6;
        HashMap<String, float[]> r0 = new HashMap();
        float[] r1 = new float[r5 + 1];
        r1[r5] = r6;
        r0.put(r4, r1);
    L5:
        this.a.put(r3, r0);
        return;
    L6:
        r0 = this.a.get(r3);
        if (r0.containsKey(r4) == true) goto L9;
        float[] r2 = new float[r5 + 1];
        r2[r5] = r6;
        r0.put(r4, r2);
        goto L5
    L9:
        float[] r7 = r0.get(r4);
        if (r7.length > r5) goto L12;
        r7 = Arrays.copyOf(r7, r5 + 1);
    L12:
        r7[r5] = r6;
        r0.put(r4, r7);
    }
}
