package com.vungle.ads.internal.downloader;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface Downloader {

    @Metadata
    @Retention(RetentionPolicy.RUNTIME)
    public @interface NetworkType {

        @NotNull
        public static final a Companion = null;

        @Metadata
        public static final class a {
            static final /* synthetic */ a $$INSTANCE = null;
            private static int ANY;
            private static int CELLULAR;
            private static int WIFI;

            static {
                $$INSTANCE = new a();
                CELLULAR = 1;
                WIFI = 2;
                ANY = 1 | 2;
            }

            private a() {
            }

            public final int getANY() {
                return ANY;
            }

            public final int getCELLULAR() {
                return CELLULAR;
            }

            public final int getWIFI() {
                return WIFI;
            }

            public final void setANY(int r1) {
                ANY = r1;
            }

            public final void setCELLULAR(int r1) {
                CELLULAR = r1;
            }

            public final void setWIFI(int r1) {
                WIFI = r1;
            }
        }

        static {
            Companion = a.$$INSTANCE;
        }
    }

    @Metadata
    public static final class RequestException extends Exception {
        public RequestException(@Nullable String r1) {
            super(r1);
        }
    }

    void cancel(@Nullable DownloadRequest r1);

    void cancelAll();

    void download(@Nullable DownloadRequest r1, @Nullable AssetDownloadListener r2);
}
