package com.yy.hiyo.channel.plugins.cloudgame;

import android.view.View;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class CloudGameLikePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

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

    public CloudGameLikePresenter() {
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L6;
        com.yy.base.logger.m.d("CloudGameLikePresenter", "setContainer container type error", new Object[0]);
        return;
    L6:
        ((YYPlaceHolderView) r4).c(new b(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), getChannel()));
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("60133308").p("function_id", "Cloud_game_like_show").p("uid", String.valueOf(com.yy.appbase.account.b.n()));
        int r0 = getChannel().R2().yf().mode;
        if (r0 != 1) goto L9;
    L14:
        String r1 = "3";
    L15:
        com.yy.yylite.commonbase.hiido.a r6 = r5.p("scence", r1).p("roomid", getChannel().e());
        String r2 = getChannel().R2().yf().getPluginId();
        if (r2 != null) goto L18;
        r2 = "";
    L18:
        com.yy.yylite.commonbase.hiido.i.O(r6.p("game_type", r2));
        return;
    L9:
        if (r0 != 14) goto L11;
        r1 = "1";
        goto L15
    L11:
        if (r0 == 15) goto L14;
        r1 = "2";
        goto L15
    }
}
