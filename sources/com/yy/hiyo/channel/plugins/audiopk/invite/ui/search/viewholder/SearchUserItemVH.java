package com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.viewholder;

import android.text.SpannableStringBuilder;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.utils.b;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.recyclerview.a;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.k;
import com.yy.hiyo.channel.plugins.audiopk.invite.ui.l;
import com.yy.hiyo.search.base.d;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class SearchUserItemVH extends a<k> {
    private final YYTextView b;
    private final RoundImageView c;
    private final YYTextView d;
    private final YYTextView f;

    @Nullable
    private k g;

    @Nullable
    private l h;

    public SearchUserItemVH(@NotNull View r8) {
        Intrinsics.checkNotNullParameter(r8, "itemView");
        super(r8);
        YYTextView r1 = (YYTextView) r8.findViewById(R.id.statusTxt);
        this.b = r1;
        this.c = (RoundImageView) r8.findViewById(R.id.headerIcon);
        this.d = (YYTextView) r8.findViewById(R.id.nickname);
        this.f = (YYTextView) r8.findViewById(R.id.userVid);
        com.yy.weight.extensions.k.k(r1, 0, new AnonymousClass1(this), 1, null);
    }

    public static final /* synthetic */ l w(SearchUserItemVH r0) {
        return r0.h;
    }

    public static final /* synthetic */ k x(SearchUserItemVH r0) {
        return r0.g;
    }

    private final void z(int r2, String r3, int r4) {
        YYTextView r0 = this.b;
        r0.setBackgroundResource(r2);
        r0.setText(r3);
        r0.setTextColor(r4);
    }

    public void A(int r7, @NotNull k r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        this.g = r8;
        RoundImageView r9 = this.c;
        String r0 = r8.a() + x1.t(75, true);
        Long r1 = r8.c();
        if (r1 == null) goto L5;
        int r2 = (int) r1.longValue();
    L6:
        g.R(r9, r0, b.a(r2));
        YYTextView r10 = this.d;
        String r3 = r8.b();
        l r4 = this.h;
        String r5 = "";
        if (r4 == null) goto L10;
        String r6 = r4.a4();
        if (r6 == null) goto L10;
    L11:
        r10.setText(d.f(r3, r6, 0, 4, null));
        if (r8.e() != null) goto L14;
        YYTextView r11 = this.f;
        Intrinsics.checkNotNullExpressionValue(r11, "userVid");
        com.yy.weight.extensions.k.E(r11);
    L21:
        String r12 = x0.k(R.string.invite);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.invite)");
        z(R.drawable.shape_bg_ffb717_16dp, r12, -1);
        return;
    L14:
        SpannableStringBuilder r13 = new SpannableStringBuilder().append("ID: ");
        String r14 = r8.e().toString();
        l r15 = this.h;
        if (r15 == null) goto L20;
        String r16 = r15.a4();
        if (r16 == null) goto L20;
        r5 = r16;
    L20:
        this.f.setText(r13.append(d.f(r14, r5, 0, 4, null)));
        YYTextView r17 = this.f;
        Intrinsics.checkNotNullExpressionValue(r17, "userVid");
        com.yy.weight.extensions.k.Y(r17);
    L10:
        r6 = "";
        goto L11
    L5:
        r2 = 0;
        goto L6
    }

    @Override // com.yy.framework.core.ui.recyclerview.a
    public /* bridge */ /* synthetic */ void v(int r1, k r2) {
        A(r1, r2);
    }

    public final void y(@NotNull l r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.h = r2;
    }
}
