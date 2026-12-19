package com.yy.hiyo.channel.plugins.cloudgame;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class x extends YYLinearLayout {

    @NotNull
    private final e0 a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.cloudgame.databinding.d b;
    private boolean c;

    @SourceDebugExtension
    public static final class a implements Function1<List<? extends GiftItemInfo>, Unit> {
        final /* synthetic */ x a;

        a(x r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(List r0, x r1) {
            c(r0, r1);
        }

        private static final void c(List r8, x r9) {
            Intrinsics.checkNotNullParameter(r9, "this$0");
            if (r.f(r8) == true) goto L30;
            x.r(r9).b.removeAllViews();
            int r0 = (int) ((r9.getWidth() - (w0.d(5.0f) * 6)) / 5.5f);
            if (r8 == null) goto L13;
            int r2 = 0;
            Iterator r10 = r8.iterator();
        L8:
            if (r10.hasNext() == false) goto L13;
            Object r3 = r10.next();
            int r4 = r2 + 1;
            if (r2 >= 0) goto L12;
            kotlin.collections.r.v();
        L12:
            YYLinearLayout r5 = x.r(r9).b;
            v r6 = new v(r9.getContext(), x.s(r9));
            r6.B((GiftItemInfo) r3);
            LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(r0, (int) ((r0 / 40.0f) * 54.0f));
            r7.setMarginStart(w0.d(5.0f));
            Unit r11 = Unit.a;
            r5.addView(r6, r7);
            r2 = r4;
        L13:
            com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("60133307").p("function_id", "Cloud_game_fastsend_show").p("uid", String.valueOf(com.yy.appbase.account.b.n()));
            int r1 = x.s(r9).R2().yf().mode;
            if (r1 != 1) goto L16;
        L21:
            String r13 = "3";
        L22:
            com.yy.yylite.commonbase.hiido.a r14 = r12.p("scence", r13).p("roomid", x.s(r9).e());
            String r15 = x.s(r9).R2().yf().getPluginId();
            if (r15 != null) goto L25;
            r15 = "";
        L25:
            com.yy.yylite.commonbase.hiido.i.O(r14.p("game_type", r15));
            return;
        L16:
            if (r1 != 14) goto L18;
            r13 = "1";
            goto L22
        L18:
            if (r1 == 15) goto L21;
            r13 = "2";
            goto L22
        }

        public void b(@Nullable final List<? extends GiftItemInfo> r3) {
            final x r0 = this.a;
            com.yy.base.thread.c.b(1, new w(r3, r0));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends GiftItemInfo> r1) {
            b(r1);
            return Unit.a;
        }
    }

    public x(@Nullable Context r4, @NotNull e0 r5) {
        Intrinsics.checkNotNullParameter(r5, "mChannel");
        super(r4);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.cloudgame.databinding.d r7 = com.yy.hiyo.channel.plugins.cloudgame.databinding.d.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Vie…uickGiftBinding::inflate)");
        this.b = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.cloudgame.databinding.d.c(r8, this, true);
        goto L7
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.cloudgame.databinding.d r(x r0) {
        return r0.b;
    }

    public static final /* synthetic */ e0 s(x r0) {
        return r0.a;
    }

    private final void u() {
        com.yy.hiyo.channel.plugins.cloudgame.service.b r0 = (com.yy.hiyo.channel.plugins.cloudgame.service.b) this.a.c3(com.yy.hiyo.channel.plugins.cloudgame.service.b.class);
        String r1 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r1, "mChannel.channelId");
        String r2 = this.a.R2().yf().getPluginId();
        Intrinsics.checkNotNullExpressionValue(r2, "mChannel.pluginService.curPluginData.pluginId");
        r0.Wh(r1, r2, new a(this));
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        if (this.c == false) goto L5;
        return;
    L5:
        this.c = true;
        u();
    }
}
