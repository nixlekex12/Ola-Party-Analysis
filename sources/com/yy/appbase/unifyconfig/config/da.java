package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class da extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private ea a;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a(@NotNull ResPersistUtils.Dir r7) {
            Intrinsics.checkNotNullParameter(r7, "dir");
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RES_PERSIST_CONFIG);
            if ((r0 instanceof da) == false) goto L19;
            da r1 = (da) r0;
            ea r2 = r1.a();
            if (r2 == null) goto L16;
            List<fa> r3 = r2.a();
            if (r3 == null) goto L16;
            Iterator<T> r4 = r3.iterator();
        L10:
            if (r4.hasNext() == false) goto L16;
            fa r5 = (fa) r4.next();
            if (com.yy.base.utils.p1.k(r5.a(), r7.getDir()) == false) goto L10;
            int r8 = r5.b();
        L15:
            return r8 * 3600000;
        L16:
            ea r9 = r1.a();
            if (r9 == null) goto L24;
            r8 = r9.h();
            goto L15
        L24:
            return 0;
        L19:
            return 0;
        }

        public final int b(@NotNull ResPersistUtils.Dir r5) {
            Intrinsics.checkNotNullParameter(r5, "dir");
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RES_PERSIST_CONFIG);
            if ((r0 instanceof da) == false) goto L15;
            ea r1 = ((da) r0).a();
            if (r1 == null) goto L20;
            List<fa> r2 = r1.b();
            if (r2 == null) goto L21;
            Iterator<T> r3 = r2.iterator();
        L10:
            if (r3.hasNext() == false) goto L22;
            fa r4 = (fa) r3.next();
            if (com.yy.base.utils.p1.k(r4.a(), r5.getDir()) == false) goto L10;
            return r4.b();
        L22:
            return 0;
        L21:
            return 0;
        L20:
            return 0;
        L15:
            return 0;
        }

        public final int c() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RES_PERSIST_CONFIG);
            if ((r0 instanceof da) == false) goto L9;
            ea r1 = ((da) r0).a();
            if (r1 != null) goto L11;
            return 0;
        L11:
            return r1.c();
        L9:
            return 50;
        }

        public final boolean d() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RES_PERSIST_CONFIG);
            if ((r0 instanceof da) == false) goto L8;
            ea r1 = ((da) r0).a();
            if (r1 != null) goto L7;
            return false;
        L7:
            return r1.i();
        L8:
            return false;
        }
    }

    static {
        b = new a(null);
    }

    public da() {
    }

    @Nullable
    public final ea a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.RES_PERSIST_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        this.a = (ea) com.yy.base.utils.json.a.j(r5, ea.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("ResPersist", "ResPersistConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l("ResPersist", "ResPersistConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("ResPersist", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r3 = false;
        goto L9
    }
}
