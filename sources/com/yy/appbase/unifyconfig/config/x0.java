package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class x0 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private final Map<String, String> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "id");
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.LANGUAGE);
            if ((r0 instanceof x0) == false) goto L5;
            x0 r1 = (x0) r0;
        L6:
            if (r1 == null) goto L10;
            String r4 = r1.b(r3);
            if (r4 == null) goto L10;
            return r4;
        L10:
            return "";
        L5:
            r1 = null;
            goto L6
        }
    }

    static {
        b = new a(null);
    }

    public x0() {
        this.a = new LinkedHashMap();
    }

    private final synchronized void a(String r5) {
        monitor-enter(this);
        List r6 = com.yy.base.utils.json.a.i(r5, BossLanguageItem.class);     // Catch: Throwable -> L14 Exception -> L16
        this.a.clear();     // Catch: Throwable -> L14 Exception -> L16
        Iterator r7 = r6.iterator();     // Catch: Throwable -> L14 Exception -> L16
    L6:
        if (r7.hasNext() == false) goto L17;
        BossLanguageItem r1 = (BossLanguageItem) r7.next();     // Catch: Throwable -> L14 Exception -> L16
        if (r1.getId().length() <= 0) goto L10;
        boolean r2 = true;
    L11:
        if (r2 == false) goto L6;
        this.a.put(r1.getId(), r1.getValue());     // Catch: Throwable -> L14 Exception -> L16
    L10:
        r2 = false;
    L17:
        monitor-exit(this);
        return;
    L16:
        com.yy.base.logger.m.l("BossLanguage", "parse boss language error", new Object[0]);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final synchronized String b(@NotNull String r2) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "id");     // Catch: Throwable -> L8
        String r3 = this.a.get(r2);     // Catch: Throwable -> L8
        if (r3 != null) goto L6;
        r3 = "";
    L6:
        monitor-exit(this);
        return r3;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.LANGUAGE;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        a(r1);
    }
}
