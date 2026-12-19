package com.yy.hiyo.channel.component.robot.viewholder;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.hiyo.channel.base.bean.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c extends com.yy.hiyo.channel.component.robot.viewholder.a {

    @Nullable
    private a b;

    public interface a {
        void s1(@NotNull r r1);
    }

    public c(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }

    public static /* synthetic */ void w(c r0, r r1, View r2) {
        x(r0, r1, r2);
    }

    private static final void x(c r0, r r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        a r3 = r0.b;
        if (r3 == null) goto L6;
        r3.s1(r1);
        return;
    }

    @Override // com.yy.hiyo.channel.component.robot.viewholder.a, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((r) r1);
    }

    @Override // com.yy.hiyo.channel.component.robot.viewholder.a
    public void v(@NotNull final r r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.v(r4);
        View r0 = this.itemView.findViewById(R.id.mAddRobot);
        boolean r1 = r4.l;
        Intrinsics.checkNotNullExpressionValue(r0, "addRobotBut");
        if (r1 == false) goto L9;
        if (r0.getVisibility() == 0) goto L7;
        r0.setVisibility(0);
    L7:
        r0.setOnClickListener(new b(this, r4));
        return;
    L9:
        if (r0.getVisibility() == 8) goto L13;
        r0.setVisibility(8);
        return;
    }

    public final void y(@Nullable a r1) {
        this.b = r1;
    }
}
