package com.yy.im.module.room.holder;

import android.app.Activity;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.DontProguardClass;
import com.yy.webservice.WebEnvSettings;
import com.yy.weight.span.ChainSpan;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ChatReportMessageHolder extends ChatBaseHolder {
    private final View background;
    private YYView divideLine;
    private YYView divider;
    private YYTextView feedbackCauseContent;
    private YYTextView feedbackContent;
    private YYTextView feedbackDateContent;
    private YYImageView feedbackImg;
    private YYTextView feedbackModulValue;
    private YYTextView feedbackPersionName;
    private YYTextView feedbackPunishValue;
    private YYTextView feedbackReasonValue;
    private YYTextView feedbackType;
    private YYTextView feedbackWraming;
    private ConstraintLayout imFeedbackBtn;
    private YYTextView tvApply;
    private YYTextView tvRule;
    private YYTextView tvTime;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatReportMessageHolder> {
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
        protected ChatReportMessageHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatReportMessageHolder(r4.inflate(R.layout.layout_item_im_new_report, r5, false), this.b);
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ ImMessageDBBean a;
        final /* synthetic */ ChatReportMessageHolder b;

        b(ChatReportMessageHolder r1, ImMessageDBBean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            if (this.b.getEventCallback() == null) goto L6;
            this.b.getEventCallback().L((Activity) this.b.getContext(), 3, this.a.getSerial());
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ ChatReportMessageHolder a;

        c(ChatReportMessageHolder r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            WebEnvSettings r3 = new WebEnvSettings();
            r3.url = UriProvider.T0("IMMessage");
            ((com.yy.appbase.service.h0) ServiceManagerProxy.getService(com.yy.appbase.service.h0.class)).loadUrl(r3);
            ChatReportMessageHolder.access$000(this.a);
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ String a;
        final /* synthetic */ ChatReportMessageHolder b;

        d(ChatReportMessageHolder r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            ((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).nO(this.a);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60006377").p("function_id", "violation_details_click"));
        }
    }

    public ChatReportMessageHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.tvTime = (YYTextView) r1.findViewById(R.id.tv_time);
        this.background = r1.findViewById(R.id.feedback_ll);
        this.feedbackContent = (YYTextView) r1.findViewById(R.id.feedback_content);
        this.feedbackType = (YYTextView) r1.findViewById(R.id.feedback_type);
        this.feedbackPersionName = (YYTextView) r1.findViewById(R.id.feedback_persion_name);
        this.feedbackCauseContent = (YYTextView) r1.findViewById(R.id.feedback_cause_content);
        this.feedbackDateContent = (YYTextView) r1.findViewById(R.id.feedback_date_content);
        this.divider = (YYView) r1.findViewById(R.id.divider_line);
        this.feedbackWraming = (YYTextView) r1.findViewById(R.id.feedback_warming);
        this.feedbackImg = (YYImageView) r1.findViewById(R.id.feedback_img);
        this.tvApply = (YYTextView) r1.findViewById(R.id.tv_report_apply);
        this.divideLine = (YYView) r1.findViewById(R.id.divider_line1);
        this.tvRule = (YYTextView) r1.findViewById(R.id.tv_report_rule);
        this.feedbackModulValue = (YYTextView) r1.findViewById(R.id.feedback_module_value);
        this.feedbackReasonValue = (YYTextView) r1.findViewById(R.id.feedback_reason_value);
        this.feedbackPunishValue = (YYTextView) r1.findViewById(R.id.feedback_punish_value);
        this.imFeedbackBtn = (ConstraintLayout) r1.findViewById(R.id.im_feedback_btn);
        r1.findViewById(R.id.feedback_ll_container).setBackgroundResource(R.drawable.dialog_background_new);
    }

    static /* synthetic */ void access$000(ChatReportMessageHolder r0) {
        r0.itemClickEventReport();
    }

    private void exposureEventReport() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60006377").p("function_id", "rules_im_entry_show"));
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatReportMessageHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    private void itemClickEventReport() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60006377").p("function_id", "rules_im_entry_click"));
    }

    private static /* synthetic */ void lambda$updateText$0(YYTextView r0, Spannable r1) {
        r0.setText(r1);
    }

    public static /* synthetic */ void s(YYTextView r0, Spannable r1) {
        lambda$updateText$0(r0, r1);
    }

    private void setRuleBtn(ImMessageDBBean r3) {
        String r4 = r3.getReserve1();
        if (TextUtils.isEmpty(r4) == false) goto L5;
        this.tvRule.setText(com.yy.base.utils.x0.k(R.string.im_feedback_rule));
        this.tvRule.setOnClickListener(new c(this));
        exposureEventReport();
        return;
    L5:
        this.tvRule.setText(com.yy.base.utils.x0.k(R.string.im_feedback_illegal_detail));
        this.tvRule.setOnClickListener(new d(this, r4));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60006377").p("function_id", "violation_details_show"));
    }

    private void updateText(final YYTextView r6, String r7, String r8) {
        ChainSpan.L().w(r7 + ":", new Object[]{com.yy.weight.span.f.d().c(com.yy.base.utils.i.e("#0b0505")).b()}).d().d().w(r8, new Object[]{com.yy.weight.span.f.d().c(com.yy.base.utils.i.e("#999999")).b()}).y(new q1(r6)).build();
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r12) {
        super.setData(r12);
        setFormatTimeInfo(this.tvTime, r12);
        ImMessageDBBean r13 = r12.a;
        if (r13 != null) goto L5;
    L46:
        com.yy.base.logger.m.d("ChatReportMessageHolder", "updateItem message is null", new Object[0]);
        return;
    L5:
        if (r13.getReportTitle() == null) goto L46;
        if (r13.getReportContent() == null) goto L46;
        com.yy.base.utils.d r1 = com.yy.base.utils.d.a;
        String r2 = r1.d(r13.getSendTime(), "yyyyMMdd");
        int r4 = 8;
        this.feedbackPunishValue.setVisibility(8);
        if (r13.getMsgType() != 10) goto L33;
        this.feedbackImg.setImageResource(R.drawable.img_reported);
        if (TextUtils.isEmpty(r13.getReportNote()) == true) goto L14;
        this.feedbackPunishValue.setVisibility(0);
        updateText(this.feedbackPunishValue, com.yy.base.utils.x0.k(R.string.tips_im_punish_result), r13.getReportNote());
    L16:
        if (TextUtils.isEmpty(r13.getRoomeId()) == true) goto L18;
        this.feedbackWraming.setVisibility(0);
        this.feedbackWraming.setText(r13.getRoomeId());
    L19:
        YYTextView r3 = this.tvApply;
        if (com.yy.base.utils.r.e(r13.getSerial()) == false) goto L22;
        int r5 = 8;
    L23:
        r3.setVisibility(r5);
        YYView r6 = this.divideLine;
        if (com.yy.base.utils.r.e(r13.getSerial()) == false) goto L26;
        int r7 = 8;
    L27:
        r6.setVisibility(r7);
        this.divider.setVisibility(0);
        this.feedbackModulValue.setVisibility(0);
        updateText(this.feedbackModulValue, com.yy.base.utils.x0.k(R.string.im_feedback_module), r13.getAgainstSource());
        this.feedbackPersionName.setVisibility(8);
        YYTextView r8 = this.feedbackReasonValue;
        if (com.yy.base.utils.r.e(r13.getAgainstDesc()) == true) goto L31;
        r4 = 0;
    L31:
        r8.setVisibility(r4);
        updateText(this.feedbackCauseContent, com.yy.base.utils.x0.k(R.string.short_tips_against_content), r13.getReportReason());
        updateText(this.feedbackDateContent, com.yy.base.utils.x0.k(R.string.short_tips_date), r2);
        updateText(this.feedbackReasonValue, com.yy.base.utils.x0.k(R.string.im_feedback_reason), r13.getAgainstDesc());
        this.feedbackContent.setText(r13.getReportContent());
        this.feedbackType.setText(r13.getReportTitle());
        this.imFeedbackBtn.setVisibility(0);
        setRuleBtn(r13);
        this.tvApply.setOnClickListener(new b(this, r13));
        return;
    L26:
        r7 = 0;
        goto L27
    L22:
        r5 = 0;
        goto L23
    L18:
        this.feedbackWraming.setVisibility(8);
        goto L19
    L14:
        this.feedbackPunishValue.setVisibility(8);
        goto L16
    L33:
        if (r13.getMsgType() != 28) goto L43;
        this.imFeedbackBtn.setVisibility(8);
        this.feedbackImg.setImageResource(R.drawable.icon_warning_face);
        this.feedbackContent.setText(r13.getReserve1());
        this.feedbackType.setText(com.yy.base.utils.x0.k(R.string.short_tips_recharge_detected));
        this.feedbackWraming.setVisibility(8);
        this.divider.setVisibility(4);
        this.feedbackPersionName.setVisibility(8);
        this.feedbackDateContent.setVisibility(8);
        if (r13.getReportTime() == 0) goto L40;
        String r0 = r1.d(r13.getReportTime() * 1000, "yyyyMMdd HHmmss");
        if (r13.getReportTime() != (-1)) goto L39;
        r0 = com.yy.base.utils.x0.k(R.string.short_tips_banned);
    L39:
        updateText(this.feedbackCauseContent, com.yy.base.utils.x0.k(R.string.short_tips_unseal_time), r0);
    L41:
        this.background.setBackgroundColor(com.yy.base.utils.x0.b(R.color.color_7950c8));
        this.feedbackModulValue.setVisibility(8);
        this.feedbackReasonValue.setVisibility(8);
        return;
    L40:
        updateText(this.feedbackCauseContent, com.yy.base.utils.x0.k(R.string.short_tips_date), r2);
        goto L41
    L43:
        if (r13.getMsgType() != 8) goto L50;
        this.imFeedbackBtn.setVisibility(8);
        this.feedbackImg.setImageResource(R.drawable.img_report_success);
        this.feedbackWraming.setVisibility(8);
        this.divider.setVisibility(4);
        this.feedbackModulValue.setVisibility(8);
        this.feedbackReasonValue.setVisibility(8);
        updateText(this.feedbackPersionName, com.yy.base.utils.x0.k(R.string.short_tips_id), r13.getReportNick());
        this.feedbackContent.setText(r13.getReportContent());
        this.feedbackType.setText(r13.getReportTitle());
        updateText(this.feedbackCauseContent, com.yy.base.utils.x0.k(R.string.short_tips_cause), r13.getReportReason());
        updateText(this.feedbackDateContent, com.yy.base.utils.x0.k(R.string.short_tips_date), r2);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
