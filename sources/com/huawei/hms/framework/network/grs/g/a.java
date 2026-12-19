package com.huawei.hms.framework.network.grs.g;

import android.content.Context;
import android.net.Uri;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    protected d a;
    private final String b;
    private final c c;
    private final int d;
    private final Context e;
    private final String f;
    private final GrsBaseInfo g;
    private final com.huawei.hms.framework.network.grs.e.c h;

    /* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.g.a$a, reason: collision with other inner class name */
    private static final enum EnumC0535a extends Enum<EnumC0535a> {
        public static final EnumC0535a a = null;
        public static final EnumC0535a b = null;
        public static final EnumC0535a c = null;
        private static final /* synthetic */ EnumC0535a[] d = null;

        static {
            EnumC0535a r0 = new EnumC0535a("GRSPOST", 0);
            a = r0;
            EnumC0535a r1 = new EnumC0535a("GRSGET", 1);
            b = r1;
            EnumC0535a r3 = new EnumC0535a("GRSDEFAULT", 2);
            c = r3;
            d = new EnumC0535a[]{r0, r1, r3};
        }

        private EnumC0535a(String r1, int r2) {
            super(r1, r2);
        }

        public static EnumC0535a valueOf(String r1) {
            return (EnumC0535a) Enum.valueOf(EnumC0535a.class, r1);
        }

        public static EnumC0535a[] values() {
            return (EnumC0535a[]) d.clone();
        }
    }

    public a(String r1, int r2, c r3, Context r4, String r5, GrsBaseInfo r6, com.huawei.hms.framework.network.grs.e.c r7) {
        this.b = r1;
        this.c = r3;
        this.d = r2;
        this.e = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    private String a(String r1) {
        return Uri.parse(r1).getPath();
    }

    private EnumC0535a h() {
        if (this.b.isEmpty() == true) goto L5;
        String r0 = a(this.b);
        if (r0.contains("1.0") == false) goto L11;
        return EnumC0535a.b;
    L11:
        if (r0.contains("2.0") == false) goto L15;
        return EnumC0535a.a;
    L15:
        return EnumC0535a.c;
    L5:
        return EnumC0535a.c;
    }

    public Context a() {
        return this.e;
    }

    public c b() {
        return this.c;
    }

    public String c() {
        return this.b;
    }

    public int d() {
        return this.d;
    }

    public String e() {
        return this.f;
    }

    public com.huawei.hms.framework.network.grs.e.c f() {
        return this.h;
    }

    public Callable<d> g() {
        if (EnumC0535a.c.equals(h()) == false) goto L7;
        return null;
    L7:
        if (EnumC0535a.b.equals(h()) == false) goto L11;
        return new f(this.b, this.d, this.c, this.e, this.f, this.g);
    L11:
        return new g(this.b, this.d, this.c, this.e, this.f, this.g, this.h);
    }
}
