package com.yy.hiyo.component.publicscreen.msg;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.publicscreen.FamilyChannelRecDiamondMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PlanTicketMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.holder.c1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    @NotNull
    private final Context a;

    @Nullable
    private final ViewGroup b;

    @NotNull
    private final BaseImMsg c;

    @Nullable
    private View d;

    @Nullable
    private RecycleImageView e;

    @Nullable
    private YYTextView f;

    public c(@NotNull Context r2, @Nullable ViewGroup r3, @NotNull BaseImMsg r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    private final void a() {
        BaseImMsg r0 = this.c;
        if ((r0 instanceof PureTextMsg) == false) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L9;
        com.yy.base.imageloader.g.Q(this.e, r0.getAvatarUrl());
        return;
    L9:
        if ((r0 instanceof FamilyChannelRecDiamondMsg) == true) goto L11;
        return;
    L11:
        if (((FamilyChannelRecDiamondMsg) r0).getSendDiamondContent() == null) goto L15;
        c1.a r2 = c1.t;
        com.yy.hiyo.channel.cbase.publicscreen.f r3 = ((FamilyChannelRecDiamondMsg) this.c).getSendDiamondContent();
        Intrinsics.e(r3);
        long r4 = r3.f();
    L13:
        r2.a(r4, this.e);
        return;
    L15:
        if (((FamilyChannelRecDiamondMsg) this.c).getReceDiamondContent() == null) goto L20;
        r2 = c1.t;
        com.yy.hiyo.channel.cbase.publicscreen.e r5 = ((FamilyChannelRecDiamondMsg) this.c).getReceDiamondContent();
        Intrinsics.e(r5);
        r4 = r5.d();
        goto L13
    L20:
        return;
    L5:
        r1 = r0 instanceof PlanTicketMsg;
        goto L6
    }

    private final CharSequence b() {
        BaseImMsg r0 = this.c;
        if ((r0 instanceof PureTextMsg) == false) goto L7;
        return ((PureTextMsg) r0).getMsgText();
    L7:
        if ((r0 instanceof PlanTicketMsg) == false) goto L11;
        return x0.k(R.string.title_send_a_channel);
    L11:
        if ((r0 instanceof FamilyChannelRecDiamondMsg) == true) goto L13;
        return "";
    L13:
        return c1.t.d((FamilyChannelRecDiamondMsg) r0);
    }

    @Nullable
    public View c() {
        if (this.d != null) goto L20;
        View r0 = LayoutInflater.from(this.a).inflate(R.layout.family_msg_fliper, this.b, false);
        this.d = r0;
        YYTextView r1 = null;
        if (r0 == null) goto L7;
        RecycleImageView r2 = (RecycleImageView) r0.findViewById(R.id.iv_entry);
    L8:
        this.e = r2;
        View r3 = this.d;
        if (r3 == null) goto L11;
        r1 = (YYTextView) r3.findViewById(R.id.tv_content);
    L11:
        this.f = r1;
        if (r1 == null) goto L15;
        r1.setText(b());
    L15:
        a();
        View r4 = this.d;
        if (r4 == null) goto L20;
        r4.setTag(this);
        goto L20
    L7:
        r2 = null;
    L20:
        return this.d;
    }
}
