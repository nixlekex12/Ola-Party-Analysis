package com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels;

import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares.TagSquareModel2;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class TagLinkPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> implements com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels.b {

    @NotNull
    private final com.yy.appbase.safelivedata.a<List<com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels.a>> a;
    private TagSquareModel2 b;
    private String c;

    @Nullable
    private TagBean d;

    public static final class a implements l.e {
        final /* synthetic */ Function1<Boolean, Unit> a;
        final /* synthetic */ int b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super Boolean, Unit> r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void a(int r1, @Nullable String r2, @Nullable Exception r3) {
            this.a.invoke(Boolean.TRUE);
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void b(@Nullable MyChannelControlConfig r6) {
            Function1<Boolean, Unit> r0 = this.a;
            long r1 = this.b;
            if (r6 == null) goto L5;
            long r3 = r6.channelMaxNum;
        L7:
            if (r1 >= r3) goto L9;
            boolean r7 = true;
        L10:
            r0.invoke(Boolean.valueOf(r7));
            return;
        L9:
            r7 = false;
            goto L10
        L5:
            r3 = 0;
            goto L7
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.bbs.base.callback.h {
        final /* synthetic */ Function1<Map<String, TagBean>, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super Map<String, TagBean>, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.h
        public void a(@NotNull List<TagBean> r4, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r4, "tagBeanList");
            Function1<Map<String, TagBean>, Unit> r6 = this.a;
            ArrayList r0 = new ArrayList();
            Iterator<T> r7 = r4.iterator();
        L4:
            if (r7.hasNext() == false) goto L11;
            Object r1 = r7.next();
            if (((TagBean) r1).getMId().length() <= 0) goto L8;
            boolean r2 = true;
        L9:
            if (r2 == false) goto L4;
            r0.add(r1);
            goto L4
        L8:
            r2 = false;
            goto L9
        L11:
            ArrayList r8 = new ArrayList(r.w(r0, 10));
            Iterator r3 = r0.iterator();
        L13:
            if (r3.hasNext() == false) goto L15;
            TagBean r9 = (TagBean) r3.next();
            r8.add(o.a(r9.getMId(), r9));
            goto L13
        L15:
            r6.invoke(j0.t(r8));
        }

        @Override // com.yy.hiyo.bbs.base.callback.h
        public void b(@NotNull List<TagBean> r1) {
            com.yy.hiyo.bbs.base.callback.h.a.a(this, r1);
        }

        @Override // com.yy.hiyo.bbs.base.callback.h
        public void onError() {
            this.a.invoke(j0.h());
        }
    }

    public static final class c implements com.yy.hiyo.bbs.base.callback.g {
        final /* synthetic */ TagLinkPresenter a;

        c(TagLinkPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void a(@NotNull TagBean r2) {
            Intrinsics.checkNotNullParameter(r2, "tagBean");
            TagLinkPresenter.ff(this.a, r2);
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void onError() {
            com.yy.hiyo.bbs.base.callback.g.a.a(this);
        }
    }

    public static final class d implements l.e {
        final /* synthetic */ Function1<String, Unit> a;
        final /* synthetic */ TagLinkPresenter b;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super String, Unit> r1, TagLinkPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void a(int r1, @Nullable String r2, @Nullable Exception r3) {
            ToastUtils.m(this.b.getMvpContext().getContext(), R.string.tips_unknown_error, 0);
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void b(@Nullable MyChannelControlConfig r2) {
            if (r2 == null) goto L8;
            Function1<String, Unit> r0 = this.a;
            String r3 = r2.channelId;
            if (r3 != null) goto L6;
            r3 = "";
        L6:
            r0.invoke(r3);
            return;
        }
    }

    public TagLinkPresenter() {
        this.a = new com.yy.appbase.safelivedata.a();
    }

    public static /* synthetic */ Boolean Xe(com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels.a r0, Boolean r1) {
        return lf(r0, r1);
    }

    public static /* synthetic */ Boolean Ye(com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels.a r0, TagLinkPresenter r1, Boolean r2) {
        return jf(r0, r1, r2);
    }

    public static final /* synthetic */ void Ze(TagLinkPresenter r0, int r1, Function1 r2) {
        r0.gf(r1, r2);
    }

    public static final /* synthetic */ void af(TagLinkPresenter r0, String r1) {
        r0.hf(r1);
    }

    public static final /* synthetic */ com.yy.appbase.safelivedata.a bf(TagLinkPresenter r0) {
        return r0.a;
    }

    public static final /* synthetic */ TagBean cf(TagLinkPresenter r0) {
        return r0.d;
    }

    public static final /* synthetic */ String df(TagLinkPresenter r0) {
        return r0.c;
    }

    public static final /* synthetic */ void ef(TagLinkPresenter r0, List r1, Function1 r2) {
        r0.m726if(r1, r2);
    }

    public static final /* synthetic */ void ff(TagLinkPresenter r0, TagBean r1) {
        r0.d = r1;
    }

    private final void gf(int r3, Function1<? super Boolean, Unit> r4) {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        l r1 = (l) r0.U(l.class);
        if (r1 == null) goto L9;
        r1.SJ(new a(r4, r3));
        return;
    L9:
        return;
    }

    private final void hf(String r3) {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        l r1 = (l) r0.U(l.class);
        if (r1 == null) goto L11;
        com.yy.hiyo.channel.base.service.j r4 = r1.tm(r3);
        if (r4 == null) goto L11;
        y r5 = r4.x();
        if (r5 == null) goto L11;
        r5.q8(new TagLinkPresenter$fetchMyChannel$1(this));
        Unit r6 = Unit.a;
    L12:
        if (r6 != null) goto L15;
        this.a.n(Collections.emptyList());
        return;
    L15:
        return;
    L11:
        r6 = null;
        goto L12
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private final void m726if(List<String> r3, Function1<? super Map<String, TagBean>, Unit> r4) {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.bbs.base.service.j r1 = (com.yy.hiyo.bbs.base.service.j) r0.U(com.yy.hiyo.bbs.base.service.j.class);
        if (r1 == null) goto L9;
        r1.QK(r3, new b(r4));
        return;
    L9:
        return;
    }

    private static final Boolean jf(com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels.a r1, TagLinkPresenter r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "$item");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L13;
        String r0 = r2.c;
        if (r0 != null) goto L7;
        Intrinsics.x("tagId");
        r0 = null;
    L7:
        r1.j(r0);
        TagBean r4 = r2.d;
        if (r4 == null) goto L11;
        String r5 = r4.getMText();
        if (r5 == null) goto L11;
    L12:
        r1.i(r5);
        r1.g(true);
    L11:
        r5 = "";
    L13:
        return r3;
    }

    private final void kf(Function1<? super String, Unit> r3) {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        l r1 = (l) r0.U(l.class);
        if (r1 == null) goto L9;
        r1.SJ(new d(r3, this));
        return;
    L9:
        return;
    }

    private static final Boolean lf(com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels.a r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "$item");
        if (Intrinsics.c(r2, Boolean.TRUE) == false) goto L5;
        r1.j("");
        r1.i("");
        r1.g(false);
    L5:
        return r2;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels.b
    @NotNull
    public LiveData<Boolean> Mb(@NotNull final com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels.a r5) {
        Intrinsics.checkNotNullParameter(r5, "item");
        TagSquareModel2 r0 = this.b;
        String r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("model");
        r0 = null;
    L5:
        String r2 = r5.a();
        String r3 = this.c;
        if (r3 != null) goto L8;
        Intrinsics.x("tagId");
    L9:
        LiveData<Boolean> r6 = androidx.lifecycle.c0.a(r0.r(r2, r1), new k(r5, this));
        Intrinsics.checkNotNullExpressionValue(r6, "map(model.linkChannel(it…  return@map it\n        }");
        return r6;
    L8:
        r1 = r3;
        goto L9
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels.b
    public void Xc() {
        kf(new TagLinkPresenter$createChannel$1(this));
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels.b
    @NotNull
    public LiveData<Boolean> k2(@NotNull final com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels.a r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        TagSquareModel2 r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("model");
        r0 = null;
    L5:
        LiveData<Boolean> r4 = androidx.lifecycle.c0.a(r0.x(r3.a()), new j(r3));
        Intrinsics.checkNotNullExpressionValue(r4, "map(model.unLinkChannel(…  return@map it\n        }");
        return r4;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onInit(@NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.onInit(r3);
        Object r4 = r3.yr().get("TAG_ID");
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.String");
        this.c = (String) r4;
        c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L10;
        com.yy.hiyo.bbs.base.service.j r6 = (com.yy.hiyo.bbs.base.service.j) r5.U(com.yy.hiyo.bbs.base.service.j.class);
        if (r6 == null) goto L10;
        String r0 = this.c;
        if (r0 != null) goto L9;
        Intrinsics.x("tagId");
        r0 = null;
    L9:
        r6.tD(r0, new c(this));
    L10:
        this.b = new TagSquareModel2();
        kf(new AnonymousClass2(this));
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels.b
    @NotNull
    public LiveData<List<com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels.a>> s8() {
        return this.a;
    }
}
