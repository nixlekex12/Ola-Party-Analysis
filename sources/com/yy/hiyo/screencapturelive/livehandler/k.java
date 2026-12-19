package com.yy.hiyo.screencapturelive.livehandler;

import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.screenlive.base.AnchorLiveHandler;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class k {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final com.yy.hiyo.screenlive.base.f a(boolean r2, @NotNull BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r3) {
            Intrinsics.checkNotNullParameter(r3, "presenter");
            if (r2 == false) goto L6;
            return new AnchorLiveHandler(new m(r3));
        L6:
            return new com.yy.hiyo.screenlive.base.b(new n(r3));
        }
    }

    static {
        a = new a(null);
    }
}
