package com.yy.hiyo.channel.plugins.family.home.view;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.plugins.family.databinding.n;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends BaseItemBinder.a<com.yy.hiyo.channel.component.setting.data.i> {

    @NotNull
    private final n b;

    public f(@NotNull n r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((com.yy.hiyo.channel.component.setting.data.i) r1);
    }

    public void v(@NotNull com.yy.hiyo.channel.component.setting.data.i r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        CircleImageView r0 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mMemberPortrait");
        YYTextView r1 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mMemberNickName");
        boolean r3 = true;
        if (r8.d() != 2) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
        r0.setBackgroundResource(R.drawable.family_member_add);
        r1.setText(x0.k(R.string.channel_setting_add));
        return;
    L8:
        com.yy.hiyo.channel.component.setting.data.g r4 = r8.c();
        String r5 = null;
        if (r4 == null) goto L13;
        UserInfoKS r6 = r4.c();
        if (r6 == null) goto L13;
        String r7 = r6.avatar;
    L14:
        if (r7 == null) goto L16;
        com.yy.base.imageloader.g.K(r0, r7, R.drawable.icon_avatar_default_female);
    L16:
        com.yy.hiyo.channel.component.setting.data.g r9 = r8.c();
        if (r9 == null) goto L21;
        UserInfoKS r10 = r9.c();
        if (r10 == null) goto L21;
        String r11 = r10.nick;
    L22:
        com.yy.hiyo.channel.component.setting.data.g r12 = r8.c();
        if (r12 == null) goto L29;
        ChannelUser r13 = r12.a();
        if (r13 == null) goto L29;
        if (r13.isShowChannelNick != true) goto L29;
    L30:
        if (r3 == false) goto L45;
        com.yy.hiyo.channel.component.setting.data.g r14 = r8.c();
        if (r14 == null) goto L36;
        ChannelUser r15 = r14.a();
        if (r15 == null) goto L36;
        String r16 = r15.remark;
    L38:
        if (r.e(r16) == true) goto L45;
        com.yy.hiyo.channel.component.setting.data.g r17 = r8.c();
        if (r17 == null) goto L44;
        ChannelUser r18 = r17.a();
        if (r18 == null) goto L44;
        r5 = r18.remark;
    L44:
        r11 = r5;
    L36:
        r16 = null;
    L45:
        if (r11 == null) goto L49;
        r1.setText(r11);
        return;
    L49:
        return;
    L29:
        r3 = false;
    L21:
        r11 = null;
    L13:
        r7 = null;
        goto L14
    L5:
        r2 = false;
        goto L6
    }
}
