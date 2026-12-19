package com.yy.mediaframework.model;

import android.graphics.RectF;
import android.media.MediaFormat;
import com.yy.mediaframework.CameraInterface;
import com.yy.mediaframework.Constant;
import com.yy.mediaframework.PictureInPictureDisplayInfo;
import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.extra.YYSeiData;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes9.dex */
public class YYMediaSample {
    public boolean isDualCamera;
    public boolean isUsePbo;
    public long mAndoridPtsNanos;
    public int mBlenderTextureId;
    public int mBufferOffset;
    public int mBufferSize;
    public boolean mCameraCapture;
    public int mCameraFacing;
    public AtomicBoolean mCameraNV21DataUsed;
    public int mCameraRotate;
    public int mClipHeight;
    public int mClipWidth;
    public int mClipX;
    public int mClipY;
    public boolean mCliped;
    public int mCodecId;
    public int mColorFormat;
    public ByteBuffer mDataByteBuffer;
    public byte[] mDataBytes;
    public boolean mDataMirror;
    public long mDtsMillions;
    public int mEncodeHeight;
    public int mEncodeWidth;
    public Constant.EncoderInputMode mEncoderInputMode;
    public VideoEncoderType mEncoderType;
    public HashMap<String, String> mExtInfo;
    public int mExternalFrameScaleMode;
    public long mFrameDeltaDts;
    public int mFrameFlag;
    public int mFrameType;
    public int mHeight;
    public YMFImageBuffer mI420;
    public int mImageFormat;
    public boolean mIsMirrorEnable;
    public boolean mIsPreviewMirrorEnable;
    public boolean mIsYUVBuffer;
    public float[] mMainTransformer;
    public int mMasterTextureId;
    public MediaFormat mMediaFormat;
    public YMFImageBuffer mNV12;
    public YMFImageBuffer mNV21;
    public int mOrginalCameraFacing;
    public int mOrientation;
    public PictureInPictureDisplayInfo mPictureInPictureDisplayInfo;
    public YMFImageBuffer mRGBA;
    public byte[] mRGBABytes;
    public AtomicInteger mRefCnt;
    public CameraInterface.CameraResolutionMode mResMode;
    public RectF mScreenCropArea;
    public int mSlaveTextureId;
    public float[] mSlaveTransformer;
    public int mStreamId;
    public boolean mSwapWidthHeight;
    public long mTextureCreatedThreadId;
    public boolean mTextureFlipVertical;
    public int mTextureTarget;
    public boolean mTextureValid;
    public boolean mUseExternalVideoFrame;
    public boolean mUseGPUBeauty;
    public boolean mUsedExternPts;
    public boolean mVideoStabilization;
    public int mWidth;
    public YMFImageBuffer mYV12;
    public long mYYPtsMillions;
    public YYSeiData mYYSeiData;

    public YYMediaSample() {
        this.mMainTransformer = new float[16];
        this.mSlaveTransformer = new float[16];
        this.mFrameType = 255;
        this.mTextureValid = true;
        this.mMasterTextureId = -1;
        this.mSlaveTextureId = -1;
        this.mBlenderTextureId = -1;
        this.mTextureCreatedThreadId = -1;
        this.mExternalFrameScaleMode = 1;
        this.mEncoderType = VideoEncoderType.HARD_ENCODER_H264;
        this.mEncoderInputMode = Constant.EncoderInputMode.SURFACE;
        this.mRefCnt = new AtomicInteger(0);
    }

    static YYMediaSample allocSample() {
        return YYMediaSampleAlloc.instance().alloc();
    }

    public int addRef() {
        return 0;
    }

    public void assigne(YYMediaSample r5) {
        this.mWidth = r5.mWidth;
        this.mHeight = r5.mHeight;
        this.mClipWidth = r5.mClipWidth;
        this.mClipHeight = r5.mClipHeight;
        this.mAndoridPtsNanos = r5.mAndoridPtsNanos;
        this.mYYPtsMillions = r5.mYYPtsMillions;
        this.mDtsMillions = r5.mDtsMillions;
        this.mResMode = r5.mResMode;
        this.mImageFormat = r5.mImageFormat;
        this.mCameraFacing = r5.mCameraFacing;
        this.mOrientation = r5.mOrientation;
        this.mVideoStabilization = r5.mVideoStabilization;
        float[] r0 = r5.mMainTransformer;
        float[] r1 = this.mMainTransformer;
        System.arraycopy(r0, 0, r1, 0, r1.length);
        this.mMediaFormat = r5.mMediaFormat;
        this.mColorFormat = r5.mColorFormat;
        this.mFrameFlag = r5.mFrameFlag;
        this.mFrameType = r5.mFrameType;
        this.mDataByteBuffer = r5.mDataByteBuffer;
        this.mBufferOffset = r5.mBufferOffset;
        this.mBufferSize = r5.mBufferSize;
        this.mDataBytes = r5.mDataBytes;
        this.mMasterTextureId = r5.mMasterTextureId;
        this.mSlaveTextureId = r5.mSlaveTextureId;
        this.mTextureTarget = r5.mTextureTarget;
        this.mTextureCreatedThreadId = r5.mTextureCreatedThreadId;
        this.mExtInfo = r5.mExtInfo;
        this.mScreenCropArea = r5.mScreenCropArea;
        this.mTextureFlipVertical = r5.mTextureFlipVertical;
        this.mEncodeWidth = r5.mEncodeWidth;
        this.mEncodeHeight = r5.mEncodeHeight;
        this.mEncoderType = r5.mEncoderType;
        this.mCameraCapture = r5.mCameraCapture;
        this.mBlenderTextureId = r5.mBlenderTextureId;
        this.mIsMirrorEnable = r5.mIsMirrorEnable;
        this.mIsPreviewMirrorEnable = r5.mIsPreviewMirrorEnable;
        this.mCliped = r5.mCliped;
        this.mIsYUVBuffer = r5.mIsYUVBuffer;
        this.mUsedExternPts = r5.mUsedExternPts;
    }

    public int decRef() {
        return 0;
    }

    public void reset() {
        this.mWidth = 0;
        this.mHeight = 0;
        this.mClipWidth = 0;
        this.mClipHeight = 0;
        this.mAndoridPtsNanos = 0;
        this.mYYPtsMillions = 0;
        this.mDtsMillions = 0;
        this.mMediaFormat = null;
        this.mColorFormat = 0;
        this.mFrameFlag = 0;
        this.mFrameType = 255;
        this.mDataByteBuffer = null;
        this.mBufferOffset = 0;
        this.mBufferSize = 0;
        this.mDataBytes = null;
        this.mI420 = null;
        this.mNV12 = null;
        this.mNV21 = null;
        this.mIsYUVBuffer = false;
        this.mSwapWidthHeight = false;
        this.mCliped = false;
        this.mCameraRotate = 0;
        this.mMasterTextureId = -1;
        this.mSlaveTextureId = -1;
        this.mTextureTarget = -1;
        this.mTextureCreatedThreadId = -1;
        this.mTextureFlipVertical = false;
        this.mCameraCapture = false;
        this.mUsedExternPts = false;
        this.mEncodeWidth = 0;
        this.mEncodeHeight = 0;
        this.mEncoderType = VideoEncoderType.HARD_ENCODER_H264;
        this.mBlenderTextureId = -1;
        this.isUsePbo = false;
        this.mFrameDeltaDts = 0;
        float[] r1 = Constant.mtxIdentity;
        float[] r2 = this.mMainTransformer;
        System.arraycopy(r1, 0, r2, 0, r2.length);
        this.mRefCnt.set(0);
    }

    public String toString() {
        return " mWidth:" + this.mWidth + " mHeight:" + this.mHeight + " mEncodeWidth:" + this.mEncodeWidth + " mEncodeHeight:" + this.mEncodeHeight + " mFrameType:" + this.mFrameType + " mMasterTextureId:" + this.mMasterTextureId + " mEncoderType:" + this.mEncoderType + " mCameraFacing:" + this.mCameraFacing + " mOrientation:" + this.mOrientation + " mClipWidth:" + this.mClipWidth + " mClipHeight:" + this.mClipHeight;
    }
}
