package com.yy.appbase.envsetting.uriprovider;

import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.base.utils.p1;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    private final List<a> a;

    private static final class a {

        @NotNull
        private final String a;

        @NotNull
        private final List<String> b;
        private final int c;

        public a(@NotNull String r2, @NotNull List<String> r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "region");
            Intrinsics.checkNotNullParameter(r3, "locale");
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public final int a() {
            return this.c;
        }

        @NotNull
        public final List<String> b() {
            return this.b;
        }
    }

    public b() {
        this.a = r.p(new a[]{new a("AE", r.p(new String[]{"EG", "TR", "IQ", "SA", "YE", "SY", "OM", "AE", "BH", "QA", "KW", "PK", "NG", "ET", "CG", "GA", "ZA", "KE", "GH", "IR"}), 894), new a("BR", r.p(new String[]{"BR", "AR", "CO", "MX", "PE", "VE", "CL", "EC", "BO"}), 889), new a("ID", r.e("ID"), 863), new a("IN", r.e("IN"), 875), new a("RU", r.e("RU"), 892), new a("SG", r.p(new String[]{"MY", "SG", "TH", "VN", "PH", "MM", "KH", "JP", "KR"}), 881), new a("US", r.p(new String[]{"US", "CA", "GT", "CU", "HT", "DO"}), 872)});
    }

    @NotNull
    public final String a(@Nullable String r3) {
        if (r3 == null) goto L4;
        int r4 = c(r3);
    L6:
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Product) goto L12;
        if (r4 > 0) goto L10;
        return "i-863.olaparty.com";
    L10:
        return "i-" + r4 + ".olaparty.com";
    L12:
        if (r4 == 875) goto L14;
        return "i-test-863.olaparty.com";
    L14:
        return "i-test-875.olaparty.com";
    L4:
        r4 = -1;
        goto L6
    }

    @NotNull
    public final String b(@Nullable String r3) {
        return "https://" + a(r3);
    }

    public final int c(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "code");
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        a r1 = (a) r0.next();
        Iterator<T> r2 = r1.b().iterator();
    L7:
        if (r2.hasNext() == false) goto L4;
        if (p1.n((String) r2.next(), r5) == false) goto L7;
        return r1.a();
    L12:
        return 0;
    }
}
