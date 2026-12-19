package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.utils.SystemUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class l3 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private m3 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r4v13 */
        /* JADX WARN: Type inference failed for: r4v2, types: [com.yy.appbase.unifyconfig.config.n3] */
        /* JADX WARN: Type inference failed for: r4v3 */
        @NotNull
        public final String a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.DIY_GIFT_CONTENT);
            if ((r0 instanceof l3) == false) goto L37;
            String r1 = SystemUtils.f();
            l3 r2 = (l3) r0;
            m3 r3 = r2.a();
            Object r4 = null;
            if (r3 == null) goto L16;
            List<n3> r5 = r3.a();
            if (r5 == null) goto L16;
            Iterator r6 = r5.iterator();
        L10:
            if (r6.hasNext() == false) goto L14;
            Object r7 = r6.next();
            if (com.yy.base.utils.p1.k(((n3) r7).a(), r1) == false) goto L10;
        L15:
            ?? r8 = (n3) r7;
        L17:
            if (r8 != 0) goto L30;
            m3 r9 = r2.a();
            if (r9 == null) goto L29;
            List<n3> r10 = r9.a();
            if (r10 == null) goto L29;
            Iterator r11 = r10.iterator();
        L24:
            if (r11.hasNext() == false) goto L28;
            Object r12 = r11.next();
            n3 r13 = (n3) r12;
            if (com.yy.base.utils.p1.k("en", r1) == false) goto L24;
            r4 = r12;
        L28:
            r4 = (n3) r4;
        L29:
            r8 = r4;
        L30:
            if (r8 == 0) goto L45;
            List<String> r14 = r8.b();
            if (r14 != null) goto L34;
            return "";
        L34:
            if ((!r14.isEmpty()) == true) goto L36;
            return "";
        L36:
            return r14.get(new Random().nextInt(r14.size()));
        L45:
            return "";
        L14:
            r7 = null;
        L16:
            r8 = 0;
            goto L17
        L37:
            return "";
        }
    }

    static {
        b = new a(null);
    }

    public l3() {
    }

    @Nullable
    public final m3 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.DIY_GIFT_CONTENT;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        this.a = (m3) com.yy.base.utils.json.a.j(r5, m3.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("DiyGiftContent", "ResPersistConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l("DiyGiftContent", "ResPersistConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("DiyGiftContent", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r3 = false;
        goto L9
    }
}
