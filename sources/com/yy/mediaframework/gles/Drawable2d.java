package com.yy.mediaframework.gles;

import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class Drawable2d {
    public static final FloatBuffer FULL_RECTANGLE_BUF = null;
    public static final float[] FULL_RECTANGLE_COORDS = null;
    public static final FloatBuffer FULL_RECTANGLE_TEX_BUF = null;
    public static final float[] FULL_RECTANGLE_TEX_COORDS = null;
    public static final float[] FULL_RECTANGLE_TEX_COORDS_FLIP_HORIZONTAL = null;
    public static final float[] FULL_RECTANGLE_TEX_COORDS_FLIP_VERTICAL = null;
    public static final FloatBuffer FULL_RECTANGLE_TEX_HORIZONTAL_FLIP_BUF = null;
    public static final FloatBuffer FULL_RECTANGLE_TEX_VERTICAL_FLIP_BUF = null;
    private static final FloatBuffer RECTANGLE_BUF = null;
    private static final float[] RECTANGLE_COORDS = null;
    private static final FloatBuffer RECTANGLE_TEX_BUF = null;
    private static final float[] RECTANGLE_TEX_COORDS = null;
    private static final FloatBuffer TRIANGLE_BUF = null;
    private static final float[] TRIANGLE_COORDS = null;
    private static final FloatBuffer TRIANGLE_TEX_BUF = null;
    private static final float[] TRIANGLE_TEX_COORDS = null;
    private int mCoordsPerVertex;
    private Prefab mPrefab;
    private FloatBuffer mTexCoordArray;
    private int mTexCoordStride;
    private FloatBuffer mVertexArray;
    private int mVertexCount;
    private int mVertexStride;

    /* JADX INFO: renamed from: com.yy.mediaframework.gles.Drawable2d$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$yy$mediaframework$gles$Drawable2d$Prefab = null;

        static {
            int[] r0 = new int[Prefab.values().length];
            $SwitchMap$com$yy$mediaframework$gles$Drawable2d$Prefab = r0;
            r0[Prefab.TRIANGLE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$com$yy$mediaframework$gles$Drawable2d$Prefab[Prefab.RECTANGLE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$com$yy$mediaframework$gles$Drawable2d$Prefab[Prefab.FULL_RECTANGLE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            $SwitchMap$com$yy$mediaframework$gles$Drawable2d$Prefab[Prefab.FULL_RECTANGLE_FLIP_HORIZONTAL.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            $SwitchMap$com$yy$mediaframework$gles$Drawable2d$Prefab[Prefab.FULL_RECTANGLE_FLIP_VERTICAL.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    public static final enum Prefab extends Enum<Prefab> {
        private static final /* synthetic */ Prefab[] $VALUES = null;
        public static final Prefab FULL_RECTANGLE = null;
        public static final Prefab FULL_RECTANGLE_FLIP_HORIZONTAL = null;
        public static final Prefab FULL_RECTANGLE_FLIP_VERTICAL = null;
        public static final Prefab RECTANGLE = null;
        public static final Prefab TRIANGLE = null;

        static {
            Prefab r0 = new Prefab("TRIANGLE", 0);
            TRIANGLE = r0;
            Prefab r1 = new Prefab("RECTANGLE", 1);
            RECTANGLE = r1;
            Prefab r3 = new Prefab("FULL_RECTANGLE", 2);
            FULL_RECTANGLE = r3;
            Prefab r5 = new Prefab("FULL_RECTANGLE_FLIP_HORIZONTAL", 3);
            FULL_RECTANGLE_FLIP_HORIZONTAL = r5;
            Prefab r7 = new Prefab("FULL_RECTANGLE_FLIP_VERTICAL", 4);
            FULL_RECTANGLE_FLIP_VERTICAL = r7;
            $VALUES = new Prefab[]{r0, r1, r3, r5, r7};
        }

        private Prefab(String r1, int r2) {
            super(r1, r2);
        }

        public static Prefab valueOf(String r1) {
            return (Prefab) Enum.valueOf(Prefab.class, r1);
        }

        public static Prefab[] values() {
            return (Prefab[]) $VALUES.clone();
        }
    }

    static {
        float[] r1 = {0.0f, 0.57735026f, -0.5f, -0.28867513f, 0.5f, -0.28867513f};
        TRIANGLE_COORDS = r1;
        float[] r0 = {0.5f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        TRIANGLE_TEX_COORDS = r0;
        TRIANGLE_BUF = GlUtil.createFloatBuffer(r1);
        TRIANGLE_TEX_BUF = GlUtil.createFloatBuffer(r0);
        float[] r2 = {-0.5f, -0.5f, 0.5f, -0.5f, -0.5f, 0.5f, 0.5f, 0.5f};
        RECTANGLE_COORDS = r2;
        float[] r3 = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        RECTANGLE_TEX_COORDS = r3;
        RECTANGLE_BUF = GlUtil.createFloatBuffer(r2);
        RECTANGLE_TEX_BUF = GlUtil.createFloatBuffer(r3);
        float[] r4 = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        FULL_RECTANGLE_COORDS = r4;
        float[] r5 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        FULL_RECTANGLE_TEX_COORDS = r5;
        float[] r6 = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f};
        FULL_RECTANGLE_TEX_COORDS_FLIP_HORIZONTAL = r6;
        float[] r7 = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        FULL_RECTANGLE_TEX_COORDS_FLIP_VERTICAL = r7;
        FULL_RECTANGLE_BUF = GlUtil.createFloatBuffer(r4);
        FULL_RECTANGLE_TEX_BUF = GlUtil.createFloatBuffer(r5);
        FULL_RECTANGLE_TEX_HORIZONTAL_FLIP_BUF = GlUtil.createFloatBuffer(r6);
        FULL_RECTANGLE_TEX_VERTICAL_FLIP_BUF = GlUtil.createFloatBuffer(r7);
    }

    public Drawable2d() {
        this(Prefab.FULL_RECTANGLE);
    }

    public Drawable2d(Prefab r5) {
        int r0 = AnonymousClass1.$SwitchMap$com$yy$mediaframework$gles$Drawable2d$Prefab[r5.ordinal()];
        if (r0 == 1) goto L16;
        if (r0 != 2) goto L6;
        this.mVertexArray = RECTANGLE_BUF;
        this.mTexCoordArray = RECTANGLE_TEX_BUF;
        this.mCoordsPerVertex = 2;
        this.mVertexStride = 2 * 4;
        int r1 = RECTANGLE_COORDS.length;
    L17:
        this.mVertexCount = r1 / 2;
        this.mTexCoordStride = 8;
        this.mPrefab = r5;
        return;
    L6:
        if (r0 == 3) goto L14;
        if (r0 != 4) goto L9;
        this.mVertexArray = FULL_RECTANGLE_BUF;
        this.mTexCoordArray = GlUtil.createFloatBuffer(FULL_RECTANGLE_TEX_COORDS_FLIP_HORIZONTAL);
        this.mCoordsPerVertex = 2;
        this.mVertexStride = 2 * 4;
        r1 = FULL_RECTANGLE_COORDS.length;
        goto L17
    L9:
        if (r0 != 5) goto L12;
        this.mVertexArray = FULL_RECTANGLE_BUF;
        this.mTexCoordArray = GlUtil.createFloatBuffer(FULL_RECTANGLE_TEX_COORDS_FLIP_VERTICAL);
        this.mCoordsPerVertex = 2;
        this.mVertexStride = 2 * 4;
        r1 = FULL_RECTANGLE_COORDS.length;
        goto L17
    L12:
        throw new RuntimeException("Unknown shape " + r5);
    L14:
        this.mVertexArray = FULL_RECTANGLE_BUF;
        this.mTexCoordArray = FULL_RECTANGLE_TEX_BUF;
        this.mCoordsPerVertex = 2;
        this.mVertexStride = 2 * 4;
        r1 = FULL_RECTANGLE_COORDS.length;
        goto L17
    L16:
        this.mVertexArray = TRIANGLE_BUF;
        this.mTexCoordArray = TRIANGLE_TEX_BUF;
        this.mCoordsPerVertex = 2;
        this.mVertexStride = 2 * 4;
        r1 = TRIANGLE_COORDS.length;
        goto L17
    }

    public void clipVertex(int r8, int r9, int r10, int r11, int r12) {
        float[] r0 = new float[8];
        float r13 = r8 / r9;
        float r14 = r10 / r11;
        float[] r15 = FULL_RECTANGLE_COORDS;
        System.arraycopy(r15, 0, r0, 0, r15.length);
        if (r12 == 1) goto L5;
        if (r12 != 0) goto L14;
        if (r13 >= r14) goto L12;
        float r16 = r13 / r14;
        r0[0] = r0[0] * r16;
        r0[2] = r0[2] * r16;
        r0[4] = r0[4] * r16;
        r0[6] = r0[6] * r16;
    L17:
        this.mVertexArray = GlUtil.createFloatBuffer(r0);
        return;
    L12:
        float r17 = r14 / r13;
        r0[1] = r0[1] * r17;
        r0[3] = r0[3] * r17;
        r0[5] = r0[5] * r17;
        r0[7] = r0[7] * r17;
        goto L17
    L14:
        if (r13 >= r14) goto L16;
        float r18 = r13 / r14;
        r0[0] = r0[0] * r18;
        r0[2] = r0[2] * r18;
        r0[4] = r0[4] * r18;
        r0[6] = r0[6] * r18;
        goto L17
    L16:
        float r19 = r14 / r13;
        r0[1] = r0[1] * r19;
        r0[3] = r0[3] * r19;
        r0[5] = r0[5] * r19;
        r0[7] = r0[7] * r19;
        goto L17
    L5:
        if (r13 >= r14) goto L7;
        float r20 = r14 / r13;
        r0[1] = r0[1] * r20;
        r0[3] = r0[3] * r20;
        r0[5] = r0[5] * r20;
        r0[7] = r0[7] * r20;
        goto L17
    L7:
        float r21 = r13 / r14;
        r0[0] = r0[0] * r21;
        r0[2] = r0[2] * r21;
        r0[4] = r0[4] * r21;
        r0[6] = r0[6] * r21;
        goto L17
    }

    public int getCoordsPerVertex() {
        return this.mCoordsPerVertex;
    }

    public FloatBuffer getTexCoordArray() {
        return this.mTexCoordArray;
    }

    public int getTexCoordStride() {
        return this.mTexCoordStride;
    }

    public FloatBuffer getVertexArray() {
        return this.mVertexArray;
    }

    public int getVertexCount() {
        return this.mVertexCount;
    }

    public int getVertexStride() {
        return this.mVertexStride;
    }

    public void resetVertex() {
        this.mVertexArray = FULL_RECTANGLE_BUF;
    }

    public String toString() {
        if (this.mPrefab != null) goto L5;
        return "[Drawable2d: ...]";
    L5:
        return "[Drawable2d: " + this.mPrefab + "]";
    }
}
