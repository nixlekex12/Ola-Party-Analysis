package com.yy.appbase.nation;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.a5;
import com.yy.appbase.unifyconfig.config.a8;
import com.yy.appbase.unifyconfig.config.y3;
import com.yy.appbase.unifyconfig.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class GlobalNationManager {

    @NotNull
    public static final GlobalNationManager a = null;
    private static boolean b;

    @NotNull
    private static final List<com.yy.base.callback.a<Boolean>> c = null;

    @NotNull
    private static final j d = null;

    @SourceDebugExtension
    public static final class a implements e<a5> {
        a() {
        }

        public void a(@Nullable a5 r3) {
            GlobalNationManager r4 = GlobalNationManager.a;
            if (GlobalNationManager.a(r4, r4.e()) == false) goto L11;
            Iterator r5 = GlobalNationManager.b().iterator();
        L6:
            if (r5.hasNext() == false) goto L8;
            ((com.yy.base.callback.a) r5.next()).onResponse(Boolean.TRUE);
            goto L6
        L8:
            GlobalNationManager.b().clear();
            UnifyConfig.INSTANCE.unregisterListener(BssCode.GLOBAL_NATION_CONFIG, this);
            return;
        }

        @Override // com.yy.appbase.unifyconfig.e
        public /* bridge */ /* synthetic */ void le(com.yy.appbase.unifyconfig.config.a r1) {
            a((a5) r1);
        }
    }

    static {
        a = new GlobalNationManager();
        c = new ArrayList();
        d = k.b(GlobalNationManager$data$2.INSTANCE);
    }

    private GlobalNationManager() {
    }

    public static final /* synthetic */ boolean a(GlobalNationManager r0, Map r1) {
        return r0.d(r1);
    }

    public static final /* synthetic */ List b() {
        return c;
    }

    public static final /* synthetic */ void c(GlobalNationManager r0) {
        r0.n();
    }

    private final boolean d(Map<String, com.yy.appbase.nation.a> r13) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GLOBAL_NATION_CONFIG);
        if ((r0 instanceof a5) == false) goto L5;
        a5 r1 = (a5) r0;
    L6:
        if (r1 != null) goto L9;
        return false;
    L9:
        b = true;
        Iterator<Map.Entry<String, a8>> r2 = r1.a().entrySet().iterator();
    L11:
        if (r2.hasNext() == false) goto L37;
        Map.Entry<String, a8> r3 = r2.next();
        String r4 = r3.getKey();
        a8 r5 = r3.getValue();
        LinkedHashMap r9 = new LinkedHashMap();
        Map<String, String> r6 = r5.b();
        if (r6 == null) goto L18;
        Iterator<Map.Entry<String, String>> r7 = r6.entrySet().iterator();
    L16:
        if (r7.hasNext() == false) goto L18;
        Map.Entry<String, String> r8 = r7.next();
        String r10 = r8.getKey();
        String r11 = r8.getValue();
        String r12 = r10.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r12, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        r9.put(r12, r11);
    L18:
        Locale r14 = Locale.ROOT;
        String r15 = r4.toUpperCase(r14);
        Intrinsics.checkNotNullExpressionValue(r15, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String r16 = r4.toUpperCase(r14);
        Intrinsics.checkNotNullExpressionValue(r16, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String r17 = r5.c();
        if (r17 != null) goto L21;
        String r18 = "";
    L22:
        String r19 = r5.a();
        if (r19 == null) goto L28;
        String r20 = h.f1(r19).toString();
        if (r20 == null) goto L28;
        String r21 = r20;
    L29:
        String r22 = r5.d();
        if (r22 == null) goto L35;
        String r23 = h.f1(r22).toString();
        if (r23 == null) goto L35;
        String r24 = r23;
    L36:
        r13.put(r15, new com.yy.appbase.nation.a(r16, r18, r21, r24, r9));
    L35:
        r24 = "";
    L28:
        r21 = "";
        goto L29
    L21:
        r18 = r17;
        goto L22
    L37:
        return true;
    L5:
        r1 = null;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.yy.appbase.nation.a h(GlobalNationManager r0, String r1, com.yy.base.callback.a r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = null;
    L6:
        return r0.g(r1, r2);
    }

    private final void n() {
        UnifyConfig.INSTANCE.registerListener(BssCode.GLOBAL_NATION_CONFIG, new a());
    }

    @NotNull
    public final Map<String, com.yy.appbase.nation.a> e() {
        return (Map) d.getValue();
    }

    @Nullable
    public final String f(@Nullable String r3) {
        if (r3 != null) goto L5;
        return "";
    L5:
        Map<String, com.yy.appbase.nation.a> r0 = e();
        String r4 = r3.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        com.yy.appbase.nation.a r5 = r0.get(r4);
        if (r5 != null) goto L10;
        return null;
    L10:
        return r5.b();
    }

    @Nullable
    public final com.yy.appbase.nation.a g(@NotNull String r2, @Nullable com.yy.base.callback.a<Boolean> r3) {
        Intrinsics.checkNotNullParameter(r2, "code");
        if (b == true) goto L6;
        if (r3 == null) goto L6;
        c.add(r3);
    L6:
        Map<String, com.yy.appbase.nation.a> r4 = e();
        String r5 = r2.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return r4.get(r5);
    }

    @NotNull
    public final List<com.yy.appbase.nation.a> i(@NotNull List<String> r6) {
        Intrinsics.checkNotNullParameter(r6, "codes");
        ArrayList r0 = new ArrayList();
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L8;
        String r1 = (String) r7.next();
        com.yy.appbase.nation.a r2 = h(a, r1, null, 2, null);
        if (r2 == null) goto L4;
        r0.add(r2);
        goto L4
    L8:
        return r0;
    }

    @Nullable
    public final String j(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "code");
        Map<String, com.yy.appbase.nation.a> r0 = e();
        String r4 = r3.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        com.yy.appbase.nation.a r5 = r0.get(r4);
        if (r5 != null) goto L7;
        return null;
    L7:
        return r5.d();
    }

    public final boolean k() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.FLAG_SWITCH_CONFIG);
        if ((r0 instanceof y3) == false) goto L5;
        y3 r1 = (y3) r0;
    L6:
        if (r1 != null) goto L10;
        return false;
    L10:
        return r1.b();
    L5:
        r1 = null;
        goto L6
    }

    public final boolean l() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.FLAG_SWITCH_CONFIG);
        if ((r0 instanceof y3) == false) goto L5;
        y3 r1 = (y3) r0;
    L6:
        if (r1 != null) goto L10;
        return false;
    L10:
        return r1.a();
    L5:
        r1 = null;
        goto L6
    }

    public final boolean m() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.FLAG_SWITCH_CONFIG);
        if ((r0 instanceof y3) == false) goto L5;
        y3 r1 = (y3) r0;
    L6:
        if (r1 != null) goto L10;
        return false;
    L10:
        return r1.c();
    L5:
        r1 = null;
        goto L6
    }
}
