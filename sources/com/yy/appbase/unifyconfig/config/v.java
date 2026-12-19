package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class v extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;
    private volatile int a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public v() {
    }

    public final int a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.COUNT_OF_ARCHIVING_STRANGER_SESSION;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        String r3 = com.yy.base.utils.json.a.c(r2, "archive_more_than_count");
        if (r3 == null) goto L9;
        Integer r4 = kotlin.text.h.n(r3);
        if (r4 == null) goto L9;
        int r5 = r4.intValue();
    L10:
        this.a = r5;
        return;
    L9:
        r5 = 0;
        goto L10
    }
}
