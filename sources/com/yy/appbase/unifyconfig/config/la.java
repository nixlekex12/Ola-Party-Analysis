package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class la extends com.yy.appbase.unifyconfig.config.a {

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

    public la() {
    }

    public final int a() {
        return getIntValue("line", 1);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.ROOM_GAME_MATCH_FLOAT_BUTTON_ENABLE_LINE;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        parseIntValueToKeysAndValues(com.yy.base.utils.json.a.f(r3), "line", 1);
    }
}
