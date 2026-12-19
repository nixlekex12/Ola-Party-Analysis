package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class w extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private x a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final List<String> a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.ASSIST_GAME_AUTO_DOWNLOAD_CONFIG);
            if ((r0 instanceof w) == false) goto L11;
            x r1 = ((w) r0).a();
            if (r1 == null) goto L9;
            List<String> r2 = r1.a();
            if (r2 == null) goto L9;
            return r2;
        L9:
            return new ArrayList();
        L11:
            return new ArrayList();
        }
    }

    static {
        b = new a(null);
    }

    public w() {
    }

    @Nullable
    public final x a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.ASSIST_GAME_AUTO_DOWNLOAD_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        this.a = (x) com.yy.base.utils.json.a.j(r5, x.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("AssistGameAutoDownloadConfig", "parseConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l("AssistGameAutoDownloadConfig", "parseConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("AssistGameAutoDownloadConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r3 = false;
        goto L9
    }
}
