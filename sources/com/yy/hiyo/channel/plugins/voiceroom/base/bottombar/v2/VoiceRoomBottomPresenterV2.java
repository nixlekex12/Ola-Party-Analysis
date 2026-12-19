package com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.v2;

import android.graphics.Color;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.account.b;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.component.bottombar.f;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.VoiceRoomBottomPresenter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public class VoiceRoomBottomPresenterV2 extends VoiceRoomBottomPresenter {
    public VoiceRoomBottomPresenterV2() {
    }

    private final boolean O8() {
        return th(b.n());
    }

    public static /* synthetic */ void pj(VoiceRoomBottomPresenterV2 r0) {
        sj(r0);
    }

    private static final void sj(VoiceRoomBottomPresenterV2 r18) {
        Intrinsics.checkNotNullParameter(r18, "this$0");
        if (r18.isDestroyed() == false) goto L6;
        return;
    L6:
        if (r18.getChannel().R2().yf().mode == 400) goto L8;
        return;
    L8:
        f r0 = r18.xg();
        if (r0 == null) goto L13;
        View r1 = r0.getView();
        if (r1 == null) goto L13;
        View r2 = r1.findViewById(R.id.add_container);
    L14:
        if (r2 != null) goto L16;
        return;
    L16:
        if (r2.getVisibility() == 0) goto L18;
        return;
    L18:
        if (d1.g("key_boolean_has_guide_team_up_fill" + b.n(), false) == true) goto L23;
        FragmentActivity r3 = r18.getContext();
        String r4 = x0.k(R.string.tip_teamup_fill_in_guide);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.tip_teamup_fill_in_guide)");
        com.yy.appbase.ui.widget.bubble.a.d(r2, r3, r4, -1, 3000, 0, 0, 0, 0, 0, Color.parseColor("#333333"), 0, null, 7136, null);
        d1.u("key_boolean_has_guide_team_up_fill" + b.n(), true);
        return;
    L23:
        return;
    L13:
        r2 = null;
        goto L14
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void Ji() {
        if (O8() == false) goto L5;
    L18:
        f r0 = xg();
        if (r0 == null) goto L24;
        r0.setInputView(0);
        return;
    L24:
        return;
    L5:
        if (C8() == true) goto L18;
        e0 r1 = getChannel();
        if (r1 == null) goto L13;
        com.yy.hiyo.channel.base.service.d1 r2 = r1.t3();
        if (r2 == null) goto L13;
        if (r2.N() == true) goto L13;
        boolean r3 = true;
    L14:
        if (r3 == false) goto L18;
        f r4 = xg();
        if (r4 == null) goto L22;
        r4.setInputView(1);
        return;
    L22:
        return;
    L13:
        r3 = false;
        goto L14
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.VoiceRoomBottomPresenter, com.yy.hiyo.channel.component.bottombar.BottomPresenter, com.yy.hiyo.channel.component.bottombar.c0
    public boolean Oa() {
        return true;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.VoiceRoomBottomPresenter, com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void initView() {
        super.initView();
        tj();
        getContext().getWindow().setSoftInputMode(48);
    }

    protected final boolean qj() {
        if (t1() == false) goto L5;
    L16:
        return false;
    L5:
        if (C8() == true) goto L16;
        e0 r0 = getChannel();
        if (r0 == null) goto L13;
        com.yy.hiyo.channel.base.service.d1 r1 = r0.t3();
        if (r1 == null) goto L13;
        if (r1.N() == true) goto L13;
        boolean r2 = true;
    L14:
        if (r2 == false) goto L16;
        return true;
    L13:
        r2 = false;
        goto L14
    }

    public final void rj() {
        m.l("BottomPresenter", "showTeamUpGuide", new Object[0]);
        u.W(new a(this));
    }

    protected final boolean t1() {
        if (getChannel().t3().d4() != 10) goto L5;
        return true;
    L5:
        return false;
    }

    public void tj() {
        if (getChannel().R2().yf().isVideoMode() == false) goto L5;
    L24:
        f r0 = xg();
        if (r0 == null) goto L27;
        r0.setBgColor(0);
    L27:
        f r1 = xg();
        if (r1 == null) goto L30;
        r1.q3(R.drawable.bg_4d000000_circle, qj());
    L30:
        f r2 = xg();
        if (r2 == null) goto L36;
        r2.T1(R.drawable.bg_4d000000_20dp, 35);
        return;
    L36:
        return;
    L5:
        if (B() == 104) goto L24;
        if (getChannel().x().z0() == false) goto L15;
        f r3 = xg();
        if (r3 == null) goto L12;
        r3.setBgColor(0);
    L12:
        f r4 = xg();
        if (r4 == null) goto L21;
        r4.T1(R.drawable.bg_33ffffff_input, 35);
    L21:
        f r5 = xg();
        if (r5 == null) goto L34;
        r5.q3(0, qj());
        return;
    L34:
        return;
    L15:
        f r6 = xg();
        if (r6 == null) goto L18;
        r6.setBgColor(R.drawable.bg_bottom_white);
    L18:
        f r7 = xg();
        if (r7 == null) goto L21;
        r7.T1(R.drawable.bg_1a000000, 32);
        goto L21
    }
}
