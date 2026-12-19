package com.ycloud.svplayer.surface;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import com.ycloud.api.common.TransitionType;
import com.ycloud.api.process.a;
import com.ycloud.gpuimagefilter.filter.h;
import com.ycloud.gpuimagefilter.filter.i0;
import com.ycloud.gpuimagefilter.filter.k;
import com.ycloud.svplayer.FrameInfo;
import com.ycloud.svplayer.MediaPlayer;
import com.ycloud.toolbox.gles.b;
import com.ycloud.toolbox.gles.d;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;
import com.yy.base.taskexecutor.hook.f;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(18)
public class PlayerGLManager implements IPlayerGLManager {
    private static final String TAG = "PlayerGLManager";
    private boolean isSurface1Used;
    private boolean isSurface2Used;
    private Bitmap mBackgoundBitmap;
    private int mBackgroundColor;
    private boolean mClockWise;
    private boolean mEnableRotate;
    private MediaPlayer.EventHandler mEventHandler;
    private a mFaceMeshAvatarListener;
    private k mFilterSession;
    private Object mInitReady;
    private InputSurface mInputSurface1;
    private InputSurface mInputSurface2;
    private FrameInfo mLastFrameInfo;
    private YYMediaSample mLastSample;
    private int mLastSurfaceIndex;
    private String mOFModelPath;
    private int mOutputHeight;
    private Surface mOutputSurface;
    private int mOutputWidth;
    private i0 mPlayerFilterGroup;
    private PlayerGLThread mPlayerGLThread;
    private Object mReleaseSyncLock;
    private YYMediaSample mSample;
    private boolean mStartRender;
    private YYMediaSample mUpStreamSample;
    private com.ycloud.mediaprocess.k mVideoFilter;
    private int mVideoViewHeight;
    private int mVideoViewWidth;
    private b mWindowSurface;

    /* JADX INFO: renamed from: com.ycloud.svplayer.surface.PlayerGLManager$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$ycloud$api$common$TransitionType = null;

        static {
            $SwitchMap$com$ycloud$api$common$TransitionType = new int[TransitionType.values().length];
        }
    }

    private static class PlayerGLThread extends HandlerThread implements Handler.Callback {
        private LinkedHashMap<Integer, RectF> mClipRects;
        private int mClipTimeStamp;
        private Handler mHandler;
        private boolean mIsReleased;
        private final WeakReference<PlayerGLManager> mPlayerGLManager;

        PlayerGLThread(String r2, PlayerGLManager r3) {
            super(f.f(r2, "\u200bcom.ycloud.svplayer.surface.PlayerGLManager$PlayerGLThread"));
            this.mPlayerGLManager = new WeakReference(r3);
        }

        private void drawImageInternal(long r4, int r6, boolean r7, boolean r8) {
            PlayerGLManager r0 = this.mPlayerGLManager.get();
            if (r0 != null) goto L5;
            return;
        L5:
            PlayerGLManager.access$400(r0).mBodyFrameDataArr = null;
            PlayerGLManager.access$400(r0).mTimestampMs = r4;
            if (r6 != 1) goto L10;
            YYMediaSample r9 = PlayerGLManager.access$400(r0);
            r9.mTextureId = PlayerGLManager.access$200(r0).getTextureId();
            YYMediaSample r10 = PlayerGLManager.access$400(r0);
            r10.mTextureTarget = PlayerGLManager.access$200(r0).getTextureTarget();
            YYMediaSample r11 = PlayerGLManager.access$400(r0);
            r11.mVideoRotateAngle = PlayerGLManager.access$200(r0).getRotateAngle();
            PlayerGLManager.access$200(r0).getTransformMatrix(PlayerGLManager.access$400(r0).mTransform);
            if (r7 == false) goto L13;
            YYMediaSample r12 = PlayerGLManager.access$400(r0);
            r12.mTextureId1 = PlayerGLManager.access$500(r0).getTextureId();
            PlayerGLManager.access$500(r0).getTransformMatrix(PlayerGLManager.access$400(r0).mTransform1);
        L14:
            YYMediaSample r13 = PlayerGLManager.access$400(r0);
            r13.mWidth = PlayerGLManager.access$600(r0);
            YYMediaSample r14 = PlayerGLManager.access$400(r0);
            r14.mHeight = PlayerGLManager.access$700(r0);
            PlayerGLManager.access$800(r0).assigne(PlayerGLManager.access$400(r0));
            if (this.mClipRects == null) goto L19;
            RectF r5 = getClipRect((int) r4);
            if (r5 == null) goto L19;
            YYMediaSample r15 = PlayerGLManager.access$400(r0);
            r15.mClipInputBottom = r5.bottom;
            YYMediaSample r16 = PlayerGLManager.access$400(r0);
            r16.mClipInputTop = r5.top;
            YYMediaSample r17 = PlayerGLManager.access$400(r0);
            r17.mClipInputLeft = r5.left;
            YYMediaSample r18 = PlayerGLManager.access$400(r0);
            r18.mClipInputRight = r5.right;
        L19:
            boolean r19 = PlayerGLManager.access$900(r0).mSyncDecoded;
            PlayerGLManager.access$400(r0).mSyncDecoded = r8;
            PlayerGLManager.access$300(r0).processMediaSample(PlayerGLManager.access$400(r0), this);
            PlayerGLManager.access$400(r0).mSyncDecoded = r19;
            return;
        L13:
            PlayerGLManager.access$400(r0).mTextureId1 = -1;
            goto L14
        L10:
            YYMediaSample r20 = PlayerGLManager.access$400(r0);
            r20.mTextureId = PlayerGLManager.access$500(r0).getTextureId();
            YYMediaSample r21 = PlayerGLManager.access$400(r0);
            r21.mTextureTarget = PlayerGLManager.access$500(r0).getTextureTarget();
            YYMediaSample r22 = PlayerGLManager.access$400(r0);
            r22.mVideoRotateAngle = PlayerGLManager.access$500(r0).getRotateAngle();
            PlayerGLManager.access$500(r0).getTransformMatrix(PlayerGLManager.access$400(r0).mTransform);
            if (r7 == false) goto L13;
            YYMediaSample r23 = PlayerGLManager.access$400(r0);
            r23.mTextureId1 = PlayerGLManager.access$200(r0).getTextureId();
            PlayerGLManager.access$200(r0).getTransformMatrix(PlayerGLManager.access$400(r0).mTransform1);
            goto L14
        }

        private void initInternal() {
            PlayerGLManager r0 = this.mPlayerGLManager.get();
            if (r0 != null) goto L5;
            return;
        L5:
            PlayerGLManager.access$1200(r0);
            PlayerGLManager.access$1300(r0);
            PlayerGLManager.access$1400(r0);
            Object r1 = PlayerGLManager.access$1500(r0);
            monitor-enter(r1);
            PlayerGLManager.access$1500(r0).notify();     // Catch: Throwable -> L10
            monitor-exit(r1);     // Catch: Throwable -> L10
            return;
        L10:
            th = move-exception;
            throw th;
        }

        private void releaseInternal() {
            c.l(PlayerGLManager.access$000(), "releaseInternal begin");
            PlayerGLManager r0 = this.mPlayerGLManager.get();
            if (r0 != null) goto L6;
            return;
        L6:
            if (PlayerGLManager.access$300(r0) == null) goto L8;
            PlayerGLManager.access$300(r0).destroy();
            h.r().H(PlayerGLManager.access$300(r0), PlayerGLManager.access$1900(r0).i());
            PlayerGLManager.access$302(r0, null);
            c.l(PlayerGLManager.access$000(), "releaseInternal mPlayerFilterGroup destroy");
        L8:
            PlayerGLManager.access$1902(r0, null);
            if (PlayerGLManager.access$200(r0) == null) goto L12;
            PlayerGLManager.access$200(r0).release();
            PlayerGLManager.access$202(r0, null);
            c.l(PlayerGLManager.access$000(), "releaseInternal mInputSurface1 release");
        L12:
            if (PlayerGLManager.access$500(r0) == null) goto L14;
            PlayerGLManager.access$500(r0).release();
            PlayerGLManager.access$502(r0, null);
            c.l(PlayerGLManager.access$000(), "releaseInternal mInputSurface2 release");
        L14:
            PlayerGLManager.access$1802(r0, null);
            PlayerGLManager.access$1100(r0).c(false);
            PlayerGLManager.access$1102(r0, null);
            c.l(PlayerGLManager.access$000(), "releaseInternal mEglHelper destroySurface and finish");
            PlayerGLManager.access$1002(r0, null);
            if (PlayerGLManager.access$2000(r0) == null) goto L27;
            Object r1 = PlayerGLManager.access$2000(r0);
            monitor-enter(r1);
        L23:
            th = move-exception;
            throw th;
        L19:
            if (PlayerGLManager.access$2000(r0) == null) goto L21;
            c.l(PlayerGLManager.access$000(), "PlayerGLManager releaseInternal notify. ");     // Catch: Throwable -> L23
            PlayerGLManager.access$2000(r0).notify();     // Catch: Throwable -> L23
            PlayerGLManager.access$2002(r0, null);     // Catch: Throwable -> L23
        L21:
            monitor-exit(r1);     // Catch: Throwable -> L23
        L27:
            if (this.mClipRects == null) goto L29;
            this.mClipRects = null;
        L29:
            c.l(PlayerGLManager.access$000(), "releaseInternal end");
            PlayerGLManager.access$1700(r0).removeCallbacksAndMessages(null);
            PlayerGLManager.access$1702(r0, null);
            Handler r2 = this.mHandler;
            if (r2 == null) goto L32;
            r2.removeCallbacksAndMessages(null);
        L32:
            this.mHandler = null;
            PlayerGLManager.access$402(r0, null);
            PlayerGLManager.access$802(r0, null);
            PlayerGLManager.access$902(r0, null);
            PlayerGLManager.access$2102(r0, null);
        }

        private void renderFrameInternal(long r12, long r14, boolean r16, boolean r17, int r18, boolean r19) {
            PlayerGLManager r0 = this.mPlayerGLManager.get();
            if (r0 != null) goto L6;
            return;
        L6:
            if (PlayerGLManager.access$1000(r0) != null) goto L24;
            return;
        L24:
            if (r18 != 1) goto L12;
            InputSurface r1 = PlayerGLManager.access$200(r0);     // Catch: Exception -> L21
        L11:
            r1.updateTexImage();     // Catch: Exception -> L21
            if (r16 == false) goto L26;
            drawImageInternal(r12 / 1000, r18, r17, r19);
            PlayerGLManager.access$1100(r0).setPresentationTime(r14 * 1000);
            PlayerGLManager.access$1100(r0).swapBuffers();
            if (PlayerGLManager.access$1600(r0) == true) goto L27;
            PlayerGLManager.access$1602(r0, true);
            if (PlayerGLManager.access$1700(r0) == null) goto L28;
            PlayerGLManager.access$1700(r0).sendMessageDelayed(PlayerGLManager.access$1700(r0).obtainMessage(6), 10);
            return;
        L28:
            return;
        L27:
            return;
        L26:
            return;
        L12:
            r1 = PlayerGLManager.access$500(r0);     // Catch: Exception -> L21
        L21:
            e = move-exception;
            c.e(PlayerGLManager.access$000(), "renderFrameInternal when updateTextureImage:" + e.getMessage());
        }

        private void renderLastFrameInternal() {
            PlayerGLManager r0 = this.mPlayerGLManager.get();
            if (r0 != null) goto L6;
            return;
        L6:
            if (PlayerGLManager.access$1000(r0) != null) goto L8;
            return;
        L8:
            if (PlayerGLManager.access$800(r0).mTextureId == (-1)) goto L13;
            PlayerGLManager.access$900(r0).assigne(PlayerGLManager.access$800(r0));
            boolean r1 = PlayerGLManager.access$900(r0).mSyncDecoded;
            PlayerGLManager.access$900(r0).mSyncDecoded = true;
            PlayerGLManager.access$300(r0).processMediaSample(PlayerGLManager.access$900(r0), this);
            PlayerGLManager.access$900(r0).mSyncDecoded = r1;
            PlayerGLManager.access$1100(r0).swapBuffers();
            return;
        }

        private void repeatRenderFrameInternal() {
            renderLastFrame();
            this.mHandler.removeMessages(6);
            this.mHandler.sendEmptyMessageDelayed(6, 34);
        }

        private void setVideoFilterInternal(com.ycloud.mediaprocess.k r4) {
            PlayerGLManager r0 = this.mPlayerGLManager.get();
            if (r0 != null) goto L5;
            return;
        L5:
            PlayerGLManager.access$1802(r0, r4);
            List<com.ycloud.api.common.h> r5 = PlayerGLManager.access$1800(r0).d();
            if (r5 != null) goto L8;
            return;
        L8:
            if (r5.size() <= 0) goto L12;
            int r6 = AnonymousClass1.$SwitchMap$com$ycloud$api$common$TransitionType[r5.get(0).d.ordinal()];
            PlayerGLManager.access$1900(r0).a(11, "-1");
            return;
        }

        private void stopRepeatRenderFrameInternal() {
            this.mHandler.removeMessages(6);
        }

        RectF getClipRect(int r5) {
            LinkedHashMap<Integer, RectF> r0 = this.mClipRects;
            RectF r1 = null;
            if (r0 != null) goto L5;
            return null;
        L5:
            Iterator<Map.Entry<Integer, RectF>> r2 = r0.entrySet().iterator();
        L7:
            if (r2.hasNext() == false) goto L11;
            Map.Entry<Integer, RectF> r3 = r2.next();
            if (r5 < r3.getKey().intValue()) goto L11;
            r3.getKey().intValue();
            r1 = r3.getValue();
        L11:
            return r1;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r11) {
            PlayerGLManager r0 = this.mPlayerGLManager.get();
            if (r0 != null) goto L6;
            return false;
        L6:
            switch(r11.what) {
                case 1: goto L31;
                case 2: goto L30;
                case 3: goto L29;
                case 4: goto L28;
                case 5: goto L43;
                case 6: goto L27;
                case 7: goto L26;
                case 8: goto L25;
                case 9: goto L24;
                case 10: goto L8;
                case 11: goto L14;
                default: goto L43;
            };
        L8:
            Object r2 = r11.obj;
            if (r2 == null) goto L14;
            if ((r2 instanceof InputSurface) == false) goto L14;
            PlayerGLManager.access$200(r0).reset((InputSurface) r11.obj);
            r11.obj = null;
            goto L14
        L24:
            renderLastFrameInternal();
            return true;
        L25:
            PlayerGLManager.access$100(r0, (Surface) r11.obj);
            return true;
        L26:
            stopRepeatRenderFrameInternal();
            return true;
        L27:
            repeatRenderFrameInternal();
            return true;
        L28:
            setVideoFilterInternal((com.ycloud.mediaprocess.k) r11.obj);
            return true;
        L29:
            releaseInternal();
            interrupt();
            quit();
            return true;
        L30:
            Bundle r12 = r11.getData();
            renderFrameInternal(r12.getLong("unityPtsUs"), r12.getLong("presentationTimeUs"), r12.getBoolean("need_draw_image"), r12.getBoolean("draw_with_two_surface"), r12.getInt("surfaceIndex"), r12.getBoolean("need_sync_decode"));
            return true;
        L31:
            initInternal();
            c.l(PlayerGLManager.access$000(), "initInternal handleMessage GL_INIT:" + Thread.currentThread().getName());
            return true;
        L43:
            return true;
        L14:
            if (r11.getData() == null) goto L34;
            Bundle r3 = r11.getData();
            this.mClipTimeStamp = r11.arg1;
            if (this.mClipRects != null) goto L18;
        L19:
            this.mClipRects = new LinkedHashMap();
        L20:
            RectF r13 = new RectF(r3.getFloat("clip_left"), r3.getFloat("clip_top"), r3.getFloat("clip_right"), r3.getFloat("clip_bottom"));
            this.mClipRects.put(Integer.valueOf(this.mClipTimeStamp), r13);
            if (PlayerGLManager.access$300(r0) == null) goto L23;
            PlayerGLManager.access$300(r0).c0(r3.getInt("clip_output_width", 0), r3.getInt("clip_output_height", 0));
        L23:
            c.l(PlayerGLManager.access$000(), "PlayerGLManager updateClipRect rect bottom " + r13.bottom + " top " + r13.top + " left " + r13.left + " right " + r13.right + " mClipTimeStamp  " + this.mClipTimeStamp);
            return true;
        L18:
            if (r3.getBoolean("clear_clip_rects") == false) goto L20;
        L34:
            return true;
        }

        public void init() {
            Message r0 = Message.obtain();
            r0.what = 1;
            this.mHandler.sendMessage(r0);
        }

        public void processImages(String r3, int r4) {
            Message r0 = Message.obtain();
            r0.what = 5;
            r0.obj = r3;
            r0.arg1 = r4;
            this.mHandler.sendMessage(r0);
        }

        public void release() {
            this.mIsReleased = true;
            this.mHandler.removeMessages(2);
            this.mHandler.removeMessages(6);
            this.mHandler.sendEmptyMessage(3);
        }

        public void renderFrame(long r5, long r7, boolean r9, boolean r10, int r11, boolean r12) {
            if (this.mIsReleased == false) goto L6;
            c.l(PlayerGLManager.access$000(), "playerglmanager renderFrame is released!");
            return;
        L6:
            Message r0 = Message.obtain();
            r0.what = 2;
            Bundle r2 = new Bundle();
            r2.putLong("unityPtsUs", r5);
            r2.putLong("presentationTimeUs", r7);
            r2.putInt("surfaceIndex", r11);
            r2.putBoolean("need_draw_image", r9);
            r2.putBoolean("draw_with_two_surface", r10);
            r2.putBoolean("need_sync_decode", r12);
            r0.setData(r2);
            this.mHandler.removeMessages(2);
            this.mHandler.removeMessages(6);
            this.mHandler.sendMessage(r0);
        }

        public void renderLastFrame() {
            if (this.mIsReleased == false) goto L5;
            return;
        L5:
            this.mHandler.sendEmptyMessage(9);
        }

        public void repeatRenderFrame() {
            if (this.mIsReleased == false) goto L6;
            c.l(PlayerGLManager.access$000(), "playerglmanager repeatRenderFrame is released!");
            return;
        L6:
            this.mHandler.removeMessages(7);
            this.mHandler.sendEmptyMessage(6);
        }

        public void setVideoFilter(com.ycloud.mediaprocess.k r3) {
            Message r0 = Message.obtain();
            r0.what = 4;
            r0.obj = r3;
            this.mHandler.sendMessage(r0);
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            monitor-enter(this);
            super.start();     // Catch: Throwable -> L6
            this.mHandler = new Handler(getLooper(), this);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        public void stopRepeatRenderFrame() {
            this.mHandler.sendEmptyMessage(7);
        }

        public void updateClipRect(RectF r4, long r5, boolean r7, Point r8) {
            if (r4 != null) goto L4;
            return;
        L4:
            Message r0 = Message.obtain();
            r0.what = 11;
            r0.arg1 = (int) (r5 / 1000);
            Bundle r6 = new Bundle();
            r6.putFloat("clip_left", r4.left);
            r6.putFloat("clip_right", r4.right);
            r6.putFloat("clip_bottom", r4.bottom);
            r6.putFloat("clip_top", r4.top);
            r6.putBoolean("clear_clip_rects", r7);
            if (r8 == null) goto L7;
            r6.putInt("clip_output_height", r8.y);
            r6.putInt("clip_output_width", r8.x);
        L7:
            r0.setData(r6);
            this.mHandler.sendMessage(r0);
        }

        public void updateInputSurface(InputSurface r3) {
            Message r0 = Message.obtain();
            r0.what = 10;
            r0.obj = r3;
            this.mHandler.sendMessage(r0);
        }

        public void updateSurface(Surface r3) {
            this.mHandler.removeMessages(2);
            this.mHandler.removeMessages(6);
            this.mHandler.removeMessages(8);
            Message r0 = Message.obtain();
            r0.what = 8;
            r0.obj = r3;
            this.mHandler.sendMessage(r0);
        }
    }

    public static class SurfaceWrapper {
        public InputSurface mInputSurface;
        public float mRotateAngle;
        public Surface mSurface;
        public int mSurfaceIndex;
        public SurfaceTexture mSurfaceTexture;
        public int mTextureID;

        public SurfaceWrapper(InputSurface r1, Surface r2, SurfaceTexture r3, int r4, int r5) {
            this.mInputSurface = r1;
            this.mSurface = r2;
            this.mSurfaceTexture = r3;
            this.mSurfaceIndex = r4;
            this.mTextureID = r5;
        }

        public void awaitNewImage() {
            this.mInputSurface.awaitNewImage();
        }

        public void setRotateAngle(float r2) {
            this.mInputSurface.setRotateAngle(r2);
        }
    }

    static {
    }

    public PlayerGLManager(Context r15, Surface r16, int r17, int r18, int r19, int r20, int r21, boolean r22, boolean r23, int r24, Bitmap r25) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, "", null);
    }

    public PlayerGLManager(Context r3, Surface r4, int r5, int r6, int r7, int r8, int r9, boolean r10, boolean r11, int r12, Bitmap r13, String r14, a r15) {
        this.mReleaseSyncLock = new Object();
        this.mInitReady = new Object();
        this.mEnableRotate = false;
        this.mClockWise = false;
        this.mBackgroundColor = -1;
        this.mBackgoundBitmap = null;
        this.mOFModelPath = null;
        this.mFaceMeshAvatarListener = null;
        if (r4 == null) goto L22;
        com.ycloud.toolbox.gles.reader.a.a(r3);
        this.mOutputSurface = r4;
        if (r5 <= 0) goto L21;
        if (r6 <= 0) goto L21;
        this.mOFModelPath = r14;
        this.mFaceMeshAvatarListener = r15;
        this.mEnableRotate = r10;
        this.mClockWise = r11;
        this.mBackgroundColor = r12;
        this.mBackgoundBitmap = r13;
        this.mOutputWidth = r5;
        this.mOutputHeight = r6;
        this.mVideoViewWidth = r8;
        this.mVideoViewHeight = r9;
        this.mInputSurface1 = new InputSurface();
        this.mInputSurface2 = new InputSurface();
        PlayerGLThread r16 = new PlayerGLThread("PlayerGLThread", this);
        this.mPlayerGLThread = r16;
        f.h(r16, "\u200bcom.ycloud.svplayer.surface.PlayerGLManager").start();
        this.mFilterSession = h.r().j(r7);
        this.mPlayerFilterGroup = new i0(r3, this.mFilterSession.i(), this.mPlayerGLThread.getLooper());
        this.mStartRender = false;
        Object r17 = this.mInitReady;
        monitor-enter(r17);
        this.mPlayerGLThread.init();     // Catch: Throwable -> L17
        this.mInitReady.wait();     // Catch: InterruptedException -> L12 Throwable -> L17
    L14:
        monitor-exit(r17);     // Catch: Throwable -> L17
        c.l(TAG, "PlayerGLManager ready");
        return;
    L12:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    L21:
        throw new IllegalArgumentException();
    L22:
        c.e(TAG, "PlayerGLManager construct failed, videoViewSurface is null");
        throw null;
    }

    static /* synthetic */ String access$000() {
        return TAG;
    }

    static /* synthetic */ void access$100(PlayerGLManager r0, Surface r1) {
        r0.renderUpdateSurface(r1);
    }

    static /* synthetic */ Surface access$1000(PlayerGLManager r0) {
        return r0.mOutputSurface;
    }

    static /* synthetic */ Surface access$1002(PlayerGLManager r0, Surface r1) {
        r0.mOutputSurface = r1;
        return r1;
    }

    static /* synthetic */ b access$1100(PlayerGLManager r0) {
        return r0.mWindowSurface;
    }

    static /* synthetic */ b access$1102(PlayerGLManager r0, b r1) {
        r0.mWindowSurface = r1;
        return r1;
    }

    static /* synthetic */ void access$1200(PlayerGLManager r0) {
        r0.eglSetup();
    }

    static /* synthetic */ void access$1300(PlayerGLManager r0) {
        r0.makeCurrent();
    }

    static /* synthetic */ void access$1400(PlayerGLManager r0) {
        r0.setup();
    }

    static /* synthetic */ Object access$1500(PlayerGLManager r0) {
        return r0.mInitReady;
    }

    static /* synthetic */ boolean access$1600(PlayerGLManager r0) {
        return r0.mStartRender;
    }

    static /* synthetic */ boolean access$1602(PlayerGLManager r0, boolean r1) {
        r0.mStartRender = r1;
        return r1;
    }

    static /* synthetic */ MediaPlayer.EventHandler access$1700(PlayerGLManager r0) {
        return r0.mEventHandler;
    }

    static /* synthetic */ MediaPlayer.EventHandler access$1702(PlayerGLManager r0, MediaPlayer.EventHandler r1) {
        r0.mEventHandler = r1;
        return r1;
    }

    static /* synthetic */ com.ycloud.mediaprocess.k access$1800(PlayerGLManager r0) {
        return r0.mVideoFilter;
    }

    static /* synthetic */ com.ycloud.mediaprocess.k access$1802(PlayerGLManager r0, com.ycloud.mediaprocess.k r1) {
        r0.mVideoFilter = r1;
        return r1;
    }

    static /* synthetic */ k access$1900(PlayerGLManager r0) {
        return r0.mFilterSession;
    }

    static /* synthetic */ k access$1902(PlayerGLManager r0, k r1) {
        r0.mFilterSession = r1;
        return r1;
    }

    static /* synthetic */ InputSurface access$200(PlayerGLManager r0) {
        return r0.mInputSurface1;
    }

    static /* synthetic */ Object access$2000(PlayerGLManager r0) {
        return r0.mReleaseSyncLock;
    }

    static /* synthetic */ Object access$2002(PlayerGLManager r0, Object r1) {
        r0.mReleaseSyncLock = r1;
        return r1;
    }

    static /* synthetic */ InputSurface access$202(PlayerGLManager r0, InputSurface r1) {
        r0.mInputSurface1 = r1;
        return r1;
    }

    static /* synthetic */ FrameInfo access$2102(PlayerGLManager r0, FrameInfo r1) {
        r0.mLastFrameInfo = r1;
        return r1;
    }

    static /* synthetic */ i0 access$300(PlayerGLManager r0) {
        return r0.mPlayerFilterGroup;
    }

    static /* synthetic */ i0 access$302(PlayerGLManager r0, i0 r1) {
        r0.mPlayerFilterGroup = r1;
        return r1;
    }

    static /* synthetic */ YYMediaSample access$400(PlayerGLManager r0) {
        return r0.mSample;
    }

    static /* synthetic */ YYMediaSample access$402(PlayerGLManager r0, YYMediaSample r1) {
        r0.mSample = r1;
        return r1;
    }

    static /* synthetic */ InputSurface access$500(PlayerGLManager r0) {
        return r0.mInputSurface2;
    }

    static /* synthetic */ InputSurface access$502(PlayerGLManager r0, InputSurface r1) {
        r0.mInputSurface2 = r1;
        return r1;
    }

    static /* synthetic */ int access$600(PlayerGLManager r0) {
        return r0.mOutputWidth;
    }

    static /* synthetic */ int access$700(PlayerGLManager r0) {
        return r0.mOutputHeight;
    }

    static /* synthetic */ YYMediaSample access$800(PlayerGLManager r0) {
        return r0.mLastSample;
    }

    static /* synthetic */ YYMediaSample access$802(PlayerGLManager r0, YYMediaSample r1) {
        r0.mLastSample = r1;
        return r1;
    }

    static /* synthetic */ YYMediaSample access$900(PlayerGLManager r0) {
        return r0.mUpStreamSample;
    }

    static /* synthetic */ YYMediaSample access$902(PlayerGLManager r0, YYMediaSample r1) {
        r0.mUpStreamSample = r1;
        return r1;
    }

    private void eglSetup() {
        d r0 = new d(this.mOutputSurface);
        this.mWindowSurface = r0;
        r0.makeCurrent();
    }

    private void makeCurrent() {
        b r0 = this.mWindowSurface;
        if (r0 == null) goto L6;
        r0.makeCurrent();
        return;
    }

    private void renderUpdateSurface(Surface r2) {
        this.mOutputSurface = r2;
        if (r2 != null) goto L5;
        this.mWindowSurface.b(false);
        this.mWindowSurface.a();
        String r3 = TAG;
        String r0 = "renderUpdateSurface with surface null";
    L6:
        c.l(r3, r0);
        return;
    L5:
        this.mWindowSurface.d(r2);
        r3 = TAG;
        r0 = "renderUpdateSurface with new surface";
        goto L6
    }

    private void setup() {
        this.mInputSurface1.setup();
        this.mInputSurface2.setup();
        this.mPlayerFilterGroup.U(this.mOutputWidth, this.mOutputHeight, true, this.mVideoViewWidth, this.mVideoViewHeight, this.mEnableRotate, this.mClockWise, this.mBackgroundColor, this.mBackgoundBitmap, this.mOFModelPath, this.mFaceMeshAvatarListener);
        this.mPlayerFilterGroup.Q();
        YYMediaSample r0 = new YYMediaSample();
        this.mSample = r0;
        r0.mWidth = this.mOutputWidth;
        r0.mHeight = this.mOutputHeight;
        this.mLastSample = new YYMediaSample();
        this.mUpStreamSample = new YYMediaSample();
    }

    public void addFilterJson(String r3) {
        if (r3 == null) goto L5;
        this.mFilterSession.c(r3, true);
        return;
    }

    public void asyncUpdateSurface(Surface r2) {
        PlayerGLThread r0 = this.mPlayerGLThread;
        if (r0 == null) goto L6;
        r0.updateSurface(r2);
        return;
    }

    public float getCurrentRotateAngle() {
        i0 r0 = this.mPlayerFilterGroup;
        if (r0 != null) goto L5;
        return 0.0f;
    L5:
        return r0.S();
    }

    public RectF getCurrentVideoRect() {
        i0 r0 = this.mPlayerFilterGroup;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.T();
    }

    @Override // com.ycloud.svplayer.surface.IPlayerGLManager
    public synchronized SurfaceWrapper getInputSurface() {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.isSurface1Used == true) goto L9;
        this.isSurface1Used = true;     // Catch: Throwable -> L16
        InputSurface r3 = this.mInputSurface1;     // Catch: Throwable -> L16
        SurfaceWrapper r0 = new SurfaceWrapper(r3, r3.getSurface(), this.mInputSurface1.getSurfaceTexture(), 1, this.mInputSurface1.getTextureId());     // Catch: Throwable -> L16
        monitor-exit(this);
        return r0;
    L9:
        if (this.isSurface2Used == true) goto L14;
        this.isSurface2Used = true;     // Catch: Throwable -> L16
        InputSurface r4 = this.mInputSurface2;     // Catch: Throwable -> L16
        SurfaceWrapper r1 = new SurfaceWrapper(r4, r4.getSurface(), this.mInputSurface2.getSurfaceTexture(), 2, this.mInputSurface2.getTextureId());     // Catch: Throwable -> L16
        monitor-exit(this);
        return r1;
    L14:
        monitor-exit(this);
        return null;
    }

    public InputSurface inputSurface1() {
        return this.mInputSurface1;
    }

    @Override // com.ycloud.svplayer.surface.IPlayerGLManager
    public void processImages(String r2, int r3) {
        this.mPlayerGLThread.processImages(r2, r3);
    }

    public void release() {
        if (this.mPlayerGLThread == null) goto L16;
        Object r0 = this.mReleaseSyncLock;
        monitor-enter(r0);
        PlayerGLThread r1 = this.mPlayerGLThread;     // Catch: Throwable -> L10 InterruptedException -> L17
        if (r1 == null) goto L12;
        r1.release();     // Catch: Throwable -> L10 InterruptedException -> L17
        this.mPlayerGLThread = null;     // Catch: Throwable -> L10 InterruptedException -> L17
        c.l(TAG, "PlayerGLManager release wait");     // Catch: Throwable -> L10 InterruptedException -> L17
        this.mReleaseSyncLock.wait();     // Catch: Throwable -> L10 InterruptedException -> L17
    L10:
        th = move-exception;
        throw th;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    }

    @Override // com.ycloud.svplayer.surface.IPlayerGLManager
    public void renderFrame(FrameInfo r10, int r11, boolean r12) {
        PlayerGLThread r0 = this.mPlayerGLThread;
        if (r0 == null) goto L8;
        if (r10 == null) goto L9;
        r0.renderFrame(r10.unityPtsUs, r10.presentationTimeUs, r10.needDrawImage, r10.drawWithTwoSurface, r11, r12);
        this.mLastFrameInfo = r10;
        this.mLastSurfaceIndex = r11;
        return;
    L9:
        return;
    }

    public void renderLastFrame() {
        FrameInfo r0 = this.mLastFrameInfo;
        if (r0 == null) goto L6;
        r0.needDrawImage = true;
        renderFrame(r0, this.mLastSurfaceIndex, true);
        return;
    }

    public void repeatRenderFrame() {
        this.mPlayerGLThread.repeatRenderFrame();
    }

    @Override // com.ycloud.svplayer.surface.IPlayerGLManager
    public void returnSurface(int r3) {
        if (r3 != 1) goto L6;
        this.isSurface1Used = false;
        return;
    L6:
        if (r3 != 2) goto L10;
        this.isSurface2Used = false;
        return;
    }

    public void setBackgroundMusicRhythmInfo(String r2, int r3) {
        i0 r0 = this.mPlayerFilterGroup;
        if (r0 == null) goto L6;
        r0.P(r2, r3);
        return;
    }

    public void setEventHandler(MediaPlayer.EventHandler r1) {
        this.mEventHandler = r1;
    }

    public void setLastVideoRotate(int r2) {
        this.mPlayerFilterGroup.V(r2);
    }

    public void setLayoutMode(int r2) {
        this.mPlayerFilterGroup.W(r2);
    }

    public void setMediaInfoRequireListener(com.ycloud.api.videorecord.d r2) {
        i0 r0 = this.mPlayerFilterGroup;
        if (r0 == null) goto L6;
        r0.N(r2);
        return;
    }

    @Override // com.ycloud.svplayer.surface.IPlayerGLManager
    public void setVideoFilter(com.ycloud.mediaprocess.k r2) {
        this.mPlayerGLThread.setVideoFilter(r2);
    }

    public void setVideoRotate(int r2) {
        this.mPlayerFilterGroup.X(r2);
    }

    public void setViewPortSize(int r2, int r3) {
        this.mPlayerFilterGroup.Y(r2, r3);
    }

    public void startRotate() {
        i0 r0 = this.mPlayerFilterGroup;
        if (r0 == null) goto L6;
        r0.Z();
        return;
    }

    public void stopRepeatRenderFrame() {
        this.mPlayerGLThread.stopRepeatRenderFrame();
    }

    public void takeScreenShot(com.ycloud.api.common.b r2, float r3) {
        i0 r0 = this.mPlayerFilterGroup;
        if (r0 == null) goto L6;
        r0.a0(r2, r3);
        return;
    }

    public void updateClipRect(RectF r7, long r8, boolean r10, Point r11) {
        PlayerGLThread r0 = this.mPlayerGLThread;
        if (r0 == null) goto L6;
        r0.updateClipRect(r7, r8, r10, r11);
        return;
    }

    public void updateInputSurface(InputSurface r2) {
        PlayerGLThread r0 = this.mPlayerGLThread;
        if (r0 == null) goto L6;
        r0.updateInputSurface(r2);
        return;
    }
}
