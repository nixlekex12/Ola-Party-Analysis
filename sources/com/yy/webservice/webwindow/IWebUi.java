package com.yy.webservice.webwindow;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.yy.webservice.WebEnvSettings;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface IWebUi {

    public static final class DefaultImpls {
        public static boolean disableOpenUrlWhenExit(@NotNull IWebUi r2) {
            Object r3 = r2.getWebEnvSettings().getBussinessTag("disable_open_url_when_exit", Boolean.FALSE);
            Intrinsics.checkNotNullExpressionValue(r3, "getWebEnvSettings().getB…en_url_when_exit\", false)");
            return ((Boolean) r3).booleanValue();
        }

        @Nullable
        public static FrameLayout getBanner(@NotNull IWebUi r0, int r1) {
            return null;
        }

        @Nullable
        public static TitleBar getTitleBar(@NotNull IWebUi r0) {
            return null;
        }

        @Nullable
        public static IWebViewWindow getWebViewWindow(@NotNull IWebUi r0) {
            return null;
        }

        public static boolean interceptorClose(@NotNull IWebUi r0) {
            return false;
        }

        public static void setWebWindowCallBack(@NotNull IWebUi r0, @NotNull IWebWindowCallBack r1) {
            Intrinsics.checkNotNullParameter(r1, "callBack");
        }

        public static void showTitleBar(@NotNull IWebUi r0, boolean r1) {
        }
    }

    void checkHideNavBar(boolean r1);

    boolean disableOpenUrlWhenExit();

    @Nullable
    FrameLayout getBanner(int r1);

    @NotNull
    Context getContext();

    @NotNull
    StatusLayout getStatusLayout();

    @Nullable
    TitleBar getTitleBar();

    @NotNull
    WebEnvSettings getWebEnvSettings();

    @NotNull
    WebView getWebView();

    @Nullable
    IWebViewWindow getWebViewWindow();

    boolean interceptorClose();

    void setBackListener(@NotNull View.OnClickListener r1);

    void setWebWindowCallBack(@NotNull IWebWindowCallBack r1);

    void showTitleBar(boolean r1);
}
