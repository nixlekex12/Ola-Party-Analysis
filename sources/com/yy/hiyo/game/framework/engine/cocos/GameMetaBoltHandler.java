package com.yy.hiyo.game.framework.engine.cocos;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public final class GameMetaBoltHandler implements com.yy.hiyo.game.utils.c.b {

    @NotNull
    public static final a Companion = null;

    @NotNull
    public static final String TAG = "GameMetaBoltHandler";

    @NotNull
    private String handlerId;

    @Nullable
    private com.yy.hiyo.game.utils.c.InterfaceC1871c mProxy;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.hiyo.sepservice.message.c {
        final /* synthetic */ GameMetaBoltHandler a;

        b(GameMetaBoltHandler r1) {
            this.a = r1;
        }
    }

    static {
        Companion = new a(null);
    }

    public GameMetaBoltHandler() {
        this.handlerId = "";
    }

    @NotNull
    public final String getHandlerId() {
        return this.handlerId;
    }

    @Nullable
    public final com.yy.hiyo.game.utils.c.InterfaceC1871c getMProxy() {
        return this.mProxy;
    }

    @Override // com.yy.hiyo.game.utils.c.b
    public void initHandler(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "handlerId");
        this.handlerId = r3;
        com.hiyo.sepservice.message.a.a.b(r3, new b(this));
    }

    public final void setHandlerId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.handlerId = r2;
    }

    public final void setMProxy(@Nullable com.yy.hiyo.game.utils.c.InterfaceC1871c r1) {
        this.mProxy = r1;
    }

    @Override // com.yy.hiyo.game.utils.c.b
    public void setMetaBoltProxy(@Nullable com.yy.hiyo.game.utils.c.InterfaceC1871c r1) {
        this.mProxy = r1;
    }
}
