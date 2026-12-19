package com.yy.hiyo.channel.plugins.teamup.profile.view;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayout;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.cbase.module.teamup.utils.TeamUpShowInfoUtils;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends RecyclerView.a0 {

    @NotNull
    public static final a n = null;

    @Nullable
    private RoundImageView b;

    @Nullable
    private YYTextView c;

    @Nullable
    private YYTextView d;

    @Nullable
    private YYTextView f;

    @Nullable
    private YYTextView g;

    @Nullable
    private YYTextView h;

    @Nullable
    private RecycleImageView i;

    @Nullable
    private RecycleImageView j;

    @Nullable
    private TeamUpGameInfoBean k;

    @Nullable
    private d.b l;

    @Nullable
    private FlexboxLayout m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        n = new a(null);
    }

    public h(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = (RoundImageView) r2.findViewById(R.id.ownerGameAvatar);
        this.c = (YYTextView) r2.findViewById(R.id.tv_game_name);
        this.f = (YYTextView) r2.findViewById(R.id.game_id);
        this.g = (YYTextView) r2.findViewById(R.id.game_nick);
        this.h = (YYTextView) r2.findViewById(R.id.three_text);
        this.d = (YYTextView) r2.findViewById(R.id.tv_send);
        this.i = (RecycleImageView) r2.findViewById(R.id.more_menu);
        this.j = (RecycleImageView) r2.findViewById(R.id.game_bg);
        this.m = (FlexboxLayout) r2.findViewById(R.id.label_layout);
        r2.setOnClickListener(new g(this));
    }

    public static /* synthetic */ void s(h r0, View r1) {
        x(r0, r1);
    }

    public static /* synthetic */ void t(h r0, View r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void u(h r0, View r1) {
        y(r0, r1);
    }

    private static final void v(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        d.b r2 = r0.l;
        if (r2 == null) goto L10;
        TeamUpGameInfoBean r3 = r0.k;
        if (r3 == null) goto L7;
        String r4 = r3.getGid();
    L8:
        r2.a(r4);
        return;
    L7:
        r4 = null;
        goto L8
    }

    private static final void x(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        d.b r2 = r0.l;
        if (r2 == null) goto L10;
        TeamUpGameInfoBean r3 = r0.k;
        if (r3 == null) goto L7;
        String r4 = r3.getGid();
    L8:
        r2.b(r4);
        return;
    L7:
        r4 = null;
        goto L8
    }

    private static final void y(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        d.b r2 = r0.l;
        if (r2 == null) goto L10;
        TeamUpGameInfoBean r3 = r0.k;
        if (r3 == null) goto L7;
        String r4 = r3.getGid();
    L8:
        r2.c(r4);
        return;
    L7:
        r4 = null;
        goto L8
    }

    private final GameInfo z(String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L10;
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.getGameInfoByGid(r4);
    L11:
        return null;
    L10:
        return null;
    }

    public final void A(@Nullable d.b r1) {
        this.l = r1;
    }

    public final void w(@Nullable TeamUpGameInfoBean r7) {
        this.k = r7;
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7 == null) goto L25;
        String r0 = r7.getGid();
        if (r0 == null) goto L25;
        GameInfo r1 = z(r0);
        YYTextView r2 = this.c;
        String r3 = null;
        if (r2 == null) goto L15;
        if (r1 == null) goto L13;
        String r4 = r1.getGname();
    L14:
        r2.setText(r4);
        goto L15
    L13:
        r4 = null;
    L15:
        RoundImageView r5 = this.b;
        if (r1 == null) goto L18;
        String r6 = r1.getIconUrl();
    L19:
        com.yy.base.imageloader.g.Q(r5, r6);
        com.yy.appbase.service.c0 r8 = ServiceManagerProxy.d();
        if (r8 == null) goto L24;
        m1 r9 = (m1) r8.U(m1.class);
        if (r9 == null) goto L24;
        r3 = r9.yM(r0);
    L24:
        com.yy.base.imageloader.g.Q(this.j, r3);
        goto L25
    L18:
        r6 = null;
    L25:
        if (r7 == null) goto L35;
        YYTextView r10 = this.f;
        if (r10 == null) goto L30;
        r10.setText(p1.o(x0.k(R.string.tip_teamup_game_id), new Object[]{r7.getId()}));
    L30:
        YYTextView r11 = this.g;
        if (r11 == null) goto L34;
        r11.setText(r7.getNick());
    L34:
        TeamUpShowInfoUtils r12 = TeamUpShowInfoUtils.a;
        r12.b(13, r7, kotlin.collections.r.p(new YYTextView[]{this.f, this.g, this.h}), r12.g());
    L35:
        YYTextView r13 = this.d;
        if (r13 == null) goto L38;
        r13.setOnClickListener(new e(this));
    L38:
        RecycleImageView r14 = this.i;
        if (r14 == null) goto L42;
        r14.setOnClickListener(new f(this));
        return;
    }
}
