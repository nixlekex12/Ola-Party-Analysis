package com.yy.im.pushnotify;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.data.oas.OfficialAccountsDb;
import com.yy.appbase.data.oas.OfficialAccountsMsgDb;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.notify.NotifyPushToastInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.v;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.im.base.p;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class MessageToastView extends f implements View.OnClickListener {
    private static final int K = 0;
    private static final String L = null;
    private SVGAImageView A;
    private View B;
    private View C;
    private int D;
    private GameMessageModel E;
    private c F;
    private Map<String, Object> G;
    private NotifyPushToastInfo H;
    private com.yy.im.model.f I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f1014J;
    private Context o;
    private View p;
    private RoundImageView q;
    private YYTextView r;
    private YYTextView s;
    private YYTextView t;
    private YYLinearLayout u;
    private YYLinearLayout v;
    private YYTextView w;
    private CircleImageView x;
    private CircleImageView y;
    private View z;

    @Retention(RetentionPolicy.SOURCE)
    public @interface NotifyPushType {
    }

    class a implements com.yy.base.callback.a<Spannable> {
        final /* synthetic */ MessageToastView a;

        a(MessageToastView r1) {
            this.a = r1;
        }

        public void a(Spannable r2) {
            MessageToastView.Uc(this.a).setText(r2);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Spannable r1) {
            a(r1);
        }
    }

    class b implements Runnable {
        final /* synthetic */ MessageToastView a;

        b(MessageToastView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MessageToastView.Vc(this.a) == null) goto L6;
            MessageToastView.Vc(this.a).C8();
            return;
        }
    }

    public interface c {
        void Bi(String r1);

        void Bm(GameMessageModel r1);

        void C8();

        void NM(int r1);

        void Oc(NotifyPushToastInfo r1, int r2);

        void Xu();

        void eF(String r1);

        void lo(String r1, String r2, long r3, String r5, String r6);

        void nl(String r1, String r2, int r3);

        void tL(GameContextDef$JoinFrom r1);

        void uu();
    }

    static {
        K = w0.d(25.0f);
        L = x1.s(75);
    }

    public MessageToastView(Context r3, com.yy.appbase.notify.c r4, GameMessageModel r5) {
        super(r3);
        this.D = -1;
        this.E = r5;
        this.o = r3;
        this.p = LayoutInflater.from(r3).inflate(R.layout.layout_im_toast_window, this, true);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        setClipChildren(false);
        bd(this.p);
        setMPushLayoutAnimateListener(r4);
    }

    static /* synthetic */ YYTextView Uc(MessageToastView r0) {
        return r0.r;
    }

    static /* synthetic */ c Vc(MessageToastView r0) {
        return r0.F;
    }

    private void Yc(int r4, @NonNull Bundle r5) {
        if (r4 != 0) goto L4;
        return;
    L4:
        int r0 = 2;
        if (r4 == 1) goto L14;
        if (r4 == 2) goto L14;
        if (r4 != 3) goto L10;
    L15:
        r5.putInt("bbs_post_detail_do_action", r0);
        return;
    L10:
        if (r4 == 4) goto L14;
        if (r4 == 5) goto L14;
        r0 = 0;
    L14:
        r0 = 1;
        goto L15
    }

    private void ad(String r12, int r13) {
        IChainSpan r4 = ChainSpan.L().w(x0.l(R.string.summary_im_send_gift, new Object[]{String.valueOf(r13)}), new Object[]{com.yy.weight.span.f.d().e(13).c(-16777216).b()});
        String r6 = r12 + L;
        int r8 = K;
        r4.b("[gift]", r6, r8, r8, R.drawable.icon_gift_box, com.yy.weight.span.c.f()).y(new a(this)).build();
    }

    private void bd(View r4) {
        this.q = (RoundImageView) r4.findViewById(R.id.iv_im_toast_header);
        this.t = (YYTextView) r4.findViewById(R.id.tv_im_toast_action);
        this.r = (YYTextView) r4.findViewById(R.id.tv_im_toast_content);
        YYTextView r0 = (YYTextView) r4.findViewById(R.id.tv_im_toast_name);
        this.s = r0;
        r0.setTypeface(Typeface.defaultFromStyle(1));
        YYTextView r1 = this.t;
        FontUtils.FontType r2 = FontUtils.FontType.HagoTitle;
        r1.setTypeface(FontUtils.b(r2));
        this.B = r4.findViewById(R.id.iv_im_toast_friend_tag);
        this.C = r4.findViewById(R.id.content_layout);
        this.u = (YYLinearLayout) r4.findViewById(R.id.layout_normal);
        this.v = (YYLinearLayout) r4.findViewById(R.id.laout_wemeet_matches);
        this.w = (YYTextView) r4.findViewById(R.id.tv_wemeet_name);
        this.x = (CircleImageView) r4.findViewById(R.id.iv_wemeet_header1);
        this.y = (CircleImageView) r4.findViewById(R.id.iv_wemeet_header2);
        View r3 = r4.findViewById(R.id.toast_action_container);
        this.z = r3;
        r3.setOnClickListener(this);
        this.A = (SVGAImageView) r4.findViewById(R.id.im_toast_action_svga);
        FontUtils.d((YYTextView) r4.findViewById(R.id.tv_im_toast_action_v2), FontUtils.b(r2));
        this.t.setOnClickListener(this);
        this.C.setOnClickListener(null);
    }

    private void dd(boolean r4, int r5, String r6) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.OPEN_WINDOW_BBS_NOTICE_LIST;
        Bundle r1 = new Bundle();
        r0.setData(r1);
        r1.putBoolean("needBackToSquare", r4);
        r1.putInt("needBackToChannelPost", r5);
        r1.putString("needBackToChannelid", r6);
        v.r().v(r0);
    }

    private void ed(String r3, String r4, int r5, boolean r6, int r7, String r8) {
        Message r9 = Message.obtain();
        r9.what = com.yy.appbase.a.C0726a.b;
        Bundle r0 = new Bundle();
        r0.putSerializable("bbs_post_detail_postid", r4);
        r0.putInt("bbs_post_detail_from", 1);
        r0.putInt("bbs_post_detail_type", r5);
        r0.putBoolean("needBackToSquare", r6);
        r0.putInt("needBackToChannelPost", r7);
        r0.putString("needBackToChannelid", r8);
        r9.setData(r0);
        v.r().v(r9);
    }

    private void gd(String r4, boolean r5, int r6, String r7, int r8) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.C0726a.a;
        Bundle r1 = new Bundle();
        r1.putSerializable("bbs_post_detail_postid", r4);
        r1.putBoolean("needBackToSquare", r5);
        r1.putInt("needBackToChannelPost", r6);
        r1.putString("needBackToChannelid", r7);
        r1.putInt("bbs_post_detail_from", 7);
        Yc(r8, r1);
        r0.setData(r1);
        v.r().v(r0);
    }

    private void hd() {
        SVGAImageView r0 = this.A;
        if (r0 == null) goto L6;
        com.yy.framework.core.ui.svga.i.m(r0, "voice_game_room.svga", true);
        return;
    }

    private void id() {
        if ((this.G.get(RemoteMessageConst.DATA) instanceof com.yy.hiyo.im.session.base.data.b) == false) goto L10;
        com.yy.hiyo.im.session.base.data.b r0 = (com.yy.hiyo.im.session.base.data.b) this.G.get(RemoteMessageConst.DATA);
        if (r0.b() != null) goto L7;
        return;
    L7:
        if (r.f(r0.b().d()) == true) goto L12;
        OfficialAccountsDb r1 = r0.b();
        OfficialAccountsMsgDb r2 = r1.d().get(0);
        p.a.d(r1.g(), r2.c(), "3", false, 4, 1, 0);
        return;
    L12:
        return;
    }

    private void qd(NotifyPushToastInfo r3) {
        if (r3.getTextShowType() != 2) goto L5;
        ad(r3.getExtraString2(), r3.getPropsCount());
        return;
    L5:
        this.r.setText(r3.getPushContent());
    }

    @Override // com.yy.im.pushnotify.f
    public void Ec() {
        super.Ec();
        this.f1014J--;
        this.t.setText(this.H.getButtonText() + " (" + this.f1014J + "s)");
    }

    public void cd() {
        this.B.setVisibility(8);
    }

    @Override // com.yy.im.pushnotify.f
    @NonNull
    public View getContentLayout() {
        return this.C;
    }

    public String getPkId() {
        GameMessageModel r0 = this.E;
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.getPkId();
    }

    @Override // com.yy.im.pushnotify.f, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void kd(int r4, SpannableStringBuilder r5, String r6, String r7, int r8) {
        this.D = r4;
        this.u.setVisibility(0);
        this.v.setVisibility(8);
        this.r.setText(r5);
        this.s.setText(r6);
        this.C.setOnClickListener(null);
        if (r8 != 0) goto L5;
        int r9 = R.drawable.icon_avatar_default_female;
    L7:
        if (r7.isEmpty() == true) goto L10;
        com.yy.base.imageloader.g.R(this.q, r7 + x1.s(75), r9);
    L10:
        if (r4 != 0) goto L12;
    L43:
        this.t.setVisibility(0);
        YYTextView r10 = this.t;
        String r11 = x0.k(R.string.im_push_join);
    L44:
        r10.setText(r11);
        return;
    L12:
        if (r4 != 5) goto L14;
    L42:
        r10 = this.t;
        r11 = x0.k(R.string.btn_quiz_message_chat);
        goto L44
    L14:
        if (r4 == 6) goto L28;
        if (r4 != 8) goto L17;
        this.r.setText(r5);
        this.t.setVisibility(0);
        goto L42
    L17:
        if (r4 != 9) goto L19;
        this.r.setText(r5);
        goto L43
    L19:
        switch(r4) {
            case 11: goto L43;
            case 12: goto L25;
            case 13: goto L24;
            case 14: goto L24;
            case 15: goto L24;
            case 16: goto L22;
            case 17: goto L21;
            default: goto L48;
        };
    L21:
        this.s.setVisibility(8);
        com.yy.base.imageloader.g.R(this.q, "", R.drawable.icon_float_toast_hago_avatar);
        YYTextView r12 = this.r;
        CharSequence r13 = x0.k(R.string.tips_choose_prefer_game_type);
    L23:
        r12.setText(r13);
        this.t.setVisibility(0);
        r10 = this.t;
        r11 = x0.k(R.string.btn_game_officila_toast);
        goto L44
    L22:
        r12 = this.r;
        r13 = r5;
        goto L23
    L24:
        this.t.setVisibility(8);
        return;
    L25:
        com.yy.base.imageloader.g.P(this.q, R.drawable.icon_public_msg_avatar);
        r10 = this.t;
        r11 = x0.k(R.string.short_tips_tab_challenge);
        goto L44
    L48:
        return;
    L28:
        Spanned r14 = p1.v(R.string.tips_channel_invite_toast, new Object[0]);
        int r15 = -1;
        Map<String, Object> r16 = this.G;
        if (r16 == null) goto L36;
        if (r16.get("pluginMode") == null) goto L36;
        if ((this.G.get("pluginMode") instanceof Integer) == false) goto L36;
        r15 = ((Integer) this.G.get("pluginMode")).intValue();
    L36:
        if (r15 == 19) goto L38;
    L41:
        this.r.setText(r14);
        this.t.setVisibility(0);
        this.t.setText(x0.k(R.string.im_push_join));
        this.C.setOnClickListener(this);
        return;
    L38:
        if (Build.VERSION.SDK_INT < 24) goto L40;
        r14 = com.bytedance.adsdk.ugeno.component.text.a.a(x0.k(R.string.text_party3d_push_context), 0);
        goto L41
    L40:
        r14 = Html.fromHtml(x0.k(R.string.text_party3d_push_context));
        goto L41
    L5:
        r9 = R.drawable.icon_avatar_default_male;
        goto L7
    }

    public void od(int r4, String r5, String r6, String r7, int r8, int r9) {
        this.D = r4;
        this.u.setVisibility(8);
        this.v.setVisibility(0);
        this.w.setText(r5);
        int r10 = R.drawable.icon_avatar_default_female;
        if (r8 != 0) goto L5;
        int r11 = R.drawable.icon_avatar_default_female;
    L6:
        com.yy.base.imageloader.g.R(this.x, r6 + x1.s(75), r11);
        if (r9 == 0) goto L10;
        r10 = R.drawable.icon_avatar_default_male;
    L10:
        com.yy.base.imageloader.g.R(this.y, r7 + x1.s(75), r10);
        this.t.setText(x0.k(R.string.btn_im_push_wemeet_matches));
        return;
    L5:
        r11 = R.drawable.icon_avatar_default_male;
        goto L6
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r22) {
        YYTextView r1 = this.s;
        if (r1 != null) goto L5;
    L10:
        YYTextView r2 = this.r;
        if (r2 != null) goto L13;
    L17:
        c r3 = this.F;
        if (r3 == null) goto L20;
        r3.uu();
    L20:
        int r4 = r22.getId();
        long r5 = 0;
        if (r4 != R.id.tv_im_toast_action) goto L82;
        int r6 = this.D;
        if (r6 != 0) goto L28;
        c r7 = this.F;
        if (r7 == null) goto L79;
        r7.Bm(this.E);
    L79:
        boolean r8 = false;
    L80:
        Ac("onJumpClick", new Object[0]);
    L98:
        if (r8 == true) goto L100;
        Ac("onExitByClick", new Object[0]);
    L100:
        c r9 = this.F;
        if (r9 == null) goto L104;
        r9.Oc(this.H, r4);
        return;
    L104:
        return;
    L28:
        if (r6 != 2) goto L30;
    L76:
        c r10 = this.F;
        if (r10 == null) goto L79;
        r10.NM(r6);
        goto L79
    L30:
        if (r6 == 5) goto L76;
        if (r6 != 6) goto L48;
        if (this.F == null) goto L79;
        Map<String, Object> r11 = this.G;
        if (r11 == null) goto L79;
        String r12 = (String) r11.get("inviteUrl");
        if (p1.G(r12) == false) goto L43;
        com.yy.hiyo.channel.plugins.family.base.i r13 = com.yy.hiyo.channel.plugins.family.base.i.a;
        if (r13.b(r12) == false) goto L42;
        r12 = r13.a(r12, "8");
    L42:
        this.F.eF(r12);
        goto L79
    L43:
        Object r14 = this.G.get("fromUid");
        c r15 = this.F;
        String r16 = (String) this.G.get("roomId");
        String r17 = (String) this.G.get("roomToken");
        if (r14 == null) goto L46;
        r5 = ((Long) r14).longValue();
    L46:
        r15.lo(r16, r17, r5, (String) this.G.get("roomSource"), (String) this.G.get("invitationCode"));
        goto L79
    L48:
        if (r6 != 9) goto L50;
    L51:
        Map<String, Object> r18 = this.G;
        if (r18 == null) goto L57;
        c r19 = this.F;
        if (r19 == null) goto L79;
        r19.nl((String) r18.get("roomId"), (String) this.G.get("roomToken"), this.D);
    L57:
        if (r6 != 11) goto L62;
        c r20 = this.F;
        if (r20 == null) goto L79;
        r20.tL(GameContextDef$JoinFrom.FROM_DEEP_LINK);
        goto L79
    L62:
        if (r6 != 12) goto L67;
        c r21 = this.F;
        if (r21 == null) goto L79;
        r21.Xu();
        goto L79
    L67:
        if (r6 != 16) goto L74;
        if (this.F == null) goto L79;
        if ((this.G.get(RemoteMessageConst.Notification.URL) instanceof String) == false) goto L79;
        this.F.eF((String) this.G.get(RemoteMessageConst.Notification.URL));
        id();
        goto L79
    L74:
        if (r6 != 17) goto L79;
        Bc(false);
        r8 = true;
        u.X(new b(this), 300);
        goto L80
    L50:
        if (r6 != 10) goto L57;
    L82:
        if (r4 == R.id.content_layout) goto L84;
    L97:
        r8 = false;
        goto L98
    L84:
        if (this.D != 6) goto L97;
        if (this.F == null) goto L96;
        Map<String, Object> r23 = this.G;
        if (r23 == null) goto L96;
        String r24 = (String) r23.get("inviteUrl");
        if (p1.G(r24) == false) goto L92;
        this.F.Bi(r24);
        goto L96
    L92:
        Object r25 = this.G.get("fromUid");
        c r110 = this.F;
        String r111 = (String) this.G.get("roomId");
        String r112 = (String) this.G.get("roomToken");
        if (r25 == null) goto L95;
        r5 = ((Long) r25).longValue();
    L95:
        r110.lo(r111, r112, r5, (String) this.G.get("roomSource"), (String) this.G.get("invitationCode"));
    L96:
        Ac("onJumpClick", new Object[0]);
        goto L97
    L13:
        if (r2.getText() == null) goto L17;
        if (this.r.getVisibility() != 0) goto L17;
        StringBuilder r26 = new StringBuilder();
        r26.append("FloawToast:");
        YYTextView r27 = this.r;
    L9:
        r26.append(r27.getText().toString());
        com.yy.appbase.useractionstat.b.j(r26.toString());
        goto L17
    L5:
        if (r1.getText() == null) goto L10;
        if (this.s.getVisibility() != 0) goto L10;
        r26 = new StringBuilder();
        r26.append("FloawToast:");
        r27 = this.s;
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SVGAImageView r0 = this.A;
        if (r0 != null) goto L5;
    L7:
        Sc();
        Nc();
        return;
    L5:
        if (r0.m() == false) goto L7;
        this.A.I();
        goto L7
    }

    public void pd() {
        this.B.setVisibility(0);
    }

    public void rd(NotifyPushToastInfo r5) {
        this.H = r5;
        if (r5 != null) goto L6;
        return;
    L6:
        if (r5.getPushTittle() != null) goto L8;
        this.s.setVisibility(8);
    L10:
        if (r5.getPushType() != 4) goto L14;
        this.q.setType(1);
        this.q.setBorderRadius(w0.d(8.0f));
    L12:
        this.t.setVisibility(8);
        this.z.setVisibility(0);
        hd();
    L21:
        if (r5.getWhetherCountdown() == false) goto L24;
        this.f1014J = r5.getDuration() / 1000;
        this.t.setText(this.H.getButtonText() + " (" + this.f1014J + "s)");
        Oc();
    L24:
        if (TextUtils.isEmpty(r5.getPushContent()) == false) goto L26;
        this.r.setVisibility(8);
    L28:
        if (r5.getImgUrl() == null) goto L34;
        if (r5.getWhetherBlur() == false) goto L32;
        com.yy.base.imageloader.g.M(this.q, r5.getImgUrl() + x1.s(10), com.yy.appbase.ui.utils.b.b(r5.getSex()));
        return;
    L32:
        com.yy.base.imageloader.g.R(this.q, r5.getImgUrl() + x1.s(75), com.yy.appbase.ui.utils.b.b(r5.getSex()));
        return;
    L34:
        if (r5.getImgResId() == 0) goto L36;
        this.q.setBackgroundResource(r5.getImgResId());
        return;
    L36:
        this.q.setBackgroundResource(R.drawable.ico_hago);
        return;
    L26:
        qd(r5);
        goto L28
    L14:
        if (r5.getPushType() == 3) goto L12;
        this.t.setVisibility(0);
        this.z.setVisibility(8);
        if (TextUtils.isEmpty(r5.getButtonText()) == false) goto L19;
        this.t.setVisibility(8);
        goto L21
    L19:
        this.t.setText(r5.getButtonText());
        goto L21
    L8:
        this.s.setText(r5.getPushTittle());
        goto L10
    }

    public void setExtParam(Map<String, Object> r1) {
        this.G = r1;
    }

    public void setJumpBBSDetailsData(com.yy.im.model.f r1) {
        this.I = r1;
    }

    public void setOnNotifyPushClickListener(c r1) {
        this.F = r1;
    }

    @Override // com.yy.im.pushnotify.f
    public void uc() {
        c r0 = this.F;
        if (r0 == null) goto L5;
        r0.uu();
    L5:
        int r1 = this.D;
        if (r1 != 13) goto L21;
        com.yy.im.model.f r2 = this.I;
        if (r2 == null) goto L21;
        if (r2.j() == false) goto L14;
        String r4 = this.I.f();
        boolean r5 = this.I.c();
        int r6 = this.I.g();
        String r7 = this.I.a();
        int r8 = this.I.h();
    L12:
        gd(r4, r5, r6, r7, r8);
    L25:
        Bc(false);
    L30:
        if (this.F == null) goto L33;
        Bc(false);
        this.F.Oc(this.H, R.id.content_layout);
        return;
    L33:
        return;
    L14:
        if (this.I.i() == 0) goto L16;
        dd(this.I.c(), this.I.g(), this.I.a());
        goto L25
    L16:
        if (this.I.b() != 0) goto L18;
        ed(this.I.f(), this.I.d(), this.I.e(), this.I.c(), this.I.g(), this.I.a());
        goto L25
    L18:
        r4 = this.I.d();
        r5 = this.I.c();
        r6 = this.I.g();
        r7 = this.I.a();
        r8 = 0;
    L21:
        if (r1 != 14) goto L27;
        c r3 = this.F;
        if (r3 == null) goto L25;
        r3.Bi((String) this.G.get(RemoteMessageConst.Notification.URL));
        goto L25
    L27:
        if (r1 != 15) goto L30;
        ((i0) ServiceManagerProxy.c().U(i0.class)).FI(Uri.parse((String) this.G.get(RemoteMessageConst.Notification.URL)));
        goto L30
    }
}
