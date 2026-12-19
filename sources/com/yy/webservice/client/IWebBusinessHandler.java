package com.yy.webservice.client;

import android.content.Context;
import android.graphics.Rect;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.IJsTitleBarAction;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.webwindow.webview.Utils;
import com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public interface IWebBusinessHandler {
    void addJsEvent(@NonNull JsEvent r1);

    void addWebViewListener(@Nullable WebBusinessHandlerCallback r1);

    boolean addWebViweClientFilterList(String r1);

    void appendUserAgentString(String r1);

    boolean enablePushRefresh(boolean r1);

    void exit();

    void focusWebviewWindow();

    FrameLayout getBannerLayout(int r1);

    @Nullable
    Context getContext();

    IJsTitleBarAction getJsChangeTitleBarAction();

    List<Rect> getTouchAreas();

    String getUrl();

    String getWeId();

    WebEnvSettings getWebEnvSettings();

    int getWebIndex();

    long getWebViewBeginTime();

    long getWebViewFinishTime();

    void hideProgress();

    void interceptBack(int r1);

    boolean isUseCacheWeb();

    void loadCallbackJs(String r1, String r2, String r3);

    void loadNotifyJs(String r1, String r2);

    @Deprecated
    void loadPureJs(String r1);

    void loadUrl(String r1);

    void onSetPageBackMode(String r1, String r2);

    void refreshWebView();

    boolean registerNotify(String r1);

    void removeJsEvent(@NonNull JsEvent r1);

    void removeWebViewListener(@Nullable WebBusinessHandlerCallback r1);

    void setTitleImage(int r1);

    void setTouchAreas(List<Rect> r1, boolean r2);

    void setWebId(String r1);

    void showAlertDialog(String r1, String r2, String r3, String r4, String r5, boolean r6, Utils.IAlertDialogCallBack r7);

    void showProgressDialog(String r1, boolean r2, int r3);

    void showStatusBar(boolean r1, boolean r2, boolean r3);

    void simulateAppBack(int r1);

    boolean unregisterNotify(String r1);

    void updateRenderMode(int r1);

    void updateTitleMsgStatus(int r1, String r2);

    void updateUserAgentString(String r1);
}
