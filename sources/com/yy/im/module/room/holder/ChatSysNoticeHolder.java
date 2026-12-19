package com.yy.im.module.room.holder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ChatSysNoticeHolder extends ChatBaseHolder {
    private RecycleImageView ivImage;
    private Runnable showReportTask;
    private YYTextView tvBtnTips;
    private YYTextView tvContent;
    private YYTextView tvTime;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatSysNoticeHolder> {
        final /* synthetic */ com.yy.hiyo.mvp.base.h b;

        a(com.yy.hiyo.mvp.base.h r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return q(r1, r2);
        }

        @NonNull
        protected ChatSysNoticeHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatSysNoticeHolder(r4.inflate(R.layout.layout_item_im_sys_notice, r5, false), this.b);
        }
    }

    public ChatSysNoticeHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.showReportTask = new v1(this);
        this.tvContent = (YYTextView) r1.findViewById(R.id.tv_content);
        this.tvTime = (YYTextView) r1.findViewById(R.id.tv_time);
        this.ivImage = (RecycleImageView) r1.findViewById(R.id.iv_img);
        this.tvBtnTips = (YYTextView) r1.findViewById(R.id.tv_tips);
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatSysNoticeHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    private /* synthetic */ void lambda$new$0() {
        if (getData() == null) goto L6;
        com.yy.im.module.room.utils.f.a.c("IM_message_show", getData().a.getJumpUrl(), "1".equals(getData().a.getReserve5()));
        return;
    }

    public static /* synthetic */ void s(ChatSysNoticeHolder r0) {
        r0.lambda$new$0();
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

    public void setData(com.yy.im.model.a r7) {
        super.setData(r7);
        setFormatTimeInfo(this.tvTime, r7);
        if (r7.a.getMsgType() != 21) goto L11;
        com.yy.base.imageloader.g.Z(R.drawable.quiz_offical_wecome_bg, this.ivImage, com.yy.base.imageloader.d.a());
        if (TextUtils.isEmpty(r7.a.getJumpUrl()) == true) goto L13;
        String[] r0 = r7.a.getJumpUrl().split(",");
        if (r0 == null) goto L13;
        if (r0.length != 3) goto L13;
        String r1 = r0[0];
        String r2 = r0[1];
        String r3 = r0[2];
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028337").p("function_id", "ent_show").p("ent_id", "3").p("topic_id", r1).p("topic_type", r2).p("record_id", r3));
    L13:
        if (com.yy.base.utils.r.e(r7.a.getOfficeTxtButton()) == true) goto L15;
        String r4 = r7.a.getOfficeTxtButton();
    L16:
        this.tvBtnTips.setText(r4);
        this.tvContent.setText(r7.a.getContent());
        return;
    L15:
        r4 = com.yy.base.utils.x0.k(R.string.im_offical_view_more);
        goto L16
    L11:
        com.yy.base.imageloader.g.S(this.ivImage, r7.a.getImageUrl(), R.drawable.bg_official_sys_notice_loading, R.drawable.bg_official_sys_notice_loading);
        goto L13
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
