package com.yy.im.module.room.holder;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.ToastUtils;
import java.util.Currency;
import java.util.Locale;
import kotlin.Unit;

/* JADX INFO: loaded from: classes9.dex */
public class ChatRechargeResultHolder extends ChatBaseHolder {
    private static String TAG = "ChatRechargeResultHolder";
    com.yy.im.model.a data;
    private String gpOrderIdText;
    private YYTextView mConvertTv;
    private YYView mGiftBagDivide;
    private String mOrderId;
    private String mOrderTime;
    private String mPayStatus;
    private YYTextView mTvFeedback;
    private YYTextView mTvGoods;
    private YYTextView mTvGpOrderId;
    private YYTextView mTvOrderId;
    private YYTextView mTvOrderStatus;
    private YYTextView mTvOrderTime;
    private YYTextView mTvOrderType;
    private YYTextView mTvPayAgain;
    private YYTextView mTvPayStatus;
    private YYTextView mTvRechargeNumber;
    private String price;

    class a implements View.OnClickListener {
        final /* synthetic */ ChatRechargeResultHolder a;

        a(ChatRechargeResultHolder r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r6) {
            StringBuffer r0 = new StringBuffer();
            r0.append(com.yy.base.utils.x0.k(R.string.short_tip_order_id) + ": ");
            if (com.yy.base.utils.p1.E(ChatRechargeResultHolder.access$000(this.a)) == false) goto L5;
            String r1 = ChatRechargeResultHolder.access$100(this.a);
        L6:
            r0.append(r1);
            r0.append(com.yy.base.utils.x0.k(R.string.short_tip_order_state) + ": ");
            r0.append(ChatRechargeResultHolder.access$200(this.a) + "\n");
            r0.append(com.yy.base.utils.x0.k(R.string.short_tip_payment_amount) + ": ");
            r0.append(ChatRechargeResultHolder.access$300(this.a) + "\n");
            r0.append(com.yy.base.utils.x0.k(R.string.short_tip_order_time) + ": ");
            r0.append(ChatRechargeResultHolder.access$400(this.a));
            String r2 = r0.toString();
            if (com.yy.base.utils.p1.E(ChatRechargeResultHolder.access$000(this.a)) == false) goto L9;
            String r3 = ChatRechargeResultHolder.access$100(this.a);
        L10:
            com.yy.im.module.room.utils.c.e(r6, r2, r3);
            return;
        L9:
            r3 = ChatRechargeResultHolder.access$000(this.a);
            goto L10
        L5:
            r1 = ChatRechargeResultHolder.access$000(this.a) + "\n";
            goto L6
        }
    }

    class b extends BaseItemBinder<com.yy.im.model.a, ChatRechargeResultHolder> {
        final /* synthetic */ com.yy.hiyo.mvp.base.h b;

        b(com.yy.hiyo.mvp.base.h r1) {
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
        protected ChatRechargeResultHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatRechargeResultHolder(r4.inflate(R.layout.item_recharge_result_msg, r5, false), this.b);
        }
    }

    static {
    }

    public ChatRechargeResultHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.mTvPayStatus = (YYTextView) r1.findViewById(R.id.tv_pay_result);
        this.mTvRechargeNumber = (YYTextView) r1.findViewById(R.id.tv_recharge_number);
        this.mTvOrderType = (YYTextView) r1.findViewById(R.id.tv_order_type);
        this.mTvOrderId = (YYTextView) r1.findViewById(R.id.tv_order_id);
        this.mTvGpOrderId = (YYTextView) r1.findViewById(R.id.tv_gp_order_id);
        this.mTvOrderTime = (YYTextView) r1.findViewById(R.id.tv_time);
        this.mTvFeedback = (YYTextView) r1.findViewById(R.id.tv_feedback);
        this.mTvOrderStatus = (YYTextView) r1.findViewById(R.id.tv_order_status);
        this.mTvGoods = (YYTextView) r1.findViewById(R.id.tv_goods);
        this.mTvPayAgain = (YYTextView) r1.findViewById(R.id.tv_pay_again);
        this.mGiftBagDivide = (YYView) r1.findViewById(R.id.gift_bag_divide);
        YYTextView r3 = (YYTextView) r1.findViewById(R.id.coverTv);
        this.mConvertTv = r3;
        r3.setOnClickListener(new m1(this));
        this.mTvPayAgain.setOnClickListener(new n1(this));
        this.mTvFeedback.setOnClickListener(new a(this));
        FontUtils.d(this.mTvRechargeNumber, FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
    }

    static /* synthetic */ String access$000(ChatRechargeResultHolder r0) {
        return r0.gpOrderIdText;
    }

    static /* synthetic */ String access$100(ChatRechargeResultHolder r0) {
        return r0.mOrderId;
    }

    static /* synthetic */ String access$200(ChatRechargeResultHolder r0) {
        return r0.mPayStatus;
    }

    static /* synthetic */ String access$300(ChatRechargeResultHolder r0) {
        return r0.price;
    }

    static /* synthetic */ String access$400(ChatRechargeResultHolder r0) {
        return r0.mOrderTime;
    }

    private void checkOrderState(String r3) {
        ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).f1(r3, new o1(this));
    }

    private void checkoutShowAmount() {
        com.yy.im.model.a r0 = this.data;
        if (r0 != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r0.a.getReserve1()) == false) goto L8;
    L11:
        YYTextView r1 = this.mTvRechargeNumber;
        int r2 = 0;
    L12:
        r1.setVisibility(r2);
        this.mTvOrderType.setVisibility(r2);
        return;
    L8:
        if (com.yy.base.utils.p1.J(this.data.a.getReserve1()) == true) goto L11;
        r1 = this.mTvRechargeNumber;
        r2 = 8;
        goto L12
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatRechargeResultHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new b(r1);
    }

    private String getOrderStatus(ImMessageDBBean r3) {
        if (r3.getReserveInt1() != 2) goto L7;
        return getOrderStatusService(r3);
    L7:
        return getOrderStatusLocal(r3);
    }

    private String getOrderStatusLocal(ImMessageDBBean r2) {
        if (2 != r2.getOrderState()) goto L7;
        int r3 = R.string.short_tips_msg_recharge_completed;
    L6:
        return com.yy.base.utils.x0.k(r3);
    L7:
        r3 = R.string.short_tip_recharge_result_wait;
        goto L6
    }

    private String getOrderStatusService(ImMessageDBBean r2) {
        if (1 != r2.getOrderState()) goto L7;
        int r3 = R.string.short_tips_msg_recharge_completed;
    L6:
        return com.yy.base.utils.x0.k(r3);
    L7:
        r3 = R.string.short_tip_recharge_result_wait;
        goto L6
    }

    private String getPayPaymentStateService(ImMessageDBBean r3) {
        if (3 != r3.getOrderState()) goto L8;
        int r4 = R.string.short_tip_recharge_result_wait;
    L6:
        return com.yy.base.utils.x0.k(r4);
    L8:
        if (2 != r3.getOrderState()) goto L10;
    L17:
        r4 = R.string.short_tip_recharge_result_fail;
        goto L6
    L10:
        if (4 == r3.getOrderState()) goto L17;
        if (1 != r3.getOrderState()) goto L15;
        r4 = R.string.short_tip_recharge_result_success;
        goto L6
    L15:
        return "";
    }

    private String getPaymentState(ImMessageDBBean r3) {
        if (r3.getReserveInt1() != 2) goto L7;
        return getPayPaymentStateService(r3);
    L7:
        return getPaymentStateLocal(r3);
    }

    private String getPaymentStateLocal(ImMessageDBBean r3) {
        if (1 != r3.getOrderState()) goto L8;
        int r4 = R.string.short_tip_recharge_result_wait;
    L6:
        return com.yy.base.utils.x0.k(r4);
    L8:
        if (12 != r3.getOrderState()) goto L11;
        r4 = R.string.short_tip_recharge_result_fail;
        goto L6
    L11:
        if (10 != r3.getOrderState()) goto L14;
        r4 = R.string.short_tip_recharge_result_cancel;
        goto L6
    L14:
        if (11 == r3.getOrderState()) goto L21;
        if (2 == r3.getOrderState()) goto L21;
        return "";
    L21:
        if (isPendingState(r3) == false) goto L23;
        r4 = R.string.im_pending_pay;
        goto L6
    L23:
        r4 = R.string.short_tip_recharge_result_success;
        goto L6
    }

    private boolean hadRetry(ImMessageDBBean r2) {
        if (com.yy.base.utils.p1.N(r2.getReserve1()) == 1) goto L7;
        return false;
    L7:
        return true;
    }

    private void handleBottom(ImMessageDBBean r4) {
        ConstraintLayout.LayoutParams r0 = (ConstraintLayout.LayoutParams) this.mTvGoods.getLayoutParams();
        r0.k = -1;
        ((ViewGroup.MarginLayoutParams) r0).bottomMargin = 0;
        if (r4.getReserveInt1() != 2) goto L5;
        handleBottomService(r4, r0);
        return;
    L5:
        handleBottomLocal(r4, r0);
    }

    private void handleBottomLocal(ImMessageDBBean r7, ConstraintLayout.LayoutParams r8) {
        int r0 = r7.getOrderState();
        if (r0 != 2) goto L5;
        setPayAgainGroup(8);
        setOrderStatusGroup(0);
        return;
    L5:
        if (r0 != 10) goto L7;
        com.yy.base.logger.m.l(TAG, "handleBottomLocal 33 VISIBLE %s, %s", new Object[]{r7.getOrderId(), this});
        setOptionBtnText(R.string.short_tips_msg_recharge_pay_again);
    L11:
        setOrderStatusGroup(8);
        return;
    L7:
        if (r0 == 12) goto L9;
        com.yy.base.logger.m.l(TAG, "handleBottomLocal 55 GONE %s, %s", new Object[]{r7.getOrderId(), this});
        setUpdateStateOption(r7);
        goto L11
    L9:
        com.yy.base.logger.m.l(TAG, "handleBottomLocal 44 GONE %s, %s", new Object[]{r7.getOrderId(), this});
        setPayAgainGroup(8);
        setOrderStatusGroup(8);
        r8.k = 0;
        ((ViewGroup.MarginLayoutParams) r8).bottomMargin = com.yy.base.utils.w0.d(18.0f);
    }

    private void handleBottomService(ImMessageDBBean r7, ConstraintLayout.LayoutParams r8) {
        int r0 = r7.getOrderState();
        if (r0 == 0) goto L10;
        if (r0 == 1) goto L9;
        if (r0 == 2) goto L10;
        if (r0 == 4) goto L10;
        com.yy.base.logger.m.l(TAG, "handleBottomLocal 22  GONE %s, %s", new Object[]{r7.getOrderId(), this});
        setUpdateStateOption(r7);
        setOrderStatusGroup(8);
        return;
    L9:
        setPayAgainGroup(8);
        setOrderStatusGroup(0);
        return;
    L10:
        com.yy.base.logger.m.l(TAG, "handleBottomLocal 11 GONE %s, %s", new Object[]{r7.getOrderId(), this});
        setPayAgainGroup(8);
        setOrderStatusGroup(8);
        r8.k = 0;
        ((ViewGroup.MarginLayoutParams) r8).bottomMargin = com.yy.base.utils.w0.d(18.0f);
    }

    private boolean isPendingState(ImMessageDBBean r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.getOrderState() != 2) goto L8;
        return false;
    L8:
        if (com.yy.base.utils.p1.V(r4.getReserve2()) != 2) goto L12;
        return true;
    L12:
        return false;
    }

    private boolean isUseSdk() {
        return ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).we();
    }

    private /* synthetic */ Unit lambda$checkOrderState$2(Integer r2, String r3) {
        com.yy.im.model.a r4 = this.data;
        if (r4 == null) goto L12;
        ImMessageDBBean r5 = r4.a;
        if (r5 == null) goto L12;
        if (com.yy.base.utils.p1.k(r5.getOrderId(), r3) == false) goto L12;
        if (isPendingState(this.data.a) == false) goto L12;
        ToastUtils.n(com.yy.base.g.b, com.yy.base.utils.x0.k(R.string.im_had_update_latest));
    L12:
        return null;
    }

    private /* synthetic */ void lambda$new$0(View r1) {
        payAgain();
    }

    private /* synthetic */ void lambda$new$1(View r1) {
        onOptionBtnClick(this.data.a);
    }

    private void onOptionBtnClick(ImMessageDBBean r3) {
        int r0 = ((Integer) this.mTvPayAgain.getTag()).intValue();
        if (r0 != R.string.im_btn_had_update_pay_state) goto L10;
        if (isUseSdk() == false) goto L7;
        Context r4 = com.yy.base.g.b;
        int r1 = R.string.im_tips_update_fail_sdk;
    L8:
        ToastUtils.l(r4, r1);
        return;
    L7:
        r4 = com.yy.base.g.b;
        r1 = R.string.im_tips_update_fail_hago;
        goto L8
    L10:
        if (r0 == R.string.im_btn_update_pay_state) goto L12;
        payAgain();
        return;
    L12:
        if (isPendingState(r3) == false) goto L14;
        checkOrderState(r3.getOrderId());
        return;
    L14:
        retryReport();
    }

    private void payAgain() {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putInt("fromType", 107);
        ImMessageDBBean r2 = this.data.a;
        if (r2 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        r1.putBoolean("crystal_tab", r3);
        r0.setData(r1);
        r0.what = com.yy.appbase.a.f;
        com.yy.framework.core.v.r().v(r0);
        return;
    L5:
        if (r2.getPostType() != 1826) goto L7;
        r3 = true;
        goto L8
    }

    private void retryReport() {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        ToastUtils.l(com.yy.base.g.b, R.string.network_error);
        return;
    L6:
        String r0 = this.data.a.getOrderId();
        com.yy.base.logger.m.l(TAG, "retryReport orderId: %s", new Object[]{r0});
        ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).r1(r0);
        this.data.a.setReserve1("1");
        setData(this.data);
        updateDb();
    }

    public static /* synthetic */ void s(ChatRechargeResultHolder r0, View r1) {
        r0.lambda$new$0(r1);
    }

    private void setFeedback(ImMessageDBBean r4) {
        if (r4.getReserveInt1() == 2) goto L5;
        setFeedbackLocal(r4);
        return;
    L5:
        if (r4.getOrderState() != 3) goto L7;
    L14:
        this.mTvFeedback.setVisibility(0);
        YYTextView r5 = this.mTvOrderStatus;
        String r0 = "#ff4a00";
    L15:
        r5.setTextColor(com.yy.base.utils.i.e(r0));
        return;
    L7:
        if (r4.getOrderState() == 4) goto L14;
        if (r4.getOrderState() == 2) goto L14;
        if (r4.getOrderState() != 1) goto L18;
        this.mTvFeedback.setVisibility(8);
        r5 = this.mTvOrderStatus;
        r0 = "#00a479";
        goto L15
    }

    private void setFeedbackLocal(ImMessageDBBean r3) {
        if (r3.getOrderState() != 1) goto L5;
    L14:
        this.mTvFeedback.setVisibility(0);
        YYTextView r4 = this.mTvOrderStatus;
        String r0 = "#ff4a00";
    L15:
        r4.setTextColor(com.yy.base.utils.i.e(r0));
        return;
    L5:
        if (r3.getOrderState() == 12) goto L14;
        if (r3.getOrderState() == 10) goto L14;
        if (r3.getOrderState() == 11) goto L14;
        if (r3.getOrderState() != 2) goto L17;
        this.mTvFeedback.setVisibility(8);
        r4 = this.mTvOrderStatus;
        r0 = "#00a479";
        goto L15
    }

    private void setGpOrderStatusGroup(int r3) {
        this.itemView.findViewById(R.id.tv_gp_order_id).setVisibility(r3);
        this.itemView.findViewById(R.id.tv_title_gp_order_id).setVisibility(r3);
    }

    private void setOptionBtnText(int r2) {
        this.mTvPayAgain.setText(r2);
        this.mTvPayAgain.setTag(Integer.valueOf(r2));
        setPayAgainGroup(0);
    }

    private void setOrderStatusGroup(int r3) {
        this.itemView.findViewById(R.id.tv_order_status).setVisibility(r3);
        this.itemView.findViewById(R.id.tv_title_order_status).setVisibility(r3);
    }

    private void setPayAgainGroup(int r3) {
        if (r3 != 8) goto L5;
        this.mTvPayAgain.setTag(0);
    L5:
        this.mTvPayAgain.setVisibility(r3);
        this.itemView.findViewById(R.id.divider).setVisibility(r3);
    }

    private void setPaymentStatusColor(ImMessageDBBean r3) {
        if (r3.getReserveInt1() != 2) goto L11;
        int r4 = r3.getOrderState();
        if (r4 != 2) goto L7;
    L9:
        YYTextView r5 = this.mTvPayStatus;
        String r0 = "#ff4a00";
    L10:
        r5.setTextColor(com.yy.base.utils.i.e(r0));
        return;
    L7:
        if (r4 == 4) goto L9;
        r5 = this.mTvPayStatus;
        r0 = "#00a479";
        goto L10
    L11:
        setPaymentStatusColorLocal(r3);
    }

    private void setPaymentStatusColorLocal(ImMessageDBBean r3) {
        int r0 = r3.getOrderState();
        if (r0 != 10) goto L5;
        YYTextView r4 = this.mTvPayStatus;
        String r1 = "#4a4a4a";
    L12:
        int r2 = com.yy.base.utils.i.e(r1);
    L13:
        r4.setTextColor(r2);
        return;
    L5:
        if (r0 != 12) goto L7;
        r4 = this.mTvPayStatus;
        r1 = "#ff4a00";
        goto L12
    L7:
        if (isPendingState(r3) == false) goto L9;
        r4 = this.mTvPayStatus;
        r2 = com.yy.base.utils.x0.b(R.color.color_ffc102);
        goto L13
    L9:
        r4 = this.mTvPayStatus;
        r1 = "#00a479";
        goto L12
    }

    private void setUpdateStateOption(ImMessageDBBean r2) {
        if (hadRetry(r2) == false) goto L5;
        setOptionBtnText(R.string.im_btn_had_update_pay_state);
        YYTextView r3 = this.mTvPayAgain;
        int r0 = R.color.color_dedede;
    L6:
        r3.setTextColor(com.yy.base.utils.x0.b(r0));
        return;
    L5:
        setOptionBtnText(R.string.im_btn_update_pay_state);
        r3 = this.mTvPayAgain;
        r0 = R.color.color_ffc102;
        goto L6
    }

    public static /* synthetic */ Unit t(ChatRechargeResultHolder r0, Integer r1, String r2) {
        return r0.lambda$checkOrderState$2(r1, r2);
    }

    private String transformNumFormat(double r2) {
        return com.yy.base.utils.s0.a.a(r2);
    }

    public static /* synthetic */ void u(ChatRechargeResultHolder r0, View r1) {
        r0.lambda$new$1(r1);
    }

    private void updateDb() {
        ((com.yy.appbase.service.o) getServiceManager().U(com.yy.appbase.service.o.class)).Pk(ImMessageDBBean.class).U(this.data.a, false);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r11) {
        this.data = r11;
        ImMessageDBBean r12 = r11.a;
        if (r12 != null) goto L6;
        com.yy.base.logger.m.d(TAG, "updateItem message is null", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l(TAG, "state = %s", new Object[]{r12.toString()});
        setPaymentStatusColor(r12);
        String r1 = com.yy.base.utils.d.a.d(r12.getOrderTime(), "yyyyMMdd HHmmss");
        this.mOrderTime = r1;
        this.mTvOrderTime.setText(r1);
        String r2 = r12.getOrderId();
        this.mOrderId = r2;
        this.mTvOrderId.setText(r2);
        if (r12.getPostType() != 1826) goto L9;
        int r3 = R.string.short_tips_msg_recharge_crystal;
    L10:
        String r4 = String.format(com.yy.base.utils.x0.k(r3), new Object[]{Long.valueOf(r12.getDiamondNum())});
        if (TextUtils.isEmpty(r12.getGpOrderId()) == false) goto L13;
        setGpOrderStatusGroup(8);
    L14:
        this.mTvPayAgain.setTextColor(com.yy.base.utils.x0.b(R.color.color_ffc102));
        this.mTvPayAgain.setTag(0);
        this.gpOrderIdText = r12.getGpOrderId();
        String r5 = getPaymentState(r12);
        this.mPayStatus = r5;
        this.mTvPayStatus.setText(r5);
        this.mTvOrderStatus.setText(getOrderStatus(r12));
        handleBottom(r12);
        if (TextUtils.isEmpty(r12.getSrcCurrencySymbol()) == false) goto L17;
        Locale r6 = Locale.US;
        String r7 = Currency.getInstance(r6).getSymbol(r6);
    L18:
        String r8 = String.format(Locale.getDefault(), "%s%s", new Object[]{r7, transformNumFormat(r12.getPrice())});
        this.price = r8;
        this.mTvRechargeNumber.setText(r8);
        this.mTvOrderType.setText(com.yy.base.utils.x0.k(R.string.short_tip_payment_amount));
        setFeedback(r12);
        checkoutShowAmount();
        if (TextUtils.isEmpty(r12.getPostId()) == false) goto L21;
        this.mGiftBagDivide.setVisibility(8);
        this.mTvGoods.setText(r4);
    L27:
        if (TextUtils.isEmpty(r12.getReserve3()) == false) goto L30;
        this.mConvertTv.setVisibility(8);
    L37:
        this.itemView.requestLayout();
        return;
    L30:
        if (r12.getPostType() != 1826) goto L32;
        int r9 = R.string.im_chat_recharge_convert_crystal;
    L33:
        String r13 = String.format(com.yy.base.utils.x0.k(r9), new Object[]{r12.getReserve4()});
        String r10 = com.yy.base.utils.x0.k(R.string.im_chat_recharge_convert_account);
        SpannableStringBuilder r14 = new SpannableStringBuilder(r13 + "    " + r10);
        int r15 = r14.toString().indexOf(r10);
        if (r15 < 0) goto L36;
        r14.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e("#999999")), r15, r10.length() + r15, 33);
        r14.setSpan(new UnderlineSpan(), r15, r10.length() + r15, 33);
        r14.setSpan(new AbsoluteSizeSpan(14, true), r15, r10.length() + r15, 17);
    L36:
        this.mConvertTv.setText(r14);
        this.mConvertTv.setVisibility(0);
        goto L37
    L32:
        r9 = R.string.im_chat_recharge_convert_diamond;
        goto L33
    L21:
        if (TextUtils.isEmpty(r12.getToUserName()) == false) goto L23;
        String r16 = com.yy.base.utils.x0.k(R.string.tips_recharge_gift_bag_name);
    L24:
        this.mTvGoods.setText(r16);
        setOrderStatusGroup(8);
        this.mGiftBagDivide.setVisibility(0);
        goto L27
    L23:
        r16 = r12.getToUserName();
        goto L24
    L17:
        r7 = r12.getSrcCurrencySymbol();
        goto L18
    L13:
        this.mTvGpOrderId.setText(r12.getGpOrderId());
        setGpOrderStatusGroup(0);
        goto L14
    L9:
        r3 = R.string.short_tips_msg_recharge_goods;
        goto L10
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
