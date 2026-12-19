package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class GameRecommendHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final com.yy.im.databinding.u binding;
    private boolean hasReportShow;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.GameRecommendHolder$a$a, reason: collision with other inner class name */
        public static final class C2610a extends BaseItemBinder<com.yy.im.model.a, GameRecommendHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2610a(com.yy.hiyo.mvp.base.h r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected GameRecommendHolder q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.im.databinding.u r5 = com.yy.im.databinding.u.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new GameRecommendHolder(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final BaseItemBinder<com.yy.im.model.a, GameRecommendHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2610a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public GameRecommendHolder(@NotNull com.yy.im.databinding.u r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "baseRecyclerAdapter");
        super(r2.b(), r3);
        this.binding = r2;
    }

    public static /* synthetic */ void s(GameRecommendHolder r0, com.yy.im.model.a r1, View r2) {
        setData$lambda$2$lambda$1$lambda$0(r0, r1, r2);
    }

    private static final void setData$lambda$2$lambda$1$lambda$0(GameRecommendHolder r0, com.yy.im.model.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        com.yy.im.module.room.refactor.a r3 = r0.getEventCallback();
        if (r3 == null) goto L9;
        ImMessageDBBean r4 = r1.a;
        if (r4 == null) goto L7;
        String r5 = r4.getGameId();
    L8:
        r3.n(r5, 7);
        goto L9
    L7:
        r5 = null;
    L9:
        com.yy.hiyo.im.session.base.report.a.a.d();
    }

    @NotNull
    public final com.yy.im.databinding.u getBinding() {
        return this.binding;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull final com.yy.im.model.a r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        if (r5.a == null) goto L25;
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class);
        ImMessageDBBean r1 = r5.a;
        if (r1 == null) goto L7;
        String r2 = r1.getGameId();
    L8:
        GameInfo r3 = r0.getGameInfoByGid(r2);
        if (r3 != null) goto L11;
        return;
    L11:
        Intrinsics.checkNotNullExpressionValue(r3, "serviceManager.getServic…essage?.gameId) ?: return");
        String r4 = r3.getIconUrl();
        if (r4 != null) goto L14;
    L17:
        boolean r6 = true;
    L18:
        if (r6 == false) goto L20;
        String r7 = r3.getImIconUrl();
    L21:
        com.yy.base.imageloader.g.Q(this.binding.d, r7);
        this.binding.g.setText(r3.getGname());
        this.binding.b.setOnClickListener(new b2(this, r5));
        int r8 = com.yy.base.utils.w0.d(20.0f);
        this.binding.c.setType(2);
        this.binding.c.setProgressBarWidth(r8);
        this.binding.c.setDefaultProgressBarWidth(r8);
        this.binding.c.setProgressTextContainerMarginTop(com.yy.base.utils.w0.d(2.0f));
        this.binding.c.setProgressSizeTextSize(5.0f);
        this.binding.c.setProgressTextSize(5.0f);
        this.binding.c.setDefaultLightWidth((int) (r8 * 1.5f));
        this.binding.c.setMarkBackground(-1291845632);
        this.binding.c.setSimpleProgressSize(true);
        this.binding.c.setGameInfo(r3);
        this.binding.c.setBorderRadius(180);
        if (this.hasReportShow == true) goto L26;
        com.yy.hiyo.im.session.base.report.a.a.e();
        this.hasReportShow = true;
        return;
    L26:
        return;
    L20:
        r7 = r3.getIconUrl();
        goto L21
    L14:
        if (r4.length() == 0) goto L17;
        r6 = false;
        goto L18
    L7:
        r2 = null;
        goto L8
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
