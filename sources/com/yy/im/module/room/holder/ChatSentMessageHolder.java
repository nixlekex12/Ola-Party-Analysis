package com.yy.im.module.room.holder;

import android.graphics.Color;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import java.util.regex.Matcher;
import kotlin.Unit;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ChatSentMessageHolder extends BaseImageMessageHolder implements View.OnClickListener, View.OnLongClickListener {
    private static final int GIFT_ICON_SIZE = 0;
    private static final String IMAGE_THUMBNAIL = null;
    private View contentView;
    private YYImageView ivError;
    private YYImageView ivImageMsg;
    private ImageView ivImgLoading;
    private View ivLogo;
    private View loadingView;
    private com.yy.hiyo.im.view.c mIMPostView;
    private YYPlaceHolderView mPostHolder;
    private YYTextView tvTime;
    private YYTextView tvTxtMsg;
    private YYTextView tvViolatingTips;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatSentMessageHolder> {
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
        protected ChatSentMessageHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatSentMessageHolder(r4.inflate(R.layout.layout_item_im_chat_sent, r5, false), this.b);
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ com.yy.im.model.a a;
        final /* synthetic */ ChatSentMessageHolder b;

        b(ChatSentMessageHolder r1, com.yy.im.model.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (this.b.getEventCallback() == null) goto L6;
            this.b.getEventCallback().r(r3, this.a);
            return;
        }
    }

    class c implements com.yy.base.callback.a<Spannable> {
        final /* synthetic */ ChatSentMessageHolder a;

        c(ChatSentMessageHolder r1) {
            this.a = r1;
        }

        public void a(Spannable r2) {
            ChatSentMessageHolder.access$000(this.a).setText(r2);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Spannable r1) {
            a(r1);
        }
    }

    static {
        IMAGE_THUMBNAIL = com.yy.base.utils.x1.s(75);
        GIFT_ICON_SIZE = com.yy.base.utils.w0.d(25.0f);
    }

    public ChatSentMessageHolder(View r2, com.yy.hiyo.mvp.base.h r3) {
        super(r2, r3);
        YYTextView r4 = (YYTextView) r2.findViewById(R.id.tv_txt_msg);
        this.tvTxtMsg = r4;
        r4.setBackgroundResource(com.yy.im.l.a.d());
        this.tvTime = (YYTextView) r2.findViewById(R.id.tv_time);
        this.ivImageMsg = (YYImageView) r2.findViewById(R.id.iv_image_msg);
        this.ivError = (YYImageView) r2.findViewById(R.id.iv_error);
        this.loadingView = r2.findViewById(R.id.loading_view);
        this.ivImgLoading = (ImageView) r2.findViewById(R.id.iv_img_loading);
        this.contentView = r2.findViewById(R.id.content);
        this.ivLogo = r2.findViewById(R.id.iv_logo);
        this.mPostHolder = (YYPlaceHolderView) r2.findViewById(R.id.postHolder);
    }

    static /* synthetic */ YYTextView access$000(ChatSentMessageHolder r0) {
        return r0.tvTxtMsg;
    }

    private void bindGiftMsg(String r12, int r13) {
        IChainSpan r4 = ChainSpan.L().w(com.yy.base.utils.x0.l(R.string.summary_im_send_gift, new Object[]{String.valueOf(r13)}), new Object[]{com.yy.weight.span.f.d().e(13).c(-16777216).b()});
        String r6 = r12 + IMAGE_THUMBNAIL;
        int r8 = GIFT_ICON_SIZE;
        r4.b("[gift]", r6, r8, r8, R.drawable.icon_gift_box, com.yy.weight.span.c.f()).z(new c(this)).build();
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatSentMessageHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    private void initPostView(ImMessageDBBean r4) {
        com.yy.hiyo.im.view.c r0 = this.mIMPostView;
        if (r0 != null) goto L5;
        com.yy.hiyo.im.view.c r1 = new com.yy.hiyo.im.view.c(getContext(), true);
        this.mIMPostView = r1;
        this.mPostHolder.c(r1);
    L6:
        this.mIMPostView.setOnPostEventListener(new s1(this));
        com.yy.hiyo.im.h r2 = new com.yy.hiyo.im.h();
        r2.n(r4.getPostId());
        r2.o(r4.getPostType());
        r2.p(Long.valueOf(r4.getPostTime()));
        r2.i(r4.getPostContent());
        r2.k(r4.getPostImage());
        this.mIMPostView.setData(r2);
        return;
    L5:
        r0.setVisibility(0);
        goto L6
    }

    private /* synthetic */ void lambda$initPostView$1(String r2) {
        if (getEventCallback() == null) goto L6;
        getEventCallback().i(r2);
        return;
    }

    private /* synthetic */ Unit lambda$setData$0(String r3) {
        com.yy.appbase.service.c0 r0 = getServiceManager();
        if (r0 == null) goto L6;
        ((com.yy.appbase.service.h0) r0.U(com.yy.appbase.service.h0.class)).sw(r3, "");
    L6:
        if (getEventCallback() == null) goto L9;
        getEventCallback().t(getData());
    L9:
        return Unit.a;
    }

    public static /* synthetic */ void s(ChatSentMessageHolder r0, String r1) {
        r0.lambda$initPostView$1(r1);
    }

    public static /* synthetic */ Unit t(ChatSentMessageHolder r0, String r1) {
        return r0.lambda$setData$0(r1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r5) {
        if ((r5.getTag(R.id.chat_message_data) instanceof com.yy.im.model.a) == true) goto L5;
        return;
    L5:
        if (getEventCallback() == null) goto L9;
        getEventCallback().D(((com.yy.im.model.a) r5.getTag(R.id.chat_message_data)).a.getUid(), 8);
        return;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View r3) {
        int r0 = r3.getId();
        if (r0 == R.id.content) goto L9;
        if (r0 == R.id.iv_image_msg) goto L9;
        if (r0 == R.id.tv_txt_msg) goto L9;
        return false;
    L9:
        if ((r3.getTag(R.id.chat_message_data) instanceof com.yy.im.model.a) == true) goto L11;
        return false;
    L11:
        if (getEventCallback() == null) goto L17;
        getEventCallback().m((com.yy.im.model.a) r3.getTag(R.id.chat_message_data), r3);
        return true;
    L17:
        return true;
    }

    @Override // com.yy.im.module.room.holder.BaseImageMessageHolder, com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r13) {
        super.setData(r13);
        int r1 = 0;
        if ((r13.c() instanceof Boolean) == true) goto L5;
    L8:
        this.itemView.setVisibility(0);
    L9:
        this.contentView.setTag(R.id.chat_message_data, null);
        this.ivImageMsg.setTag(R.id.chat_message_data, null);
        this.contentView.setOnLongClickListener(null);
        setFormatTimeInfo(this.tvTime, r13);
        this.ivLogo.setVisibility(8);
        YYTextView r0 = this.tvViolatingTips;
        if (r0 == null) goto L13;
        r0.setVisibility(8);
    L13:
        if (r13.a.getStatus() != 1) goto L16;
        this.ivError.setVisibility(0);
        this.loadingView.setVisibility(8);
    L26:
        com.yy.hiyo.im.view.c r2 = this.mIMPostView;
        if (r2 == null) goto L29;
        r2.setVisibility(8);
    L29:
        int r3 = r13.a.getContentType();
        if (r3 == 1) goto L52;
        if (r3 != 2) goto L33;
        this.tvTxtMsg.setVisibility(8);
        this.ivImageMsg.setVisibility(0);
        this.ivImgLoading.setVisibility(8);
        this.ivImageMsg.setOnLongClickListener(this);
        View r4 = this.ivLogo;
        if (r13.a.getReserveInt1() == 1) goto L48;
        r1 = 4;
    L48:
        r4.setVisibility(r1);
        this.ivImageMsg.setOnClickListener(new b(this, r13));
        showImage(this.ivImgLoading, this.ivImageMsg, r13);
        if (com.yy.base.utils.r.e(r13.a.getPostId()) == true) goto L73;
    L69:
        initPostView(r13.a);
        return;
    L73:
        return;
    L33:
        if (r3 != 11) goto L75;
        this.contentView.setTag(R.id.chat_message_data, r13);
        this.tvTxtMsg.setVisibility(0);
        this.ivImageMsg.setVisibility(8);
        this.ivImgLoading.setVisibility(8);
        this.contentView.setOnLongClickListener(this);
        if ((r13.a.getExtObj() instanceof com.yy.hiyo.wallet.base.revenue.gift.bean.d) == false) goto L42;
        com.yy.hiyo.wallet.base.revenue.gift.bean.d r14 = (com.yy.hiyo.wallet.base.revenue.gift.bean.d) r13.a.getExtObj();
        if (r14.p() != null) goto L40;
        String r5 = "";
    L41:
        int r15 = r14.h().c();
    L43:
        bindGiftMsg(r5, r15);
        return;
    L40:
        r5 = r14.p().getStaticIcon();
        goto L41
    L42:
        r5 = r13.a.getReserve1();
        r15 = com.yy.base.utils.p1.V(r13.a.getReserve2());
        goto L43
    L75:
        return;
    L52:
        if (r13.a.getMsgType() != 101) goto L58;
        if (TextUtils.isEmpty(r13.a.getContent()) == true) goto L67;
        int r6 = com.yy.base.utils.p1.N(r13.a.getContent());
        YYTextView r7 = this.tvTxtMsg;
        SpannableString r8 = com.yy.im.module.room.data.b.e(r6);
    L56:
        r7.setText(r8);
    L67:
        this.tvTxtMsg.setVisibility(0);
        this.ivImageMsg.setVisibility(8);
        this.ivImgLoading.setVisibility(8);
        this.tvTxtMsg.setTag(R.id.chat_message_data, r13);
        this.tvTxtMsg.setOnLongClickListener(this);
        if (com.yy.base.utils.r.e(r13.a.getPostId()) == false) goto L69;
        return;
    L58:
        if (r13.a.getMsgType() == 14) goto L60;
        SpannableStringBuilder r9 = new SpannableStringBuilder(EmojiManager.INSTANCE.getExpressionString(r13.a.getContent()));
        Matcher r10 = com.yy.appbase.util.q.a.a(r9);
    L64:
        if (r10.find() == false) goto L66;
        final String r11 = r10.group();
        r9.setSpan(new ChainSpan.ClickSpan(true, Color.parseColor("#00A8FF"), new r1(this, r11)), r10.start(), r10.end(), 34);
        com.yy.base.logger.m.l("ChatSentMessageHolder", "url = " + r11, new Object[0]);
        goto L64
    L66:
        this.tvTxtMsg.setText(r9);
        this.tvTxtMsg.setAutoLinkMask(0);
        this.tvTxtMsg.setMovementMethod(LinkMovementMethod.getInstance());
        goto L67
    L60:
        if (TextUtils.isEmpty(r13.a.getReserve1()) == true) goto L67;
        int r12 = com.yy.base.utils.p1.V(r13.a.getReserve1());
        r7 = this.tvTxtMsg;
        r8 = com.yy.im.module.room.data.b.f(r12);
        goto L56
    L16:
        if (r13.a.getStatus() != 2) goto L18;
        this.loadingView.setVisibility(0);
        this.ivError.setVisibility(8);
        goto L26
    L18:
        this.loadingView.setVisibility(8);
        this.ivError.setVisibility(8);
        if (r13.a.getStatus() != 3) goto L26;
        if (TextUtils.isEmpty(r13.a.getViolatingMsg()) == true) goto L26;
        if (this.tvViolatingTips != null) goto L25;
        this.tvViolatingTips = (YYTextView) this.itemView.findViewById(R.id.tv_violating_tips);
    L25:
        this.ivError.setVisibility(0);
        this.tvViolatingTips.setVisibility(0);
        this.tvViolatingTips.setText(r13.a.getViolatingMsg());
        goto L26
    L5:
        if (((Boolean) r13.c()).booleanValue() == true) goto L8;
        this.itemView.setVisibility(8);
        goto L9
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
