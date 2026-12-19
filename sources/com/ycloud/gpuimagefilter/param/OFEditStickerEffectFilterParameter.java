package com.ycloud.gpuimagefilter.param;

import com.orangefilter.OrangeFilter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class OFEditStickerEffectFilterParameter extends c {
    public float[] mCameraArray;
    public float mColorB;
    public float mColorG;
    public float mColorR;
    public String mEffectDirectory;
    public long mFadeoutStartPtsMs;
    public OrangeFilter.OF_FrameData mFrameData;
    public float mHeight;
    public float mLeft;
    public boolean mNeedRepeatRender;
    public boolean mPresetDataArray;
    public float mRatio2background;
    public float mRotation;
    public float mScale;
    public int mStickerType;
    public String[] mTexts;
    private int mTextsLen;
    public float mTop;
    public List<com.ycloud.gpuimagefilter.filter.x.a> mTracedDataInfoList;
    private int mTracedDataInfoListLen;
    public int mTrackerConfigFlag;
    public OrangeFilter.OF_Transform mTransFormArray;
    public float mTranslateX;
    public float mTranslateY;
    public List<com.ycloud.gpuimagefilter.filter.x.b> mUIConfInfoList;
    public boolean mUseFadeout;
    public float mWidth;

    public OFEditStickerEffectFilterParameter() {
        this.mScale = 1.0f;
        this.mWidth = 128.0f;
        this.mHeight = 128.0f;
        this.mTrackerConfigFlag = 1;
        this.mTracedDataInfoList = new ArrayList();
        this.mTracedDataInfoListLen = 0;
        this.mUIConfInfoList = new ArrayList();
        this.mTexts = null;
        this.mTextsLen = 0;
        this.mNeedRepeatRender = false;
        this.mRatio2background = 0.0f;
    }

    private synchronized void marshallTracedDataList(JSONObject r5) {
        monitor-enter(this);
        this.mTracedDataInfoListLen = this.mTracedDataInfoList.size();     // Catch: Throwable -> L9 JSONException -> L11
        int r0 = 0;
    L5:
        if (r0 >= this.mTracedDataInfoListLen) goto L7;
        r5.put("timestampMs" + r0, this.mTracedDataInfoList.get(r0).a);     // Catch: Throwable -> L9 JSONException -> L11
        r5.put("translateX" + r0, this.mTracedDataInfoList.get(r0).b);     // Catch: Throwable -> L9 JSONException -> L11
        r5.put("translateY" + r0, this.mTracedDataInfoList.get(r0).c);     // Catch: Throwable -> L9 JSONException -> L11
        r5.put("rotation" + r0, this.mTracedDataInfoList.get(r0).d);     // Catch: Throwable -> L9 JSONException -> L11
        r5.put("scale" + r0, this.mTracedDataInfoList.get(r0).e);     // Catch: Throwable -> L9 JSONException -> L11
        r5.put("x" + r0, this.mTracedDataInfoList.get(r0).f);     // Catch: Throwable -> L9 JSONException -> L11
        r5.put("y" + r0, this.mTracedDataInfoList.get(r0).g);     // Catch: Throwable -> L9 JSONException -> L11
        r0 = r0 + 1;     // Catch: Throwable -> L9 JSONException -> L11
        goto L5
    L7:
        r5.put("mTracedDataListLen", this.mTracedDataInfoList.size());     // Catch: Throwable -> L9 JSONException -> L11
    L13:
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    L11:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] PressedEffectFilterParameter.marshallTracedDataList: " + e.toString());     // Catch: Throwable -> L9
        e.printStackTrace();     // Catch: Throwable -> L9
        goto L13
    }

    private synchronized void unmarshallTracedDataList(JSONObject r12) {
        monitor-enter(this);
        this.mTracedDataInfoListLen = r12.getInt("mTracedDataListLen");     // Catch: Throwable -> L8 JSONException -> L10
        this.mTracedDataInfoList.clear();     // Catch: Throwable -> L8 JSONException -> L10
        int r0 = 0;
    L5:
        if (r0 >= this.mTracedDataInfoListLen) goto L12;
        this.mTracedDataInfoList.add(new com.ycloud.gpuimagefilter.filter.x.a(r12.getLong("timestampMs" + r0), (float) r12.getDouble("translateX" + r0), (float) r12.getDouble("translateY" + r0), (float) r12.getDouble("rotation" + r0), (float) r12.getDouble("scale" + r0), (float) r12.getDouble("x" + r0), (float) r12.getDouble("y" + r0)));     // Catch: Throwable -> L8 JSONException -> L10
        r0 = r0 + 1;
        goto L5
    L12:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    L10:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] PressedEffectFilterParameter.unmarshallTracedDataList: " + e.toString());     // Catch: Throwable -> L8
        e.printStackTrace();     // Catch: Throwable -> L8
        goto L12
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void assign(c r4) {
        super.assign(r4);
        OFEditStickerEffectFilterParameter r5 = (OFEditStickerEffectFilterParameter) r4;
        this.mEffectDirectory = r5.mEffectDirectory;
        this.mFrameData = r5.mFrameData;
        this.mCameraArray = r5.mCameraArray;
        this.mTranslateX = r5.mTranslateX;
        this.mTranslateY = r5.mTranslateY;
        this.mRotation = r5.mRotation;
        this.mScale = r5.mScale;
        this.mLeft = r5.mLeft;
        this.mTop = r5.mTop;
        this.mWidth = r5.mWidth;
        this.mHeight = r5.mHeight;
        this.mParameterID = r5.mParameterID;
        this.mTrackerConfigFlag = r5.mTrackerConfigFlag;
        this.mFadeoutStartPtsMs = r5.mFadeoutStartPtsMs;
        this.mUseFadeout = r5.mUseFadeout;
        this.mStickerType = r5.mStickerType;
        this.mColorR = r5.mColorR;
        this.mColorG = r5.mColorG;
        this.mColorB = r5.mColorB;
        this.mRatio2background = r5.mRatio2background;
        this.mTracedDataInfoList = r5.mTracedDataInfoList;
        String[] r0 = r5.mTexts;
        if (r0 != null) goto L5;
    L10:
        this.mNeedRepeatRender = r5.mNeedRepeatRender;
        this.mUIConfInfoList = r5.mUIConfInfoList;
        return;
    L5:
        if (r0.length <= 0) goto L10;
        int r1 = r0.length;
        this.mTextsLen = r1;
        this.mTexts = new String[r1];
        int r2 = 0;
    L8:
        if (r2 >= this.mTextsLen) goto L10;
        this.mTexts[r2] = r5.mTexts[r2];
        r2 = r2 + 1;
        goto L8
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r4) {
        super.marshall(r4);     // Catch: Exception -> L10
        r4.put("key_editsticker_effect_directory", this.mEffectDirectory);     // Catch: Exception -> L10
        r4.put("key_editsticker_effect_cameraarray", this.mCameraArray);     // Catch: Exception -> L10
        r4.put("key_editsticker_effect_transX", this.mTranslateX);     // Catch: Exception -> L10
        r4.put("key_editsticker_effect_transY", this.mTranslateY);     // Catch: Exception -> L10
        r4.put("key_editsticker_effect_scale", this.mScale);     // Catch: Exception -> L10
        r4.put("key_editsticker_effect_rotation", this.mRotation);     // Catch: Exception -> L10
        r4.put("key_editsticker_effectrectL", this.mLeft);     // Catch: Exception -> L10
        r4.put("key_editsticker_effectrectT", this.mTop);     // Catch: Exception -> L10
        r4.put("key_editsticker_effectrectW", this.mWidth);     // Catch: Exception -> L10
        r4.put("key_editsticker_effectrectH", this.mHeight);     // Catch: Exception -> L10
        r4.put("key_editsticker_trackerconfig_flag", this.mTrackerConfigFlag);     // Catch: Exception -> L10
        r4.put("key_editsticker_use_fadeout", this.mUseFadeout);     // Catch: Exception -> L10
        r4.put("key_editsticker_fadeout_starttime", this.mFadeoutStartPtsMs);     // Catch: Exception -> L10
        r4.put("key_editsticker_particlecolorR", this.mColorR);     // Catch: Exception -> L10
        r4.put("key_editsticker_particlecolorG", this.mColorG);     // Catch: Exception -> L10
        r4.put("key_editsticker_particlecolorB", this.mColorB);     // Catch: Exception -> L10
        r4.put("key_editsticker_ration2background", this.mRatio2background);     // Catch: Exception -> L10
        marshallTracedDataList(r4);     // Catch: Exception -> L10
        r4.put("key_editsticker_uiconf_list", new com.google.gson.e().u(this.mUIConfInfoList));     // Catch: Exception -> L10
        String[] r0 = this.mTexts;     // Catch: Exception -> L10
        if (r0 == null) goto L8;
        this.mTextsLen = r0.length;     // Catch: Exception -> L10
        int r1 = 0;
    L6:
        if (r1 >= this.mTextsLen) goto L8;
        r4.put("mTexts" + r1, this.mTexts[r1]);     // Catch: Exception -> L10
        r1 = r1 + 1;     // Catch: Exception -> L10
    L8:
        r4.put("mTextsLen", this.mTextsLen);     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] PressedEffectFilterParameter.marshall: " + e.toString());
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r5) throws JSONException {
        super.unmarshall(r5);
        this.mPresetDataArray = true;
        this.mEffectDirectory = r5.getString("key_editsticker_effect_directory");
        this.mTranslateX = (float) r5.getDouble("key_editsticker_effect_transX");
        this.mTranslateY = (float) r5.getDouble("key_editsticker_effect_transY");
        this.mRotation = (float) r5.getDouble("key_editsticker_effect_rotation");
        this.mScale = (float) r5.getDouble("key_editsticker_effect_scale");
        this.mLeft = (float) r5.getDouble("key_editsticker_effectrectL");
        this.mTop = (float) r5.getDouble("key_editsticker_effectrectT");
        this.mWidth = (float) r5.getDouble("key_editsticker_effectrectW");
        this.mHeight = (float) r5.getDouble("key_editsticker_effectrectH");
        this.mTrackerConfigFlag = r5.getInt("key_editsticker_trackerconfig_flag");
        this.mFadeoutStartPtsMs = r5.getLong("key_editsticker_fadeout_starttime");
        this.mUseFadeout = r5.getBoolean("key_editsticker_use_fadeout");
        this.mColorR = (float) r5.getDouble("key_editsticker_particlecolorR");
        this.mColorG = (float) r5.getDouble("key_editsticker_particlecolorG");
        this.mColorB = (float) r5.getDouble("key_editsticker_particlecolorB");
        this.mRatio2background = (float) r5.optDouble("key_editsticker_ration2background", 0.0d);
        unmarshallTracedDataList(r5);
        this.mUIConfInfoList = (List) new com.google.gson.e().m(r5.getString("key_editsticker_uiconf_list"), new AnonymousClass1(this).getType());
        int r0 = r5.getInt("mTextsLen");
        this.mTextsLen = r0;
        if (r0 <= 0) goto L8;
        this.mTexts = new String[r0];
        int r1 = 0;
    L6:
        if (r1 >= this.mTextsLen) goto L10;
        this.mTexts[r1] = r5.getString("mTexts" + r1);
        r1 = r1 + 1;
        goto L6
    L10:
        return;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void update(c r1) {
        this.mUIConfInfoList = ((OFEditStickerEffectFilterParameter) r1).mUIConfInfoList;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void updateWithConf(Map.Entry<Integer, Object> r5) {
        super.updateWithConf(r5);
        int r0 = r5.getKey().intValue();
        if (r0 != 1) goto L5;
        this.mEffectDirectory = (String) r5.getValue();
        return;
    L5:
        if (r0 != 32) goto L7;
        float[] r6 = (float[]) r5.getValue();
        this.mTranslateX = r6[0];
        this.mTranslateY = r6[1];
        return;
    L7:
        if (r0 != 64) goto L9;
        long[] r7 = (long[]) r5.getValue();
        this.mStartPtsMs = r7[0];
        this.mEndPtsMs = r7[1];
        return;
    L9:
        if (r0 != 256) goto L11;
        this.mTexts = (String[]) r5.getValue();
        return;
    L11:
        if (r0 != 1024) goto L13;
        this.mScale = ((Float) r5.getValue()).floatValue();
        return;
    L13:
        if (r0 != 4096) goto L15;
        this.mRotation = ((Float) r5.getValue()).floatValue();
        return;
    L15:
        if (r0 != 8192) goto L17;
        this.mNeedRepeatRender = ((Boolean) r5.getValue()).booleanValue();
        return;
    L17:
        if (r0 != 16384) goto L35;
        this.mRatio2background = ((Float) r5.getValue()).floatValue();
        return;
    }
}
