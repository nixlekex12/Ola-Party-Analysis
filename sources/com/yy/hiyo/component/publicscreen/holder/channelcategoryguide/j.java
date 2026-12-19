package com.yy.hiyo.component.publicscreen.holder.channelcategoryguide;

import android.view.View;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ChannelRobotoIntroduceMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.callact.ActInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends com.yy.hiyo.component.publicscreen.holder.e<ChannelRobotoIntroduceMsg> {

    @NotNull
    public static final a u = null;

    @Nullable
    private ActInfo s;

    @NotNull
    private final Runnable t;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        u = new a(null);
    }

    public j(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super(r2, true);
        this.t = new i(this);
    }

    public static /* synthetic */ void i0(j r0) {
        k0(r0);
    }

    private static final void k0(j r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ActInfo r4 = r3.s;
        if (r4 == null) goto L6;
        com.yy.hiyo.cactivity.base.report.a.a.g("appoint_note_show", r4.cid, r4.act_id);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void M() {
        super.M();
        u.X(this.t, 500);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void N() {
        super.N();
        u.Z(this.t);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        j0((ChannelRobotoIntroduceMsg) r1);
    }

    public void j0(@Nullable ChannelRobotoIntroduceMsg r3) {
        super.P(r3);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "robot_mes_show"));
    }
}
