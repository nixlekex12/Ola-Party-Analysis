package com.ycloud.mediafilters;

import android.graphics.Bitmap;
import android.os.Message;
import com.ycloud.toolbox.gles.render.h;
import com.ycloud.toolbox.gles.utils.d;
import com.ycloud.toolbox.gles.utils.e;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.thread.b;
import com.ycloud.ymrmodel.YYMediaSample;
import com.yy.base.taskexecutor.hook.a;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class YuvClipFilter extends AbstractYYMediaFilter implements b.InterfaceC0720b {
    private b mClipThread;
    private String mFileNamePrefix;
    private AtomicReference<YYMediaFilterListener> mFilterListener;
    private e mFrameBuffer;
    private boolean mInited;
    protected AtomicReference<com.ycloud.mediaprocess.e> mPictureListener;
    private int mQuality;
    private ExecutorService mSingleThreadExecutor;
    private ByteBuffer mSnapByteBuffer;
    private int mSnapIndex;
    private String mSnapShotPath;
    private MediaFilterContext mVideoFilterContext;
    private h mYuvToRgbRenderer;

    public YuvClipFilter(MediaFilterContext r3) {
        this.mQuality = 50;
        this.mFilterListener = new AtomicReference(null);
        this.mPictureListener = new AtomicReference(null);
        this.mVideoFilterContext = r3;
        b r4 = new b("ymrsdk_YUVClipFilter");
        this.mClipThread = r4;
        r4.m(this);
        this.mClipThread.o();
        this.mSnapIndex = 0;
        this.mSingleThreadExecutor = a.h("\u200bcom.ycloud.mediafilters.YuvClipFilter", "com.ycloud.mediafilters.YuvClipFilter#<init>");
    }

    static /* synthetic */ void access$000(YuvClipFilter r0, YYMediaSample r1) {
        r0.clip(r1);
    }

    static /* synthetic */ AtomicReference access$100(YuvClipFilter r0) {
        return r0.mFilterListener;
    }

    static /* synthetic */ int access$200(YuvClipFilter r0) {
        return r0.mSnapIndex;
    }

    static /* synthetic */ int access$208(YuvClipFilter r2) {
        int r0 = r2.mSnapIndex;
        r2.mSnapIndex = r0 + 1;
        return r0;
    }

    static /* synthetic */ String access$300(YuvClipFilter r0) {
        return r0.mSnapShotPath;
    }

    static /* synthetic */ String access$400(YuvClipFilter r0) {
        return r0.mFileNamePrefix;
    }

    static /* synthetic */ int access$500(YuvClipFilter r0) {
        return r0.mQuality;
    }

    private void clip(YYMediaSample r8) {
        if (this.mInited == true) goto L7;
        c.l("YuvClipFilter", "not init yet! return.");
        return;
    L7:
        if (r8.mEndOfStream == false) goto L9;
    L27:
        saveToFile(null, -1);
    L28:
        r8.decRef();
        return;
    L9:
        if (r8.mDataByteBuffer == null) goto L27;
        if (this.mOutputHeight <= 0) goto L27;
        if (this.mOutputWidth <= 0) goto L27;
        this.mFrameBuffer.a();
        h r1 = this.mYuvToRgbRenderer;
        int r4 = r8.mWidth;
        int r5 = r8.mHeight;
        r1.w(r4, r5, r4, r5, r8.mDataByteBuffer);
        ByteBuffer r0 = this.mSnapByteBuffer;
        if (r0 == null) goto L26;
        Bitmap r2 = com.ycloud.toolbox.gles.utils.a.c(this.mOutputWidth, this.mOutputHeight, r0);
        int r3 = r8.mDisplayRotation;
        if (r3 != 90) goto L19;
    L22:
        r2 = com.ycloud.toolbox.image.a.b(com.ycloud.toolbox.image.a.a(r2, r3), this.mOutputWidth, this.mOutputHeight);
    L23:
        saveToFile(r2, r8.mYYPtsMillions);
        YYMediaFilterListener r6 = this.mFilterListener.get();
        if (r6 == null) goto L26;
        r6.onFilterProcessMediaSample(this, r8.mSampleType, r8.mYYPtsMillions);
        goto L26
    L19:
        if (r3 == 180) goto L22;
        if (r3 != 270) goto L23;
    L26:
        this.mFrameBuffer.l();
        goto L28
    }

    private void handleFrame(final YYMediaSample r3) {
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass1(this, r3));
    }

    private void saveToFile(final Bitmap r3, final long r4) {
        ExecutorService r0 = this.mSingleThreadExecutor;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.execute(new AnonymousClass2(this, r3, r4));
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        c.j(this, " ClipFilter deInit");
        e r0 = this.mFrameBuffer;
        if (r0 == null) goto L5;
        r0.d();
        this.mFrameBuffer = null;
    L5:
        h r1 = this.mYuvToRgbRenderer;
        if (r1 == null) goto L8;
        r1.a();
        this.mYuvToRgbRenderer = null;
    L8:
        this.mSnapByteBuffer = null;
        b r2 = this.mClipThread;
        if (r2 == null) goto L11;
        r2.p();
        this.mClipThread = null;
    L11:
        ExecutorService r3 = this.mSingleThreadExecutor;
        if (r3 == null) goto L18;
        r3.shutdown();
        this.mSingleThreadExecutor.awaitTermination(200, TimeUnit.MILLISECONDS);     // Catch: InterruptedException -> L16
    L16:
        e = move-exception;
        c.e("YuvClipFilter", "InterruptedException :" + e.getMessage());
    L18:
        this.mInited = false;
        c.l("YuvClipFilter", " ClipFilter deInit finished.");
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void handleMessage(Message r3) {
        if (r3.what != 1) goto L7;
        handleFrame((YYMediaSample) r3.obj);
        return;
    }

    public void init(int r5, int r6, String r7, String r8, int r9) {
        c.l("YuvClipFilter", " init width " + r5 + " height " + r6 + " snapShotPath " + r7 + " filePrefix " + r8 + " quality " + r9);
        this.mOutputWidth = r5;
        this.mOutputHeight = r6;
        e r0 = new e(this.mOutputWidth, this.mOutputHeight);
        this.mFrameBuffer = r0;
        r0.l();
        h r1 = new h();
        this.mYuvToRgbRenderer = r1;
        r1.x(0, com.ycloud.toolbox.yuv.a.a);
        d.a("YuvClipFilter init ");
        ByteBuffer r10 = ByteBuffer.allocate((r5 * r6) * 4);
        this.mSnapByteBuffer = r10;
        r10.order(ByteOrder.nativeOrder());
        this.mSnapShotPath = r7;
        if (r7 == null) goto L11;
        File r11 = new File(this.mSnapShotPath);
        if (r11.exists() == false) goto L9;
        if (r11.isDirectory() == true) goto L11;
    L9:
        if (r11.mkdirs() == true) goto L11;
        c.e("YuvClipFilter", "mkdirs " + this.mSnapShotPath + " failed !");
    L11:
        this.mFileNamePrefix = r8;
        this.mQuality = r9;
        this.mInited = true;
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onPause() {
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onResume() {
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onStart() {
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onStop() {
        c.l("YuvClipFilter", " ClipFilter Thread stop.");
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r4, Object r5) {
        if (this.mInited == true) goto L5;
    L9:
        c.l("YuvClipFilter", "not init yet! return.");
        return false;
    L5:
        if (this.mClipThread == null) goto L9;
        r4.addRef();
        b r6 = this.mClipThread;
        return r6.k(Message.obtain(r6.d(), 1, 0, 0, r4));
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void setFilterListener(YYMediaFilterListener r2) {
        this.mFilterListener = new AtomicReference(r2);
    }

    public void setPictureListListener(com.ycloud.mediaprocess.e r2) {
        this.mPictureListener = new AtomicReference(r2);
    }
}
