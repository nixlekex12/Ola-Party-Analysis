package com.yy.im.module.room.refactor.game;

import com.yy.im.chatim.IMContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class l implements com.yy.hiyo.game.service.callback.h {

    @NotNull
    public static final a d = null;

    @NotNull
    private final IMContext a;
    private final long b;

    @NotNull
    private final com.yy.im.module.room.refactor.callback.a c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public l(@NotNull IMContext r2, long r3, @NotNull com.yy.im.module.room.refactor.callback.a r5) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r5, "callback");
        this.a = r2;
        this.b = r3;
        this.c = r5;
    }
}
