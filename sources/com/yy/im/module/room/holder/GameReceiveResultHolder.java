package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class GameReceiveResultHolder extends BaseGameResultHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final com.yy.im.databinding.d0 binding;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.GameReceiveResultHolder$a$a, reason: collision with other inner class name */
        public static final class C2609a extends BaseItemBinder<com.yy.im.model.a, GameReceiveResultHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2609a(com.yy.hiyo.mvp.base.h r1) {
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
            protected GameReceiveResultHolder q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.im.databinding.d0 r5 = com.yy.im.databinding.d0.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new GameReceiveResultHolder(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final BaseItemBinder<com.yy.im.model.a, GameReceiveResultHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2609a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public GameReceiveResultHolder(@NotNull com.yy.im.databinding.d0 r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "baseRecyclerAdapter");
        super(r2.b(), r3);
        this.binding = r2;
        YYTextView r4 = r2.f;
        if (r4 == null) goto L6;
        r4.setBackgroundResource(com.yy.im.l.a.c());
        return;
    }

    public static /* synthetic */ void s(GameReceiveResultHolder r0, ImMessageDBBean r1, View r2) {
        setData$lambda$2$lambda$1$lambda$0(r0, r1, r2);
    }

    private static final void setData$lambda$2$lambda$1$lambda$0(GameReceiveResultHolder r1, ImMessageDBBean r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$it");
        com.yy.im.module.room.refactor.a r4 = r1.getEventCallback();
        if (r4 == null) goto L6;
        r4.D(r2.getUid(), 8);
        return;
    }

    @NotNull
    public final com.yy.im.databinding.d0 getBinding() {
        return this.binding;
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public final void onOtherHeadFrameTypeUpdate(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        if (this.binding.c == null) goto L6;
        com.yy.base.event.kvo.e r5 = r4.t();
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.appbase.kvo.HeadFrameType");
        int r6 = (int) ((HeadFrameType) r5).headFrameType;
        this.binding.c.setHeadFrame(((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).JD(r6));
        return;
    }

    @Override // com.yy.im.module.room.holder.BaseGameResultHolder, com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.im.module.room.holder.BaseGameResultHolder
    public void setData(@NotNull com.yy.im.model.a r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        final ImMessageDBBean r0 = r5.a;
        if (r0 == null) goto L5;
        this.binding.c.setOnClickListener(new a2(this, r0));
        showAvatar(this.binding.c.getCircleImageView(), getUserInfo(r0.getUid()));
    L5:
        HeadFrameType r1 = getOtherHeadFrameType();
        if (r1 == null) goto L8;
        com.yy.base.event.kvo.a.a(r1, this, "onOtherHeadFrameTypeUpdate");
    L8:
        this.binding.b.setTag(R.id.chat_message_data, null);
        this.binding.c.setTag(R.id.chat_message_data, r5);
    }

    @Override // com.yy.im.module.room.holder.BaseGameResultHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
