package com.yy.hiyo.plugintools.common.ui;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.e0;
import com.yy.hiyo.plugintools.base.bomb.BombModuleData;
import com.yy.hiyo.plugintools.base.bomb.NumRange;
import com.yy.hiyo.plugintools.base.bomb.PLAYTYPE;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.hitbymouth.NumberConfig;
import net.ihago.money.api.hitbymouth.RandomWordRes;
import net.ihago.money.api.hitbymouth.WordItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ToolPanelSelectBombVH extends BaseItemBinder.ViewHolder<com.yy.hiyo.plugintools.common.data.b> {

    @NotNull
    public static final a o = null;

    @NotNull
    private final View b;

    @NotNull
    private final com.yy.hiyo.plugintools.common.callback.c c;

    @NotNull
    private final YYConstraintLayout d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final YYConstraintLayout h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private final YYTextView j;

    @NotNull
    private final YYTextView k;

    @NotNull
    private final ArrayList<YYTextView> l;

    @Nullable
    private final com.yy.hiyo.plugintools.bomb.d m;

    @NotNull
    private final kotlin.j n;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.plugintools.common.ui.ToolPanelSelectBombVH$a$a, reason: collision with other inner class name */
        public static final class C2236a extends BaseItemBinder<com.yy.hiyo.plugintools.common.data.b, ToolPanelSelectBombVH> {
            final /* synthetic */ com.yy.hiyo.plugintools.common.callback.c b;

            C2236a(com.yy.hiyo.plugintools.common.callback.c r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected ToolPanelSelectBombVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_vh_tool_panel_select_bomb, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new ToolPanelSelectBombVH(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.plugintools.common.data.b, ToolPanelSelectBombVH> a(@NotNull com.yy.hiyo.plugintools.common.callback.c r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C2236a(r2);
        }
    }

    public static final class b implements com.yy.appbase.push.pushhiido.a<RandomWordRes> {
        final /* synthetic */ ToolPanelSelectBombVH a;

        b(ToolPanelSelectBombVH r1) {
            this.a = r1;
        }

        public void a(@Nullable RandomWordRes r4) {
            YYTextView r0 = ToolPanelSelectBombVH.C(this.a);
            String r1 = null;
            if (r4 == null) goto L5;
            String r2 = r4.word;
        L6:
            r0.setText(r2);
            BombModuleData r3 = this.a.F().Zh();
            if (r4 == null) goto L9;
            r1 = r4.word;
        L9:
            if (r1 != null) goto L11;
            r1 = "";
        L11:
            r3.setRandomWord(r1);
            return;
        L5:
            r2 = null;
            goto L6
        }

        @Override // com.yy.appbase.push.pushhiido.a
        public /* bridge */ /* synthetic */ void onSuccess(RandomWordRes r1) {
            a(r1);
        }
    }

    static {
        o = new a(null);
    }

    public ToolPanelSelectBombVH(@NotNull View r7, @NotNull com.yy.hiyo.plugintools.common.callback.c r8) {
        Intrinsics.checkNotNullParameter(r7, "itemView");
        Intrinsics.checkNotNullParameter(r8, "callback");
        super(r7);
        this.b = r7;
        this.c = r8;
        View r0 = r7.findViewById(R.id.wordPanel);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.wordPanel)");
        this.d = (YYConstraintLayout) r0;
        View r1 = r7.findViewById(R.id.groupTypeTv);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.groupTypeTv)");
        YYTextView r2 = (YYTextView) r1;
        this.f = r2;
        View r3 = r7.findViewById(R.id.wordTv);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.wordTv)");
        YYTextView r4 = (YYTextView) r3;
        this.g = r4;
        View r5 = r7.findViewById(R.id.numPanel);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.numPanel)");
        this.h = (YYConstraintLayout) r5;
        View r6 = r7.findViewById(R.id.num1Tv);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.num1Tv)");
        YYTextView r9 = (YYTextView) r6;
        this.i = r9;
        View r10 = r7.findViewById(R.id.num2Tv);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.num2Tv)");
        YYTextView r11 = (YYTextView) r10;
        this.j = r11;
        View r12 = r7.findViewById(R.id.num3Tv);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.num3Tv)");
        YYTextView r13 = (YYTextView) r12;
        this.k = r13;
        this.l = r.g(new YYTextView[]{r9, r11, r13});
        com.yy.hiyo.channel.service.a r14 = r8.ee();
        BombModuleData r15 = null;
        if ((r14 instanceof com.yy.hiyo.plugintools.bomb.d) == false) goto L5;
        com.yy.hiyo.plugintools.bomb.d r16 = (com.yy.hiyo.plugintools.bomb.d) r14;
    L6:
        this.m = r16;
        this.n = kotlin.k.b(new ToolPanelSelectBombVH$binder$2(this));
        r2.setOnClickListener(new c(this));
        r4.setOnClickListener(new d(this));
        r9.setOnClickListener(new e(this));
        r11.setOnClickListener(new f(this));
        r13.setOnClickListener(new g(this));
        com.yy.base.event.kvo.helper.a r17 = E();
        if (r16 == null) goto L9;
        r15 = r16.Zh();
    L9:
        r17.d(r15);
        if (e0.i() == false) goto L13;
        r2.setGravity(21);
        r4.setGravity(21);
        return;
    L13:
        return;
    L5:
        r16 = null;
        goto L6
    }

    private static final void A(ToolPanelSelectBombVH r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.D(NumRange.INDEX1.getValue());
    }

    private static final void B(ToolPanelSelectBombVH r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.D(NumRange.INDEX2.getValue());
    }

    public static final /* synthetic */ YYTextView C(ToolPanelSelectBombVH r0) {
        return r0.g;
    }

    private final void D(int r2) {
        com.yy.hiyo.plugintools.bomb.d r0 = this.m;
        if (r0 == null) goto L5;
        BombModuleData r1 = r0.Zh();
    L6:
        if (r1 == null) goto L10;
        r1.setNumRange(r2);
    L10:
        if (r2 != NumRange.INDEX0.getValue()) goto L13;
        com.yy.hiyo.plugintools.bomb.c.a.e();
        return;
    L13:
        if (r2 != NumRange.INDEX1.getValue()) goto L16;
        com.yy.hiyo.plugintools.bomb.c.a.d();
        return;
    L16:
        if (r2 != NumRange.INDEX2.getValue()) goto L21;
        com.yy.hiyo.plugintools.bomb.c.a.u();
        return;
    L21:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final com.yy.base.event.kvo.helper.a E() {
        return (com.yy.base.event.kvo.helper.a) this.n.getValue();
    }

    private final void G(YYTextView r5) {
        Iterator<T> r0 = this.l.iterator();
    L4:
        if (r0.hasNext() == false) goto L18;
        YYTextView r1 = (YYTextView) r0.next();
        if (Intrinsics.c(r5, r1) == false) goto L12;
        Drawable r2 = r1.getBackground();
        if (r2 == null) goto L11;
        r2.setLevel(1);
    L11:
        FontUtils.FontType r3 = FontUtils.FontType.ROBOTO_BOLD;
    L17:
        com.yy.weight.extensions.k.D(r1, r3);
        goto L4
    L12:
        Drawable r4 = r1.getBackground();
        if (r4 == null) goto L16;
        r4.setLevel(0);
    L16:
        r3 = FontUtils.FontType.ROBOTO_REGULAR;
        goto L17
    }

    private final void H() {
        Drawable r0 = this.g.getBackground();
        if (r0 == null) goto L6;
        r0.setLevel(1);
    L6:
        this.g.setTextColor(Color.parseColor("#FFEF16"));
        com.yy.hiyo.plugintools.bomb.d r1 = this.m;
        if (r1 == null) goto L14;
        BombModuleData r2 = r1.Zh();
        if (r2 == null) goto L15;
        WordItem r3 = r2.getSelectWord();
        if (r3 == null) goto L16;
        String r4 = r3.key;
        Intrinsics.checkNotNullExpressionValue(r4, "this.key");
        J(r4);
        return;
    L16:
        return;
    L15:
        return;
    }

    private final void J(String r3) {
        com.yy.hiyo.plugintools.bomb.d r0 = this.m;
        if (r0 == null) goto L6;
        r0.hi(r3, new b(this));
        return;
    }

    private final void K() {
        com.yy.hiyo.plugintools.bomb.d r0 = this.m;
        boolean r1 = true;
        if (r0 == null) goto L9;
        BombModuleData r2 = r0.Zh();
        if (r2 == null) goto L9;
        if (r2.getNumRange() != NumRange.INDEX0.getValue()) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == false) goto L13;
        YYTextView r4 = this.i;
    L12:
        G(r4);
        return;
    L13:
        com.yy.hiyo.plugintools.bomb.d r5 = this.m;
        if (r5 == null) goto L20;
        BombModuleData r6 = r5.Zh();
        if (r6 == null) goto L20;
        if (r6.getNumRange() != NumRange.INDEX1.getValue()) goto L20;
    L21:
        if (r1 == false) goto L23;
        r4 = this.j;
        goto L12
    L23:
        r4 = this.k;
    L20:
        r1 = false;
    L9:
        r3 = false;
        goto L10
    }

    public static /* synthetic */ void s(ToolPanelSelectBombVH r0, View r1) {
        B(r0, r1);
    }

    public static /* synthetic */ void t(ToolPanelSelectBombVH r0, View r1) {
        y(r0, r1);
    }

    public static /* synthetic */ void u(ToolPanelSelectBombVH r0, View r1) {
        A(r0, r1);
    }

    public static /* synthetic */ void v(ToolPanelSelectBombVH r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void w(ToolPanelSelectBombVH r0, View r1) {
        x(r0, r1);
    }

    private static final void x(ToolPanelSelectBombVH r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.plugintools.bomb.c.a.r();
        r0.c.pc();
    }

    private static final void y(ToolPanelSelectBombVH r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.H();
    }

    private static final void z(ToolPanelSelectBombVH r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.D(NumRange.INDEX0.getValue());
    }

    @Nullable
    public final com.yy.hiyo.plugintools.bomb.d F() {
        return this.m;
    }

    public void I(@NotNull com.yy.hiyo.plugintools.common.data.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        K();
    }

    @KvoMethodAnnotation(name = "key_num_config", sourceClass = BombModuleData.class)
    public final void onNumConfigChange(@NotNull com.yy.base.event.kvo.b r11) {
        Intrinsics.checkNotNullParameter(r11, "eventIntent");
        com.yy.hiyo.plugintools.bomb.d r12 = this.m;
        if (r12 == null) goto L34;
        BombModuleData r13 = r12.Zh();
        if (r13 == null) goto L34;
        NumberConfig r14 = r13.getNumberConfig();
        if (r14 == null) goto L34;
        List<NumberConfig.Item> r15 = r14.list;
        if (r15 == null) goto L34;
        YYTextView r1 = this.i;
        if (r15.size() < 1) goto L13;
        int r2 = 0;
    L14:
        r1.setVisibility(r2);
        YYTextView r3 = this.j;
        if (r15.size() < 2) goto L17;
        int r4 = 0;
    L18:
        r3.setVisibility(r4);
        YYTextView r5 = this.k;
        if (r15.size() < 3) goto L21;
        int r6 = 0;
    L22:
        r5.setVisibility(r6);
        YYTextView r7 = this.i;
        String r8 = "";
        if (r15.size() < 1) goto L25;
        StringBuilder r9 = new StringBuilder();
        r9.append(r15.get(0).min);
        r9.append('-');
        r9.append(r15.get(0).max);
        String r10 = r9.toString();
    L26:
        r7.setText(r10);
        YYTextView r16 = this.j;
        if (r15.size() < 2) goto L29;
        StringBuilder r17 = new StringBuilder();
        r17.append(r15.get(1).min);
        r17.append('-');
        r17.append(r15.get(1).max);
        String r18 = r17.toString();
    L30:
        r16.setText(r18);
        YYTextView r19 = this.k;
        if (r15.size() < 3) goto L33;
        StringBuilder r20 = new StringBuilder();
        r20.append(r15.get(2).min);
        r20.append('-');
        r20.append(r15.get(2).max);
        r8 = r20.toString();
    L33:
        r19.setText(r8);
        goto L34
    L29:
        r18 = "";
        goto L30
    L25:
        r10 = "";
        goto L26
    L21:
        r6 = 8;
        goto L22
    L17:
        r4 = 8;
        goto L18
    L13:
        r2 = 8;
    L34:
        com.yy.hiyo.plugintools.bomb.d r110 = this.m;
        if (r110 == null) goto L41;
        BombModuleData r111 = r110.Zh();
        if (r111 == null) goto L41;
        NumberConfig r112 = r111.getNumberConfig();
        if (r112 == null) goto L41;
        List<NumberConfig.Item> r113 = r112.list;
    L42:
        if (r113 != null) goto L47;
        Iterator<T> r114 = this.l.iterator();
    L45:
        if (r114.hasNext() == false) goto L49;
        ((YYTextView) r114.next()).setVisibility(8);
        goto L45
    L49:
        return;
    L47:
        return;
    L41:
        r113 = null;
        goto L42
    }

    @KvoMethodAnnotation(name = "key_num_range_type", sourceClass = BombModuleData.class)
    public final void onNumRangeChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        K();
    }

    @KvoMethodAnnotation(name = "key_bomb_play_type", sourceClass = BombModuleData.class)
    public final void onPlayTypeChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        Drawable r4 = this.g.getBackground();
        if (r4 == null) goto L6;
        r4.setLevel(0);
    L6:
        this.g.setTextColor(Color.parseColor("#FFFFFF"));
        com.yy.hiyo.plugintools.bomb.d r5 = this.m;
        if (r5 == null) goto L13;
        BombModuleData r6 = r5.Zh();
        if (r6 == null) goto L13;
        if (r6.getType() != PLAYTYPE.WORD.getValue()) goto L13;
        boolean r7 = true;
    L15:
        if (r7 == false) goto L17;
        this.d.setVisibility(0);
        this.h.setVisibility(8);
        return;
    L17:
        this.d.setVisibility(8);
        this.h.setVisibility(0);
        return;
    L13:
        r7 = false;
        goto L15
    }

    @KvoMethodAnnotation(name = "key_select_word_group", sourceClass = BombModuleData.class)
    public final void onWordConfigChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        com.yy.hiyo.plugintools.bomb.d r4 = this.m;
        if (r4 == null) goto L10;
        BombModuleData r5 = r4.Zh();
        if (r5 == null) goto L11;
        WordItem r6 = r5.getSelectWord();
        if (r6 == null) goto L12;
        this.f.setText(r6.text);
        this.m.Zh().setRandomWord("");
        String r7 = r6.key;
        Intrinsics.checkNotNullExpressionValue(r7, "this.key");
        J(r7);
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.plugintools.common.data.b r1) {
        I(r1);
    }
}
