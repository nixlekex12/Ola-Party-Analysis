package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.weight.image.RoundConerImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ChatCpGuideHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private com.yy.im.model.a chatMessageData;

    @NotNull
    private final kotlin.j imgLeft$delegate;

    @NotNull
    private final kotlin.j tvContent$delegate;

    @NotNull
    private final kotlin.j tvJump$delegate;

    @NotNull
    private final kotlin.j tvTittle$delegate;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatCpGuideHolder$a$a, reason: collision with other inner class name */
        public static final class C2574a extends BaseItemBinder<com.yy.im.model.a, ChatCpGuideHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2574a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChatCpGuideHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.im_layout_cp_guide, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(\n      …                        )");
                return new ChatCpGuideHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, ChatCpGuideHolder> a(@Nullable com.yy.hiyo.mvp.base.h r2) {
            return new C2574a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatCpGuideHolder(@NotNull final View r2, @Nullable com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, r3);
        this.tvTittle$delegate = kotlin.k.b(new ChatCpGuideHolder$tvTittle$2(r2));
        this.imgLeft$delegate = kotlin.k.b(new ChatCpGuideHolder$imgLeft$2(r2));
        this.tvContent$delegate = kotlin.k.b(new ChatCpGuideHolder$tvContent$2(r2));
        this.tvJump$delegate = kotlin.k.b(new ChatCpGuideHolder$tvJump$2(r2));
        getTvJump().setOnClickListener(new y(this));
        FontUtils.d(getTvTittle(), FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
        FontUtils.d(getTvJump(), FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        FontUtils.d(getTvContent(), FontUtils.b(FontUtils.FontType.ROBOTO_REGULAR));
    }

    private static final void _init_$lambda$0(ChatCpGuideHolder r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.im.module.room.refactor.a r2 = r0.getEventCallback();
        if (r2 == null) goto L6;
        r2.j();
        return;
    }

    private final RoundConerImageView getImgLeft() {
        return (RoundConerImageView) this.imgLeft$delegate.getValue();
    }

    private final YYTextView getTvContent() {
        return (YYTextView) this.tvContent$delegate.getValue();
    }

    private final YYTextView getTvJump() {
        return (YYTextView) this.tvJump$delegate.getValue();
    }

    private final YYTextView getTvTittle() {
        return (YYTextView) this.tvTittle$delegate.getValue();
    }

    public static /* synthetic */ boolean s(ChatCpGuideHolder r0, View r1) {
        return setData$lambda$1(r0, r1);
    }

    private static final boolean setData$lambda$1(ChatCpGuideHolder r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if ((r3.getTag(R.id.chat_message_data) instanceof com.yy.im.model.a) == false) goto L8;
        com.yy.im.module.room.refactor.a r4 = r2.getEventCallback();
        if (r4 == null) goto L7;
        Object r0 = r3.getTag(R.id.chat_message_data);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.im.model.ChatMessageData");
        r4.m((com.yy.im.model.a) r0, r3);
    L7:
        return true;
    L8:
        return false;
    }

    public static /* synthetic */ void t(ChatCpGuideHolder r0, View r1) {
        _init_$lambda$0(r0, r1);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull com.yy.im.model.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.chatMessageData = r4;
        this.itemView.setTag(R.id.chat_message_data, r4);
        this.itemView.setOnLongClickListener(new x(this));
        YYTextView r0 = getTvJump();
        com.yy.im.model.a r1 = this.chatMessageData;
        String r2 = "";
        if (r1 == null) goto L9;
        ImMessageDBBean r3 = r1.a;
        if (r3 == null) goto L9;
        String r5 = r3.getReserve2();
        if (r5 == null) goto L9;
    L10:
        r0.setText(r5);
        YYTextView r6 = getTvTittle();
        ImMessageDBBean r7 = r4.a;
        if (r7 == null) goto L15;
        String r8 = r7.getReserve1();
        if (r8 == null) goto L15;
    L16:
        r6.setText(r8);
        YYTextView r9 = getTvContent();
        ImMessageDBBean r10 = r4.a;
        if (r10 == null) goto L21;
        String r11 = r10.getContent();
        if (r11 == null) goto L21;
        r2 = r11;
    L21:
        r9.setText(r2);
        ImMessageDBBean r12 = r4.a;
        if (r12 == null) goto L25;
        com.yy.base.imageloader.g.R(getImgLeft(), r12.getImageUrl(), R.drawable.icon_default_photo);
        return;
    L25:
        return;
    L15:
        r8 = "";
    L9:
        r5 = "";
        goto L10
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
