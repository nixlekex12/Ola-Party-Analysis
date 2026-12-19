package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.drawable.Drawable;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.Party3dVerUpgradeMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class q4 extends d<Party3dVerUpgradeMsg> {

    @NotNull
    private final YYTextView r;

    @NotNull
    private final YYTextView s;

    public q4(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, false);
        View r0 = r3.findViewById(R.id.tvMsgTip);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.tvMsgTip)");
        this.r = (YYTextView) r0;
        View r4 = r3.findViewById(R.id.updateBt);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.updateBt)");
        YYTextView r5 = (YYTextView) r4;
        this.s = r5;
        r5.setOnClickListener(new p4(this));
    }

    public static /* synthetic */ void e0(q4 r0, View r1) {
        f0(r0, r1);
    }

    private static final void f0(q4 r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Message r5 = Message.obtain();
        r5.what = com.yy.appbase.a.t;
        r5.getData().putString("auto_download", r3.E().getGid());
        r5.getData().putString("source", "1");
        com.yy.framework.core.v.r().a(com.yy.appbase.a.d.d1);
        com.yy.framework.core.v.r().v(r5);
        r3.h0(r3.E().getGid(), r3.E().getMCid());
    }

    private final com.yy.yylite.commonbase.hiido.a g0(String r2) {
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "obtain().eventId(eventId)");
        return r3;
    }

    private final void h0(String r4, String r5) {
        com.yy.yylite.commonbase.hiido.i.O(g0("20028823").p("function_id", "upgrade_button_click").p("game_id", r4).p("room_id", r5));
    }

    private final void i0(String r4, String r5) {
        com.yy.yylite.commonbase.hiido.i.O(g0("20028823").p("function_id", "upgrade_reminder_show").p("game_id", r4).p("room_id", r5));
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        j0((Party3dVerUpgradeMsg) r1);
    }

    public void j0(@Nullable Party3dVerUpgradeMsg r8) {
        super.P(r8);
        SpannableString r0 = new SpannableString(com.yy.base.utils.x0.k(R.string.tips_party_3d_ver_upgrade));
        Drawable r1 = com.yy.base.utils.x0.e(R.drawable.icon_party_3d_ver_upgrade);
        r1.setBounds(0, 0, com.yy.base.utils.w0.d(30.0f), com.yy.base.utils.w0.d(30.0f));
        r0.setSpan(new com.yy.weight.d(r1, 2, 0.0f, com.yy.base.utils.w0.d(3.0f)), 0, 1, 33);
        this.r.setText(r0);
        String r2 = null;
        if (r8 == null) goto L5;
        String r3 = r8.getGid();
    L6:
        if (r8 == null) goto L8;
        r2 = r8.getMCid();
    L8:
        i0(r3, r2);
        return;
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected void z() {
        this.r.setMovementMethod(null);
        this.r.setSingleLine();
        this.r.setEllipsize(TextUtils.TruncateAt.END);
    }
}
