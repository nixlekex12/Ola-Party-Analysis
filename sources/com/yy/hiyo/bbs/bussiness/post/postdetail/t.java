package com.yy.hiyo.bbs.bussiness.post.postdetail;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.bussiness.post.postitem.posttype.CommonPostItemView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.HagoTvVideoSectionView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.section.VideoSectionView;
import com.yy.hiyo.videorecord.w;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends RecyclerView.q {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.videorecord.s.a {
        b() {
        }

        @Override // com.yy.hiyo.videorecord.s.a
        @Nullable
        public View a(@NotNull View r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
            if ((r4 instanceof CommonPostItemView) == false) goto L5;
            VideoSectionView r0 = ((CommonPostItemView) r4).getVideoSectionView();
        L7:
            if (r0 == null) goto L16;
            YYFrameLayout r5 = (YYFrameLayout) r0.findViewById(R.id.videoIv);
            if (r5 == null) goto L11;
            View r6 = r5.getChildAt(0);
        L12:
            if (r6 != null) goto L15;
            return null;
        L15:
            return r6;
        L11:
            r6 = null;
            goto L12
        L16:
            RecyclerView r7 = (RecyclerView) r4.findViewById(R.id.square_hago_tv_list_view);
            if (r7 != null) goto L19;
            return null;
        L19:
            if (r7.getChildCount() <= 0) goto L30;
            YYFrameLayout r8 = (YYFrameLayout) r7.getChildAt(0).findViewById(R.id.hagoTvItemVideoLayout);
            if (r8 == null) goto L23;
            View r9 = r8.getChildAt(0);
        L24:
            if (r9 != null) goto L27;
            return null;
        L27:
            return r9;
        L23:
            r9 = null;
            goto L24
        L30:
            return null;
        L5:
            r0 = (VideoSectionView) r4.findViewById(R.id.videoSectionView);
            goto L7
        }

        @Override // com.yy.hiyo.videorecord.s.a
        public void b(@NotNull View r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
            if ((r4 instanceof CommonPostItemView) == false) goto L5;
            VideoSectionView r0 = ((CommonPostItemView) r4).getVideoSectionView();
        L6:
            if (r0 == null) goto L8;
            r0.C();
        L8:
            RecyclerView r5 = (RecyclerView) r4.findViewById(R.id.square_hago_tv_list_view);
            if (r5 != null) goto L11;
            return;
        L11:
            if (r5.getChildCount() <= 0) goto L21;
            boolean r1 = false;
            HagoTvVideoSectionView r6 = (HagoTvVideoSectionView) r5.getChildAt(0).findViewById(R.id.hago_tv_video_section_view);
            if (r6 != null) goto L15;
        L17:
            if (r1 == false) goto L22;
            r6.z();
            return;
        L22:
            return;
        L15:
            if (r6.u() != true) goto L17;
            r1 = true;
            goto L17
        L21:
            return;
        L5:
            r0 = (VideoSectionView) r4.findViewById(R.id.videoSectionView);
            goto L6
        }
    }

    static {
        a = new a(null);
    }

    public t() {
    }

    private final void d(VideoSectionInfo r4, LinkedList<w> r5) {
        String r0 = r4.getMUrl();
        if (r0 == null) goto L6;
        r5.add(new w(r0, r4.getMMpdUrl(), r4.getMRates()));
        return;
    }

    private final com.yy.hiyo.videorecord.s.a e() {
        return new b();
    }

    private final LinkedList<w> f(int r3, List<? extends Object> r4) {
        LinkedList<w> r0 = new LinkedList();
        if (com.yy.base.utils.r.f(r4) == false) goto L5;
    L25:
        return r0;
    L5:
        if (r4.size() < r3) goto L25;
        if (r3 < 0) goto L25;
        Iterator r5 = kotlin.collections.r.a0(r4, r3).iterator();
    L10:
        if (r5.hasNext() == false) goto L25;
        Object r6 = r5.next();
        if ((r6 instanceof BasePostInfo) == false) goto L17;
        VideoSectionInfo r7 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.i((BasePostInfo) r6);
        if (r7 == null) goto L24;
    L15:
        d(r7, r0);
    L24:
        if (r0.size() <= 5) goto L10;
    L17:
        if ((r6 instanceof com.yy.hiyo.bbs.bussiness.tag.bean.e) == false) goto L24;
        BasePostInfo r8 = (BasePostInfo) kotlin.collections.r.j0(((com.yy.hiyo.bbs.bussiness.tag.bean.e) r6).a());
        if (r8 == null) goto L24;
        r7 = com.yy.hiyo.bbs.base.bean.sectioninfo.o.i(r8);
        if (r7 == null) goto L24;
        goto L15
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrollStateChanged(@NotNull RecyclerView r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "recyclerView");
        super.onScrollStateChanged(r5, r6);
        if (r6 == 0) goto L9;
        if (r6 != 1) goto L15;
        ((com.yy.hiyo.videorecord.s) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.s.class)).stopPreload();
    L15:
        ((com.yy.hiyo.videorecord.s) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.s.class)).V8(r5, r6, e());
        return;
    L9:
        if ((r5.getLayoutManager() instanceof LinearLayoutManager) == false) goto L15;
        RecyclerView.m r1 = r5.getLayoutManager();
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int r2 = ((LinearLayoutManager) r1).findFirstVisibleItemPosition();
        me.drakeet.multitype.f r3 = (me.drakeet.multitype.f) r5.getAdapter();
        if (r3 == null) goto L15;
        if (com.yy.base.utils.r.f(r3.s()) == true) goto L15;
        List<?> r4 = r3.s();
        Intrinsics.checkNotNullExpressionValue(r4, "adapter.items");
        LinkedList<w> r7 = f(r2, kotlin.collections.r.U0(r4));
        ((com.yy.hiyo.videorecord.s) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.s.class)).dm(r7);
        goto L15
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrolled(@NotNull RecyclerView r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "recyclerView");
        super.onScrolled(r3, r4, r5);
        if (((com.yy.hiyo.videorecord.s) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.s.class)).Pe(r3, r4, r5, e()) == false) goto L8;
        VideoSectionView r6 = (VideoSectionView) r3.findViewById(R.id.videoSectionView);
        if (r6 == null) goto L9;
        r6.H("Scroll Out");
        return;
    L9:
        return;
    }
}
