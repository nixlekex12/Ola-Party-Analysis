package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class fd extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private gd a;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final long a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VIRTUAL_ACTION_CONFIG);
            if ((r0 instanceof fd) == false) goto L8;
            gd r1 = ((fd) r0).a();
            if (r1 != null) goto L7;
            return 40;
        L7:
            return r1.d();
        L8:
            return 40;
        }

        @NotNull
        public final a7 b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VIRTUAL_ACTION_CONFIG);
            if ((r0 instanceof fd) == false) goto L11;
            gd r1 = ((fd) r0).a();
            if (r1 == null) goto L9;
            a7 r2 = r1.e();
            if (r2 == null) goto L9;
            return r2;
        L9:
            return new a7();
        L11:
            return new a7();
        }

        @Nullable
        public final com.yy.hiyo.dyres.inner.d c() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VIRTUAL_ACTION_CONFIG);
            if ((r0 instanceof fd) == false) goto L15;
            gd r1 = ((fd) r0).a();
            if (r1 == null) goto L15;
            List<q7> r2 = r1.k();
            if (r2 == null) goto L15;
            Iterator<T> r3 = r2.iterator();
        L10:
            if (r3.hasNext() == false) goto L15;
            q7 r4 = (q7) r3.next();
            if (Intrinsics.c(r4.d(), "config.json") == false) goto L10;
            return fd.b.i(r4);
        L15:
            return null;
        }

        @NotNull
        public final List<com.yy.hiyo.dyres.inner.d> d() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VIRTUAL_ACTION_CONFIG);
            if ((r0 instanceof fd) == false) goto L14;
            ArrayList r1 = new ArrayList();
            gd r2 = ((fd) r0).a();
            if (r2 == null) goto L12;
            List<q7> r3 = r2.k();
            if (r3 == null) goto L12;
            Iterator<T> r4 = r3.iterator();
        L10:
            if (r4.hasNext() == false) goto L12;
            q7 r5 = (q7) r4.next();
            r1.add(fd.b.i(r5));
        L12:
            return r1;
        L14:
            return kotlin.collections.r.m();
        }

        public final long e() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VIRTUAL_ACTION_CONFIG);
            if ((r0 instanceof fd) == false) goto L8;
            gd r1 = ((fd) r0).a();
            if (r1 != null) goto L7;
            return 67;
        L7:
            return r1.i();
        L8:
            return 67;
        }

        public final boolean f() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VIRTUAL_ACTION_CONFIG);
            if ((r0 instanceof fd) == false) goto L8;
            gd r1 = ((fd) r0).a();
            if (r1 != null) goto L7;
            return true;
        L7:
            return r1.j();
        L8:
            return true;
        }

        public final float g(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, UserInfoKS.kvo_scene);
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VIRTUAL_ACTION_CONFIG);
            if ((r0 instanceof fd) == false) goto L12;
            gd r1 = ((fd) r0).a();
            if (r1 == null) goto L13;
            Map<String, Float> r2 = r1.p();
            if (r2 == null) goto L14;
            Float r5 = r2.get(r4);
            if (r5 != null) goto L11;
            return 100.0f;
        L11:
            return r5.floatValue();
        L14:
            return 100.0f;
        L13:
            return 100.0f;
        L12:
            return 100.0f;
        }

        @NotNull
        public final ia h() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VIRTUAL_ACTION_CONFIG);
            if ((r0 instanceof fd) == false) goto L11;
            gd r1 = ((fd) r0).a();
            if (r1 == null) goto L9;
            ia r2 = r1.m();
            if (r2 == null) goto L9;
            return r2;
        L9:
            return new ia();
        L11:
            return new ia();
        }

        @NotNull
        public final com.yy.hiyo.dyres.inner.d i(@NotNull q7 r10) {
            Intrinsics.checkNotNullParameter(r10, "dr");
            return new com.yy.hiyo.dyres.inner.d(r10.a(), r10.d(), r10.b(), r10.f(), r10.c(), r10.e());
        }
    }

    static {
        b = new a(null);
    }

    public fd() {
    }

    @Nullable
    public final gd a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.VIRTUAL_ACTION_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        this.a = (gd) com.yy.base.utils.json.a.j(r5, gd.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("VirtualActionConfig", "VirtualActionConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l("VirtualActionConfig", "VirtualActionConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("VirtualActionConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r3 = false;
        goto L9
    }
}
