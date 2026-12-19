package com.yy.hiyo.channel.plugins.cloudgame;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class v extends YYLinearLayout {

    @NotNull
    public static final b d = null;

    @NotNull
    private final e0 a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.cloudgame.databinding.e b;

    @Nullable
    private GiftItemInfo c;

    public static final class a implements h0 {
        final /* synthetic */ String a;
        final /* synthetic */ v b;

        a(String r1, v r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onDismiss() {
            d1.u(this.a, true);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            d1.u(this.a, true);
            v.z(this.b);
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60133306").p("function_id", "Cloud_game_firstsend_click").p("uid", String.valueOf(com.yy.appbase.account.b.n()));
            int r2 = v.u(this.b).R2().yf().mode;
            if (r2 != 1) goto L5;
        L10:
            String r1 = "3";
        L11:
            com.yy.yylite.commonbase.hiido.a r3 = r0.p("scence", r1).p("roomid", v.u(this.b).e());
            String r4 = v.u(this.b).R2().yf().getPluginId();
            if (r4 != null) goto L14;
            r4 = "";
        L14:
            com.yy.yylite.commonbase.hiido.i.O(r3.p("game_type", r4));
            return;
        L5:
            if (r2 != 14) goto L7;
            r1 = "1";
            goto L11
        L7:
            if (r2 == 15) goto L10;
            r1 = "2";
            goto L11
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> {
        c() {
        }

        public void a(@Nullable com.yy.hiyo.wallet.base.revenue.prop.bean.d r3) {
            com.yy.base.logger.m.l("CloudGameQuickGiftItem", "gift onSucceed result: " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.wallet.base.revenue.prop.bean.d r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r3, @Nullable String r4) {
            com.yy.base.logger.m.d("CloudGameQuickGiftItem", "gift onFailed code: " + r3 + ", msg: " + r4, new Object[0]);
        }
    }

    static {
        d = new b(null);
    }

    public v(@Nullable final Context r5, @NotNull e0 r6) {
        Intrinsics.checkNotNullParameter(r6, "mChannel");
        super(r5);
        this.a = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.cloudgame.databinding.e r8 = com.yy.hiyo.channel.plugins.cloudgame.databinding.e.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…GiftItemBinding::inflate)");
        this.b = r8;
        r8.c.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        setOnClickListener(new u(r5, this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.channel.plugins.cloudgame.databinding.e.c(r9, this, true);
        goto L7
    }

    private final void A() {
        ArrayList r1 = new ArrayList();
        com.yy.hiyo.wallet.base.revenue.gift.param.b r0 = new com.yy.hiyo.wallet.base.revenue.gift.param.b();
        r0.n(((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(this.a.getOwnerUid()));
        r0.j(0);
        r1.add(r0);
        com.yy.hiyo.wallet.base.revenue.prop.bean.e r8 = new com.yy.hiyo.wallet.base.revenue.prop.bean.e(r1, this.c, 35, 1, false, "", new c());
        r8.r(true);
        com.yy.hiyo.wallet.base.revenue.prop.e r2 = ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).qm(this.a.e());
        if (r2 == null) goto L6;
        r2.c(r8);
        return;
    }

    public static /* synthetic */ void r(Context r0, v r1, View r2) {
        s(r0, r1, r2);
    }

    private static final void s(Context r17, v r18, View r19) {
        Intrinsics.checkNotNullParameter(r18, "this$0");
        String r1 = "has_show_cloud_game_send_quick_gift_tips_" + com.yy.appbase.account.b.n();
        String r3 = "";
        String r6 = "2";
        if (d1.g(r1, false) == true) goto L15;
        new com.yy.framework.core.ui.dialog.frame.h(r17).x(new f0.e().e(x0.k(R.string.tips_first_send_cloud_game_quick_gift)).c(true).g(true).h(x0.k(R.string.dialog_btn_no)).f(x0.k(R.string.dialog_btn_yes)).d(new a(r1, r18)).a());
        com.yy.yylite.commonbase.hiido.a r2 = com.yy.yylite.commonbase.hiido.a.o().d("60133306").p("function_id", "Cloud_game_firstsend_show").p("uid", String.valueOf(com.yy.appbase.account.b.n()));
        int r4 = r18.a.R2().yf().mode;
        if (r4 == 1) goto L10;
        if (r4 == 14) goto L9;
        if (r4 == 15) goto L10;
        String r5 = "2";
    L11:
        com.yy.yylite.commonbase.hiido.a r7 = r2.p("scence", r5).p("roomid", r18.a.e());
        String r8 = r18.a.R2().yf().getPluginId();
        if (r8 != null) goto L14;
        r8 = "";
    L14:
        com.yy.yylite.commonbase.hiido.i.O(r7.p("game_type", r8));
    L16:
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("60133307").p("function_id", "Cloud_game_fastsend_click").p("uid", String.valueOf(com.yy.appbase.account.b.n()));
        int r10 = r18.a.R2().yf().mode;
        if (r10 == 1) goto L22;
        if (r10 == 14) goto L21;
        if (r10 == 15) goto L22;
    L23:
        com.yy.yylite.commonbase.hiido.a r11 = r9.p("scence", r6).p("roomid", r18.a.e());
        String r0 = r18.a.R2().yf().getPluginId();
        if (r0 == null) goto L27;
        r3 = r0;
    L27:
        com.yy.yylite.commonbase.hiido.i.O(r11.p("game_type", r3));
        return;
    L21:
        r6 = "1";
    L22:
        r6 = "3";
        goto L23
    L9:
        r5 = "1";
    L10:
        r5 = "3";
        goto L11
    L15:
        r18.A();
        goto L16
    }

    public static final /* synthetic */ e0 u(v r0) {
        return r0.a;
    }

    public static final /* synthetic */ void z(v r0) {
        r0.A();
    }

    public final void B(@NotNull GiftItemInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "gift");
        this.c = r5;
        com.yy.base.imageloader.g.Q(this.b.b, r5.getStaticIcon());
        ArrayList<GiftItemInfo.Pricing> r6 = r5.getPricingList();
        Intrinsics.checkNotNullExpressionValue(r6, "gift.pricingList");
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L15;
        GiftItemInfo.Pricing r0 = (GiftItemInfo.Pricing) r7.next();
        int r3 = 0;
        if (r0.getCurrencyType() != 1805) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == false) goto L4;
        if (r0 == null) goto L12;
        r3 = r0.getCurrencyAmount();
    L12:
        this.b.c.setText(String.valueOf(r3));
        return;
    L8:
        r1 = false;
        goto L9
    L15:
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        ViewGroup.LayoutParams r6 = this.b.b.getLayoutParams();
        r6.height = this.b.b.getWidth();
        this.b.b.setLayoutParams(r6);
    }
}
