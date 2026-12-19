package com.yy.hiyo.bbs.bussiness.post.postitem.view.section;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.AdError;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.util.g0;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.TextSectionInfo;
import com.yy.hiyo.bbs.databinding.h3;
import com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout;
import com.yy.hiyo.bbs.widget.PostTextView;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TextSectionView extends BaseSectionView {

    @NotNull
    public static final a v = null;

    @Nullable
    private TextSectionInfo b;
    private int c;

    @Nullable
    private DoubleClickToLikeRelativeLayout d;

    @Nullable
    private b f;

    @Nullable
    private BasePostInfo g;
    private int h;
    private int i;
    private int j;

    @NotNull
    private String k;
    private boolean l;
    public h3 m;
    private int n;
    private int o;
    private int p;
    private int q;
    private boolean r;
    private boolean s;
    private boolean t;

    @Nullable
    private TextSectionInfo u;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a();

        void b();
    }

    public static final class c implements View.OnTouchListener {
        private long a;
        final /* synthetic */ Function1<View, Unit> b;
        final /* synthetic */ TextView c;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super View, Unit> r1, TextView r2) {
            this.b = r1;
            this.c = r2;
        }

        private final void a(View r2) {
            this.b.invoke(r2);
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(@Nullable View r6, @Nullable MotionEvent r7) {
            if (r7 != null) goto L6;
            return false;
        L6:
            if ((r6 instanceof TextView) == true) goto L8;
            return false;
        L8:
            int r8 = r7.getAction();
            long r1 = 0;
            if (r8 == 0) goto L27;
            if (r8 == 1) goto L19;
            if (r8 != 2) goto L15;
        L17:
            this.a = r1;
        L30:
            return false;
        L15:
            if (r8 == 3) goto L17;
        L19:
            if ((SystemClock.elapsedRealtime() - this.a) >= ViewConfiguration.getLongPressTimeout()) goto L30;
            CharSequence r9 = ((TextView) r6).getText();
            if (this.c.hasSelection() == true) goto L23;
        L25:
            a(r6);
            goto L30
        L23:
            if ((r9 instanceof Spannable) == false) goto L25;
            Selection.removeSelection((Spannable) r9);
            goto L30
        L27:
            if (((TextView) r6).hasSelection() == true) goto L17;
            r1 = SystemClock.elapsedRealtime();
            goto L17
        }
    }

    public static final class d extends ClickableSpan {
        final /* synthetic */ TextSectionView a;
        final /* synthetic */ int b;

        d(TextSectionView r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            if (TextSectionView.B(this.a) == null) goto L14;
            TextSectionInfo r4 = TextSectionView.B(this.a);
            Intrinsics.e(r4);
            if (r4.getMMentionedUidList() == null) goto L15;
            TextSectionInfo r5 = TextSectionView.B(this.a);
            Intrinsics.e(r5);
            if (r5.getMMentionedUidList() == null) goto L16;
            TextSectionInfo r6 = TextSectionView.B(this.a);
            Intrinsics.e(r6);
            ArrayList<Long> r7 = r6.getMMentionedUidList();
            Intrinsics.e(r7);
            if (r7.size() <= this.b) goto L17;
            com.yy.hiyo.bbs.bussiness.post.postitem.view.a r8 = TextSectionView.D(this.a);
            if (r8 == null) goto L18;
            TextSectionInfo r0 = TextSectionView.B(this.a);
            Intrinsics.e(r0);
            ArrayList<Long> r1 = r0.getMMentionedUidList();
            Intrinsics.e(r1);
            Long r2 = r1.get(this.b);
            Intrinsics.checkNotNullExpressionValue(r2, "mSectionData!!.mMentionedUidList!![index]");
            r8.Re(r2.longValue());
            return;
        L18:
            return;
        L17:
            return;
        L16:
            return;
        L15:
            return;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NotNull TextPaint r2) {
            Intrinsics.checkNotNullParameter(r2, "ds");
            super.updateDrawState(r2);
            r2.setUnderlineText(false);
        }
    }

    public static final class e extends ClickableSpan {
        final /* synthetic */ TextSectionInfo a;
        final /* synthetic */ int b;
        final /* synthetic */ TextSectionView c;

        e(TextSectionInfo r1, int r2, TextSectionView r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            if (this.a.getMMentionedUidList() == null) goto L10;
            ArrayList<Long> r4 = this.a.getMMentionedUidList();
            Intrinsics.e(r4);
            if (r4.size() <= this.b) goto L11;
            com.yy.hiyo.bbs.bussiness.post.postitem.view.a r5 = TextSectionView.D(this.c);
            if (r5 == null) goto L12;
            ArrayList<Long> r0 = this.a.getMMentionedUidList();
            Intrinsics.e(r0);
            Long r1 = r0.get(this.b);
            Intrinsics.checkNotNullExpressionValue(r1, "data.mMentionedUidList!![index]");
            r5.Re(r1.longValue());
            return;
        L12:
            return;
        L11:
            return;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NotNull TextPaint r2) {
            Intrinsics.checkNotNullParameter(r2, "ds");
            super.updateDrawState(r2);
            r2.setUnderlineText(false);
        }
    }

    static {
        v = new a(null);
    }

    public TextSectionView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.c = d1.l("key_bbs_txt_post_limit", 80);
        this.j = com.yy.base.utils.i.e("#999999");
        this.k = "";
        this.n = 2;
        this.o = this.c;
        this.p = Integer.MAX_VALUE;
        this.q = AdError.SERVER_ERROR_CODE;
        this.s = true;
        initView();
    }

    public TextSectionView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        this.c = d1.l("key_bbs_txt_post_limit", 80);
        this.j = com.yy.base.utils.i.e("#999999");
        this.k = "";
        this.n = 2;
        this.o = this.c;
        this.p = Integer.MAX_VALUE;
        this.q = AdError.SERVER_ERROR_CODE;
        this.s = true;
        initView();
    }

    public TextSectionView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        this.c = d1.l("key_bbs_txt_post_limit", 80);
        this.j = com.yy.base.utils.i.e("#999999");
        this.k = "";
        this.n = 2;
        this.o = this.c;
        this.p = Integer.MAX_VALUE;
        this.q = AdError.SERVER_ERROR_CODE;
        this.s = true;
        initView();
    }

    public static final /* synthetic */ int A(TextSectionView r0) {
        return r0.h;
    }

    public static final /* synthetic */ TextSectionInfo B(TextSectionView r0) {
        return r0.b;
    }

    public static final /* synthetic */ int C(TextSectionView r0) {
        return r0.i;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postitem.view.a D(TextSectionView r0) {
        return r0.getMViewEventListener();
    }

    public static final /* synthetic */ void E(TextSectionView r0, String r1, boolean r2, int r3, int r4) {
        r0.T(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void F(TextSectionView r0, String r1, boolean r2, int r3, int r4) {
        r0.U(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void H(TextSectionView r0, int r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void J(TextSectionView r0, int r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void K(TextSectionView r0, TextView r1, Function1 r2) {
        r0.b0(r1, r2);
    }

    private final void L(String r4, boolean r5, int r6, int r7) {
        TextSectionInfo r0 = this.b;
        if (r0 != null) goto L6;
        return;
    L6:
        if (getAttachPage() == 1) goto L12;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r8 = getMViewEventListener();
        if (r8 == null) goto L19;
        r8.F2();
        return;
    L19:
        return;
    L12:
        if (com.yy.base.utils.r.e(r0.getMUrl()) == false) goto L14;
    L16:
        g0(r4, r5, r6, r7);
    L17:
        this.s = false;
        return;
    L14:
        if (com.yy.base.utils.r.e(r0.getMFullText()) == false) goto L16;
        V();
        goto L17
    }

    private final int N(int r4, List<Integer> r5) {
        if (r5.isEmpty() == false) goto L5;
        return r4;
    L5:
        Iterator<Integer> r6 = r5.iterator();
        int r1 = 0;
    L7:
        if (r6.hasNext() == false) goto L12;
        if (r6.next().intValue() >= r4) goto L12;
        r1 = r1 + 1;
    L12:
        return Math.max(r4 - r1, 0);
    }

    private final int O(String r6, int r7) {
        int r0 = w0.i() - w0.d(30.0f);
        if (getBinding().b != null) goto L5;
        int r8 = r7;
    L6:
        if (r8 <= 0) goto L8;
        return r8;
    L8:
        return r7;
    L5:
        r8 = g0.a(r6, getBinding().b, r0, this.n, "...  " + x0.k(R.string.btn_post_content_more));
        goto L6
    }

    private final int P(String r6, int r7) {
        int r0 = w0.i() - w0.d(30.0f);
        if (getBinding().b != null) goto L5;
        int r8 = r7;
    L6:
        if (r8 <= 0) goto L8;
        return r8;
    L8:
        return r7;
    L5:
        r8 = g0.a(r6, getBinding().b, r0, this.p, "  " + x0.k(R.string.btn_post_content_collapse));
        goto L6
    }

    private final void T(String r3, boolean r4, int r5, int r6) {
        DoubleClickToLikeRelativeLayout r0 = this.d;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        if (r0.getMIsPlayAnim() == false) goto L6;
        return;
    L6:
        f0(r3, r4, r5, r6);
        this.s = true;
    }

    private final void U(String r2, boolean r3, int r4, int r5) {
        DoubleClickToLikeRelativeLayout r0 = this.d;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        if (r0.getMIsPlayAnim() == false) goto L6;
        return;
    L6:
        L(r2, r3, r4, r5);
    }

    private final void V() {
        BasePostInfo r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        TextSectionInfo r1 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.h(r0);
        if (Intrinsics.c(this.u, r1) == true) goto L24;
        if (r1 == null) goto L27;
        String r2 = r1.getMFullText();
        if (r2 != null) goto L12;
    L15:
        boolean r3 = true;
    L16:
        if (r3 == true) goto L18;
        return;
    L18:
        if (com.yy.base.utils.r.e(r1.getMUrl()) == true) goto L26;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r4 = getMViewEventListener();
        if (r4 == null) goto L22;
        r4.mb(r0);
    L22:
        this.u = r1;
        return;
    L26:
        return;
    L12:
        if (r2.length() == 0) goto L15;
        r3 = false;
        goto L16
    L27:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.String] */
    private static final void X(TextSectionView r1, com.yy.hiyo.bbs.base.bean.sectioninfo.b r2, Ref$ObjectRef r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$data");
        Intrinsics.checkNotNullParameter(r3, "$postContent");
        TextSectionInfo r4 = (TextSectionInfo) r2;
        r1.b = r4;
        ?? r5 = EmojiManager.INSTANCE.getExpressionString(r4.getContentText()).toString();
        r3.element = r5;
        String r6 = r5;
        if (r5 != 0) goto L5;
        r6 = "";
    L5:
        r1.k = r6;
        r1.o = r1.O(r6, r1.c);
        r1.q = r1.P(r1.k, Integer.MAX_VALUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void Y(Ref$ObjectRef r6, TextSectionView r7, com.yy.hiyo.bbs.base.bean.sectioninfo.b r8) {
        Intrinsics.checkNotNullParameter(r6, "$postContent");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$data");
        String r9 = (String) r6.element;
        if (r9 == null) goto L29;
        int r0 = r7.o;
        int r1 = r7.q;
        boolean r3 = false;
        if (r7.getAttachPage() != 1) goto L10;
        if (r7.r == true) goto L10;
        r7.l = false;
        r7.V();
        r7.d0((TextSectionInfo) r8, false, r9);
        return;
    L10:
        if (r0 < r9.length()) goto L15;
        TextSectionInfo r2 = (TextSectionInfo) r8;
        if (com.yy.base.utils.r.e(r2.getMUrl()) == false) goto L15;
        r7.l = true;
        r7.d0(r2, true, r9);
        return;
    L15:
        r7.l = true;
        if (r7.s == true) goto L27;
        TextSectionInfo r10 = (TextSectionInfo) r8;
        String r4 = r10.getMFullText();
        if (r4 != null) goto L20;
    L21:
        r3 = true;
    L22:
        if (r3 == true) goto L24;
    L26:
        r7.g0(r9, true, r0, r1);
        return;
    L24:
        if (com.yy.base.utils.r.e(r10.getMUrl()) == true) goto L26;
    L20:
        if (r4.length() != 0) goto L22;
    L27:
        r7.f0(r9, true, r0, r1);
        return;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void b0(TextView r2, Function1<? super View, Unit> r3) {
        r2.setOnTouchListener(new c(r3, r2));
    }

    private final void d0(TextSectionInfo r1, boolean r2, String r3) {
        e0(h0(r1, r3), r2);
    }

    private final void e0(final SpannableStringBuilder r2, final boolean r3) {
        com.yy.weight.extensions.k.w(this, new TextSectionView$showAllText$1(this, r2, r3));
    }

    private final void f0(final String r9, final boolean r10, final int r11, final int r12) {
        if (r11 <= r9.length()) goto L5;
        String r0 = r9;
    L6:
        IChainSpan r1 = ChainSpan.b.c(ChainSpan.h, null, 1, null).e().append(h0(this.b, r0)).append("...").g().d().d().e();
        String r2 = x0.k(R.string.btn_post_content_more);
        TextAppearanceSpan r4 = com.yy.weight.span.f.d().e(13).c(com.yy.base.utils.i.e("#999999")).b();
        Intrinsics.checkNotNullExpressionValue(r4, "of().size(13).color(Colo…Color(\"#999999\")).build()");
        r1.w(r2, new Object[]{r4}).s(new TextSectionView$showCollapsePost$1(this, r9, r10, r11, r12)).g().a(new TextSectionView$showCollapsePost$2(this, r10, r9, r11, r12)).build();
        b r13 = this.f;
        if (r13 == null) goto L10;
        r13.a();
        return;
    L10:
        return;
    L5:
        r0 = r9.substring(0, r11);
        Intrinsics.checkNotNullExpressionValue(r0, "this as java.lang.String…ing(startIndex, endIndex)");
        goto L6
    }

    private final void g0(final String r9, final boolean r10, final int r11, final int r12) {
        if (r12 <= r9.length()) goto L5;
        String r0 = r9;
    L6:
        IChainSpan r1 = ChainSpan.b.c(ChainSpan.h, null, 1, null).e().append(h0(this.b, r0)).g().d().d().e();
        String r2 = x0.k(R.string.btn_post_content_collapse);
        TextAppearanceSpan r4 = com.yy.weight.span.f.d().e(13).c(com.yy.base.utils.i.e("#999999")).b();
        Intrinsics.checkNotNullExpressionValue(r4, "of().size(13).color(Colo…Color(\"#999999\")).build()");
        r1.w(r2, new Object[]{r4}).s(new TextSectionView$showSpreadPost$1(this, r9, r10, r11, r12)).g().a(new TextSectionView$showSpreadPost$2(this, r10, r9, r11, r12)).build();
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r13 = getMViewEventListener();
        if (r13 == null) goto L9;
        r13.O2();
    L9:
        b r14 = this.f;
        if (r14 == null) goto L13;
        r14.b();
        return;
    L13:
        return;
    L5:
        r0 = r9.substring(0, r12);
        Intrinsics.checkNotNullExpressionValue(r0, "this as java.lang.String…ing(startIndex, endIndex)");
        goto L6
    }

    private final SpannableStringBuilder h0(TextSectionInfo r10, String r11) {
        int r2 = 0;
        if (r11.length() <= 2000) goto L5;
        Intrinsics.checkNotNullExpressionValue(r11.substring(0, AdError.SERVER_ERROR_CODE), "this as java.lang.String…ing(startIndex, endIndex)");
    L5:
        ArrayList r0 = new ArrayList();
        StringBuilder r1 = new StringBuilder();
        int r4 = r11.length();
        int r3 = 0;
        char r5 = ' ';
    L6:
        if (r2 >= r4) goto L13;
        char r6 = r11.charAt(r2);
        r3 = r3 + 1;
        if (r6 != '\n') goto L11;
        if (r5 != '\n') goto L11;
        r0.add(Integer.valueOf(r3 - 1));
    L12:
        r2 = r2 + 1;
        r5 = r6;
    L11:
        r1.append(r6);
        goto L12
    L13:
        String r12 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r12, "contentBuilder.toString()");
        SpannableStringBuilder r7 = new SpannableStringBuilder();
        r7.append(r12);
        if (r10 != null) goto L16;
    L34:
        return r7;
    L16:
        if (r10.getMMentionedList() == null) goto L34;
        if (r10.getMMentionedUidList() == null) goto L34;
        if (r10.getMMentionedIndexList() == null) goto L34;
        ArrayList<Integer> r8 = r10.getMMentionedIndexList();
        Intrinsics.e(r8);
        Iterator<T> r9 = r8.iterator();
    L23:
        if (r9.hasNext() == false) goto L34;
        int r13 = ((Number) r9.next()).intValue();
        if (r13 == (-1)) goto L23;
        ArrayList<Integer> r14 = r10.getMMentionedIndexList();
        Intrinsics.e(r14);
        int r15 = r14.indexOf(Integer.valueOf(r13));
        e r16 = new e(r10, r15, this);
        ArrayList<String> r17 = r10.getMMentionedList();
        Intrinsics.e(r17);
        String r18 = r17.get(r15);
        Intrinsics.checkNotNullExpressionValue(r18, "data.mMentionedList!![index]");
        String r19 = r18;
        int r20 = N(r13, r0);
        if (r20 < 0) goto L23;
        if (r20 >= r12.length()) goto L23;
        if ((('@' + r19).length() + r20) > r12.length()) goto L23;
        r7.setSpan(r16, r20, ('@' + r19).length() + r20, 33);
        r7.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e("#0091ff")), r20, ('@' + r19).length() + r20, 33);
        goto L23
    }

    private final void initView() {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        LayoutInflater r2 = LayoutInflater.from(r1);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        h3 r0 = h3.b(r2, this);     // Catch: Exception -> L5
    L7:
        setBinding(r0);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setOrientation(1);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r3 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");
        r0 = h3.b(r3, this);
        goto L7
    }

    public static /* synthetic */ void s(Ref$ObjectRef r0, TextSectionView r1, com.yy.hiyo.bbs.base.bean.sectioninfo.b r2) {
        Y(r0, r1, r2);
    }

    public static /* synthetic */ void u(TextSectionView r0, com.yy.hiyo.bbs.base.bean.sectioninfo.b r1, Ref$ObjectRef r2) {
        X(r0, r1, r2);
    }

    public static final /* synthetic */ boolean z(TextSectionView r0) {
        return r0.t;
    }

    public final void M() {
        T(this.k, this.l, this.o, this.q);
    }

    public final void c0() {
        this.j = getResources().getColor(R.color.color_white_50);
        PostTextView r0 = getBinding().b;
        if (r0 == null) goto L6;
        r0.setTextColor(-1);
        return;
    }

    @NotNull
    public final h3 getBinding() {
        h3 r0 = this.m;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("binding");
        return null;
    }

    @Nullable
    public final DoubleClickToLikeRelativeLayout getMDoubleClickToGiveLikeView() {
        return this.d;
    }

    @Nullable
    public final BasePostInfo getMPostInfo() {
        return this.g;
    }

    @Nullable
    public final b getOnTextStateChangeListener() {
        return this.f;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setBinding(@NotNull h3 r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.m = r2;
    }

    public final void setData(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "postInfo");
        this.g = r2;
        TextSectionInfo r3 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.h(r2);
        if (r3 != null) goto L5;
        com.yy.weight.extensions.k.E(this);
        return;
    L5:
        com.yy.weight.extensions.k.Y(this);
        setData(r3);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.base.view.b
    public void setData(@NotNull final com.yy.hiyo.bbs.base.bean.sectioninfo.b r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        if ((r4 instanceof TextSectionInfo) == false) goto L6;
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        com.yy.base.taskexecutor.u.t(new s(this, r4, r0), new t(r0, this, r4));
        return;
    L6:
        if ((r4 instanceof com.yy.hiyo.bbs.base.bean.sectioninfo.n) == false) goto L10;
        setData(((com.yy.hiyo.bbs.base.bean.sectioninfo.n) r4).a());
        return;
    }

    public final void setEnableCollapse(boolean r1) {
        this.r = r1;
    }

    public final void setEnableSpreadAndCollapseWhenClickText(boolean r1) {
        this.t = r1;
    }

    public final void setMDoubleClickToGiveLikeView(@Nullable DoubleClickToLikeRelativeLayout r1) {
        this.d = r1;
    }

    public final void setMPostInfo(@Nullable BasePostInfo r1) {
        this.g = r1;
    }

    public final void setOnTextStateChangeListener(@Nullable b r1) {
        this.f = r1;
    }

    public final void setSpreadTextMaxLine(int r1) {
        this.p = r1;
    }

    public final void setText(@Nullable String r9) {
        if (com.yy.base.utils.r.e(r9) == true) goto L36;
        SpannableStringBuilder r0 = new SpannableStringBuilder();
        r0.append(r9);
        TextSectionInfo r1 = this.b;
        if (r1 == null) goto L22;
        Intrinsics.e(r1);
        if (r1.getMMentionedIndexList() == null) goto L22;
        TextSectionInfo r2 = this.b;
        Intrinsics.e(r2);
        if (r2.getMMentionedUidList() == null) goto L22;
        TextSectionInfo r3 = this.b;
        Intrinsics.e(r3);
        if (r3.getMMentionedList() == null) goto L22;
        TextSectionInfo r4 = this.b;
        Intrinsics.e(r4);
        ArrayList<Integer> r5 = r4.getMMentionedIndexList();
        Intrinsics.e(r5);
        Iterator<T> r6 = r5.iterator();
    L14:
        if (r6.hasNext() == false) goto L22;
        int r7 = ((Number) r6.next()).intValue();
        TextSectionInfo r8 = this.b;
        Intrinsics.e(r8);
        ArrayList<Integer> r10 = r8.getMMentionedIndexList();
        Intrinsics.e(r10);
        int r11 = r10.indexOf(Integer.valueOf(r7));
        d r12 = new d(this, r11);
        TextSectionInfo r13 = this.b;
        Intrinsics.e(r13);
        ArrayList<String> r14 = r13.getMMentionedList();
        Intrinsics.e(r14);
        String r15 = r14.get(r11);
        Intrinsics.checkNotNullExpressionValue(r15, "mSectionData!!.mMentionedList!![index]");
        String r16 = r15;
        if (r7 < 0) goto L14;
        Intrinsics.e(r9);
        if (r7 >= r9.length()) goto L14;
        if ((('@' + r16).length() + r7) > r9.length()) goto L14;
        r0.setSpan(r12, r7, ('@' + r16).length() + r7, 18);
        r0.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e("#0091ff")), r7, ('@' + r16).length() + r7, 33);
    L22:
        PostTextView r17 = getBinding().b;
        if (r17 == null) goto L37;
        r17.setText(r0);
        return;
    L37:
        return;
    }
}
