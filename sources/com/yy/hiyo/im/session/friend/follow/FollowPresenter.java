package com.yy.hiyo.im.session.friend.follow;

import android.content.Context;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.hiyo.im.session.friend.base.AbsFanFollowPresenter;
import com.yy.hiyo.relation.base.RelationNumInfo;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class FollowPresenter extends AbsFanFollowPresenter {

    @NotNull
    public static final a p = null;

    @NotNull
    private final j o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        p = new a(null);
    }

    public FollowPresenter() {
        super(false);
        this.o = k.b(FollowPresenter$model$2.INSTANCE);
    }

    private final com.yy.hiyo.relation.base.fans.c H() {
        return (com.yy.hiyo.relation.base.fans.c) this.o.getValue();
    }

    @Override // com.yy.hiyo.im.session.friend.base.AbsFanFollowPresenter
    public int A() {
        return 1;
    }

    @Override // com.yy.hiyo.im.session.friend.base.AbsFanFollowPresenter
    public int B() {
        return (int) s().getFollowNum();
    }

    @Override // com.yy.hiyo.im.session.friend.base.AbsFanFollowPresenter
    public int C() {
        return R.string.title_follow_count;
    }

    @Override // com.yy.hiyo.im.session.friend.base.k
    public void G() {
        request();
    }

    @Override // com.yy.hiyo.im.session.friend.base.k
    public boolean b(boolean r1) {
        return true;
    }

    @Override // com.yy.hiyo.im.session.friend.base.k
    public void c(boolean r1) {
    }

    @Override // com.yy.hiyo.im.session.friend.base.k
    public int f() {
        return -1;
    }

    @KvoMethodAnnotation(name = "followNum", sourceClass = RelationNumInfo.class)
    public final void onFollowNumUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEventIntent");
        D();
    }

    @Override // com.yy.hiyo.im.session.friend.base.AbsFanFollowPresenter
    @NotNull
    public String u() {
        return "key_follow_tab_had_shown" + com.yy.appbase.account.b.n();
    }

    @Override // com.yy.hiyo.im.session.friend.base.AbsFanFollowPresenter
    @NotNull
    public com.yy.hiyo.relation.base.fans.c v() {
        return H();
    }

    @Override // com.yy.hiyo.im.session.friend.base.AbsFanFollowPresenter
    @NotNull
    public com.yy.hiyo.im.session.friend.base.b w(@NotNull Context r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r9, "context");
        return new b(this, r9, 10, r(r9), false, 16, null);
    }
}
