package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements com.yy.hiyo.channel.plugins.voiceroom.common.game.c {

    @NotNull
    public static final C1669a b = null;

    @NotNull
    private final com.yy.hiyo.channel.base.service.j a;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.a$a, reason: collision with other inner class name */
    public static final class C1669a {
        private C1669a() {
        }

        public /* synthetic */ C1669a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new C1669a(null);
    }

    public a(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        this.a = r2;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.game.c
    public void a(@Nullable String r2, @Nullable com.yy.hiyo.channel.plugins.voiceroom.common.game.a r3) {
        com.yy.base.logger.m.d("EmptyPrepareService", "isSupportGame do nothing", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.game.c
    public boolean b() {
        com.yy.base.logger.m.d("EmptyPrepareService", "do nothing", new Object[0]);
        return true;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.game.c
    public void changeReady(boolean r2, @Nullable com.yy.base.callback.a<Boolean> r3) {
        com.yy.base.logger.m.d("EmptyPrepareService", "changeReady, do nothing", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.game.c
    public /* synthetic */ void onDestroy() {
        com.yy.hiyo.channel.plugins.voiceroom.common.game.b.a(this);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.game.c
    public void startPlay(@Nullable com.yy.base.callback.a<Boolean> r3) {
        com.yy.base.logger.m.d("EmptyPrepareService", "startPlay, do nothing", new Object[0]);
    }
}
