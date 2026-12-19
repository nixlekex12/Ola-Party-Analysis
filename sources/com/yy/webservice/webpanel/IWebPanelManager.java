package com.yy.webservice.webpanel;

import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.ViewGroup;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.client.IWebBusinessHandler;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface IWebPanelManager {
    boolean canWebBack();

    void destroy();

    @NotNull
    ViewGroup getContainerLayout();

    @Nullable
    List<Rect> getTouchAreaList();

    @Nullable
    IWebBusinessHandler getWebBussinessHandler();

    void loadUrl(@NotNull WebEnvSettings r1);

    void loadUrl(@NotNull String r1);

    void onHidden();

    boolean onKeyEvent(int r1, @Nullable KeyEvent r2);

    void onShown();

    void refresh();
}
