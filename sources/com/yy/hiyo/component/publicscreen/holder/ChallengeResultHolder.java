package com.yy.hiyo.component.publicscreen.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChallengeLv;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChallengeResultMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ChallengeResultHolder extends e<ChallengeResultMsg> {

    @Nullable
    private View A;

    @NotNull
    private final kotlin.j B;

    @Nullable
    private RecyclerView s;

    @Nullable
    private GridLayoutManager t;

    @Nullable
    private YYTextView u;

    @Nullable
    private YYImageView v;

    @Nullable
    private CircleImageView w;

    @Nullable
    private YYTextView x;

    @Nullable
    private YYImageView y;

    @Nullable
    private YYImageView z;

    public static final class a extends BaseItemBinder<com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.a, com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.b> {
        a() {
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.b) r1, (com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.a) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.a r2) {
            q((com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.b) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.b r2, @NotNull com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.a r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            r2.t(r3);
        }

        @NotNull
        protected com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.b r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_challenge_game_img);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,….item_challenge_game_img)");
            return new com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.b(r5);
        }
    }

    public ChallengeResultHolder(@NotNull View r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, r4);
        this.B = kotlin.k.b(ChallengeResultHolder$adapter$2.INSTANCE);
        this.s = (RecyclerView) r3.findViewById(R.id.rc_game);
        this.v = (YYImageView) r3.findViewById(R.id.img_top_bg);
        this.w = (CircleImageView) r3.findViewById(R.id.avatar);
        this.x = (YYTextView) r3.findViewById(R.id.tv_win);
        this.y = (YYImageView) r3.findViewById(R.id.icon_challenge_bg);
        this.A = r3.findViewById(R.id.ll_bg);
        GridLayoutManager r5 = new GridLayoutManager(r3.getContext(), 5);
        this.t = r5;
        RecyclerView r0 = this.s;
        if (r0 == null) goto L6;
        r0.setLayoutManager(r5);
    L6:
        this.u = (YYTextView) r3.findViewById(R.id.tv_streak_num);
        k0();
    }

    private final me.drakeet.multitype.f j0() {
        return (me.drakeet.multitype.f) this.B.getValue();
    }

    private final void k0() {
        j0().w(com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.a.class, new a());
        RecyclerView r0 = this.s;
        if (r0 == null) goto L7;
        r0.setAdapter(j0());
        return;
    }

    private final void l0(List<com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.a> r3, int r4) {
        GridLayoutManager r0 = this.t;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        if (r1 == true) goto L12;
        GridLayoutManager r2 = this.t;
        if (r2 == null) goto L12;
        r2.s(r4);
    L12:
        j0().y(r3);
        j0().notifyDataSetChanged();
        return;
    L5:
        if (r0.k() != r4) goto L7;
        r1 = true;
        goto L7
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        i0((ChallengeResultMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    @NotNull
    protected View[] F() {
        View r1 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r1, "itemView");
        return new View[]{r1};
    }

    public void i0(@Nullable ChallengeResultMsg r6, int r7) {
        super.A(r6, r7);
        ArrayList r8 = new ArrayList();
        int r0 = com.yy.appbase.f.m;
        int r1 = 0;
        if (r6 == null) goto L12;
        List<String> r2 = r6.getAvatarList();
        if (r2 == null) goto L12;
        Iterator<String> r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L10;
        r8.add(new com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.a(0, r3.next(), r0));
        goto L8
    L10:
        l0(r8, 5);
    L12:
        if (this.i == false) goto L17;
        YYImageView r9 = this.v;
        if (r9 == null) goto L17;
        r9.setRotationY(180.0f);
    L17:
        if (r6 == null) goto L23;
        ChallengeLv r10 = r6.getChallengeLv();
        if (r10 == null) goto L23;
        int r11 = r10.getResultBgIcon();
        YYImageView r4 = this.v;
        if (r4 == null) goto L23;
        r4.setBackgroundResource(r11);
    L23:
        if (r6 == null) goto L33;
        ChallengeLv r12 = r6.getChallengeLv();
        if (r12 == null) goto L33;
        int r13 = r12.getResultTextColor();
        YYTextView r5 = this.x;
        if (r5 == null) goto L29;
        r5.setTextColor(com.yy.base.utils.x0.b(r13));
    L29:
        CircleImageView r14 = this.w;
        if (r14 == null) goto L33;
        r14.setBorderColor(com.yy.base.utils.x0.b(r13));
    L33:
        Integer r15 = null;
        if (r6 == null) goto L38;
        long r16 = r6.getWinnerUid();
        com.yy.appbase.kvomodule.module.c r17 = (com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        if (r17 == null) goto L38;
        UserInfoKS r18 = r17.p(r16, null);
    L39:
        CircleImageView r19 = this.w;
        StringBuilder r20 = new StringBuilder();
        if (r18 == null) goto L42;
        String r21 = r18.avatar;
    L43:
        r20.append(r21);
        r20.append(com.yy.base.utils.x1.s(75));
        com.yy.base.imageloader.g.S(r19, r20.toString(), R.drawable.icon_default_photo, R.drawable.icon_default_photo);
        YYTextView r22 = this.u;
        if (r22 == null) goto L49;
        if (r6 == null) goto L48;
        r15 = Integer.valueOf(r6.getWinStreakNum());
    L48:
        r22.setText(String.valueOf(r15));
    L49:
        if (r6 == null) goto L55;
        ChallengeLv r23 = r6.getChallengeLv();
        if (r23 == null) goto L55;
        int r24 = r23.getResultWinIcon();
        YYImageView r25 = this.y;
        if (r25 == null) goto L55;
        r25.setBackgroundResource(r24);
    L55:
        if (r6 == null) goto L61;
        ChallengeLv r26 = r6.getChallengeLv();
        if (r26 == null) goto L61;
        int r27 = r26.getResultWinBottom();
        YYImageView r28 = this.z;
        if (r28 == null) goto L61;
        r28.setBackgroundResource(r27);
    L61:
        com.yy.hiyo.channel.cbase.channelhiido.a r29 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        if (r6 == null) goto L65;
        String r30 = r6.getGid();
        if (r30 == null) goto L65;
    L66:
        if (r6 == null) goto L68;
        r1 = r6.getWinStreakNum();
    L68:
        r29.i1(r30, r1);
        return;
    L65:
        r30 = "";
        goto L66
    L42:
        r21 = null;
    L38:
        r18 = null;
        goto L39
    }
}
