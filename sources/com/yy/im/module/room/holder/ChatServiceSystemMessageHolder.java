package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ChatServiceSystemMessageHolder extends ChatBaseHolder implements View.OnLongClickListener {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private View root;

    @Nullable
    private YYTextView tvContent;

    @Nullable
    private YYTextView tvTime;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatServiceSystemMessageHolder$a$a, reason: collision with other inner class name */
        public static final class C2597a extends BaseItemBinder<com.yy.im.model.a, ChatServiceSystemMessageHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2597a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChatServiceSystemMessageHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.layout_item_im_chat_local_system, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(\n      …                        )");
                return new ChatServiceSystemMessageHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, ChatServiceSystemMessageHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2597a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatServiceSystemMessageHolder(@NotNull View r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super(r2, r3);
        View r4 = r2.findViewById(R.id.tv_content);
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYTextView");
        this.tvContent = (YYTextView) r4;
        View r5 = r2.findViewById(R.id.tv_time);
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYTextView");
        this.tvTime = (YYTextView) r5;
        this.root = r2.findViewById(R.id.rootView);
        YYTextView r6 = this.tvContent;
        if (r6 == null) goto L6;
        r6.setOnClickListener(new t1(this));
        return;
    }

    private static final void _init_$lambda$0(ChatServiceSystemMessageHolder r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).nO(r0.getData().a.getJumpUrl());
    }

    public static /* synthetic */ void s(ChatServiceSystemMessageHolder r0, View r1) {
        _init_$lambda$0(r0, r1);
    }

    @Nullable
    public final View getRoot() {
        return this.root;
    }

    @Nullable
    public final YYTextView getTvContent() {
        return this.tvContent;
    }

    @Nullable
    public final YYTextView getTvTime() {
        return this.tvTime;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(@Nullable View r1) {
        return false;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull com.yy.im.model.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        setFormatTimeInfo(this.tvTime, r4);
        YYTextView r0 = this.tvContent;
        Intrinsics.e(r0);
        com.yy.hiyo.im.g r1 = com.yy.hiyo.im.g.a;
        ImMessageDBBean r5 = r4.a;
        Intrinsics.checkNotNullExpressionValue(r5, "data.message");
        r0.setText(r1.a(r5));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }

    public final void setRoot(@Nullable View r1) {
        this.root = r1;
    }

    public final void setTvContent(@Nullable YYTextView r1) {
        this.tvContent = r1;
    }

    public final void setTvTime(@Nullable YYTextView r1) {
        this.tvTime = r1;
    }
}
