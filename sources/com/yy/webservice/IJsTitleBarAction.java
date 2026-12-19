package com.yy.webservice;

import com.yy.webservice.webwindow.titlebar.WebTitleButton;

/* JADX INFO: loaded from: classes10.dex */
public interface IJsTitleBarAction {
    void addRightBtn(WebTitleButton r1);

    void removeRightBtn();

    void setNavigationBarTitle(String r1);

    void showBackBtn(boolean r1);

    void showTitleBar(boolean r1);
}
