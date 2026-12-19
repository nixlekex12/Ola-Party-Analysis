package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b6 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private c6 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.IM_DRAG_GUIDE_CONFIG);
            if ((r0 instanceof b6) == false) goto L8;
            c6 r1 = ((b6) r0).a();
            if (r1 != null) goto L7;
            return 4;
        L7:
            return r1.a();
        L8:
            return 4;
        }
    }

    static {
        b = new a(null);
    }

    public b6() {
    }

    @Nullable
    public final c6 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.IM_DRAG_GUIDE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 != null) goto L14;
        return;
    L14:
        this.a = (c6) com.yy.base.utils.json.a.j(r4, c6.class);     // Catch: Exception -> L11
        StringBuilder r5 = new StringBuilder();     // Catch: Exception -> L11
        r5.append("parseConfig minTabCount = ");     // Catch: Exception -> L11
        c6 r2 = this.a;     // Catch: Exception -> L11
        if (r2 == null) goto L8;
        Integer r3 = Integer.valueOf(r2.a());     // Catch: Exception -> L11
    L9:
        r5.append(r3);     // Catch: Exception -> L11
        com.yy.base.logger.m.l("IMDragGuideConfig", r5.toString(), new Object[0]);     // Catch: Exception -> L11
        return;
    L8:
        r3 = null;
    L11:
        e = move-exception;
        com.yy.base.logger.m.w("IMDragGuideConfig", e.toString(), new Object[0]);
    }
}
