package tv.athena.live.component.videoeffect.thunderbolt.beauty;

import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import com.orangefilter.OrangeFilter;
import com.yy.mediaframework.gles.Drawable2d;
import com.yy.mediaframework.gles.GlUtil;
import com.yy.mediaframework.gpuimage.custom.IGPUProcess;
import com.yy.mediaframework.gpuimage.custom.OrangeFilterWrapper;
import com.yy.mediaframework.gpuimage.custom.PhonePerformanceLevel;
import com.yy.mediaframework.gpuimage.util.GLShaderProgram;
import com.yy.mediaframework.gpuimage.util.GLTexture;
import com.yy.mediaframework.utils.FileUtil;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.NotNull;
import tv.athena.live.component.videoeffect.PerformanceLevel;

/* JADX INFO: loaded from: classes12.dex */
public class m implements IGPUProcess {
    public static String n0 = "precision mediump float;\nvarying vec2 vTexCoord;\nuniform sampler2D uTexture0;\n\nvoid main()\n{\n    vec4 color = texture2D(uTexture0, vTexCoord);\n    gl_FragColor = color; //vec4(color.y, color.y, color.y, 1.0);\n}";
    public static final String o0 = null;
    public static final float[] p0 = null;
    private boolean A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private PhonePerformanceLevel G;
    private PhonePerformanceLevel H;
    private int I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f1046J;
    private int K;
    private int L;
    private int M;
    private int N;
    private int O;
    private int P;
    private int Q;
    private int R;
    private int S;
    private int T;
    private String U;
    private String V;
    private Map<Integer, Float> W;
    private Map<Integer, Float> X;
    private float Y;
    private float Z;
    private final FloatBuffer a;
    private float a0;
    private p b;
    private OrangeFilter.OF_Paramf b0;
    private boolean c;
    private OrangeFilter.OF_EffectInfo c0;
    private int d;
    private OrangeFilter.OF_FrameData d0;
    private tv.athena.live.component.videoeffect.thunderbolt.beauty.a e;
    private ArrayList<n> e0;
    private ARJoyPKRender f;
    private Handler f0;
    private GLShaderProgram g;
    private boolean g0;
    private GLShaderProgram h;
    private tv.athena.live.component.videoeffect.thunderbolt.face.a h0;
    private GLTexture i;
    private AtomicInteger i0;
    private GLTexture j;
    private StringBuilder j0;
    private IntBuffer k;
    private b k0;
    private IntBuffer l;
    private o l0;
    private Drawable2d m;
    FloatBuffer m0;
    private int n;
    private int o;
    private int p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PerformanceLevel.values().length];
            a = r0;
            r0[PerformanceLevel.Level_2.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[PerformanceLevel.Level_1.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    static {
        o0 = "#extension GL_OES_EGL_image_external : require\n" + n0.replace("uniform sampler2D uTexture0;", "uniform samplerExternalOES uTexture0;");
        p0 = new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    }

    public m() {
        this.a = ByteBuffer.allocateDirect(p0.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.b = null;
        this.c = false;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = new Drawable2d(Drawable2d.Prefab.FULL_RECTANGLE);
        this.o = 0;
        this.p = 0;
        this.q = false;
        this.r = false;
        this.s = false;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = false;
        this.A = false;
        this.B = null;
        this.C = null;
        this.D = null;
        this.E = null;
        this.F = null;
        PhonePerformanceLevel r2 = PhonePerformanceLevel.Level_0;
        this.G = r2;
        this.H = r2;
        this.I = -1;
        this.f1046J = 0;
        this.K = 0;
        this.L = 0;
        this.M = 0;
        this.N = 0;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = null;
        this.V = null;
        this.W = null;
        this.X = null;
        this.Y = 0.0f;
        this.Z = 0.0f;
        this.a0 = 0.0f;
        this.b0 = new OrangeFilter.OF_Paramf();
        this.c0 = new OrangeFilter.OF_EffectInfo();
        this.d0 = new OrangeFilter.OF_FrameData();
        this.e0 = new ArrayList();
        this.f0 = null;
        this.g0 = false;
        this.i0 = new AtomicInteger();
        this.j0 = new StringBuilder();
        this.k0 = new b();
        this.m0 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "GPUImageBeautyOrangeFilter construct");
    }

    private /* synthetic */ void A(float r1) {
        W(r1);
    }

    private void B(int r12, FloatBuffer r13, FloatBuffer r14) {
        if (this.c == true) goto L7;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.a("GPUImageBeautyOrangeFilter", "onDraw not ready");
        return;
    L7:
        if (this.i != null) goto L9;
    L10:
        this.i = new GLTexture(3553);
        this.j = new GLTexture(3553);
    L12:
        if (this.i.getWidth() == this.o) goto L14;
    L15:
        this.i.create(this.o, this.p, 6408);
        this.j.create(this.o, this.p, 6408);
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[Beauty  ][sjc] mOutputWidth: " + this.o + " ,mOutputHeight: " + this.p);
    L16:
        PhonePerformanceLevel r0 = this.G;
        PhonePerformanceLevel r1 = this.H;
        if (r0 == r1) goto L20;
        this.G = r1;
        Y();
    L20:
        if (this.i0.incrementAndGet() <= 300) goto L22;
        this.i0.set(0);
        boolean r2 = true;
    L24:
        if (t() == false) goto L26;
        if (r2 == false) goto L37;
        StringBuilder r3 = this.j0;
        r3.delete(0, r3.length());
        StringBuilder r4 = this.j0;
        r4.append("\n**********************\n");
        r4.append("hasFaceProducer=");
        if (this.h0 == null) goto L35;
        boolean r5 = true;
    L36:
        r4.append(r5);
        r4.append("\n");
        r4.append("hasFace=");
        r4.append(this.q);
        r4.append("\n");
        r4.append("mIsUseSticker=" + this.u + " path=" + this.F);
        r4.append("\n");
        r4.append("mIsUseLookupTable=" + this.y + " path=" + this.C);
        r4.append("\n");
        StringBuilder r6 = new StringBuilder();
        r6.append("mIsUseBeauty=");
        r6.append(this.s);
        r4.append(r6.toString());
        r4.append("\n");
        r4.append("mIsUseThinFace=" + this.r);
        r4.append("\n");
        r4.append("mIsUseFaceLift=" + this.w);
        r4.append("\n");
        r4.append("mIsUseFaceLiftOpt=" + this.A);
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", this.j0.toString());
        goto L37
    L35:
        r5 = false;
    L37:
        GLES20.glGetIntegerv(36006, this.l);
        this.i.bindFBO(this.k.get(0));
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        this.g.useProgram();
        this.g.setUniformTexture("uTexture0", 0, r12, this.n);
        n(this.g, r13, r14);
        monitor-enter(this);
        tv.athena.live.component.videoeffect.thunderbolt.face.a r15 = this.h0;     // Catch: Throwable -> L94
        OrangeFilter.OF_FrameData r16 = null;
        if (r15 == null) goto L42;
        tv.athena.live.component.videoeffect.thunderbolt.face.b r17 = r15.a();     // Catch: Throwable -> L94
    L43:
        if (r17 != null) goto L45;
    L47:
        this.q = false;     // Catch: Throwable -> L94
        OrangeFilter.prepareFrameData(this.I, this.o, this.p, this.d0);     // Catch: Throwable -> L94
    L48:
        monitor-exit(this);     // Catch: Throwable -> L94
        if (this.u == false) goto L53;
        if (r17 == null) goto L53;
        o(r16);
    L53:
        boolean r18 = this.A;
        if (r18 == false) goto L56;
    L61:
        if (r18 == false) goto L63;
    L73:
        if (r18 == false) goto L79;
        if (r17 != null) goto L76;
    L80:
        h();
    L84:
        if (r17 == null) goto L92;
        this.f.a(this.i, this.j, this.o, this.p, r17.a, this.q);
        GlUtil.checkGlError("[sjc]delegate draw start.....");
        Iterator<n> r19 = this.e0.iterator();
    L87:
        if (r19.hasNext() == false) goto L91;
        n r7 = r19.next();
        if (r7 == null) goto L87;
        r7.c(this.I);
        r7.a(this.i, this.j, this.o, this.p, r17.a, this.q);
        goto L87
    L91:
        GlUtil.checkGlError("[sjc]delegate draw end.....");
        OrangeFilter.OF_FrameData r9 = r16;
        this.e.a(this.i, this.j, this.o, this.p, r9, this.q);
        this.k0.a(this.i, this.j, this.o, this.p, r9, this.q);
    L92:
        q();
        GLES20.glBindFramebuffer(36160, this.l.get(0));
        this.h.useProgram();
        this.h.setUniformTexture("uTexture0", 0, this.i.getTextureId(), this.i.getTarget());
        n(this.h, this.m.getVertexArray(), this.m.getTexCoordArray());
        GLES20.glBindTexture(this.n, 0);
        return;
    L76:
        if (this.H == PhonePerformanceLevel.Level_2) goto L80;
        m(r16);
        goto L80
    L79:
        if (this.s == true) goto L80;
        if (this.y == false) goto L84;
    L63:
        if (this.r == false) goto L73;
        if (r17 == null) goto L73;
        if (this.H == PhonePerformanceLevel.Level_2) goto L73;
        if (this.s == false) goto L70;
    L71:
        h();
    L72:
        p(r16);
        goto L84
    L70:
        if (this.y == false) goto L72;
    L56:
        if (this.w == false) goto L61;
        if (r17 == null) goto L61;
        if (this.H != PhonePerformanceLevel.Level_0) goto L61;
        h();
        l(r16);
        goto L84
    L45:
        if (r17.c <= 0) goto L47;
        this.q = true;     // Catch: Throwable -> L94
        r16 = r17.a;     // Catch: Throwable -> L94
        OrangeFilter.prepareFrameData(this.I, this.o, this.p, r16);     // Catch: Throwable -> L94
        goto L48
    L42:
        r17 = null;
    L94:
        th = move-exception;
        throw th;
    L26:
        if (this.n != 36197) goto L28;
        this.g.useProgram();
        this.g.setUniformTexture("uTexture0", 0, r12, this.n);
        n(this.g, r13, r14);
        GLES20.glBindTexture(this.n, 0);
    L28:
        if (r2 == false) goto L104;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "Current not need OrangeFilter");
        return;
    L104:
        return;
    L22:
        r2 = false;
        goto L24
    L14:
        if (this.i.getHeight() == this.p) goto L16;
    L9:
        if (this.j != null) goto L12;
        goto L10
    }

    private void C(String r6) {
        if (r6 == null) goto L11;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[Beauty  ]setBeauty5Effect is true!");
        this.t = true;
        String r2 = r6.substring(0, r6.lastIndexOf("/"));
        int r3 = this.P;
        if (r3 != 0) goto L7;
        this.P = OrangeFilter.createEffectFromFile(this.I, r6, r2);
    L9:
        if (OrangeFilter.getEffectInfo(this.I, this.P, this.c0) != 0) goto L18;
        this.Q = this.c0.filterList[0];
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "get mBeauty5EffectId:" + this.Q + " mBeauty5EffectHandle:" + this.P);
        return;
    L18:
        return;
    L7:
        OrangeFilter.updateEffectFromFile(this.I, r3, r6, r2);
        goto L9
    L11:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[Beauty  ]setBeauty5Effect is false!");
        this.t = false;
        int r7 = this.P;
        if (r7 == 0) goto L14;
        OrangeFilter.destroyEffect(this.I, r7);
        this.P = 0;
    L14:
        OrangeFilter.OF_EffectInfo r8 = this.c0;
        if (r8 == null) goto L20;
        r8.filterList[0] = 0;
        r8.paramfCount = 0;
        this.Q = 0;
        return;
    }

    private void D(float r4) {
        if (this.P == 0) goto L5;
        int r0 = this.I;
        int r2 = this.Q;
    L6:
        OrangeFilter.setFilterParamf(r0, r2, 0, r4);
        return;
    L5:
        r0 = this.I;
        r2 = this.O;
        goto L6
    }

    private void E(float r5) {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[Beauty  ]setBeautyParam: " + r5);
        if (r5 <= 1.0E-5f) goto L5;
        this.s = true;
    L6:
        int r1 = this.L;
        if (r1 == 0) goto L10;
        OrangeFilter.getFilterParamfData(this.I, r1, 0, this.b0);
        OrangeFilter.OF_Paramf r2 = this.b0;
        float r3 = r2.minVal;
        OrangeFilter.setFilterParamf(this.I, this.L, 0, r3 + ((r2.maxVal - r3) * r5));
    L10:
        if (this.P == 0) goto L12;
        OrangeFilter.getFilterParamfData(this.I, this.Q, 0, this.b0);
        OrangeFilter.OF_Paramf r4 = this.b0;
        float r6 = r4.minVal;
        float r7 = r6 + ((r4.maxVal - r6) * r5);
        int r8 = this.I;
        int r9 = this.Q;
    L13:
        OrangeFilter.setFilterParamf(r8, r9, 0, r7);
        return;
    L12:
        OrangeFilter.getFilterParamfData(this.I, this.O, 0, this.b0);
        OrangeFilter.OF_Paramf r10 = this.b0;
        float r11 = r10.minVal;
        r7 = r11 + ((r10.maxVal - r11) * r5);
        r8 = this.I;
        r9 = this.O;
        goto L13
    L5:
        this.s = false;
        goto L6
    }

    private void I(Map<Integer, Float> r15) {
        if (r15 != null) goto L5;
    L35:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[sjc]..not use FaceLift....");
        if (this.w == false) goto L38;
        OrangeFilter.setFilterParamf(this.I, this.L, 0, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.O, 0, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.M, 0, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.R, 8, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.R, 0, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.R, 5, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.R, 24, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.R, 18, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.R, 12, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.R, 15, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.R, 21, 0.0f);
    L38:
        this.w = false;
        this.x = true;
        this.z = true;
        return;
    L5:
        if (r15.isEmpty() == true) goto L35;
        this.w = true;
        Iterator<Integer> r10 = r15.keySet().iterator();
    L9:
        if (r10.hasNext() == false) goto L34;
        Integer r11 = r10.next();
        switch(r11.intValue()) {
            case 1: goto L28;
            case 2: goto L23;
            case 3: goto L20;
            case 4: goto L19;
            case 5: goto L18;
            case 6: goto L17;
            case 7: goto L16;
            case 8: goto L15;
            case 9: goto L14;
            case 10: goto L13;
            default: goto L9;
        };
    L13:
        float r12 = r15.get(r11).floatValue();
        OrangeFilter.setFilterParamf(this.I, this.R, 21, r12);
        StringBuilder r13 = new StringBuilder();
        String r14 = "[sjc]..FaceLift.CHIN: ";
    L21:
        r13.append(r14);
        r13.append(r12);
    L22:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", r13.toString());
        goto L9
    L14:
        r12 = r15.get(r11).floatValue();
        OrangeFilter.setFilterParamf(this.I, this.R, 15, r12);
        r13 = new StringBuilder();
        r14 = "[sjc]..FaceLift.MOUTH: ";
        goto L21
    L15:
        r12 = r15.get(r11).floatValue();
        OrangeFilter.setFilterParamf(this.I, this.R, 12, r12);
        r13 = new StringBuilder();
        r14 = "[sjc]..FaceLift.NOSE: ";
        goto L21
    L16:
        r12 = r15.get(r11).floatValue();
        OrangeFilter.setFilterParamf(this.I, this.R, 18, r12);
        r13 = new StringBuilder();
        r14 = "[sjc]..FaceLift.CHEEKBONES: ";
        goto L21
    L17:
        r12 = r15.get(r11).floatValue();
        OrangeFilter.setFilterParamf(this.I, this.R, 24, r12);
        r13 = new StringBuilder();
        r14 = "[sjc]..FaceLift.FOREHEAD: ";
        goto L21
    L18:
        r12 = r15.get(r11).floatValue();
        OrangeFilter.setFilterParamf(this.I, this.R, 5, r12);
        r13 = new StringBuilder();
        r14 = "[sjc]..FaceLift.SMALL_FACE: ";
        goto L21
    L19:
        r12 = r15.get(r11).floatValue();
        OrangeFilter.setFilterParamf(this.I, this.R, 0, r12);
        r13 = new StringBuilder();
        r14 = "[sjc]..FaceLift.THIN_FACE: ";
        goto L21
    L20:
        r12 = r15.get(r11).floatValue();
        OrangeFilter.setFilterParamf(this.I, this.R, 8, r12);
        r13 = new StringBuilder();
        r14 = "[sjc]..FaceLift.BIG_EYES: ";
        goto L21
    L23:
        float r16 = r15.get(r11).floatValue();
        if (r16 <= 1.0E-5f) goto L26;
        boolean r17 = true;
    L27:
        this.z = r17;
        OrangeFilter.setFilterParamf(this.I, this.O, 0, r16);
        r13 = new StringBuilder();
        r13.append("[sjc]..FaceLift.DERMABARSION: ");
        r13.append(r16);
        r13.append(" mIsUseDermabrasion: ");
        boolean r18 = this.z;
    L33:
        r13.append(r18);
        goto L22
    L26:
        r17 = false;
        goto L27
    L28:
        float r19 = r15.get(r11).floatValue();
        if (r19 <= 1.0E-5f) goto L31;
        boolean r110 = true;
    L32:
        this.x = r110;
        OrangeFilter.setFilterParamf(this.I, this.M, 0, r19);
        r13 = new StringBuilder();
        r13.append("[sjc]..FaceLift.WHITENESS: ");
        r13.append(r19);
        r13.append(" , mIsUseWhiteNess: ");
        r18 = this.x;
        goto L33
    L31:
        r110 = false;
        goto L32
    }

    private void K(Map<Integer, Float> r18) {
        int r2 = 37;
        int r11 = 1;
        if (r18 != null) goto L5;
    L52:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[sjc]..not use FaceLiftOpt....");
        if (this.A == false) goto L55;
        D(0.0f);
        OrangeFilter.setFilterParamf(this.I, this.M, 0, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.L, 0, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.S, 18, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.S, 1, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.S, 6, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.S, 12, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.S, 9, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.S, 26, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.S, 32, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.S, 23, 0.0f);
        OrangeFilter.setFilterParamf(this.I, this.S, 37, 0.0f);
    L55:
        this.A = false;
        this.x = true;
        this.z = true;
        return;
    L5:
        if (r18.isEmpty() == true) goto L52;
        this.A = true;
        Iterator<Integer> r13 = r18.keySet().iterator();
    L9:
        if (r13.hasNext() == false) goto L51;
        Integer r14 = r13.next();
        int r15 = r14.intValue();
        if (r15 == r11) goto L47;
        if (r15 == 6) goto L46;
        if (r15 == 9) goto L45;
        if (r15 == 12) goto L44;
        if (r15 != 18) goto L17;
        float r3 = r18.get(r14).floatValue();
        OrangeFilter.setFilterParamf(this.I, this.S, 18, r3);
        StringBuilder r12 = new StringBuilder();
        String r16 = "[sjc]..FaceLift.BIG_EYES: ";
    L48:
        r12.append(r16);
        r12.append(r3);
        String r4 = r12.toString();
    L49:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", r4);
    L50:
        r2 = 37;
        r11 = 1;
        goto L9
    L17:
        if (r15 == 23) goto L42;
        if (r15 == 26) goto L41;
        if (r15 == 32) goto L38;
        if (r15 != r2) goto L22;
        float r17 = r18.get(r14).floatValue();
        OrangeFilter.setFilterParamf(this.I, this.S, r2, r17);
        StringBuilder r19 = new StringBuilder();
        String r110 = "[sjc]..FaceLift.CHIN: ";
    L39:
        r19.append(r110);
        r19.append(r17);
    L40:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", r19.toString());
        goto L50
    L22:
        if (r15 != 101) goto L24;
        float r111 = r18.get(r14).floatValue();
        if (r111 <= 1.0E-5f) goto L34;
        boolean r112 = true;
    L35:
        this.y = r112;
        OrangeFilter.setFilterParamf(this.I, this.M, 0, r111);
        r19 = new StringBuilder();
        r19.append("[sjc]..FaceLift.WHITENESS: ");
        r19.append(r111);
        r19.append(" , mIsUseLookupTable: ");
        boolean r113 = this.y;
    L36:
        r19.append(r113);
        goto L40
    L34:
        r112 = false;
        goto L35
    L24:
        if (r15 != 102) goto L50;
        float r114 = r18.get(r14).floatValue();
        if (r114 <= 1.0E-5f) goto L29;
        boolean r115 = true;
    L30:
        this.z = r115;
        D(r114);
        r19 = new StringBuilder();
        r19.append("[sjc]..FaceLift.DERMABARSION: ");
        r19.append(r114);
        r19.append(" mIsUseDermabrasion: ");
        r113 = this.z;
        goto L36
    L29:
        r115 = false;
        goto L30
    L38:
        r17 = r18.get(r14).floatValue();
        OrangeFilter.setFilterParamf(this.I, this.S, 32, r17);
        r19 = new StringBuilder();
        r110 = "[sjc]..FaceLift.MOUTH: ";
        goto L39
    L41:
        float r116 = r18.get(r14).floatValue();
        OrangeFilter.setFilterParamf(this.I, this.S, 26, r116);
        r4 = "[sjc]..FaceLift.NOSE: " + r116;
        goto L49
    L42:
        float r5 = r18.get(r14).floatValue();
        OrangeFilter.setFilterParamf(this.I, this.S, 23, r5);
        r4 = "[sjc]..FaceLift.NOSE: " + r5;
        goto L49
    L44:
        r3 = r18.get(r14).floatValue();
        OrangeFilter.setFilterParamf(this.I, this.S, 12, r3);
        r12 = new StringBuilder();
        r16 = "[sjc]..FaceLift.FOREHEAD: ";
        goto L48
    L45:
        r3 = r18.get(r14).floatValue();
        OrangeFilter.setFilterParamf(this.I, this.S, 9, r3);
        r12 = new StringBuilder();
        r16 = "[sjc]..FaceLift.CHEEKBONES: ";
        goto L48
    L46:
        r3 = r18.get(r14).floatValue();
        OrangeFilter.setFilterParamf(this.I, this.S, 6, r3);
        r12 = new StringBuilder();
        r16 = "[sjc]..FaceLift.SMALL_FACE: ";
        goto L48
    L47:
        r3 = r18.get(r14).floatValue();
        OrangeFilter.setFilterParamf(this.I, this.S, 1, r3);
        r12 = new StringBuilder();
        r16 = "[sjc]..FaceLift.THIN_FACE: ";
        goto L48
    }

    private void P(String r4) {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[Beauty  ]setLookupTable effectPath: " + r4);
        if (r4 != null) goto L5;
    L9:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[Beauty  ]mIsUseLookupTable = false");
        this.y = false;
        return;
    L5:
        if (r4.isEmpty() == true) goto L9;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[Beauty  ]effectPath != null && !effectPath.isEmpty()");
        if (new File(r4).exists() == false) goto L11;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[Beauty  ]effectFile != null && effectFile.exists()");
        this.y = true;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "Perform the lookUpTable: " + r4);
        OrangeFilter.setLookupTable(this.I, this.M, r4);
        this.C = r4;
        return;
    }

    private void R(String r5, String r6) {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[Beauty  ] stickerEffect: " + r5 + " ,stickerLutEffect:" + r6);
        if (r5 == null) goto L18;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[Beauty  ]useSticker is true!");
        this.u = true;
        String r0 = r5.substring(0, r5.lastIndexOf("/"));
        int r2 = this.f1046J;
        if (r2 != 0) goto L7;
        this.f1046J = OrangeFilter.createEffectFromFile(this.I, r5, r0);
    L8:
        if (r6 == null) goto L14;
        int r7 = this.K;
        if (r7 != 0) goto L12;
        this.K = OrangeFilter.createEffectFromFile(this.I, r6, r0);
        goto L14
    L12:
        OrangeFilter.updateEffectFromFile(this.I, r7, r6, r0);
    L14:
        if (OrangeFilter.getEffectInfo(this.I, this.f1046J, this.c0) == 0) goto L16;
    L27:
        p r8 = this.b;
        if (r8 == null) goto L31;
        r8.b(6);
        return;
    L31:
        return;
    L16:
        if (this.c0.version >= 4) goto L27;
        OrangeFilter.setEffectMirrorMode(this.I, this.f1046J, 1);
        goto L27
    L7:
        OrangeFilter.updateEffectFromFile(this.I, r2, r5, r0);
        goto L8
    L18:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[Beauty  ]useSticker is false!");
        this.u = false;
        int r9 = this.f1046J;
        if (r9 == 0) goto L21;
        OrangeFilter.destroyEffect(this.I, r9);
        this.f1046J = 0;
    L21:
        int r10 = this.K;
        if (r10 == 0) goto L24;
        OrangeFilter.destroyEffect(this.I, r10);
        this.K = 0;
    L24:
        OrangeFilter.OF_EffectInfo r11 = this.c0;
        if (r11 == null) goto L27;
        r11.paramfCount = 0;
        goto L27
    }

    private boolean V(String r7) {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[sjc] setStickerDirPath: " + r7);
        if (r7 == null) goto L5;
        HashMap<String, String> r8 = FileUtil.checkEffectConfig(r7, r7 + "/effectconfig.conf");
        this.F = r8.get("sticker");
        String r9 = r8.get("sticker_lut");
    L6:
        this.E = r9;
        String r10 = this.F;
        if (r10 == null) goto L17;
        int r4 = this.I;
        if (r4 != 0) goto L12;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[sjc] setStickerDirPath: mOfContextId == 0 不能使用");
        return false;
    L12:
        int r11 = OrangeFilter.isSupportEffect(r4, r10);
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[sjc] setStickerDirPath mStickerEffect supportValue = " + r11 + " mStickerEffect " + this.F);
        if (r11 == 0) goto L17;
        String r12 = "[sjc] setStickerDirPath mStickerEffect isSupportEffect == false";
    L15:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", r12);
        return false;
    L17:
        String r13 = this.E;
        if (r13 == null) goto L26;
        int r5 = this.I;
        if (r5 != 0) goto L23;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[sjc] setStickerDirPath: mOfContextId == 0 不能使用");
        return false;
    L23:
        int r14 = OrangeFilter.isSupportEffect(r5, r13);
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[sjc] setStickerDirPath mStickerLutEffect supportValue = " + r14 + " mStickerEffect " + this.F);
        if (r14 == 0) goto L26;
        r12 = "[sjc] setStickerDirPath mStickerLutEffect isSupportEffect == false";
    L26:
        R(this.F, this.E);
        return true;
    L5:
        r9 = null;
        this.F = null;
        goto L6
    }

    private void W(float r5) {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[Beauty  ]setThinFaceParam: " + r5);
        if (r5 <= 1.0E-5f) goto L5;
        this.r = true;
    L6:
        int r2 = this.N;
        if (r2 == 0) goto L9;
        OrangeFilter.getFilterParamfData(this.I, r2, 0, this.b0);
        OrangeFilter.OF_Paramf r1 = this.b0;
        float r3 = r1.minVal;
        OrangeFilter.setFilterParamf(this.I, this.N, 0, r3 + ((r1.maxVal - r3) * r5));
        return;
    L9:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d("GPUImageBeautyOrangeFilter", "setThinFace mFilterBasicThinFace == invalid");
        return;
    L5:
        this.r = false;
        goto L6
    }

    private void Y() {
        s(this.G);
        int r0 = this.N;
        if (r0 == 0) goto L5;
        OrangeFilter.destroyFilter(this.I, r0);
        this.N = OrangeFilter.createFilter(this.I, "BasicThinFaceFilter");
    L5:
        int r1 = this.O;
        if (r1 == 0) goto L8;
        OrangeFilter.destroyFilter(this.I, r1);
        this.O = OrangeFilter.createFilter(this.I, "BeautyFilter5");
    L8:
        int r2 = this.R;
        if (r2 == 0) goto L11;
        OrangeFilter.destroyFilter(this.I, r2);
        this.R = OrangeFilter.createFilter(this.I, "FaceLiftingOptFilter");
    L11:
        int r3 = this.S;
        if (r3 == 0) goto L15;
        OrangeFilter.destroyFilter(this.I, r3);
        this.S = OrangeFilter.createFilter(this.I, "FaceLiftingOptFilter");
        return;
    }

    public static /* synthetic */ void a(m r0, Map r1) {
        r0.v(r1);
    }

    public static /* synthetic */ void b(m r0, float r1) {
        r0.u(r1);
    }

    public static /* synthetic */ void c(m r0, String r1) {
        r0.x(r1);
    }

    public static /* synthetic */ void d(m r0, float r1) {
        r0.A(r1);
    }

    public static /* synthetic */ void e(m r0, float r1) {
        r0.y(r1);
    }

    public static /* synthetic */ void f(m r0, Map r1) {
        r0.w(r1);
    }

    public static /* synthetic */ void g(m r0, String r1) {
        r0.z(r1);
    }

    private void h() {
        if (this.x == false) goto L8;
        if (this.H == PhonePerformanceLevel.Level_2) goto L8;
        OrangeFilterWrapper.checkTextureId(this.i, this.j);
        OrangeFilter.applyFilter(this.I, this.L, this.i.getTextureId(), 3553, this.j.getTextureId(), 3553, 0, 0, this.o, this.p, null);
        OrangeFilterWrapper.swap(this.i, this.j);
    L8:
        if (this.s == true) goto L12;
        if (this.z == true) goto L12;
    L15:
        if (this.y == false) goto L18;
        OrangeFilterWrapper.checkTextureId(this.i, this.j);
        OrangeFilter.applyFilter(this.I, this.M, this.i.getTextureId(), 3553, this.j.getTextureId(), 3553, 0, 0, this.o, this.p, null);
        OrangeFilterWrapper.swap(this.i, this.j);
        return;
    L18:
        return;
    L12:
        if (this.H == PhonePerformanceLevel.Level_2) goto L15;
        k();
        goto L15
    }

    private int i() {
        int r0 = OrangeFilter.createContext();
        this.I = r0;
        OrangeFilter.setConfigBool(r0, 3, false);
        this.e = new tv.athena.live.component.videoeffect.thunderbolt.beauty.a(this.I);
        this.f = new ARJoyPKRender(this.I);
        this.L = OrangeFilter.createFilter(this.I, "LookUpTableFilter");
        this.M = OrangeFilter.createFilter(this.I, "LookUpTableFilter");
        this.N = OrangeFilter.createFilter(this.I, "BasicThinFaceFilter");
        this.O = OrangeFilter.createFilter(this.I, "BeautyFilter5");
        this.k0.e(this.I);
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "createOF " + this.g0);
        if (this.g0 == true) goto L5;
        this.R = OrangeFilter.createFilter(this.I, "FaceLiftingFilter");
        this.S = OrangeFilter.createFilter(this.I, "FaceLiftingOptFilter");
        this.T = OrangeFilter.createAvatar(this.I, "", 1);
    L5:
        return 0;
    }

    private void j() {
        int r0 = this.f1046J;
        if (r0 == 0) goto L5;
        OrangeFilter.destroyEffect(this.I, r0);
        this.f1046J = 0;
    L5:
        int r1 = this.K;
        if (r1 == 0) goto L8;
        OrangeFilter.destroyEffect(this.I, r1);
        this.K = 0;
    L8:
        int r2 = this.M;
        if (r2 == 0) goto L11;
        OrangeFilter.destroyFilter(this.I, r2);
        this.M = 0;
    L11:
        int r3 = this.L;
        if (r3 == 0) goto L14;
        OrangeFilter.destroyFilter(this.I, r3);
        this.L = 0;
    L14:
        int r4 = this.N;
        if (r4 == 0) goto L17;
        OrangeFilter.destroyFilter(this.I, r4);
        this.N = 0;
    L17:
        int r5 = this.O;
        if (r5 == 0) goto L20;
        OrangeFilter.destroyFilter(this.I, r5);
        this.O = 0;
    L20:
        int r6 = this.P;
        if (r6 == 0) goto L23;
        OrangeFilter.destroyEffect(this.I, r6);
        this.P = 0;
        this.Q = 0;
    L23:
        int r7 = this.R;
        if (r7 == 0) goto L26;
        OrangeFilter.destroyFilter(this.I, r7);
        this.R = 0;
    L26:
        int r8 = this.S;
        if (r8 == 0) goto L29;
        OrangeFilter.destroyFilter(this.I, r8);
        this.S = 0;
    L29:
        int r9 = this.T;
        if (r9 == 0) goto L32;
        OrangeFilter.destroyAvatar(this.I, r9);
        this.T = 0;
    L32:
        tv.athena.live.component.videoeffect.thunderbolt.beauty.a r10 = this.e;
        if (r10 == null) goto L35;
        r10.b();
    L35:
        ARJoyPKRender r11 = this.f;
        if (r11 == null) goto L38;
        r11.b();
    L38:
        b r12 = this.k0;
        if (r12 == null) goto L42;
        r12.b();
    L42:
        if (this.e0.size() <= 0) goto L47;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[Beauty  ]onDestroy mDelegateList.size(): " + this.e0.size());
        Iterator<n> r13 = this.e0.iterator();
    L45:
        if (r13.hasNext() == false) goto L47;
        r13.next().b();
        r13.remove();
    L47:
        int r14 = this.I;
        if (r14 == (-1)) goto L52;
        OrangeFilter.destroyContext(r14);
        return;
    }

    private void k() {
        if (this.P == 0) goto L5;
        OrangeFilterWrapper.checkTextureId(this.i, this.j);
        OrangeFilter.OF_Texture r2 = new OrangeFilter.OF_Texture();
        OrangeFilter.OF_Texture[] r1 = {r2};
        r2.textureID = this.i.getTextureId();
        OrangeFilter.OF_Texture r3 = r1[0];
        r3.format = 6408;
        r3.width = this.o;
        r3.height = this.p;
        r3.target = 3553;
        OrangeFilter.OF_Texture r4 = new OrangeFilter.OF_Texture();
        OrangeFilter.OF_Texture[] r0 = {r4};
        r4.textureID = this.j.getTextureId();
        OrangeFilter.OF_Texture r5 = r0[0];
        r5.format = 6408;
        r5.width = this.o;
        r5.height = this.p;
        r5.target = 3553;
        OrangeFilter.applyFrame(this.I, this.Q, r1, r0);
    L6:
        OrangeFilterWrapper.swap(this.i, this.j);
        return;
    L5:
        OrangeFilterWrapper.checkTextureId(this.i, this.j);
        OrangeFilter.applyFilter(this.I, this.O, this.i.getTextureId(), 3553, this.j.getTextureId(), 3553, 0, 0, this.o, this.p, null);
        goto L6
    }

    private void l(OrangeFilter.OF_FrameData r14) {
        if (this.q == false) goto L8;
        OrangeFilterWrapper.checkTextureId(this.i, this.j);
        int r3 = this.R;
        if (r3 == 0) goto L9;
        OrangeFilter.applyFilter(this.I, r3, this.i.getTextureId(), 3553, this.j.getTextureId(), 3553, 0, 0, this.o, this.p, r14);
        OrangeFilterWrapper.swap(this.i, this.j);
        return;
    L9:
        return;
    }

    private void m(OrangeFilter.OF_FrameData r14) {
        if (this.q == false) goto L6;
        OrangeFilterWrapper.checkTextureId(this.i, this.j);
        OrangeFilter.applyFilter(this.I, this.S, this.i.getTextureId(), 3553, this.j.getTextureId(), 3553, 0, 0, this.o, this.p, r14);
        OrangeFilterWrapper.swap(this.i, this.j);
        return;
    }

    private void n(GLShaderProgram r9, FloatBuffer r10, FloatBuffer r11) {
        r10.position(0);
        r9.setVertexAttribPointer("aPosition", 2, 5126, false, 0, r10);
        r11.position(0);
        r9.setVertexAttribPointer("aTextureCoord", 2, 5126, false, 0, r11);
        GLES20.glDrawArrays(5, 0, 4);
        r9.disableVertexAttribPointer("aPosition");
        r9.disableVertexAttribPointer("aTextureCoord");
    }

    private void o(OrangeFilter.OF_FrameData r14) {
        if (this.q == true) goto L9;
        OrangeFilterWrapper.checkTextureId(this.i, this.j);
        OrangeFilter.applyEffect(this.I, this.f1046J, this.i.getTextureId(), 3553, this.j.getTextureId(), 3553, 0, 0, this.o, this.p, null);
        OrangeFilterWrapper.swap(this.i, this.j);
        if (this.K == 0) goto L15;
        OrangeFilterWrapper.checkTextureId(this.i, this.j);
        OrangeFilter.applyEffect(this.I, this.K, this.i.getTextureId(), 3553, this.j.getTextureId(), 3553, 0, 0, this.o, this.p, null);
    L7:
        OrangeFilterWrapper.swap(this.i, this.j);
        return;
    L15:
        return;
    L9:
        if (this.K == 0) goto L11;
        OrangeFilterWrapper.checkTextureId(this.i, this.j);
        OrangeFilter.applyEffect(this.I, this.K, this.i.getTextureId(), 3553, this.j.getTextureId(), 3553, 0, 0, this.o, this.p, r14);
        OrangeFilterWrapper.swap(this.i, this.j);
    L11:
        OrangeFilterWrapper.checkTextureId(this.i, this.j);
        if ((OrangeFilter.getRequiredFrameData(this.I, new int[]{this.f1046J}) & 256) == 0) goto L14;
        OrangeFilter.applyAvatar(this.I, this.T, r14);
    L14:
        OrangeFilter.applyEffect(this.I, this.f1046J, this.i.getTextureId(), 3553, this.j.getTextureId(), 3553, 0, 0, this.o, this.p, r14);
        goto L7
    }

    private void p(OrangeFilter.OF_FrameData r14) {
        if (this.q == false) goto L8;
        OrangeFilterWrapper.checkTextureId(this.i, this.j);
        int r3 = this.N;
        if (r3 == 0) goto L9;
        OrangeFilter.applyFilter(this.I, r3, this.i.getTextureId(), 3553, this.j.getTextureId(), 3553, 0, 0, this.o, this.p, r14);
        OrangeFilterWrapper.swap(this.i, this.j);
        return;
    L9:
        return;
    }

    private void q() {
        p r0 = this.b;
        if (r0 == null) goto L16;
        boolean r2 = this.u;
        if (r2 == true) goto L7;
    L9:
        if (r2 == true) goto L11;
    L15:
        r0.b(0);
        goto L16
    L11:
        if (this.q == true) goto L15;
        int r1 = this.d + 1;
        this.d = r1;
        if (r1 <= 10) goto L19;
        r0.b(2);
        return;
    L19:
        return;
    L7:
        if (this.q == false) goto L9;
        r0.b(1);
        return;
    L16:
        this.d = 0;
    }

    private void s(PhonePerformanceLevel r3) {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[Beauty  ][sjc] ,mCurrentPhoneLevel:" + r3);
        if (r3 != PhonePerformanceLevel.Level_0) goto L7;
        int r4 = this.I;
        int r0 = 0;
    L5:
        OrangeFilter.setConfigInt(r4, 9, r0);
        return;
    L7:
        if (r3 != PhonePerformanceLevel.Level_1) goto L10;
        r4 = this.I;
        r0 = 1;
        goto L5
    L10:
        if (r3 != PhonePerformanceLevel.Level_2) goto L13;
        r4 = this.I;
        r0 = 2;
        goto L5
    }

    private boolean t() {
        boolean r0 = this.e.e();
        boolean r1 = this.f.c();
        boolean r2 = this.k0.c();
        if (this.s == false) goto L5;
    L21:
        return true;
    L5:
        if (this.r == true) goto L21;
        if (this.u == true) goto L21;
        if (r0 == true) goto L21;
        if (r1 == true) goto L21;
        if (this.v == true) goto L21;
        if (this.w == true) goto L21;
        if (this.A == true) goto L21;
        if (this.y == true) goto L21;
        if (r2 == true) goto L21;
        return false;
    }

    private /* synthetic */ void u(float r1) {
        E(r1);
    }

    private /* synthetic */ void v(Map r1) {
        I(r1);
    }

    private /* synthetic */ void w(Map r1) {
        K(r1);
    }

    private /* synthetic */ void x(String r1) {
        P(r1);
    }

    private /* synthetic */ void y(float r5) {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[Beauty  ]setLookupTableParam: " + r5);
        if (r5 <= 1.0E-5f) goto L5;
        this.y = true;
    L6:
        int r2 = this.M;
        if (r2 == 0) goto L9;
        OrangeFilter.getFilterParamfData(this.I, r2, 0, this.b0);
        OrangeFilter.OF_Paramf r1 = this.b0;
        float r3 = r1.minVal;
        OrangeFilter.setFilterParamf(this.I, this.M, 0, r3 + ((r1.maxVal - r3) * r5));
        return;
    L9:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d("GPUImageBeautyOrangeFilter", "setLookupTableParam, mFilterLookUpTable is invalid");
        return;
    L5:
        this.y = false;
        goto L6
    }

    private /* synthetic */ void z(String r1) {
        V(r1);
    }

    public void F(final float r3) {
        Handler r0 = this.f0;
        if (r0 != null) goto L5;
    L7:
        this.Y = r3;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d("GPUImageBeautyOrangeFilter", "GL thread handler is null or died, ignore setBeautyParam");
        return;
    L5:
        if (r0.getLooper().getThread().isAlive() == false) goto L7;
        this.f0.post(new g(this, r3));
    }

    public void G(tv.athena.live.component.videoeffect.thunderbolt.face.a r1) {
        this.h0 = r1;
    }

    public void H(final Map<Integer, Float> r3) {
        Handler r0 = this.f0;
        if (r0 != null) goto L5;
    L7:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d("GPUImageBeautyOrangeFilter", "GL thread handler is null, ignore setFaceLiftValue");
        this.W = r3;
        return;
    L5:
        if (r0.getLooper().getThread().isAlive() == false) goto L7;
        this.f0.post(new i(this, r3));
    }

    public void J(@NotNull final Map<Integer, Float> r3) {
        Handler r0 = this.f0;
        if (r0 != null) goto L5;
    L7:
        this.X = r3;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d("GPUImageBeautyOrangeFilter", "GL thread handler is null, ignore setFaceLiftValueOpt");
        return;
    L5:
        if (r0.getLooper().getThread().isAlive() == false) goto L7;
        this.f0.post(new l(this, r3));
    }

    public void L(float r3) {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "setFilterBeauty6Param " + r3);
        this.k0.d(r3);
    }

    public void M(boolean r1) {
        this.g0 = r1;
    }

    public void N(p r1) {
        this.b = r1;
    }

    public void O(final String r3) {
        this.C = r3;
        Handler r0 = this.f0;
        if (r0 != null) goto L5;
    L7:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d("GPUImageBeautyOrangeFilter", "GL thread handler is null or died, ignore setLookupTable");
        return;
    L5:
        if (r0.getLooper().getThread().isAlive() == false) goto L7;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[Beauty  ]mHandler != null && mHandler.getLooper().getThread().isAlive()");
        this.f0.post(new j(this, r3));
    }

    public void Q(final float r3) {
        Handler r0 = this.f0;
        if (r0 != null) goto L5;
    L7:
        this.a0 = r3;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d("GPUImageBeautyOrangeFilter", "GL thread handler is null or died, ignore setLookupParam");
        return;
    L5:
        if (r0.getLooper().getThread().isAlive() == false) goto L7;
        this.f0.post(new h(this, r3));
    }

    public void S(o r1) {
        this.l0 = r1;
    }

    public void T(PerformanceLevel r2) {
        int r3 = a.a[r2.ordinal()];
        if (r3 != 1) goto L5;
        PhonePerformanceLevel r4 = PhonePerformanceLevel.Level_2;
    L9:
        this.H = r4;
        return;
    L5:
        if (r3 == 2) goto L7;
        r4 = PhonePerformanceLevel.Level_0;
        goto L9
    L7:
        r4 = PhonePerformanceLevel.Level_1;
        goto L9
    }

    public void U(final String r3) {
        Handler r0 = this.f0;
        if (r0 != null) goto L5;
    L7:
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d("GPUImageBeautyOrangeFilter", "GL thread handler is null or died, ignore setStickerDirPath");
        this.U = r3;
        return;
    L5:
        if (r0.getLooper().getThread().isAlive() == false) goto L7;
        this.f0.post(new k(this, r3));
    }

    public void X(final float r3) {
        Handler r0 = this.f0;
        if (r0 != null) goto L5;
    L7:
        this.Z = r3;
        tv.athena.live.component.videoeffect.thunderbolt.util.a.d("GPUImageBeautyOrangeFilter", "GL thread handler is null or died, ignore setThinFaceParam");
        return;
    L5:
        if (r0.getLooper().getThread().isAlive() == false) goto L7;
        this.f0.post(new f(this, r3));
    }

    @Override // com.yy.mediaframework.gpuimage.custom.IGPUProcess
    public void onDestroy() {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "onDestroy OF Render");
        this.c = false;
        o r0 = this.l0;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        IntBuffer r1 = this.k;
        if (r1 == null) goto L8;
        GLES20.glDeleteFramebuffers(1, r1);
    L8:
        GLTexture r2 = this.i;
        if (r2 == null) goto L11;
        r2.destory();
        this.j.destory();
    L11:
        GLShaderProgram r3 = this.g;
        if (r3 == null) goto L14;
        r3.destory();
    L14:
        GLShaderProgram r4 = this.h;
        if (r4 == null) goto L17;
        r4.destory();
    L17:
        j();
    }

    @Override // com.yy.mediaframework.gpuimage.custom.IGPUProcess
    public void onDraw(int r2, FloatBuffer r3) {
        B(r2, this.a, r3);
    }

    @Override // com.yy.mediaframework.gpuimage.custom.IGPUProcess
    public void onInit(int r4, int r5, int r6) {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "onInit OF");
        i();
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "mOfContextId=" + this.I);
        this.n = r4;
        this.o = r5;
        this.p = r6;
        if (r4 != 36197) goto L5;
        n0 = o0;
    L5:
        this.a.put(p0).position(0);
        IntBuffer r7 = IntBuffer.allocate(1);
        this.k = r7;
        GLES20.glGenFramebuffers(1, r7);
        GLShaderProgram r8 = new GLShaderProgram();
        this.g = r8;
        r8.setProgram("attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTexCoord;\n\nvoid main()\n{\n    gl_Position = aPosition;\n    vTexCoord = aTextureCoord.xy;\n}", n0);
        GLShaderProgram r9 = new GLShaderProgram();
        this.h = r9;
        r9.setProgram("attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTexCoord;\n\nvoid main()\n{\n    gl_Position = aPosition;\n    vTexCoord = aTextureCoord.xy;\n}", "precision mediump float;\nvarying vec2 vTexCoord;\nuniform sampler2D uTexture0;\n\nvoid main()\n{\n    vec4 color = texture2D(uTexture0, vTexCoord);\n    gl_FragColor = color; //vec4(color.y, color.y, color.y, 1.0);\n}");
        this.l = IntBuffer.allocate(1);
        this.f0 = new Handler(Looper.myLooper());
        this.c = true;
        String r10 = this.C;
        if (r10 == null) goto L8;
        P(r10);
    L8:
        String r11 = this.V;
        if (r11 == null) goto L11;
        C(r11);
        this.V = null;
    L11:
        String r12 = this.U;
        if (r12 == null) goto L14;
        U(r12);
        this.U = null;
    L14:
        Map<Integer, Float> r13 = this.W;
        if (r13 == null) goto L17;
        I(r13);
        this.W = null;
    L17:
        Map<Integer, Float> r14 = this.X;
        if (r14 == null) goto L20;
        K(r14);
        this.X = null;
    L20:
        E(this.Y);
        X(this.Z);
        Q(this.a0);
        Y();
        o r15 = this.l0;
        if (r15 == null) goto L24;
        r15.a();
        return;
    }

    @Override // com.yy.mediaframework.gpuimage.custom.IGPUProcess
    public void onOutputSizeChanged(int r3, int r4) {
        tv.athena.live.component.videoeffect.thunderbolt.util.a.c("GPUImageBeautyOrangeFilter", "[Beauty  ]onOutputSizeChanged OF width: " + r3 + " ,height: " + r4);
        this.o = r3;
        this.p = r4;
    }

    public tv.athena.live.component.videoeffect.thunderbolt.beauty.a r() {
        return this.e;
    }
}
