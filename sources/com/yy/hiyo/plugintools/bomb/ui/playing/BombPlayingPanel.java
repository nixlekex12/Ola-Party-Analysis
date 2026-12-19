package com.yy.hiyo.plugintools.bomb.ui.playing;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.plugintools.base.bomb.BombModuleData;
import com.yy.hiyo.plugintools.base.bomb.PLAYTYPE;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BombPlayingPanel extends YYFrameLayout {

    @NotNull
    public static final a j = null;

    @NotNull
    private final Context a;

    @NotNull
    private final com.yy.hiyo.plugintools.bomb.callback.a b;

    @NotNull
    private final com.yy.hiyo.plugintools.bomb.d c;

    @NotNull
    private final j d;

    @NotNull
    private final com.yy.hiyo.plugintools.databinding.a f;

    @Nullable
    private AbsChannelWindow g;

    @NotNull
    private final j h;

    @NotNull
    private me.drakeet.multitype.f i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public BombPlayingPanel(@NotNull Context r4, @NotNull com.yy.hiyo.plugintools.bomb.callback.a r5) {
        Intrinsics.checkNotNullParameter(r4, "mContext");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.a = r4;
        this.b = r5;
        this.c = r5.Z8();
        this.d = k.b(new BombPlayingPanel$binder$2(this));
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.plugintools.databinding.a r7 = com.yy.hiyo.plugintools.databinding.a.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ingPanelBinding::inflate)");
        this.f = r7;
        this.h = k.b(new BombPlayingPanel$mPanel$2(this));
        this.i = new me.drakeet.multitype.f();
        uc();
        getBinder().d(this.c.Zh());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.plugintools.databinding.a.c(r8, this, true);
        goto L7
    }

    private static final void Ac(BombPlayingPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.qc();
    }

    private static final void Bc(BombPlayingPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.c7();
    }

    private static final void Cc(BombPlayingPanel r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.b.H5(0, 0);
    }

    private static final void Ec(BombPlayingPanel r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.c.Zh().getSelectIndex() >= 0) goto L5;
    L7:
        r4.b.H5(0, 0);
        m.d("BombPlayingPanel", "click publishAnswer and index:" + r4.c.Zh().getSelectIndex() + " uid:" + r4.c.Zh().getSelectUid(), new Object[0]);
        return;
    L5:
        if (r4.c.Zh().getSelectUid() <= 0) goto L7;
        r4.b.H5(r4.c.Zh().getSelectIndex(), r4.c.Zh().getSelectUid());
    }

    private final void Fc() {
        this.i.w(m1.class, SelectSeatVH.k.a(this.b));
        GridLayoutManager r0 = new GridLayoutManager(getContext(), 4);
        r0.setOrientation(1);
        this.f.t.setLayoutManager(r0);
        this.f.t.setAdapter(this.i);
        this.f.t.setItemAnimator(null);
    }

    private final void Ic() {
        this.c.Zh().setSelectUid(0);
        com.yy.hiyo.plugintools.bomb.c r0 = com.yy.hiyo.plugintools.bomb.c.a;
        r0.j(this.c.Zh().getType());
        this.f.u.setVisibility(0);
        r0.m(this.c.Zh().getType());
    }

    private final void Jc() {
        boolean r0 = this.c.Zh().isManager();
        RecycleImageView r1 = this.f.f;
        int r2 = 0;
        if (r0 == false) goto L5;
        int r4 = 0;
    L6:
        r1.setVisibility(r4);
        YYConstraintLayout r3 = this.f.o;
        if (r0 == false) goto L9;
        int r5 = 0;
    L10:
        r3.setVisibility(r5);
        RecycleImageView r6 = this.f.h;
        if (r0 == false) goto L13;
        int r7 = 0;
    L14:
        r6.setVisibility(r7);
        RecycleImageView r8 = this.f.j;
        if (r0 == false) goto L17;
        int r9 = 0;
    L18:
        r8.setVisibility(r9);
        YYTextView r10 = this.f.i;
        if (r0 == false) goto L21;
        int r11 = 0;
    L22:
        r10.setVisibility(r11);
        YYTextView r12 = this.f.p;
        if (r0 == false) goto L25;
        int r13 = 0;
    L26:
        r12.setVisibility(r13);
        RecycleImageView r14 = this.f.w;
        if (r0 == true) goto L29;
        int r15 = 0;
    L30:
        r14.setVisibility(r15);
        YYConstraintLayout r16 = this.f.b;
        if (r0 == false) goto L34;
        r2 = 8;
    L34:
        r16.setVisibility(r2);
        int r17 = this.c.Zh().getType();
        PLAYTYPE r18 = PLAYTYPE.WORD;
        String r19 = "";
        if (r17 != r18.getValue()) goto L39;
        String r20 = this.c.Zh().getGroupText();
        if (r20 != null) goto L41;
        r20 = "";
    L41:
        if (this.c.Zh().getType() != r18.getValue()) goto L46;
        String r21 = this.c.Zh().getWord();
        if (r21 == null) goto L47;
        r19 = r21;
    L47:
        this.f.k.setText(r20);
        this.f.g.setText(r19);
        this.f.r.setText(r20);
        if (r0 == false) goto L54;
        if (this.c.Zh().getType() != r18.getValue()) goto L52;
        int r22 = R.string.sub_tittle_word_bomb_playing_manager_panel;
    L57:
        String r23 = x0.k(r22);
        this.f.x.setText(r23);
        return;
    L52:
        r22 = R.string.sub_tittle_num_bomb_playing_manager_panel;
        goto L57
    L54:
        if (this.c.Zh().getType() != r18.getValue()) goto L56;
        r22 = R.string.sub_tittle_word_bomb_playing_panel;
        goto L57
    L56:
        r22 = R.string.sub_tittle_num_bomb_playing_panel;
        goto L57
    L46:
        r19 = String.valueOf(this.c.Zh().getNumber());
        goto L47
    L39:
        StringBuilder r24 = new StringBuilder();
        r24.append(this.c.Zh().getNumberMin());
        r24.append('-');
        r24.append(this.c.Zh().getNumberMax());
        r20 = r24.toString();
        goto L41
    L29:
        r15 = 8;
        goto L30
    L25:
        r13 = 8;
        goto L26
    L21:
        r11 = 8;
        goto L22
    L17:
        r9 = 8;
        goto L18
    L13:
        r7 = 8;
        goto L14
    L9:
        r5 = 8;
        goto L10
    L5:
        r4 = 8;
        goto L6
    }

    public static /* synthetic */ void gc(BombPlayingPanel r0, View r1) {
        Bc(r0, r1);
    }

    private final com.yy.base.event.kvo.helper.a getBinder() {
        return (com.yy.base.event.kvo.helper.a) this.d.getValue();
    }

    private final l getMPanel() {
        return (l) this.h.getValue();
    }

    public static /* synthetic */ void hc(BombPlayingPanel r0, View r1) {
        xc(r0, r1);
    }

    public static /* synthetic */ void jc(BombPlayingPanel r0, View r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void lc(BombPlayingPanel r0, View r1) {
        Ec(r0, r1);
    }

    public static /* synthetic */ void mc(BombPlayingPanel r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void pc(BombPlayingPanel r0, View r1) {
        wc(r0, r1);
    }

    private final void qc() {
        this.f.u.setVisibility(8);
    }

    private final void setClickEnable(boolean r2) {
        this.f.q.setEnabled(r2);
        if (r2 == false) goto L5;
        this.f.q.setTextColor(i.e("#FF000000"));
        YYTextView r3 = this.f.q;
        int r0 = R.drawable.bg_ffef16_corner_5;
    L6:
        r3.setBackgroundResource(r0);
        return;
    L5:
        this.f.q.setTextColor(i.e("#4D000000"));
        r3 = this.f.q;
        r0 = R.drawable.bg_gray_corner_5;
        goto L6
    }

    private final void uc() {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        getMPanel().setShowAnim(getMPanel().createBottomShowAnimation());
        getMPanel().setHideAnim(getMPanel().createBottomHideAnimation());
        getMPanel().setContent(this, r0);
        this.f.h.setOnClickListener(new com.yy.hiyo.plugintools.bomb.ui.playing.a(this));
        this.f.p.setOnClickListener(new b(this));
        this.f.c.setOnClickListener(new c(this));
        this.f.s.setOnClickListener(new d(this));
        this.f.v.setOnClickListener(new e(this));
        this.f.q.setOnClickListener(new f(this));
        Fc();
        YYTextView r1 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.bombTv");
        FontUtils.FontType r2 = FontUtils.FontType.HagoTitle;
        com.yy.weight.extensions.k.D(r1, r2);
        YYTextView r3 = this.f.r;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.rangeTv");
        com.yy.weight.extensions.k.D(r3, r2);
        YYTextView r4 = this.f.p;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.openSelectBtn");
        com.yy.weight.extensions.k.D(r4, FontUtils.FontType.ROBOTO_MEDIUM);
        YYTextView r5 = this.f.i;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.endBtn");
        com.yy.weight.extensions.k.D(r5, FontUtils.FontType.ROBOTO_REGULAR);
        YYTextView r6 = this.f.y;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.titleTv");
        com.yy.weight.extensions.k.D(r6, r2);
    }

    private static final void wc(BombPlayingPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.xc();
    }

    private static final void xc(BombPlayingPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Ic();
    }

    public final void a0(@Nullable AbsChannelWindow r3) {
        qc();
        this.b.H8();
        this.i.y(this.b.getChannel().T2().E());
        this.i.notifyDataSetChanged();
        Jc();
        this.g = r3;
        if (r3 == null) goto L8;
        e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L9;
        r4.xc(getMPanel(), true);
        return;
    L9:
        return;
    }

    @NotNull
    public final com.yy.hiyo.plugintools.bomb.callback.a getCallback() {
        return this.b;
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }

    @NotNull
    public final com.yy.hiyo.plugintools.bomb.d getService() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void j() {
        this.b.H8();
        qc();
        AbsChannelWindow r0 = this.g;
        if (r0 == null) goto L8;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L9;
        r1.jc(getMPanel(), true);
        return;
    L9:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j();
    }

    @KvoMethodAnnotation(name = "key_select_seat_uid", sourceClass = BombModuleData.class)
    public final void onSelectUidChange(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        if (this.c.Zh().getSelectUid() <= 0) goto L5;
        boolean r6 = true;
    L6:
        setClickEnable(r6);
        return;
    L5:
        r6 = false;
        goto L6
    }
}
