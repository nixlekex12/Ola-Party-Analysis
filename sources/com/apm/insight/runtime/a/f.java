package com.apm.insight.runtime.a;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class f {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile f a;
    private Context b;
    private Map<CrashType, c> c;
    private b d;
    private d e;

    /* JADX INFO: renamed from: com.apm.insight.runtime.a.f$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[CrashType.values().length];
            a = r0;
            r0[CrashType.JAVA.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L20:
            a[CrashType.LAUNCH.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L24:
            a[CrashType.NATIVE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L34:
            a[CrashType.ANR.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L22:
            a[CrashType.DART.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L26:
            a[CrashType.CUSTOM_JAVA.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L28:
            a[CrashType.BLOCK.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L30:
            a[CrashType.ENSURE.ordinal()] = 8;     // Catch: NoSuchFieldError -> L19
            return;
        }
    }

    private f(@NonNull Context r3) {
        this.c = new HashMap();
        this.b = r3;
        this.d = b.d();     // Catch: Throwable -> L5
        this.e = new d(this.b);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
    }

    @Nullable
    private c a(CrashType r5) {
        c r0 = this.c.get(r5);
        if (r0 == null) goto L6;
        return r0;
    L6:
        switch(AnonymousClass1.a[r5.ordinal()]) {
            case 1: goto L15;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L12;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            case 8: goto L8;
            default: goto L16;
        };
    L8:
        r0 = new i(this.b, this.d, this.e);
        goto L16
    L9:
        r0 = new e(this.b, this.d, this.e);
        goto L16
    L10:
        r0 = new g(this.b, this.d, this.e);
        goto L16
    L11:
        r0 = new h(this.b, this.d, this.e);
        goto L16
    L12:
        r0 = new a(this.b, this.d, this.e);
        goto L16
    L13:
        r0 = new l(this.b, this.d, this.e);
        goto L16
    L14:
        r0 = new k(this.b, this.d, this.e);
        goto L16
    L15:
        r0 = new j(this.b, this.d, this.e);
    L16:
        if (r0 == null) goto L18;
        this.c.put(r5, r0);
    L18:
        return r0;
    }

    public static f a() {
        if (a != null) goto L10;
        Context r0 = com.apm.insight.i.g();
        if (r0 == null) goto L8;
        a = new f(r0);
        goto L10
    L8:
        throw new IllegalArgumentException("NpthBus not init");
    L10:
        return a;
    }

    public com.apm.insight.entity.a a(CrashType r3, com.apm.insight.entity.a r4) {
        if (r3 != null) goto L4;
        return r4;
    L4:
        c r5 = a(r3);
        if (r5 != null) goto L7;
        return r4;
    L7:
        return r5.a(r4, null, false);
    }

    public com.apm.insight.entity.a a(CrashType r1, com.apm.insight.entity.a r2, @Nullable c.a r3, boolean r4) {
        if (r1 != null) goto L4;
        return r2;
    L4:
        c r5 = a(r1);
        if (r5 != null) goto L7;
        return r2;
    L7:
        return r5.a(r2, r3, r4);
    }

    public com.apm.insight.entity.a a(List<com.apm.insight.entity.a> r4, JSONArray r5) {
        if (r4 != null) goto L4;
        return null;
    L4:
        if (r4.isEmpty() == true) goto L15;
        com.apm.insight.entity.a r0 = new com.apm.insight.entity.a();
        JSONArray r1 = new JSONArray();
        Iterator<com.apm.insight.entity.a> r6 = r4.iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        r1.put(r6.next().h());
        goto L8
    L10:
        r0.a(RemoteMessageConst.DATA, r1);
        r0.a("all_data", r5);
        Header r7 = Header.a(this.b);
        Header.a(r7);
        r7.c();
        r7.d();
        r7.e();
        Header.b(r7);
        r0.a(r7);
        return r0;
    L15:
        return null;
    }
}
