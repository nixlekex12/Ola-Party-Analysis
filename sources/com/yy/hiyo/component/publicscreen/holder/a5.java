package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.Color;
import android.graphics.Paint;
import android.os.Message;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.service.familypartyactivity.FamilyPartyModuleData;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.model.NewUserTagData;
import com.yy.hiyo.component.publicscreen.msg.GiftMsg;
import com.yy.hiyo.component.publicscreen.widge.BaseUserTitleView;
import com.yy.weight.FlowLayout;
import com.yy.weight.span.ChainSpan;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import kotlin.Unit;
import net.ihago.base.srv.msgcheck.LinkLevel;
import net.ihago.money.api.familyparty.ActStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class a5 extends e<PureTextMsg> {
    private static final int C = 0;
    private static final int D = 0;
    private final View[] A;
    private final BaseUserTitleView B;
    private int s;
    private final YYTextView t;
    private final YYTextView u;
    private final RecycleImageView v;
    private final YYLinearLayout w;
    private final RecycleImageView x;
    private final ViewGroup y;
    private final YYTextView z;

    class a implements com.yy.hiyo.component.publicscreen.reply.a {
        final /* synthetic */ a5 a;

        a(a5 r1) {
            this.a = r1;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [com.yy.hiyo.channel.publicscreen.BaseImMsg] */
        @Override // com.yy.hiyo.component.publicscreen.reply.a
        @NotNull
        public BaseImMsg a() {
            return this.a.E();
        }

        @Override // com.yy.hiyo.component.publicscreen.reply.a
        @Nullable
        public com.yy.hiyo.mvp.base.h getMvpContext() {
            com.yy.hiyo.component.publicscreen.callback.e r0 = this.a.d;
            if (r0 == null) goto L8;
            Object r1 = r0.c("mvpContext", new Object[0]);
            if ((r1 instanceof com.yy.hiyo.mvp.base.h) == true) goto L7;
            return null;
        L7:
            return (com.yy.hiyo.mvp.base.h) r1;
        L8:
            return null;
        }
    }

    static {
        C = com.yy.base.utils.x0.d(R.dimen.dp_5);
        D = com.yy.base.utils.x0.d(R.dimen.dp_2);
    }

    public a5(@NotNull View r4, boolean r5, int r6) {
        super(r4, r5, r6);
        this.A = new View[]{this.itemView, r5};
        YYTextView r7 = (YYTextView) this.itemView.findViewById(R.id.tv_c_text);
        this.t = r7;
        BaseUserTitleView r8 = (BaseUserTitleView) this.itemView.findViewById(R.id.butv_c);
        this.B = r8;
        this.u = (YYTextView) this.itemView.findViewById(R.id.tvTag);
        this.v = (RecycleImageView) this.itemView.findViewById(R.id.iv_family_party);
        this.w = (YYLinearLayout) this.itemView.findViewById(R.id.ll_container);
        this.x = (RecycleImageView) this.itemView.findViewById(R.id.iv_charge_label);
        ViewGroup r0 = (ViewGroup) this.itemView.findViewById(R.id.layout_reply_count);
        this.y = r0;
        this.z = (YYTextView) this.itemView.findViewById(R.id.tv_reply_count);
        r7.setMovementMethod(com.yy.appbase.ui.utils.c.a());
        r7.setOnClickListener(new u4(this));
        this.itemView.setOnClickListener(new v4(this));
        if (r0 == null) goto L5;
        r0.setOnClickListener(new w4(this));
    L5:
        r8.setOnMeasuredListener(new x4(this));
        r7.setAutoLinkMask(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void A0(View r2) {
        Message r3 = Message.obtain();
        r3.what = com.yy.appbase.a.d.Y0;
        r3.obj = new a(this);
        com.yy.framework.core.v.r().v(r3);
        com.yy.hiyo.component.publicscreen.reply.k.a.f(((PureTextMsg) E()).getCid());
    }

    private /* synthetic */ void B0(int r1, int r2) {
        M0();
    }

    private /* synthetic */ void C0(GiftMsg r2, Spannable r3) {
        if (r2 == E()) goto L5;
        return;
    L5:
        setContentText(r3);
    }

    private /* synthetic */ void D0(View r2) {
        ToastUtils.l(this.u.getContext(), R.string.tips_click_first_charge_label);
        H0();
    }

    private void E0() {
        if (this.s == 0) goto L5;
        return;
    L5:
        Object r0 = this.itemView.getParent();
        if (r0 != null) goto L8;
        return;
    L8:
        this.s = ((View) r0).getWidth();
    }

    private void F0(SpannableStringBuilder r11, Map<String, Integer> r12) {
        Iterator<Map.Entry<String, Integer>> r13 = r12.entrySet().iterator();
    L4:
        if (r13.hasNext() == false) goto L21;
        Map.Entry<String, Integer> r0 = r13.next();
        final String r1 = r0.getKey();
        int r2 = r0.getValue().intValue();
        int r3 = r11.toString().indexOf(r1, 0);
        if (r3 == (-1)) goto L4;
        int r4 = r1.length() + r3;
        int r5 = R.drawable.icon_link_unknown;
        int r6 = Color.parseColor("#FF9702");
        final String r7 = com.yy.base.utils.x0.k(R.string.tips_link_url_unknown);
        com.yy.appbase.unifyconfig.config.w5.a r8 = com.yy.appbase.unifyconfig.config.w5.b;
        String r9 = r8.a(r1, r2);
        if (TextUtils.isEmpty(r9) == true) goto L28;
        if (r2 != LinkLevel.LinkLevel_Safe.getValue()) goto L14;
        r5 = R.drawable.icon_link_safe;
        r6 = Color.parseColor("#00A8FF");
        r7 = com.yy.base.utils.x0.k(R.string.tips_link_url_safe);
    L18:
        if (r8.b() == false) goto L20;
        SpannableStringBuilder r10 = ChainSpan.L().e().q(r5, com.yy.weight.span.d.a(com.yy.base.utils.w0.d(12.0f), com.yy.base.utils.w0.d(12.0f)), com.yy.weight.span.c.f().h(com.yy.base.utils.w0.d(4.0f))).k(new y4(this, r7)).g().l();
        r11.insert(r3, r10);
        r3 = r3 + r10.length();
        r4 = r4 + r10.length();
    L20:
        r11.setSpan(new ChainSpan.ClickSpan(true, r6, new z4(r1)), r3, r4, 34);
        goto L4
    L14:
        if (r2 != LinkLevel.LinkLevel_Unsafe.getValue()) goto L16;
        r5 = R.drawable.icon_link_danger;
        r6 = Color.parseColor("#FF5E79");
        r7 = com.yy.base.utils.x0.k(R.string.tips_link_url_danger);
    L16:
        r1 = r9;
        goto L18
    L28:
        return;
    }

    private void G0() {
        if (this.t != null) goto L5;
        return;
    L5:
        M0();
    }

    private void H0() {
        com.yy.hiyo.component.publicscreen.callback.e r0 = this.d;
        if (r0 == null) goto L10;
        Object r1 = r0.c("pluginId", new Object[]{new Object()});
        Object r2 = this.d.c("pluginMode", new Object[]{new Object()});
        if ((r1 instanceof String) == true) goto L7;
        return;
    L7:
        if ((r2 instanceof Integer) == false) goto L12;
        com.yy.hiyo.component.publicscreen.helper.a.c(((Integer) r2).intValue(), (String) r1);
        return;
    L12:
        return;
    }

    private void I0() {
        com.yy.hiyo.component.publicscreen.callback.e r0 = this.d;
        if (r0 == null) goto L10;
        Object r1 = r0.c("pluginId", new Object[]{new Object()});
        Object r2 = this.d.c("pluginMode", new Object[]{new Object()});
        if ((r1 instanceof String) == true) goto L7;
        return;
    L7:
        if ((r2 instanceof Integer) == false) goto L12;
        com.yy.hiyo.component.publicscreen.helper.a.d(((Integer) r2).intValue(), (String) r1);
        return;
    L12:
        return;
    }

    private void J0(final GiftMsg r3) {
        if (r3 == null) goto L4;
        new GiftMsg.GiftContentParse(r3, new r4(this, r3)).e();
        return;
    L4:
        this.t.setText("");
    }

    private void K0(CharSequence r6, int r7) {
        int r1 = 0;
        if (I() == false) goto L8;
        int r8 = (int) Math.ceil(r7 / this.t.getPaint().measureText(" "));
        StringBuilder r0 = new StringBuilder();
    L5:
        if (r1 >= r8) goto L7;
        r0.append(" ");
        r1 = r1 + 1;
        goto L5
    L7:
        this.t.setText(SpannableStringBuilder.valueOf(r0).append(r6));
        return;
    L8:
        SpannableStringBuilder r2 = new SpannableStringBuilder(r6);
        com.yy.hiyo.channel.component.publicscreen.holder.a r3 = new com.yy.hiyo.channel.component.publicscreen.holder.a(1, r7);
        int r9 = r6.toString().indexOf("\n");
        if (r9 != (-1)) goto L11;
        r9 = r2.length();
    L11:
        r2.setSpan(r3, 0, r9, 17);
        this.t.setText(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void L0() {
        if (this.u == null) goto L31;
        com.yy.hiyo.component.publicscreen.theme.c r0 = this.f;
        if (r0 == null) goto L10;
        if (ChannelDefine.a(r0.C2()) == false) goto L10;
        return;
    L10:
        if (((PureTextMsg) E()).isFirstCharge() == true) goto L12;
        this.x.setVisibility(8);
    L16:
        this.u.setVisibility(8);
        int r1 = com.scwang.smartrefresh.layout.util.b.b(2.0f);
        if (this.u.getVisibility() != 0) goto L19;
    L28:
        this.v.setVisibility(8);
        this.w.setPadding(0, 0, 0, 0);
    L29:
        this.x.setOnClickListener(new t4(this));
        return;
    L19:
        if (this.x.getVisibility() == 0) goto L28;
        if (((PureTextMsg) E()).hasPartyLabel() == false) goto L24;
    L22:
        this.v.setVisibility(0);
        this.w.setPadding(r1, r1, r1, r1);
        goto L29
    L24:
        if (this.i == false) goto L28;
        if (w0() == false) goto L28;
    L12:
        if (this.x.getVisibility() != 8) goto L14;
        I0();
    L14:
        this.x.setVisibility(0);
        goto L16
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void M0() {
        PureTextMsg r0 = (PureTextMsg) E();
        if ((r0 instanceof GiftMsg) == false) goto L5;
        J0((GiftMsg) r0);
        return;
    L5:
        if (r0 == null) goto L9;
        setContentText(r0.getMsgText());
        return;
    }

    public static /* synthetic */ void i0(a5 r0, View r1) {
        r0.lambda$new$1(r1);
    }

    public static /* synthetic */ void j0(a5 r0, View r1) {
        r0.D0(r1);
    }

    public static /* synthetic */ Unit k0(String r0) {
        return z0(r0);
    }

    public static /* synthetic */ void l0(a5 r0, GiftMsg r1, Spannable r2) {
        r0.C0(r1, r2);
    }

    private /* synthetic */ void lambda$new$0(View r2) {
        if (this.t.getSelectionStart() == (-1)) goto L5;
        return;
    L5:
        if (this.t.getSelectionEnd() == (-1)) goto L7;
        return;
    L7:
        if (this.d == null) goto L12;
        Message r3 = Message.obtain();
        r3.obj = E();
        r3.what = com.yy.hiyo.channel.base.bean.a.E;
        this.d.b(r3);
        return;
    }

    private /* synthetic */ void lambda$new$1(View r2) {
        if (this.d == null) goto L6;
        Message r3 = Message.obtain();
        r3.obj = E();
        r3.what = com.yy.hiyo.channel.base.bean.a.F;
        this.d.b(r3);
        return;
    }

    public static /* synthetic */ void m0(a5 r0, View r1) {
        r0.lambda$new$0(r1);
    }

    public static /* synthetic */ void n0(a5 r0, String r1) {
        r0.y0(r1);
    }

    public static /* synthetic */ Unit o0(String r0) {
        return x0(r0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.yy.hiyo.channel.publicscreen.BaseImMsg] */
    @KvoMethodAnnotation(name = "dataChangedFlag", sourceClass = NewUserTagData.class, thread = 1)
    private void onNewUseLabelsChange(@NotNull com.yy.base.event.kvo.b r5) {
        ?? r0 = E();
        if (r0 != 0) goto L5;
        return;
    L5:
        if (com.yy.base.utils.r.f(((NewUserTagData) r5.t()).getLabels()) == false) goto L7;
        return;
    L7:
        if (r0.isNewComer() == true) goto L9;
        return;
    L9:
        if (r0.getUpgradeLabelId() <= 0) goto L15;
        L0();
        return;
    }

    public static /* synthetic */ void r0(a5 r0, View r1) {
        r0.A0(r1);
    }

    public static /* synthetic */ void s0(a5 r0, int r1, int r2) {
        r0.B0(r1, r2);
    }

    private void setContentText(CharSequence r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.length() == 0) goto L18;
        com.yy.hiyo.component.publicscreen.theme.c r0 = this.f;
        boolean r1 = true;
        if (r0 != null) goto L9;
    L11:
        r1 = false;
    L12:
        if (r1 == false) goto L14;
        SpannableStringBuilder r4 = v0(r3);
        this.t.setText(r4);
        return;
    L14:
        K0(r3, u0((ViewGroup.MarginLayoutParams) this.t.getLayoutParams()));
        return;
    L9:
        if (r0.C2() != 1) goto L11;
    }

    private int u0(ViewGroup.MarginLayoutParams r10) {
        FlowLayout r0 = this.B.getFlowLayout();
        if (r0.getRowsCount() <= 0) goto L5;
        int r1 = r0.b(r0.getRowsCount() - 1);
        Paint.FontMetricsInt r3 = this.t.getPaint().getFontMetricsInt();
        int r4 = r3.bottom - r3.top;
        int r5 = r4 + ((r1 - r4) / 2);
    L6:
        int r2 = r0.getLastRowWidth();
        E0();
        int r6 = this.s;
        if (r6 > 0) goto L9;
    L12:
        r10.topMargin = C;
        this.t.setLayoutParams(r10);
        return 0;
    L9:
        if ((r2 / r6) > 0.9d) goto L12;
        r10.topMargin = -r5;
        this.t.setLayoutParams(r10);
        return r2 + D;
    L5:
        r5 = 0;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private SpannableStringBuilder v0(CharSequence r9) {
        SpannableStringBuilder r0 = new SpannableStringBuilder(r9);
        if (this.i == false) goto L9;
        Matcher r10 = com.yy.appbase.util.q.a.a(r0);
    L6:
        if (r10.find() == false) goto L11;
        final String r1 = r10.group();
        int r2 = r10.start();
        int r3 = r10.end();
        r0.setSpan(new ChainSpan.ClickSpan(true, Color.parseColor("#00A8FF"), new s4(r1)), r2, r3, 34);
    L11:
        return r0;
    L9:
        if (((PureTextMsg) E()).getLinkMap() == null) goto L11;
        F0(r0, ((PureTextMsg) E()).getLinkMap());
        goto L11
    }

    private boolean w0() {
        FamilyPartyModuleData r0 = ((com.yy.hiyo.channel.base.service.familypartyactivity.d) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.familypartyactivity.d.class)).N6();
        com.yy.hiyo.channel.base.service.j r1 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r1 != null) goto L5;
        return false;
    L5:
        com.yy.hiyo.channel.base.bean.z r3 = r1.E3().y6();
        if (r0 != null) goto L8;
        return false;
    L8:
        if (r0.getActivity() == null) goto L19;
        if (r3 != null) goto L11;
        return false;
    L11:
        if (r0.getActivityState() == ActStatus.Beginning.getValue()) goto L13;
        return false;
    L13:
        if (com.yy.base.utils.p1.k(r0.getActivity().cid, r1.e()) == true) goto L15;
        return false;
    L15:
        if (com.yy.base.utils.p1.k(r0.getActivity().family.fid, r3.d()) == false) goto L23;
        return true;
    L23:
        return false;
    L19:
        return false;
    }

    private static /* synthetic */ Unit x0(String r2) {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        ((com.yy.appbase.service.h0) r0.U(com.yy.appbase.service.h0.class)).sw(r2, "");
    L6:
        return Unit.a;
    }

    private /* synthetic */ void y0(String r4) {
        com.yy.appbase.ui.dialog.k0 r0 = new com.yy.appbase.ui.dialog.k0(r4, true, null);
        r0.f(false);
        new com.yy.framework.core.ui.dialog.frame.h(this.itemView.getContext()).x(r0);
    }

    private static /* synthetic */ Unit z0(String r2) {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        ((com.yy.appbase.service.h0) r0.U(com.yy.appbase.service.h0.class)).sw(r2, "");
    L6:
        return Unit.a;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        t0((PureTextMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected View[] F() {
        return this.A;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected void U() {
        ((View) this.g).setPadding(0, 0, 0, com.yy.base.utils.w0.d(5.0f));
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.e, com.yy.hiyo.component.publicscreen.holder.d
    protected void d0(@NotNull com.yy.hiyo.component.publicscreen.theme.c r1, boolean r2) {
        super.d0(r1, r2);
        h0(true);
    }

    @KvoMethodAnnotation(name = "msgText", sourceClass = PureTextMsg.class, thread = 1)
    final void onMsgTextChange(@NotNull com.yy.base.event.kvo.b r1) {
        G0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "kvo_reply_count", sourceClass = PureTextMsg.class, thread = 1)
    final void onReplyCount(@NotNull com.yy.base.event.kvo.b r5) {
        if (this.y != null) goto L5;
        return;
    L5:
        int r6 = ((Integer) r5.n(0)).intValue();
        if (r6 > 0) goto L8;
        this.y.setVisibility(8);
        return;
    L8:
        if (this.y.getVisibility() != 8) goto L10;
        com.yy.hiyo.component.publicscreen.reply.k.a.g(((PureTextMsg) E()).getCid());
    L10:
        this.y.setVisibility(0);
        this.z.setText(com.yy.base.utils.x0.l(R.string.tip_reply_detail_reply_count, new Object[]{Integer.valueOf(r6)}));
    }

    public void t0(PureTextMsg r2, int r3) {
        super.A(r2, r3);
        L0();
        this.q.e("new_user_tag", ((com.yy.hiyo.component.publicscreen.model.a) ServiceManagerProxy.getService(com.yy.hiyo.component.publicscreen.model.a.class)).getData());
    }

    @KvoMethodAnnotation(name = "isFirstCharge", sourceClass = BaseImMsg.class, thread = 1)
    public void updateFirstCharge(com.yy.base.event.kvo.b r1) {
        L0();
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected void z() {
        this.t.setSingleLine();
        this.t.setMovementMethod(null);
        this.t.setEllipsize(TextUtils.TruncateAt.END);
        ViewGroup.LayoutParams r0 = this.t.getLayoutParams();
        r0.width = -1;
        this.t.setLayoutParams(r0);
    }
}
