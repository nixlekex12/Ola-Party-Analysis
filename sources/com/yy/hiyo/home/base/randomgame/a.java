package com.yy.hiyo.home.base.randomgame;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    private final List<String> a;

    /* JADX INFO: renamed from: com.yy.hiyo.home.base.randomgame.a$a, reason: collision with other inner class name */
    public static final class C1943a {

        @SerializedName("random_gids")
        @NotNull
        private List<String> a;

        public C1943a() {
            this.a = new ArrayList();
        }

        @NotNull
        public final List<String> a() {
            return this.a;
        }
    }

    public a() {
        this.a = new ArrayList();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.RANDOM_GAME_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        this.a.clear();
        m.l("RandomGameConfig", "configs:" + r4, new Object[0]);
        if (p1.G(r4) == false) goto L10;
        C1943a r5 = (C1943a) com.yy.base.utils.json.a.j(r4, C1943a.class);
        if (r5 != null) goto L7;
        return;
    L7:
        if (r.f(r5.a()) == true) goto L12;
        this.a.addAll(r5.a());
        return;
    L12:
        return;
    }
}
