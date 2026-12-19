package com.yy.hiyo.bbs.bussiness.post.postitem;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.ChannelPostInfo;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BottomView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.FamilyTopView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TopView;
import com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout;
import com.yy.hiyo.bbs.widget.ticker.DoubleClickGuideAnimView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public abstract class a extends YYConstraintLayout implements m {

    @NotNull
    private final Context d;

    @Nullable
    private BasePostInfo f;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.post.postitem.view.a g;

    @NotNull
    private ArrayList<BaseView> h;

    @Nullable
    private TopView i;

    @Nullable
    private FamilyTopView j;

    @Nullable
    private BottomView k;

    @Nullable
    private TagView l;

    @Nullable
    private View m;

    @Nullable
    private DoubleClickToLikeRelativeLayout n;

    @Nullable
    private DoubleClickGuideAnimView o;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.postitem.a$a, reason: collision with other inner class name */
    public static final class C1109a implements DoubleClickToLikeRelativeLayout.b {
        final /* synthetic */ a a;

        C1109a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout.b
        public void onDoubleClick() {
            BasePostInfo r0 = this.a.getMInfo();
            if (r0 == null) goto L5;
            Boolean r1 = Boolean.valueOf(r0.getLiked());
        L6:
            Intrinsics.e(r1);
            if (r1.booleanValue() == true) goto L14;
            com.yy.hiyo.bbs.bussiness.post.postitem.view.a r2 = this.a.getMViewEventListener();
            if (r2 == null) goto L11;
            r2.l3();
        L11:
            BottomView r3 = this.a.getBottomView();
            if (r3 == null) goto L14;
            r3.l0();
        L14:
            b1.a.o1(1);
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    public a(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        super(r2);
        this.d = r2;
        this.h = new ArrayList();
    }

    private final void r3() {
        DoubleClickGuideAnimView r0 = this.o;
        if (r0 == null) goto L21;
        BasePostInfo r1 = this.f;
        if (r1 == null) goto L22;
        boolean r3 = false;
        if (r1.getMIsSecondPost() == true) goto L9;
    L11:
        r0.setVisibility(8);
        if (r0.S() == false) goto L24;
        BasePostInfo r2 = this.f;
        if (r2 != null) goto L16;
    L18:
        if (r3 == false) goto L25;
        r0.getBinding().b.I();
        return;
    L25:
        return;
    L16:
        if (r2.getMIsSecondPost() == true) goto L18;
        r3 = true;
        goto L18
    L24:
        return;
    L9:
        if (r1.getMIsSecondPostShowGuildAnimIng() == false) goto L11;
        r0.setVisibility(0);
        return;
    L22:
        return;
    }

    public void B3(@Nullable String r1) {
        m.a.b(this, r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m
    public void P(@NotNull com.yy.hiyo.share.base.bean.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "bean");
        BottomView r0 = this.k;
        if (r0 == null) goto L6;
        r0.w0(r3, this.f, r4);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m
    public void e2(boolean r2) {
        BottomView r0 = this.k;
        if (r0 == null) goto L6;
        r0.y0(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m
    public void f3(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.f = r2;
        DoubleClickToLikeRelativeLayout r0 = this.n;
        if (r0 == null) goto L7;
        r0.setMData(r2);
    L7:
        if (t3() == true) goto L10;
        r3();
        return;
    }

    @Nullable
    public final BottomView getBottomView() {
        return this.k;
    }

    @Nullable
    public TopView getCurTopView() {
        return this.i;
    }

    @NotNull
    protected final ArrayList<BaseView> getMChildViewList() {
        return this.h;
    }

    @NotNull
    public final Context getMContext() {
        return this.d;
    }

    @Nullable
    public final DoubleClickToLikeRelativeLayout getMDoubleClickGiveLikeView() {
        return this.n;
    }

    @Nullable
    public final DoubleClickGuideAnimView getMDoubleClickGuideAnimView() {
        return this.o;
    }

    @Nullable
    public final BasePostInfo getMInfo() {
        return this.f;
    }

    @Nullable
    public final View getMRootView() {
        return this.m;
    }

    @Nullable
    protected final com.yy.hiyo.bbs.bussiness.post.postitem.view.a getMViewEventListener() {
        return this.g;
    }

    @Nullable
    protected final TagView getTagView() {
        return this.l;
    }

    @Nullable
    protected final FamilyTopView getTopFamilyView() {
        return this.j;
    }

    @Nullable
    protected final TopView getTopView() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m
    public void h0(boolean r3, long r4, @NotNull List<String> r6) {
        Intrinsics.checkNotNullParameter(r6, "likedAvatarUrls");
        BottomView r0 = this.k;
        if (r0 == null) goto L6;
        r0.k0(r3, true, Long.valueOf(r4), r6);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m
    public void l0(boolean r3, long r4, @NotNull List<String> r6) {
        Intrinsics.checkNotNullParameter(r6, "likedAvatarUrls");
        BottomView r0 = this.k;
        if (r0 == null) goto L6;
        r0.k0(r3, false, Long.valueOf(r4), r6);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m
    public void m0(@NotNull a1 r2) {
        Intrinsics.checkNotNullParameter(r2, "topicInfo");
        BottomView r0 = this.k;
        if (r0 == null) goto L6;
        r0.z0(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m
    public void o0(long r2) {
        BottomView r0 = this.k;
        if (r0 == null) goto L6;
        r0.U(Long.valueOf(r2));
        return;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent r5) {
        boolean r1 = false;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        return false;
    L10:
        BasePostInfo r3 = this.f;
        if (r3 == null) goto L18;
        Integer r4 = r3.getPublishStatus();
        if (r4 == null) goto L18;
        if (r4.intValue() != 1) goto L18;
        boolean r6 = true;
    L19:
        if (r6 == true) goto L32;
        BasePostInfo r7 = this.f;
        if (r7 == null) goto L28;
        Integer r8 = r7.getPublishStatus();
        if (r8 == null) goto L28;
        if (r8.intValue() != 2) goto L28;
        r1 = true;
    L28:
        if (r1 == true) goto L32;
        return super.onInterceptTouchEvent(r5);
    L32:
        return true;
    L18:
        r6 = false;
        goto L19
    L5:
        if (r5.getAction() != 0) goto L7;
        r2 = true;
        goto L8
    }

    public void onPageHide() {
        TopView r0 = this.i;
        if (r0 == null) goto L6;
        r0.setPageShowing(false);
        return;
    }

    public void onPageShow() {
        TopView r0 = this.i;
        if (r0 == null) goto L6;
        r0.setPageShowing(true);
        return;
    }

    protected final void s3() {
        this.m = findViewById(R.id.rootView);
        this.n = (DoubleClickToLikeRelativeLayout) findViewById(R.id.doubleClickToGiveLiveView);
        this.o = (DoubleClickGuideAnimView) findViewById(R.id.doubleClickGuideAnimView);
        DoubleClickToLikeRelativeLayout r0 = this.n;
        if (r0 == null) goto L7;
        r0.setMOnClickBack(new C1109a(this));
        return;
    }

    public final void setBottomView(@Nullable BottomView r1) {
        this.k = r1;
    }

    public final void setChannelPostInfo(@Nullable ChannelPostInfo r2) {
        TopView r0 = this.i;
        if (r0 == null) goto L6;
        r0.setChannelPostInfo(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m
    public void setKtvPlayView(boolean r1) {
        m.a.a(this, r1);
    }

    protected final void setMChildViewList(@NotNull ArrayList<BaseView> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void setMDoubleClickGiveLikeView(@Nullable DoubleClickToLikeRelativeLayout r1) {
        this.n = r1;
    }

    public final void setMDoubleClickGuideAnimView(@Nullable DoubleClickGuideAnimView r1) {
        this.o = r1;
    }

    public final void setMInfo(@Nullable BasePostInfo r1) {
        this.f = r1;
    }

    public final void setMRootView(@Nullable View r1) {
        this.m = r1;
    }

    protected final void setMViewEventListener(@Nullable com.yy.hiyo.bbs.bussiness.post.postitem.view.a r1) {
        this.g = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m
    public void setTagView(@NotNull TagBean r2) {
        Intrinsics.checkNotNullParameter(r2, "tagInfo");
        TagView r0 = this.l;
        if (r0 == null) goto L6;
        r0.setTagView(r2);
        return;
    }

    protected final void setTagView(@Nullable TagView r1) {
        this.l = r1;
    }

    protected final void setTopFamilyView(@Nullable FamilyTopView r1) {
        this.j = r1;
    }

    protected final void setTopView(@Nullable TopView r1) {
        this.i = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m
    public void setViewEventListener(@NotNull com.yy.hiyo.bbs.bussiness.post.postitem.view.a r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        this.g = r3;
        Iterator<T> r0 = this.h.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((BaseView) r0.next()).setViewEventListener(r3);
        goto L4
    }

    protected final boolean t3() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r0 = this.g;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.Md() != 1) goto L7;
        return true;
    }

    public void u3(boolean r1) {
    }

    public void v3() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.posttype.m
    public boolean w0() {
        BottomView r0 = this.k;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.g0() != true) goto L7;
        return true;
    }

    public void w3() {
    }

    public void y3() {
    }

    public final void z3() {
    }
}
