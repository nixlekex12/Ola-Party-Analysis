package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b9 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;
    private int a;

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

    public b9() {
        this.a = 5;
    }

    public final int a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.POST_VIDEO_DETAIL_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 == null) goto L11;
        this.a = com.yy.base.utils.json.a.f(r4).optInt("max_next_single", 5);     // Catch: Exception -> L6
        com.yy.base.logger.m.b("PostVideoDetailConfig", "maxNextSingle = " + this.a, new Object[0]);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.e("PostVideoDetailConfig", e);
        Unit r5 = Unit.a;
        return;
    }
}
