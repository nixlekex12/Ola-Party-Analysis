package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.im.module.room.data.ImGameCardInfo;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class GameScoreViewHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final com.yy.im.databinding.c binding;

    @Nullable
    private ImGameCardInfo mGameCardInfo;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.GameScoreViewHolder$a$a, reason: collision with other inner class name */
        public static final class C2611a extends BaseItemBinder<com.yy.im.model.a, GameScoreViewHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2611a(com.yy.hiyo.mvp.base.h r1) {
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
            protected GameScoreViewHolder q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.im.databinding.c r5 = com.yy.im.databinding.c.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new GameScoreViewHolder(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final BaseItemBinder<com.yy.im.model.a, GameScoreViewHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "provider");
            return new C2611a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public GameScoreViewHolder(@NotNull com.yy.im.databinding.c r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "baseRecyclerAdapter");
        super(r2.b(), r3);
        this.binding = r2;
    }

    private final <T> T parseObject(String r2, Class<T> r3) {
        return (T) new com.google.gson.e().l(r2, r3);
    }

    public static /* synthetic */ void s(GameScoreViewHolder r0, com.yy.im.model.a r1, View r2) {
        setData$lambda$2$lambda$0(r0, r1, r2);
    }

    private static final void setData$lambda$2$lambda$0(GameScoreViewHolder r0, com.yy.im.model.a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        com.yy.im.module.room.refactor.a r3 = r0.getEventCallback();
        if (r3 == null) goto L6;
        r3.o(r0.itemView, r1);
        return;
    }

    private final void showPortrait(CircleImageView r3, String r4, int r5) {
        int r0 = R.drawable.icon_avatar_default_female;
        if (r4 != null) goto L5;
    L14:
        if (r3 == null) goto L18;
        r3.setImageResource(R.drawable.icon_avatar_default_female);
        return;
    L18:
        return;
    L5:
        if (r4.length() != 0) goto L7;
        boolean r1 = true;
    L8:
        if (r1 == true) goto L14;
        if (r5 != UserInfoKS.MALE) goto L13;
        r0 = R.drawable.icon_avatar_default_male;
    L13:
        com.yy.base.imageloader.g.S(r3, r4 + com.yy.base.utils.x1.s(75), r0, r0);
        return;
    L7:
        r1 = false;
        goto L8
    }

    @NotNull
    public final com.yy.im.databinding.c getBinding() {
        return this.binding;
    }

    @Nullable
    protected final ImGameCardInfo getMGameCardInfo() {
        return this.mGameCardInfo;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull final com.yy.im.model.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        String r0 = r4.a.getExtra();
        Intrinsics.checkNotNullExpressionValue(r0, "infoStr");
        if (r0.length() <= 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L16;
        this.mGameCardInfo = (ImGameCardInfo) parseObject(r0, ImGameCardInfo.class);     // Catch: Exception -> L11
        this.binding.f.setOnClickListener(new c2(this, r4));     // Catch: Exception -> L11
        ImGameCardInfo r5 = this.mGameCardInfo;     // Catch: Exception -> L11
        if (r5 == null) goto L17;
        CircleImageView r2 = this.binding.c.getCircleImageView();     // Catch: Exception -> L11
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mFriendPortrait.circleImageView");     // Catch: Exception -> L11
        String r3 = r5.mFriendPortraitUrl;     // Catch: Exception -> L11
        int r6 = UserInfoKS.MALE;     // Catch: Exception -> L11
        showPortrait(r2, r3, r6);     // Catch: Exception -> L11
        CircleImageView r7 = this.binding.g.getCircleImageView();     // Catch: Exception -> L11
        Intrinsics.checkNotNullExpressionValue(r7, "binding.mMyPortrait.circleImageView");     // Catch: Exception -> L11
        showPortrait(r7, r5.mPortraitUrl, r6);     // Catch: Exception -> L11
        this.binding.d.setText(String.valueOf(r5.mFriendScore));     // Catch: Exception -> L11
        this.binding.h.setText(String.valueOf(r5.mMyScore));     // Catch: Exception -> L11
        return;
    L17:
        return;
    L11:
        e = move-exception;
        e.printStackTrace();
        return;
    L16:
        return;
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }

    protected final void setMGameCardInfo(@Nullable ImGameCardInfo r1) {
        this.mGameCardInfo = r1;
    }
}
