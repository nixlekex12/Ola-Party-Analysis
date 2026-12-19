package com.yy.hiyo.gamelist.home.presenter;

import android.os.Message;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.u;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.framework.core.v;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.gamelist.base.bean.GameExtraInfo;
import com.yy.hiyo.gamelist.base.bean.f;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.tag.GameTagModel;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class JumpGameCategoryPresenter extends BasePresenter<h> {

    @NotNull
    private static final a f = null;
    private final long a;
    private boolean b;

    @Nullable
    private u<List<AItemData>> c;

    @Nullable
    private LiveData<List<AItemData>> d;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements u<List<? extends AItemData>> {
        final /* synthetic */ JumpGameCategoryPresenter a;
        final /* synthetic */ String b;
        final /* synthetic */ Function0<Unit> c;
        final /* synthetic */ String d;
        final /* synthetic */ GameExtraInfo f;

        b(JumpGameCategoryPresenter r1, String r2, Function0<Unit> r3, String r4, GameExtraInfo r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            JumpGameCategoryPresenter.bf(r1, this);
        }

        public void a(@Nullable List<? extends AItemData> r7) {
            m.l("JumpGameCategoryPresenter", "onChanged isCancel " + JumpGameCategoryPresenter.Ye(this.a), new Object[0]);
            if (JumpGameCategoryPresenter.Ye(this.a) == true) goto L34;
            JumpGameCategoryPresenter.af(this.a, true);
            AGameItemData r0 = null;
            if (r7 == null) goto L14;
            String r2 = this.b;
            Iterator<T> r8 = r7.iterator();
        L8:
            if (r8.hasNext() == false) goto L12;
            Object r4 = r8.next();
            if (Intrinsics.c(((AItemData) r4).itemId, r2) == false) goto L8;
        L13:
            AItemData r5 = (AItemData) r4;
        L16:
            if ((r5 instanceof AGameItemData) == false) goto L18;
            r0 = (AGameItemData) r5;
        L18:
            m.l("JumpGameCategoryPresenter", "onChanged item " + r0, new Object[0]);
            if (r0 == null) goto L29;
            GameInfo r9 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid(r0.itemId);
            if (r9 == null) goto L23;
            boolean r10 = ((IGameService) ServiceManagerProxy.getService(IGameService.class)).ry(r9);
        L24:
            m.l("JumpGameCategoryPresenter", "check gid: " + this.b + ", downloaded " + r10, new Object[0]);
            if (r10 == false) goto L28;
            this.c.invoke();
            return;
        L28:
            JumpGameCategoryPresenter.Ze(this.a, this.d, this.b, this.f);
            goto L29
        L23:
            r10 = false;
        L29:
            this.c.invoke();
            return;
        L12:
            r4 = null;
            goto L13
        L14:
            r5 = null;
            goto L16
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(List<? extends AItemData> r1) {
            a(r1);
        }
    }

    static {
        f = new a(null);
    }

    public JumpGameCategoryPresenter() {
        this.a = 2000;
    }

    public static /* synthetic */ void Xe(JumpGameCategoryPresenter r0, Function0 r1) {
        df(r0, r1);
    }

    public static final /* synthetic */ boolean Ye(JumpGameCategoryPresenter r0) {
        return r0.b;
    }

    public static final /* synthetic */ void Ze(JumpGameCategoryPresenter r0, String r1, String r2, GameExtraInfo r3) {
        r0.ef(r1, r2, r3);
    }

    public static final /* synthetic */ void af(JumpGameCategoryPresenter r0, boolean r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void bf(JumpGameCategoryPresenter r0, u r1) {
        r0.c = r1;
    }

    private static final void df(JumpGameCategoryPresenter r3, Function0 r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$callback");
        m.l("JumpGameCategoryPresenter", "time out: isCancel " + r3.b, new Object[0]);
        if (r3.b == true) goto L6;
        r3.b = true;
        r4.invoke();
        return;
    }

    private final void ef(String r12, String r13, GameExtraInfo r14) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.m.a;
        r0.obj = new f(r12, null, r13, r14, 0, 18, null);
        v.r().v(r0);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void cancelJump() {
        this.b = true;
    }

    public final void cf(@NotNull String r12, @Nullable GameExtraInfo r13, @NotNull final Function0<Unit> r14) {
        Intrinsics.checkNotNullParameter(r12, "gid");
        Intrinsics.checkNotNullParameter(r14, "callback");
        m.l("JumpGameCategoryPresenter", "check gid: " + r12, new Object[0]);
        this.b = false;
        GameTagModel r4 = GameTagModel.a;
        String r0 = r4.s().a();
        u<List<AItemData>> r1 = this.c;
        if (r1 == null) goto L7;
        LiveData<List<AItemData>> r2 = this.d;
        if (r2 == null) goto L7;
        r2.o(r1);
    L7:
        LiveData<List<AItemData>> r3 = GameTagModel.q(r4, true, r0, 0, 4, null);
        this.d = r3;
        if (r3 == null) goto L10;
        r3.j(mo770getLifeCycleOwner(), new b(this, r12, r14, r0, r13));
    L10:
        com.yy.base.taskexecutor.u.X(new c(this, r14), this.a);
    }
}
