package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class GlRectDrawer extends GlGenericDrawer {

    /* JADX INFO: renamed from: org.twebrtc.GlRectDrawer$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static class ShaderCallbacks implements GlGenericDrawer.ShaderCallbacks {
        public ShaderCallbacks() {
        }

        public /* synthetic */ ShaderCallbacks(AnonymousClass1 r1) {
            this();
        }

        @Override // org.twebrtc.GlGenericDrawer.ShaderCallbacks
        public void onNewShader(GlShader r1) {
        }

        @Override // org.twebrtc.GlGenericDrawer.ShaderCallbacks
        public void onPrepareShader(GlShader r1, float[] r2, int r3, int r4, int r5, int r6) {
        }
    }

    public GlRectDrawer() {
        super("void main() {\n  gl_FragColor = sample(tc);\n}\n", new ShaderCallbacks(null));
    }

    @Override // org.twebrtc.GlGenericDrawer, org.twebrtc.RendererCommon.GlDrawer
    public /* bridge */ /* synthetic */ void drawOes(int r1, float[] r2, int r3, int r4, int r5, int r6, int r7, int r8) {
        super.drawOes(r1, r2, r3, r4, r5, r6, r7, r8);
    }

    @Override // org.twebrtc.GlGenericDrawer, org.twebrtc.RendererCommon.GlDrawer
    public /* bridge */ /* synthetic */ void drawRgb(int r1, float[] r2, int r3, int r4, int r5, int r6, int r7, int r8) {
        super.drawRgb(r1, r2, r3, r4, r5, r6, r7, r8);
    }

    @Override // org.twebrtc.GlGenericDrawer, org.twebrtc.RendererCommon.GlDrawer
    public /* bridge */ /* synthetic */ void drawYuv(int[] r1, float[] r2, int r3, int r4, int r5, int r6, int r7, int r8) {
        super.drawYuv(r1, r2, r3, r4, r5, r6, r7, r8);
    }

    @Override // org.twebrtc.GlGenericDrawer, org.twebrtc.RendererCommon.GlDrawer
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }
}
