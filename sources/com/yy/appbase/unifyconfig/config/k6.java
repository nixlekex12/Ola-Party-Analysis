package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class k6 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public k6() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.IM_MORE_OPTION;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        r2 = "\n{\n    \"showMoreOption\": 0\n}\n    ";
    L6:
        parseBoolValueToKeysAndValues(com.yy.base.utils.json.a.f(r2), "showMoreOption");
        return;
    L5:
        Intrinsics.e(r2);
        goto L6
    }
}
