package com.yy.hiyo.search.ui.window;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.huawei.hms.push.HmsMessageService;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.util.u;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a0;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.t;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.w0;
import com.yy.hiyo.game.base.widget.label.GameFlowLayout;
import com.yy.hiyo.search.base.data.HomeSearchModuleData;
import com.yy.hiyo.search.ui.HomeSearchController;
import com.yy.hiyo.search.ui.newui.NSearchInputAssociateView;
import com.yy.hiyo.search.ui.page.RecommendChannelView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class NewHomeSearchWindow extends DefaultWindow implements View.OnClickListener {

    @NotNull
    public static final a u = null;

    @NotNull
    private final HomeSearchController a;

    @NotNull
    private final com.yy.hiyo.search.databinding.b b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    @NotNull
    private final j k;

    @NotNull
    private final j l;

    @NotNull
    private final j m;

    @Nullable
    private com.yy.hiyo.search.ui.page.c n;

    @Nullable
    private RecommendChannelView o;

    @NotNull
    private final j p;

    @NotNull
    private YYPlaceHolderView q;

    @NotNull
    private YYPlaceHolderView r;
    private boolean s;
    private boolean t;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements View.OnFocusChangeListener {
        final /* synthetic */ NewHomeSearchWindow a;

        b(NewHomeSearchWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(@Nullable View r2, boolean r3) {
            if (r3 == false) goto L9;
            String r4 = kotlin.text.h.f1(NewHomeSearchWindow.Mc(this.a).getText().toString()).toString();
            if (r4.length() < 2) goto L10;
            NSearchInputAssociateView r5 = NewHomeSearchWindow.Ic(this.a).j;
            if (r5 == null) goto L11;
            r5.J(r4);
            return;
        L11:
            return;
        L10:
            return;
        }
    }

    public static final class c implements TextWatcher {
        final /* synthetic */ NewHomeSearchWindow a;

        c(NewHomeSearchWindow r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r1) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
            if (NewHomeSearchWindow.Kc(this.a) == true) goto L5;
            NewHomeSearchWindow.Tc(this.a, true);
            return;
        L5:
            NSearchInputAssociateView r5 = NewHomeSearchWindow.Ic(this.a).j;
            if (r5 == null) goto L10;
            r5.J(kotlin.text.h.f1(String.valueOf(r1)).toString());
            return;
        }
    }

    public static final class d implements NSearchInputAssociateView.a {
        final /* synthetic */ NewHomeSearchWindow a;

        d(NewHomeSearchWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.search.ui.newui.NSearchInputAssociateView.a
        public void a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
            String r4 = kotlin.text.h.f1(r3).toString();
            NewHomeSearchWindow.Uc(this.a, r4);
            t.n(this.a.getContext(), this.a);
            NewHomeSearchWindow.Sc(this.a, r4, 2);
        }
    }

    static {
        u = new a(null);
    }

    public NewHomeSearchWindow(@NotNull Context r6, @NotNull HomeSearchController r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "controller");
        super(r6, r7, "HomeSearchWindow");
        this.a = r7;
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        boolean r1 = true;
        LayoutInflater r3 = LayoutInflater.from(r9);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L9
        if (r8 == null) goto L6;
        boolean r4 = true;
    L7:
        com.yy.hiyo.search.databinding.b r10 = com.yy.hiyo.search.databinding.b.c(r3, r8, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(baseLayer…hPageNewBinding::inflate)");
        this.b = r10;
        this.c = k.b(new NewHomeSearchWindow$topBarBinding$2(this));
        this.d = k.b(NewHomeSearchWindow$homeSearchService$2.INSTANCE);
        this.f = k.b(new NewHomeSearchWindow$mBinder$2(this));
        this.g = k.b(new NewHomeSearchWindow$historyView$2(this));
        this.h = k.b(new NewHomeSearchWindow$historyContainer$2(this));
        this.i = k.b(new NewHomeSearchWindow$deleteHistoryIv$2(this));
        this.j = k.b(new NewHomeSearchWindow$hotWordContainer$2(this));
        this.k = k.b(new NewHomeSearchWindow$backIv$2(this));
        this.l = k.b(new NewHomeSearchWindow$searchInput$2(this));
        this.m = k.b(new NewHomeSearchWindow$clearIv$2(this));
        this.p = k.b(NewHomeSearchWindow$recomendDrawable$2.INSTANCE);
        View r11 = r10.b().findViewById(R.id.recommend_voice_room);
        Intrinsics.checkNotNullExpressionValue(r11, "binding.root.findViewByI….id.recommend_voice_room)");
        this.q = (YYPlaceHolderView) r11;
        View r12 = r10.b().findViewById(R.id.recommendChannelContainer);
        Intrinsics.checkNotNullExpressionValue(r12, "binding.root.findViewByI…ecommendChannelContainer)");
        this.r = (YYPlaceHolderView) r12;
        bd();
        getRecomendDrawable().setBounds(0, 0, getRecomendDrawable().getMinimumWidth(), getRecomendDrawable().getMinimumHeight());
        return;
    L6:
        r4 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r13 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        if (r8 != null) goto L14;
        r1 = false;
    L14:
        r10 = com.yy.hiyo.search.databinding.b.c(r13, r8, r1);
        goto L15
    }

    public static /* synthetic */ void Ac(NewHomeSearchWindow r0, List r1, int r2, View r3) {
        sd(r0, r1, r2, r3);
    }

    public static /* synthetic */ void Bc(NewHomeSearchWindow r0, String r1, View r2) {
        pd(r0, r1, r2);
    }

    public static /* synthetic */ void Cc(NewHomeSearchWindow r0) {
        hd(r0);
    }

    public static /* synthetic */ void Ec(NewHomeSearchWindow r0) {
        id(r0);
    }

    public static /* synthetic */ void Fc(NewHomeSearchWindow r0, View r1) {
        dd(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.search.databinding.b Ic(NewHomeSearchWindow r0) {
        return r0.b;
    }

    public static final /* synthetic */ HomeSearchController Jc(NewHomeSearchWindow r0) {
        return r0.a;
    }

    public static final /* synthetic */ boolean Kc(NewHomeSearchWindow r0) {
        return r0.t;
    }

    public static final /* synthetic */ YYEditText Mc(NewHomeSearchWindow r0) {
        return r0.getSearchInput();
    }

    public static final /* synthetic */ com.yy.hiyo.search.databinding.c Nc(NewHomeSearchWindow r0) {
        return r0.getTopBarBinding();
    }

    public static final /* synthetic */ void Oc(NewHomeSearchWindow r0, String r1) {
        r0.gd(r1);
    }

    public static final /* synthetic */ void Sc(NewHomeSearchWindow r0, String r1, int r2) {
        r0.od(r1, r2);
    }

    public static final /* synthetic */ void Tc(NewHomeSearchWindow r0, boolean r1) {
        r0.t = r1;
    }

    public static final /* synthetic */ void Uc(NewHomeSearchWindow r0, String r1) {
        r0.setSearchInputContent(r1);
    }

    private final View Vc(String r5, View.OnClickListener r6) {
        com.yy.hiyo.aab.b r0 = com.yy.hiyo.aab.b.a;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        View r2 = r0.b(r1, R.layout.item_search_page_history_or_hot, this, false);
        if ((r2 instanceof YYTextView) == false) goto L5;
        YYTextView r3 = (YYTextView) r2;
    L6:
        if (r3 == null) goto L8;
        r3.setTextColor(x0.b(R.color.color_999999));
    L8:
        if (r3 == null) goto L11;
        r3.setBackground(x0.e(R.drawable.bg_search_page_history_item));
    L11:
        if (r3 == null) goto L13;
        r3.setOnClickListener(r6);
    L13:
        if (r3 != null) goto L16;
    L20:
        if (r3 == null) goto L23;
        r3.setTag(r5);
    L23:
        return r3;
    L16:
        if (r5.length() <= 12) goto L18;
        StringBuilder r7 = new StringBuilder();
        String r4 = r5.substring(0, 12);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String…ing(startIndex, endIndex)");
        r7.append(r4);
        r7.append("...");
        String r8 = r7.toString();
    L19:
        r3.setText(r8);
        goto L20
    L18:
        r8 = r5;
        goto L19
    L5:
        r3 = null;
        goto L6
    }

    private final View Yc(String r5, View.OnClickListener r6) {
        com.yy.hiyo.aab.b r0 = com.yy.hiyo.aab.b.a;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        View r2 = r0.b(r1, R.layout.item_search_page_history_or_hot, this, false);
        if ((r2 instanceof YYTextView) == false) goto L5;
        YYTextView r3 = (YYTextView) r2;
    L6:
        if (r3 == null) goto L8;
        r3.setTextColor(x0.b(R.color.color_ffc102));
    L8:
        if (r3 == null) goto L11;
        r3.setBackground(x0.e(R.drawable.bg_search_page_recommend_item));
    L11:
        if (r3 == null) goto L13;
        r3.setCompoundDrawables(getRecomendDrawable(), null, null, null);
    L13:
        if (r3 == null) goto L15;
        r3.setOnClickListener(r6);
    L15:
        if (r3 == null) goto L18;
        r3.setText(r5);
    L18:
        return r3;
    L5:
        r3 = null;
        goto L6
    }

    private final void ad(TagBean r10) {
        v.r().d(com.yy.appbase.a.s.a, -1, -1, new w0(r10.getMId(), 3, false, 4, null));
        com.yy.hiyo.search.base.a r0 = getHomeSearchService();
        String r2 = x0.l(R.string.title_tag_flag_new, new Object[]{r10.getMText()});
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.title…_flag_new, tagBean.mText)");
        r0.aa(r2);
        com.yy.hiyo.search.base.d.b("search_key_click", j0.k(new Pair[]{o.a("search_key_type", "3"), o.a(HmsMessageService.SUBJECT_ID, r10.getMTopicId()), o.a("tag_id", r10.getMId())}));
    }

    private final void bd() {
        getBackIv().setOnClickListener(this);
        getClearIv().setOnClickListener(this);
        getSearchInput().setOnEditorActionListener(new com.yy.hiyo.search.ui.window.b(this));
        getSearchInput().setOnFocusChangeListener(new b(this));
        getSearchInput().setOnClickListener(new com.yy.hiyo.search.ui.window.c(this));
        getSearchInput().addTextChangedListener(new c(this));
        NSearchInputAssociateView r0 = this.b.j;
        if (r0 == null) goto L7;
        r0.setClickListener(new d(this));
        return;
    }

    private static final boolean cd(NewHomeSearchWindow r2, TextView r3, int r4, KeyEvent r5) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r4 != 3) goto L26;
        String r6 = r2.getSearchInput().getText().toString();
        boolean r0 = false;
        if (r6 != null) goto L7;
    L10:
        boolean r1 = true;
    L11:
        if (r1 == true) goto L14;
        t.n(r2.getContext(), r2);
    L13:
        r2.od(r6, 3);
        goto L26
    L14:
        com.yy.hiyo.search.base.data.bean.c r7 = r2.getHomeSearchService().a().getSearchConfigData();
        if (r7 == null) goto L25;
        String r8 = r7.b();
        if (r8 != null) goto L19;
    L20:
        r0 = true;
    L21:
        if (r0 == true) goto L25;
        if (Intrinsics.c(r7.b(), r2.getSearchInput().getHint()) == false) goto L25;
        t.n(r2.getContext(), r2);
        r6 = r7.b();
        goto L13
    L19:
        if (kotlin.text.h.C(r8) == false) goto L21;
    L25:
        ToastUtils.n(r2.getContext(), x0.k(R.string.tips_search_null));
        goto L26
    L7:
        if (kotlin.text.h.C(r6) == true) goto L10;
        r1 = false;
    L26:
        return true;
    }

    private static final void dd(NewHomeSearchWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        String r4 = kotlin.text.h.f1(r2.getSearchInput().getText().toString()).toString();
        if (r4.length() < 2) goto L8;
        NSearchInputAssociateView r5 = r2.b.j;
        if (r5 == null) goto L9;
        r5.J(r4);
        return;
    L9:
        return;
    }

    private final boolean ed() {
        return u.j(this);
    }

    private final void gd(String r4) {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putString("key_search_content", r4);
        r0.what = com.yy.framework.core.d.OPEN_N_HOME_SEARCH_RESULT_WINDOW;
        r0.setData(r1);
        v.r().v(r0);
    }

    private final YYImageView getBackIv() {
        return (YYImageView) this.k.getValue();
    }

    private final YYImageView getClearIv() {
        return (YYImageView) this.m.getValue();
    }

    private final YYImageView getDeleteHistoryIv() {
        return (YYImageView) this.i.getValue();
    }

    private final NewSearchHistoryFlowLayout getHistoryContainer() {
        return (NewSearchHistoryFlowLayout) this.h.getValue();
    }

    private final YYLinearLayout getHistoryView() {
        return (YYLinearLayout) this.g.getValue();
    }

    private final com.yy.hiyo.search.base.a getHomeSearchService() {
        return (com.yy.hiyo.search.base.a) this.d.getValue();
    }

    private final GameFlowLayout getHotWordContainer() {
        return (GameFlowLayout) this.j.getValue();
    }

    private final com.yy.base.event.kvo.helper.a getMBinder() {
        return (com.yy.base.event.kvo.helper.a) this.f.getValue();
    }

    private final Drawable getRecomendDrawable() {
        return (Drawable) this.p.getValue();
    }

    private final YYEditText getSearchInput() {
        return (YYEditText) this.l.getValue();
    }

    private final com.yy.hiyo.search.databinding.c getTopBarBinding() {
        return (com.yy.hiyo.search.databinding.c) this.c.getValue();
    }

    private static final void hd(NewHomeSearchWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.ed() == false) goto L5;
        return;
    L5:
        r2.getMBinder().d(r2.getHomeSearchService().a());
        r2.getSearchInput().requestFocus();
        a0.d(r2.getContext(), r2.getSearchInput());
        r2.kd();
    }

    private static final void id(NewHomeSearchWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.getMBinder().a();
    }

    private final void kd() {
        getHomeSearchService().kd();
        getHomeSearchService().xD();
        getHomeSearchService().u5();
        getHomeSearchService().Ua();
    }

    private final void od(final String r6, int r7) {
        if (r6.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        NSearchInputAssociateView r1 = this.b.j;
        if (r1 == null) goto L13;
        r1.setVisibility(8);
    L13:
        if (r7 != 1) goto L15;
        Pair r8 = o.a("search_key_type", "2");
    L22:
        com.yy.hiyo.search.base.d.b("search_key_click", j0.e(r8));
    L23:
        getHomeSearchService().aa(r6);
        if (r6.charAt(0) == '#') goto L26;
    L32:
        gd(r6);
        return;
    L26:
        if (r6.length() < 2) goto L32;
        if (Intrinsics.c(r6, "#") == true) goto L32;
        this.a.BO();
        getHomeSearchService().PD(r6, new NewHomeSearchWindow$search$1(this), new NewHomeSearchWindow$search$2(this, r6));
        return;
    L15:
        if (r7 != 2) goto L17;
        r8 = o.a("search_key_type", "1");
        goto L22
    L17:
        if (r7 != 3) goto L23;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "search_but_click").p("search_word", r6).p("search_word_type", "1"));
        goto L23
    L5:
        r0 = false;
        goto L6
    }

    private static final void pd(NewHomeSearchWindow r0, String r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        r0.setSearchInputContent(r1);
        t.n(r0.getContext(), r0);
        if (CommonExtensionsKt.k(r1) == false) goto L6;
        r0.od(r1, 2);
        return;
    }

    private final void qd(List<String> r5, final List<String> r6) {
        getHotWordContainer().removeAllViews();
        Iterator<String> r7 = r5.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        final String r0 = r7.next();
        getHotWordContainer().addView(Yc(r0, new com.yy.hiyo.search.ui.window.d(this, r0)));
        goto L4
    L6:
        final int r8 = 0;
        int r1 = r6.size();
    L7:
        if (r8 >= r1) goto L9;
        getHotWordContainer().addView(Vc(r6.get(r8), new e(this, r6, r8)));
        r8 = r8 + 1;
        goto L7
    }

    private static final void rd(NewHomeSearchWindow r0, String r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$itemData");
        r0.setSearchInputContent(r1);
        r0.od(r1, 1);
    }

    private static final void sd(NewHomeSearchWindow r0, List r1, int r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$userWords");
        r0.setSearchInputContent((String) r1.get(r2));
        r0.od((String) r1.get(r2), 1);
    }

    private final void setHistoryData(List<String> r7) {
        if (ed() == false) goto L27;
        return;
    L27:
        getHistoryContainer().removeAllViews();     // Catch: Exception -> L24
        if (r7 != null) goto L9;
    L22:
        getHistoryView().setVisibility(8);     // Catch: Exception -> L24
        return;
    L9:
        if (r7.isEmpty() == true) goto L22;
        com.yy.hiyo.search.base.d.c("search_pg_his_show", null, 2, null);     // Catch: Exception -> L24
        getHistoryView().setVisibility(0);     // Catch: Exception -> L24
        m.l("NewHomeSearchWindow", "setHistoryData data List length: " + r7.size(), new Object[0]);     // Catch: Exception -> L24
        Iterator<T> r8 = r7.iterator();     // Catch: Exception -> L24
        int r2 = 0;
    L13:
        if (r8.hasNext() == false) goto L21;
        Object r3 = r8.next();     // Catch: Exception -> L24
        int r4 = r2 + 1;     // Catch: Exception -> L24
        if (r2 >= 0) goto L17;
        r.v();     // Catch: Exception -> L24
    L17:
        final String r5 = (String) r3;     // Catch: Exception -> L24
        if (r2 >= 20) goto L20;
        getHistoryContainer().addView(Vc(r5, new com.yy.hiyo.search.ui.window.a(this, r5)));     // Catch: Exception -> L24
    L20:
        r2 = r4;
        goto L13
    L21:
        getDeleteHistoryIv().setOnClickListener(this);     // Catch: Exception -> L24
        return;
    L24:
        e = move-exception;
        m.d("NewHomeSearchWindow", "setHistoryData error: " + Log.getStackTraceString(e), new Object[0]);
    }

    private final void setRecommendVoiceRoomData(List<Object> r4) {
        if (com.yy.base.utils.r.f(r4) == false) goto L9;
        com.yy.hiyo.search.ui.page.c r5 = this.n;
        if (r5 == null) goto L17;
        r5.setVisibility(8);
        return;
    L17:
        return;
    L9:
        if (this.n != null) goto L11;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        com.yy.hiyo.search.ui.page.c r0 = new com.yy.hiyo.search.ui.page.c(r1);
        this.n = r0;
        YYPlaceHolderView r2 = this.b.m;
        Intrinsics.e(r0);
        r2.c(r0);
    L11:
        com.yy.hiyo.search.ui.page.c r3 = this.n;
        if (r3 == null) goto L16;
        r3.setVisibility(0);
        Intrinsics.e(r4);
        r3.setData(r4);
        return;
    }

    private final void setSearchInputContent(String r2) {
        this.t = false;
        getSearchInput().setText(r2);
        getSearchInput().setSelection(r2.length());
    }

    public static /* synthetic */ void uc(NewHomeSearchWindow r0, TagBean r1, View r2) {
        vd(r0, r1, r2);
    }

    private static final void vd(NewHomeSearchWindow r2, TagBean r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        String r5 = x0.l(R.string.title_tag_flag_new, new Object[]{r3.getMText()});
        Intrinsics.checkNotNullExpressionValue(r5, "getString(\n             …                        )");
        r2.setSearchInputContent(r5);
        Intrinsics.checkNotNullExpressionValue(r3, "tagBean");
        r2.ad(r3);
    }

    public static /* synthetic */ boolean wc(NewHomeSearchWindow r0, TextView r1, int r2, KeyEvent r3) {
        return cd(r0, r1, r2, r3);
    }

    public static /* synthetic */ void xc(NewHomeSearchWindow r0, String r1, View r2) {
        rd(r0, r1, r2);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return getTopBarBinding().f;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setSoftInputMode(32);
        com.yy.base.thread.c.f(1, new h(this), 300);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r3) {
        if (r3 == null) goto L4;
        Integer r4 = Integer.valueOf(r3.getId());
    L6:
        if (r4 == null) goto L12;
        if (r4.intValue() != R.id.iv_clear) goto L12;
        getSearchInput().setText("");
        return;
    L12:
        if (r4 == null) goto L18;
        if (r4.intValue() != R.id.delete_history_iv) goto L18;
        this.a.AO();
        return;
    L18:
        if (r4 != null) goto L21;
        return;
    L21:
        if (r4.intValue() != R.id.iv_back) goto L26;
        this.a.onBack();
        return;
    L26:
        return;
    L4:
        r4 = null;
        goto L6
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.base.thread.c.e(1, new f(this));
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        if (this.s == false) goto L5;
        return;
    L5:
        if (d1.g("key_window_show_focus", true) == false) goto L9;
        this.s = true;
        getSearchInput().requestFocus();
        return;
    }

    @KvoMethodAnnotation(name = "getHistoryData", sourceClass = HomeSearchModuleData.class)
    public final void updateHistoryData(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.base.event.kvo.list.a r3 = (com.yy.base.event.kvo.list.a) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        if (ed() == false) goto L7;
        return;
    L7:
        setHistoryData(r3);
    }

    @KvoMethodAnnotation(name = "hotTagList", sourceClass = HomeSearchModuleData.class)
    public final void updateHotTags(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "eventIntent");
        List r9 = (com.yy.base.event.kvo.list.a) r8.o();
        if (r9 != null) goto L5;
        return;
    L5:
        if (ed() == false) goto L23;
        return;
    L23:
    L20:
        e = move-exception;
        m.d("NewHomeSearchWindow", "updateHotTags error: " + Log.getStackTraceString(e), new Object[0]);
        return;
    L9:
        if ((!r9.isEmpty()) == false) goto L18;
        this.b.g.setVisibility(0);     // Catch: Exception -> L20
        this.b.f.removeAllViews();     // Catch: Exception -> L20
        if (r9.size() <= 20) goto L13;
        r9 = r9.subList(0, 20);     // Catch: Exception -> L20
        Intrinsics.checkNotNullExpressionValue(r9, "it.subList(0, 20)");     // Catch: Exception -> L20
    L13:
        Iterator r10 = r9.iterator();     // Catch: Exception -> L20
    L15:
        if (r10.hasNext() == false) goto L17;
        final TagBean r1 = (TagBean) r10.next();     // Catch: Exception -> L20
        GameFlowLayout r3 = this.b.f;     // Catch: Exception -> L20
        String r4 = x0.l(R.string.title_tag_flag, new Object[]{r1.getMText()});     // Catch: Exception -> L20
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.title_tag_flag, tagBean.mText)");     // Catch: Exception -> L20
        r3.addView(Vc(r4, new g(this, r1)));     // Catch: Exception -> L20
        goto L15
    L17:
        com.yy.hiyo.search.base.d.c("search_pg_tag_show", null, 2, null);     // Catch: Exception -> L20
        return;
    L18:
        this.b.g.setVisibility(8);     // Catch: Exception -> L20
    }

    @KvoMethodAnnotation(name = "recommendChannels", sourceClass = HomeSearchModuleData.class)
    public final void updateRecommendChannels(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        com.yy.base.event.kvo.list.a r6 = (com.yy.base.event.kvo.list.a) r5.o();
        if (r6 != null) goto L5;
        return;
    L5:
        if (ed() == false) goto L8;
        return;
    L8:
        if (com.yy.base.utils.r.f(r6) == false) goto L14;
        RecommendChannelView r7 = this.o;
        if (r7 == null) goto L23;
        r7.setVisibility(8);
        return;
    L23:
        return;
    L14:
        if (this.o != null) goto L16;
        int r0 = (r6.size() * a1.f().b(86)) + a1.f().b(30);
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        RecommendChannelView r1 = new RecommendChannelView(r2);
        this.o = r1;
        YYPlaceHolderView r3 = this.b.l;
        Intrinsics.e(r1);
        r3.c(r1);
        this.b.l.getLayoutParams().height = r0;
    L16:
        RecommendChannelView r4 = this.o;
        if (r4 == null) goto L22;
        r4.setVisibility(0);
        r4.setData(r6);
        return;
    }

    @KvoMethodAnnotation(name = "recommendVoiceRoom", sourceClass = HomeSearchModuleData.class)
    public final void updateRecommendRooms(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.base.event.kvo.list.a r3 = (com.yy.base.event.kvo.list.a) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        if (ed() == false) goto L8;
        return;
    L8:
        if (com.yy.base.utils.r.f(r3) == true) goto L10;
        ArrayList r0 = new ArrayList();
        r0.addAll(r3);
        r0.add(new com.yy.hiyo.search.base.data.bean.a());
        setRecommendVoiceRoomData(r0);
        return;
    L10:
        setRecommendVoiceRoomData(r3);
    }

    @KvoMethodAnnotation(name = "searchConfig", sourceClass = HomeSearchModuleData.class, thread = 1)
    public final void updateSearchConfig(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        com.yy.hiyo.search.base.data.bean.c r6 = (com.yy.hiyo.search.base.data.bean.c) r5.o();
        if (r6 != null) goto L5;
        return;
    L5:
        if (ed() == false) goto L33;
        return;
    L33:
        getHotWordContainer().removeAllViews();     // Catch: Exception -> L30
        if (r6.a().isEmpty() == true) goto L11;
    L13:
        this.b.d.setVisibility(0);     // Catch: Exception -> L30
        com.yy.hiyo.search.base.d.c("search_pg_hot_show", null, 2, null);     // Catch: Exception -> L30
    L15:
        if (r6.b().length() <= 0) goto L17;
        boolean r1 = true;
    L18:
        if (r1 == false) goto L21;
        getSearchInput().setHint(r6.b());     // Catch: Exception -> L30
    L21:
        if (r6.a().size() <= 20) goto L23;
        List<String> r2 = r6.a().subList(0, 20);     // Catch: Exception -> L30
    L25:
        if (r6.c().size() <= 20) goto L27;
        List<String> r7 = r6.c().subList(0, 20);     // Catch: Exception -> L30
    L28:
        qd(r2, r7);     // Catch: Exception -> L30
        return;
    L27:
        r7 = r6.c();     // Catch: Exception -> L30
        goto L28
    L23:
        r2 = r6.a();     // Catch: Exception -> L30
        goto L25
    L17:
        r1 = false;
        goto L18
    L11:
        if (r6.c().isEmpty() == false) goto L13;
        this.b.d.setVisibility(8);     // Catch: Exception -> L30
    L30:
        e = move-exception;
        m.d("NewHomeSearchWindow", "updateSearchConfig error: " + Log.getStackTraceString(e), new Object[0]);
    }

    public final void wd(int r2, boolean r3) {
        RecommendChannelView r0 = this.o;
        if (r0 == null) goto L6;
        r0.u3(r2, r3);
        return;
    }
}
