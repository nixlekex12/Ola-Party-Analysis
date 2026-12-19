package com.yy.hiyo.app.web.util;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.logger.m;
import com.yy.hiyo.app.web.preload.c;
import com.yy.hiyo.game.base.config.WebPreloadConfig;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    public static final a a = null;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final String b(String r4, String r5) {
            if (h.P(r4, r5, false, 2, null) == false) goto L6;
            String r2 = r4.substring(r5.length());
            Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).substring(startIndex)");
            return r2;
        L6:
            return null;
        }

        @Nullable
        public final com.yy.hiyo.app.web.util.a a(@Nullable String r10) {
            if (r10 != null) goto L5;
            return null;
        L5:
            String[] r11 = (String[]) new Regex("\\?").split(r10, 2).toArray(new String[0]);
            if (r11 != null) goto L8;
        L46:
            m.d("WebProjectUtil", "url fomat error1", new Object[0]);
            return null;
        L8:
            if (r11.length != 0) goto L10;
            boolean r4 = true;
        L11:
            if (r4 == true) goto L46;
            String[] r12 = (String[]) new Regex("#").split(r11[0], 2).toArray(new String[0]);
            if (r12 != null) goto L16;
        L44:
            m.d("WebProjectUtil", "url fomat error1.2", new Object[0]);
            return null;
        L16:
            if (r12.length != 0) goto L18;
            boolean r5 = true;
        L19:
            if (r5 == true) goto L44;
            String r13 = r12[0];
            com.yy.hiyo.app.web.util.a r6 = new com.yy.hiyo.app.web.util.a();
            r6.e(r13);
            com.yy.appbase.unifyconfig.config.a r7 = UnifyConfig.INSTANCE.getConfigData(BssCode.WEB_PRELOAD_CONFIG);
            if ((r7 instanceof WebPreloadConfig) == false) goto L29;
            Iterator<String> r8 = ((WebPreloadConfig) r7).getPreloadConfig().iterator();
            String r9 = null;
        L25:
            if (r8.hasNext() == false) goto L30;
            String r14 = r8.next();
            if (r9 != null) goto L30;
            r9 = b(r13, r14);
        L30:
            if (r9 == null) goto L32;
            String[] r15 = (String[]) new Regex("/").split(r9, 2).toArray(new String[0]);
            if (r15 != null) goto L38;
        L42:
            m.d("WebProjectUtil", "url fomat error2", new Object[0]);
            return null;
        L38:
            if (r15.length != 2) goto L42;
            r6.c(r15[0]);
            r6.d(r15[1]);
            return r6;
        L32:
            if (c.a() == false) goto L34;
            m.l("WebProjectUtil", "url not in whitelist!", new Object[0]);
        L34:
            return null;
        L29:
            r9 = null;
            goto L30
        L18:
            r5 = false;
            goto L19
        L10:
            r4 = false;
            goto L11
        }
    }

    static {
        a = new a(null);
    }
}
