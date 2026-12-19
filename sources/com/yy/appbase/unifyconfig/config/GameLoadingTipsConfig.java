package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GameLoadingTipsConfig extends a {

    @Nullable
    private GameLoadingTips a;

    @DontProguardClass
    public static final class GameLoadingTips {

        @SerializedName("firstDownload")
        @NotNull
        private List<String> firstDownload;

        @SerializedName("updateDownload")
        @NotNull
        private List<String> updateDownload;

        public GameLoadingTips() {
            this.firstDownload = kotlin.collections.r.m();
            this.updateDownload = kotlin.collections.r.m();
        }

        @NotNull
        public final List<String> getFirstDownload() {
            return this.firstDownload;
        }

        @NotNull
        public final List<String> getUpdateDownload() {
            return this.updateDownload;
        }

        public final void setFirstDownload(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.firstDownload = r2;
        }

        public final void setUpdateDownload(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.updateDownload = r2;
        }
    }

    public GameLoadingTipsConfig() {
    }

    @NotNull
    public final List<String> a() {
        GameLoadingTips r0 = this.a;
        if (r0 == null) goto L7;
        List<String> r1 = r0.getFirstDownload();
        if (r1 == null) goto L7;
        return r1;
    L7:
        return kotlin.collections.r.m();
    }

    @NotNull
    public final List<String> b() {
        GameLoadingTips r0 = this.a;
        if (r0 == null) goto L7;
        List<String> r1 = r0.getUpdateDownload();
        if (r1 == null) goto L7;
        return r1;
    L7:
        return kotlin.collections.r.m();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GAME_LOADING_TIPS;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        this.a = (GameLoadingTips) com.yy.base.utils.json.a.j(r2, GameLoadingTips.class);
    }
}
