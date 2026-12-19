package com.yy.hiyo.channel.plugins.radio.cloudgame;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.plugins.radio.databinding.w;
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
public final class m extends YYLinearLayout {

    @NotNull
    private final e0 a;

    @NotNull
    private final String b;

    @NotNull
    private final w c;
    private boolean d;

    @SourceDebugExtension
    public static final class a implements Function1<List<? extends GiftItemInfo>, Unit> {
        final /* synthetic */ m a;
        final /* synthetic */ e0 b;
        final /* synthetic */ String c;

        a(m r1, e0 r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void a(List r0, m r1, e0 r2, String r3) {
            c(r0, r1, r2, r3);
        }

        private static final void c(List r8, m r9, e0 r10, String r11) {
            Intrinsics.checkNotNullParameter(r9, "this$0");
            Intrinsics.checkNotNullParameter(r10, "$channel");
            Intrinsics.checkNotNullParameter(r11, "$gid");
            if (com.yy.base.utils.r.f(r8) == true) goto L27;
            m.r(r9).b.removeAllViews();
            int r0 = (int) ((r9.getWidth() - (w0.d(5.0f) * 6)) / 5.5f);
            if (r8 == null) goto L13;
            int r2 = 0;
            Iterator r12 = r8.iterator();
        L8:
            if (r12.hasNext() == false) goto L13;
            Object r3 = r12.next();
            int r4 = r2 + 1;
            if (r2 >= 0) goto L12;
            kotlin.collections.r.v();
        L12:
            YYLinearLayout r5 = m.r(r9).b;
            k r6 = new k(r9.getContext(), r10, r11);
            r6.C((GiftItemInfo) r3);
            LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(r0, (int) ((r0 / 40.0f) * 54.0f));
            r7.setMarginStart(w0.d(5.0f));
            Unit r13 = Unit.a;
            r5.addView(r6, r7);
            r2 = r4;
        L13:
            com.yy.yylite.commonbase.hiido.a r14 = com.yy.yylite.commonbase.hiido.a.o().d("60133307").p("function_id", "Cloud_game_fastsend_show").p("uid", String.valueOf(com.yy.appbase.account.b.n()));
            int r15 = r10.R2().yf().mode;
            if (r15 != 1) goto L16;
        L21:
            String r16 = "3";
        L22:
            com.yy.yylite.commonbase.hiido.i.O(r14.p("scence", r16).p("roomid", r10.e()).p("game_type", r11));
            return;
        L16:
            if (r15 != 14) goto L18;
            r16 = "1";
            goto L22
        L18:
            if (r15 == 15) goto L21;
            r16 = "2";
            goto L22
        }

        public void b(@Nullable final List<? extends GiftItemInfo> r5) {
            final m r0 = this.a;
            final e0 r1 = this.b;
            final String r2 = this.c;
            com.yy.base.thread.c.b(1, new l(r5, r0, r1, r2));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends GiftItemInfo> r1) {
            b(r1);
            return Unit.a;
        }
    }

    public m(@Nullable Context r3, @NotNull e0 r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "mChannel");
        Intrinsics.checkNotNullParameter(r5, "mGid");
        super(r3);
        this.a = r4;
        this.b = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        w r8 = w.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…uickGiftBinding::inflate)");
        this.c = r8;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = w.c(r9, this, true);
        goto L7
    }

    public static final /* synthetic */ w r(m r0) {
        return r0.c;
    }

    private final void s(e0 r4, String r5) {
        com.yy.hiyo.channel.plugins.radio.cloudgame.service.a r0 = (com.yy.hiyo.channel.plugins.radio.cloudgame.service.a) r4.c3(com.yy.hiyo.channel.plugins.radio.cloudgame.service.a.class);
        String r1 = r4.e();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.channelId");
        r0.ci(r1, r5, new a(this, r4, r5));
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        if (this.d == false) goto L5;
        return;
    L5:
        this.d = true;
        s(this.a, this.b);
    }
}
