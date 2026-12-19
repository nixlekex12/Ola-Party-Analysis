package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.cbase.publicscreen.msg.RevenueBottomBtnMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeTextView;
import java.util.Iterator;
import java.util.List;
import net.ihago.money.api.comnotify.ResourceType;
import net.ihago.money.api.roommsg.RichTxt;
import net.ihago.money.api.roommsg.RoomMsgStyleBottom;

/* JADX INFO: loaded from: classes5.dex */
public class a2 extends d<RevenueBottomBtnMsg> {
    private RecycleImageView r;
    private RecycleImageView s;
    private RecycleImageView t;
    private YYThemeTextView u;
    private YYThemeTextView v;
    private YYTextView w;
    private View x;

    public a2(@NonNull View r3) {
        super(r3, false);
        this.r = (RecycleImageView) r3.findViewById(R.id.startChallengeAvatar);
        this.s = (RecycleImageView) r3.findViewById(R.id.gameIcon);
        this.t = (RecycleImageView) r3.findViewById(R.id.giftIcon);
        this.u = (YYThemeTextView) r3.findViewById(R.id.giftCount);
        YYThemeTextView r0 = (YYThemeTextView) r3.findViewById(R.id.startChallengeTip);
        this.v = r0;
        r0.setMovementMethod(com.yy.appbase.ui.utils.c.a());
        this.w = (YYTextView) r3.findViewById(R.id.accept);
        this.x = r3.findViewById(R.id.sp);
        this.w.setOnClickListener(new z1(this));
    }

    public static /* synthetic */ void e0(a2 r0, View r1) {
        r0.lambda$new$0(r1);
    }

    private void g0(RoomMsgStyleBottom r9) {
        List<RichTxt> r0 = r9.rich_txts;
        if (r0 != null) goto L5;
    L22:
        this.v.setText(r9.body);
        return;
    L5:
        if (r0.isEmpty() == true) goto L22;
        SpannableStringBuilder r1 = new SpannableStringBuilder(r9.body);
        com.yy.weight.utils.f r7 = new com.yy.weight.utils.f(this.itemView.getContext(), this.v.getResources());
        Iterator<RichTxt> r10 = r9.rich_txts.iterator();
    L9:
        if (r10.hasNext() == false) goto L20;
        RichTxt r2 = r10.next();
        if (r2.value.res_type.intValue() == ResourceType.kResTypeTxt.getValue()) goto L12;
        if (r2.value.res_type.intValue() != ResourceType.kResTypeJPG.getValue()) goto L9;
        r7.m(r2.key, r1, r2.value.res_value, this.v, false);
        goto L9
    L12:
        String r3 = r2.key;
        String r4 = r2.value.res_value;
        if (r2.color.isEmpty() == false) goto L15;
        String r5 = "#0b0505";
    L16:
        r7.r(r3, r4, r5, r1);
        goto L9
    L15:
        r5 = r2.color;
        goto L16
    L20:
        this.v.setText(r1);
    }

    private /* synthetic */ void lambda$new$0(View r2) {
        if (E().getMsgStyleBottom().button == null) goto L6;
        ((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).nO(E().getMsgStyleBottom().button.jump_url);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        f0((RevenueBottomBtnMsg) r1, r2);
    }

    public void f0(RevenueBottomBtnMsg r4, int r5) {
        super.A(r4, r5);
        if (r4.getMsgStyleBottom().left_res == null) goto L8;
        if (r4.getMsgStyleBottom().left_res.res_type.intValue() != ResourceType.kResTypeJPG.getValue()) goto L8;
        com.yy.base.imageloader.g.D(this.r, r4.getMsgStyleBottom().left_res.res_value, 25, 25, R.drawable.profile_default_header);
    L8:
        if (r4.getMsgStyleBottom().right_res == null) goto L13;
        if (r4.getMsgStyleBottom().right_res.res_type.intValue() != ResourceType.kResTypeJPG.getValue()) goto L13;
        com.yy.base.imageloader.g.D(this.s, r4.getMsgStyleBottom().right_res.res_value, 25, 25, R.drawable.profile_default_header);
    L13:
        if (r4.getMsgStyleBottom().bottom_res == null) goto L18;
        if (r4.getMsgStyleBottom().bottom_res.res_type.intValue() != ResourceType.kResTypeJPG.getValue()) goto L18;
        com.yy.base.imageloader.g.D(this.t, r4.getMsgStyleBottom().bottom_res.res_value, 25, 25, R.drawable.profile_default_header);
    L18:
        if (r4.getMsgStyleBottom().button == null) goto L23;
        if (r4.getMsgStyleBottom().button.btn_color.isEmpty() == true) goto L23;
        Drawable r6 = com.yy.base.utils.x0.e(R.drawable.shape_ffc102_24dp);
        androidx.core.graphics.drawable.a.n(r6, com.yy.base.utils.i.e(r4.getMsgStyleBottom().button.btn_color));
        this.w.setBackgroundDrawable(r6);
    L23:
        if (r4.getMsgStyleBottom().button != null) goto L25;
    L27:
        this.u.setText(r4.getMsgStyleBottom().bottom_txt);
        g0(r4.getMsgStyleBottom());
        View r7 = this.x;
        if (r7 == null) goto L37;
        com.yy.hiyo.component.publicscreen.theme.c r8 = this.f;
        if (r8 != null) goto L32;
        return;
    L32:
        if (r8.C2() != 1) goto L34;
        int r9 = 0;
    L35:
        r7.setVisibility(r9);
        return;
    L34:
        r9 = 4;
        goto L35
    L37:
        return;
    L25:
        if (r4.getMsgStyleBottom().button.btn_txt.isEmpty() == true) goto L27;
        this.w.setText(r4.getMsgStyleBottom().button.btn_txt);
        goto L27
    }
}
