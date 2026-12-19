package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ChatMtOpenMaskHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final com.yy.im.databinding.k binding;

    @NotNull
    private final com.yy.hiyo.mvp.base.h mvpContext;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatMtOpenMaskHolder$a$a, reason: collision with other inner class name */
        public static final class C2594a extends BaseItemBinder<com.yy.im.model.a, ChatMtOpenMaskHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2594a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChatMtOpenMaskHolder q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                com.yy.im.databinding.k r5 = com.yy.im.databinding.k.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new ChatMtOpenMaskHolder(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, ChatMtOpenMaskHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2594a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatMtOpenMaskHolder(@NotNull com.yy.im.databinding.k r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super(r2.b(), r3);
        this.binding = r2;
        this.mvpContext = r3;
    }

    @NotNull
    public final com.yy.im.databinding.k getBinding() {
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
}
