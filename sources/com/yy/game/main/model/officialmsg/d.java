package com.yy.game.main.model.officialmsg;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import com.yy.appbase.data.SubAccountDBBean;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.game.main.model.officialmsg.subscribe.GameOfficialDataModel;
import com.yy.game.main.model.officialmsg.subscribe.g;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.b0;
import com.yy.hiyo.game.service.callback.f;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.game.service.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.api.subaccount.GetMySubAccountInfoResp;
import net.ihago.base.api.subaccount.GetMySubAccountsResp;
import net.ihago.base.api.subaccount.PopWindowMode;
import net.ihago.base.api.subaccount.SubAccountInfo;
import net.ihago.base.api.subaccount.SubResp;
import net.ihago.base.api.subaccount.UnSubResp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends k implements p {

    @NotNull
    private List<f> a;

    public static final class a implements com.yy.appbase.callback.b<GetMySubAccountInfoResp> {
        final /* synthetic */ b0 a;
        final /* synthetic */ d b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;

        a(b0 r1, d r2, int r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetMySubAccountInfoResp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            b0 r5 = this.a;
            if (r5 == null) goto L6;
            r5.onFailed(r2, r3);
            return;
        }

        public void a(@Nullable GetMySubAccountInfoResp r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            String r6 = "can not get account info";
            if (r4 != null) goto L5;
            b0 r7 = this.a;
            if (r7 == null) goto L29;
        L22:
            r7.onFailed(-1, r6);
            return;
        L29:
            return;
        L5:
            if (r4.pop_mode.getValue() != PopWindowMode.NOTHING.getValue()) goto L10;
            r7 = this.a;
            if (r7 == null) goto L24;
            r6 = "has not ab permission";
            goto L22
        L24:
            return;
        L10:
            if (r4.member.__isDefaultInstance() == true) goto L14;
            b0 r8 = this.a;
            if (r8 == null) goto L25;
            r8.onFailed(1003, "has subscribed");
            return;
        L25:
            return;
        L14:
            SubAccountInfo r9 = r4.info;
            if (r9 == null) goto L17;
            d r10 = this.b;
            String r11 = r9.sub_account_id;
            Intrinsics.checkNotNullExpressionValue(r11, "subAccountInfo.sub_account_id");
            d.wO(r10, r11, this.a, this.c, this.d);
            e.a.a(this.d, this.c);
            return;
        L17:
            r7 = this.a;
            if (r7 != null) goto L22;
        }
    }

    public static final class b implements com.yy.appbase.callback.b<SubResp> {
        final /* synthetic */ b0 a;

        b(b0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(SubResp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            b0 r5 = this.a;
            if (r5 == null) goto L6;
            r5.onFailed(r2, r3);
            return;
        }

        public void a(@Nullable SubResp r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            b0 r3 = this.a;
            if (r3 == null) goto L6;
            r3.onSuccess();
            return;
        }
    }

    public static final class c implements com.yy.appbase.callback.b<UnSubResp> {
        final /* synthetic */ b0 a;
        final /* synthetic */ d b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        c(b0 r1, d r2, String r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(UnSubResp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            b0 r5 = this.a;
            if (r5 == null) goto L6;
            r5.onFailed(r2, r3);
            return;
        }

        public void a(@Nullable UnSubResp r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            b0 r4 = this.a;
            if (r4 == null) goto L5;
            r4.onSuccess();
        L5:
            this.b.xO(this.c, this.d);
        }
    }

    public d(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.a = new ArrayList();
    }

    private static final void AO(d r0, String r1, b0 r2, g r3, String r4, int r5, View r6) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$subAccountId");
        Intrinsics.checkNotNullParameter(r3, "$dialog");
        Intrinsics.checkNotNullParameter(r4, "$gameId");
        r0.ee(r1, r2);
        r3.dismiss();
        e.a.b(r4, r5);
    }

    private static final void BO(b0 r1, g r2, String r3, int r4, View r5) {
        Intrinsics.checkNotNullParameter(r2, "$dialog");
        Intrinsics.checkNotNullParameter(r3, "$gameId");
        if (r1 == null) goto L5;
        r1.onFailed(-1, "no follow click");
    L5:
        r2.dismiss();
        e.a.c(r3, r4);
    }

    public static /* synthetic */ void tO(b0 r0, g r1, String r2, int r3, View r4) {
        BO(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void uO(d r0, String r1, b0 r2, g r3, String r4, int r5, View r6) {
        AO(r0, r1, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ void vO(b0 r0, DialogInterface r1) {
        zO(r0, r1);
    }

    public static final /* synthetic */ void wO(d r0, String r1, b0 r2, int r3, String r4) {
        r0.yO(r1, r2, r3, r4);
    }

    private final void yO(final String r11, final b0 r12, final int r13, final String r14) {
        GameInfo r0 = ((i) getServiceManager().U(i.class)).getGameInfoByGid(r14);
        if (r0 == null) goto L5;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        String r2 = r0.getGname();
        Intrinsics.checkNotNullExpressionValue(r2, "gameInfo.gname");
        final g r8 = new g(r1, r2);
        r8.setOnCancelListener(new com.yy.game.main.model.officialmsg.a(r12));
        r8.p().setOnClickListener(new com.yy.game.main.model.officialmsg.b(this, r11, r12, r8, r14, r13));
        r8.r().setOnClickListener(new com.yy.game.main.model.officialmsg.c(r12, r8, r14, r13));
        r8.show();
        return;
    L5:
        if (r12 == null) goto L9;
        r12.onFailed(-1, "can not get gameInfo");
        return;
    }

    private static final void zO(b0 r1, DialogInterface r2) {
        if (r1 == null) goto L5;
        r1.onFailed(-1, "canceled by user");
        return;
    }

    @Override // com.yy.hiyo.game.service.p
    public void It(@NotNull String r3, @NotNull String r4, @Nullable b0 r5) {
        Intrinsics.checkNotNullParameter(r3, "subAccountId");
        Intrinsics.checkNotNullParameter(r4, "gameId");
        if (p1.G(r3) == false) goto L6;
        GameOfficialDataModel.a.g(r3, new c(r5, this, r3, r4));
        return;
    }

    @Override // com.yy.hiyo.game.service.p
    public void Qx(@Nullable f r2) {
        if (r2 == null) goto L5;
        this.a.add(r2);
        return;
    }

    @Override // com.yy.hiyo.game.service.p
    public void Yv(@NotNull String r2, @Nullable b0 r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "gameId");
        zw(r2, new a(r3, this, r4, r2));
    }

    @Override // com.yy.hiyo.game.service.p
    public void Zp(@Nullable com.yy.appbase.callback.b<GetMySubAccountsResp> r2) {
        GameOfficialDataModel.a.d(r2);
    }

    @Override // com.yy.hiyo.game.service.p
    public void ee(@NotNull String r3, @Nullable b0 r4) {
        Intrinsics.checkNotNullParameter(r3, "subAccountId");
        if (p1.G(r3) == false) goto L6;
        GameOfficialDataModel.a.f(r3, new b(r4));
        return;
    }

    @Override // com.yy.hiyo.game.service.p
    public void th(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "subAccountId");
        GameOfficialDataModel.a.c(r2, r3);
    }

    @Override // com.yy.hiyo.game.service.p
    public void ti(@NotNull List<String> r2, @Nullable com.yy.appbase.callback.b<List<SubAccountDBBean>> r3) {
        Intrinsics.checkNotNullParameter(r2, "ids");
        GameOfficialDataModel.a.b(r2, r3);
    }

    public final void xO(@NotNull String r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r3, "subAccountId");
        Iterator<f> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().e(r3, r4);
        goto L4
    }

    @Override // com.yy.hiyo.game.service.p
    public void zw(@NotNull String r3, @NotNull com.yy.appbase.callback.b<GetMySubAccountInfoResp> r4) {
        Intrinsics.checkNotNullParameter(r3, "gameId");
        Intrinsics.checkNotNullParameter(r4, "callback");
        if (p1.G(r3) == false) goto L5;
        GameOfficialDataModel.a.e(r3, r4);
        return;
    L5:
        r4.W8(-1, "gameId is null", new Object[0]);
    }
}
