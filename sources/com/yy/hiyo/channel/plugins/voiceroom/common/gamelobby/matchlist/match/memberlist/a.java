package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.match.memberlist;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.featurelog.d;
import com.yy.base.imageloader.g;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.teamBattle.UserInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends BaseItemProvider<UserInfo, BaseViewHolder> {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.match.memberlist.a$a, reason: collision with other inner class name */
    public static final class C1660a implements t {
        final /* synthetic */ BaseViewHolder a;

        C1660a(BaseViewHolder r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r4, long r5) {
            d.a(com.yy.appbase.extensions.b.a(this), "getUserInfo Error," + r4 + ", " + r5, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfo");
            UserInfoKS r5 = (UserInfoKS) r.k0(r4, 0);
            if (r5 != null) goto L5;
            return;
        L5:
            if (this.a.getView(R.id.civ_avatar) == null) goto L8;
            g.Q((ImageView) this.a.getView(R.id.civ_avatar), r5.avatar);
        L8:
            if (this.a.getView(R.id.bg_avatar) == null) goto L16;
            BaseViewHolder r0 = this.a;
            if (r5.sex != UserInfoKS.MALE) goto L12;
            int r6 = R.drawable.bg_circle_4098ff;
        L13:
            r0.setImageResource(R.id.bg_avatar, r6);
            return;
        L12:
            r6 = R.drawable.bg_circle_ff4a6d;
            goto L13
        }
    }

    public a() {
    }

    public void a(@NotNull BaseViewHolder r6, @Nullable UserInfo r7, int r8) {
        Intrinsics.checkNotNullParameter(r6, "helper");
        if (r7 == null) goto L12;
        Long r9 = r7.uid;
        Intrinsics.checkNotNullExpressionValue(r9, "it.uid");
        if (r9.longValue() <= 0) goto L13;
        c0 r10 = ServiceManagerProxy.d();
        if (r10 == null) goto L14;
        g0 r11 = (g0) r10.U(g0.class);
        if (r11 == null) goto L15;
        Long r12 = r7.uid;
        Intrinsics.checkNotNullExpressionValue(r12, "it.uid");
        r11.EB(r12.longValue(), new C1660a(r6));
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder r1, UserInfo r2, int r3) {
        a(r1, r2, r3);
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return R.layout.item_game_lobby_match_member;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 100;
    }
}
