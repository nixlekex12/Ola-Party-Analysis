package com.yy.hiyo.component.publicscreen.widge;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Message;
import android.text.Layout;
import android.text.SpannedString;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.n;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import biz.IMSecType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.j0;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.user.UserBBSMedalInfo;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.base.utils.p;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.bean.UserTagLocation;
import com.yy.hiyo.channel.base.bean.UserTagSource;
import com.yy.hiyo.channel.base.bean.d2;
import com.yy.hiyo.channel.base.bean.e2;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.base.bean.u1;
import com.yy.hiyo.channel.base.service.f0;
import com.yy.hiyo.channel.base.service.l;
import com.yy.hiyo.channel.base.widget.FansBadgeView;
import com.yy.hiyo.channel.base.widget.UserTagsLayout;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.bean.MedalConfig;
import com.yy.hiyo.component.publicscreen.bean.MsgExtInfo;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeTextView;
import com.yy.weight.FlowLayout;
import com.yy.weight.span.ChainSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.ihago.ktv.srv.popularity.PopLevelAwardConfig;
import net.ihago.medal.srv.mgr.MedalInfo;
import net.ihago.money.api.usercard.ECardType;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class BaseUserTitleView extends YYLinearLayout {
    private HeadFrameType A;
    private boolean B;
    com.yy.hiyo.component.publicscreen.widge.i C;
    private final u<List<Long>> D;
    private final u<List<u1>> E;
    private final u<List<Integer>> F;
    private final com.yy.base.event.kvo.helper.a G;
    u<com.yy.hiyo.channel.component.profile.fanslv.a> H;
    private boolean I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final View.OnClickListener f965J;
    private final int a;
    private BaseImMsg b;
    private HeadFrameImageView c;
    private YYThemeTextView d;
    private YYTextView f;
    private MsgExtInfo g;
    private com.yy.hiyo.channel.component.profile.fanslv.b h;
    private FansBadgeBean i;
    private t<List<Long>> j;
    private boolean k;
    private long l;
    private com.yy.hiyo.component.publicscreen.callback.e m;
    private UserInfoKS n;
    private float o;
    private long p;
    private com.yy.hiyo.component.publicscreen.theme.c q;
    private MedalConfig r;
    private Map<String, Object> s;
    private HagoOfficialLabel t;
    private UserBBSMedalInfo u;
    private FlowLayout v;
    private boolean w;
    private j x;
    private Space y;
    private n z;

    class a implements View.OnTouchListener {
        long a;
        final /* synthetic */ BaseUserTitleView b;

        a(BaseUserTitleView r1) {
            this.b = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r9, MotionEvent r10) {
            int r0 = r10.getAction();
            if (r0 != 0) goto L5;
            this.a = System.currentTimeMillis();
        L5:
            TextView r11 = (TextView) r9;
            CharSequence r1 = r11.getText();
            if ((r1 instanceof SpannedString) == true) goto L8;
        L16:
            return false;
        L8:
            if (r0 != 1) goto L16;
            if ((System.currentTimeMillis() - this.a) <= 300) goto L12;
            return false;
        L12:
            int r2 = (int) r10.getX();
            int r12 = (int) r10.getY();
            int r3 = r2 - r11.getTotalPaddingLeft();
            int r13 = r12 - r11.getTotalPaddingTop();
            int r4 = r3 + r11.getScrollX();
            int r14 = r13 + r11.getScrollY();
            Layout r5 = r11.getLayout();
            int r15 = r5.getOffsetForHorizontal(r5.getLineForVertical(r14), r4);
            ChainSpan.ClickSpan[] r16 = (ChainSpan.ClickSpan[]) ((SpannedString) r1).getSpans(r15, r15, ChainSpan.ClickSpan.class);
            if (r16.length == 0) goto L16;
            r16[0].onClick(r11);
            return true;
        }
    }

    class b implements View.OnLongClickListener {
        final /* synthetic */ BaseUserTitleView a;

        b(BaseUserTitleView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View r5) {
            m.l("BaseUserTitleView", "mActionHandler:%s item:%s", new Object[]{BaseUserTitleView.C(this.a), BaseUserTitleView.D(this.a)});
            if (BaseUserTitleView.D(this.a) != null) goto L5;
        L10:
            return false;
        L5:
            if (BaseUserTitleView.D(this.a).getRobotMsgType() != 3) goto L8;
            return false;
        L8:
            if (BaseUserTitleView.C(this.a) == null) goto L10;
            Message r6 = Message.obtain();
            r6.what = com.yy.hiyo.channel.base.bean.a.z;
            r6.arg1 = 0;
            r6.obj = Long.valueOf(BaseUserTitleView.D(this.a).getFrom());
            BaseUserTitleView.C(this.a).b(r6);
            goto L10
        }
    }

    class c implements com.yy.hiyo.component.publicscreen.theme.e.a {
        final /* synthetic */ BaseUserTitleView a;

        c(BaseUserTitleView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.component.publicscreen.theme.e.a
        public boolean a(@Nullable com.yy.hiyo.component.publicscreen.theme.h r5) {
            long r0 = BaseUserTitleView.E(this.a);
            if (r0 > 0) goto L5;
            return false;
        L5:
            return BaseUserTitleView.F(this.a, r0);
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ BaseUserTitleView a;

        d(BaseUserTitleView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (BaseUserTitleView.C(this.a) == null) goto L6;
            Message r3 = Message.obtain();
            r3.what = com.yy.hiyo.channel.base.bean.a.s;
            r3.obj = BaseUserTitleView.H(this.a);
            BaseUserTitleView.C(this.a).b(r3);
            return;
        }
    }

    class e implements j0 {
        final /* synthetic */ long a;
        final /* synthetic */ BaseUserTitleView b;

        e(BaseUserTitleView r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.j0
        public void n(List<Integer> r3) {
            if (r.f(r3) == true) goto L8;
            String r4 = ((com.yy.appbase.service.t) ServiceManagerProxy.d().U(com.yy.appbase.service.t.class)).JD(r3.get(0).intValue());
            if (BaseUserTitleView.J(this.b) == null) goto L9;
            BaseUserTitleView.J(this.b).setHeadFrame(r4);
            return;
        L9:
            return;
        }
    }

    class f implements com.yy.appbase.service.callback.d {
        final /* synthetic */ long a;
        final /* synthetic */ List b;
        final /* synthetic */ BaseUserTitleView c;

        f(BaseUserTitleView r1, long r2, List r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r5) {
            m.l("BaseUserTitleView", "updateHagoOfficial onSuccess uid:" + this.a + " " + r5, new Object[0]);
            if (r5 == true) goto L5;
            this.c.w0(this.b);
            return;
        L5:
            if (BaseUserTitleView.K(this.c) == null) goto L9;
            BaseUserTitleView.K(this.c).setVisibility(0);
            return;
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            this.c.w0(this.b);
        }
    }

    class g implements View.OnClickListener {
        final /* synthetic */ BaseUserTitleView a;

        g(BaseUserTitleView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            com.yy.appbase.user.d.a(BaseUserTitleView.K(this.a));
        }
    }

    class h implements View.OnClickListener {
        final /* synthetic */ com.yy.hiyo.channel.cbase.publicscreen.b a;
        final /* synthetic */ BaseUserTitleView b;

        h(BaseUserTitleView r1, com.yy.hiyo.channel.cbase.publicscreen.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            m.l("BaseUserTitleView", "click honor medal honorChatBean: %s", new Object[]{this.a});
            if (BaseUserTitleView.C(this.b) == null) goto L6;
            Message r0 = Message.obtain();
            r0.what = com.yy.hiyo.channel.base.bean.a.r;
            r0.arg1 = this.a.b();
            r0.arg2 = 1;
            r0.obj = Long.valueOf(BaseUserTitleView.D(this.b).getFrom());
            BaseUserTitleView.C(this.b).b(r0);
            return;
        }
    }

    class i implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ YYSvgaImageView a;
        final /* synthetic */ com.yy.hiyo.channel.cbase.publicscreen.b b;
        final /* synthetic */ BaseUserTitleView c;

        i(BaseUserTitleView r1, YYSvgaImageView r2, com.yy.hiyo.channel.cbase.publicscreen.b r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r4) {
            m.d("BaseUserTitleView", "loadSvga failed,url:%s,exception:%s", new Object[]{this.b.d(), r4.toString()});
            this.a.I();
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r2) {
            if (r2 == null) goto L5;
            com.opensource.svgaplayer.h r0 = new com.opensource.svgaplayer.h(r2);
            this.a.setImageDrawable(r0);
            this.a.A();
            return;
        }
    }

    public interface j {
        void a(int r1, int r2);
    }

    public BaseUserTitleView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.a = getIconSize();
        this.l = 0;
        this.o = 0.0f;
        this.r = null;
        this.w = false;
        this.x = null;
        this.D = new com.yy.hiyo.component.publicscreen.widge.a(this);
        this.E = new com.yy.hiyo.component.publicscreen.widge.b(this);
        this.F = new com.yy.hiyo.component.publicscreen.widge.c(this);
        this.G = new com.yy.base.event.kvo.helper.a(this);
        this.H = new com.yy.hiyo.component.publicscreen.widge.d(this);
        this.I = false;
        this.f965J = new com.yy.hiyo.component.publicscreen.widge.e(this);
        T(r4);
    }

    public BaseUserTitleView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.a = getIconSize();
        this.l = 0;
        this.o = 0.0f;
        this.r = null;
        this.w = false;
        this.x = null;
        this.D = new com.yy.hiyo.component.publicscreen.widge.a(this);
        this.E = new com.yy.hiyo.component.publicscreen.widge.b(this);
        this.F = new com.yy.hiyo.component.publicscreen.widge.c(this);
        this.G = new com.yy.base.event.kvo.helper.a(this);
        this.H = new com.yy.hiyo.component.publicscreen.widge.d(this);
        this.I = false;
        this.f965J = new com.yy.hiyo.component.publicscreen.widge.e(this);
        T(r4);
    }

    public static /* synthetic */ void A(BaseUserTitleView r0, List r1) {
        r0.g0(r1);
    }

    private void A0() {
        com.yy.hiyo.component.publicscreen.theme.c r0 = this.q;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.C2() == 1) goto L18;
        com.yy.hiyo.channel.component.profile.fanslv.b r1 = this.h;
        if (r1 != null) goto L9;
        return;
    L9:
        if (r1.b().f() != null) goto L11;
        return;
    L11:
        if (this.h.b().f().b().c() == true) goto L13;
    L15:
        com.yy.hiyo.component.publicscreen.widge.g r2 = new com.yy.hiyo.component.publicscreen.widge.g(getContext());
        r2.setDate(this.h);
        int r3 = getInsertIndexBeforeNickName();
        this.v.addView(r2, r3);
        r2.setOnClickListener(new d(this));
        return;
    L13:
        if (this.q.C2() == 14) goto L15;
        return;
    }

    public static /* synthetic */ void B(BaseUserTitleView r0, View r1) {
        r0.d0(r1);
    }

    static /* synthetic */ com.yy.hiyo.component.publicscreen.callback.e C(BaseUserTitleView r0) {
        return r0.m;
    }

    private boolean C0(long r1) {
        if (X(r1) == false) goto L6;
        this.d.setTextColor(x0.b(R.color.color_ff4a6d));
        return true;
    L6:
        return false;
    }

    static /* synthetic */ BaseImMsg D(BaseUserTitleView r0) {
        return r0.b;
    }

    static /* synthetic */ long E(BaseUserTitleView r2) {
        return r2.p;
    }

    static /* synthetic */ boolean F(BaseUserTitleView r0, long r1) {
        return r0.C0(r1);
    }

    static /* synthetic */ com.yy.hiyo.channel.component.profile.fanslv.b H(BaseUserTitleView r0) {
        return r0.h;
    }

    static /* synthetic */ HeadFrameImageView J(BaseUserTitleView r0) {
        return r0.c;
    }

    static /* synthetic */ HagoOfficialLabel K(BaseUserTitleView r0) {
        return r0.t;
    }

    private void L(ImageView r3, ViewGroup.LayoutParams r4) {
        int r0 = getInsertIndexBeforeNickName();
        this.v.addView(r3, r0, r4);
    }

    private void M(YYTextView r3, ViewGroup.LayoutParams r4) {
        int r0 = getInsertIndexBeforeNickName();
        this.v.addView(r3, r0, r4);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void N() {
        ArrayList r1 = new ArrayList();
        if (this.b == null) goto L6;
        r1.addAll(((l) ServiceManagerProxy.getService(l.class)).OE(this.b.getUserTagInfos().f()));
    L6:
        if (b0() == false) goto L8;
        k0(r1);
    L8:
        U(r1);
        s0(r1);
        if (r1.size() > 0) goto L12;
        return;
    L12:
        if (this.q == null) goto L22;
        UserTagsLayout r0 = new UserTagsLayout(getContext(), x0.d(R.dimen.channel_user_tag_size));
        int r6 = getInsertIndexBeforeNickName();
        r0.setGravity(16);
        r0.setClickSource(UserTagSource.PUBLIC_SCREEN);
        Iterator<View> r2 = r0.i(r1, UserTagLocation.LOCATION_MSG_APP.getLocation(), this.p, this.a).iterator();
    L15:
        if (r2.hasNext() == false) goto L28;
        View r3 = r2.next();
        if (r3 == null) goto L15;
        if ((r3.getLayoutParams() instanceof LinearLayout.LayoutParams) == false) goto L21;
        LinearLayout.LayoutParams r4 = (LinearLayout.LayoutParams) r3.getLayoutParams();
        r4.rightMargin = 0;
        r3.setLayoutParams(r4);
    L21:
        this.v.addView(r3, r6);
        r6 = r6 + 1;
        goto L15
    L28:
        return;
    }

    private void O() {
        com.yy.hiyo.ktvtool.base.service.d r0 = (com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class);
        int r2 = 8;
        if (this.q == null) goto L24;
        if (r0 == null) goto L24;
        if (this.b.getMedalList().f() == null) goto L24;
        int r1 = getInsertIndexBeforeNickName();
        List<Integer> r4 = this.b.getMedalList().f();
        ViewGroup.LayoutParams r6 = new ViewGroup.LayoutParams(-2, com.scwang.smartrefresh.layout.util.b.b(20.0f));
        Iterator<Integer> r5 = r4.iterator();
    L10:
        if (r5.hasNext() == false) goto L16;
        Integer r7 = r5.next();
        PopLevelAwardConfig r8 = r0.Yg().h(r7.intValue());
        if (r8 == null) goto L10;
        if (r.e(r8.background_url) == true) goto L10;
        YYRelativeLayout r9 = com.yy.hiyo.component.publicscreen.widge.j.a.a(getContext(), r8);
        r9.setOnClickListener(this.f965J);
        this.v.addView(r9, r1, r6);
        r1 = r1 + 1;
        goto L10
    L16:
        View r3 = this.v.findViewById(R.id.ps_ktv_medal_layout);
        if (r3 != null) goto L19;
        return;
    L19:
        if (r.f(r4) == true) goto L22;
        r2 = 0;
    L22:
        r3.setVisibility(r2);
        return;
    L24:
        View r10 = this.v.findViewById(R.id.ps_ktv_medal_layout);
        if (r10 == null) goto L36;
        r10.setVisibility(8);
        return;
    }

    private void T(AttributeSet r6) {
        LayoutInflater.from(getContext()).inflate(getLayoutId(), this);
        if (getClass() != BaseUserTitleView.class) goto L5;
        setGravity(16);
    L5:
        this.y = (Space) findViewById(R.id.sp);
        this.v = (FlowLayout) findViewById(R.id.flowLayout);
        if (e0.i() == false) goto L12;
        FlowLayout r0 = this.v;
        if (getClass() == BaseSelfUserTitleView.class) goto L10;
        boolean r3 = true;
    L11:
        r0.setRtl(r3);
        goto L12
    L10:
        r3 = false;
    L12:
        HeadFrameImageView r1 = (HeadFrameImageView) findViewById(R.id.iv_c_head);
        this.c = r1;
        LinearLayout.LayoutParams r2 = (LinearLayout.LayoutParams) r1.getLayoutParams();
        r2.gravity = 48;
        this.c.setLayoutParams(r2);
        YYThemeTextView r4 = (YYThemeTextView) findViewById(R.id.tv_c_nick);
        this.d = r4;
        r4.setOnTouchListener(new a(this));
        View.OnClickListener r5 = new com.yy.hiyo.component.publicscreen.widge.f(this);
        this.d.setOnClickListener(r5);
        this.f = (YYTextView) findViewById(R.id.tv_c_distance);
        if (r6 == null) goto L15;
        TypedArray r7 = getContext().obtainStyledAttributes(r6, new int[]{R.attr.maxWidth});
        this.o = r7.getDimension(0, 0.0f);
        r7.recycle();
    L15:
        HeadFrameImageView r8 = this.c;
        if (r8 == null) goto L18;
        r8.setOnClickListener(r5);
        this.c.setOnLongClickListener(new b(this));
    L18:
        YYThemeTextView r9 = this.d;
        if (r9 == null) goto L21;
        r9.setThemeInterceptor(new c(this));
    L21:
        this.t = (HagoOfficialLabel) findViewById(R.id.lctsv_bbs_logo);
    }

    private void U(List<e2> r6) {
        String r0 = this.b.getCid();
        com.yy.hiyo.channel.base.service.j r1 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r0);
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.E3().k0().getFuncScore() == true) goto L21;
        e2 r2 = null;
        Iterator<e2> r3 = r6.iterator();
    L8:
        if (r3.hasNext() == false) goto L12;
        e2 r4 = r3.next();
        if (r4.a() != ECardType.CARD_TYPE_FAMILY_MEMBER.getValue()) goto L8;
        r2 = r4;
        goto L8
    L12:
        if (r2 == null) goto L22;
        r6.remove(r2);
        return;
    L22:
        return;
    }

    private String V(UserInfoKS r18, List<MsgSection> r19) {
        if (com.yy.appbase.permission.helper.e.v((FragmentActivity) getContext()) == true) goto L5;
    L35:
        return "";
    L5:
        if (r18.hideLocation == 1) goto L35;
        if (r.f(r19) == true) goto L35;
        Iterator<MsgSection> r2 = r19.iterator();
    L10:
        String[] r5 = null;
        if (r2.hasNext() == false) goto L15;
        MsgSection r4 = r2.next();
        if (r4.getType() != IMSecType.IST_LOCATION.getValue()) goto L10;
    L16:
        if (r4 != null) goto L39;
        return "";
    L39:
        JSONObject r7 = com.yy.base.utils.json.a.f(r4.getContent());     // Catch: JSONException -> L34
        String r8 = r7.optString("lng");     // Catch: JSONException -> L34
        String r6 = r7.optString("lat");     // Catch: JSONException -> L34
        String r9 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()).locationTude;
        m.l("BaseUserTitleView", "getDistance myTude:%s, fromLat:%s, fromLng:%s, fromuid:%s, ", new Object[]{r9, r6, r8, Long.valueOf(r18.uid)});
        if (r.e(r6) == false) goto L23;
    L33:
        return "";
    L23:
        if (r.e(r8) == true) goto L33;
        if (r.e(r9) == true) goto L28;
        r5 = r9.split("_");
    L28:
        if (r5 == null) goto L33;
        if (r5.length != 2) goto L33;
        return com.yy.appbase.util.e.a((long) (com.yy.location.f.b(Double.valueOf(r5[1]).doubleValue(), Double.valueOf(r5[0]).doubleValue(), Double.valueOf(r6).doubleValue(), Double.valueOf(r8).doubleValue()) * 1000.0d));
    L34:
        m.d("BaseUserTitleView", "解析content错误, %s", new Object[]{r4.getContent()});
        goto L35
    L15:
        r4 = null;
        goto L16
    }

    private boolean X(long r3) {
        if (ServiceManagerProxy.getService(f0.class) != null) goto L5;
        return false;
    L5:
        if (this.b != null) goto L7;
        return false;
    L7:
        return ((f0) ServiceManagerProxy.getService(f0.class)).k6(r3, this.b.getCid());
    }

    private boolean Y() {
        com.yy.hiyo.component.publicscreen.callback.e r0 = this.m;
        if (r0 == null) goto L8;
        Object r1 = r0.c("isFamily", new Object[]{new Object()});
        if ((r1 instanceof Boolean) == false) goto L8;
        return ((Boolean) r1).booleanValue();
    L8:
        return false;
    }

    private boolean b0() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 != null) goto L7;
        return false;
    L7:
        return !r1.w3().oc();
    L8:
        return false;
    }

    private boolean c0() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
        if (r1 != null) goto L7;
        return false;
    L7:
        return r1.w3().g5();
    L8:
        return false;
    }

    private /* synthetic */ void d0(View r6) {
        m.l("BaseUserTitleView", "mActionHandler:%s item:%s", new Object[]{this.m, this.b});
        BaseImMsg r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getRobotMsgType() != 3) goto L8;
        return;
    L8:
        if (this.m == null) goto L18;
        Message r1 = Message.obtain();
        r1.what = com.yy.hiyo.channel.base.bean.a.k;
        m.l("BaseUserTitleView", "type:%d robotInfo:%s", new Object[]{Integer.valueOf(this.b.getRobotMsgType()), this.b.getChannelRobotInfo()});
        if (this.b.getRobotMsgType() == 1) goto L12;
    L14:
        r1.arg1 = 0;
        Object r7 = Long.valueOf(this.b.getFrom());
    L15:
        r1.obj = r7;
        this.m.b(r1);
        return;
    L12:
        if (this.b.getChannelRobotInfo() == null) goto L14;
        r1.arg1 = 1;
        r7 = this.b.getChannelRobotInfo();
        goto L15
    }

    private /* synthetic */ void e0(List r3) {
        C0(this.p);
    }

    private /* synthetic */ void f0(List r1) {
        l0();
    }

    private /* synthetic */ void g0(List r1) {
        l0();
    }

    private int getInsertIndexBeforeNickName() {
        return this.v.indexOfChild(this.d);
    }

    private /* synthetic */ void h0(com.yy.hiyo.channel.component.profile.fanslv.a r1) {
        l0();
    }

    private /* synthetic */ void j0(View r3) {
        com.yy.hiyo.ktvtool.base.service.d r4 = (com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class);
        if (r4 != null) goto L5;
        return;
    L5:
        r4.Fo(this.p);
    }

    private void k0(List<e2> r12) {
        String r1 = "";
        e2 r0 = new e2(new d2.a(0, 0, "", "", "", "", "", ""), "", "", 0);
        if (this.b.isNewComer() == false) goto L11;
        r0.f(true);
        r12.add(0, r0);
        com.yy.hiyo.channel.base.service.j r2 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).tm(this.b.getCid());
        if (r2 != null) goto L7;
    L9:
        com.yy.hiyo.channel.base.hiido.c.a.g(3, this.b.getFrom(), this.b.getCid(), r1);
    L16:
        if (this.b.isNewComer() == false) goto L18;
    L21:
        e2 r3 = null;
        Iterator<e2> r4 = r12.iterator();
    L23:
        if (r4.hasNext() == false) goto L27;
        e2 r5 = r4.next();
        m.l("BaseUserTitleView", "newUserFilterTag type:" + r5.a(), new Object[0]);
        if (r5.a() != ECardType.CARD_TYPE_USER_GROWTH.getValue()) goto L23;
        r3 = r5;
        goto L23
    L27:
        if (r3 == null) goto L37;
        r12.remove(r3);
        return;
    L37:
        return;
    L18:
        if (c0() == true) goto L20;
        return;
    L20:
        if (this.b.getFrom() == com.yy.appbase.account.b.n()) goto L21;
        return;
    L7:
        if (r2.R2().yf() == null) goto L9;
        r1 = r2.R2().yf().getPluginId();
        goto L9
    L11:
        if (this.b.getFrom() != com.yy.appbase.account.b.n()) goto L16;
        if (c0() == false) goto L16;
        r0.f(true);
        r12.add(0, r0);
        goto L16
    }

    private void l0() {
        if (this.d != null) goto L5;
        return;
    L5:
        if (this.n != null) goto L7;
        return;
    L7:
        if (this.b.getRobotMsgType() == 3) goto L115;
        r0();
        String r0 = this.n.nick;
        if (d1.g("key_high_frequency_request ", true) == false) goto L17;
        com.yy.hiyo.component.publicscreen.widge.i r1 = this.C;
        if (r1 == null) goto L17;
        String r2 = r1.b(this.b);
        if (p1.G(r2) == false) goto L22;
        r0 = r2;
    L22:
        if (getClass() == BaseSelfUserTitleView.class) goto L26;
        if (getClass() == BaseBasicUserTitleView.class) goto L26;
    L28:
        setNick(r0);
        int r3 = this.b.getRole();
        if (r3 == 15) goto L35;
        if (r3 == 10) goto L35;
        if (r3 == 5) goto L35;
        boolean r4 = false;
    L36:
        int r6 = this.a;
        com.yy.hiyo.component.publicscreen.theme.c r7 = this.q;
        if (r7 != null) goto L39;
    L41:
        if (r4 == false) goto L52;
        int r5 = this.a;
        RecycleImageView r8 = new RecycleImageView(getContext());
        ViewGroup.LayoutParams r9 = new ViewGroup.LayoutParams(r5, r5);
        FlowLayout r10 = this.v;
        r10.addView(r8, r10.indexOfChild(this.c) + 1, r9);
        if (r3 != 15) goto L46;
        int r11 = R.drawable.icon_group_host;
    L45:
        r8.setImageResource(r11);
        goto L52
    L46:
        if (r3 != 10) goto L49;
        r11 = R.drawable.icon_group_administrator;
        goto L45
    L49:
        if (this.k == false) goto L51;
        r11 = R.drawable.icon_room_host;
        goto L45
    L51:
        r11 = R.drawable.icon_group_member;
    L52:
        y0();
        com.yy.hiyo.component.publicscreen.theme.c r12 = this.q;
        if (r12 != null) goto L55;
    L65:
        N();
        O();
        A0();
        z0();
        com.yy.hiyo.component.publicscreen.theme.c r13 = this.q;
        if (r13 != null) goto L68;
        return;
    L68:
        if (r13.C2() == 1) goto L112;
        MsgExtInfo r14 = this.g;
        if (r14 != null) goto L72;
        return;
    L72:
        if (r.f(r14.getHoners()) == true) goto L114;
        Iterator r15 = new ArrayList(this.g.getHoners()).iterator();
    L75:
        if (r15.hasNext() == false) goto L116;
        com.yy.hiyo.channel.cbase.publicscreen.b r16 = (com.yy.hiyo.channel.cbase.publicscreen.b) r15.next();
        if (r16 == null) goto L75;
        if (r16.c() != 1) goto L85;
        MedalConfig r17 = this.r;
        if (r17 == null) goto L85;
        if (r17.getShowGrade() == true) goto L85;
        m.l("BaseUserTitleView", "ignore LocationLevel bean:%s", new Object[]{r16});
    L85:
        MedalConfig r18 = this.r;
        if (r18 == null) goto L91;
        if (r18.getShowActivity() == true) goto L91;
        m.l("BaseUserTitleView", "ignore LocationActivity bean:%s", new Object[]{r16});
    L91:
        if (r16.a() <= 0) goto L93;
        float r19 = (r16.e() * 1.0f) / r16.a();
    L94:
        YYSvgaImageView r20 = new YYSvgaImageView(getContext());
        r20.setFillMode(SVGAImageView.FillMode.Forward);
        ViewGroup.LayoutParams r21 = new ViewGroup.LayoutParams((int) (r6 * r19), r6);
        r20.setOnClickListener(new h(this, r16));
        L(r20, r21);
        com.yy.framework.core.ui.svga.i.l(r20, r16.d(), new i(this, r20, r16));
        goto L75
    L93:
        r19 = 1.0f;
        goto L94
    L116:
        return;
    L114:
        return;
    L112:
        return;
    L55:
        if (r12.C2() == 1) goto L65;
        MsgExtInfo r22 = this.g;
        if (r22 == null) goto L65;
        if (p1.G(r22.getRankImgUrl()) == false) goto L65;
        ImageView r23 = new RecycleImageView(getContext());
        if (this.g.getRankImgHeight() <= 0) goto L63;
        float r24 = (this.g.getRankImgWidth() * 1.0f) / this.g.getRankImgHeight();
    L64:
        L(r23, new ViewGroup.LayoutParams((int) (r6 * r24), r6));
        com.yy.base.imageloader.g.Q(r23, this.g.getRankImgUrl());
        goto L65
    L63:
        r24 = 1.0f;
        goto L64
    L39:
        if (r7.C2() != 19) goto L41;
        return;
    L35:
        r4 = true;
    L26:
        if (r0.length() <= 15) goto L28;
        r0 = r0.substring(0, 15) + "...";
    L17:
        if (this.b.isShowChannelNick() == false) goto L22;
        if (r.e(this.b.getChannelNick()) == true) goto L22;
        r0 = this.b.getChannelNick();
        goto L22
    }

    private void m0(View r2) {
        if ((r2.getParent() instanceof ViewGroup) == false) goto L6;
        ((ViewGroup) r2.getParent()).removeView(r2);
        return;
    }

    private void o0() {
        if (this.w == false) goto L7;
        this.y.setVisibility(8);
        if (this.v.indexOfChild(this.c) == 0) goto L11;
        m0(this.c);
        this.v.addView(this.c, 0);
        return;
    L11:
        return;
    L7:
        this.y.setVisibility(0);
        if (indexOfChild(this.c) >= 0) goto L13;
        m0(this.c);
        addView(this.c, 0);
        return;
    }

    public static /* synthetic */ void r(BaseUserTitleView r0, com.yy.hiyo.channel.component.profile.fanslv.a r1) {
        r0.h0(r1);
    }

    private void r0() {
        if (this.v == null) goto L22;
        com.yy.hiyo.component.publicscreen.theme.c r0 = this.q;
        if (r0 != null) goto L7;
    L11:
        this.v.removeAllViews();
        o0();
        YYThemeTextView r1 = this.d;
        if (r1 == null) goto L14;
        this.v.addView(r1);
    L14:
        YYTextView r2 = this.f;
        if (r2 == null) goto L17;
        this.v.addView(r2);
    L17:
        HagoOfficialLabel r3 = this.t;
        if (r3 == null) goto L20;
        this.v.addView(r3);
    L20:
        this.I = true;
        return;
    L7:
        if (r0.C2() != 19) goto L11;
        if (this.I == false) goto L11;
        return;
    }

    public static /* synthetic */ void s(BaseUserTitleView r0, List r1) {
        r0.f0(r1);
    }

    private void s0(List<e2> r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.size() <= 0) goto L26;
        e2 r0 = null;
        Iterator<e2> r1 = r8.iterator();
        int r2 = 0;
        int r3 = 0;
    L8:
        if (r1.hasNext() == false) goto L18;
        e2 r4 = r1.next();
        if (r4.e() == false) goto L13;
        r0 = r4;
    L13:
        if (r4.a() != ECardType.CARD_TYPE_VIP.getValue()) goto L15;
    L16:
        r2 = r3;
    L17:
        r3 = r3 + 1;
        goto L8
    L15:
        if (r4.a() != ECardType.CARD_TYPE_NOBLE.getValue()) goto L17;
    L18:
        if (r0 == null) goto L25;
        r8.remove(r0);
        r8.add(r2, r0);
        return;
    L25:
        return;
    }

    public static /* synthetic */ void u(BaseUserTitleView r0, List r1) {
        r0.e0(r1);
    }

    private void u0() {
        long r0 = this.b.getFrom();
        if (r0 < 0) goto L5;
        ((com.yy.appbase.service.t) ServiceManagerProxy.d().U(com.yy.appbase.service.t.class)).at(r0, new e(this, r0));
        return;
    L5:
        HeadFrameImageView r1 = this.c;
        if (r1 == null) goto L10;
        r1.setHeadFrame("");
        return;
    }

    private void v0(String r3, int r4) {
        if (this.c == null) goto L9;
        com.yy.hiyo.component.publicscreen.theme.c r0 = this.q;
        if (r0 == null) goto L9;
        if (r0.C2() == 19) goto L9;
        this.c.setVisibility(0);
        this.y.setVisibility(0);
        com.yy.base.imageloader.g.P(this.c.getCircleImageView(), r4);
    L9:
        setNick(r3);
        this.c.setHeadFrame("");
    }

    private void y0() {
        if (Y() == false) goto L6;
        return;
    L6:
        if (d1.g("key_high_frequency_request ", true) == false) goto L11;
        com.yy.hiyo.component.publicscreen.widge.i r0 = this.C;
        if (r0 == null) goto L10;
        boolean r1 = r0.a(this.b);
        String r3 = this.C.c(this.b);
    L12:
        if (r1 == true) goto L14;
        return;
    L14:
        if (r.e(this.b.getChannelTitleName()) == true) goto L21;
        YYTextView r2 = new YYTextView(getContext());
        ViewGroup.LayoutParams r4 = new ViewGroup.LayoutParams(-2, w0.d(12.0f));
        r2.setMaxWidth(w0.d(80.0f));
        r2.setPadding(w0.d(5.0f), 0, w0.d(5.0f), 0);
        r2.setTextColor(com.yy.base.utils.i.e("#ffffff"));
        r2.setMaxLines(1);
        r2.setTextSize(8.0f);
        r2.setSingleLine(true);
        r2.setGravity(16);
        r2.setText(this.b.getChannelTitleName());
        int r5 = w0.d(2.0f);
        if (r.e(r3) == true) goto L18;
        r2.setBackground(p.c(r5, com.yy.base.utils.i.e(r3)));
    L18:
        M(r2, r4);
        return;
    L21:
        return;
    L10:
        r3 = "";
        r1 = false;
        goto L12
    L11:
        r1 = this.b.isShowChannelTitle();
        r3 = this.b.getChannelTitleBg();
        goto L12
    }

    public static /* synthetic */ void z(BaseUserTitleView r0, View r1) {
        r0.j0(r1);
    }

    private void z0() {
        if (this.i != null) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.anchorfansclub.b r0 = (com.yy.hiyo.channel.anchorfansclub.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.anchorfansclub.b.class);
        if (r0 == null) goto L12;
        com.yy.hiyo.channel.base.bean.fansgroup.b r1 = r0.so(this.i.c());
        com.yy.hiyo.channel.base.bean.fansgroup.d r2 = r0.Do(this.i.c());
        if (r1 != null) goto L10;
        if (r2 != null) goto L10;
        return;
    L10:
        FansBadgeView r3 = new FansBadgeView(getContext());
        r3.s3(this.i);
        int r4 = getInsertIndexBeforeNickName();
        this.v.addView(r3, r4);
        return;
    }

    public void B0(long r3, List<MedalInfo> r5) {
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r3, new f(this, r3, r5));
    }

    public <T extends BaseImMsg> void P(T r12, com.yy.hiyo.component.publicscreen.widge.i r13) {
        this.C = r13;
        t<List<Long>> r14 = this.j;
        if (r14 == null) goto L5;
        r14.o(this.D);
    L5:
        r12.getUserTagInfos().o(this.E);
        if (r12.getMedalList() == null) goto L8;
        r12.getMedalList().o(this.F);
    L8:
        int r15 = r12.getRobotMsgType();
        int r2 = R.drawable.yylite_launcher;
        if (r15 == 1) goto L11;
    L28:
        long r5 = r12.getFrom();
        UserInfoKS r16 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r5);
        UserInfoKS r1 = this.n;
        if (r1 == null) goto L32;
        if (r16 == r1) goto L32;
        com.yy.base.event.kvo.a.e(r1, this);
    L32:
        BaseImMsg r3 = this.b;
        if (r3 == null) goto L36;
        if (r3 == r12) goto L36;
        this.G.b(RemoteMessageConst.MessageBody.MSG);
    L36:
        this.n = r16;
        this.b = r12;
        if (r5 > 0) goto L39;
    L51:
        this.n.nick = x0.k(R.string.hago_app_name) + " ";
        String r4 = this.n.nick;
    L52:
        v0(r4, r2);
    L53:
        this.G.e(RemoteMessageConst.MessageBody.MSG, r12);
        if (ServiceManagerProxy.getService(f0.class) == null) goto L62;
        if (p1.G(r12.getCid()) == false) goto L62;
        t<List<Long>> r0 = ((f0) ServiceManagerProxy.getService(f0.class)).T4(r12.getCid());
        this.j = r0;
        n r6 = this.z;
        if (r6 == null) goto L62;
        if (r0 == null) goto L62;
        r0.j(r6, this.D);
    L62:
        if (this.q.C2() == 19) goto L66;
        this.b.getUserTagInfos().k(this.E);
        if (r12.getMedalList() == null) goto L66;
        this.b.getMedalList().k(this.F);
    L66:
        String r7 = "";
        if (r5 > 0) goto L69;
    L84:
        this.f.setText("");
        this.f.setVisibility(8);
    L85:
        UserBBSMedalInfo r17 = UserBBSMedalInfo.info(this.n.uid);
        this.u = r17;
        com.yy.base.event.kvo.a.a(r17, this, "onUserBBSMedal");
        return;
    L69:
        if (this.b.isOfficial() == true) goto L84;
        if (r5 == com.yy.appbase.account.b.n()) goto L84;
        Map<String, Object> r8 = this.s;
        if (r8 == null) goto L84;
        if (r8.containsKey("isSameCity") == false) goto L84;
        if (((Boolean) this.s.get("isSameCity")).booleanValue() == false) goto L84;
        String r18 = V(r16, r12.getSections());
        YYTextView r19 = this.f;
        if (r.e(r18) == true) goto L83;
        r7 = "| " + r18;
    L83:
        r19.setText(r7);
        this.f.setVisibility(0);
        goto L85
    L39:
        if (r12.isOfficial() == true) goto L51;
        if ((r12 instanceof PureTextMsg) == false) goto L46;
        if (((PureTextMsg) r12).isNotSupportMsg() == true) goto L51;
    L46:
        if (r12.getRobotMsgType() != 3) goto L48;
        r4 = x0.k(R.string.among_us_robot_nick) + " ";
        r2 = R.drawable.icon_among_us_robot;
        goto L52
    L48:
        com.yy.base.event.kvo.a.a(r16, this, "onAvatarChange");
        com.yy.base.event.kvo.a.a(r16, this, "onNickChange");
        if (r5 != com.yy.appbase.account.b.n()) goto L53;
        HeadFrameType r9 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p0();
        this.A = r9;
        com.yy.base.event.kvo.a.a(r9, this, "onMyHeadFrameTypeUpdate");
        goto L53
    L11:
        if (r12.getChannelRobotInfo() == null) goto L28;
        UserInfoKS r110 = this.n;
        if (r110 == null) goto L15;
        com.yy.base.event.kvo.a.e(r110, this);
        this.n = null;
    L15:
        BaseImMsg r111 = this.b;
        if (r111 == null) goto L19;
        if (r111 == r12) goto L19;
        this.G.b(RemoteMessageConst.MessageBody.MSG);
    L19:
        this.b = r12;
        UserBBSMedalInfo r112 = this.u;
        if (r112 == null) goto L22;
        com.yy.base.event.kvo.a.e(r112, this);
        this.u = null;
    L22:
        String r113 = r12.getChannelRobotInfo().e;
        String r10 = r12.getChannelRobotInfo().c;
        HeadFrameImageView r11 = this.c;
        if (r11 == null) goto L25;
        com.yy.base.imageloader.g.R(r11.getCircleImageView(), r113, R.drawable.yylite_launcher);
    L25:
        setNick(r10.trim());
        this.v.removeAllViews();
        YYThemeTextView r114 = new YYThemeTextView(getContext());
        r114.setBackground(x0.e(R.drawable.shape_robot_tag));
        r114.setText("  Robot  ");
        r114.setTextSize(10.0f);
        r114.setTextColor(-1);
        this.v.addView(r114, 0, new ViewGroup.LayoutParams(-2, this.a));
        this.v.addView(this.d);
        this.G.e(RemoteMessageConst.MessageBody.MSG, r12);
        this.y.setVisibility(0);
        if (indexOfChild(this.c) >= 0) goto L87;
        m0(this.c);
        addView(this.c, 0);
        return;
    }

    public void destroy() {
        if (this.g == null) goto L6;
        this.G.b(MsgExtInfo.class.getName());
    L6:
        if (this.b == null) goto L14;
        this.G.b(RemoteMessageConst.MessageBody.MSG);
        if (this.b.getFrom() != com.yy.appbase.account.b.n()) goto L10;
        com.yy.base.event.kvo.a.h(((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p0(), this, "onMyHeadFrameTypeUpdate");
    L10:
        this.b.getUserTagInfos().o(this.E);
        if (this.b.getMedalList() == null) goto L14;
        this.b.getMedalList().o(this.F);
    L14:
        if (this.r == null) goto L16;
        this.G.b(MedalConfig.class.getName());
    L16:
        com.yy.hiyo.channel.component.profile.fanslv.b r0 = this.h;
        if (r0 == null) goto L19;
        r0.b().o(this.H);
    L19:
        t<List<Long>> r1 = this.j;
        if (r1 == null) goto L22;
        r1.o(this.D);
    L22:
        UserInfoKS r2 = this.n;
        if (r2 == null) goto L25;
        com.yy.base.event.kvo.a.e(r2, this);
    L25:
        UserBBSMedalInfo r3 = this.u;
        if (r3 == null) goto L28;
        com.yy.base.event.kvo.a.e(r3, this);
    L28:
        HeadFrameType r4 = this.A;
        if (r4 == null) goto L31;
        com.yy.base.event.kvo.a.e(r4, this);
    L31:
        this.j = null;
        this.m = null;
    }

    public View getAvatar() {
        return this.c;
    }

    public FlowLayout getFlowLayout() {
        return this.v;
    }

    protected int getIconSize() {
        return com.yy.appbase.f.u;
    }

    @LayoutRes
    protected int getLayoutId() {
        return R.layout.layout_channel_title_view;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.B == true) goto L5;
    L14:
        this.B = false;
        return;
    L5:
        if (this.b == null) goto L14;
        if (this.q.C2() == 19) goto L14;
        if (this.b.getUserTagInfos() == null) goto L12;
        this.b.getUserTagInfos().k(this.E);
    L12:
        if (this.b.getMedalList() == null) goto L14;
        this.b.getMedalList().k(this.F);
        goto L14
    }

    @KvoMethodAnnotation(name = "avatar", sourceClass = UserInfoKS.class, thread = 1)
    public void onAvatarChange(com.yy.base.event.kvo.b r3) {
        String r4 = (String) r3.o();
        if (r4 == null) goto L13;
        HeadFrameImageView r0 = this.c;
        if (r0 == null) goto L14;
        com.yy.base.imageloader.g.R(r0.getCircleImageView(), r4 + x1.s(75), R.drawable.icon_avatar_default_male);
        com.yy.hiyo.component.publicscreen.theme.c r5 = this.q;
        if (r5 != null) goto L9;
    L11:
        this.c.setHeadFrame("");
        return;
    L9:
        if (r5.C2() == 1) goto L11;
        u0();
        return;
    L14:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B = true;
        BaseImMsg r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getUserTagInfos() == null) goto L8;
        this.b.getUserTagInfos().o(this.E);
    L8:
        if (this.b.getMedalList() == null) goto L12;
        this.b.getMedalList().o(this.F);
        return;
    }

    @KvoMethodAnnotation(name = "honerIds", sourceClass = BaseImMsg.class, thread = 1)
    protected void onHonorsChange(com.yy.base.event.kvo.b r4) {
        com.yy.hiyo.component.publicscreen.callback.e r5 = this.m;
        if (r5 == null) goto L11;
        MsgExtInfo r6 = (MsgExtInfo) r5.c("Rank", new Object[]{this.b});
        if (r6 != null) goto L7;
    L9:
        l0();
        return;
    L7:
        if (r6.getHoners() == this.g.getHoners()) goto L9;
        setMsgExtInfo(r6);
        goto L9
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public void onMyHeadFrameTypeUpdate(com.yy.base.event.kvo.b r6) {
        if (this.b.getFrom() == com.yy.appbase.account.b.n()) goto L5;
        return;
    L5:
        com.yy.hiyo.component.publicscreen.theme.c r0 = this.q;
        if (r0 != null) goto L8;
    L10:
        this.c.setHeadFrame("");
        return;
    L8:
        if (r0.C2() == 1) goto L10;
        int r7 = (int) ((HeadFrameType) r6.t()).headFrameType;
        this.c.setHeadFrame(((com.yy.appbase.service.t) ServiceManagerProxy.d().U(com.yy.appbase.service.t.class)).JD(r7));
    }

    @KvoMethodAnnotation(name = "nick", sourceClass = UserInfoKS.class, thread = 1)
    public void onNickChange(com.yy.base.event.kvo.b r1) {
        l0();
    }

    @KvoMethodAnnotation(name = "rankImgUrl", sourceClass = MsgExtInfo.class, thread = 1)
    protected void onRankChange(com.yy.base.event.kvo.b r1) {
        if (r1.i() == false) goto L5;
        return;
    L5:
        l0();
    }

    @KvoMethodAnnotation(name = "role", sourceClass = BaseImMsg.class, thread = 1)
    protected void onRoleChange(com.yy.base.event.kvo.b r1) {
        l0();
    }

    @KvoMethodAnnotation(name = "showActivity", sourceClass = MedalConfig.class, thread = 1)
    protected void onShowActivityConfig(com.yy.base.event.kvo.b r1) {
        l0();
    }

    @KvoMethodAnnotation(name = "showGrade", sourceClass = MedalConfig.class, thread = 1)
    protected void onShowGradeConfig(com.yy.base.event.kvo.b r1) {
        l0();
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        j r5 = this.x;
        if (r5 == null) goto L6;
        r5.a(r1, r2);
        return;
    }

    @KvoMethodAnnotation(name = "medalInfoList", sourceClass = UserBBSMedalInfo.class, thread = 1)
    public void onUserBBSMedal(com.yy.base.event.kvo.b r4) {
        List<MedalInfo> r5 = (List) r4.o();
        StringBuilder r0 = new StringBuilder();
        r0.append("mBBSLogo: ");
        if (this.t != null) goto L5;
        String r1 = "null";
    L6:
        r0.append(r1);
        r0.append(", medalInfo: ");
        if (r.f(r5) == false) goto L9;
        String r2 = "empty";
    L10:
        r0.append(r2);
        m.l("BaseUserTitleView", r0.toString(), new Object[0]);
        if (this.t == null) goto L14;
        B0(this.p, r5);
        return;
    L14:
        return;
    L9:
        r2 = "not empty";
        goto L10
    L5:
        r1 = "not null";
        goto L6
    }

    public void setActionHandler(com.yy.hiyo.component.publicscreen.callback.e r1) {
        this.m = r1;
    }

    public void setAnchor(boolean r1) {
        this.k = r1;
    }

    public void setAvatarUrl(String r3) {
        HeadFrameImageView r0 = this.c;
        if (r0 == null) goto L11;
        com.yy.base.imageloader.g.R(r0.getCircleImageView(), r3, R.drawable.icon_public_msg_avatar);
        com.yy.hiyo.component.publicscreen.theme.c r4 = this.q;
        if (r4 != null) goto L7;
    L9:
        this.c.setHeadFrame("");
        return;
    L7:
        if (r4.C2() == 1) goto L9;
        u0();
        return;
    }

    public void setChannelOwnerUid(long r1) {
        this.l = r1;
    }

    public void setExtendInfo(Map<String, Object> r1) {
        this.s = r1;
    }

    public void setFansBadgeBean(FansBadgeBean r1) {
        this.i = r1;
        l0();
    }

    public void setFromUid(long r1) {
        this.p = r1;
    }

    public void setLifecycleOwner(n r1) {
        this.z = r1;
    }

    public void setMsgExtInfo(MsgExtInfo r3) {
        if (this.g == null) goto L5;
        this.G.b(MsgExtInfo.class.getName());
    L5:
        this.g = r3;
        if (r3 == null) goto L9;
        this.G.d(r3);
        return;
    }

    public void setNick(String r2) {
        YYThemeTextView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setText(r2);
        return;
    }

    public void setOnMeasuredListener(j r1) {
        this.x = r1;
    }

    public void setSendTs(long r1) {
    }

    public void setShowConfig(MedalConfig r3) {
        if (this.r == null) goto L5;
        this.G.b(MedalConfig.class.getName());
        this.r = null;
    L5:
        if (r3 == null) goto L8;
        this.r = r3;
        this.G.d(r3);
        return;
    }

    public void setSingleLine(boolean r2) {
        if (this.w == r2) goto L6;
        this.w = r2;
        o0();
        return;
    }

    public void setTheme(@Nullable com.yy.hiyo.component.publicscreen.theme.c r1) {
        this.q = r1;
    }

    public void w0(List<MedalInfo> r3) {
        if (r3.isEmpty() == true) goto L10;
        com.yy.hiyo.component.publicscreen.theme.c r0 = this.q;
        if (r0 == null) goto L10;
        if (r0.C2() != 1) goto L10;
        this.t.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.t, r3.get(0).url);
        this.t.setOnClickListener(new g(this));
        return;
    L10:
        this.t.setVisibility(8);
    }
}
