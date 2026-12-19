package com.duowan.hiyo.dress.innner.business.page.entrancedialog;

import com.duowan.hiyo.dress.base.bean.f;
import com.duowan.hiyo.dress.innner.business.page.bean.DressPageData;
import com.duowan.hiyo.dress.innner.business.page.entrancedialog.avatar.c;
import com.duowan.hiyo.dress.innner.business.page.entrancedialog.coupons.DressCouponsGrantDialogPresenter;
import com.duowan.hiyo.dress.innner.business.page.entrancedialog.ddl.DressDdlRecommendPresenter;
import com.duowan.hiyo.dress.innner.business.page.entrancedialog.h5.DressActivityH5Presenter;
import com.duowan.hiyo.dress.innner.business.page.entrancedialog.receive.DressReceivePresenter;
import com.duowan.hiyo.dress.innner.business.page.entrancedialog.recommond.DressRecommendPresenter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.cbase.guide.queue.MutualTaskQueue;
import com.yy.hiyo.channel.cbase.guide.queue.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    public static final a c = null;

    @NotNull
    private static final d d = null;

    @NotNull
    private static final d e = null;

    @NotNull
    private static final d f = null;

    @NotNull
    private static final d g = null;

    @NotNull
    private static final d h = null;

    @NotNull
    private static final d i = null;

    @NotNull
    private final MutualTaskQueue a;

    @NotNull
    private final List<com.duowan.hiyo.dress.innner.business.page.entrancedialog.a> b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
        d = new d("ddl_recommend", 0, 0, 0, 12, null);
        e = new d("receive", 15, 0, 0, 12, null);
        f = new d("new_user_recommend", 10, 0, 0, 12, null);
        g = new d("DressSet3DAvatarDialog", 20, 0, 0, 12, null);
        h = new d("grant_coupons", 30, 0, 0, 12, null);
        i = new d("activity_h5", Integer.MAX_VALUE, 1000, 0, 8, null);
    }

    public b() {
        this.a = new MutualTaskQueue(200);
        this.b = new ArrayList();
    }

    private final void a(DressPageData r16, f r17, h r18) {
        List<com.duowan.hiyo.dress.innner.business.page.entrancedialog.a> r8 = this.b;
        MutualTaskQueue r4 = this.a;
        d r5 = d;
        d r10 = f;
        d r11 = e;
        d r12 = g;
        d r13 = h;
        d r14 = i;
        r8.add(new DressDdlRecommendPresenter(r17, r18, r4, r5, r.p(new d[]{r10, r11, r12, r13, r14})));
        this.b.add(new DressReceivePresenter(this.a, r11));
        this.b.add(new DressRecommendPresenter(r18, this.a, r17, r10, r.e(r13)));
        if (r17.c() <= 0) goto L5;
        r12 = r12.e(((long) r17.c()) * 1000);
    L5:
        this.b.add(new c(r16, r18, this.a, r12));
        this.b.add(new DressCouponsGrantDialogPresenter(r18, this.a, r13));
        this.b.add(new DressActivityH5Presenter(this.a, r14));
    }

    public final void b() {
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.duowan.hiyo.dress.innner.business.page.entrancedialog.a) r0.next()).d();
        goto L4
    L6:
        this.b.clear();
        this.a.e();
    }

    public final void c(@NotNull DressPageData r2, @NotNull f r3, @NotNull h r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "openParam");
        Intrinsics.checkNotNullParameter(r4, "dialogManger");
        a(r2, r3, r4);
        this.a.r();
    }
}
