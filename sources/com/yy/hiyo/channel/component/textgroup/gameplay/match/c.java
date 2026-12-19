package com.yy.hiyo.channel.component.textgroup.gameplay.match;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.r;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends RecyclerView.Adapter<a> {
    private boolean i;

    @NotNull
    private final List<UserInfoKS> j;

    public static final class a extends RecyclerView.a0 {

        @NotNull
        private final YYTextView b;

        @NotNull
        private final YYImageView c;

        @NotNull
        private final CircleImageView d;

        public a(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            super(r3);
            View r0 = r3.findViewById(R.id.tv_name);
            Intrinsics.checkNotNullExpressionValue(r0, "view.findViewById(R.id.tv_name)");
            this.b = (YYTextView) r0;
            View r1 = r3.findViewById(R.id.iv_gender);
            Intrinsics.checkNotNullExpressionValue(r1, "view.findViewById(R.id.iv_gender)");
            this.c = (YYImageView) r1;
            View r4 = r3.findViewById(R.id.civ_avatar);
            Intrinsics.checkNotNullExpressionValue(r4, "view.findViewById(R.id.civ_avatar)");
            this.d = (CircleImageView) r4;
        }

        @NotNull
        public final CircleImageView s() {
            return this.d;
        }

        @NotNull
        public final YYImageView t() {
            return this.c;
        }

        @NotNull
        public final YYTextView u() {
            return this.b;
        }
    }

    public c(@Nullable List<UserInfoKS> r3) {
        this.j = new ArrayList();
        if (r.f(r3) == true) goto L11;
        Intrinsics.e(r3);
        Iterator<UserInfoKS> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L11;
        UserInfoKS r0 = r4.next();
        if (r0 == null) goto L6;
        this.j.add(r0);
    L11:
        if (getItemCount() <= 8) goto L13;
        boolean r5 = true;
    L14:
        this.i = r5;
        return;
    L13:
        r5 = false;
        goto L14
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return r.t(this.j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        r((a) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return s(r1, r2);
    }

    public void r(@NotNull a r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "holder");
        UserInfoKS r7 = this.j.get(r6);
        if (r7 == null) goto L18;
        r5.u().setText(r7.nick);
        CircleImageView r0 = r5.s();
        int r1 = r7.sex;
        ESexType r2 = ESexType.ESTFemale;
        if (r1 != r2.getValue()) goto L7;
        String r3 = "#ffFF4A6D";
    L8:
        r0.setBorderColor(i.e(r3));
        YYImageView r4 = r5.t();
        if (r7.sex != r2.getValue()) goto L11;
        int r8 = R.drawable.icon_channel_game_match_female;
    L12:
        r4.setImageResource(r8);
        CircleImageView r9 = r5.s();
        String r10 = r7.avatar + x1.s(75);
        if (r7.sex != r2.getValue()) goto L15;
        int r11 = R.drawable.icon_avatar_default_female;
    L16:
        g.R(r9, r10, r11);
        return;
    L15:
        r11 = R.drawable.icon_avatar_default_male;
        goto L16
    L11:
        r8 = R.drawable.icon_channel_game_match_male;
        goto L12
    L7:
        r3 = "#ff4098FF";
        goto L8
    }

    @NotNull
    public a s(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        if (this.i == false) goto L5;
        LayoutInflater r5 = LayoutInflater.from(r3.getContext());
        int r1 = R.layout.item_team_game_player_small;
    L6:
        View r6 = r5.inflate(r1, r3, false);
        Intrinsics.checkNotNullExpressionValue(r6, "view");
        return new a(r6);
    L5:
        r5 = LayoutInflater.from(r3.getContext());
        r1 = R.layout.item_team_game_player_big;
        goto L6
    }
}
