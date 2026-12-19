package com.tp.adx.sdk.util;

import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import android.webkit.CookieSyncManager;
import android.webkit.WebView;
import android.widget.ImageButton;

/* JADX INFO: loaded from: classes4.dex */
public class InnerBrowser extends Activity {
    public DoubleTimeTracker a;

    public InnerBrowser() {
    }

    @Override // android.app.Activity
    public void finish() {
        ((ViewGroup) getWindow().getDecorView()).removeAllViews();
        super.finish();
    }

    public ImageButton getBackButton() {
        return null;
    }

    public ImageButton getCloseButton() {
        return null;
    }

    public ImageButton getForwardButton() {
        return null;
    }

    public ImageButton getRefreshButton() {
        return null;
    }

    public WebView getWebView() {
        return null;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle r3) {
        super.onCreate(r3);
        setResult(-1);
        getWindow().requestFeature(2);
        getWindow().setFeatureInt(2, -1);
        this.a = new DoubleTimeTracker();
        throw null;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        throw null;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        CookieSyncManager.getInstance().stopSync();
        WebViews.onPause(null, isFinishing());
        this.a.pause();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        CookieSyncManager.getInstance().startSync();
        WebViews.onResume(null);
        this.a.start();
    }
}
