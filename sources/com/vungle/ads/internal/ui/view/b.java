package com.vungle.ads.internal.ui.view;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import com.vungle.ads.internal.omsdk.e;
import kotlin.Metadata;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface b {

    @Metadata
    public interface a {
        boolean processCommand(@NotNull String r1, @NotNull JsonObject r2);
    }

    /* JADX INFO: renamed from: com.vungle.ads.internal.ui.view.b$b, reason: collision with other inner class name */
    @Metadata
    public interface InterfaceC0699b {
        void onReceivedError(@NotNull String r1, boolean r2);

        void onRenderProcessUnresponsive(@Nullable WebView r1, @Nullable WebViewRenderProcess r2);

        boolean onWebRenderingProcessGone(@Nullable WebView r1, @Nullable Boolean r2);
    }

    void notifyPropertiesChange(boolean r1);

    void setAdVisibility(boolean r1);

    void setConsentStatus(boolean r1, @Nullable String r2, @Nullable String r3, @Nullable String r4, @Nullable String r5);

    void setErrorHandler(@NotNull InterfaceC0699b r1);

    void setMraidDelegate(@Nullable a r1);

    void setWebViewObserver(@Nullable e r1);
}
