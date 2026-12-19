package com.yy.hiyo.app.web.preload.config.download;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class WebIncrementConfigTwo {

    @NotNull
    private static final String CONFIG_FILE_NAME = null;

    @NotNull
    public static final a Companion = null;

    @NotNull
    private static final String TAG = null;

    @Nullable
    private static WebIncrementDownloadItems mConfig;

    @Nullable
    private static String mConfigStr;

    @Nullable
    private static Runnable mLoadConfig;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
        CONFIG_FILE_NAME = "IncrementConfig.txt";
        TAG = "Web_Preload_WebIncrementConfig";
        mConfigStr = "";
    }

    public WebIncrementConfigTwo() {
    }

    public static final /* synthetic */ String access$getCONFIG_FILE_NAME$cp() {
        return CONFIG_FILE_NAME;
    }

    public static final /* synthetic */ WebIncrementDownloadItems access$getMConfig$cp() {
        return mConfig;
    }

    public static final /* synthetic */ String access$getMConfigStr$cp() {
        return mConfigStr;
    }

    public static final /* synthetic */ Runnable access$getMLoadConfig$cp() {
        return mLoadConfig;
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return TAG;
    }

    public static final /* synthetic */ void access$setMConfig$cp(WebIncrementDownloadItems r0) {
        mConfig = r0;
    }

    public static final /* synthetic */ void access$setMConfigStr$cp(String r0) {
        mConfigStr = r0;
    }

    public static final /* synthetic */ void access$setMLoadConfig$cp(Runnable r0) {
        mLoadConfig = r0;
    }
}
