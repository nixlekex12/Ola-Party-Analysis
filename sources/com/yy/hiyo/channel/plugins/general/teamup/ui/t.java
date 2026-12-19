package com.yy.hiyo.channel.plugins.general.teamup.ui;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.config.sb;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.service.ITeamUpGameProfileService;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class t extends RecyclerView.a0 {

    @NotNull
    private final String b;

    @Nullable
    private RoundImageView c;

    @Nullable
    private RoundImageView d;

    @Nullable
    private YYTextView f;

    public static final class a implements com.yy.appbase.service.callback.t {
        final /* synthetic */ t a;
        final /* synthetic */ String b;

        a(t r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@NotNull String r4, long r5) {
            Intrinsics.checkNotNullParameter(r4, "reason");
            com.yy.base.logger.m.d(t.u(this.a), "onError code:" + r5 + ", reason: " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            com.yy.base.logger.m.l(t.u(this.a), "onUISuccess", new Object[0]);
            t.v(this.a, r5.get(0), this.b);
        }
    }

    public t(@NotNull View r2, @Nullable final ITeamUpGameProfileService.d r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = "TeamUpFriendViewHolder";
        this.c = (RoundImageView) r2.findViewById(R.id.iv_user);
        this.d = (RoundImageView) r2.findViewById(R.id.iv_sex);
        this.f = (YYTextView) r2.findViewById(R.id.seatNum);
        r2.setOnClickListener(new s(r3));
    }

    public static /* synthetic */ void s(ITeamUpGameProfileService.d r0, View r1) {
        t(r0, r1);
    }

    private static final void t(ITeamUpGameProfileService.d r4, View r5) {
        Intrinsics.checkNotNullParameter(r5, "v");
        Object r6 = r5.getTag();
        if ((r6 instanceof Long) == false) goto L5;
        Long r7 = (Long) r6;
    L6:
        if (r7 == null) goto L12;
        long r0 = r7.longValue();
        if (r0 <= 0) goto L13;
        if (r4 == null) goto L14;
        r4.Nb(r0);
        return;
    L14:
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r7 = null;
        goto L6
    }

    public static final /* synthetic */ String u(t r0) {
        return r0.b;
    }

    public static final /* synthetic */ void v(t r0, UserInfoKS r1, String r2) {
        r0.x(r1, r2);
    }

    private final void x(UserInfoKS r4, String r5) {
        com.yy.base.imageloader.g.Q(this.c, r4.avatar + x1.s(75));
        RoundImageView r0 = this.d;
        if (r4.sex != 1) goto L5;
        int r6 = R.drawable.icon_male_with_bg;
    L6:
        com.yy.base.imageloader.g.P(r0, r6);
        if (sb.b.b(r5) > 5) goto L12;
        RoundImageView r7 = this.d;
        if (r7 == null) goto L18;
        int r8 = 0;
    L16:
        r7.setVisibility(r8);
        return;
    L18:
        return;
    L12:
        r7 = this.d;
        if (r7 == null) goto L19;
        r8 = 8;
        goto L16
    L19:
        return;
    L5:
        r6 = R.drawable.icon_female_with_bg;
        goto L6
    }

    public final void w(long r7, @NotNull String r9, int r10) {
        Intrinsics.checkNotNullParameter(r9, "gid");
        this.itemView.setTag(Long.valueOf(r7));
        if (r7 >= 0) goto L14;
        RoundImageView r8 = this.d;
        if (r8 == null) goto L8;
        r8.setVisibility(8);
    L8:
        YYTextView r11 = this.f;
        if (r11 == null) goto L12;
        r11.setVisibility(8);
    L12:
        com.yy.base.imageloader.g.P(this.c, R.drawable.icon_empty_teamp_card_join);
        return;
    L14:
        if (r7 != 0) goto L32;
        com.yy.base.imageloader.g.P(this.c, R.drawable.bg_ffffffff_180dp);
        RoundImageView r12 = this.d;
        if (r12 == null) goto L19;
        r12.setVisibility(8);
    L19:
        YYTextView r13 = this.f;
        if (r13 == null) goto L23;
        r13.setVisibility(0);
    L23:
        int r14 = 1;
        if (r10 <= 1) goto L27;
        r14 = r10 - 1;
    L27:
        YYTextView r15 = this.f;
        if (r15 == null) goto L41;
        StringBuilder r16 = new StringBuilder();
        r16.append(r14);
        r16.append('/');
        r16.append(sb.b.b(r9));
        r15.setText(r16.toString());
        return;
    L41:
        return;
    L32:
        YYTextView r17 = this.f;
        if (r17 == null) goto L36;
        r17.setVisibility(8);
    L36:
        UserInfoKS r18 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r7);
        Intrinsics.checkNotNullExpressionValue(r18, "getService(IUserInfoServ…ss.java).getUserInfo(uid)");
        if (r18.ver <= 0) goto L39;
        x(r18, r9);
        return;
    L39:
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r7, new a(this, r9));
    }
}
