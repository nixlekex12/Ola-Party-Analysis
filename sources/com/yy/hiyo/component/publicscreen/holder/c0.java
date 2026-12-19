package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ChannelActivityCardMsg;
import com.yy.weight.image.RoundConerImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.ActMsg;
import net.ihago.channel.srv.callact.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 extends e<ChannelActivityCardMsg> {

    @NotNull
    public static final a z = null;

    @NotNull
    private final TextView s;

    @NotNull
    private final RoundConerImageView t;

    @NotNull
    private final YYTextView u;

    @NotNull
    private final YYTextView v;

    @NotNull
    private final View w;

    @Nullable
    private ActInfo x;

    @NotNull
    private final Runnable y;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        z = new a(null);
    }

    public c0(@NotNull View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super(r2, r3);
        View r4 = this.itemView.findViewById(R.id.tvTitle);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById<YYTextView>(R.id.tvTitle)");
        this.s = (TextView) r4;
        View r5 = this.itemView.findViewById(R.id.activityCover);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById<Ro…View>(R.id.activityCover)");
        this.t = (RoundConerImageView) r5;
        View r6 = this.itemView.findViewById(R.id.tvActivityName);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById<YY…iew>(R.id.tvActivityName)");
        this.u = (YYTextView) r6;
        View r7 = this.itemView.findViewById(R.id.tvTime);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById<YYTextView>(R.id.tvTime)");
        this.v = (YYTextView) r7;
        View r8 = this.itemView.findViewById(R.id.contentBg);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById<View>(R.id.contentBg)");
        this.w = r8;
        if (r3 == false) goto L5;
        int r9 = R.drawable.shape_challenge_self_7978fa;
    L6:
        r8.setBackgroundResource(r9);
        this.itemView.setOnClickListener(new a0(this));
        this.y = new b0(this);
        return;
    L5:
        r9 = R.drawable.shape_challenge_win_7978fa;
        goto L6
    }

    public static /* synthetic */ void i0(c0 r0) {
        m0(r0);
    }

    public static /* synthetic */ void j0(c0 r0, View r1) {
        k0(r0, r1);
    }

    private static final void k0(c0 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ActInfo r4 = r2.x;
        if (r4 == null) goto L9;
        String r5 = CommonExtensionsKt.h(r4.jump_url);
        if (r5 == null) goto L7;
        ((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).nO(r5);
    L7:
        com.yy.hiyo.cactivity.base.report.a.a.g("appoint_note_click", r4.cid, r4.act_id);
        return;
    }

    private static final void m0(c0 r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ActInfo r4 = r3.x;
        if (r4 == null) goto L6;
        com.yy.hiyo.cactivity.base.report.a.a.g("appoint_note_show", r4.cid, r4.act_id);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void M() {
        super.M();
        com.yy.base.taskexecutor.u.X(this.y, 500);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void N() {
        super.N();
        com.yy.base.taskexecutor.u.Z(this.y);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        l0((ChannelActivityCardMsg) r1);
    }

    public void l0(@Nullable ChannelActivityCardMsg r7) {
        super.P(r7);
        if (r7 == null) goto L20;
        ActMsg r8 = r7.getChannelActivityBean();
        if (r8 == null) goto L21;
        int r0 = r8.uri.intValue();
        if (r0 != Uri.UriActCreate.getValue()) goto L11;
        this.s.setText(com.yy.base.utils.x0.k(R.string.channel_activity_card_msg_title_create));
        ActInfo r9 = r8.act_create_msg.act_info;
    L9:
        this.x = r9;
    L16:
        ActInfo r10 = this.x;
        if (r10 == null) goto L22;
        com.yy.base.imageloader.g.Q(this.t, r10.cover);
        this.u.setText(r10.name);
        YYTextView r1 = this.v;
        StringBuilder r2 = new StringBuilder();
        com.yy.base.utils.d r3 = com.yy.base.utils.d.a;
        Long r4 = r10.start_at;
        Intrinsics.checkNotNullExpressionValue(r4, "start_at");
        r2.append(r3.e(r4.longValue(), "yyyyMMdd HHmm"));
        r2.append(" - ");
        Long r11 = r10.end_at;
        Intrinsics.checkNotNullExpressionValue(r11, "end_at");
        r2.append(r3.e(r11.longValue(), "yyyyMMdd HHmm"));
        r1.setText(r2.toString());
        return;
    L22:
        return;
    L11:
        if (r0 != Uri.UriActEnd.getValue()) goto L14;
        this.s.setText(com.yy.base.utils.x0.k(R.string.channel_activity_card_msg_title_end));
        r9 = r8.act_end_msg.act_info;
        goto L9
    L14:
        if (r0 == Uri.UriActCancel.getValue()) goto L16;
        Uri.UriActStart.getValue();
        goto L16
    L21:
        return;
    }
}
