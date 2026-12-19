package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class j4 extends com.yy.appbase.unifyconfig.config.a {

    @Nullable
    private List<GameGroupThemeMapData> a;

    public static final class a extends com.google.gson.reflect.a<List<? extends GameGroupThemeMapData>> {
        a() {
        }
    }

    public j4() {
    }

    @Nullable
    public final List<GameGroupThemeMapData> a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GAME_GROUP_THEME_MAP;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        return;
    L11:
        List<GameGroupThemeMapData> r4 = (List) com.yy.base.utils.json.a.k(r3, new a().getType());
        this.a = r4;
        com.yy.base.logger.m.l("GameGroupThemeMapConfig", String.valueOf(r4), new Object[0]);
        return;
    L5:
        if (kotlin.text.h.C(r3) == true) goto L8;
        r1 = false;
        goto L9
    }
}
