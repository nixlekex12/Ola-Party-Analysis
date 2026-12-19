package com.yy.mediaframework;

import android.graphics.Bitmap;
import android.view.SurfaceView;
import com.yy.mediaframework.utils.YMFLog;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public class UploadStreamStateParams {
    public static AtomicBoolean mBFrameEncode;
    public static int mCameraPosition;
    public static Constant.CaptureFpsMode mCaptureFpsMode;
    public static Constant.CaptureMode mCaptureMode;
    public static long mDeltaPtsDts;
    public static boolean mDisableBeauty;
    public static AtomicBoolean mDisableHardEncoder;
    public static Constant.EncoderInputMode mEncoderInputMode;
    public static boolean mEncoderMirror;
    public static boolean mNetWorkStrategy;
    public static int mOffsetX;
    public static int mOffsetY;
    public static boolean mPreviewMirror;
    public static Constant.PreviewMode mPreviewMode;
    public static SurfaceView mPreviewView;
    public static Constant.ScaleMode mScaleMode;
    public static Bitmap mWaterMarkBitmap;
    public static boolean mWaterMarkEffect;
    public static boolean mYuvTextureMode;

    static {
        mScaleMode = Constant.ScaleMode.AspectFit;
        mPreviewMirror = true;
        mCaptureFpsMode = Constant.CaptureFpsMode.AlignEncoder;
        mCaptureMode = Constant.CaptureMode.TextureMode;
        mPreviewMode = Constant.PreviewMode.TextureMode;
        mEncoderInputMode = Constant.EncoderInputMode.SURFACE;
        mDisableHardEncoder = new AtomicBoolean(false);
        mBFrameEncode = new AtomicBoolean(false);
    }

    public UploadStreamStateParams() {
    }

    public static void reset() {
        mPreviewView = null;
        mScaleMode = Constant.ScaleMode.AspectFit;
        Bitmap r1 = mWaterMarkBitmap;     // Catch: Exception -> L10
        if (r1 != null) goto L6;
    L8:
        mWaterMarkBitmap = null;     // Catch: Exception -> L10
    L12:
        mOffsetX = 0;
        mOffsetY = 0;
        mWaterMarkEffect = false;
        mPreviewMirror = true;
        mEncoderMirror = false;
        mCameraPosition = 0;
        mDeltaPtsDts = 0;
        mNetWorkStrategy = false;
        mCaptureMode = Constant.CaptureMode.TextureMode;
        mPreviewMode = Constant.PreviewMode.TextureMode;
        mDisableBeauty = false;
        mEncoderInputMode = Constant.EncoderInputMode.SURFACE;
        mCaptureFpsMode = Constant.CaptureFpsMode.AlignEncoder;
        mYuvTextureMode = false;
        return;
    L6:
        if (r1.isRecycled() == true) goto L8;
        mWaterMarkBitmap.recycle();     // Catch: Exception -> L10
    L10:
        e = move-exception;
        YMFLog.info(null, "[Procedur]", "UploadStreamStateParams mWaterMarkBitmap recycle exception:" + e.toString());
        goto L12
    }
}
