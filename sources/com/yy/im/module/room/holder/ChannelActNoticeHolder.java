package com.yy.im.module.room.holder;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.cactivity.base.view.ActStatusView;
import com.yy.im.ui.widget.ImTimeTextView;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
@SourceDebugExtension
public final class ChannelActNoticeHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final com.yy.im.databinding.c0 binding;

    @NotNull
    private final RecycleImageView ivImage;

    @NotNull
    private final Runnable showReportTask;

    @NotNull
    private final YYTextView tvBtnTips;

    @NotNull
    private final YYTextView tvContent;

    @NotNull
    private final YYTextView tvTime;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChannelActNoticeHolder$a$a, reason: collision with other inner class name */
        public static final class C2568a extends BaseItemBinder<com.yy.im.model.a, ChannelActNoticeHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2568a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChannelActNoticeHolder q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                com.yy.im.databinding.c0 r4 = com.yy.im.databinding.c0.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                return new ChannelActNoticeHolder(r4, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, ChannelActNoticeHolder> a(@Nullable com.yy.hiyo.mvp.base.h r2) {
            return new C2568a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChannelActNoticeHolder(@NotNull com.yy.im.databinding.c0 r2, @Nullable com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b(), r3);
        this.binding = r2;
        YYTextView r4 = r2.h;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.tvContent");
        this.tvContent = r4;
        ImTimeTextView r5 = r2.j;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvTime");
        this.tvTime = r5;
        RoundImageView r6 = r2.f;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.ivCover");
        this.ivImage = r6;
        YYTextView r7 = r2.k;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.tvTips");
        this.tvBtnTips = r7;
        this.showReportTask = new m(this);
    }

    private final String getActId(String r3) {
        String r4 = Uri.parse(r3).getQueryParameter("act_id");     // Catch: Exception -> L8
        if (r4 != null) goto L7;
        return "";
    L7:
        return r4;
    L12:
        return "";
    }

    private final boolean isReceiveActivityAwardMsg(com.yy.im.model.a r5) {
        if (Intrinsics.c(r5.a.getReserve5(), "1") == false) goto L9;
        String r6 = r5.a.getJumpUrl();
        if (r6 != null) goto L8;
        r6 = "";
    L8:
        return kotlin.text.h.U(r6, "receiveActivityAward", false, 2, null);
    L9:
        return false;
    }

    public static /* synthetic */ void s(ChannelActNoticeHolder r0) {
        showReportTask$lambda$0(r0);
    }

    private static final void showReportTask$lambda$0(ChannelActNoticeHolder r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.getData() == null) goto L8;
        com.yy.im.module.room.utils.f r0 = com.yy.im.module.room.utils.f.a;
        String r1 = r5.getData().a.getJumpUrl();
        Intrinsics.checkNotNullExpressionValue(r1, "data.message.jumpUrl");
        r0.c("IM_message_show", r1, Intrinsics.c(r5.getData().a.getReserve5(), "1"));
        com.yy.im.model.a r2 = r5.getData();
        Intrinsics.checkNotNullExpressionValue(r2, RemoteMessageConst.DATA);
        if (r5.isReceiveActivityAwardMsg(r2) == false) goto L9;
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d("60129410").p("function_id", "im_activity_award_receive_icon_show");
        String r4 = r5.getData().a.getJumpUrl();
        Intrinsics.checkNotNullExpressionValue(r4, "data.message.jumpUrl");
        com.yy.yylite.commonbase.hiido.i.O(r3.p("act_id", r5.getActId(r4)));
        return;
    L9:
        return;
    }

    private final void updateStartTime() {
        String r0 = getData().a.getReserve2();
        if (com.yy.base.utils.p1.E(r0) == false) goto L5;
    L8:
        YYView r1 = this.binding.c;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.bottomMask");
        com.yy.weight.extensions.k.E(r1);
        ActStatusView r2 = this.binding.g;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.statusView");
        com.yy.weight.extensions.k.E(r2);
        return;
    L5:
        if (com.yy.base.utils.p1.P(r0) == 0) goto L8;
        YYView r3 = this.binding.c;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.bottomMask");
        com.yy.weight.extensions.k.Y(r3);
        ActStatusView r4 = this.binding.g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.statusView");
        com.yy.weight.extensions.k.Y(r4);
        long r5 = com.yy.base.utils.p1.P(r0);
        this.binding.g.r3(ActStatus.ACT_STATUS_NONE.getValue(), r5);
    }

    private final void updateTheme() {
        String r0 = getData().a.getReserve1();
        if (com.yy.base.utils.p1.E(r0) == false) goto L5;
        YYTextView r1 = this.binding.i;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tvTheme");
        com.yy.weight.extensions.k.E(r1);
        return;
    L5:
        com.yy.hiyo.cactivity.base.service.e r2 = ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).Q();
        Intrinsics.checkNotNullExpressionValue(r0, "themeId");
        r2.a(r0, new AnonymousClass1(this));
    }

    @NotNull
    public final com.yy.im.databinding.c0 getBinding() {
        return this.binding;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder
    protected void onItemClick(@NotNull com.yy.im.model.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.onItemClick(r4);
        if (isReceiveActivityAwardMsg(r4) == false) goto L6;
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60129410").p("function_id", "im_activity_award_receive_icon_click");
        String r5 = r4.a.getJumpUrl();
        Intrinsics.checkNotNullExpressionValue(r5, "data.message.jumpUrl");
        com.yy.yylite.commonbase.hiido.i.O(r0.p("act_id", getActId(r5)));
        return;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        com.yy.base.taskexecutor.u.X(this.showReportTask, 500);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        com.yy.base.taskexecutor.u.Z(this.showReportTask);
    }

    public void setData(@NotNull com.yy.im.model.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        setFormatTimeInfo(this.tvTime, r4);
        com.yy.base.imageloader.g.S(this.ivImage, r4.a.getImageUrl(), R.drawable.bg_official_sys_notice_loading, R.drawable.bg_official_sys_notice_loading);
        this.tvContent.setText(r4.a.getContent());
        updateTheme();
        updateStartTime();
        String r5 = r4.a.getOfficeTxtButton();
        if (r5 != null) goto L6;
        r5 = "";
    L6:
        if (r5.length() != 0) goto L8;
        boolean r0 = true;
    L9:
        if (r0 == false) goto L11;
        r5 = com.yy.base.utils.x0.k(R.string.im_offical_view_more);
    L11:
        this.tvBtnTips.setText(r5);
        return;
    L8:
        r0 = false;
        goto L9
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
