package org.cocos2dx.lib.js;

import android.graphics.Paint;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes12.dex */
public abstract class CanvasGradient {
    public ArrayList<Integer> mColors;
    public ArrayList<Float> mPositions;

    public CanvasGradient() {
        this.mPositions = new ArrayList(4);
        this.mColors = new ArrayList(4);
    }

    public CanvasGradient(CanvasGradient r3) {
        this.mPositions = new ArrayList(r3.mPositions);
        this.mColors = new ArrayList(r3.mColors);
    }

    public void addColorStop(float r2, int r3) {
        this.mPositions.add(Float.valueOf(r2));
        this.mColors.add(Integer.valueOf(r3));
    }

    public abstract void apply(Paint r1, float r2);

    public abstract CanvasGradient cloneCanvasGradient();

    public int[] getColors() {
        return ArrayUtils.toPrimitive((Integer[]) this.mColors.toArray(new Integer[0]));
    }

    public float[] getPositions() {
        return ArrayUtils.toPrimitive((Float[]) this.mPositions.toArray(new Float[0]), 0.0f);
    }
}
