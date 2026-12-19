package com.hiyo.webviewx;

import android.webkit.WebView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface a {

    /* JADX INFO: renamed from: com.hiyo.webviewx.a$a, reason: collision with other inner class name */
    @Metadata
    public interface InterfaceC0517a {
        void a(@NotNull WebView r1);
    }

    boolean isDestroy();

    boolean isReused();

    void setWebViewCrashListener(@Nullable InterfaceC0517a r1);
}
