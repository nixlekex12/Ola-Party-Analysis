package com.ycloud.facedetection;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.orangefilter.OrangeFilter;
import com.sensetime.stmobile.STMobileFaceAttributeNative;
import com.sensetime.stmobile.STMobileHumanActionNative;
import com.sensetime.stmobile.model.STFaceAttribute;
import com.sensetime.stmobile.model.STHumanAction;
import com.sensetime.stmobile.model.STMobile106;
import com.sensetime.stmobile.model.STMobileBodyInfo;
import com.sensetime.stmobile.model.STMobileFaceInfo;
import com.sensetime.stmobile.model.STMobileHandInfo;
import com.sensetime.stmobile.model.STPoint;
import com.sensetime.stmobile.utils.STLicenseUtils;
import com.sensetime.stmobile.utils.STUtils;
import com.ycloud.api.videorecord.CameraDataUtils;
import java.lang.reflect.Array;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    private static volatile e A;
    private static volatile e B;
    private final Object a;
    private final Object b;
    private long c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;
    private int i;
    private int j;
    private HandlerThread k;
    private Handler l;
    private STMobileHumanActionNative m;
    private STMobileFaceAttributeNative n;
    private Context o;
    private AtomicBoolean p;
    private com.ycloud.facedetection.model.a q;
    private ConcurrentLinkedQueue<com.ycloud.facedetection.model.a> r;
    private String s;
    private STHumanAction t;
    private long u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private long z;

    class a extends Handler {
        final /* synthetic */ e a;

        a(e r1, Looper r2) {
            this.a = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            int r0 = r3.what;
            if (r0 != 1001) goto L5;
            String r4 = (String) r3.obj;
            if (r4 == null) goto L16;
            e.a(this.a, r4);
            return;
        L16:
            return;
        L5:
            if (r0 != 1002) goto L17;
            int r5 = ((Integer) r3.obj).intValue();
            if (r5 == 0) goto L14;
            e.b(this.a, r5);
            return;
        L14:
            return;
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[CameraDataUtils.CameraDataFormat.values().length];
            a = r0;
            r0[CameraDataUtils.CameraDataFormat.CameraDataNV21.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[CameraDataUtils.CameraDataFormat.CameraDataGray8.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[CameraDataUtils.CameraDataFormat.CameraDataRGBA8888.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static {
        STMobileHumanActionNative.loadLibrary();     // Catch: Throwable -> L4
        return;
    L4:
        com.ycloud.toolbox.log.c.e("STMobileDetectionWrapper", "STMobileDetectionWrapper.loadLibrary failed");
    }

    public e(Context r6, boolean r7) {
        this.a = new Object();
        this.b = new Object();
        this.c = 1;
        int r0 = 0;
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = 5;
        this.j = 0;
        this.m = null;
        this.n = null;
        this.p = new AtomicBoolean(false);
        this.r = null;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = 1099527814656L;
        this.o = r6.getApplicationContext();
        this.q = null;
        this.r = new ConcurrentLinkedQueue();
    L3:
        if (r0 >= 5) goto L5;
        com.ycloud.facedetection.model.a r8 = new com.ycloud.facedetection.model.a();
        this.r.add(r8);
        r0 = r0 + 1;
        goto L3
    L5:
        this.v = r7;
    }

    static /* synthetic */ void a(e r0, String r1) {
        r0.d(r1);
    }

    static /* synthetic */ void b(e r0, int r1) {
        r0.u(r1);
    }

    private void c(STHumanAction r19, int r20, int r21) {
    L111:
        e = move-exception;
        e.printStackTrace();
        com.ycloud.toolbox.log.c.e(this, "[face] exception:" + e.toString());
        return;
    L4:
        if (this.e == true) goto L110;
        if (r19 == null) goto L127;
        com.ycloud.facedetection.model.a r4 = this.r.poll();     // Catch: Exception -> L111
        r4.a();     // Catch: Exception -> L111
        if (r4.a != null) goto L10;
        r4.a = new OrangeFilter.OF_FrameData();     // Catch: Exception -> L111
    L10:
        int r9 = 0;
        if (r19.faceCount > 0) goto L13;
        r4.d = 0;     // Catch: Exception -> L111
        OrangeFilter.OF_FrameData r5 = r4.a;     // Catch: Exception -> L111
        if (r5 == null) goto L57;
        r5.faceFrameDataArr = null;     // Catch: Exception -> L111
    L57:
        if (r19.bodyCount > 0) goto L59;
        r4.g = 0;     // Catch: Exception -> L111
        OrangeFilter.OF_FrameData r6 = r4.a;     // Catch: Exception -> L111
        if (r6 == null) goto L90;
        r6.bodyFrameDataArr = null;     // Catch: Exception -> L111
    L90:
        if (r19.handCount > 0) goto L92;
    L100:
        Object r2 = this.b;     // Catch: Exception -> L111
        monitor-enter(r2);     // Catch: Exception -> L111
        com.ycloud.facedetection.model.a r0 = this.q;     // Catch: Throwable -> L107
        this.q = r4;     // Catch: Throwable -> L107
        monitor-exit(r2);     // Catch: Throwable -> L107
        if (r0 == null) goto L128;
        this.r.add(r0);     // Catch: Exception -> L111
        return;
    L128:
        return;
    L107:
        th = move-exception;
        throw th;     // Catch: Exception -> L111
    L92:
        if (r19.handCount == r4.h) goto L94;
    L95:
        r4.a.gestureFrameDataArr = new OrangeFilter.OF_GestureFrameData[r19.handCount];     // Catch: Exception -> L111
    L97:
        if (r9 >= r19.handCount) goto L99;
        r4.a.gestureFrameDataArr[r9] = new OrangeFilter.OF_GestureFrameData();     // Catch: Exception -> L111
        r4.a.gestureFrameDataArr[r9].type = d.a(r19.hands[r9].handAction);     // Catch: Exception -> L111
        Rect r7 = r19.hands[r9].handRect.convertToRect();     // Catch: Exception -> L111
        float r10 = r20;
        r4.a.gestureFrameDataArr[r9].x = (r7.centerX() * 1.0f) / r10;     // Catch: Exception -> L111
        float r11 = r21;
        r4.a.gestureFrameDataArr[r9].y = (r7.centerY() * 1.0f) / r11;     // Catch: Exception -> L111
        r4.a.gestureFrameDataArr[r9].width = (r7.width() * 1.0f) / r10;     // Catch: Exception -> L111
        r4.a.gestureFrameDataArr[r9].height = (r7.height() * 1.0f) / r11;     // Catch: Exception -> L111
        com.ycloud.toolbox.log.c.l("STMobileDetectionWrapper", "Gesture Rect: (" + r4.a.gestureFrameDataArr[r9].x + ", " + r4.a.gestureFrameDataArr[r9].y + ", " + r4.a.gestureFrameDataArr[r9].width + ", " + r4.a.gestureFrameDataArr[r9].height + ")");     // Catch: Exception -> L111
        r9 = r9 + 1;     // Catch: Exception -> L111
    L99:
        r4.h = r19.handCount;     // Catch: Exception -> L111
        goto L100
    L94:
        if (r4.a.gestureFrameDataArr != null) goto L99;
    L59:
        if (r19.bodyCount == r4.g) goto L61;
    L62:
        r4.e = (float[][]) Array.newInstance(Float.TYPE, new int[]{r19.bodyCount, 28});     // Catch: Exception -> L111
    L64:
        if (r19.bodyCount == r4.g) goto L66;
    L67:
        r4.f = (float[][]) Array.newInstance(Float.TYPE, new int[]{r19.bodyCount, 14});     // Catch: Exception -> L111
    L69:
        if (r19.bodyCount == r4.g) goto L71;
    L72:
        r4.a.bodyFrameDataArr = new OrangeFilter.OF_BodyFrameData[r19.bodyCount];     // Catch: Exception -> L111
        int r8 = 0;
    L74:
        if (r8 >= r19.bodyCount) goto L76;
        r4.a.bodyFrameDataArr[r8] = new OrangeFilter.OF_BodyFrameData();     // Catch: Exception -> L111
        r8 = r8 + 1;     // Catch: Exception -> L111
    L76:
        r4.g = r19.bodyCount;     // Catch: Exception -> L111
        float[][] r12 = r4.e;     // Catch: Exception -> L111
        float[][] r13 = r4.f;     // Catch: Exception -> L111
        int r14 = 0;
    L78:
        if (r14 >= r19.bodyCount) goto L90;
        STPoint[] r15 = r19.bodys[r14].getKeyPoints();     // Catch: Exception -> L111
        int r16 = 0;
    L80:
        if (r16 >= 14) goto L82;
        int r17 = r16 * 2;     // Catch: Exception -> L111
        r12[r14][r17] = r15[r16].getX() / r20;     // Catch: Exception -> L111
        r12[r14][r17 + 1] = r15[r16].getY() / r21;     // Catch: Exception -> L111
        r16 = r16 + 1;     // Catch: Exception -> L111
        goto L80
    L82:
        r4.a.bodyFrameDataArr[r14].bodyPoints = r4.e[r14];     // Catch: Exception -> L111
        float[] r18 = r19.bodys[r14].getKeyPointsScore();     // Catch: Exception -> L111
        int r110 = 0;
    L83:
        if (r110 >= 14) goto L85;
        r13[r14][r110] = r18[r110];     // Catch: Exception -> L111
        r110 = r110 + 1;     // Catch: Exception -> L111
        goto L83
    L85:
        r4.a.bodyFrameDataArr[r14].bodyPointsScore = r4.f[r14];     // Catch: Exception -> L111
        r14 = r14 + 1;     // Catch: Exception -> L111
        goto L78
    L71:
        if (r4.a.bodyFrameDataArr != null) goto L76;
    L66:
        if (r4.f != null) goto L69;
    L61:
        if (r4.e != null) goto L64;
    L13:
        if (r19.faceCount == r4.d) goto L15;
    L16:
        r4.b = (float[][]) Array.newInstance(Float.TYPE, new int[]{r19.faceCount, 212});     // Catch: Exception -> L111
    L18:
        if (r19.faceCount == r4.d) goto L20;
    L21:
        r4.a.faceFrameDataArr = new OrangeFilter.OF_FaceFrameData[r19.faceCount];     // Catch: Exception -> L111
        int r22 = 0;
    L23:
        if (r22 >= r19.faceCount) goto L25;
        r4.a.faceFrameDataArr[r22] = new OrangeFilter.OF_FaceFrameData();     // Catch: Exception -> L111
        r22 = r22 + 1;     // Catch: Exception -> L111
    L25:
        r4.d = r19.faceCount;     // Catch: Exception -> L111
        float[][] r23 = r4.b;     // Catch: Exception -> L111
        int r111 = 0;
    L27:
        if (r111 >= r19.faceCount) goto L57;
        STPoint[] r112 = r19.faces[r111].getFace().getPointsArray();     // Catch: Exception -> L111
        int r113 = 0;
    L30:
        if (r113 >= 106) goto L32;
        int r114 = r113 * 2;     // Catch: Exception -> L111
        r23[r111][r114] = r112[r113].getX() / r20;     // Catch: Exception -> L111
        r23[r111][r114 + 1] = r112[r113].getY() / r21;     // Catch: Exception -> L111
        r113 = r113 + 1;     // Catch: Exception -> L111
        goto L30
    L32:
        OrangeFilter.OF_FaceFrameData r24 = r4.a.faceFrameDataArr[r111];     // Catch: Exception -> L111
        r24.facePoints = r4.b[r111];     // Catch: Exception -> L111
        if ((r19.faces[r111].getFaceAction() & 32) <= 0) goto L35;
        boolean r115 = true;
    L36:
        r24.isBrowJump = r115;     // Catch: Exception -> L111
        OrangeFilter.OF_FaceFrameData r25 = r4.a.faceFrameDataArr[r111];     // Catch: Exception -> L111
        if ((r19.faces[r111].getFaceAction() & 2) <= 0) goto L39;
        boolean r116 = true;
    L40:
        r25.isEyeBlink = r116;     // Catch: Exception -> L111
        OrangeFilter.OF_FaceFrameData r26 = r4.a.faceFrameDataArr[r111];     // Catch: Exception -> L111
        if ((r19.faces[r111].getFaceAction() & 4) <= 0) goto L43;
        boolean r117 = true;
    L44:
        r26.isMouthOpen = r117;     // Catch: Exception -> L111
        OrangeFilter.OF_FaceFrameData r27 = r4.a.faceFrameDataArr[r111];     // Catch: Exception -> L111
        if ((r19.faces[r111].getFaceAction() & 8) <= 0) goto L47;
        boolean r118 = true;
    L48:
        r27.isHeadYaw = r118;     // Catch: Exception -> L111
        OrangeFilter.OF_FaceFrameData r28 = r4.a.faceFrameDataArr[r111];     // Catch: Exception -> L111
        if ((r19.faces[r111].getFaceAction() & 16) <= 0) goto L51;
        boolean r119 = true;
    L52:
        r28.isHeadPitch = r119;     // Catch: Exception -> L111
        r4.a.faceFrameDataArr[r111].score = r19.faces[r111].getFace().getScore();     // Catch: Exception -> L111
        r111 = r111 + 1;     // Catch: Exception -> L111
        goto L27
    L51:
        r119 = false;
        goto L52
    L47:
        r118 = false;
        goto L48
    L43:
        r117 = false;
        goto L44
    L39:
        r116 = false;
        goto L40
    L35:
        r115 = false;
        goto L36
    L20:
        if (r4.a.faceFrameDataArr != null) goto L25;
    L15:
        if (r4.b != null) goto L18;
    L127:
        return;
    }

    private void d(String r15) {
        Object r0 = this.a;
        monitor-enter(r0);
        byte r3 = -1;
    L87:
        th = move-exception;
        throw th;
    L6:
        switch(r15.hashCode()) {
            case -2042834369: goto L39;
            case -2024452301: goto L36;
            case -1508570481: goto L33;
            case -828788734: goto L30;
            case 97521926: goto L27;
            case 778150857: goto L24;
            case 1186420323: goto L21;
            case 1419037671: goto L18;
            case 1430353595: goto L15;
            case 1510747862: goto L12;
            case 1577546110: goto L9;
            default: goto L42;
        };     // Catch: Throwable -> L87
    L42:
        if (r3 == 0) goto L60;
        if (r3 == 1) goto L59;
        if (r3 == 2) goto L55;
        if (r3 == 3) goto L53;
        if (r3 == 4) goto L52;
        if (r3 == 5) goto L51;
        if (r3 == 7) goto L50;
        long r2 = 0;
        String r1 = null;
    L62:
        if (r1 != null) goto L64;
        r1 = r15;
        boolean r5 = false;
    L65:
        STMobileHumanActionNative r6 = this.m;     // Catch: Throwable -> L87
        if (r6 == null) goto L74;
        if (r5 == false) goto L69;
        int r4 = r6.addSubModel(r1);     // Catch: Throwable -> L87
    L70:
        if (r4 != 0) goto L72;
        this.c = r2 | this.c;     // Catch: Throwable -> L87
    L72:
        com.ycloud.toolbox.log.c.k("STMobileDetectionWrapper", "add sub model path:" + r15 + " result: %d", new Object[]{Integer.valueOf(r4)});     // Catch: Throwable -> L87
    L85:
        monitor-exit(r0);     // Catch: Throwable -> L87
        return;
    L69:
        r4 = r6.addSubModelFromAssetFile(r1, this.o.getAssets());     // Catch: Throwable -> L87
        goto L70
    L74:
        if (STLicenseUtils.checkLicense(this.o) == true) goto L78;
        com.ycloud.toolbox.log.c.e("STMobileDetectionWrapper", "checkLicense failed.");     // Catch: Throwable -> L87
        monitor-exit(r0);     // Catch: Throwable -> L87
        return;
    L78:
        STMobileHumanActionNative r16 = new STMobileHumanActionNative();     // Catch: Throwable -> L87
        this.m = r16;     // Catch: Throwable -> L87
        if (r5 == false) goto L81;
        int r17 = r16.createInstance(r1, 0);     // Catch: Throwable -> L87
    L82:
        if (r17 != 0) goto L84;
        this.c |= r2;     // Catch: Throwable -> L87
        this.p.set(true);     // Catch: Throwable -> L87
        com.ycloud.toolbox.log.c.l("STMobileDetectionWrapper", "create instance from sub model success.");     // Catch: Throwable -> L87
        goto L85
    L84:
        this.m = null;     // Catch: Throwable -> L87
        com.ycloud.toolbox.log.c.l("STMobileDetectionWrapper", "create instance from sub model failed. ret: " + r17);     // Catch: Throwable -> L87
        goto L85
    L81:
        r17 = r16.createInstanceFromAssetFile(r1, 0, this.o.getAssets());     // Catch: Throwable -> L87
        goto L82
    L64:
        r5 = true;
        goto L65
    L50:
        r1 = com.ycloud.common.d.d().k();     // Catch: Throwable -> L87
        r2 = 134217728;
        goto L62
    L51:
        r1 = com.ycloud.common.d.d().l();     // Catch: Throwable -> L87
        r2 = 65536;
        goto L62
    L52:
        r1 = com.ycloud.common.d.d().h();     // Catch: Throwable -> L87
        r2 = 16777216;
        goto L62
    L53:
        String r7 = com.ycloud.common.d.d().f();     // Catch: Throwable -> L87
    L61:
        r1 = r7;
        r2 = 0;
        goto L62
    L55:
        if (l() == false) goto L58;
        monitor-exit(r0);     // Catch: Throwable -> L87
        return;
    L58:
        r1 = com.ycloud.common.d.d().j();     // Catch: Throwable -> L87
        r2 = this.z;     // Catch: Throwable -> L87
        goto L62
    L59:
        r7 = com.ycloud.common.d.d().g();     // Catch: Throwable -> L87
        goto L61
    L60:
        r7 = com.ycloud.common.d.d().i();     // Catch: Throwable -> L87
        goto L61
    L9:
        if (r15.equals("M_SenseME_Segment_1.5.0.model") == false) goto L42;
        r3 = 5;
        goto L42
    L12:
        if (r15.equals("M_SenseME_Iris_1.7.0.model") == false) goto L42;
        r3 = 3;
        goto L42
    L15:
        if (r15.equals("M_Segment_4x_Hair_1.1.0_v2_origin.model") == false) goto L42;
        r3 = 10;
        goto L42
    L18:
        if (r15.equals("M_SenseME_Body_Fourteen_1.3.1.model") == false) goto L42;
        r3 = 7;
        goto L42
    L21:
        if (r15.equals("M_SenseME_Attribute_1.0.1.model") == false) goto L42;
        r3 = 9;
        goto L42
    L24:
        if (r15.equals("M_SenseME_Body_Four_1.0.0.model") == false) goto L42;
        r3 = 6;
        goto L42
    L27:
        if (r15.equals("M_SenseME_Body_Contour_73_1.2.0.model") == false) goto L42;
        r3 = 8;
        goto L42
    L30:
        if (r15.equals("M_SenseME_Face_Picture_5.3.3.model") == false) goto L42;
        r3 = 1;
        goto L42
    L33:
        if (r15.equals("M_SenseME_Face_Extra_5.1.0.model") == false) goto L42;
        r3 = 4;
        goto L42
    L36:
        if (r15.equals("M_SenseME_Hand_5.4.0.model") == false) goto L42;
        r3 = 2;
        goto L42
    L39:
        if (r15.equals("M_SenseME_Face_Video_5.3.3.model") == false) goto L42;
        r3 = 0;
        goto L42
    }

    private void e() {
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b("ProcessImageThread", "\u200bcom.ycloud.facedetection.STMobileDetectionWrapper", "com.ycloud.facedetection.STMobileDetectionWrapper#createLooperThread");
        this.k = r0;
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.ycloud.facedetection.STMobileDetectionWrapper").start();
        this.l = new a(this, this.k.getLooper());
    }

    private void h(byte[] r11, STHumanAction r12, int r13, int r14, int r15) {
        if (r12 == null) goto L19;
        if (r11 != null) goto L5;
        return;
    L5:
        if (r11.length <= 0) goto L21;
        STMobile106[] r6 = r12.getMobileFaces();
        if (r6 != null) goto L9;
    L17:
        this.s = null;
        return;
    L9:
        if (r6.length == 0) goto L17;
        if (this.h == false) goto L17;
        STFaceAttribute[] r0 = new STFaceAttribute[r6.length];
        long r8 = System.currentTimeMillis();
        int r16 = this.n.detect(r11, r15, r14, r13, r6, r0);
        com.ycloud.toolbox.log.c.k("STMobileDetectionWrapper", "face attribute cost time: %d", new Object[]{Long.valueOf(System.currentTimeMillis() - r8)});
        if (r16 == 0) goto L15;
        return;
    L15:
        if (r0[0].attribute_count <= 0) goto L17;
        this.s = i(r0[0]);
        return;
    L21:
        return;
    }

    private String i(STFaceAttribute r8) {
        String r1 = null;
        String r2 = "";
        int r3 = 0;
        String r4 = "男";
    L4:
        if (r3 >= r8.arrayAttribute.length) goto L19;
        if (r8.arrayAttribute[r3].category.equals("attractive") == false) goto L9;
        r1 = r8.arrayAttribute[r3].label;
    L9:
        if (r8.arrayAttribute[r3].category.equals("gender") == false) goto L15;
        if (r8.arrayAttribute[r3].label.equals("male") == false) goto L13;
        r4 = "男";
        goto L15
    L13:
        r4 = "女";
    L15:
        if (r8.arrayAttribute[r3].category.equals("age") == false) goto L17;
        r2 = r8.arrayAttribute[r3].label;
    L17:
        r3 = r3 + 1;
        goto L4
    L19:
        return "颜值:" + r1 + "  性别:" + r4 + "  年龄:" + r2;
    }

    public static e m(Context r3) {
        if (A != null) goto L16;
        monitor-enter(e.class);
    L12:
        th = move-exception;
        throw th;
    L7:
        if (A != null) goto L10;
        if (r3 == null) goto L10;
        A = new e(r3, false);     // Catch: Throwable -> L12
    L10:
        monitor-exit(e.class);     // Catch: Throwable -> L12
    L16:
        return A;
    }

    public static e n(Context r3) {
        if (B != null) goto L16;
        monitor-enter(e.class);
    L12:
        th = move-exception;
        throw th;
    L7:
        if (B != null) goto L10;
        if (r3 == null) goto L10;
        B = new e(r3, true);     // Catch: Throwable -> L12
    L10:
        monitor-exit(e.class);     // Catch: Throwable -> L12
    L16:
        return B;
    }

    private void q(boolean r9) {
        monitor-enter(e.class);
    L39:
        th = move-exception;
        throw th;
    L5:
        if (this.p.get() == true) goto L37;
        x(true);     // Catch: Throwable -> L39
        com.ycloud.toolbox.log.c.l("STMobileDetectionWrapper", "[Preprocess][face] STMobileWrapper initSTMobile begin");     // Catch: Throwable -> L39
        if (STLicenseUtils.checkLicense(this.o) == true) goto L12;
        com.ycloud.toolbox.log.c.e("STMobileDetectionWrapper", "checkLicense failed.");     // Catch: Throwable -> L39
        monitor-exit(e.class);     // Catch: Throwable -> L39
        return;
    L12:
        if (this.m != null) goto L15;
        this.m = new STMobileHumanActionNative();     // Catch: Throwable -> L39
    L15:
        if (this.n != null) goto L18;
        this.n = new STMobileFaceAttributeNative();     // Catch: Throwable -> L39
    L18:
        if (r9 == true) goto L23;
        int r10 = 131152;
        String r3 = com.ycloud.common.d.d().i();     // Catch: Throwable -> L39
        if (r3 != null) goto L25;
        r3 = "M_SenseME_Face_Video_5.3.3.model";
    L27:
        boolean r4 = false;
    L28:
        com.ycloud.toolbox.log.c.l("STMobileDetectionWrapper", "create human action handle with path: " + r3);     // Catch: Throwable -> L39
        if (r4 == false) goto L31;
        int r11 = this.m.createInstance(r3, r10);     // Catch: Throwable -> L39
    L32:
        com.ycloud.toolbox.log.c.k("STMobileDetectionWrapper", "create human action handle result: %d", new Object[]{Integer.valueOf(r11)});     // Catch: Throwable -> L39
        if (r11 != 0) goto L35;
        this.d = true;     // Catch: Throwable -> L39
        this.m.setParam(8, 1.0f);     // Catch: Throwable -> L39
        this.m.setParam(9, 3.0f);     // Catch: Throwable -> L39
        this.m.setParam(3, this.i);     // Catch: Throwable -> L39
    L36:
        e();     // Catch: Throwable -> L39
        this.p.set(true);     // Catch: Throwable -> L39
        goto L37
    L35:
        com.ycloud.toolbox.log.c.e("STMobileDetectionWrapper", "createInstanceFromAssetFile failed ret :" + r11);     // Catch: Throwable -> L39
        goto L36
    L31:
        r11 = this.m.createInstanceFromAssetFile(r3, r10, this.o.getAssets());     // Catch: Throwable -> L39
    L25:
        r4 = true;
        goto L28
    L23:
        r10 = 262224;
        r3 = com.ycloud.common.d.d().g();     // Catch: Throwable -> L39
        if (r3 != null) goto L25;
        r3 = "M_SenseME_Face_Picture_5.3.3.model";
    L37:
        monitor-exit(e.class);     // Catch: Throwable -> L39
    }

    private STHumanAction s(STHumanAction r5, boolean r6, int r7, boolean r8, int r9, int r10) {
        if (r5 != null) goto L6;
        return null;
    L6:
        if (r6 == false) goto L11;
        if (r7 != 90) goto L11;
        STHumanAction r11 = STHumanAction.humanActionRotate(r10, r9, 1, r8, r5);
    L21:
        return STHumanAction.humanActionMirror(r9, r11);
    L11:
        if (r6 == false) goto L14;
        if (r7 != 270) goto L14;
        r11 = STHumanAction.humanActionRotate(r10, r9, 3, r8, r5);
    L14:
        if (r6 == true) goto L17;
        if (r7 != 270) goto L17;
        return STHumanAction.humanActionRotate(r10, r9, 3, r8, r5);
    L17:
        if (r6 == true) goto L23;
        if (r7 == 90) goto L20;
        return r5;
    L20:
        return STHumanAction.humanActionRotate(r10, r9, 1, r8, r5);
    L23:
        return r5;
    }

    private void u(int r7) {
        Object r0 = this.a;
        monitor-enter(r0);
        STMobileHumanActionNative r1 = this.m;     // Catch: Throwable -> L15
        if (r1 == null) goto L8;
        com.ycloud.toolbox.log.c.k("STMobileDetectionWrapper", "remove sub model :" + r7 + " result: %d", new Object[]{Integer.valueOf(r1.removeSubModelByConfig(r7))});     // Catch: Throwable -> L15
    L8:
        if (r7 != 4096) goto L11;
        this.c &= -134217729;     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L11:
        if (r7 != 512) goto L13;
        this.c &= -16777217;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    public void f(boolean r20, int r21, com.ycloud.toolbox.camera.core.g r22, byte[] r23, int r24, int r25, CameraDataUtils.CameraDataFormat r26) {
        Object r4 = this.a;
        monitor-enter(r4);
    L74:
        th = th;
    L76:
        monitor-exit(r4);     // Catch: Throwable -> L78
        throw th;
    L5:
        if (this.m != null) goto L9;
        com.ycloud.toolbox.log.c.e("STMobileDetectionWrapper", "processCameraData while mSTMobileHumanActionNative is null, just return");     // Catch: Throwable -> L74
        monitor-exit(r4);     // Catch: Throwable -> L74
        return;
    L9:
        int r1 = b.a[r26.ordinal()];     // Catch: Throwable -> L74
        int r2 = 2;
        if (r1 == 1) goto L17;
        if (r1 == 2) goto L16;
        if (r1 == 3) goto L15;
        monitor-exit(r4);     // Catch: Throwable -> L74
        return;
    L15:
        int r17 = 6;
    L18:
        if (r20 == true) goto L20;
        r4 = r4;
        int r5 = r25;
        int r3 = r24;
        int r6 = 3;
        STHumanAction r7 = this.m.humanActionDetect(r23, 6, this.c, r21, r24, r25);     // Catch: Throwable -> L78
        int r0 = r21;
        int r8 = 1;
        if (r0 == 0) goto L64;
        r7 = STHumanAction.humanActionRotate(r3, r5, r0, true, r7);     // Catch: Throwable -> L78
    L64:
        if (r7 == null) goto L71;
        if (r0 == r8) goto L69;
        if (r0 == r6) goto L69;
        c(r7, r3, r5);     // Catch: Throwable -> L78
    L70:
        this.t = r7;     // Catch: Throwable -> L78
    L72:
        monitor-exit(r4);     // Catch: Throwable -> L78
        return;
    L69:
        c(r7, r5, r3);     // Catch: Throwable -> L78
        goto L70
    L71:
        this.t = null;     // Catch: Throwable -> L78
        goto L72
    L20:
        if (r22.a != CameraDataUtils.CameraFacing.FacingFront) goto L22;
        boolean r9 = true;
    L23:
        int r10 = Accelerometer.b();     // Catch: Throwable -> L74
        if (r9 == true) goto L27;
        if (r10 != 0) goto L27;
    L31:
        int r11 = r22.m;     // Catch: Throwable -> L74
        if (r11 != 270) goto L36;
        if ((r2 & 1) != 1) goto L36;
    L39:
        r2 = r2 ^ 2;     // Catch: Throwable -> L74
    L40:
        STHumanAction r12 = this.m.humanActionDetect(r23, r17, this.c, r2, r25, r24);     // Catch: Throwable -> L74
        if (this.e == false) goto L45;
        monitor-exit(r4);     // Catch: Throwable -> L74
        return;
    L45:
        if (this.g == false) goto L47;
        long r13 = System.currentTimeMillis();     // Catch: Throwable -> L74
        this.m.getExpression(r12, r2, r9);     // Catch: Throwable -> L74
        int r14 = 0;
        com.ycloud.toolbox.log.c.k("STMobileDetectionWrapper", "face expression cost time: %d", new Object[]{Long.valueOf(System.currentTimeMillis() - r13)});     // Catch: Throwable -> L74
    L49:
        if (this.h == false) goto L56;
        int r15 = this.j + 1;     // Catch: Throwable -> L74
        this.j = r15;     // Catch: Throwable -> L74
        if (r15 < 20) goto L56;
        h(r23, r12, r24, r25, r17);     // Catch: Throwable -> L78
        this.j = r14;     // Catch: Throwable -> L78
    L56:
        STHumanAction r16 = s(r12, r9, r22.m, true, r24, r25);     // Catch: Throwable -> L78
        if (this.e == false) goto L60;
        monitor-exit(r4);     // Catch: Throwable -> L78
        return;
    L60:
        r0 = r21;
        r7 = r16;
        r5 = r25;
        r3 = r24;
        r6 = 3;
        r8 = 1;
        goto L64
    L47:
        r14 = 0;
    L36:
        if (r11 != 90) goto L40;
        if ((r2 & 1) != 0) goto L40;
    L27:
        if (r9 == true) goto L30;
        if (r10 != 2) goto L30;
        r2 = 0;
    L30:
        r2 = r10;
        goto L31
    L22:
        r9 = false;
        goto L23
    L16:
        r17 = 0;
        goto L18
    L17:
        r17 = 3;
    L78:
        th = th;
        goto L76
    }

    public void g(int r24, int r25, Canvas r26, Paint r27) {
        if (this.e == false) goto L5;
        return;
    L5:
        STHumanAction r12 = this.t;
        if (r12 != null) goto L9;
        return;
    L9:
        if (r12.faceCount <= 0) goto L75;
        STMobileFaceInfo[] r15 = r12.faces;
        int r7 = r15.length;
        int r6 = 0;
    L11:
        if (r6 >= r7) goto L75;
        STMobileFaceInfo r5 = r15[r6];
        STPoint[] r1 = r5.getFace().getPointsArray();
        PointF[] r3 = new PointF[r1.length];
        int r2 = 0;
    L14:
        if (r2 >= r1.length) goto L16;
        r3[r2] = new PointF(r1[r2].getX(), r1[r2].getY());
        r2 = r2 + 1;
        r1 = r1;
        goto L14
    L16:
        float[] r4 = r5.getFace().getVisibilityArray();
        Rect r14 = r5.getFace().getRect().convertToRect();
        if (this.e == true) goto L21;
        STUtils.drawFaceKeyPoints(r26, r27, r3, r4, r24, r25, Color.parseColor("#00ee00"));
        STUtils.drawFaceRect(r26, r14, r24, r25);
    L21:
        if (this.h == false) goto L33;
        if (this.s == null) goto L33;
        if (r5.face106.getID() != r12.faces[0].face106.getID()) goto L33;
        int r8 = r14.width() / 12;
        if (r8 >= 20) goto L29;
        r8 = 20;
    L31:
        r27.setTextSize(r8);
        r27.setColor(Color.parseColor("#cd2626"));
        r27.setTextAlign(Paint.Align.LEFT);
        r26.drawText(this.s, r14.left, r14.top - (r14.height() / 40), r27);
        goto L33
    L29:
        if (r8 <= 60) goto L31;
        r8 = 60;
    L33:
        if (r5.extraFacePointsCount <= 0) goto L42;
        STPoint[] r9 = r5.getExtraFacePoints();
        PointF[] r10 = new PointF[r9.length];
        int r11 = 0;
    L36:
        if (r11 >= r9.length) goto L39;
        r10[r11] = new PointF(r9[r11].getX(), r9[r11].getY());
        r11 = r11 + 1;
        goto L36
    L39:
        if (this.e == true) goto L42;
        STUtils.drawFaceKeyPoints(r26, r27, r10, null, r24, r25, Color.parseColor("#0a8dff"));
    L42:
        if (r5.eyeballCenterPointsCount != 2) goto L55;
        STPoint[] r13 = r5.getEyeballCenter();
        PointF[] r16 = {new PointF(r13[0].getX(), r13[0].getY())};
        PointF[] r17 = {new PointF(r13[1].getX(), r13[1].getY())};
        if (this.e == true) goto L55;
        if (r5.leftEyeballScore < 0.4f) goto L50;
        STUtils.drawFaceKeyPoints(r26, r27, r16, null, r24, r25, Color.parseColor("#ff00f6"));
    L50:
        if (r5.rightEyeballScore < 0.4f) goto L55;
        STUtils.drawFaceKeyPoints(r26, r27, r17, null, r24, r25, Color.parseColor("#ff00f6"));
    L55:
        if (r5.eyeballContourPointsCount != 38) goto L73;
        STPoint[] r18 = r5.getEyeballContour();
        PointF[] r19 = new PointF[r18.length / 2];
        PointF[] r20 = new PointF[r18.length / 2];
        int r21 = 0;
    L58:
        if (r21 >= (r18.length / 2)) goto L60;
        r19[r21] = new PointF(r18[r21].getX(), r18[r21].getY());
        r21 = r21 + 1;
        goto L58
    L60:
        int r22 = r18.length / 2;
    L62:
        if (r22 >= r5.eyeballContourPointsCount) goto L65;
        r20[r22 - (r18.length / 2)] = new PointF(r18[r22].getX(), r18[r22].getY());
        r22 = r22 + 1;
        goto L62
    L65:
        if (this.e == true) goto L73;
        if (r5.leftEyeballScore < 0.4f) goto L71;
        STUtils.drawFaceKeyPoints(r26, r27, r19, null, r24, r25, Color.parseColor("#ffe763"));
    L71:
        if (r5.rightEyeballScore < 0.4f) goto L73;
        STUtils.drawFaceKeyPoints(r26, r27, r20, null, r24, r25, Color.parseColor("#ffe763"));
    L73:
        r6 = r6 + 1;
        r15 = r15;
        r7 = r7;
    L75:
        if (r12.handCount <= 0) goto L89;
        STMobileHandInfo[] r23 = r12.hands;
        int r28 = r23.length;
        int r29 = 0;
    L77:
        if (r29 >= r28) goto L89;
        STMobileHandInfo r30 = r23[r29];
        Rect r31 = r30.handRect.convertToRect();
        if (this.e == true) goto L87;
        STUtils.drawHandRect(r26, r31, r24, r25);
        r27.setStyle(Paint.Style.STROKE);
        int r32 = 5;
        if (r26.getWidth() <= 1080) goto L83;
        r32 = (r26.getWidth() * 5) / 1080;
    L83:
        r27.setStrokeWidth(r32);
        r27.setColor(Color.parseColor("#0a8dff"));
        int r33 = 10;
        if (r26.getWidth() == 1080) goto L86;
        r33 = (r26.getWidth() * 10) / 1080;
    L86:
        Path r34 = new Path();
        int r110 = r33 * 4;
        r34.moveTo(r31.left - r33, (r31.top - r33) + r110);
        r34.lineTo(r31.left - r33, r31.top - r33);
        r34.lineTo((r31.left - r33) + r110, r31.top - r33);
        r26.drawPath(r34, r27);
        Path r35 = new Path();
        r35.moveTo(r31.right + r33, (r31.top - r33) + r110);
        r35.lineTo(r31.right + r33, r31.top - r33);
        r35.lineTo((r31.right + r33) - r110, r31.top - r33);
        r26.drawPath(r35, r27);
        Path r36 = new Path();
        r36.moveTo(r31.left - r33, (r31.bottom + r33) - r110);
        r36.lineTo(r31.left - r33, r31.bottom + r33);
        r36.lineTo((r31.left - r33) + r110, r31.bottom + r33);
        r26.drawPath(r36, r27);
        Path r37 = new Path();
        r37.moveTo(r31.right + r33, (r31.bottom + r33) - r110);
        r37.lineTo(r31.right + r33, r31.bottom + r33);
        r37.lineTo((r31.right + r33) - r110, r31.bottom + r33);
        r26.drawPath(r37, r27);
    L87:
        this.u = r30.handAction;
        r29 = r29 + 1;
    L89:
        if (r12.bodyCount <= 0) goto L100;
        STMobileBodyInfo[] r38 = r12.bodys;
        int r111 = r38.length;
        int r112 = 0;
    L91:
        if (r112 >= r111) goto L117;
        STMobileBodyInfo r39 = r38[r112];
        STPoint[] r40 = r39.getKeyPoints();
        PointF[] r41 = new PointF[r40.length];
        int r42 = 0;
    L94:
        if (r42 >= r40.length) goto L96;
        r41[r42] = new PointF(r40[r42].getX(), r40[r42].getY());
        r42 = r42 + 1;
        goto L94
    L96:
        float[] r43 = r39.getKeyPointsScore();
        if (this.e == true) goto L99;
        STUtils.drawPointsAndLines(r26, r27, r41, r43, r24, r25);
    L99:
        r112 = r112 + 1;
        goto L91
    L117:
        return;
    }

    public com.ycloud.facedetection.model.a j() {
        if (this.p.get() == true) goto L7;
        com.ycloud.facedetection.model.a r0 = this.q;
        if (r0 == null) goto L7;
        r0.d = 0;
        r0.b = null;
    L7:
        Object r1 = this.b;
        monitor-enter(r1);
        com.ycloud.facedetection.model.a r2 = this.q;     // Catch: Throwable -> L12
        this.q = null;     // Catch: Throwable -> L12
        monitor-exit(r1);     // Catch: Throwable -> L12
        return r2;
    L12:
        th = move-exception;
        throw th;
    }

    public boolean k() {
        if ((this.c & 134217728) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean l() {
        if ((this.c & this.z) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void o() {
        com.ycloud.toolbox.log.c.l("STMobileDetectionWrapper", "STMobileWrapper init begin, mDeviceName " + com.ycloud.toolbox.sys.d.a());
        q(this.v);
    }

    public void p() {
        com.ycloud.toolbox.log.c.l("STMobileDetectionWrapper", "initFaceDate");
        w();
    }

    public boolean r() {
        return this.p.get();
    }

    public void t(com.ycloud.facedetection.model.a r3) {
        Object r0 = this.b;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.q != null) goto L7;
        this.q = r3;     // Catch: Throwable -> L11
        r3 = null;
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L11
        if (r3 == null) goto L16;
        this.r.add(r3);
        return;
    }

    public void v() {
        Object r0 = this.a;
        monitor-enter(r0);
        STMobileHumanActionNative r1 = this.m;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.setParam(3, this.i);     // Catch: Throwable -> L9
        com.ycloud.toolbox.log.c.l("STMobileDetectionWrapper", "doSetFaceLimit num=" + this.i);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void w() {
        Object r0 = this.b;
        monitor-enter(r0);
        com.ycloud.facedetection.model.a r1 = this.q;     // Catch: Throwable -> L19
        if (r1 == null) goto L7;
        this.r.add(r1);     // Catch: Throwable -> L19
    L7:
        this.q = null;     // Catch: Throwable -> L19
        monitor-exit(r0);     // Catch: Throwable -> L19
        Object r2 = this.a;
        monitor-enter(r2);
        STMobileHumanActionNative r3 = this.m;     // Catch: Throwable -> L16
        if (r3 == null) goto L14;
        r3.reset();     // Catch: Throwable -> L16
    L14:
        monitor-exit(r2);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    L19:
        th = move-exception;
        throw th;
    }

    public void x(boolean r5) {
        if (r5 == false) goto L4;
        this.f = true;
        long r0 = this.c | 62;
    L5:
        this.c = r0;
        return;
    L4:
        this.f = false;
        r0 = this.c & (-63);
        goto L5
    }

    public void y(int r5) {
        Object r0 = this.a;
        monitor-enter(r0);
        STMobileHumanActionNative r1 = this.m;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.setParam(3, r5);     // Catch: Throwable -> L9
        com.ycloud.toolbox.log.c.l("STMobileDetectionWrapper", "setFaceLimit num=" + r5);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
