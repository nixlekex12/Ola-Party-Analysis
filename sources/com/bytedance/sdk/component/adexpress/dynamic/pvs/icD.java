package com.bytedance.sdk.component.adexpress.dynamic.pvs;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.Jd;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseInternalScrollWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseScrollWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicButton;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicClose;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicDislike;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicDislikeFeedBack;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicImageView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicLeisureWidget;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicLogoAd;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicLogoUnion;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicLottie;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicMutedView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicPrivacyView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRoot;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicSkipCountDown;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicSkipCountDownBtn;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicSkipCountDownContainer;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicSplitLineView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicStarView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicTextView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicTimeOuter;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicTimeOuterContainerWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicTimeOuterRewardFullSkip;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicTimeOuterSkip;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicUnKnowView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicVerticalScrollWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicVideoView;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import com.bytedance.sdk.component.adexpress.icD.Ju;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    public static DynamicBaseWidget pvs(Context r2, DynamicRootView r3, so r4) {
        if (r2 == null) goto L52;
        if (r3 == null) goto L53;
        if (r4 != null) goto L7;
        return null;
    L7:
        if (r4.Wyp() != null) goto L10;
        return null;
    L10:
        switch(r4.Wyp().pvs()) {
            case -1: goto L51;
            case 0: goto L84;
            case 1: goto L83;
            case 2: goto L82;
            case 3: goto L81;
            case 4: goto L80;
            case 5: goto L79;
            case 6: goto L78;
            case 7: goto L77;
            case 8: goto L76;
            case 9: goto L78;
            case 10: goto L75;
            case 11: goto L74;
            case 12: goto L73;
            case 13: goto L72;
            case 14: goto L71;
            case 15: goto L33;
            case 16: goto L68;
            case 17: goto L78;
            case 18: goto L67;
            case 19: goto L66;
            case 20: goto L65;
            case 21: goto L64;
            case 22: goto L63;
            case 23: goto L62;
            case 24: goto L61;
            case 25: goto L60;
            case 26: goto L20;
            case 27: goto L57;
            case 28: goto L13;
            default: goto L86;
        };
    L86:
        return null;
    L13:
        if (Jd.icD() == false) goto L55;
        Ju r1 = r3.getRenderRequest();
        if (r1 != null) goto L56;
        return null;
    L56:
        return new DynamicLottie(r2, r3, r4, r1.ZhG());
    L55:
        return null;
    L57:
        return new DynamicTimeOuterSkip(r2, r3, r4);
    L20:
        if ("vertical".equals(r4.Wyp().NB().FFl()) == false) goto L59;
        return new DynamicVerticalScrollWidgetImp(r2, r3, r4);
    L59:
        return new DynamicBaseInternalScrollWidgetImp(r2, r3, r4);
    L60:
        return new DynamicLeisureWidget(r2, r3, r4);
    L61:
        return new DynamicBaseScrollWidgetImp(r2, r3, r4);
    L62:
        return new DynamicPrivacyView(r2, r3, r4);
    L63:
        return new DynamicClose(r2, r3, r4);
    L64:
        return new DynamicSkipCountDownBtn(r2, r3, r4);
    L65:
        return new DynamicSkipCountDown(r2, r3, r4);
    L66:
        return new DynamicSkipCountDownContainer(r2, r3, r4);
    L67:
        return new DynamicSplitLineView(r2, r3, r4);
    L68:
        return new DynamicImageView(r2, r3, r4);
    L33:
        if (Jd.icD() == false) goto L70;
        return new DynamicTimeOuterRewardFullSkip(r2, r3, r4);
    L70:
        return new DynamicTimeOuterSkip(r2, r3, r4);
    L71:
        return new DynamicTimeOuterContainerWidgetImp(r2, r3, r4);
    L72:
        return new DynamicTimeOuter(r2, r3, r4);
    L73:
        return new DynamicDislikeFeedBack(r2, r3, r4);
    L74:
        return new DynamicStarView(r2, r3, r4);
    L75:
        return new DynamicMutedView(r2, r3, r4);
    L76:
        return new DynamicRoot(r2, r3, r4);
    L77:
        return new DynamicVideoView(r2, r3, r4);
    L78:
        return new DynamicBaseWidgetImp(r2, r3, r4);
    L79:
        return new DynamicLogoUnion(r2, r3, r4);
    L80:
        return new DynamicLogoAd(r2, r3, r4);
    L81:
        return new DynamicDislike(r2, r3, r4);
    L82:
        return new DynamicButton(r2, r3, r4);
    L83:
        return new DynamicImageView(r2, r3, r4);
    L84:
        return new DynamicTextView(r2, r3, r4);
    L51:
        return new DynamicUnKnowView(r2, r3, r4);
    L53:
        return null;
    L52:
        return null;
    }
}
