package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.bbs.base.bean.FromType;
import com.yy.hiyo.bbs.base.bean.b1;
import com.yy.hiyo.mvp.base.PageMvpContext;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class TagSquareModule implements j {

    @NotNull
    private final b1 a;

    @NotNull
    private final PageMvpContext b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j e;

    public TagSquareModule(@NotNull final FragmentActivity r4, @NotNull b1 r5) {
        Intrinsics.checkNotNullParameter(r4, "activity");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        this.a = r5;
        PageMvpContext r0 = PageMvpContext.b.d(PageMvpContext.k, r4, null, 2, null);
        this.b = r0;
        r0.yr().put("ENTER_PARAM", r5);
        LazyThreadSafetyMode r6 = LazyThreadSafetyMode.NONE;
        this.c = kotlin.k.a(r6, new TagSquareModule$page$2(r4, this));
        this.d = kotlin.k.a(r6, new TagSquareModule$addTagPage$2(r4, this));
        this.e = kotlin.k.b(new TagSquareModule$presenter$2(this));
    }

    public static final /* synthetic */ PageMvpContext a(TagSquareModule r0) {
        return r0.b;
    }

    public static final /* synthetic */ TagSquarePresenter b(TagSquareModule r0) {
        return r0.e();
    }

    private final AddTagGuidePage c() {
        return (AddTagGuidePage) this.d.getValue();
    }

    private final TopicSquarePage2 d() {
        return (TopicSquarePage2) this.c.getValue();
    }

    private final TagSquarePresenter e() {
        return (TagSquarePresenter) this.e.getValue();
    }

    @NotNull
    public TagSquarePage f() {
        if (this.a.c() != FromType.ADD_TAG_GUIDE) goto L7;
        return c();
    L7:
        return d();
    }

    public void g() {
        this.b.onDestroy();
    }

    public void h() {
        j.a.a(this);
        this.b.E0(Lifecycle.Event.ON_STOP);
    }

    public void i() {
        this.b.E0(Lifecycle.Event.ON_RESUME);
    }
}
