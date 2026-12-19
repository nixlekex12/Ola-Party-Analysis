package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f5 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private GroupToolsPlugInConfigData a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public f5() {
    }

    @Nullable
    public final List<GroupToolsPlugIn> a() {
        GroupToolsPlugInConfigData r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getGroupToolsPlugins();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GROUP_TOOLS_PLUG_IN;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 == null) goto L10;
        this.a = (GroupToolsPlugInConfigData) com.yy.base.utils.json.a.j(r3, GroupToolsPlugInConfigData.class);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.d("GroupToolsPlugInConfig", "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
        return;
    }
}
