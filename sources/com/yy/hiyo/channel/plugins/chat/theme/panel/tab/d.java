package com.yy.hiyo.channel.plugins.chat.theme.panel.tab;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.o;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d extends YYConstraintLayout implements View.OnClickListener {

    @NotNull
    private final YYSvgaImageView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final YYRecyclerView i;

    @NotNull
    private final YYSvgaImageView j;

    @NotNull
    private final YYRecyclerView k;

    @NotNull
    private List<String> l;
    private int m;

    @NotNull
    private final YYLinearLayout[] n;

    @NotNull
    private final RecycleImageView[] o;

    @NotNull
    private final YYProgressBar[] p;

    @NotNull
    private final String[] q;

    @NotNull
    private final ProgressTimer r;

    @NotNull
    private final List<GiftItemInfo> s;

    @NotNull
    private final List<String> t;

    @NotNull
    private final f u;

    @NotNull
    private final f v;
    private boolean w;
    private boolean x;
    private int y;

    @Nullable
    private String z;

    public static final class a implements com.yy.hiyo.channel.plugins.chat.theme.panel.tab.a {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.chat.theme.panel.tab.a
        public void a(long r6) {
            if (r6 < 0) goto L10;
            d.t3(this.a)[d.r3(this.a)].setProgress((int) (((40 - r6) / 40) * 100));
            if (r6 != 0) goto L11;
            int r7 = d.u3(this.a);
            if (r7 == (-1)) goto L12;
            d.v3(this.a, r7);
            return;
        L12:
            return;
        L11:
            return;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ d a;

        public b(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            d.s3(this.a).h(40);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(@NotNull Context r10) {
        Intrinsics.checkNotNullParameter(r10, "context");
        super(r10);
        this.l = new ArrayList();
        int r3 = 0;
        this.q = new String[]{x0.k(R.string.chat_room_theme_tab_effects), x0.k(R.string.chat_room_theme_tab_entrance), x0.k(R.string.chat_room_theme_tab_gift), x0.k(R.string.chat_room_theme_tab_bigface), x0.k(R.string.chat_room_theme_tab_seat)};
        this.s = new ArrayList();
        this.t = new ArrayList();
        this.y = a1.f().m() - w0.d(70.0f);
        View.inflate(r10, R.layout.panel_theme_room_theme_tab, this);
        View r11 = findViewById(R.id.panel_theme_style_svga);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.panel_theme_style_svga)");
        this.d = (YYSvgaImageView) r11;
        View r12 = findViewById(R.id.panel_theme_name_tv);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.panel_theme_name_tv)");
        this.f = (YYTextView) r12;
        View r13 = findViewById(R.id.panel_theme_count_tv);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.panel_theme_count_tv)");
        this.g = (YYTextView) r13;
        View r14 = findViewById(R.id.theme_tab_name_tv);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.theme_tab_name_tv)");
        this.h = (YYTextView) r14;
        View r15 = findViewById(R.id.theme_tab_gift_lv);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById(R.id.theme_tab_gift_lv)");
        this.i = (YYRecyclerView) r15;
        View r16 = findViewById(R.id.theme_tab_big_face_iv);
        Intrinsics.checkNotNullExpressionValue(r16, "findViewById(R.id.theme_tab_big_face_iv)");
        this.j = (YYSvgaImageView) r16;
        View r17 = findViewById(R.id.theme_tab_big_face_lv);
        Intrinsics.checkNotNullExpressionValue(r17, "findViewById(R.id.theme_tab_big_face_lv)");
        this.k = (YYRecyclerView) r17;
        View r1 = findViewById(R.id.theme_tab_item1_ly);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.theme_tab_item1_ly)");
        View r2 = findViewById(R.id.theme_tab_item2_ly);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.theme_tab_item2_ly)");
        View r4 = findViewById(R.id.theme_tab_item3_ly);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.theme_tab_item3_ly)");
        View r5 = findViewById(R.id.theme_tab_item4_ly);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.theme_tab_item4_ly)");
        View r6 = findViewById(R.id.theme_tab_item5_ly);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.theme_tab_item5_ly)");
        YYLinearLayout[] r18 = {r1, r2, r4, r5, r6};
        this.n = r18;
        View r7 = findViewById(R.id.theme_tab_item1_iv);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.theme_tab_item1_iv)");
        View r8 = findViewById(R.id.theme_tab_item2_iv);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.theme_tab_item2_iv)");
        View r9 = findViewById(R.id.theme_tab_item3_iv);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.theme_tab_item3_iv)");
        View r19 = findViewById(R.id.theme_tab_item4_iv);
        Intrinsics.checkNotNullExpressionValue(r19, "findViewById(R.id.theme_tab_item4_iv)");
        View r20 = findViewById(R.id.theme_tab_item5_iv);
        Intrinsics.checkNotNullExpressionValue(r20, "findViewById(R.id.theme_tab_item5_iv)");
        this.o = new RecycleImageView[]{r7, r8, r9, r19, r20};
        View r21 = findViewById(R.id.theme_tab_item1_pb);
        Intrinsics.checkNotNullExpressionValue(r21, "findViewById(R.id.theme_tab_item1_pb)");
        View r22 = findViewById(R.id.theme_tab_item2_pb);
        Intrinsics.checkNotNullExpressionValue(r22, "findViewById(R.id.theme_tab_item2_pb)");
        View r23 = findViewById(R.id.theme_tab_item3_pb);
        Intrinsics.checkNotNullExpressionValue(r23, "findViewById(R.id.theme_tab_item3_pb)");
        View r24 = findViewById(R.id.theme_tab_item4_pb);
        Intrinsics.checkNotNullExpressionValue(r24, "findViewById(R.id.theme_tab_item4_pb)");
        View r25 = findViewById(R.id.theme_tab_item5_pb);
        Intrinsics.checkNotNullExpressionValue(r25, "findViewById(R.id.theme_tab_item5_pb)");
        this.p = new YYProgressBar[]{r21, r22, r23, r24, r25};
        int r0 = r18.length;
    L3:
        if (r3 >= r0) goto L5;
        r18[r3].setOnClickListener(this);
        r3 = r3 + 1;
        goto L3
    L5:
        ViewGroup.LayoutParams r110 = this.d.getLayoutParams();
        if (r110 == null) goto L8;
        r110.width = this.y;
        r110.height = w0.d(230.0f);
        this.d.setLayoutParams(r110);
    L8:
        this.r = new ProgressTimer(new a(this));
        f r111 = new f(this.s);
        this.u = r111;
        r111.w(GiftItemInfo.class, com.yy.hiyo.channel.plugins.chat.theme.panel.adapter.b.g.b(this.i));
        this.i.setAdapter(r111);
        f r112 = new f(this.t);
        this.v = r112;
        r112.w(String.class, com.yy.hiyo.channel.plugins.chat.theme.panel.adapter.a.g.b(this.k));
        this.k.setAdapter(r112);
    }

    private final boolean B3() {
        return !this.s.isEmpty();
    }

    private final boolean C3(List<String> r5, List<String> r6) {
        if (r5.size() == r6.size()) goto L5;
        return false;
    L5:
        Iterator<T> r7 = r5.iterator();
        int r0 = 0;
    L7:
        if (r7.hasNext() == false) goto L15;
        Object r1 = r7.next();
        int r3 = r0 + 1;
        if (r0 >= 0) goto L12;
        r.v();
    L12:
        if (p1.k((String) r1, r6.get(r0)) == false) goto L13;
        r0 = r3;
        goto L7
    L13:
        return false;
    L15:
        return true;
    }

    private final boolean D3() {
        if (this.l.size() > 4) goto L5;
        return false;
    L5:
        return !TextUtils.isEmpty(this.l.get(4));
    }

    private final void H3(int r12) {
        if (this.x == false) goto L6;
        m.d("ThemeTab", "onChangeTab return", new Object[0]);
        return;
    L6:
        this.r.f();
        RecycleImageView[] r0 = this.o;
        int r2 = r0.length;
        int r3 = 0;
        int r4 = 0;
    L8:
        if (r3 >= r2) goto L33;
        RecycleImageView r7 = r0[r3];
        int r8 = r4 + 1;
        if (r4 > r12) goto L12;
        boolean r10 = true;
    L13:
        if (r4 == 1) goto L28;
        if (r4 == 2) goto L25;
        if (r4 != 3) goto L17;
        if (r10 == false) goto L24;
        int r5 = R.drawable.icon_chat_theme_tab4_selected;
    L31:
        r7.setImageResource(r5);
    L32:
        r3 = r3 + 1;
        r4 = r8;
        goto L8
    L24:
        r5 = R.drawable.icon_chat_theme_tab4_unselect;
        goto L31
    L17:
        if (r4 != 4) goto L32;
        if (r10 == false) goto L21;
        r5 = R.drawable.icon_chat_theme_tab5_selected;
        goto L31
    L21:
        r5 = R.drawable.icon_chat_theme_tab5_unselect;
        goto L31
    L25:
        if (r10 == false) goto L27;
        r5 = R.drawable.icon_chat_theme_tab3_selected;
        goto L31
    L27:
        r5 = R.drawable.icon_chat_theme_tab3_unselect;
        goto L31
    L28:
        if (r10 == false) goto L30;
        r5 = R.drawable.icon_chat_theme_tab2_selected;
        goto L31
    L30:
        r5 = R.drawable.icon_chat_theme_tab2_unselect;
        goto L31
    L12:
        r10 = false;
        goto L13
    L33:
        YYProgressBar[] r1 = this.p;
        int r6 = r1.length;
        int r9 = 0;
        int r11 = 0;
    L34:
        if (r9 >= r6) goto L40;
        YYProgressBar r13 = r1[r9];
        int r14 = r11 + 1;
        if (r11 >= r12) goto L38;
        r13.setProgress(r13.getMax());
    L39:
        r9 = r9 + 1;
        r11 = r14;
        goto L34
    L38:
        r13.setProgress(0);
        goto L39
    L40:
        this.m = r12;
        this.h.setText(this.q[r12]);
        if (this.l.size() <= r12) goto L43;
        L3(this.l.get(r12));
    L43:
        if (r12 == 2) goto L45;
    L47:
        k.E(this.i);
    L48:
        if (r12 == 3) goto L50;
    L52:
        k.E(this.j);
        k.E(this.k);
    L54:
        if (this.w == true) goto L56;
        return;
    L56:
        u.X(new b(this), 500);
        return;
    L50:
        if (z3() == false) goto L52;
        k.Y(this.j);
        k.Y(this.k);
        goto L54
    L45:
        if (B3() == false) goto L47;
        k.Y(this.i);
        goto L48
    }

    private final void K3() {
        long r0 = this.r.c();
        ProgressTimer r1 = this.r;
        if (r0 <= 0) goto L5;
        r1.g();
        return;
    L5:
        r1.h(40);
    }

    private final void L3(String r4) {
        if (p1.k(r4, this.z) == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r4) == false) goto L8;
        m.d("ThemeTab", "updateSvga url is empty!", new Object[0]);
    L12:
        this.z = r4;
        return;
    L8:
        if (o.n(r4) == false) goto L10;
        g.C(this.d, r4, w0.k(getMeasuredWidth()), 230);
        goto L12
    L10:
        i.m(this.d, r4, true);
        goto L12
    }

    private final int getRealNextTab() {
        int r0 = this.m + 1;
        if (r0 != 2) goto L8;
        if (B3() == true) goto L8;
        r0 = r0 + 1;
    L8:
        if (r0 != 3) goto L13;
        if (z3() == true) goto L13;
        r0 = r0 + 1;
    L13:
        if (r0 == 4) goto L15;
    L17:
        if (r0 <= 4) goto L20;
        return 0;
    L20:
        return r0;
    L15:
        if (D3() == true) goto L17;
        r0 = 0;
        goto L17
    }

    public static final /* synthetic */ int r3(d r0) {
        return r0.m;
    }

    public static final /* synthetic */ ProgressTimer s3(d r0) {
        return r0.r;
    }

    public static final /* synthetic */ YYProgressBar[] t3(d r0) {
        return r0.p;
    }

    public static final /* synthetic */ int u3(d r0) {
        return r0.getRealNextTab();
    }

    public static final /* synthetic */ void v3(d r0, int r1) {
        r0.H3(r1);
    }

    private final boolean z3() {
        return !this.t.isEmpty();
    }

    public final void J3() {
        if (this.w == true) goto L5;
        return;
    L5:
        this.w = false;
        this.r.f();
    }

    public final void destroy() {
        this.x = true;
        this.r.i();
        this.d.I();
        this.d.setImageDrawable(null);
        this.z = null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        int r3 = r2.getId();
        if (r3 != R.id.theme_tab_item1_ly) goto L9;
        int r4 = 0;
    L7:
        H3(r4);
        return;
    L9:
        if (r3 != R.id.theme_tab_item2_ly) goto L12;
        r4 = 1;
        goto L7
    L12:
        if (r3 != R.id.theme_tab_item3_ly) goto L15;
        r4 = 2;
        goto L7
    L15:
        if (r3 != R.id.theme_tab_item4_ly) goto L18;
        r4 = 3;
        goto L7
    L18:
        if (r3 != R.id.theme_tab_item5_ly) goto L21;
        r4 = 4;
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        super.onWindowInvisible();
        this.r.f();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        K3();
    }

    public final void w3(@NotNull List<String> r5, @NotNull String r6, @NotNull List<? extends GiftItemInfo> r7, @NotNull List<String> r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r5, "urls");
        Intrinsics.checkNotNullParameter(r6, "name");
        Intrinsics.checkNotNullParameter(r7, "giftList");
        Intrinsics.checkNotNullParameter(r8, "bigFaceList");
        if (this.x == false) goto L6;
        m.d("ThemeTab", "bindConfig return", new Object[0]);
        return;
    L6:
        CharSequence r0 = this.f.getText();
        if (C3(this.l, r5) == false) goto L12;
        if (r0 == null) goto L12;
        if (p1.k(r0.toString(), r6) == false) goto L12;
        return;
    L12:
        this.f.setText(r6);
        this.l.clear();
        this.l.addAll(r5);
        this.s.clear();
        if ((!r7.isEmpty()) == false) goto L15;
        this.s.addAll(r7);
    L15:
        this.u.notifyDataSetChanged();
        this.t.clear();
        if ((!r8.isEmpty()) == false) goto L27;
        String r10 = r8.get(0);
        Iterator<T> r11 = r8.iterator();
        int r1 = 0;
    L19:
        if (r11.hasNext() == false) goto L28;
        Object r2 = r11.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L23;
        r.v();
    L23:
        String r4 = (String) r2;
        if (r1 <= 0) goto L26;
        this.t.add(r4);
    L26:
        r1 = r3;
    L28:
        this.v.notifyDataSetChanged();
        if (TextUtils.isEmpty(r10) == true) goto L34;
        Intrinsics.e(r10);
        if (o.n(r10) == false) goto L33;
        g.C(this.j, r10, 85, 85);
    L36:
        if (B3() == false) goto L38;
        k.Y(this.n[2]);
    L40:
        if (z3() == false) goto L42;
        k.Y(this.n[3]);
    L44:
        if (D3() == false) goto L46;
        k.Y(this.n[4]);
    L47:
        H3(0);
        View r12 = findViewById(R.id.panel_theme_count_ly);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById<View>(R.id.panel_theme_count_ly)");
        if (r9 == false) goto L50;
        k.E(r12);
        return;
    L50:
        k.Y(r12);
        return;
    L46:
        k.E(this.n[4]);
        goto L47
    L42:
        k.E(this.n[3]);
        goto L44
    L38:
        k.E(this.n[2]);
        goto L40
    L33:
        i.m(this.j, r10, true);
        goto L36
    L34:
        this.j.setImageDrawable(null);
        goto L36
    L27:
        r10 = null;
        goto L28
    }

    public final void y3(int r2) {
        this.g.setText(String.valueOf(r2));
    }

    public final void z() {
        if (this.w == false) goto L5;
        return;
    L5:
        this.w = true;
        K3();
    }
}
