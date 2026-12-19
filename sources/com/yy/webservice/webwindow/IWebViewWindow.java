package com.yy.webservice.webwindow;

import android.webkit.WebView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface IWebViewWindow {

    public static final class DefaultImpls {
        public static void initBottomAction(@NotNull IWebViewWindow r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.URL);
        }

        public static void onRefreshComplete(@NotNull IWebViewWindow r0) {
        }

        public static void setPllOnRefreshListener(@NotNull IWebViewWindow r0, @Nullable OnRefreshListener r1) {
        }

        public static boolean setPullRefreshEnable(@NotNull IWebViewWindow r0, boolean r1) {
            return false;
        }

        public static void updateLayout(@NotNull IWebViewWindow r0, boolean r1) {
        }
    }

    @NotNull
    WebView getWebView();

    void hideProgress();

    void initBottomAction(@NotNull String r1);

    void onRefreshComplete();

    void setPllOnRefreshListener(@Nullable OnRefreshListener r1);

    boolean setPullRefreshEnable(boolean r1);

    void showProgressDialog(@NotNull String r1, boolean r2, int r3);

    void updateLayout(boolean r1);
}
