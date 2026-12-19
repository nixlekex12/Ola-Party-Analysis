package com.yy.im.module.room.holder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class GameSendResultHolder extends BaseGameResultHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final com.yy.im.databinding.e0 binding;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.GameSendResultHolder$a$a, reason: collision with other inner class name */
        public static final class C2612a extends BaseItemBinder<com.yy.im.model.a, GameSendResultHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2612a(com.yy.hiyo.mvp.base.h r1) {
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
            protected GameSendResultHolder q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                com.yy.im.databinding.e0 r4 = com.yy.im.databinding.e0.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                return new GameSendResultHolder(r4, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final BaseItemBinder<com.yy.im.model.a, GameSendResultHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2612a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public GameSendResultHolder(@NotNull com.yy.im.databinding.e0 r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "iMvpContext");
        super(r2.b(), r3);
        this.binding = r2;
        YYTextView r4 = r2.g;
        if (r4 == null) goto L6;
        r4.setBackgroundResource(com.yy.im.l.a.d());
        return;
    }

    @NotNull
    public final com.yy.im.databinding.e0 getBinding() {
        return this.binding;
    }

    @Override // com.yy.im.module.room.holder.BaseGameResultHolder, com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.im.module.room.holder.BaseGameResultHolder
    public void setData(@NotNull com.yy.im.model.a r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        this.binding.b.setTag(R.id.chat_message_data, null);
        this.binding.b.setOnLongClickListener(null);
        this.binding.h.setVisibility(8);
        if (r5.a.getStatus() != 1) goto L6;
        this.binding.c.setVisibility(0);
        this.binding.d.setVisibility(8);
        return;
    L6:
        if (r5.a.getStatus() != 2) goto L8;
        this.binding.d.setVisibility(0);
        this.binding.c.setVisibility(8);
        return;
    L8:
        this.binding.d.setVisibility(8);
        this.binding.c.setVisibility(8);
        if (r5.a.getStatus() == 3) goto L11;
        return;
    L11:
        if (TextUtils.isEmpty(r5.a.getViolatingMsg()) == true) goto L17;
        this.binding.c.setVisibility(0);
        this.binding.h.setVisibility(0);
        this.binding.h.setText(r5.a.getViolatingMsg());
        return;
    }

    @Override // com.yy.im.module.room.holder.BaseGameResultHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
