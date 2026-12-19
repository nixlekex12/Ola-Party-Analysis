package tv.athena.live.api.activitybar.service;

import android.app.Activity;
import tv.athena.live.api.activitybar.bean.EntryData;

/* JADX INFO: loaded from: classes12.dex */
public interface IJsSupportWebApi {
    void closePopupWebView();

    void configNavigation(String r1, IJsApiModule.IJSCallback r2);

    Activity getActivity();

    String getBroadcastData();

    EntryData getEntryData();

    String getOwnerName();

    long getOwnerUid();

    long getSid();

    void hideProgressDialog();

    void loadJavascript(String r1);

    void showPopupWebView(String r1, String r2);

    void showProgressDialog(String r1, boolean r2, int r3);
}
