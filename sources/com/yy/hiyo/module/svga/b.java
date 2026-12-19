package com.yy.hiyo.module.svga;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.svga.SvgaLoaderConfig;
import com.yy.framework.core.ui.svga.SvgaLoaderInner;
import com.yy.framework.core.ui.svga.e;
import com.yy.framework.core.ui.svga.k;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @NotNull
    public static final a a = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.module.svga.b$a$a, reason: collision with other inner class name */
        public static final class C2159a implements e {
            C2159a() {
            }

            @Override // com.yy.framework.core.ui.svga.e
            public void a(@NotNull String r1, int r2) {
                Intrinsics.checkNotNullParameter(r1, "requestUrl");
            }

            @Override // com.yy.framework.core.ui.svga.e
            public void b(@NotNull String r2, boolean r3, long r4, int r6, int r7, boolean r8) {
                Intrinsics.checkNotNullParameter(r2, "requestUrl");
                HashMap r5 = new HashMap();
                r5.put("loadTag", String.valueOf(r6));
                r5.put("resType", String.valueOf(r7));
                String r9 = "1";
                if (r8 == false) goto L5;
                Object r10 = "1";
            L6:
                r5.put("isDulRequest", r10);
                if (r3 == false) goto L9;
                r9 = "0";
            L9:
                i.J("svgaLoader", r4, r9, r5);
                return;
            L5:
                r10 = "0";
                goto L6
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.module.svga.b$a$b, reason: collision with other inner class name */
        public static final class C2160b implements k {
            C2160b() {
            }

            @Override // com.yy.framework.core.ui.svga.k
            public void a(@NotNull String r4, int r5) {
                Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
                StatisContent r0 = new StatisContent();
                r0.h("act", "hagoperf");
                r0.h("perftype", "SvgaLoader");
                r0.f("ifield", r5);
                r0.h("sfield", r4);
                i.M(r0);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ void a() {
            d();
        }

        private static final void d() {
            String r0 = d1.p("svga_loader_config", "");
            if (r0 != null) goto L5;
        L8:
            boolean r3 = true;
        L9:
            if (r3 == false) goto L11;
            SvgaLoaderConfig r1 = new SvgaLoaderConfig(false, false, false, false, false, 0, 0, 0, 255, null);
        L13:
            if (g.a() != 1) goto L15;
            r1.h(false);
        L15:
            com.yy.framework.core.ui.svga.i.v(r1);
            return;
        L11:
            r1 = (SvgaLoaderConfig) com.yy.base.utils.json.a.l(r0, SvgaLoaderConfig.class);
            goto L13
        L5:
            if (r0.length() == 0) goto L8;
            r3 = false;
            goto L9
        }

        public final void b() {
            SvgaLoaderInner.a.k();
        }

        public final void c() {
            com.yy.framework.core.ui.svga.i.t(new C2159a());
            com.yy.framework.core.ui.svga.i.u(new C2160b());
            u.q(new com.yy.hiyo.module.svga.a());
        }
    }

    static {
        a = new a(null);
    }
}
