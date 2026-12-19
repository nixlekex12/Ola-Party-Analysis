package com.yy.webservice;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface IWebDisplayController {
    void closeWindow(boolean r1);

    void delayShowWebWindow();

    @Nullable
    WebEnvSettings getWebEnvSettings();

    void handleRefresh(boolean r1, boolean r2);

    void releaseCache();

    void showWebWindow(boolean r1);
}
