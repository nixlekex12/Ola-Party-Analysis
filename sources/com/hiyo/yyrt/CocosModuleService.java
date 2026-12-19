package com.hiyo.yyrt;

import android.content.res.AssetManager;
import androidx.annotation.Keep;
import com.hiyo.gamebase.log.ILogger;
import com.yy.webgame.runtime.GameLauncher;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata
public final class CocosModuleService implements com.hiyo.gamebase.d {

    @NotNull
    private static final a Companion = null;

    @Metadata
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b implements GameLauncher.ILogger {
        final /* synthetic */ ILogger a;

        b(ILogger r1) {
            this.a = r1;
        }

        @Override // com.yy.webgame.runtime.GameLauncher.ILogger
        public void onLogMessage(int r3, @Nullable String r4, @Nullable String r5) {
            ILogger r0 = this.a;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            if (r5 != null) goto L7;
            r5 = "";
        L7:
            r0.onMessage(r3, r4, r5);
        }

        @Override // com.yy.webgame.runtime.GameLauncher.ILogger
        public void onLogMessage(int r3, @Nullable String r4, @Nullable String r5, @Nullable Throwable r6) {
            ILogger r0 = this.a;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            if (r5 != null) goto L7;
            r5 = "";
        L7:
            r0.onMessage(r3, r4, r5, r6);
        }
    }

    static {
        Companion = new a(null);
        e.a();
    }

    public CocosModuleService() {
    }

    @Override // com.hiyo.gamebase.d
    @NotNull
    public com.hiyo.gamebase.launcher.a createLauncher(boolean r2) {
        return new com.hiyo.yyrt.b(r2);
    }

    @Override // com.hiyo.gamebase.d
    public void initScriptVM(@NotNull AssetManager r2) {
        Intrinsics.checkNotNullParameter(r2, "assets");
        GameLauncher.initScriptVM(r2);
    }

    @Override // com.hiyo.gamebase.d
    public void setAutoLoadRuntimeSo(boolean r1) {
        GameLauncher.setAutoLoadRuntimeSo(r1);
    }

    @Override // com.hiyo.gamebase.d
    public void setLogger(@NotNull ILogger r2) {
        Intrinsics.checkNotNullParameter(r2, "logger");
        GameLauncher.setLogger(new b(r2));
    }
}
