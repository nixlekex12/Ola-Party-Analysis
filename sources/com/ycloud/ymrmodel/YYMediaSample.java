package com.ycloud.ymrmodel;

import android.media.MediaFormat;
import com.orangefilter.OrangeFilter;
import com.ycloud.api.common.SampleType;
import com.ycloud.api.videorecord.CameraDataUtils;
import com.ycloud.mediacodec.VideoConstant;
import com.ycloud.mediacodec.VideoEncoderType;
import com.ycloud.toolbox.log.c;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class YYMediaSample extends YYMediaSampleBase {
    public static final float[] CUBE = null;
    public static final float[] TEXTURE_BUFFER = null;
    public YYMediaSampleAlloc mAllocator;
    public long mAndoridPtsNanos;
    public List<Integer> mApplyFilterIDs;
    public OrangeFilter.OF_AudioFrameData mAudioFrameData;
    public int mAvatarId;
    public boolean mBAllocFromPool;
    public OrangeFilter.OF_BodyFrameData[] mBodyFrameDataArr;
    public int mBufferFlag;
    public int mBufferOffset;
    public int mBufferSize;
    public boolean mCameraCapture;
    public boolean mCameraFacingFront;
    public int mClipHeight;
    public float mClipInputBottom;
    public float mClipInputLeft;
    public float mClipInputRight;
    public float mClipInputTop;
    public int mClipWidth;
    public int mCodecId;
    public int mColorFormat;
    public ByteBuffer mDataByteBuffer;
    public byte[] mDataBytes;
    public boolean mDebugLog;
    public boolean mDeliverToEncoder;
    public boolean mDeliverToPreview;
    public boolean mDeliverToSnapshot;
    public int mDisplayRotation;
    public long mDtsMillions;
    public HashMap<Integer, Integer> mEffectFiltersTimestamp;
    public int mEncodeHeight;
    public int mEncodeWidth;
    public VideoEncoderType mEncoderType;
    public boolean mEndOfStream;
    public HashMap<String, String> mExtInfo;
    public int mExtraTextureHeight;
    public int mExtraTextureId;
    public float[] mExtraTextureTransform;
    public int mExtraTextureWidth;
    public OrangeFilter.OF_FaceFrameData[] mFaceFrameDataArr;
    public boolean mFlipX;
    public int mFrameBufferId;
    public int mFrameFlag;
    public int mFrameType;
    public FloatBuffer mGLCubeBuffer;
    public FloatBuffer mGLTextureBuffer;
    public OrangeFilter.OF_GestureFrameData[] mGestureFrameDataArr;
    public boolean mHasPrepareFrameData;
    public int mHeight;
    public int mImageFormat;
    public MediaFormat mMediaFormat;
    public int mPlanHeight;
    public int mPlanWidth;
    public boolean mPreMultiplyAlpha;
    public int mRecordAudioVolume;
    AtomicInteger mRefCnt;
    public CameraDataUtils.CameraResolutionMode mResMode;
    public byte[] mRgbaBytes;
    public int mSampleId;
    public OrangeFilter.OF_SegmentFrameData mSegmentFrameData;
    public boolean mShouldUpsideDown;
    public String mStackTraceInfo;
    public boolean mSyncDecoded;
    public long mTextureCreatedThreadId;
    public boolean mTextureFlipVertical;
    public int mTextureId;
    public int mTextureId1;
    public int mTextureTarget;
    public boolean mTextureValid;
    public long mThunderboltMillions;
    public long mTimestampMs;
    public float[] mTransform;
    public float[] mTransform1;
    public int mVideoChangedType;
    public float mVideoRotateAngle;
    public boolean mVideoStabilization;
    public int mWidth;
    public long mYYPtsMillions;

    static {
        CUBE = new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        TEXTURE_BUFFER = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    }

    public YYMediaSample() {
        this.mSampleId = -1;
        this.mFlipX = true;
        this.mDeliverToPreview = true;
        this.mDeliverToSnapshot = true;
        this.mVideoChangedType = -1;
        this.mTransform = new float[16];
        this.mShouldUpsideDown = true;
        float[] r3 = CUBE;
        this.mGLCubeBuffer = (FloatBuffer) ByteBuffer.allocateDirect(r3.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(r3).position(0);
        float[] r4 = TEXTURE_BUFFER;
        this.mGLTextureBuffer = (FloatBuffer) ByteBuffer.allocateDirect(r4.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(r4).position(0);
        this.mCameraCapture = false;
        this.mMediaFormat = null;
        this.mFrameFlag = 0;
        this.mFrameType = 255;
        this.mTextureValid = true;
        this.mDataByteBuffer = null;
        this.mBufferOffset = 0;
        this.mBufferSize = 0;
        this.mBufferFlag = 0;
        this.mDataBytes = null;
        this.mTextureId = -1;
        this.mDebugLog = false;
        this.mExtraTextureId = -1;
        this.mExtraTextureTransform = new float[16];
        this.mExtraTextureWidth = 0;
        this.mExtraTextureHeight = 0;
        this.mFrameBufferId = -1;
        this.mTextureCreatedThreadId = -1;
        this.mTextureFlipVertical = false;
        this.mEncodeWidth = 0;
        this.mEncodeHeight = 0;
        this.mCodecId = 0;
        this.mEncoderType = VideoEncoderType.HARD_ENCODER_H264;
        this.mExtInfo = null;
        this.mEffectFiltersTimestamp = null;
        this.mStackTraceInfo = null;
        this.mBAllocFromPool = false;
        this.mTimestampMs = 0;
        this.mTextureId1 = -1;
        this.mTransform1 = new float[16];
        this.mApplyFilterIDs = new ArrayList();
        this.mRgbaBytes = null;
        this.mHasPrepareFrameData = false;
        this.mAllocator = null;
        this.mRecordAudioVolume = 0;
        this.mAudioFrameData = new OrangeFilter.OF_AudioFrameData();
        this.mSegmentFrameData = new OrangeFilter.OF_SegmentFrameData();
        this.mAvatarId = -1;
        this.mRefCnt = new AtomicInteger(0);
        OrangeFilter.OF_SegmentFrameData r0 = this.mSegmentFrameData;
        r0.bodyTexture = new OrangeFilter.OF_Texture();
        OrangeFilter.OF_SegmentFrameData r1 = this.mSegmentFrameData;
        r1.hairTexture = new OrangeFilter.OF_Texture();
    }

    static YYMediaSample allocSample() {
        return YYMediaSampleAlloc.globalAllocator().alloc();
    }

    private void resetOFTexture(OrangeFilter.OF_Texture r2) {
        r2.width = 0;
        r2.height = 0;
        r2.target = -1;
        r2.textureID = -1;
        r2.format = -1;
    }

    @Override // com.ycloud.ymrmodel.YYMediaSampleBase
    public int addRef() {
        return this.mRefCnt.addAndGet(1);
    }

    public void assigne(YYMediaSample r5) {
        this.mSampleId = r5.mSampleId;
        this.mSampleType = r5.mSampleType;
        this.mWidth = r5.mWidth;
        this.mHeight = r5.mHeight;
        this.mClipWidth = r5.mClipWidth;
        this.mClipHeight = r5.mClipHeight;
        this.mAndoridPtsNanos = r5.mAndoridPtsNanos;
        this.mTimestampMs = r5.mTimestampMs;
        this.mYYPtsMillions = r5.mYYPtsMillions;
        this.mDtsMillions = r5.mDtsMillions;
        this.mResMode = r5.mResMode;
        this.mPlanWidth = r5.mPlanWidth;
        this.mPlanHeight = r5.mPlanHeight;
        this.mImageFormat = r5.mImageFormat;
        this.mCameraFacingFront = r5.mCameraFacingFront;
        this.mDisplayRotation = r5.mDisplayRotation;
        this.mVideoStabilization = r5.mVideoStabilization;
        this.mSyncDecoded = r5.mSyncDecoded;
        float[] r0 = r5.mTransform;
        float[] r1 = this.mTransform;
        System.arraycopy(r0, 0, r1, 0, r1.length);
        float[] r2 = r5.mExtraTextureTransform;
        float[] r3 = this.mExtraTextureTransform;
        System.arraycopy(r2, 0, r3, 0, r3.length);
        this.mVideoRotateAngle = r5.mVideoRotateAngle;
        this.mShouldUpsideDown = r5.mShouldUpsideDown;
        this.mGLCubeBuffer.clear().position(0);
        this.mGLCubeBuffer.put(r5.mGLCubeBuffer);
        this.mGLTextureBuffer.clear().position(0);
        this.mGLTextureBuffer.put(r5.mGLTextureBuffer);
        this.mMediaFormat = r5.mMediaFormat;
        this.mColorFormat = r5.mColorFormat;
        this.mFrameFlag = r5.mFrameFlag;
        this.mFrameType = r5.mFrameType;
        this.mDataByteBuffer = r5.mDataByteBuffer;
        this.mBufferOffset = r5.mBufferOffset;
        this.mBufferSize = r5.mBufferSize;
        this.mBufferFlag = r5.mBufferFlag;
        this.mDataBytes = r5.mDataBytes;
        this.mEndOfStream = r5.mEndOfStream;
        this.mDeliverToEncoder = r5.mDeliverToEncoder;
        this.mDeliverToPreview = r5.mDeliverToPreview;
        this.mDeliverToSnapshot = r5.mDeliverToSnapshot;
        this.mTextureId = r5.mTextureId;
        this.mDebugLog = r5.mDebugLog;
        this.mFrameBufferId = r5.mFrameBufferId;
        this.mTextureTarget = r5.mTextureTarget;
        this.mTextureCreatedThreadId = r5.mTextureCreatedThreadId;
        this.mExtInfo = r5.mExtInfo;
        this.mEffectFiltersTimestamp = r5.mEffectFiltersTimestamp;
        this.mExtraTextureId = r5.mExtraTextureId;
        this.mTextureFlipVertical = r5.mTextureFlipVertical;
        this.mEncodeWidth = r5.mEncodeWidth;
        this.mEncodeHeight = r5.mEncodeHeight;
        this.mEncoderType = r5.mEncoderType;
        this.mCameraCapture = r5.mCameraCapture;
        this.mApplyFilterIDs = r5.mApplyFilterIDs;
        this.mAudioFrameData = r5.mAudioFrameData;
        this.mFaceFrameDataArr = r5.mFaceFrameDataArr;
        this.mBodyFrameDataArr = r5.mBodyFrameDataArr;
        this.mGestureFrameDataArr = r5.mGestureFrameDataArr;
        this.mSegmentFrameData = r5.mSegmentFrameData;
        this.mPreMultiplyAlpha = r5.mPreMultiplyAlpha;
        this.mAvatarId = r5.mAvatarId;
        this.mClipInputRight = r5.mClipInputRight;
        this.mClipInputLeft = r5.mClipInputLeft;
        this.mClipInputTop = r5.mClipInputTop;
        this.mClipInputBottom = r5.mClipInputBottom;
        this.mVideoChangedType = r5.mVideoChangedType;
        this.mFlipX = r5.mFlipX;
        this.mRecordAudioVolume = r5.mRecordAudioVolume;
    }

    public OrangeFilter.OF_BodyFrameData[] bodyFrameDataArrClone() {
        OrangeFilter.OF_BodyFrameData[] r0 = this.mBodyFrameDataArr;
        if (r0 == null) goto L17;
        OrangeFilter.OF_BodyFrameData[] r1 = new OrangeFilter.OF_BodyFrameData[r0.length];
        int r2 = 0;
    L6:
        if (r2 >= this.mBodyFrameDataArr.length) goto L16;
        OrangeFilter.OF_BodyFrameData r3 = new OrangeFilter.OF_BodyFrameData();
        r1[r2] = r3;
        r3.bodyPointsScore = new float[this.mBodyFrameDataArr[r2].bodyPointsScore.length];
        int r4 = 0;
    L8:
        OrangeFilter.OF_BodyFrameData r5 = this.mBodyFrameDataArr[r2];
        float[] r6 = r5.bodyPointsScore;
        if (r4 >= r6.length) goto L11;
        r1[r2].bodyPointsScore[r4] = r6[r4];
        r4 = r4 + 1;
        goto L8
    L11:
        OrangeFilter.OF_BodyFrameData r7 = r1[r2];
        r7.bodyPoints = new float[r5.bodyPoints.length];
        int r8 = 0;
    L12:
        float[] r9 = this.mBodyFrameDataArr[r2].bodyPoints;
        if (r8 >= r9.length) goto L15;
        r1[r2].bodyPoints[r8] = r9[r8];
        r8 = r8 + 1;
        goto L12
    L15:
        r2 = r2 + 1;
        goto L6
    L16:
        return r1;
    L17:
        return null;
    }

    @Override // com.ycloud.ymrmodel.YYMediaSampleBase
    public int decRef() {
        int r0 = this.mRefCnt.decrementAndGet();
        if (r0 <= 0) goto L5;
        return r0;
    L5:
        if (r0 >= 0) goto L9;
        c.j(this, "YYMediaSample.decRef, reference cnt <0, take notice.....");
        return r0;
    L9:
        if (this.mAllocator != null) goto L11;
        YYMediaSampleAlloc.globalAllocator();
    L11:
        this.mAllocator.free(this);
        return 0;
    }

    public OrangeFilter.OF_FaceFrameData[] faceFrameDataArrClone() {
        OrangeFilter.OF_FaceFrameData[] r0 = this.mFaceFrameDataArr;
        if (r0 == null) goto L13;
        OrangeFilter.OF_FaceFrameData[] r1 = new OrangeFilter.OF_FaceFrameData[r0.length];
        int r2 = 0;
    L6:
        if (r2 >= this.mFaceFrameDataArr.length) goto L12;
        OrangeFilter.OF_FaceFrameData r3 = new OrangeFilter.OF_FaceFrameData();
        r1[r2] = r3;
        r3.facePoints = new float[this.mFaceFrameDataArr[r2].facePoints.length];
        int r4 = 0;
    L8:
        float[] r5 = this.mFaceFrameDataArr[r2].facePoints;
        if (r4 >= r5.length) goto L11;
        r1[r2].facePoints[r4] = r5[r4];
        r4 = r4 + 1;
        goto L8
    L11:
        r2 = r2 + 1;
        goto L6
    L12:
        return r1;
    L13:
        return null;
    }

    public void reset() {
        this.mSampleId = -1;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mClipWidth = 0;
        this.mClipHeight = 0;
        this.mAndoridPtsNanos = 0;
        this.mTimestampMs = 0;
        this.mYYPtsMillions = 0;
        this.mDtsMillions = 0;
        this.mPlanHeight = 0;
        this.mPlanWidth = 0;
        this.mSyncDecoded = false;
        this.mMediaFormat = null;
        this.mColorFormat = 0;
        this.mFrameFlag = 0;
        this.mFrameType = 255;
        this.mDataByteBuffer = null;
        this.mBufferOffset = 0;
        this.mBufferSize = 0;
        this.mBufferFlag = 0;
        this.mDataBytes = null;
        this.mTextureId = -1;
        this.mDebugLog = false;
        this.mFrameBufferId = -1;
        this.mTextureTarget = -1;
        this.mTextureCreatedThreadId = -1;
        this.mTextureFlipVertical = false;
        this.mExtraTextureId = -1;
        this.mDeliverToEncoder = false;
        this.mDeliverToPreview = true;
        this.mDeliverToSnapshot = true;
        this.mCameraCapture = false;
        this.mEndOfStream = false;
        this.mEncodeWidth = 0;
        this.mEncodeHeight = 0;
        this.mEncoderType = VideoEncoderType.HARD_ENCODER_H264;
        this.mGLCubeBuffer.clear().position(0);
        this.mGLCubeBuffer.put(CUBE).position(0);
        this.mGLTextureBuffer.clear().position(0);
        this.mGLTextureBuffer.put(TEXTURE_BUFFER).position(0);
        this.mExtInfo = null;
        this.mEffectFiltersTimestamp = null;
        this.mSampleType = SampleType.UNKNOWN;
        this.mStackTraceInfo = null;
        this.mBAllocFromPool = false;
        float[] r4 = VideoConstant.mtxIdentity;
        float[] r5 = this.mTransform;
        System.arraycopy(r4, 0, r5, 0, r5.length);
        float[] r6 = VideoConstant.mtxIdentity;
        float[] r7 = this.mExtraTextureTransform;
        System.arraycopy(r6, 0, r7, 0, r7.length);
        this.mVideoRotateAngle = 0.0f;
        this.mShouldUpsideDown = true;
        this.mRgbaBytes = null;
        this.mRefCnt.set(0);
        this.mApplyFilterIDs.clear();
        this.mAudioFrameData = new OrangeFilter.OF_AudioFrameData();
        this.mFaceFrameDataArr = null;
        this.mBodyFrameDataArr = null;
        this.mGestureFrameDataArr = null;
        resetOFTexture(this.mSegmentFrameData.bodyTexture);
        resetOFTexture(this.mSegmentFrameData.hairTexture);
        this.mPreMultiplyAlpha = false;
        this.mAvatarId = -1;
        this.mVideoChangedType = -1;
        this.mClipInputBottom = 0.0f;
        this.mClipInputTop = 0.0f;
        this.mClipInputLeft = 0.0f;
        this.mClipInputRight = 0.0f;
        this.mFlipX = false;
        this.mRecordAudioVolume = 0;
        this.mAllocator = null;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(" mSampleId:");
        r0.append(this.mSampleId);
        r0.append(" mWidth:");
        r0.append(this.mWidth);
        r0.append(" mHeight:");
        r0.append(this.mHeight);
        r0.append(" mEncodeWidth:");
        r0.append(this.mEncodeWidth);
        r0.append(" mEncodeHeight:");
        r0.append(this.mEncodeHeight);
        r0.append(" mFrameType:");
        r0.append(this.mFrameType);
        r0.append(" mTextureId:");
        r0.append(this.mTextureId);
        r0.append(" mDebugLog:");
        r0.append(this.mDebugLog);
        r0.append(" mFrameBufferId:");
        r0.append(this.mFrameBufferId);
        r0.append(" mEncoderType:");
        r0.append(this.mEncoderType);
        r0.append(" mCameraFacingFront:");
        r0.append(this.mCameraFacingFront);
        r0.append(" mDisplayRotation:");
        r0.append(this.mDisplayRotation);
        r0.append(" mClipWidth:");
        r0.append(this.mClipWidth);
        r0.append(" mClipHeight:");
        r0.append(this.mClipHeight);
        r0.append(" mEnOfStream: ");
        r0.append(this.mEndOfStream);
        r0.append(" mDeliverToPreview:");
        r0.append(this.mDeliverToPreview);
        r0.append(" mDeliveToSnapshot:");
        r0.append(this.mDeliverToSnapshot);
        r0.append(" mPlanWidth:");
        r0.append(this.mPlanWidth);
        r0.append(" mPlanHeight:");
        r0.append(this.mPlanHeight);
        r0.append(" mVideoRotateAngle:");
        r0.append(this.mVideoRotateAngle);
        if (this.mStackTraceInfo == null) goto L5;
        r0.append(" mStackTraceInfo:");
        r0.append(this.mStackTraceInfo);
    L5:
        r0.append(" mRecordAudioVolume:");
        r0.append(this.mRecordAudioVolume);
        return r0.toString();
    }
}
