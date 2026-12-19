package com.yy.videoplayer.decoder.gles_decoder;

import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes10.dex */
public class Drawable2d {
    private static final FloatBuffer FULL_RECTANGLE_BUF = null;
    private static final float[] FULL_RECTANGLE_COORDS = null;
    private static final FloatBuffer FULL_RECTANGLE_TEX_BUF = null;
    private static final float[] FULL_RECTANGLE_TEX_COORDS = null;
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

    /* JADX INFO: renamed from: com.yy.videoplayer.decoder.gles_decoder.Drawable2d$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$yy$videoplayer$decoder$gles_decoder$Drawable2d$Prefab = null;

        static {
            int[] r0 = new int[Prefab.values().length];
            $SwitchMap$com$yy$videoplayer$decoder$gles_decoder$Drawable2d$Prefab = r0;
            r0[Prefab.TRIANGLE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            $SwitchMap$com$yy$videoplayer$decoder$gles_decoder$Drawable2d$Prefab[Prefab.RECTANGLE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$yy$videoplayer$decoder$gles_decoder$Drawable2d$Prefab[Prefab.FULL_RECTANGLE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public static final enum Prefab extends Enum<Prefab> {
        private static final /* synthetic */ Prefab[] $VALUES = null;
        public static final Prefab FULL_RECTANGLE = null;
        public static final Prefab RECTANGLE = null;
        public static final Prefab TRIANGLE = null;

        static {
            Prefab r0 = new Prefab("TRIANGLE", 0);
            TRIANGLE = r0;
            Prefab r1 = new Prefab("RECTANGLE", 1);
            RECTANGLE = r1;
            Prefab r3 = new Prefab("FULL_RECTANGLE", 2);
            FULL_RECTANGLE = r3;
            $VALUES = new Prefab[]{r0, r1, r3};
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
        FULL_RECTANGLE_BUF = GlUtil.createFloatBuffer(r4);
        FULL_RECTANGLE_TEX_BUF = GlUtil.createFloatBuffer(r5);
    }

    public Drawable2d(Prefab r4) {
        int r0 = AnonymousClass1.$SwitchMap$com$yy$videoplayer$decoder$gles_decoder$Drawable2d$Prefab[r4.ordinal()];
        if (r0 == 1) goto L11;
        if (r0 != 2) goto L6;
        this.mVertexArray = RECTANGLE_BUF;
        this.mTexCoordArray = RECTANGLE_TEX_BUF;
        this.mCoordsPerVertex = 2;
        this.mVertexStride = 2 * 4;
        int r1 = RECTANGLE_COORDS.length;
    L12:
        this.mVertexCount = r1 / 2;
        this.mTexCoordStride = 8;
        this.mPrefab = r4;
        return;
    L6:
        if (r0 != 3) goto L9;
        this.mVertexArray = FULL_RECTANGLE_BUF;
        this.mTexCoordArray = FULL_RECTANGLE_TEX_BUF;
        this.mCoordsPerVertex = 2;
        this.mVertexStride = 2 * 4;
        r1 = FULL_RECTANGLE_COORDS.length;
        goto L12
    L9:
        throw new RuntimeException("Unknown shape " + r4);
    L11:
        this.mVertexArray = TRIANGLE_BUF;
        this.mTexCoordArray = TRIANGLE_TEX_BUF;
        this.mCoordsPerVertex = 2;
        this.mVertexStride = 2 * 4;
        r1 = TRIANGLE_COORDS.length;
        goto L12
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

    public String toString() {
        if (this.mPrefab != null) goto L5;
        return "[Drawable2d: ...]";
    L5:
        return "[Drawable2d: " + this.mPrefab + "]";
    }
}
