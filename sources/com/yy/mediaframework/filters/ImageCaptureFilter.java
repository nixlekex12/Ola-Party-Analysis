package com.yy.mediaframework.filters;

import android.annotation.TargetApi;
import com.yy.mediaframework.model.ImageBuffer;
import com.yy.mediaframework.model.ImageBufferPool;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.model.YYMediaSampleAlloc;
import com.yy.mediaframework.utils.TimeUtil;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public class ImageCaptureFilter extends AbstractYYMediaFilter {
    private int mCacheCnt;
    VideoLiveFilterContext mFilterContext;
    private ImageBufferPool<ImageBuffer> mImageBufferPool;
    private ConcurrentLinkedQueue<ImageAvailbleRunnable> mImageRunnableQueue;
    AtomicBoolean mInited;

    public static class ImageAvailbleRunnable implements Runnable {
        ImageCaptureFilter mHandler;
        ImageBuffer mImageBuffer;

        public ImageAvailbleRunnable(ImageBuffer r1, ImageCaptureFilter r2) {
            this.mImageBuffer = r1;
            this.mHandler = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.mHandler.handleImageAvaible(this.mImageBuffer);
            if (ImageCaptureFilter.access$000(this.mHandler) == null) goto L5;
            ImageCaptureFilter.access$000(this.mHandler).freeBuffer(this.mImageBuffer);
        L5:
            this.mImageBuffer = null;
            if (ImageCaptureFilter.access$100(this.mHandler) == null) goto L9;
            ImageCaptureFilter.access$100(this.mHandler).add(this);
            return;
        }
    }

    @TargetApi(21)
    public ImageCaptureFilter(VideoLiveFilterContext r3, int r4) {
        int r1 = 0;
        this.mInited = new AtomicBoolean(false);
        this.mImageRunnableQueue = null;
        this.mImageBufferPool = null;
        this.mFilterContext = r3;
        this.mCacheCnt = r4;
        this.mImageRunnableQueue = new ConcurrentLinkedQueue();
    L4:
        if (r1 >= this.mCacheCnt) goto L6;
        ImageAvailbleRunnable r5 = new ImageAvailbleRunnable(null, this);
        this.mImageRunnableQueue.add(r5);
        r1 = r1 + 1;
        goto L4
    L6:
        YMFLog.info(this, "[SCapture]", "ImageCaptureFilter construct");
    }

    static /* synthetic */ ImageBufferPool access$000(ImageCaptureFilter r0) {
        return r0.mImageBufferPool;
    }

    static /* synthetic */ ConcurrentLinkedQueue access$100(ImageCaptureFilter r0) {
        return r0.mImageRunnableQueue;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        YMFLog.info(this, "[SCapture]", "ImageCaptureFilter deInit begin");
        if (this.mFilterContext.getGlManager().checkSameThread() == false) goto L5;
        doDeInit();
    L6:
        YMFLog.info(this, "[SCapture]", "ImageCaptureFilter deInit done");
        return;
    L5:
        this.mFilterContext.getGlManager().post(new AnonymousClass2(this));
        goto L6
    }

    @TargetApi(16)
    protected void doDeInit() {
        if (this.mInited.getAndSet(false) == true) goto L5;
        return;
    L5:
        if (this.mImageBufferPool == null) goto L9;
        this.mImageBufferPool = null;
        return;
    }

    @TargetApi(15)
    protected void doInit() {
        this.mInited.set(true);
    }

    protected void handleImageAvaible(ImageBuffer r6) {
        if (this.mInited.get() == true) goto L6;
        YMFLog.error(this, "[SCapture]", "handleFrameAvailble, not same surfaceTexture or not initialized");
        return;
    L6:
        YYMediaSample r0 = YYMediaSampleAlloc.instance().alloc();
        r0.mWidth = r6.mWidth;
        r0.mHeight = r6.mHeight;
        long r1 = TimeUtil.getTickCountLong();
        r0.mAndoridPtsNanos = 1000000 * r1;
        r0.mYYPtsMillions = r1;
        r0.mResMode = this.mFilterContext.getCameraPreviewConfig().getResMode();
        r0.mImageFormat = r6.mImageFormat;
        ByteBuffer r2 = r6.mDataBuffer;
        r0.mDataByteBuffer = r2;
        r0.mBufferOffset = r2.position();
        r0.mBufferSize = r6.mDataBuffer.remaining();
        r0.mCameraFacing = 0;
        r0.mOrientation = this.mFilterContext.getCameraPreviewConfig().getOrientation();
        r0.mEncodeWidth = this.mFilterContext.getVideoEncoderConfig().getEncodeWidth();
        r0.mEncodeHeight = this.mFilterContext.getVideoEncoderConfig().getEncodeHeight();
        r0.mEncoderType = this.mFilterContext.getVideoEncoderConfig().mEncodeType;
        deliverToDownStream(r0);
        r0.decRef();
    }

    public void init() {
        YMFLog.info(this, "[SCapture]", "ImageCaptureFilter init begin");
        if (this.mFilterContext.getGlManager().checkSameThread() == false) goto L5;
        doInit();
    L6:
        YMFLog.info(this, "[SCapture]", "ImageCaptureFilter init done");
        return;
    L5:
        this.mFilterContext.getGlManager().post(new AnonymousClass1(this));
        goto L6
    }

    public void onImageAvailable(ByteBuffer r9, int r10, int r11, int r12) {
        if (this.mImageBufferPool != null) goto L5;
        this.mImageBufferPool = new ImageBufferPool(r10, r11, this.mCacheCnt, r12, ImageBuffer.class, r9.remaining());
    L5:
        ImageBuffer r13 = this.mImageBufferPool.newBuffer(r10, r11);
        if (r13 != null) goto L9;
        return;
    L9:
        if (r9.remaining() <= r13.imageSize()) goto L11;
        int r14 = r13.mDataBuffer.capacity();
    L12:
        int r15 = r9.position();
        r9.get(r13.mDataBuffer.array(), 0, r14);
        r9.position(r15);
        r13.mDataBuffer.position(0);
        if (this.mFilterContext.getGlManager().checkSameThread() == false) goto L15;
        handleImageAvaible(r13);
        return;
    L15:
        ImageAvailbleRunnable r16 = this.mImageRunnableQueue.poll();
        if (r16 != null) goto L19;
        YMFLog.error(this, "[SCapture]", "onImageAvailable poll runnable return null, so discard capture.");
        this.mImageBufferPool.freeBuffer(r13);
        return;
    L19:
        r16.mImageBuffer = r13;
        this.mFilterContext.getGlManager().post(r16);
        return;
    L11:
        r14 = r9.remaining();
        goto L12
    }
}
