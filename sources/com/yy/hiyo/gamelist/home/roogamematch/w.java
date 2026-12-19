package com.yy.hiyo.gamelist.home.roogamematch;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.widget.RoundedImageView;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.image.CircleImageView;
import java.text.DecimalFormat;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class w extends RecyclerView.a0 {

    @NotNull
    private final DecimalFormat b;

    @Nullable
    private Function1<? super Integer, Unit> c;

    @Nullable
    private Function1<? super Integer, Unit> d;

    @NotNull
    private final YYButton f;

    @NotNull
    private final RoundedImageView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private final YYTextView j;

    @NotNull
    private final CircleImageView k;

    @NotNull
    private final YYTextView l;

    @NotNull
    private final YYTextView m;

    public w(@NotNull View r9) {
        Intrinsics.checkNotNullParameter(r9, "itemView");
        super(r9);
        this.b = new DecimalFormat("#.##");
        View r0 = r9.findViewById(R.id.joinBtn);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.joinBtn)");
        YYButton r1 = (YYButton) r0;
        this.f = r1;
        View r2 = r9.findViewById(R.id.userAvatar);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.userAvatar)");
        RoundedImageView r3 = (RoundedImageView) r2;
        this.g = r3;
        View r4 = r9.findViewById(R.id.userName);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.userName)");
        YYTextView r5 = (YYTextView) r4;
        this.h = r5;
        View r6 = r9.findViewById(R.id.maleTv);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.maleTv)");
        YYTextView r7 = (YYTextView) r6;
        this.i = r7;
        View r8 = r9.findViewById(R.id.femaleTv);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.femaleTv)");
        YYTextView r10 = (YYTextView) r8;
        this.j = r10;
        View r11 = r9.findViewById(R.id.gameCover);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.id.gameCover)");
        this.k = (CircleImageView) r11;
        View r12 = r9.findViewById(R.id.distanceTv);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.distanceTv)");
        YYTextView r13 = (YYTextView) r12;
        this.l = r13;
        View r14 = r9.findViewById(R.id.gameNameAndSeat);
        Intrinsics.checkNotNullExpressionValue(r14, "itemView.findViewById(R.id.gameNameAndSeat)");
        this.m = (YYTextView) r14;
        r9.setOnClickListener(new s(this));
        r1.setOnClickListener(new t(this));
        r3.setOnClickListener(new u(this));
        r5.setOnClickListener(new v(this));
        Drawable r15 = x0.e(R.drawable.ic_male_room_match_label);
        r15.setBounds(0, 0, CommonExtensionsKt.d(8).intValue(), CommonExtensionsKt.d(8).intValue());
        r7.setCompoundDrawablesRelative(r15, null, null, null);
        Drawable r16 = x0.e(R.drawable.ic_female_room_match_lable);
        r16.setBounds(0, 0, CommonExtensionsKt.d(8).intValue(), CommonExtensionsKt.d(8).intValue());
        r10.setCompoundDrawablesRelative(r16, null, null, null);
        Drawable r17 = x0.e(R.drawable.ic_location_room_match_label);
        r17.setBounds(0, 0, CommonExtensionsKt.d(8).intValue(), CommonExtensionsKt.d(8).intValue());
        r13.setCompoundDrawablesRelative(r17, null, null, null);
    }

    public static /* synthetic */ void s(w r0, View r1) {
        y(r0, r1);
    }

    public static /* synthetic */ void t(w r0, View r1) {
        x(r0, r1);
    }

    public static /* synthetic */ void u(w r0, View r1) {
        w(r0, r1);
    }

    public static /* synthetic */ void v(w r0, View r1) {
        z(r0, r1);
    }

    private static final void w(w r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Function1<? super Integer, Unit> r3 = r1.c;
        if (r3 == null) goto L8;
        int r4 = r1.getAdapterPosition();
        if (r4 == (-1)) goto L9;
        r3.invoke(Integer.valueOf(r4));
        return;
    L9:
        return;
    }

    private static final void x(w r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Function1<? super Integer, Unit> r3 = r1.c;
        if (r3 == null) goto L8;
        int r4 = r1.getAdapterPosition();
        if (r4 == (-1)) goto L9;
        r3.invoke(Integer.valueOf(r4));
        return;
    L9:
        return;
    }

    private static final void y(w r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Function1<? super Integer, Unit> r3 = r1.d;
        if (r3 == null) goto L8;
        int r4 = r1.getAdapterPosition();
        if (r4 == (-1)) goto L9;
        r3.invoke(Integer.valueOf(r4));
        return;
    L9:
        return;
    }

    private static final void z(w r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Function1<? super Integer, Unit> r3 = r1.d;
        if (r3 == null) goto L8;
        int r4 = r1.getAdapterPosition();
        if (r4 == (-1)) goto L9;
        r3.invoke(Integer.valueOf(r4));
        return;
    L9:
        return;
    }

    public final void A(@NotNull com.yy.hiyo.gamelist.home.roogamematch.bean.c r8) {
        Intrinsics.checkNotNullParameter(r8, "player");
        com.yy.base.imageloader.g.R(this.g, r8.j(), R.drawable.icon_avatar_default_female);
        com.yy.base.imageloader.g.Q(this.k, r8.d());
        this.h.setText(r8.k());
        int r0 = r8.f();
        if (r0 == 0) goto L7;
        if (r0 == 1) goto L6;
        this.i.setVisibility(8);
        this.j.setVisibility(8);
    L10:
        if (r8.c() >= 0.01f) goto L12;
        this.l.setVisibility(8);
    L13:
        this.m.setText(r8.e() + " | " + x0.l(R.string.tip_seats_number, new Object[]{Integer.valueOf(r8.h())}));
        return;
    L12:
        this.l.setVisibility(0);
        this.l.setText(x0.l(R.string.title_channel_same_city_distance_km, new Object[]{this.b.format(Float.valueOf(r8.c()))}));
        goto L13
    L6:
        this.i.setVisibility(0);
        this.j.setVisibility(8);
        YYTextView r1 = this.i;
    L8:
        r1.setText(String.valueOf(r8.a()));
        goto L10
    L7:
        this.i.setVisibility(8);
        this.j.setVisibility(0);
        r1 = this.j;
        goto L8
    }

    public final void B(@Nullable Function1<? super Integer, Unit> r1) {
        this.d = r1;
    }

    public final void C(@Nullable Function1<? super Integer, Unit> r1) {
        this.c = r1;
    }
}
