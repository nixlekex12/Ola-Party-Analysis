package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ExternalPackConfig extends a {

    @Nullable
    private List<Config> a;

    @Keep
    public static final class Config {
        private final int buildCode;

        @NotNull
        private final String deadline;

        @NotNull
        private final String version;

        public Config() {
            this.buildCode = -1;
            this.version = "";
            this.deadline = "";
        }

        public final int getBuildCode() {
            return this.buildCode;
        }

        @NotNull
        public final String getDeadline() {
            return this.deadline;
        }

        @NotNull
        public final String getVersion() {
            return this.version;
        }
    }

    public ExternalPackConfig() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.EXTERNAL_PACKAGE;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (com.yy.base.utils.g.e() == false) goto L10;
        com.yy.base.logger.m.l("ExternalPackConfig", String.valueOf(r4), new Object[0]);
    L10:
        this.a = com.yy.base.utils.json.a.i(r4, Config.class);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.e("ExternalPackConfig", e);
    }
}
