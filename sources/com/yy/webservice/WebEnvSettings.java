package com.yy.webservice;

import android.graphics.Color;
import android.os.SystemClock;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.yy.webservice.webwindow.WebDialogStyleParam;
import com.yy.webservice.webwindow.titlebar.WebTitleButton;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class WebEnvSettings {
    public boolean autoFinish;
    public int backBtnResId;
    public int backStyle;
    private HashMap<String, Object> bussinessTags;
    public boolean currentCloseIsNoAnimateAndDelayPop;
    public String defaultUa;

    @Nullable
    public WebDialogStyleParam dialogStyle;
    public boolean disablePullRefresh;
    public boolean enableTranslucent;
    public boolean forceEnableSwLayer;
    public boolean hideLastWindow;
    public boolean hideMinimizedRoomPanel;
    public boolean hidePushToast;
    public boolean hideTitleBar;
    public boolean isBackTeamUp;
    public boolean isBackTeamUpNoAb;
    public boolean isBackToSquare;
    public boolean isDelayShow;
    public boolean isDialogLayer;
    public boolean isExpandTopNotch;
    public boolean isFromDeepLink;
    public boolean isFullScreen;
    public boolean isShowBackBtn;
    public boolean isShowNavigationBar;
    public boolean isShowStatusBar;
    public WeakReference<View> mWebViewWeak;
    public int orientation;
    public String originUrl;
    public int renderMode;
    public boolean retruenRefresh;
    public boolean retruenRefreshPart;
    public WebTitleButton rightButton;
    public StatParams statParams;
    public String title;
    public int type;
    public String url;
    public boolean usePageTitle;
    public boolean useYYJsInterface;

    @ColorInt
    public int webViewBackgroundColor;
    public WebViewStyle webViewStyle;
    public boolean webWindowAnimator;
    public int webWindowReuse;
    public int webviewFeature;

    public WebEnvSettings() {
        this.webviewFeature = 17;
        this.backStyle = 2;
        this.usePageTitle = true;
        this.disablePullRefresh = true;
        this.isShowBackBtn = true;
        this.autoFinish = true;
        this.webViewBackgroundColor = -1;
        this.webWindowAnimator = true;
        this.hideLastWindow = true;
        this.isShowStatusBar = true;
        this.isShowNavigationBar = true;
        this.orientation = 3;
        this.backBtnResId = -1;
        this.enableTranslucent = true;
        this.type = -1;
        this.statParams = new StatParams();
        this.webWindowReuse = -1;
        this.webViewStyle = WebViewStyle.FULL_WINDOW;
        this.isDialogLayer = false;
        this.isExpandTopNotch = false;
        this.bussinessTags = new HashMap();
        this.statParams.reqid = System.currentTimeMillis() + "" + SystemClock.uptimeMillis();
    }

    public static WebEnvSettings obtain() {
        return new WebEnvSettings();
    }

    public <T> T getBussinessTag(String r2, T r3) {
        HashMap<String, Object> r0 = this.bussinessTags;
        if (r0 != null) goto L5;
        return r3;
    L5:
        T r4 = (T) r0.get(r2);
        if (r4 != null) goto L8;
    L11:
        return r3;
    L8:
        if (r4.getClass().isInstance(r3) == true) goto L10;
        if (r3 != null) goto L11;
    L10:
        return r4;
    }

    public boolean isTransparentBg() {
        if (this.hideLastWindow == false) goto L5;
    L7:
        return false;
    L5:
        if (Color.alpha(this.webViewBackgroundColor) != 0) goto L7;
        return true;
    }

    public void removeBussinessTag(String r2) {
        this.bussinessTags.remove(r2);
    }

    public void setBussinessTag(String r2, Object r3) {
        this.bussinessTags.put(r2, r3);
    }
}
