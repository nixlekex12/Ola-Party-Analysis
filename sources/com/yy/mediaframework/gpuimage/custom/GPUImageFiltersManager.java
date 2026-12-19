package com.yy.mediaframework.gpuimage.custom;

import android.content.Context;
import com.yy.mediaframework.filters.VideoLiveFilterContext;
import com.yy.mediaframework.gles.GlUtil;
import com.yy.mediaframework.gpuimage.FilterType;
import com.yy.mediaframework.gpuimage.GPUImageBilateralFilter;
import com.yy.mediaframework.gpuimage.GPUImageFilter;
import com.yy.mediaframework.gpuimage.GPUImageFilterGroup;
import com.yy.mediaframework.gpuimage.GPUImageMagicBeautyFilter;
import com.yy.mediaframework.gpuimage.GPUImageMagicBeautyNewFilter;
import com.yy.mediaframework.gpuimage.GPUImageSingleFilter;
import com.yy.mediaframework.gpuimage.IFilterParams;
import com.yy.mediaframework.gpuimage.util.Rotation;
import com.yy.mediaframework.gpuimage.util.TextureRotationUtil;
import com.yy.mediaframework.sensor.RotationVectorSensor;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class GPUImageFiltersManager {
    static final float[] CUBE = null;
    static final float[] SLAVE_VEX_RIGHT_BOTTOM = null;
    static final float[] SLAVE_VEX_RIGHT_BOTTOM2 = null;
    private static float factor;
    GPUImageBeautyControl gpuImageBeautyControl;
    private Context mAppContext;
    private Map<String, String> mCurrentFilterParams;
    private FilterType mCurrentFilterType;
    private boolean mFlipHorizontal;
    private boolean mFlipVertical;
    private FloatBuffer mGLTextureBuffer;
    private GPUImageBeautyControl mGPUImageBeautyControl;
    GPUImageFilter mGPUImageFilter;
    private int mImageHeight;
    private boolean mImageScaleUpdate;
    private int mImageWidth;
    private boolean mIsInitialized;
    private final FloatBuffer mMasterVertexBuffer;
    private int mOutputHeight;
    private int mOutputWidth;
    private Rotation mRotation;
    private RotationVectorSensor mRvSensor;
    private final FloatBuffer mSlaveVertexBuffer;
    private final FloatBuffer mSlaveVertexBuffer2;
    private Map<String, String> mTargetFilterParams;
    private FilterType mTargetFilterType;
    private int mTextureTarget;
    private VideoLiveFilterContext mVideoLiveFilterContext;

    /* JADX INFO: renamed from: com.yy.mediaframework.gpuimage.custom.GPUImageFiltersManager$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$yy$mediaframework$gpuimage$FilterType = null;

        static {
            int[] r0 = new int[FilterType.values().length];
            $SwitchMap$com$yy$mediaframework$gpuimage$FilterType = r0;
            r0[FilterType.Normal.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            $SwitchMap$com$yy$mediaframework$gpuimage$FilterType[FilterType.SkinBeauty.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            $SwitchMap$com$yy$mediaframework$gpuimage$FilterType[FilterType.MagicBeauty.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            $SwitchMap$com$yy$mediaframework$gpuimage$FilterType[FilterType.MagicBeautyLow.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            $SwitchMap$com$yy$mediaframework$gpuimage$FilterType[FilterType.MagicBeautyNew.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            $SwitchMap$com$yy$mediaframework$gpuimage$FilterType[FilterType.MagicBeautyNewLow.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            $SwitchMap$com$yy$mediaframework$gpuimage$FilterType[FilterType.BeautyFace.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    static {
        CUBE = new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        factor = 1.0f;
        SLAVE_VEX_RIGHT_BOTTOM2 = new float[]{-1.0f, 1.0f, 1.0f, 1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        SLAVE_VEX_RIGHT_BOTTOM = new float[]{1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, 1.0f, 1.0f};
    }

    public GPUImageFiltersManager(Context r6, RotationVectorSensor r7, VideoLiveFilterContext r8) {
        this.mOutputWidth = 64;
        this.mOutputHeight = 64;
        this.mImageScaleUpdate = true;
        FilterType r0 = FilterType.Normal;
        this.mCurrentFilterType = r0;
        this.mTargetFilterType = r0;
        this.mCurrentFilterParams = new HashMap();
        this.mTargetFilterParams = null;
        Rotation r1 = Rotation.NORMAL;
        this.mRotation = r1;
        this.mFlipHorizontal = false;
        this.mFlipVertical = false;
        this.mAppContext = null;
        this.mTextureTarget = 36197;
        this.mGPUImageBeautyControl = new GPUImageBeautyControl();
        float[] r2 = CUBE;
        FloatBuffer r3 = ByteBuffer.allocateDirect(r2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mMasterVertexBuffer = r3;
        r3.put(r2).position(0);
        float[] r4 = SLAVE_VEX_RIGHT_BOTTOM;
        FloatBuffer r5 = ByteBuffer.allocateDirect(r4.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mSlaveVertexBuffer = r5;
        r5.put(r4).position(0);
        float[] r9 = SLAVE_VEX_RIGHT_BOTTOM2;
        FloatBuffer r10 = ByteBuffer.allocateDirect(r9.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mSlaveVertexBuffer2 = r10;
        r10.put(r9).position(0);
        FloatBuffer r11 = ByteBuffer.allocateDirect(TextureRotationUtil.FULL_RECTANGLE_TEX_COORDS.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mGLTextureBuffer = r11;
        r11.put(TextureRotationUtil.TEXTURE_NO_ROTATION).position(0);
        this.mRotation = r1;
        this.mVideoLiveFilterContext = r8;
        this.mAppContext = r6;
        this.mRvSensor = r7;
    }

    private boolean checkFloatBufferState(FloatBuffer r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        int r1 = 0;
    L7:
        if (r1 >= r5.limit()) goto L16;
        float r2 = r5.get(r1);
        if (r2 == Float.NEGATIVE_INFINITY) goto L14;
        if (r2 == Float.POSITIVE_INFINITY) goto L14;
        r1 = r1 + 1;
    L14:
        YMFLog.error(this, "[Beauty  ]", "checkFloatBuffer i:" + r1 + "temp:" + r2 + " FloatBuffer not Invalid !!! ");
        return false;
    L16:
        r5.rewind();
        return true;
    }

    private void fixImageCrop() {
        float[] r0 = TextureRotationUtil.getRotation(this.mRotation, this.mFlipHorizontal, this.mFlipVertical);
        FloatBuffer r1 = ByteBuffer.allocateDirect(TextureRotationUtil.FULL_RECTANGLE_TEX_COORDS.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        r1.put(r0).position(0);
        YMFLog.info(this, "[Beauty  ]", "fixImageCrop mImageWidth:%d, mImageHeight:%d, mOutputWidth:%d, mOutputHeight:%d", new Object[]{Integer.valueOf(this.mImageWidth), Integer.valueOf(this.mImageHeight), Integer.valueOf(this.mOutputWidth), Integer.valueOf(this.mOutputHeight)});
        this.mGLTextureBuffer = GlUtil.adjustTexture(r1, this.mImageWidth, this.mImageHeight, this.mOutputWidth, this.mOutputHeight);
    }

    public FloatBuffer GetCubeBuffer() {
        return this.mMasterVertexBuffer;
    }

    public FloatBuffer GetTextureBuffer() {
        return this.mGLTextureBuffer;
    }

    public boolean Init(int r2, int r3) {
        this.mIsInitialized = true;
        this.mOutputHeight = r3;
        this.mOutputWidth = r2;
        resetGPUImageFilter();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void checkFilterUpdate(boolean r5) {
        if (r5 == false) goto L10;
        YMFLog.info(this, "[Beauty  ]", "check GPUImageFilter update:" + this.mCurrentFilterType + " -> " + this.mTargetFilterType);
        destroy();
        GPUImageFilter r6 = getFilter(this.mTargetFilterType);
        setGPUImageFilter(r6);
        this.mCurrentFilterType = this.mTargetFilterType;
        if ((r6 instanceof IFilterParams) == false) goto L16;
        Map<String, String> r0 = this.mCurrentFilterParams;
        Object r7 = r6;
        if (r0 == null) goto L16;
    L15:
        ((IFilterParams) r7).setFilterParams(r0);
    L16:
        GPUImageFilter r8 = getCurrentGPUImageFilter();
        if (r8 != 0) goto L19;
    L26:
        if (r8 != 0) goto L28;
        return;
    L28:
        if ((r8 instanceof GPUImageBeautyFilter) == false) goto L32;
        r8.onBeautyParamChanged();
        return;
    L32:
        return;
    L19:
        if ((r8 instanceof IFilterParams) == false) goto L26;
        if (this.mCurrentFilterParams == this.mTargetFilterParams) goto L26;
        YMFLog.info(this, "[Beauty  ]", " STBeauty check GPUImageFilter params update:" + this.mCurrentFilterParams + "->" + this.mTargetFilterParams);
        Map<String, String> r1 = this.mTargetFilterParams;
        if (r1 == null) goto L25;
        ((IFilterParams) r8).setFilterParams(r1);
    L25:
        this.mCurrentFilterParams = this.mTargetFilterParams;
        goto L26
    L10:
        if (this.mCurrentFilterType == this.mTargetFilterType) goto L16;
        YMFLog.info(this, "[Beauty  ]", "check GPUImageFilter update:" + this.mCurrentFilterType + " -> " + this.mTargetFilterType);
        destroy();
        GPUImageFilter r9 = getFilter(this.mTargetFilterType);
        setGPUImageFilter(r9);
        this.mCurrentFilterType = this.mTargetFilterType;
        if ((r9 instanceof IFilterParams) == false) goto L16;
        r0 = this.mCurrentFilterParams;
        r7 = r9;
        if (r0 == null) goto L16;
        goto L15
    }

    public void checkTextureTypeUpdate(int r3) {
        GPUImageFilter r0 = this.mGPUImageFilter;
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r0 instanceof GPUImageSingleFilter) == false) goto L9;
        ((GPUImageSingleFilter) r0).checkTextureTypeUpdate(r3);
        return;
    }

    public void destroy() {
        GPUImageFilter r0 = this.mGPUImageFilter;
        if (r0 == null) goto L6;
        r0.destroy();
        this.mGPUImageFilter = null;
        return;
    }

    public GPUImageFilter getCurrentGPUImageFilter() {
        GPUImageFilter r0 = this.mGPUImageFilter;
        if (r0 != null) goto L5;
    L7:
        if (r0 != null) goto L9;
        return null;
    L9:
        return ((GPUImageSingleFilter) r0).getGPUImageFilter();
    L5:
        if ((r0 instanceof GPUImageFilterGroup) == false) goto L7;
        return r0;
    }

    public GPUImageFilter getFilter(FilterType r3) {
        switch(AnonymousClass1.$SwitchMap$com$yy$mediaframework$gpuimage$FilterType[r3.ordinal()]) {
            case 2: goto L11;
            case 3: goto L17;
            case 4: goto L16;
            case 5: goto L15;
            case 6: goto L14;
            case 7: goto L13;
            default: goto L12;
        };
    L12:
        return new GPUImageFilter();
    L13:
        return new GPUImageBeautyFilter(this.mRvSensor, this.mGPUImageBeautyControl);
    L14:
        return new GPUImageMagicBeautyNewFilter(true);
    L15:
        return new GPUImageMagicBeautyNewFilter();
    L16:
        return new GPUImageMagicBeautyFilter(true);
    L17:
        return new GPUImageMagicBeautyFilter();
    L11:
        return new GPUImageBilateralFilter();
    }

    public GPUImageBeautyControl getGpuImageBeautyControl() {
        return this.mGPUImageBeautyControl;
    }

    public int getLastTextureID() {
        return this.mGPUImageFilter.getLastTextureID();
    }

    public Rotation getRotation() {
        return this.mRotation;
    }

    public boolean isFlippedHorizontally() {
        return this.mFlipHorizontal;
    }

    public boolean isFlippedVertically() {
        return this.mFlipVertical;
    }

    public boolean isInitialized() {
        return this.mIsInitialized;
    }

    public void onDraw(int r11, float[] r12, FloatBuffer r13, FloatBuffer r14, boolean r15, boolean r16, byte[] r17) {
        if (this.mImageScaleUpdate == false) goto L5;
        fixImageCrop();
        this.mImageScaleUpdate = false;
    L5:
        checkFilterUpdate(false);
        checkTextureTypeUpdate(this.mTextureTarget);
        GPUImageFilter r2 = this.mGPUImageFilter;
        if (r2 == null) goto L12;
        if (r15 == false) goto L9;
        FloatBuffer r4 = GlUtil.setFlipY(r13);
    L10:
        r2.onDraw(r11, r4, r14, 3553, r12, r16, r17);
        return;
    L9:
        r4 = r13;
        goto L10
    }

    public void onDraw(int r9, float[] r10, FloatBuffer r11, FloatBuffer r12, boolean r13, byte[] r14) {
        onDraw(r9, r10, r11, r12, r13, false, r14);
    }

    public void onDraw(int r10, float[] r11, FloatBuffer r12, boolean r13, byte[] r14) {
        if (checkFloatBufferState(this.mGLTextureBuffer) == true) goto L5;
        this.mGLTextureBuffer.put(TextureRotationUtil.TEXTURE_NO_ROTATION).position(0);
    L5:
        onDraw(r10, r11, r12, this.mGLTextureBuffer, r13, r14);
    }

    public void onDraw(int r7, float[] r8, byte[] r9) {
        onDraw(r7, r8, this.mMasterVertexBuffer, false, r9);
    }

    public void resetGPUImageFilter() {
        GPUImageFilter r0 = this.mGPUImageFilter;
        if (r0 == null) goto L5;
        r0.destroy();
        this.mGPUImageFilter = null;
    L5:
        setGPUImageFilter(new GPUImageFilter());
    }

    public void setFilterParams(Map<String, String> r3) {
        if (r3 != null) goto L5;
        YMFLog.error("GPUImageFiltersManager", "[Beauty  ]", "invalid params");
        return;
    L5:
        this.mTargetFilterParams = new HashMap(r3);
    }

    public void setFilterType(FilterType r3) {
        YMFLog.info(this, "[Beauty  ]", "set FilterType:" + r3);
        this.mTargetFilterType = r3;
    }

    public void setGPUImageFilter(GPUImageFilter r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        GPUImageFilter r0 = this.mGPUImageFilter;
        if (r0 == null) goto L8;
        r0.destroy();
    L8:
        if ((r3 instanceof GPUImageFilterGroup) == false) goto L10;
        this.mGPUImageFilter = r3;
    L11:
        this.mGPUImageFilter.enable2DTextureDraw(this.mVideoLiveFilterContext.isYuvTextureMode());
        this.mGPUImageFilter.init();
        this.mGPUImageFilter.onOutputSizeChanged(this.mOutputWidth, this.mOutputHeight);
        return;
    L10:
        this.mGPUImageFilter = new GPUImageSingleFilter(r3);
        goto L11
    }

    public void setImageSize(int r2, int r3) {
        if (this.mImageWidth == r2) goto L5;
    L8:
        boolean r0 = true;
    L9:
        this.mImageScaleUpdate = r0;
        this.mImageWidth = r2;
        this.mImageHeight = r3;
        return;
    L5:
        if (this.mImageHeight != r3) goto L8;
        r0 = false;
        goto L9
    }

    public void setOutputSize(int r2, int r3) {
        if (this.mOutputWidth == r2) goto L5;
    L6:
        GPUImageFilter r0 = this.mGPUImageFilter;
        if (r0 == null) goto L9;
        r0.onOutputSizeChanged(r2, r3);
    L9:
        this.mImageScaleUpdate = true;
        this.mOutputWidth = r2;
        this.mOutputHeight = r3;
        return;
    L5:
        if (this.mOutputHeight != r3) goto L6;
    }

    public void setRotation(Rotation r1) {
        this.mRotation = r1;
        fixImageCrop();
    }

    public void setRotation(Rotation r1, boolean r2, boolean r3) {
        this.mFlipHorizontal = r2;
        this.mFlipVertical = r3;
        setRotation(r1);
    }

    public void setTextureType(int r1) {
        this.mTextureTarget = r1;
    }
}
