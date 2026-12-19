package com.yy.game.gamemodule.pkgame.gameresult.ui.rank;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.game.gamemodule.pkgame.gameresult.ui.GameCoinResultAvatarView;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class RankGameCoinResultAvatarView extends GameCoinResultAvatarView {

    @NotNull
    public static final a C = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        C = new a(null);
    }

    public RankGameCoinResultAvatarView(@Nullable Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
    }

    public static /* synthetic */ void x0(RankGameCoinResultAvatarView r0, UserInfoKS r1, View r2) {
        z0(r0, r1, r2);
    }

    private static final void z0(RankGameCoinResultAvatarView r0, UserInfoKS r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$myInfo");
        com.yy.game.gamemodule.pkgame.gameresult.k r3 = r0.b;
        if (r3 == null) goto L6;
        r3.I1(r1.uid);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.GameCoinResultAvatarView, com.yy.game.gamemodule.pkgame.gameresult.ui.GameResultAvatarView
    protected int getLayoutId() {
        return R.layout.game_coin_result_content_rank_avatar;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.GameCoinResultAvatarView, com.yy.game.gamemodule.pkgame.gameresult.ui.GameResultAvatarView, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.GameResultAvatarView
    public void u0(@NotNull final UserInfoKS r6) {
        Intrinsics.checkNotNullParameter(r6, "myInfo");
        super.u0(r6);
        YYImageView r0 = (YYImageView) findViewById(R.id.iv_shot_3d);
        ViewGroup r1 = (ViewGroup) findViewById(R.id.rl_avtor);
        CircleImageView r2 = (CircleImageView) findViewById(R.id.img_small_avatar);
        Intrinsics.checkNotNullExpressionValue(r0, "ivShotImg");
        com.yy.weight.extensions.k.E(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "avatarContainer");
        com.yy.weight.extensions.k.Y(r1);
        String r3 = r6.avatar;
        if (r3 != null) goto L5;
    L8:
        boolean r4 = true;
    L9:
        if (r4 == false) goto L11;
        m.d("RankGameCoinResultAvatarView", "updateUserInfo avatar is null", new Object[0]);
    L12:
        r0.setOnClickListener(new e(this, r6));
        if (r6.uid != com.yy.appbase.account.b.n()) goto L16;
        r0.setScaleX(-1.0f);
        return;
    L16:
        return;
    L11:
        com.yy.base.imageloader.g.C(this.d, r6.avatar, 60, 60);
        com.yy.base.imageloader.g.C(r2, r6.avatar, 20, 20);
        goto L12
    L5:
        if (kotlin.text.h.C(r3) == true) goto L8;
        r4 = false;
        goto L9
    }
}
