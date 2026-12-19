package com.yy.hiyo.channel.plugins.cloudgame;

import android.view.View;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class CloudGameQuickGiftPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a h = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public CloudGameQuickGiftPresenter() {
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r6) {
        Intrinsics.checkNotNullParameter(r6, "container");
        if ((r6 instanceof YYPlaceHolderView) == true) goto L6;
        com.yy.base.logger.m.d("CloudGameQuickGiftPresenter", "setContainer container type error", new Object[0]);
        return;
    L6:
        com.yy.appbase.abtest.i r0 = com.yy.appbase.abtest.newab.d.x0.getTest();
        com.yy.base.logger.m.l("CloudGameQuickGiftPresenter", "setContainer abValue: " + r0, new Object[0]);
        if (Intrinsics.c(r0, com.yy.appbase.abtest.newab.a.f) == false) goto L10;
        ((YYPlaceHolderView) r6).c(new x(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), getChannel()));
        return;
    }
}
