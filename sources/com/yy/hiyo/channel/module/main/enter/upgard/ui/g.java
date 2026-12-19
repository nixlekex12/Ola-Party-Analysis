package com.yy.hiyo.channel.module.main.enter.upgard.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.util.x;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends RecyclerView.Adapter<j> {

    @NotNull
    private final List<UserInfoKS> i;

    public g() {
        this.i = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        r((j) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return s(r1, r2);
    }

    public void r(@NotNull j r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "viewHolder");
        UserInfoKS r7 = this.i.get(r6);
        CircleImageView r0 = r5.s();
        String r1 = null;
        if (r7 == null) goto L5;
        String r2 = r7.avatar;
    L6:
        com.yy.base.imageloader.g.R(r0, r2, R.drawable.icon_avatar_default_female);
        YYTextView r3 = r5.v();
        if (r7 == null) goto L9;
        String r4 = r7.nick;
    L10:
        r3.setText(x.b(r4, 15));
        CircleImageView r8 = r5.s();
        if (r7 == null) goto L13;
        String r9 = r7.avatar;
    L14:
        com.yy.base.imageloader.g.Q(r8, r9);
        boolean r10 = false;
        if (r7 != null) goto L17;
    L19:
        if (r10 == false) goto L21;
        RecycleImageView r11 = r5.t();
        int r12 = R.drawable.icon_profile_card_female;
    L22:
        com.yy.base.imageloader.g.P(r11, r12);
        StringBuilder r13 = new StringBuilder();
        if (r7 == null) goto L25;
        String r14 = r7.birthday;
    L26:
        r13.append(com.yy.base.utils.m.e(r14));
        r13.append(", ");
        if (r7 == null) goto L29;
        String r15 = r7.lastLoginLocation;
    L31:
        if (r.e(r15) == true) goto L35;
        if (r7 == null) goto L34;
        r1 = r7.lastLoginLocation;
    L34:
        r13.append(r1);
    L36:
        r5.u().setText(r13.toString());
        return;
    L35:
        r13.append(x0.k(R.string.profile_no_location));
        goto L36
    L29:
        r15 = null;
        goto L31
    L25:
        r14 = null;
        goto L26
    L21:
        r11 = r5.t();
        r12 = R.drawable.icon_profile_card_male;
        goto L22
    L17:
        if (r7.sex != 0) goto L19;
        r10 = true;
        goto L19
    L13:
        r9 = null;
        goto L14
    L9:
        r4 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    @NotNull
    public j s(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        View r5 = LayoutInflater.from(r3.getContext()).inflate(R.layout.item_upgard_member, r3, false);
        Intrinsics.checkNotNullExpressionValue(r5, "view");
        return new j(r5);
    }

    public final void setData(@NotNull List<? extends UserInfoKS> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.i.clear();
        this.i.addAll(r2);
    }
}
