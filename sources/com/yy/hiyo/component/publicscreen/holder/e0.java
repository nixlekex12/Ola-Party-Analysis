package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.style.LeadingMarginSpan;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChannelNearbyPeopleMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeTextView;
import com.yy.weight.image.CircleImageView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 extends d<ChannelNearbyPeopleMsg> {
    private final int r;

    @Nullable
    private final YYButton s;

    @Nullable
    private final CircleImageView t;

    @Nullable
    private final YYThemeTextView u;

    public e0(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, true);
        this.r = com.yy.base.utils.x0.d(R.dimen.dp_30);
        YYButton r0 = (YYButton) r3.findViewById(R.id.nearbySayHi);
        this.s = r0;
        this.t = (CircleImageView) r3.findViewById(R.id.nearbyHead);
        this.u = (YYThemeTextView) r3.findViewById(R.id.nearbyMsg);
        if (r0 == null) goto L6;
        r0.setOnClickListener(new d0(this));
        return;
    }

    public static /* synthetic */ void e0(e0 r0, View r1) {
        f0(r0, r1);
    }

    private static final void f0(e0 r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.getAdapterPosition() != (-1)) goto L5;
        return;
    L5:
        ChannelNearbyPeopleMsg r5 = r3.E();
        if (r5 == null) goto L11;
        com.yy.hiyo.component.publicscreen.callback.e r6 = r3.d;
        if (r6 == null) goto L12;
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.S;
        r0.obj = new Pair(r5.getUser(), r5.getSendMsg());
        r6.b(r0);
        return;
    L12:
        return;
    }

    private final void h0(String r5) {
        SpannableStringBuilder r0 = new SpannableStringBuilder(r5);
        r0.setSpan(new LeadingMarginSpan.Standard(this.r, 0), 0, r0.length(), 17);
        YYThemeTextView r6 = this.u;
        if (r6 == null) goto L7;
        r6.setText(r0);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        g0((ChannelNearbyPeopleMsg) r1, r2);
    }

    public void g0(@Nullable ChannelNearbyPeopleMsg r3, int r4) {
        super.A(r3, r4);
        if (r3 == null) goto L10;
        CircleImageView r5 = this.t;
        String r0 = r3.getUser().avatar;
        if (r3.getUser().sex != 0) goto L7;
        int r1 = R.drawable.icon_avatar_default_female;
    L8:
        com.yy.base.imageloader.g.K(r5, r0, r1);
        h0(r3.getTip());
        return;
    L7:
        r1 = R.drawable.icon_avatar_default_male;
        goto L8
    }
}
