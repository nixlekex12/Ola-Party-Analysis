package com.yy.hiyo.gamelist.home.tag;

import android.content.Context;
import android.os.Message;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.mvp.base.PageMvpContext;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class TagGamePageController extends com.yy.framework.core.l {

    @NotNull
    private final kotlin.j a;

    public TagGamePageController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = kotlin.k.a(LazyThreadSafetyMode.NONE, new TagGamePageController$mHomeContext$2(this));
    }

    public static final /* synthetic */ Context tO(TagGamePageController r0) {
        return r0.mContext;
    }

    private final PageMvpContext uO() {
        return (PageMvpContext) this.a.getValue();
    }

    private final void vO(Context r8, final l r9) {
        SelectCategoryPanel r6 = new SelectCategoryPanel(r8, null, 0, 6, null);
        AbstractWindow r0 = getCurrentWindow();
        if ((r0 instanceof DefaultWindow) == false) goto L5;
        final DefaultWindow r1 = (DefaultWindow) r0;
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        r6.s3(GameTagModel.a.t(), new TagGamePageController$showCategoryPanel$1(r9, r1), new TagGamePageController$showCategoryPanel$2(r9, r1));
        com.yy.framework.core.ui.l r2 = new com.yy.framework.core.ui.l(r8);
        r2.setShowAnim(AnimationUtils.loadAnimation(r8, R.anim.activity_fade_in));
        r2.setHideAnim(AnimationUtils.loadAnimation(r8, R.anim.activity_fade_out));
        r2.setContent(r6, new RelativeLayout.LayoutParams(-1, -1));
        r1.getPanelLayer().xc(r2, true);
        if (r9 == null) goto L14;
        com.yy.hiyo.gamelist.base.bean.f r10 = r9.x();
        if (r10 == null) goto L15;
        com.yy.hiyo.gamelist.home.statistics.f.c(r10.a());
        return;
    L15:
        return;
    L14:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r8);
        int r0 = r8.what;
        if (r0 != com.yy.appbase.a.m.a) goto L6;
        Object r9 = r8.obj;
        Intrinsics.f(r9, "null cannot be cast to non-null type com.yy.hiyo.gamelist.base.bean.TagGamePageParam");
        final com.yy.hiyo.gamelist.base.bean.f r3 = (com.yy.hiyo.gamelist.base.bean.f) r9;
        final Ref$BooleanRef r4 = new Ref$BooleanRef();
        r4.element = true;
        final Context r5 = this.mContext;
        final AbstractWindow.WindowLayerType r6 = AbstractWindow.WindowLayerType.USE_ALL_LAYER;
        DefaultWindow r1 = new TagGamePageController$handleMessage$window$1(this, r3, r4, r5, r6);
        this.mWindowMgr.r(r1, true);
        return;
    L6:
        if (r0 != com.yy.appbase.a.m.b) goto L14;
        Object r10 = r8.obj;
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        if ((r10 instanceof l) == false) goto L10;
        l r11 = (l) r10;
    L11:
        vO(r2, r11);
        return;
    L10:
        r11 = null;
        goto L11
    }

    @Override // com.yy.framework.core.b
    @Nullable
    public Object handleMessageSync(@Nullable Message r4) {
        if (r4 == null) goto L5;
        Integer r1 = Integer.valueOf(r4.what);
    L6:
        int r2 = com.yy.appbase.a.m.c;
        if (r1 != null) goto L10;
        return null;
    L10:
        if (r1.intValue() != r2) goto L15;
        Object r5 = r4.obj;
        if ((r5 instanceof com.yy.hiyo.gamelist.base.bean.f) == false) goto L16;
        TagPresenter r0 = (TagPresenter) uO().getPresenter(TagPresenter.class);
        r0.jf((com.yy.hiyo.gamelist.base.bean.f) r5);
        return r0;
    L16:
        return null;
    L15:
        return null;
    L5:
        r1 = null;
        goto L6
    }
}
