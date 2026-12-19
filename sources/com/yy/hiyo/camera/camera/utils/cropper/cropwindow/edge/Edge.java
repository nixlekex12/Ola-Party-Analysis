package com.yy.hiyo.camera.camera.utils.cropper.cropwindow.edge;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final enum Edge extends Enum<Edge> {
    private static final /* synthetic */ Edge[] $VALUES = null;
    public static final Edge BOTTOM = null;
    public static final Edge LEFT = null;
    public static final Edge RIGHT = null;
    public static final Edge TOP = null;
    private float mCoordinate;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Edge.values().length];
            a = r0;
            r0[Edge.LEFT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[Edge.TOP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[Edge.RIGHT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[Edge.BOTTOM.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    static {
        Edge r0 = new Edge("LEFT", 0);
        LEFT = r0;
        Edge r1 = new Edge("TOP", 1);
        TOP = r1;
        Edge r3 = new Edge("RIGHT", 2);
        RIGHT = r3;
        Edge r5 = new Edge("BOTTOM", 3);
        BOTTOM = r5;
        $VALUES = new Edge[]{r0, r1, r3, r5};
    }

    private Edge(String r1, int r2) {
        super(r1, r2);
    }

    private static float adjustBottom(float r3, Rect r4, float r5, float r6) {
        int r7 = r4.bottom;
        if ((r7 - r3) < r5) goto L14;
        Edge r8 = TOP;
        float r1 = Float.NEGATIVE_INFINITY;
        if (r3 > (r8.getCoordinate() + 40.0f)) goto L8;
        float r9 = r8.getCoordinate() + 40.0f;
    L10:
        if (((r3 - r8.getCoordinate()) * r6) > 40.0f) goto L13;
        r1 = r8.getCoordinate() + (40.0f / r6);
    L13:
        return Math.max(r3, Math.max(r1, r9));
    L8:
        r9 = Float.NEGATIVE_INFINITY;
        goto L10
    L14:
        return r7;
    }

    private static float adjustLeft(float r3, Rect r4, float r5, float r6) {
        int r7 = r4.left;
        if ((r3 - r7) < r5) goto L14;
        Edge r8 = RIGHT;
        float r1 = Float.POSITIVE_INFINITY;
        if (r3 < (r8.getCoordinate() - 40.0f)) goto L8;
        float r9 = r8.getCoordinate() - 40.0f;
    L10:
        if (((r8.getCoordinate() - r3) / r6) > 40.0f) goto L13;
        r1 = r8.getCoordinate() - (r6 * 40.0f);
    L13:
        return Math.min(r3, Math.min(r9, r1));
    L8:
        r9 = Float.POSITIVE_INFINITY;
        goto L10
    L14:
        return r7;
    }

    private static float adjustRight(float r3, Rect r4, float r5, float r6) {
        int r7 = r4.right;
        if ((r7 - r3) < r5) goto L14;
        Edge r8 = LEFT;
        float r1 = Float.NEGATIVE_INFINITY;
        if (r3 > (r8.getCoordinate() + 40.0f)) goto L8;
        float r9 = r8.getCoordinate() + 40.0f;
    L10:
        if (((r3 - r8.getCoordinate()) / r6) > 40.0f) goto L13;
        r1 = r8.getCoordinate() + (r6 * 40.0f);
    L13:
        return Math.max(r3, Math.max(r9, r1));
    L8:
        r9 = Float.NEGATIVE_INFINITY;
        goto L10
    L14:
        return r7;
    }

    private static float adjustTop(float r3, Rect r4, float r5, float r6) {
        int r7 = r4.top;
        if ((r3 - r7) < r5) goto L14;
        Edge r8 = BOTTOM;
        float r1 = Float.POSITIVE_INFINITY;
        if (r3 < (r8.getCoordinate() - 40.0f)) goto L8;
        float r9 = r8.getCoordinate() - 40.0f;
    L10:
        if (((r8.getCoordinate() - r3) * r6) > 40.0f) goto L13;
        r1 = r8.getCoordinate() - (40.0f / r6);
    L13:
        return Math.min(r3, Math.min(r9, r1));
    L8:
        r9 = Float.POSITIVE_INFINITY;
        goto L10
    L14:
        return r7;
    }

    public static float getHeight() {
        return BOTTOM.getCoordinate() - TOP.getCoordinate();
    }

    public static float getWidth() {
        return RIGHT.getCoordinate() - LEFT.getCoordinate();
    }

    private boolean isOutOfBounds(float r2, float r3, float r4, float r5, Rect r6) {
        if (r2 >= r6.top) goto L5;
    L12:
        return true;
    L5:
        if (r3 < r6.left) goto L12;
        if (r4 > r6.bottom) goto L12;
        if (r5 > r6.right) goto L12;
        return false;
    }

    public static Edge valueOf(String r1) {
        return (Edge) Enum.valueOf(Edge.class, r1);
    }

    public static Edge[] values() {
        return (Edge[]) $VALUES.clone();
    }

    public void adjustCoordinate(float r7) {
        float r0 = LEFT.getCoordinate();
        float r1 = TOP.getCoordinate();
        float r2 = RIGHT.getCoordinate();
        float r3 = BOTTOM.getCoordinate();
        int r4 = a.a[ordinal()];
        if (r4 != 1) goto L5;
        float r8 = com.yy.hiyo.camera.camera.utils.cropper.util.a.e(r1, r2, r3, r7);
    L15:
        this.mCoordinate = r8;
        return;
    L5:
        if (r4 != 2) goto L7;
        r8 = com.yy.hiyo.camera.camera.utils.cropper.util.a.g(r0, r2, r3, r7);
        goto L15
    L7:
        if (r4 != 3) goto L9;
        r8 = com.yy.hiyo.camera.camera.utils.cropper.util.a.f(r0, r1, r3, r7);
        goto L15
    L9:
        if (r4 != 4) goto L17;
        r8 = com.yy.hiyo.camera.camera.utils.cropper.util.a.c(r0, r1, r2, r7);
        goto L15
    }

    public void adjustCoordinate(float r3, float r4, Rect r5, float r6, float r7) {
        int r0 = a.a[ordinal()];
        if (r0 != 1) goto L5;
        float r8 = adjustLeft(r3, r5, r6, r7);
    L15:
        this.mCoordinate = r8;
        return;
    L5:
        if (r0 != 2) goto L7;
        r8 = adjustTop(r4, r5, r6, r7);
        goto L15
    L7:
        if (r0 != 3) goto L9;
        r8 = adjustRight(r3, r5, r6, r7);
        goto L15
    L9:
        if (r0 != 4) goto L17;
        r8 = adjustBottom(r4, r5, r6, r7);
        goto L15
    }

    public float getCoordinate() {
        return this.mCoordinate;
    }

    public boolean isNewRectangleOutOfBounds(Edge r9, Rect r10, float r11) {
        float r0 = r9.snapOffset(r10);
        int r1 = a.a[ordinal()];
        if (r1 != 1) goto L5;
        Edge r2 = TOP;
        if (r9.equals(r2) == false) goto L40;
        float r3 = r10.top;
        float r4 = BOTTOM.getCoordinate() - r0;
        float r5 = RIGHT.getCoordinate();
        return isOutOfBounds(r3, com.yy.hiyo.camera.camera.utils.cropper.util.a.e(r3, r5, r4, r11), r4, r5, r10);
    L40:
        if (r9.equals(BOTTOM) == false) goto L43;
        float r6 = r10.bottom;
        float r7 = r2.getCoordinate() - r0;
        float r8 = RIGHT.getCoordinate();
        return isOutOfBounds(r7, com.yy.hiyo.camera.camera.utils.cropper.util.a.e(r7, r8, r6, r11), r6, r8, r10);
    L43:
        return true;
    L5:
        if (r1 != 2) goto L7;
        Edge r12 = LEFT;
        if (r9.equals(r12) == false) goto L32;
        float r13 = r10.left;
        float r14 = RIGHT.getCoordinate() - r0;
        float r15 = BOTTOM.getCoordinate();
        return isOutOfBounds(com.yy.hiyo.camera.camera.utils.cropper.util.a.g(r13, r14, r15, r11), r13, r15, r14, r10);
    L32:
        if (r9.equals(RIGHT) == false) goto L43;
        float r16 = r10.right;
        float r17 = r12.getCoordinate() - r0;
        float r18 = BOTTOM.getCoordinate();
        return isOutOfBounds(com.yy.hiyo.camera.camera.utils.cropper.util.a.g(r17, r16, r18, r11), r17, r18, r16, r10);
    L7:
        if (r1 != 3) goto L9;
        Edge r19 = TOP;
        if (r9.equals(r19) == false) goto L24;
        float r20 = r10.top;
        float r21 = BOTTOM.getCoordinate() - r0;
        float r22 = LEFT.getCoordinate();
        return isOutOfBounds(r20, r22, r21, com.yy.hiyo.camera.camera.utils.cropper.util.a.f(r22, r20, r21, r11), r10);
    L24:
        if (r9.equals(BOTTOM) == false) goto L43;
        float r23 = r10.bottom;
        float r24 = r19.getCoordinate() - r0;
        float r25 = LEFT.getCoordinate();
        return isOutOfBounds(r24, r25, r23, com.yy.hiyo.camera.camera.utils.cropper.util.a.f(r25, r24, r23, r11), r10);
    L9:
        if (r1 != 4) goto L43;
        Edge r26 = LEFT;
        if (r9.equals(r26) == false) goto L16;
        float r27 = r10.left;
        float r28 = RIGHT.getCoordinate() - r0;
        float r29 = TOP.getCoordinate();
        return isOutOfBounds(r29, r27, com.yy.hiyo.camera.camera.utils.cropper.util.a.c(r27, r29, r28, r11), r28, r10);
    L16:
        if (r9.equals(RIGHT) == false) goto L43;
        float r30 = r10.right;
        float r31 = r26.getCoordinate() - r0;
        float r32 = TOP.getCoordinate();
        return isOutOfBounds(r32, r31, com.yy.hiyo.camera.camera.utils.cropper.util.a.c(r31, r32, r30, r11), r30, r10);
    }

    public boolean isOutsideFrame(Rect r8) {
        int r0 = a.a[ordinal()];
        boolean r1 = true;
        if (r0 == 1) goto L21;
        if (r0 == 2) goto L18;
        if (r0 == 3) goto L15;
        if (r0 == 4) goto L12;
        return false;
    L12:
        if ((r8.bottom - this.mCoordinate) < 0.0d) goto L25;
    L23:
        r1 = false;
    L25:
        return r1;
    L15:
        if ((r8.right - this.mCoordinate) >= 0.0d) goto L23;
    L18:
        if ((this.mCoordinate - r8.top) >= 0.0d) goto L23;
    L21:
        if ((this.mCoordinate - r8.left) >= 0.0d) goto L23;
        goto L23
    }

    public boolean isOutsideMargin(Rect r5, float r6) {
        int r0 = a.a[ordinal()];
        boolean r1 = true;
        if (r0 == 1) goto L21;
        if (r0 == 2) goto L18;
        if (r0 == 3) goto L15;
        if (r0 == 4) goto L12;
        return false;
    L12:
        if ((r5.bottom - this.mCoordinate) < r6) goto L25;
    L23:
        r1 = false;
    L25:
        return r1;
    L15:
        if ((r5.right - this.mCoordinate) >= r6) goto L23;
    L18:
        if ((this.mCoordinate - r5.top) >= r6) goto L23;
    L21:
        if ((this.mCoordinate - r5.left) >= r6) goto L23;
        goto L23
    }

    public void offset(float r2) {
        this.mCoordinate += r2;
    }

    public void setCoordinate(float r1) {
        this.mCoordinate = r1;
    }

    public float snapOffset(Rect r4) {
        float r0 = this.mCoordinate;
        int r1 = a.a[ordinal()];
        if (r1 != 1) goto L5;
        int r5 = r4.left;
    L15:
        float r6 = r5;
    L17:
        return r6 - r0;
    L5:
        if (r1 != 2) goto L7;
        r5 = r4.top;
        goto L15
    L7:
        if (r1 != 3) goto L9;
        r5 = r4.right;
        goto L15
    L9:
        if (r1 == 4) goto L11;
        r6 = r0;
        goto L17
    L11:
        r5 = r4.bottom;
        goto L15
    }

    public float snapToRect(Rect r4) {
        float r0 = this.mCoordinate;
        int r1 = a.a[ordinal()];
        if (r1 != 1) goto L5;
        int r5 = r4.left;
    L15:
        this.mCoordinate = r5;
    L17:
        return this.mCoordinate - r0;
    L5:
        if (r1 != 2) goto L7;
        r5 = r4.top;
        goto L15
    L7:
        if (r1 != 3) goto L9;
        r5 = r4.right;
        goto L15
    L9:
        if (r1 != 4) goto L17;
        r5 = r4.bottom;
        goto L15
    }

    public void snapToView(View r4) {
        int r0 = a.a[ordinal()];
        if (r0 != 1) goto L5;
    L14:
        this.mCoordinate = 0.0f;
        return;
    L5:
        if (r0 == 2) goto L14;
        if (r0 != 3) goto L9;
        int r5 = r4.getWidth();
    L13:
        this.mCoordinate = r5;
        return;
    L9:
        if (r0 != 4) goto L17;
        r5 = r4.getHeight();
        goto L13
    }
}
