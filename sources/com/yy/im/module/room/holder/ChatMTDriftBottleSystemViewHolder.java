package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ChatMTDriftBottleSystemViewHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final com.yy.im.databinding.i binding;

    @NotNull
    private final com.yy.hiyo.mvp.base.h mvpContext;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatMTDriftBottleSystemViewHolder$a$a, reason: collision with other inner class name */
        public static final class C2591a extends BaseItemBinder<com.yy.im.model.a, ChatMTDriftBottleSystemViewHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2591a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChatMTDriftBottleSystemViewHolder q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.im.databinding.i r5 = com.yy.im.databinding.i.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(\n               …                        )");
                return new ChatMTDriftBottleSystemViewHolder(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final BaseItemBinder<com.yy.im.model.a, ChatMTDriftBottleSystemViewHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2591a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatMTDriftBottleSystemViewHolder(@NotNull com.yy.im.databinding.i r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super(r2.b(), r3);
        this.binding = r2;
        this.mvpContext = r3;
    }

    @NotNull
    public final com.yy.im.databinding.i getBinding() {
        return this.binding;
    }

    @NotNull
    public final com.yy.hiyo.mvp.base.h getMvpContext() {
        return this.mvpContext;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull com.yy.im.model.a r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        if (r5.a.isSameCity() == false) goto L9;
        this.binding.b().setVisibility(8);
        YYConstraintLayout r0 = this.binding.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        ViewGroup.LayoutParams r2 = r0.getLayoutParams();
        if (r2 == null) goto L8;
        int r1 = 1;
    L12:
        r2.height = r1;
        r0.setLayoutParams(r2);
        YYTextView r3 = this.binding.c;
        ImMessageDBBean r6 = r5.a;
        if (r6 == null) goto L17;
        String r7 = r6.getContent();
        if (r7 == null) goto L17;
    L18:
        r3.setText(r7);
        return;
    L17:
        r7 = "";
        goto L18
    L8:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    L9:
        this.binding.b().setVisibility(0);
        r0 = this.binding.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        r2 = r0.getLayoutParams();
        if (r2 == null) goto L21;
        r1 = -2;
        goto L12
    L21:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
