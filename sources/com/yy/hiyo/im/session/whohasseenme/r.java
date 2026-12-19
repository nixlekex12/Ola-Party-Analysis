package com.yy.hiyo.im.session.whohasseenme;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.AccessRecordDbBean;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.util.i0;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.v;
import com.yy.hiyo.im.session.databinding.j1;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.api.accessrecords.EPage;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class r extends BaseItemBinder.ViewHolder<AccessRecordDbBean> {

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    private final YYTextView A() {
        return (YYTextView) this.f.getValue();
    }

    private final YYTextView B() {
        return (YYTextView) this.c.getValue();
    }

    private final YYTextView C() {
        return (YYTextView) this.g.getValue();
    }

    private final void D(long r3) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r3));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.C()));
        r0.setSource(0);
        v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r0);
    }

    private final void E(String r4) {
        i0 r0 = i0.a;
        Drawable r1 = x0.e(r0.b(r4));
        y().setText(r0.a(r4));
        y().setCompoundDrawablesRelativeWithIntrinsicBounds(r1, null, null, null);
    }

    private static final void G(r r9, AccessRecordDbBean r10, View r11) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        Intrinsics.checkNotNullParameter(r10, "$data");
        r9.D(r10.i());
        com.yy.hiyo.im.session.base.report.a.a.i(r10.i(), r10.b(), "", "");
    }

    private static final void H(AccessRecordDbBean r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "$data");
        Message r6 = Message.obtain();
        Bundle r0 = new Bundle();
        r0.putLong("target_uid", r4.i());
        r0.putInt("im_page_source", 12);
        r6.setData(r0);
        r6.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        v.r().n(r6);
        com.yy.hiyo.im.session.base.report.a.a.j(r4.i(), r4.b());
    }

    private final void I(long r4) {
        if (r4 != 1) goto L5;
        int r5 = R.drawable.icon_male_white;
    L6:
        Drawable r6 = x0.e(r5);
        B().setCompoundDrawablesRelativeWithIntrinsicBounds(r6, null, null, null);
        YYTextView r7 = B();
        if (r4 != 1) goto L9;
        int r8 = R.drawable.male_bg;
    L10:
        r7.setBackgroundResource(r8);
        B().setText(String.valueOf(com.yy.base.utils.m.e(getData().d())));
        return;
    L9:
        r8 = R.drawable.female_bg;
        goto L10
    L5:
        r5 = R.drawable.icon_female_white;
        goto L6
    }

    public static /* synthetic */ void s(AccessRecordDbBean r0, View r1) {
        H(r0, r1);
    }

    public static /* synthetic */ void t(r r0, AccessRecordDbBean r1, View r2) {
        G(r0, r1, r2);
    }

    private final String u(int r2) {
        if (r2 != EPage.kEPageSocial.getValue()) goto L6;
        int r3 = R.string.tips_who_has_seen_me_access_from_social;
    L21:
        String r4 = x0.k(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(resId)");
        return r4;
    L6:
        if (r2 != EPage.kEPageAddress.getValue()) goto L9;
        r3 = R.string.tips_who_has_seen_me_access_from_address;
        goto L21
    L9:
        if (r2 != EPage.kEPageGame.getValue()) goto L12;
        r3 = R.string.tips_who_has_seen_me_access_from_game;
        goto L21
    L12:
        if (r2 != EPage.kEPageSearch.getValue()) goto L15;
        r3 = R.string.tips_who_has_seen_me_access_from_search;
        goto L21
    L15:
        if (r2 != EPage.kEPageChannel.getValue()) goto L18;
        r3 = R.string.tips_who_has_seen_me_access_from_channel;
        goto L21
    L18:
        if (r2 != EPage.kEPageDiscover.getValue()) goto L20;
        r3 = R.string.tips_who_has_seen_me_access_from_discover;
        goto L21
    L20:
        r3 = R.string.tips_who_has_seen_me_access_from_other;
        goto L21
    }

    private final YYTextView v() {
        return (YYTextView) this.i.getValue();
    }

    private final CircleImageView w() {
        return (CircleImageView) this.b.getValue();
    }

    private final YYTextView y() {
        return (YYTextView) this.d.getValue();
    }

    private final YYTextView z() {
        return (YYTextView) this.h.getValue();
    }

    public void F(@NotNull final AccessRecordDbBean r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        z().setText(r8.f());
        com.yy.base.imageloader.g.R(w(), r8.c() + x1.s(75), com.yy.appbase.ui.utils.b.a((int) r8.h()));
        I(r8.h());
        String r0 = r8.d();
        Intrinsics.checkNotNullExpressionValue(r0, "data.birthday");
        E(r0);
        w().setOnClickListener(new n(this, r8));
        Drawable r1 = x0.e(R.drawable.icon_who_has_seen_me_say_hi);
        int r2 = w0.d(16.0f);
        r1.setBounds(0, 0, r2, r2);
        A().setCompoundDrawables(r1, null, null, null);
        this.itemView.setOnClickListener(new o(r8));
        com.yy.hiyo.im.session.viewmodel.n.R(C(), r8.b() * ((long) 1000), false);
        v().setText(u(r8.a()));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(AccessRecordDbBean r1) {
        F(r1);
    }

    @NotNull
    public final j1 x() {
        return null;
    }
}
