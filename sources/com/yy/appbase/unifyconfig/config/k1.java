package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class k1 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private l1 a;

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

    public k1() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_LIST_TOP_TAB_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        if (r1 == false) goto L18;
        com.yy.base.logger.m.d("ChannelListTopTabConfig", "configs null", new Object[0]);
        return;
    L18:
        this.a = (l1) com.yy.base.utils.json.a.j(r5, l1.class);     // Catch: Exception -> L15
        return;
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("ChannelListTopTabConfig", "parseJsonObject error, " + e.getMessage(), new Object[0]);
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r1 = false;
        goto L10
    }
}
