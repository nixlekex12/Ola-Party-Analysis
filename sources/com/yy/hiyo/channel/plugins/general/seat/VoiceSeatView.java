package com.yy.hiyo.channel.plugins.general.seat;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import com.live.party.R;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.j0;
import com.yy.appbase.service.t;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.component.base.util.PrivilegeHelper;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.widget.StrokeTextView;
import com.yy.weight.WaveView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.uinfo.api.uinfo.ESexType;

/* JADX INFO: loaded from: classes7.dex */
public class VoiceSeatView extends HorizontalScrollView {
    private static final String g = null;

    @ColorInt
    private static final int h = 0;

    @ColorInt
    private static final int i = 0;

    @ColorInt
    private static final int j = 0;
    private static final int k = 0;
    private static final int l = 0;
    private List<View> a;
    private com.yy.hiyo.channel.component.seat.k.a b;
    private HeadFrameType c;
    private com.yy.hiyo.channel.cbase.context.c d;
    private YYLinearLayout f;

    class a implements View.OnClickListener {
        final /* synthetic */ SeatItem a;
        final /* synthetic */ VoiceSeatView b;

        a(VoiceSeatView r1, SeatItem r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (VoiceSeatView.d(this.b) == null) goto L6;
            VoiceSeatView.d(this.b).a1(this.a);
            return;
        }
    }

    class b implements j0 {
        final /* synthetic */ HeadFrameImageView a;
        final /* synthetic */ SeatItem b;
        final /* synthetic */ VoiceSeatView c;

        b(VoiceSeatView r1, HeadFrameImageView r2, SeatItem r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.j0
        public void n(List<Integer> r6) {
            if (r6 != null) goto L7;
            m.l("VoiceSeatView", "initAvatar getSingleHeadFrame list null", new Object[0]);
            return;
        L7:
            if (r6.size() != 0) goto L11;
            m.l("VoiceSeatView", "initAvatar getSingleHeadFrame list size 0", new Object[0]);
            return;
        L11:
            if (this.a != null) goto L13;
            return;
        L13:
            if (com.yy.base.g.f == false) goto L16;
            m.l("VoiceSeatView", "initAvatar getSingleHeadFrame uid:%s, headFrame:%s", new Object[]{Long.valueOf(this.b.uid), r6.get(0)});
        L16:
            if (r6.get(0).intValue() != 0) goto L19;
            this.a.setHeadFrame(null);
            return;
        L19:
            this.a.setFrameWidthAndHeight(VoiceSeatView.e());
            this.a.Fc(((t) ServiceManagerProxy.d().U(t.class)).JD(r6.get(0).intValue()), 0.9f);
        }
    }

    static {
        g = x1.s(75);
        h = Color.parseColor("#28d5a5");
        i = Color.parseColor("#ffc102");
        j = Color.parseColor("#38B95F");
        int r0 = ((a1.f().m() - w0.d(64.0f)) - w0.d(54.0f)) / 7;
        k = r0;
        l = r0 - w0.d(6.0f);
    }

    public VoiceSeatView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.a = new ArrayList();
        m();
    }

    public VoiceSeatView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = new ArrayList();
        m();
    }

    public static /* synthetic */ void a(StrokeTextView r0, Boolean r1) {
        o(r0, r1);
    }

    public static /* synthetic */ void b(StrokeTextView r0, String r1) {
        n(r0, r1);
    }

    public static /* synthetic */ void c(VoiceSeatView r0, StrokeTextView r1, com.yy.hiyo.wallet.base.privilege.bean.b r2) {
        r0.p(r1, r2);
    }

    static /* synthetic */ com.yy.hiyo.channel.component.seat.k.a d(VoiceSeatView r0) {
        return r0.b;
    }

    static /* synthetic */ int e() {
        return l;
    }

    private com.yy.framework.core.ui.gradienttextview.a g(com.yy.hiyo.wallet.base.privilege.bean.b r5) {
        ArrayList r0 = new ArrayList();
        if (r.f(r5.b()) == true) goto L9;
        Iterator<String> r1 = r5.b().iterator();
    L6:
        if (r1.hasNext() == false) goto L9;
        r0.add(Integer.valueOf(com.yy.base.utils.i.e(r1.next())));
    L9:
        return new com.yy.framework.core.ui.gradienttextview.a(r5.e(), r5.c(), r0, r5.f());
    }

    private void i(SeatItem r5, HeadFrameImageView r6) {
        if (r5 == null) goto L7;
        if (r6 == null) goto L8;
        r6.setTag(Long.valueOf(r5.uid));
        ((t) ServiceManagerProxy.d().U(t.class)).at(r5.uid, new b(this, r6, r5));
        q(r5, r6);
        com.yy.weight.press.c.c(r6.getCircleImageView(), 1.0f);
        return;
    L8:
        return;
    }

    private void j(SeatItem r3, RecycleImageView r4) {
        if (r3 == null) goto L13;
        if (r4 != null) goto L6;
        return;
    L6:
        if (r3.isMicForbidden() == false) goto L9;
        r4.setVisibility(0);
        r4.setImageResource(R.drawable.icon_voiceforbid);
        return;
    L9:
        if (r3.isMicOpen() == true) goto L11;
        r4.setImageResource(R.drawable.icon_voiceoff);
        r4.setVisibility(0);
        return;
    L11:
        r4.setVisibility(8);
        return;
    }

    private void k(SeatItem r4, final StrokeTextView r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        r(r4.userInfo.nick, r5, r4.nobleColor.f());
        com.yy.hiyo.channel.cbase.context.c r0 = this.d;
        if (r0 == null) goto L8;
        r4.nickNameColor.j(r0.G2(), new i(r5));
        r4.isNoble.j(this.d.G2(), new j(r5));
        r4.nobleColor.j(this.d.G2(), new k(this, r5));
        return;
    }

    private void l(WaveView r3, int r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        r3.setDuration(2000);
        r3.setStyle(Paint.Style.FILL);
        r3.setMaxRadiusRate(1.4f);
        r3.setInterpolator(new androidx.interpolator.view.animation.c());
        r3.setInitialRadius(r4 / 2);
    }

    private void m() {
        setHorizontalScrollBarEnabled(false);
        this.c = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p0();
        this.f = new YYLinearLayout(getContext());
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(-1, -2);
        this.f.setLayoutParams(r1);
        this.f.setOrientation(0);
        this.f.setPadding(w0.d(13.0f), 0, 0, 0);
        addView(this.f);
        com.yy.base.event.kvo.a.a(this.c, this, "onMyHeadFrameTypeUpdate");
    }

    private static /* synthetic */ void n(StrokeTextView r1, String r2) {
        if (p1.G(r2) == false) goto L6;
        r1.setTextColor(com.yy.base.utils.i.e(r2));
        return;
    }

    private static /* synthetic */ void o(StrokeTextView r0, Boolean r1) {
        if (r1.booleanValue() == false) goto L5;
        r0.setStrokeWidth(w0.d(1.0f));
        r0.setTextColor(com.yy.base.utils.i.e("#FF4A6D"));
        r0.setStrokeColor(-1);
        boolean r2 = true;
    L6:
        r0.setNeedStroke(r2);
        return;
    L5:
        r0.setTextColor(com.yy.base.utils.i.e("#999999"));
        r2 = false;
        goto L6
    }

    private /* synthetic */ void p(StrokeTextView r1, com.yy.hiyo.wallet.base.privilege.bean.b r2) {
        s(r1, r2);
    }

    private void q(SeatItem r6, HeadFrameImageView r7) {
        if (r7.getTag(R.id.channel_seat_view_id) == null) goto L8;
        if (((String) r7.getTag(R.id.channel_seat_view_id)).equals(r6.userInfo.avatar) == false) goto L8;
        return;
    L8:
        if (r6.userInfo.sex != ESexType.ESTFemale.getValue()) goto L10;
        int r1 = R.drawable.icon_avatar_default_female;
    L11:
        com.yy.base.imageloader.g.s0(r7.getCircleImageView(), r6.userInfo.avatar + g).q(x0.e(r1)).h(r1).m();
        r7.setTag(R.id.channel_seat_view_id, r6.userInfo.avatar);
        return;
    L10:
        r1 = R.drawable.icon_avatar_default_male;
        goto L11
    }

    private void r(String r1, StrokeTextView r2, com.yy.hiyo.wallet.base.privilege.bean.b r3) {
        r2.setText(r1);
        s(r2, r3);
    }

    private void s(StrokeTextView r2, com.yy.hiyo.wallet.base.privilege.bean.b r3) {
        if (PrivilegeHelper.a.g().x(r3) == false) goto L5;
        r2.setStrokeWidth(w0.d(1.0f));
        r2.setStrokeColor(-1);
        r2.setNeedStroke(true);
        r2.setGradientColor(g(r3));
        return;
    L5:
        r2.setTextColor(com.yy.base.utils.i.e("#999999"));
        r2.setNeedStroke(false);
        com.yy.framework.core.ui.gradienttextview.c.a.a(r2);
    }

    public View f(int r2) {
        if (this.a.size() > r2) goto L7;
        return null;
    L7:
        return (HeadFrameImageView) this.a.get(r2).findViewById(R.id.iv_voice_seat_avatar);
    }

    public int getViewSize() {
        return this.a.size();
    }

    public View h(int r2) {
        if (r2 >= 0) goto L4;
    L6:
        return null;
    L4:
        if (r2 >= this.a.size()) goto L6;
        return this.a.get(r2);
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public void onMyHeadFrameTypeUpdate(com.yy.base.event.kvo.b r8) {
        if (this.a.size() != 0) goto L5;
        return;
    L5:
        HeadFrameImageView r0 = (HeadFrameImageView) this.a.get(0).findViewById(R.id.iv_voice_seat_avatar);
        if (((Long) r0.getTag()).longValue() == com.yy.appbase.account.b.n()) goto L8;
        return;
    L8:
        m.l("VoiceSeatView", "SeatItemHolder onMyHeadFrameTypeUpdate:%s", new Object[]{Integer.valueOf((int) ((HeadFrameType) r8.t()).headFrameType)});
        r0.Fc(((t) ServiceManagerProxy.d().U(t.class)).JD((int) ((HeadFrameType) r8.t()).headFrameType), 0.9f);
    }

    public void setOnSeatItemListener(com.yy.hiyo.channel.component.seat.k.a r1) {
        this.b = r1;
    }

    public void setPageContext(com.yy.hiyo.channel.cbase.context.c r1) {
        this.d = r1;
    }

    public void setSeatData(List<SeatItem> r8) {
        int r0 = 0;
        if (r8 != null) goto L5;
    L20:
        m.l("VoiceSeatView", "setSeatCount zero", new Object[0]);
        return;
    L5:
        if (r8.size() == 0) goto L20;
        int r1 = r8.size();
        int r2 = k;
        this.f.removeAllViews();
    L8:
        if (r0 >= r1) goto L19;
        SeatItem r3 = r8.get(r0);
        if (this.a.size() != 0) goto L13;
    L11:
        View r4 = View.inflate(getContext(), R.layout.item_voice_seat_view_channel, null);
        this.a.add(r4);
    L15:
        this.f.addView(r4);
        r4.setOnClickListener(new a(this, r3));
        LinearLayout.LayoutParams r5 = (LinearLayout.LayoutParams) r4.getLayoutParams();
        r5.width = r2;
        if (r0 <= 0) goto L18;
        r5.leftMargin = w0.d(9.0f);
    L18:
        com.yy.weight.e.e(r5);
        HeadFrameImageView r6 = (HeadFrameImageView) r4.findViewById(R.id.iv_voice_seat_avatar);
        int r7 = l;
        r6.setFrameWidthAndHeight(r7);
        i(r3, r6);
        StrokeTextView r9 = (StrokeTextView) r4.findViewById(R.id.tv_nick_name);
        r9.setMaxWidth(r7);
        k(r3, r9);
        j(r3, (RecycleImageView) r4.findViewById(R.id.rv_micIcon));
        WaveView r10 = (WaveView) r4.findViewById(R.id.wv_speak_anim);
        ViewGroup.LayoutParams r11 = r10.getLayoutParams();
        r11.width = r7;
        r11.height = r7;
        l(r10, r7);
        r0 = r0 + 1;
        goto L8
    L13:
        if (this.a.size() <= r0) goto L11;
        r4 = this.a.get(r0);
        goto L15
    }

    public void t(int r3) {
        if (this.a.size() > r3) goto L5;
        return;
    L5:
        WaveView r0 = (WaveView) this.a.get(r3).findViewById(R.id.wv_speak_anim);
        int r1 = j;
        r0.setColor(r1);
        r0.o();
        ((HeadFrameImageView) this.a.get(r3).findViewById(R.id.iv_voice_seat_avatar)).getCircleImageView().setBorderColor(r1);
    }

    public void u(int r3) {
        if (this.a.size() > r3) goto L5;
        return;
    L5:
        ((WaveView) this.a.get(r3).findViewById(R.id.wv_speak_anim)).p();
        ((HeadFrameImageView) this.a.get(r3).findViewById(R.id.iv_voice_seat_avatar)).getCircleImageView().setBorderColor(android.R.color.transparent);
    }

    public void v(int r1, SeatItem r2) {
        this.a.size();
    }
}
