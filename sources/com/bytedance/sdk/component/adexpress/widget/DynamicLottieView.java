package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.adsdk.lottie.LottieAnimationView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class DynamicLottieView extends LottieAnimationView {
    private String icD;
    private Map<String, Bitmap> pvs;

    public DynamicLottieView(Context r1) {
        super(r1);
        this.pvs = new HashMap();
    }

    static /* synthetic */ Map pvs(DynamicLottieView r0) {
        return r0.pvs;
    }

    public void sUS() {
        if (TextUtils.isEmpty(this.icD) == false) goto L5;
        return;
    L5:
        setProgress(0.0f);
        icD(true);
        setAnimationFromUrl(this.icD);
        setImageAssetDelegate(new AnonymousClass1(this));
        pvs();
    }

    public void setAnimationsLoop(boolean r1) {
    }

    public void setData(Map<String, String> r1) {
    }

    public void setImageLottieTosPath(String r1) {
        this.icD = r1;
    }

    public void setLottieAdDescMaxLength(int r1) {
    }

    public void setLottieAdTitleMaxLength(int r1) {
    }

    public void setLottieAppNameMaxLength(int r1) {
    }
}
