package com.yy.hiyo.gamelist.home.adapter.item.operategame;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Message;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.i;
import com.yy.base.utils.t1;
import com.yy.framework.core.v;
import com.yy.hiyo.gamelist.databinding.s;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.c;
import com.yy.hiyo.wallet.base.pay.bean.BalanceInfo;
import com.yy.hiyo.wallet.base.pay.bean.BalanceResponse;
import com.yy.weight.extensions.k;
import com.yy.weight.press.d;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.game.srv.gameinfo.OperateGamesItemInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class OperateGameVH extends c<OperateGameItemData> {

    @NotNull
    private static final a l = null;

    @NotNull
    private final s g;
    private final int h;
    private final int i;
    private final int j;
    private final int k;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.wallet.base.pay.callback.a<BalanceResponse> {
        final /* synthetic */ OperateGamesItemInfo a;
        final /* synthetic */ OperateGameVH b;

        b(OperateGamesItemInfo r1, OperateGameVH r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(BalanceResponse r1) {
            d(r1);
        }

        public void d(@Nullable BalanceResponse r6) {
            m.l("OperateGameVH", "requestBalance onSucceed", new Object[0]);
            BalanceInfo r1 = null;
            Object r2 = null;
            r1 = null;
            if (r6 == null) goto L16;
            List<BalanceInfo> r7 = r6.accountList;
            if (r7 == null) goto L16;
            Iterator<T> r8 = r7.iterator();
        L8:
            if (r8.hasNext() == false) goto L15;
            Object r3 = r8.next();
            if (((BalanceInfo) r3).currencyType != 1827) goto L12;
            boolean r4 = true;
        L13:
            if (r4 == false) goto L8;
            r2 = r3;
            goto L15
        L12:
            r4 = false;
        L15:
            r1 = (BalanceInfo) r2;
        L16:
            if (r1 == null) goto L18;
            long r0 = r1.amount;
        L19:
            Long r9 = this.a.gold_coin;
            Intrinsics.checkNotNullExpressionValue(r9, "info.gold_coin");
            if (r9.longValue() >= r0) goto L22;
            OperateGameVH.M(this.b, this.a);
            return;
        L22:
            ToastUtils.l(this.b.itemView.getContext(), R.string.game_list_game_coin_not_enough_tips);
            i0 r10 = (i0) ServiceManagerProxy.getService(i0.class);
            if (r10 == null) goto L32;
            r10.nO(UriProvider.d0());
            return;
        L32:
            return;
        L18:
            r0 = 0;
            goto L19
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r3, @Nullable String r4) {
            m.l("OperateGameVH", "requestBalance failed %s, %d", new Object[]{r4, Integer.valueOf(r3)});
        }
    }

    static {
        l = new a(null);
    }

    public OperateGameVH(@NotNull s r19) {
        Intrinsics.checkNotNullParameter(r19, "binding");
        super(r19.b());
        this.g = r19;
        int r2 = (a1.f().j() * 119) / 360;
        this.h = r2;
        int r3 = (r2 * 144) / 119;
        this.i = r3;
        int r4 = (a1.f().j() * 83) / 360;
        this.j = r4;
        int r5 = (r4 * 144) / 83;
        this.k = r5;
        d.c(r19.c);
        d.c(r19.g);
        d.c(r19.f);
        r19.d.getLayoutParams().width = r2;
        r19.d.getLayoutParams().height = r3;
        r19.g.getLayoutParams().width = r2;
        r19.g.getLayoutParams().height = r3;
        r19.f.getLayoutParams().width = r4;
        r19.f.getLayoutParams().height = r5;
        k.k(r19.c, 0, new AnonymousClass1(this), 1, null);
        k.k(r19.g, 0, new AnonymousClass2(this), 1, null);
        k.k(r19.f, 0, new AnonymousClass3(this), 1, null);
    }

    public static final /* synthetic */ void K(OperateGameVH r0, OperateGamesItemInfo r1) {
        r0.N(r1);
    }

    public static final /* synthetic */ Map L(OperateGameVH r0, OperateGameSubItemData r1) {
        return r0.P(r1);
    }

    public static final /* synthetic */ void M(OperateGameVH r0, OperateGamesItemInfo r1) {
        r0.S(r1);
    }

    private final void N(final OperateGamesItemInfo r3) {
        if (O() == true) goto L5;
        return;
    L5:
        new b(r3, this);
        ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Sf().forceReq().a(new OperateGameVH$checkGameCoin$1(r3, this));
    }

    private final boolean O() {
        if (com.yy.appbase.account.b.r() == false) goto L5;
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.MSG_BASE_LOGIN_OPEN_WINDOW;
        Bundle r1 = new Bundle();
        r1.putInt("key_login_source", 4);
        r0.setData(r1);
        v.r().v(r0);
        return false;
    L5:
        return true;
    }

    private final Map<String, String> P(OperateGameSubItemData r4) {
        LinkedHashMap r0 = new LinkedHashMap();
        String r1 = r4.getItemInfo().mode;
        Intrinsics.checkNotNullExpressionValue(r1, "data.itemInfo.mode");
        r0.put("game_mode", r1);
        String r5 = r4.getItemInfo().submode;
        Intrinsics.checkNotNullExpressionValue(r5, "data.itemInfo.submode");
        r0.put("game_sub_mode", r5);
        return r0;
    }

    private final void S(OperateGamesItemInfo r4) {
        if (O() == true) goto L5;
        return;
    L5:
        String r0 = r4.extra_info;
        boolean r1 = true;
        if (r0 != null) goto L8;
    L13:
        r1 = false;
    L14:
        if (r1 == false) goto L16;
        String r5 = t1.a(r4.jump_url, "extend", r4.extra_info);
    L17:
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r5);
        return;
    L16:
        r5 = r4.jump_url;
        goto L17
    L8:
        if (r0.length() <= 0) goto L10;
        boolean r2 = true;
    L11:
        if (r2 != true) goto L13;
    L10:
        r2 = false;
        goto L11
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        Q((OperateGameItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void C(AItemData r1) {
        R((OperateGameItemData) r1);
    }

    protected void Q(@NotNull OperateGameItemData r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.A(r7);
        Iterator<T> r8 = r7.getGameList().iterator();
        int r0 = 0;
    L4:
        if (r8.hasNext() == false) goto L25;
        Object r1 = r8.next();
        int r2 = r0 + 1;
        if (r0 >= 0) goto L8;
        r.v();
    L8:
        OperateGameSubItemData r3 = (OperateGameSubItemData) r1;
        if (r0 != 0) goto L11;
        RecycleImageView r4 = this.g.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.rivFirstIcon");
        String r5 = r3.getItemInfo().icon;
        Intrinsics.checkNotNullExpressionValue(r5, "subData.itemInfo.icon");
        int r6 = this.h;
        int r9 = this.i;
        HgImageLoader.t(r4).l(r5).y(r6, r9).m();
        this.g.h.setText(String.valueOf(r3.getItemInfo().gold_coin));
        Drawable r10 = this.g.b.getBackground();
        if ((r10 instanceof GradientDrawable) == false) goto L21;
        GradientDrawable r11 = (GradientDrawable) r10;
    L22:
        if (r11 == null) goto L24;
        r11.setColor(i.e(r3.getItemInfo().bg_color));
    L24:
        r0 = r2;
        goto L4
    L21:
        r11 = null;
        goto L22
    L11:
        if (r0 != 1) goto L13;
        RecycleImageView r12 = this.g.g;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.rivSecondIcon");
        String r13 = r3.getItemInfo().icon;
        Intrinsics.checkNotNullExpressionValue(r13, "subData.itemInfo.icon");
        int r14 = this.h;
        int r15 = this.i;
    L17:
        HgImageLoader.t(r12).l(r13).y(r14, r15).m();
        goto L24
    L13:
        if (r0 != 2) goto L24;
        r12 = this.g.f;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.rivMoreIcon");
        r13 = r3.getItemInfo().icon;
        Intrinsics.checkNotNullExpressionValue(r13, "subData.itemInfo.icon");
        r14 = this.j;
        r15 = this.k;
        goto L17
    }

    protected void R(@NotNull OperateGameItemData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
    }
}
