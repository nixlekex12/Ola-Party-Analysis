package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import com.live.party.R;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class i extends j {
    String h;
    int i;
    int j;
    float k;
    float l;
    float m;
    float n;
    float o;
    float p;
    int q;
    private float r;
    private float s;

    private static class a {
        private static SparseIntArray a;

        static {
            SparseIntArray r0 = new SparseIntArray();
            a = r0;
            r0.append(4, 1);
            a.append(2, 2);
            a.append(11, 3);
            a.append(0, 4);
            a.append(1, 5);
            a.append(8, 6);
            a.append(9, 7);
            a.append(3, 9);
            a.append(10, 8);
            a.append(7, 11);
            a.append(6, 12);
            a.append(5, 10);
        }

        static /* synthetic */ void a(i r0, TypedArray r1) {
            b(r0, r1);
        }

        private static void b(i r8, TypedArray r9) {
            int r0 = r9.getIndexCount();
            int r2 = 0;
        L4:
            if (r2 >= r0) goto L35;
            int r5 = r9.getIndex(r2);
            switch(a.get(r5)) {
                case 1: goto L25;
                case 2: goto L23;
                case 3: goto L19;
                case 4: goto L17;
                case 5: goto L16;
                case 6: goto L15;
                case 7: goto L14;
                case 8: goto L12;
                case 9: goto L11;
                case 10: goto L10;
                case 11: goto L9;
                case 12: goto L8;
                default: goto L7;
            };
        L7:
            Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(r5) + "   " + a.get(r5));
        L33:
            r2 = r2 + 1;
            goto L4
        L8:
            float r3 = r9.getFloat(r5, r8.l);
        L13:
            r8.l = r3;
            goto L33
        L9:
            r8.k = r9.getFloat(r5, r8.k);
            goto L33
        L10:
            r8.i = r9.getInt(r5, r8.i);
            goto L33
        L11:
            r8.q = r9.getInt(r5, r8.q);
            goto L33
        L12:
            r3 = r9.getFloat(r5, r8.l);
            r8.k = r3;
            goto L13
        L14:
            r8.n = r9.getFloat(r5, r8.n);
            goto L33
        L15:
            r8.m = r9.getFloat(r5, r8.m);
            goto L33
        L16:
            r8.j = r9.getInt(r5, r8.j);
            goto L33
        L17:
            r8.g = r9.getInteger(r5, r8.g);
            goto L33
        L23:
            r8.a = r9.getInt(r5, r8.a);
            goto L33
        L19:
            if (r9.peekValue(r5).type != 3) goto L21;
            String r4 = r9.getString(r5);
        L22:
            r8.h = r4;
            goto L33
        L21:
            r4 = androidx.constraintlayout.motion.utils.c.c[r9.getInteger(r5, 0)];
            goto L22
        L25:
            if (MotionLayout.r0 == false) goto L30;
            int r6 = r9.getResourceId(r5, r8.b);
            r8.b = r6;
            if (r6 != (-1)) goto L33;
        L31:
            r8.c = r9.getString(r5);
            goto L33
        L30:
            if (r9.peekValue(r5).type == 3) goto L31;
            r8.b = r9.getResourceId(r5, r8.b);
            goto L33
        L35:
            if (r8.a != (-1)) goto L53;
            Log.e("KeyPosition", "no frame position");
            return;
        }
    }

    public i() {
        this.i = c.f;
        this.k = Float.NaN;
        this.l = Float.NaN;
        this.m = Float.NaN;
        this.n = Float.NaN;
        this.o = Float.NaN;
        this.p = Float.NaN;
        this.r = Float.NaN;
        this.s = Float.NaN;
        this.d = 2;
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public void a(HashMap<String, r> r1) {
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public void c(Context r2, AttributeSet r3) {
        a.a(this, r2.obtainStyledAttributes(r3, new int[]{R.attr.curveFit, R.attr.drawPath, R.attr.framePosition, R.attr.keyPositionType, R.attr.motionTarget, R.attr.pathMotionArc, R.attr.percentHeight, R.attr.percentWidth, R.attr.percentX, R.attr.percentY, R.attr.sizePercent, R.attr.transitionEasing}));
    }
}
