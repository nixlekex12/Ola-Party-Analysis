package com.yy.hiyo.channel.plugins.audiopk.room.seat;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.audiopk.widget.theme.ThemeImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class k extends YYConstraintLayout {

    @NotNull
    private final List<AudioPkSeatItemView> d;
    private boolean f;
    private int g;

    @NotNull
    private final AudioPkSeatItemView h;

    @NotNull
    private final AudioPkSeatItemView i;

    @NotNull
    private final AudioPkSeatItemView j;

    @NotNull
    private final AudioPkSeatItemView k;

    @NotNull
    private final AudioPkSeatItemView l;

    @NotNull
    private final AudioPkSeatItemView m;

    @NotNull
    private final AudioPkSeatItemView n;

    @NotNull
    private final AudioPkSeatItemView o;

    @NotNull
    private final ThemeImageView p;

    @NotNull
    private final YYImageView q;

    @NotNull
    private final YYImageView r;

    public k(@NotNull Context r11, @NotNull com.yy.hiyo.channel.component.seat.b r12) {
        Intrinsics.checkNotNullParameter(r11, "context");
        Intrinsics.checkNotNullParameter(r12, "callback");
        super(r11);
        this.g = 99;
        View.inflate(r11, getLayoutId(), this);
        View r13 = findViewById(R.id.own_seat_1);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.own_seat_1)");
        AudioPkSeatItemView r14 = (AudioPkSeatItemView) r13;
        this.h = r14;
        View r0 = findViewById(R.id.own_seat_2);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.own_seat_2)");
        AudioPkSeatItemView r1 = (AudioPkSeatItemView) r0;
        this.i = r1;
        View r2 = findViewById(R.id.own_seat_3);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.own_seat_3)");
        AudioPkSeatItemView r3 = (AudioPkSeatItemView) r2;
        this.j = r3;
        View r4 = findViewById(R.id.own_seat_4);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.own_seat_4)");
        AudioPkSeatItemView r5 = (AudioPkSeatItemView) r4;
        this.k = r5;
        View r6 = findViewById(R.id.other_seat_1);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.other_seat_1)");
        AudioPkSeatItemView r7 = (AudioPkSeatItemView) r6;
        this.l = r7;
        View r8 = findViewById(R.id.other_seat_2);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.other_seat_2)");
        AudioPkSeatItemView r9 = (AudioPkSeatItemView) r8;
        this.m = r9;
        View r10 = findViewById(R.id.other_seat_3);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.other_seat_3)");
        AudioPkSeatItemView r15 = (AudioPkSeatItemView) r10;
        this.n = r15;
        View r16 = findViewById(R.id.other_seat_4);
        Intrinsics.checkNotNullExpressionValue(r16, "findViewById(R.id.other_seat_4)");
        AudioPkSeatItemView r17 = (AudioPkSeatItemView) r16;
        this.o = r17;
        View r18 = findViewById(R.id.seat_background);
        Intrinsics.checkNotNullExpressionValue(r18, "findViewById(R.id.seat_background)");
        this.p = (ThemeImageView) r18;
        View r19 = findViewById(R.id.own_pk_result_iv);
        Intrinsics.checkNotNullExpressionValue(r19, "findViewById(R.id.own_pk_result_iv)");
        this.q = (YYImageView) r19;
        View r20 = findViewById(R.id.other_pk_result_iv);
        Intrinsics.checkNotNullExpressionValue(r20, "findViewById(R.id.other_pk_result_iv)");
        this.r = (YYImageView) r20;
        List<AudioPkSeatItemView> r21 = r.p(new AudioPkSeatItemView[]{r14, r1, r3, r5, r7, r9, r15, r17});
        this.d = r21;
        setClipChildren(false);
        setClipToPadding(false);
        Iterator<T> r22 = r21.iterator();
    L4:
        if (r22.hasNext() == false) goto L6;
        ((AudioPkSeatItemView) r22.next()).L3(r12);
        goto L4
    L6:
        Iterator<T> r110 = this.d.subList(4, 8).iterator();
    L8:
        if (r110.hasNext() == false) goto L10;
        ((AudioPkSeatItemView) r110.next()).K3(false);
        goto L8
    }

    public final void W7(int r4, @NotNull SeatItem r5) {
        Intrinsics.checkNotNullParameter(r5, "seatItem");
        AudioPkSeatItemView r6 = (AudioPkSeatItemView) r.k0(this.d, r4);
        if (r6 == null) goto L6;
        AudioPkSeatItemView.T3(r6, r5, false, 2, null);
        return;
    }

    public final void destroy() {
        List<AudioPkSeatItemView> r0 = this.d;
        if (r0 == null) goto L8;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        ((AudioPkSeatItemView) r1.next()).destroy();
        goto L6
    L10:
        return;
    }

    public int getLayoutId() {
        return R.layout.layout_channel_audio_pk_seat;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void la(@Nullable List<? extends SeatItem> r7) {
        if (this.f == true) goto L8;
        if (r7 == null) goto L8;
        SeatItem r0 = (SeatItem) r.k0(r7, 0);
        if (r0 == null) goto L8;
        this.f = true;
        ThemeImageView r2 = this.p;
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.b r3 = com.yy.hiyo.channel.plugins.audiopk.widget.theme.b.a;
        r2.setThemeBuilder(r3.E(r3.w(), r0.theme));
    L8:
        if (r7 == null) goto L19;
        Iterator<T> r8 = r7.iterator();
        int r1 = 0;
    L11:
        if (r8.hasNext() == false) goto L23;
        Object r4 = r8.next();
        int r5 = r1 + 1;
        if (r1 >= 0) goto L15;
        r.v();
    L15:
        SeatItem r6 = (SeatItem) r4;
        AudioPkSeatItemView r9 = (AudioPkSeatItemView) r.k0(this.d, r1);
        if (r9 == null) goto L18;
        AudioPkSeatItemView.T3(r9, r6, false, 2, null);
    L18:
        r1 = r5;
        goto L11
    L23:
        return;
    }

    @Nullable
    public final AudioPkSeatItemView r3(int r2) {
        if (r2 >= 0) goto L4;
        return null;
    L4:
        if (r2 < this.d.size()) goto L7;
        return null;
    L7:
        return this.d.get(r2);
    }

    public final void s3() {
        com.yy.weight.extensions.k.E(this.q);
        com.yy.weight.extensions.k.E(this.r);
    }

    public final void setOnSeatItemListener(@NotNull com.yy.hiyo.channel.component.seat.k.a r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        Iterator<T> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((AudioPkSeatItemView) r0.next()).setListener(r3);
        goto L4
    }

    public final void setPkState(int r3) {
        this.g = r3;
        Iterator<T> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((AudioPkSeatItemView) r0.next()).setPkState(r3);
        goto L4
    }

    public final void t3(boolean r3) {
        com.yy.weight.extensions.k.Y(this.q);
        com.yy.weight.extensions.k.Y(this.r);
        if (r3 == false) goto L5;
        this.q.setImageResource(R.drawable.audio_pk_icon_punish_win);
        this.r.setImageResource(R.drawable.audio_pk_icon_punish_lose);
        return;
    L5:
        this.q.setImageResource(R.drawable.audio_pk_icon_punish_lose);
        this.r.setImageResource(R.drawable.audio_pk_icon_punish_win);
    }
}
