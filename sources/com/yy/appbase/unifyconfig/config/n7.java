package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class n7 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private o7 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final List<String> a(int r7) {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.MATCH_MASK_IM_INPUT_CONFIG);
            if ((r0 instanceof n7) == false) goto L26;
            n7 r1 = (n7) r0;
            if (r1.a() == null) goto L24;
            o7 r2 = r1.a();
            Intrinsics.e(r2);
            int r3 = r2.a().size();
            o7 r4 = r1.a();
            Intrinsics.e(r4);
            if (r3 > r4.b()) goto L10;
            o7 r8 = r1.a();
            Intrinsics.e(r8);
            return r8.a();
        L10:
            o7 r5 = r1.a();
            Intrinsics.e(r5);
            if (r5.a().isEmpty() == true) goto L13;
            if (r7 != 0) goto L16;
            o7 r6 = r1.a();
            Intrinsics.e(r6);
            Collections.shuffle(r6.a());
        L16:
            ArrayList r9 = new ArrayList();
            o7 r10 = r1.a();
            Intrinsics.e(r10);
            int r11 = r10.b() * r7;
            o7 r12 = r1.a();
            Intrinsics.e(r12);
            int r13 = r11 % r12.a().size();
            o7 r14 = r1.a();
            Intrinsics.e(r14);
            int r15 = r14.b();
            int r16 = 0;
        L17:
            if (r16 >= r15) goto L22;
            o7 r17 = r1.a();
            Intrinsics.e(r17);
            if (r13 < r17.a().size()) goto L21;
            r13 = 0;
        L21:
            o7 r18 = r1.a();
            Intrinsics.e(r18);
            r9.add(r18.a().get(r13));
            r13 = r13 + 1;
            r16 = r16 + 1;
            goto L17
        L22:
            return r9;
        L13:
            return kotlin.collections.r.m();
        L24:
            return kotlin.collections.r.m();
        L26:
            return kotlin.collections.r.m();
        }
    }

    static {
        b = new a(null);
    }

    public n7() {
    }

    @Nullable
    public final o7 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.MATCH_MASK_IM_INPUT_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        this.a = (o7) com.yy.base.utils.json.a.j(r5, o7.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("MatchMaskImInputConfig", "MatchMaskImInputConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l("MatchMaskImInputConfig", "MatchMaskImInputConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("MatchMaskImInputConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r3 = false;
        goto L9
    }
}
