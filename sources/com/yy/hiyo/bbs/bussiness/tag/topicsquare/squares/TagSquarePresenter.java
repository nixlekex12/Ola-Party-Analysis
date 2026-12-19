package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.bbs.base.bean.FromType;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.b1;
import com.yy.hiyo.bbs.base.bean.w0;
import com.yy.hiyo.bbs.base.bean.y0;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TagSquarePresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> implements t {

    @NotNull
    private static final a n = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final LiveData<Boolean> d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final com.yy.appbase.safelivedata.a<TagBean> g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final TagSquareModel2 i;
    public b1 j;

    @Nullable
    private Pair<k, TagBean> k;
    private int l;

    @NotNull
    private final Map<k, com.yy.hiyo.bbs.bussiness.tag.bean.v> m;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[FromType.values().length];
            r0[FromType.CHANNEL_SETTING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[FromType.POST_EDITOR.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[FromType.ADD_TAG_GUIDE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[FromType.CREATE_CHANNEL.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    public static final class c implements com.yy.hiyo.bbs.base.callback.g {
        final /* synthetic */ TagSquarePresenter a;

        c(TagSquarePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void a(@NotNull TagBean r4) {
            Intrinsics.checkNotNullParameter(r4, "tagBean");
            TagSquarePresenter.af(this.a).q(r4);
            TagSquarePresenter.bf(this.a, new Pair(null, r4));
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void onError() {
        }
    }

    static {
        n = new a(null);
    }

    public TagSquarePresenter() {
        this.a = kotlin.k.b(TagSquarePresenter$bbsService$2.INSTANCE);
        this.b = kotlin.k.b(new TagSquarePresenter$isEditMode$2(this));
        this.c = kotlin.k.b(new TagSquarePresenter$isCreateTagVisible$2(this));
        this.d = cf().IE();
        this.f = kotlin.k.b(TagSquarePresenter$createTagTicket$2.INSTANCE);
        com.yy.appbase.safelivedata.a<TagBean> r0 = new com.yy.appbase.safelivedata.a();
        r0.q(TagBean.Companion.a().h());
        this.g = r0;
        this.h = kotlin.k.b(new TagSquarePresenter$isBottomLinkVisible$2(this));
        this.i = new TagSquareModel2();
        this.m = new LinkedHashMap();
    }

    public static /* synthetic */ void Xe(TagSquarePresenter r0, Boolean r1) {
        vf(r0, r1);
    }

    public static /* synthetic */ Pair Ye(TagSquarePresenter r0, k r1, Pair r2) {
        return ff(r0, r1, r2);
    }

    public static /* synthetic */ void Ze(TagSquarePresenter r0, TagBean r1, k r2, Boolean r3) {
        lf(r0, r1, r2, r3);
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a af(TagSquarePresenter r0) {
        return r0.g;
    }

    public static final /* synthetic */ void bf(TagSquarePresenter r0, Pair r1) {
        r0.k = r1;
    }

    private final com.yy.hiyo.bbs.base.service.b cf() {
        Object r0 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-bbsService>(...)");
        return (com.yy.hiyo.bbs.base.service.b) r0;
    }

    private final com.yy.hiyo.bbs.bussiness.tag.bean.v df(k r3) {
        Map<k, com.yy.hiyo.bbs.bussiness.tag.bean.v> r0 = this.m;
        com.yy.hiyo.bbs.bussiness.tag.bean.v r1 = r0.get(r3);
        if (r1 != null) goto L6;
        r1 = new com.yy.hiyo.bbs.bussiness.tag.bean.v();
        r0.put(r3, r1);
    L6:
        return r1;
    }

    private final LiveData<Pair<Boolean, com.yy.architecture.c<List<Object>>>> ef(final k r2, com.yy.hiyo.bbs.bussiness.tag.bean.v r3) {
        LiveData<Pair<Boolean, com.yy.architecture.c<List<Object>>>> r4 = androidx.lifecycle.c0.a(this.i.m(r2, r3), new u(this, r2));
        Intrinsics.checkNotNullExpressionValue(r4, "map(model.getTabTags(tab…)\n            }\n        }");
        return r4;
    }

    private static final Pair ff(TagSquarePresenter r4, k r5, Pair r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$tab");
        if ((r6.getSecond() instanceof com.yy.architecture.c.C0796c) == false) goto L26;
        r4.m.put(r5, (com.yy.hiyo.bbs.bussiness.tag.bean.v) r6.getFirst());
        if (r4.x().c() != FromType.POST_EDITOR) goto L12;
        Object r0 = r6.getSecond();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.architecture.Result.Success<kotlin.collections.List<kotlin.Any>>");
        Iterable r1 = (Iterable) ((com.yy.architecture.c.C0796c) r0).a();
        Collection r2 = new ArrayList();
        Iterator r3 = r1.iterator();
    L8:
        if (r3.hasNext() == false) goto L14;
        Object r7 = r3.next();
        if ((!(r7 instanceof f0)) == false) goto L8;
        r2.add(r7);
    L14:
        if (Intrinsics.c(r5.a(), "CREATED") == false) goto L24;
        if (com.yy.appbase.extension.a.a(r4.w3().f()) == false) goto L24;
        if (r4.x().c() != FromType.POST_EDITOR) goto L24;
        if (CommonExtensionsKt.o(r4.j6().f()) <= 0) goto L24;
        List r8 = kotlin.collections.r.X0(r2);
        r8.add(0, new f());
        return new Pair(Boolean.valueOf(((com.yy.hiyo.bbs.bussiness.tag.bean.v) r6.getFirst()).e()), new com.yy.architecture.c.C0796c(r8));
    L24:
        return new Pair(Boolean.valueOf(((com.yy.hiyo.bbs.bussiness.tag.bean.v) r6.getFirst()).e()), new com.yy.architecture.c.C0796c(r2));
    L12:
        Object r9 = r6.getSecond();
        Intrinsics.f(r9, "null cannot be cast to non-null type com.yy.architecture.Result.Success<kotlin.collections.List<kotlin.Any>>");
        r2 = (List) ((com.yy.architecture.c.C0796c) r9).a();
        goto L14
    L26:
        return new Pair(Boolean.valueOf(((com.yy.hiyo.bbs.bussiness.tag.bean.v) r6.getFirst()).e()), r6.getSecond());
    }

    private final String gf(k r2) {
        return this.i.q(r2);
    }

    private final void hf(String r3) {
        this.i.p(r3, new c(this));
    }

    private final LiveData<Boolean> jf(String r2, String r3) {
        return this.i.r(r2, r3);
    }

    private final void kf(final k r4, final TagBean r5) {
        String r0 = r5.getMId();
        TagBean r1 = this.g.f();
        if (r1 == null) goto L5;
        String r2 = r1.getMId();
    L7:
        if (Intrinsics.c(r0, r2) == false) goto L11;
        String r6 = x().a();
        if (r6 == null) goto L15;
        uf(r6);
        return;
    L15:
        return;
    L11:
        String r3 = x().a();
        if (r3 == null) goto L17;
        jf(r3, r5.getMId()).j(mo770getLifeCycleOwner(), new v(this, r5, r4));
        return;
    L17:
        return;
    L5:
        r2 = null;
        goto L7
    }

    private static final void lf(TagSquarePresenter r1, TagBean r2, k r3, Boolean r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$tag");
        Intrinsics.checkNotNullParameter(r3, "$topic");
        if (com.yy.appbase.extension.a.a(r4) == false) goto L6;
        r1.g.q(r2);
        r1.k = new Pair(r3, r2);
        return;
    }

    private final void mf(k r2, TagBean r3) {
        this.k = new Pair(r2, r3);
        Context r4 = getMvpContext().getContext();
        Intrinsics.f(r4, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) r4).onBackPressed();
    }

    private final void nf(k r7, TagBean r8) {
        if (m736if() == false) goto L12;
        String r0 = r8.getMId();
        TagBean r1 = this.g.f();
        if (r1 == null) goto L7;
        String r2 = r1.getMId();
    L9:
        if (Intrinsics.c(r0, r2) == false) goto L11;
        this.g.q(null);
    L13:
        this.k = new Pair(r7, r8);
        return;
    L11:
        this.g.q(r8);
        goto L13
    L7:
        r2 = null;
        goto L9
    L12:
        com.yy.framework.core.v.r().e(com.yy.appbase.a.s.a, new w0(r8.getMId(), 1, false));
        goto L13
    }

    private final void pf(k r4, TagBean r5) {
        if (com.yy.appbase.util.v.c("default_key", 500) == true) goto L5;
        return;
    L5:
        String r0 = r5.getMId();
        TagBean r1 = this.g.f();
        if (r1 == null) goto L8;
        String r2 = r1.getMId();
    L10:
        if (Intrinsics.c(r0, r2) == false) goto L12;
        this.g.q(null);
        this.k = null;
    L13:
        Context r6 = getMvpContext().getContext();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) r6).onBackPressed();
        return;
    L12:
        this.g.q(r5);
        this.k = new Pair(r4, r5);
        goto L13
    L8:
        r2 = null;
        goto L10
    }

    private final void qf(k r4, TagBean r5) {
        if (com.yy.appbase.util.v.c("default_key", 500) == true) goto L5;
        return;
    L5:
        String r0 = r5.getMId();
        TagBean r1 = this.g.f();
        TagBean r2 = null;
        if (r1 == null) goto L8;
        String r3 = r1.getMId();
    L10:
        if (Intrinsics.c(r0, r3) == true) goto L26;
        this.g.q(r5);
        this.k = new Pair(r4, r5);
        String r6 = x().b();
        Pair<k, TagBean> r7 = this.k;
        if (r7 == null) goto L16;
        TagBean r8 = r7.getSecond();
        if (r8 == null) goto L16;
        String r9 = r8.getMId();
    L18:
        if (Intrinsics.c(r6, r9) == true) goto L27;
        Function1<TagBean, Unit> r10 = x().e();
        if (r10 == null) goto L28;
        Pair<k, TagBean> r11 = this.k;
        if (r11 == null) goto L24;
        r2 = r11.getSecond();
    L24:
        r10.invoke(r2);
        return;
    L28:
        return;
    L27:
        return;
    L16:
        r9 = null;
        goto L18
    L26:
        return;
    L8:
        r3 = null;
        goto L10
    }

    private final void sf(int r4) {
        List<k> r0 = this.i.o().f();
        if (r0 == null) goto L8;
        k r5 = (k) kotlin.collections.r.k0(r0, r4);
        if (r5 == null) goto L9;
        com.yy.hiyo.bbs.b1.a.j2(r5.h(), x().c().toHiidoPageSource(), gf(r5));
        return;
    L9:
        return;
    }

    private static final void vf(TagSquarePresenter r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (com.yy.appbase.extension.a.a(r2) == false) goto L6;
        r1.g.q(null);
        r1.k = null;
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    @NotNull
    public LiveData<List<k>> D8() {
        return this.i.o();
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    @NotNull
    public LiveData<Boolean> G6() {
        Object r0 = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-isCreateTagVisible>(...)");
        return (LiveData) r0;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    public void O4() {
        if (CommonExtensionsKt.o(j6().f()) <= 0) goto L9;
        com.yy.hiyo.bbs.base.service.b r0 = cf();
        if (x().c() != FromType.POST_EDITOR) goto L7;
        boolean r1 = true;
    L8:
        r0.Rx(r1, new TagSquarePresenter$toCreateTag$1(this));
        return;
    L7:
        r1 = false;
        goto L8
    L9:
        ToastUtils.l(getMvpContext().getContext(), R.string.short_tips_bbs_create_tag_ticket_run_out);
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    public boolean Qe() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    @NotNull
    public LiveData<TagBean> T2() {
        return this.g;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    @NotNull
    public LiveData<Pair<Boolean, com.yy.architecture.c<List<Object>>>> Wc(@NotNull k r2) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        return ef(r2, df(r2));
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    @NotNull
    public LiveData<Pair<Boolean, com.yy.architecture.c<List<Object>>>> X9(@NotNull k r2) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        return Wc(r2);
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    public void Y5(@NotNull k r8, @NotNull TagBean r9, int r10) {
        Intrinsics.checkNotNullParameter(r8, "tabInfo");
        Intrinsics.checkNotNullParameter(r9, "item");
        com.yy.hiyo.bbs.b1 r1 = com.yy.hiyo.bbs.b1.a;
        String r2 = r8.h();
        String r4 = r9.getMId();
        r1.f2(r2, x().c().toHiidoPageSource(), r4, r10, gf(r8));
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    public boolean a5() {
        if (m736if() == true) goto L5;
    L7:
        return false;
    L5:
        if (x().c() == FromType.POST_EDITOR) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    public void c4() {
        boolean r0 = false;
        com.yy.base.logger.m.l("Bbs.TagSquare.Presenter", "onSearch", new Object[0]);
        com.yy.hiyo.bbs.base.service.b r1 = cf();
        if (x().c() != FromType.POST_EDITOR) goto L5;
    L7:
        r1.Nf(new y0(r0, x().c(), new TagSquarePresenter$onSearch$1(this)));
        com.yy.hiyo.bbs.b1.a.Z1();
        return;
    L5:
        if (x().c() == FromType.ADD_TAG_GUIDE) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    public void g3(@NotNull k r9, @NotNull TagBean r10, int r11) {
        Intrinsics.checkNotNullParameter(r9, "tabInfo");
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.TAG);
        if (m736if() == false) goto L17;
        FromType r0 = x().c();
        int r1 = b.a[r0.ordinal()];
        if (r1 != 1) goto L7;
        kf(r9, r10);
    L18:
        com.yy.hiyo.bbs.b1 r2 = com.yy.hiyo.bbs.b1.a;
        String r3 = r9.h();
        String r5 = r10.getMId();
        r2.e2(r3, x().c().toHiidoPageSource(), r5, r11, gf(r9));
        if (x().c() != FromType.TOPIC_TAB) goto L22;
        r2.g2();
        return;
    L22:
        return;
    L7:
        if (r1 != 2) goto L9;
        pf(r9, r10);
        goto L18
    L9:
        if (r1 != 3) goto L11;
        qf(r9, r10);
        goto L18
    L11:
        if (r1 != 4) goto L17;
        mf(r9, r10);
    L17:
        nf(r9, r10);
        goto L18
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    public void h9(@NotNull k r3, @NotNull g0 r4) {
        Intrinsics.checkNotNullParameter(r3, "tabInfo");
        Intrinsics.checkNotNullParameter(r4, "item");
        com.yy.hiyo.bbs.b1.a.d2(x().c().toHiidoPageSource(), r4.b(), gf(r3));
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public boolean m736if() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    @NotNull
    public LiveData<Integer> j6() {
        Object r0 = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-createTagTicket>(...)");
        return (LiveData) r0;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        String r0 = x().b();
        Pair<k, TagBean> r1 = this.k;
        TagBean r2 = null;
        if (r1 == null) goto L7;
        TagBean r3 = r1.getSecond();
        if (r3 == null) goto L7;
        String r4 = r3.getMId();
    L9:
        if (Intrinsics.c(r0, r4) == true) goto L17;
        Function1<TagBean, Unit> r5 = x().e();
        if (r5 == null) goto L18;
        Pair<k, TagBean> r6 = this.k;
        if (r6 == null) goto L15;
        r2 = r6.getSecond();
    L15:
        r5.invoke(r2);
        return;
    L18:
        return;
    L17:
        return;
    L7:
        r4 = null;
        goto L9
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onInit(@NotNull com.yy.hiyo.mvp.base.h r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
        Object r3 = r2.yr().get("ENTER_PARAM");
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.TopicSquareParam");
        b1 r4 = (b1) r3;
        String r0 = r4.b();
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L11;
        String r5 = r4.b();
        Intrinsics.e(r5);
        hf(r5);
    L11:
        tf(r4);
        this.i.t(x());
        this.i.i();
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    public void onPageSelected(int r2) {
        this.i.v(r2);
        this.l = r2;
        sf(r2);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        rf(this.l);
    }

    public void rf(int r4) {
        List<k> r0 = this.i.o().f();
        if (r0 == null) goto L8;
        k r5 = (k) kotlin.collections.r.k0(r0, r4);
        if (r5 == null) goto L9;
        com.yy.hiyo.bbs.b1.a.k2(r5.h(), x().c().toHiidoPageSource(), gf(r5));
        return;
    L9:
        return;
    }

    public void tf(@NotNull b1 r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    @NotNull
    public LiveData<Boolean> uf(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        LiveData<Boolean> r4 = this.i.x(r3);
        r4.j(mo770getLifeCycleOwner(), new w(this));
        return r4;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    @NotNull
    public LiveData<Boolean> w3() {
        return this.d;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    @Nullable
    public String w8() {
        return x().f();
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    @NotNull
    public b1 x() {
        b1 r0 = this.j;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x(RemoteMessageConst.MessageBody.PARAM);
        return null;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    public void y2() {
        String r0 = x().a();
        if (r0 == null) goto L6;
        uf(r0);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    public void y5(@NotNull k r4) {
        Intrinsics.checkNotNullParameter(r4, "tab");
        com.yy.base.logger.m.l("Bbs.TagSquare.Presenter", "onRetry " + r4, new Object[0]);
        Wc(r4);
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.t
    public void za(@NotNull k r4, int r5, @NotNull g0 r6) {
        Intrinsics.checkNotNullParameter(r4, "tabInfo");
        Intrinsics.checkNotNullParameter(r6, "bannerInfo");
        com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.d r7 = new com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.d(r6.a(), r6.d(), "", "");
        cf().HL(r6.b(), r7);
        com.yy.hiyo.bbs.b1 r8 = com.yy.hiyo.bbs.b1.a;
        r8.c2(x().c().toHiidoPageSource(), r6.b(), gf(r4));
        if (x().c() != FromType.TOPIC_TAB) goto L6;
        r8.g2();
        return;
    }
}
