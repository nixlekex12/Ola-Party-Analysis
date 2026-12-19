package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class TextureConfig extends a {

    @NotNull
    private final CopyOnWriteArrayList<ResData> a;

    @Keep
    public static final class ResData {

        @NotNull
        private String key;

        @NotNull
        private String url;

        public ResData() {
            this.key = "";
            this.url = "";
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public final void setKey(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.key = r2;
        }

        public final void setUrl(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.url = r2;
        }
    }

    public TextureConfig() {
        this.a = new CopyOnWriteArrayList();
    }

    @NotNull
    public final List<ResData> a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @Nullable
    public BssCode getBssCode() {
        return BssCode.TEXTURE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        List r3 = com.yy.base.utils.json.a.i(r2, ResData.class);
        this.a.clear();
        this.a.addAll(r3);
    }
}
