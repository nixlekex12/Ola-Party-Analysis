package com.yy.hiyo.share.sharetype;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.utils.x0;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class x extends g {

    @NotNull
    public static final a n = null;

    @NotNull
    private final UserInfoKS k;

    @NotNull
    private final com.yy.hiyo.share.base.bean.a l;

    @Nullable
    private Context m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements n {
        final /* synthetic */ x a;

        b(x r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.share.sharetype.n
        public void a(@Nullable String r2) {
            x r0 = this.a;
            r0.e = r2;
            r0.p();
        }
    }

    static {
        n = new a(null);
    }

    public x(@NotNull UserInfoKS r2, @NotNull com.yy.appbase.service.c0 r3, @Nullable com.yy.framework.core.ui.dialog.frame.h r4, @NotNull com.yy.hiyo.share.base.bean.a r5) {
        Intrinsics.checkNotNullParameter(r2, "userInfoKS");
        Intrinsics.checkNotNullParameter(r3, "serviceManager");
        Intrinsics.checkNotNullParameter(r5, "gameCardShareParam");
        super(r2, r3, r4);
        this.k = r2;
        this.l = r5;
    }

    public static /* synthetic */ void r(x r0) {
        u(r0);
    }

    private final void s() {
        if (this.l.a() != 2) goto L5;
    L8:
        Context r1 = this.m;
        Intrinsics.e(r1);
        m r0 = new ARGameCardChallengeView(r1);
    L9:
        r0.getView().setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        r0.getView().measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        r0.getView().layout(0, 0, r0.getView().getMeasuredWidth(), r0.getView().getMeasuredHeight());
        UserInfoKS r2 = this.b;
        Intrinsics.checkNotNullExpressionValue(r2, "mUserInfoKS");
        r0.P1(r2, this.l, new b(this));
        return;
    L5:
        if (com.yy.appbase.account.b.n() != this.l.g()) goto L8;
        Context r3 = this.m;
        Intrinsics.e(r3);
        r0 = new ARGameCardInviteView(r3);
        goto L9
    }

    private final int t(int r5) {
        if (r5 != 2) goto L6;
        return 5;
    L6:
        if (com.yy.appbase.account.b.n() == this.l.g()) goto L8;
        return 6;
    L8:
        return 7;
    }

    private static final void u(x r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.base.logger.m.l("ShareGameCardModel", "startGetShareData", new Object[0]);
        r4.s();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.l("ShareGameCardModel", "startGetShareData, exception", new Object[]{e});
    }

    @Override // com.yy.hiyo.share.sharetype.g
    @NotNull
    protected String h(boolean r6) {
        kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
        String r1 = x0.k(R.string.desc_share_ar_game_card);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.desc_share_ar_game_card)");
        String r2 = String.format(r1, Arrays.copyOf(new Object[]{Long.valueOf(this.l.f())}, 1));
        Intrinsics.checkNotNullExpressionValue(r2, "format(format, *args)");
        if (r6 == false) goto L6;
        String r3 = q(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "{\n            urlEncoderStr(subtitle)\n        }");
        return r3;
    L6:
        return r2;
    }

    @Override // com.yy.hiyo.share.sharetype.g
    @NotNull
    protected String i(boolean r10) {
        if (this.l.a() != 2) goto L5;
    L8:
        kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
        String r1 = x0.k(R.string.title_share_ar_game_card_star);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.title_share_ar_game_card_star)");
        String r2 = String.format(r1, Arrays.copyOf(new Object[]{this.k.nick, this.l.e()}, 2));
    L9:
        Intrinsics.checkNotNullExpressionValue(r2, "format(format, *args)");
        if (r10 == false) goto L13;
        String r3 = q(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "{\n            urlEncoderStr(title)\n        }");
        return r3;
    L13:
        return r2;
    L5:
        if (com.yy.appbase.account.b.n() != this.l.g()) goto L8;
        kotlin.jvm.internal.d0 r4 = kotlin.jvm.internal.d0.a;
        String r5 = x0.k(R.string.title_share_ar_game_card_host);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.title_share_ar_game_card_host)");
        r2 = String.format(r5, Arrays.copyOf(new Object[]{this.k.nick}, 1));
        goto L9
    }

    @Override // com.yy.hiyo.share.sharetype.g
    @NotNull
    protected String j() {
        String r0 = UriProvider.V0(this.f, i(true), h(true), this.l.b(), this.l.g(), this.l.c(), t(this.l.a()));
        Intrinsics.checkNotNullExpressionValue(r0, "getShareGameCardUrl(mIma…rdShareParam.bannerType))");
        return r0;
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected void n(@Nullable Context r1) {
        this.m = r1;
        com.yy.base.taskexecutor.u.W(new w(this));
    }
}
