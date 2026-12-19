package com.yy.hiyo.coins.gamecoins.dialog;

import android.app.Dialog;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.Window;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import net.ihago.rec.srv.home.GoldCoinGradeType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final CoinGradeInfo a;
    private final int b;
    private final int c;
    private final long d;

    @Nullable
    private a f;

    @Nullable
    private YYImageView g;

    @Nullable
    private YYImageView h;

    @Nullable
    private YYTextView i;

    @Nullable
    private YYTextView j;

    @Nullable
    private YYTextView k;

    public interface a {
        void A();

        void a();

        void b();
    }

    public g(@NotNull CoinGradeInfo r2, int r3, int r4, long r5, @Nullable a r7) {
        Intrinsics.checkNotNullParameter(r2, "coinGradeInfo");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = r7;
    }

    public static /* synthetic */ void a(g r0, Dialog r1, View r2) {
        j(r0, r1, r2);
    }

    public static /* synthetic */ void b(g r0, Dialog r1, View r2) {
        k(r0, r1, r2);
    }

    public static /* synthetic */ void c(g r0, Dialog r1, View r2) {
        n(r0, r1, r2);
    }

    public static /* synthetic */ void d(Dialog r0, View r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void e(g r0, Dialog r1, View r2) {
        l(r0, r1, r2);
    }

    public static /* synthetic */ void f(g r0, Dialog r1, View r2) {
        m(r0, r1, r2);
    }

    private final void g() {
        YYTextView r1 = this.i;
        CharSequence r2 = null;
        if (r1 == null) goto L5;
        CharSequence r3 = r1.getText();
    L7:
        if (r3 != null) goto L9;
        r3 = "";
    L9:
        SpannableString r0 = new SpannableString(r3);
        ForegroundColorSpan r4 = new ForegroundColorSpan(x0.b(R.color.color_ffc102));
        String r5 = String.valueOf(this.b);
        YYTextView r6 = this.i;
        if (r6 == null) goto L12;
        r2 = r6.getText();
    L12:
        if (r2 != null) goto L14;
        CharSequence r7 = "";
    L15:
        int r8 = kotlin.text.h.h0(r7, r5, 0, false, 6, null);
        r0.setSpan(r4, r8, r5.length() + r8, 33);
        YYTextView r9 = this.i;
        if (r9 == null) goto L20;
        r9.setText(r0);
        return;
    L20:
        return;
    L14:
        r7 = r2;
        goto L15
    L5:
        r3 = null;
        goto L7
    }

    private static final void h(Dialog r0, View r1) {
        r0.dismiss();
    }

    private final void i(final Dialog r18) {
        int r2 = this.a.getGradType();
        GoldCoinGradeType r3 = GoldCoinGradeType.GOLD_COIN_GRADE_LOWER;
        if (r2 == r3.getValue()) goto L5;
        CoinGradeInfo r4 = ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).EF(r3.getValue());
        long r5 = this.d;
        if (r4 == null) goto L46;
        int r15 = r4.getThreshold();
    L48:
        if (r5 < r15) goto L50;
    L69:
        long r6 = this.d;
        if (r4 == null) goto L72;
        int r7 = r4.getThreshold();
    L74:
        if (r6 < r7) goto L76;
    L95:
        YYImageView r8 = this.g;
        if (r8 == null) goto L98;
        r8.setImageResource(R.drawable.img_top_coin_not_enough);
    L98:
        YYTextView r9 = this.i;
        if (r9 == null) goto L102;
        r9.setText(x0.k(R.string.title_coin_not_enough));
    L102:
        YYTextView r10 = this.j;
        if (r10 == null) goto L106;
        d0 r11 = d0.a;
        String r12 = x0.k(R.string.tips_coin_not_enough_higher_grade_but_lower);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.tips_…h_higher_grade_but_lower)");
        String r13 = String.format(r12, Arrays.copyOf(new Object[]{Integer.valueOf(this.a.getThreshold())}, 1));
        Intrinsics.checkNotNullExpressionValue(r13, "format(format, *args)");
        r10.setText(r13);
    L106:
        YYTextView r14 = this.k;
        if (r14 == null) goto L110;
        r14.setText(x0.k(R.string.btn_coin_not_enough_go_look));
    L110:
        YYTextView r16 = this.k;
        if (r16 == null) goto L118;
        View.OnClickListener r17 = new f(this, r18);
    L42:
        r16.setOnClickListener(r17);
        return;
    L118:
        return;
    L76:
        if (this.b > 0) goto L95;
        YYImageView r19 = this.g;
        if (r19 == null) goto L80;
        r19.setImageResource(R.drawable.img_top_coin_not_enough);
    L80:
        YYTextView r20 = this.i;
        if (r20 == null) goto L84;
        r20.setText(x0.k(R.string.title_coin_not_enough));
    L84:
        YYTextView r21 = this.j;
        if (r21 == null) goto L88;
        r21.setText(x0.k(R.string.tips_coin_not_enough_higher_grade));
    L88:
        YYTextView r22 = this.k;
        if (r22 == null) goto L92;
        r22.setText(x0.k(R.string.btn_coin_not_enough_go_task));
    L92:
        r16 = this.k;
        if (r16 == null) goto L117;
        r17 = new e(this, r18);
        goto L42
    L117:
        return;
    L72:
        r7 = 0;
        goto L74
    L50:
        if (this.b <= 0) goto L69;
        YYImageView r23 = this.g;
        if (r23 == null) goto L54;
        r23.setImageResource(R.drawable.img_top_coin_not_enough_award);
    L54:
        YYTextView r24 = this.i;
        if (r24 == null) goto L58;
        d0 r25 = d0.a;
        String r26 = x0.k(R.string.title_coin_not_enough_award);
        Intrinsics.checkNotNullExpressionValue(r26, "getString(R.string.title_coin_not_enough_award)");
        String r27 = String.format(r26, Arrays.copyOf(new Object[]{Integer.valueOf(this.b)}, 1));
        Intrinsics.checkNotNullExpressionValue(r27, "format(format, *args)");
        r24.setText(r27);
    L58:
        g();
        YYTextView r28 = this.j;
        if (r28 == null) goto L62;
        d0 r29 = d0.a;
        String r30 = x0.k(R.string.tips_coin_not_enough_award_higher_grade);
        Intrinsics.checkNotNullExpressionValue(r30, "getString(R.string.tips_…nough_award_higher_grade)");
        String r31 = String.format(r30, Arrays.copyOf(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.c)}, 2));
        Intrinsics.checkNotNullExpressionValue(r31, "format(format, *args)");
        r28.setText(r31);
    L62:
        YYTextView r32 = this.k;
        if (r32 == null) goto L66;
        r32.setText(x0.k(R.string.btn_coin_not_enough_go_look));
    L66:
        r16 = this.k;
        if (r16 == null) goto L116;
        r17 = new d(this, r18);
        goto L42
    L116:
        return;
    L46:
        r15 = 0;
        goto L48
    L5:
        if (this.b <= 0) goto L24;
        YYImageView r33 = this.g;
        if (r33 == null) goto L9;
        r33.setImageResource(R.drawable.img_top_coin_not_enough_award);
    L9:
        YYTextView r34 = this.i;
        if (r34 == null) goto L13;
        d0 r35 = d0.a;
        String r36 = x0.k(R.string.title_coin_not_enough_award);
        Intrinsics.checkNotNullExpressionValue(r36, "getString(R.string.title_coin_not_enough_award)");
        String r37 = String.format(r36, Arrays.copyOf(new Object[]{Integer.valueOf(this.b)}, 1));
        Intrinsics.checkNotNullExpressionValue(r37, "format(format, *args)");
        r34.setText(r37);
    L13:
        g();
        YYTextView r38 = this.j;
        if (r38 == null) goto L17;
        d0 r39 = d0.a;
        String r40 = x0.k(R.string.tips_coin_not_enough_award_lower_grade);
        Intrinsics.checkNotNullExpressionValue(r40, "getString(R.string.tips_…enough_award_lower_grade)");
        String r41 = String.format(r40, Arrays.copyOf(new Object[]{Integer.valueOf(this.a.getThreshold()), Integer.valueOf(this.a.getTicket()), Integer.valueOf(this.b), Integer.valueOf(this.c)}, 4));
        Intrinsics.checkNotNullExpressionValue(r41, "format(format, *args)");
        r38.setText(r41);
    L17:
        YYTextView r42 = this.k;
        if (r42 == null) goto L21;
        r42.setText(x0.k(R.string.btn_diglog_coin_not_enough_start_game));
    L21:
        r16 = this.k;
        if (r16 == null) goto L113;
        r17 = new b(this, r18);
        goto L42
    L113:
        return;
    L24:
        YYImageView r43 = this.g;
        if (r43 == null) goto L27;
        r43.setImageResource(R.drawable.img_top_coin_not_enough);
    L27:
        YYTextView r44 = this.i;
        if (r44 == null) goto L31;
        r44.setText(x0.k(R.string.title_coin_not_enough));
    L31:
        YYTextView r45 = this.j;
        if (r45 == null) goto L35;
        d0 r46 = d0.a;
        String r47 = x0.k(R.string.tips_coin_not_enough_lower_grade);
        Intrinsics.checkNotNullExpressionValue(r47, "getString(R.string.tips_…n_not_enough_lower_grade)");
        String r48 = String.format(r47, Arrays.copyOf(new Object[]{Integer.valueOf(this.a.getThreshold()), Integer.valueOf(this.a.getTicket())}, 2));
        Intrinsics.checkNotNullExpressionValue(r48, "format(format, *args)");
        r45.setText(r48);
    L35:
        YYTextView r49 = this.k;
        if (r49 == null) goto L39;
        r49.setText(x0.k(R.string.btn_coin_not_enough_go_task));
    L39:
        r16 = this.k;
        if (r16 == null) goto L114;
        r17 = new c(this, r18);
        goto L42
    }

    private static final void j(g r0, Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r3 = r0.f;
        if (r3 == null) goto L5;
        r3.A();
    L5:
        if (r1 == null) goto L8;
        r1.dismiss();
        return;
    }

    private static final void k(g r0, Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r3 = r0.f;
        if (r3 == null) goto L5;
        r3.b();
    L5:
        if (r1 == null) goto L8;
        r1.dismiss();
        return;
    }

    private static final void l(g r0, Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r3 = r0.f;
        if (r3 == null) goto L5;
        r3.a();
    L5:
        if (r1 == null) goto L8;
        r1.dismiss();
        return;
    }

    private static final void m(g r0, Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r3 = r0.f;
        if (r3 == null) goto L5;
        r3.b();
    L5:
        if (r1 == null) goto L8;
        r1.dismiss();
        return;
    }

    private static final void n(g r0, Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r3 = r0.f;
        if (r3 == null) goto L5;
        r3.a();
    L5:
        if (r1 == null) goto L8;
        r1.dismiss();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.V0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r3) {
        Intrinsics.e(r3);
        Window r0 = r3.getWindow();
        r3.setCanceledOnTouchOutside(true);
        r3.setCancelable(true);
        if (r0 == null) goto L9;
        r0.setContentView(R.layout.dialog_coin_not_enough);
        this.g = (YYImageView) r0.findViewById(R.id.iv_top);
        this.h = (YYImageView) r0.findViewById(R.id.iv_close);
        this.i = (YYTextView) r0.findViewById(R.id.tv_title);
        this.j = (YYTextView) r0.findViewById(R.id.tv_content);
        this.k = (YYTextView) r0.findViewById(R.id.tv_btn);
        YYImageView r1 = this.h;
        if (r1 == null) goto L7;
        r1.setOnClickListener(new com.yy.hiyo.coins.gamecoins.dialog.a(r3));
    L7:
        i(r3);
        return;
    }
}
