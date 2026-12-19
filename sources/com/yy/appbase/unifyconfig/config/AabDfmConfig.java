package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class AabDfmConfig extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a a = null;

    @Nullable
    private static Data b;

    @Keep
    public static final class DFM {
        private final int maxRetry;

        @NotNull
        private final String name;

        public DFM() {
            this.name = "";
            this.maxRetry = 3;
        }

        public final int getMaxRetry() {
            return this.maxRetry;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }
    }

    @Keep
    public static final class Data {
        private final boolean cancelAABOnLeaveSoloShow;
        private final boolean catchModuleClassNotFound;

        @NotNull
        private final List<DFM> dfmList;
        private final boolean preload;
        private final boolean repairSubSoNotFound;
        private final boolean updateEnvOnLoadUnity;

        public Data() {
            this.dfmList = kotlin.collections.r.m();
            this.catchModuleClassNotFound = true;
            this.repairSubSoNotFound = true;
        }

        public final boolean getCancelAABOnLeaveSoloShow() {
            return this.cancelAABOnLeaveSoloShow;
        }

        public final boolean getCatchModuleClassNotFound() {
            return this.catchModuleClassNotFound;
        }

        @NotNull
        public final List<DFM> getDfmList() {
            return this.dfmList;
        }

        public final boolean getPreload() {
            return this.preload;
        }

        public final boolean getRepairSubSoNotFound() {
            return this.repairSubSoNotFound;
        }

        public final boolean getUpdateEnvOnLoadUnity() {
            return this.updateEnvOnLoadUnity;
        }
    }

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            Data r0 = AabDfmConfig.a();
            if (r0 != null) goto L7;
            return false;
        L7:
            return r0.getCancelAABOnLeaveSoloShow();
        }

        @JvmStatic
        public final boolean b() {
            Data r0 = AabDfmConfig.a();
            if (r0 != null) goto L7;
            return true;
        L7:
            return r0.getCatchModuleClassNotFound();
        }

        public final boolean c() {
            Data r0 = AabDfmConfig.a();
            if (r0 != null) goto L7;
            return true;
        L7:
            return r0.getRepairSubSoNotFound();
        }

        public final boolean d() {
            Data r0 = AabDfmConfig.a();
            if (r0 != null) goto L7;
            return false;
        L7:
            return r0.getUpdateEnvOnLoadUnity();
        }
    }

    static {
        a = new a(null);
    }

    public AabDfmConfig() {
    }

    public static final /* synthetic */ Data a() {
        return b;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.AAB_DFM_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
    L7:
        th = move-exception;
        com.yy.base.logger.m.c("AabDfmConfig", "parseConfig error", th, new Object[0]);
        return;
    L3:
        if (com.yy.base.utils.p1.E(r4) == false) goto L5;
        return;
    L5:
        b = (Data) com.yy.base.utils.json.a.b(r4, Data.class);     // Catch: Throwable -> L7
    }
}
