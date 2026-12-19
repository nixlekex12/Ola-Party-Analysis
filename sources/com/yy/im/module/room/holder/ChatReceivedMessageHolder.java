package com.yy.im.module.room.holder;

import android.graphics.Color;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.unifyconfig.config.w5;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.voice.base.offlinevoice.VoiceChatInfo;
import com.yy.im.module.room.refactor.viewmodel.ImBottomVM;
import com.yy.im.module.room.widget.FadeInTextView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import kotlin.Unit;
import net.ihago.base.srv.msgcheck.LinkLevel;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ChatReceivedMessageHolder extends BaseImageMessageHolder implements View.OnClickListener, View.OnLongClickListener {
    private static final int GIFT_ICON_SIZE = 0;
    private static final String IMAGE_THUMBNAIL = null;
    private View contentView;
    private HeadFrameImageView ivAvatar;
    private YYImageView ivImageMsg;
    private ImageView ivImgLoading;
    private View ivLogo;
    private YYImageView likeImg;
    int mColorName;
    private com.yy.hiyo.im.view.c mIMPostView;
    private YYPlaceHolderView mPostHolder;
    private YYTextView tvFraud;
    private YYTextView tvTime;
    private FadeInTextView tvTxtMsg;
    private YYImageView unLikeImg;
    private YYPlaceHolderView voiceHolder;

    class a implements com.yy.im.module.room.g {
        final /* synthetic */ ChatReceivedMessageHolder a;

        a(ChatReceivedMessageHolder r1) {
            this.a = r1;
        }

        @Override // com.yy.im.module.room.g
        public void a(int r2) {
            if (this.a.getEventCallback() == null) goto L6;
            this.a.getEventCallback().N(this.a.getData());
            return;
        }

        @Override // com.yy.im.module.room.g
        public void b() {
            ChatReceivedMessageHolder r0 = this.a;
            ChatReceivedMessageHolder.access$000(r0, r0.getData().a.getBindType());
            ChatReceivedMessageHolder.access$100(this.a);
        }

        @Override // com.yy.im.module.room.g
        public void c() {
            ChatReceivedMessageHolder r0 = this.a;
            ChatReceivedMessageHolder.access$000(r0, r0.getData().a.getBindType());
            ChatReceivedMessageHolder.access$100(this.a);
            if (this.a.getEventCallback() == null) goto L6;
            this.a.getEventCallback().N(this.a.getData());
            return;
        }
    }

    class b extends BaseItemBinder<com.yy.im.model.a, ChatReceivedMessageHolder> {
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
        protected ChatReceivedMessageHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatReceivedMessageHolder(r4.inflate(R.layout.layout_item_im_chat_received, r5, false), this.b);
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ com.yy.im.model.a a;
        final /* synthetic */ ChatReceivedMessageHolder b;

        c(ChatReceivedMessageHolder r1, com.yy.im.model.a r2) {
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

    class d implements com.yy.base.callback.a<Spannable> {
        final /* synthetic */ ChatReceivedMessageHolder a;

        d(ChatReceivedMessageHolder r1) {
            this.a = r1;
        }

        public void a(Spannable r2) {
            ChatReceivedMessageHolder.access$200(this.a, r2);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Spannable r1) {
            a(r1);
        }
    }

    public static final class e extends ClickableSpan {
        private String a;

        public e(String r1) {
            this.a = r1;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View r2) {
            ((com.yy.appbase.service.i0) ServiceManagerProxy.d().U(com.yy.appbase.service.i0.class)).nO(this.a);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint r2) {
            r2.setColor(-65536);
            r2.setUnderlineText(false);
        }
    }

    static {
        IMAGE_THUMBNAIL = com.yy.base.utils.x1.s(75);
        GIFT_ICON_SIZE = com.yy.base.utils.w0.d(25.0f);
    }

    public ChatReceivedMessageHolder(View r2, com.yy.hiyo.mvp.base.h r3) {
        super(r2, r3);
        this.mColorName = com.yy.base.utils.i.e("#0b0505");
        this.ivAvatar = (HeadFrameImageView) r2.findViewById(R.id.iv_user_avatar);
        this.tvTxtMsg = (FadeInTextView) r2.findViewById(R.id.tv_txt_msg);
        this.tvTime = (YYTextView) r2.findViewById(R.id.tv_time);
        this.ivImageMsg = (YYImageView) r2.findViewById(R.id.iv_image_msg);
        this.ivImgLoading = (ImageView) r2.findViewById(R.id.iv_img_loading);
        this.contentView = r2.findViewById(R.id.content);
        this.ivLogo = r2.findViewById(R.id.iv_logo);
        this.mPostHolder = (YYPlaceHolderView) r2.findViewById(R.id.postHolder);
        this.tvFraud = (YYTextView) r2.findViewById(R.id.tv_fraud_tips);
        this.tvTxtMsg.setBackgroundResource(com.yy.im.l.a.c());
        this.likeImg = (YYImageView) r2.findViewById(R.id.img_like);
        this.unLikeImg = (YYImageView) r2.findViewById(R.id.img_unlike);
        this.voiceHolder = (YYPlaceHolderView) r2.findViewById(R.id.voiceView);
        this.likeImg.setOnClickListener(new i1(this));
        this.unLikeImg.setOnClickListener(new j1(this));
        this.tvTxtMsg.setAnimListener(new a(this));
    }

    public static /* synthetic */ void A(ChatReceivedMessageHolder r0, Spannable r1) {
        r0.lambda$showGpRateMsg$6(r1);
    }

    static /* synthetic */ void access$000(ChatReceivedMessageHolder r0, int r1) {
        r0.updateLike(r1);
    }

    static /* synthetic */ void access$100(ChatReceivedMessageHolder r0) {
        r0.checkShowVoiceView();
    }

    static /* synthetic */ void access$200(ChatReceivedMessageHolder r0, CharSequence r1) {
        r0.setContentText(r1);
    }

    private void bindGiftMsg(String r12, int r13) {
        IChainSpan r4 = ChainSpan.L().w(com.yy.base.utils.x0.l(R.string.summary_im_send_gift, new Object[]{String.valueOf(r13)}), new Object[]{com.yy.weight.span.f.d().e(13).c(-16777216).b()});
        String r6 = r12 + IMAGE_THUMBNAIL;
        int r8 = GIFT_ICON_SIZE;
        r4.b("[gift]", r6, r8, r8, R.drawable.icon_gift_box, com.yy.weight.span.c.f()).z(new d(this)).build();
    }

    private void checkLinkFormat(YYTextView r11) {
        CharSequence r0 = r11.getText();
        int r1 = r0.length();
        if ((r0 instanceof SpannableString) == false) goto L5;
        SpannableString r2 = (SpannableString) r0;
    L6:
        Linkify.addLinks(r2, 15);
        URLSpan[] r3 = (URLSpan[]) r2.getSpans(0, r1, URLSpan.class);
        if (r3.length == 0) goto L21;
        SpannableStringBuilder r4 = new SpannableStringBuilder(r0);
        r4.clearSpans();
        int r5 = r3.length;
        int r6 = 0;
    L9:
        if (r6 >= r5) goto L16;
        URLSpan r7 = r3[r6];
        String r8 = r7.getURL();
        if (r8.indexOf("http://") != 0) goto L13;
    L14:
        r4.setSpan(new e(r8), r2.getSpanStart(r7), r2.getSpanEnd(r7), 17);
    L15:
        r6 = r6 + 1;
        goto L9
    L13:
        if (r8.indexOf("https://") != 0) goto L15;
    L16:
        r11.setAutoLinkMask(0);
        r11.setText(r4);
        r11.setMovementMethod(LinkMovementMethod.getInstance());
        return;
    L21:
        return;
    L5:
        r2 = new SpannableString(r0);
        goto L6
    }

    private void checkShowVoiceView() {
        if (getIMvpContext().isDestroy() == false) goto L5;
        return;
    L5:
        String r0 = getData().a.getReserve1();
        if (com.yy.base.utils.p1.E(r0) == false) goto L8;
        this.voiceHolder.setVisibility(8);
        return;
    L8:
        VoiceChatInfo r1 = (VoiceChatInfo) getData().a.getExtObj();
        if (r1 != null) goto L11;
        r1 = new VoiceChatInfo(r0, -1);
        getData().a.setExtObj(r1);
    L11:
        this.voiceHolder.setVisibility(0);
        if (this.voiceHolder.f() == true) goto L14;
        View r2 = ((ImBottomVM) getIMvpContext().getViewModel(ImBottomVM.class)).mf();
        this.voiceHolder.c(r2);
    L14:
        com.yy.hiyo.voice.base.offlinevoice.g r3 = (com.yy.hiyo.voice.base.offlinevoice.g) this.voiceHolder.getContentView();
        if (r3 == null) goto L19;
        r3.X2(r1);
        return;
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatReceivedMessageHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new b(r1);
    }

    private void initPostView(ImMessageDBBean r4) {
        com.yy.hiyo.im.view.c r0 = this.mIMPostView;
        if (r0 != null) goto L5;
        com.yy.hiyo.im.view.c r1 = new com.yy.hiyo.im.view.c(getContext(), false);
        this.mIMPostView = r1;
        this.mPostHolder.c(r1);
    L6:
        this.mIMPostView.setOnPostEventListener(new l1(this));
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

    private /* synthetic */ void lambda$initPostView$8(String r2) {
        if (getEventCallback() == null) goto L6;
        getEventCallback().i(r2);
        return;
    }

    private /* synthetic */ void lambda$new$0(View r3) {
        if (getEventCallback() == null) goto L6;
        getEventCallback().u(true, getData());
        updateLike(2);
        return;
    }

    private /* synthetic */ void lambda$new$1(View r3) {
        if (getEventCallback() == null) goto L6;
        updateLike(3);
        getEventCallback().u(false, getData());
        return;
    }

    private /* synthetic */ void lambda$setLinkSpan$2(String r4) {
        com.yy.appbase.ui.dialog.k0 r0 = new com.yy.appbase.ui.dialog.k0(r4, true, null);
        r0.f(false);
        new com.yy.framework.core.ui.dialog.frame.h(this.itemView.getContext()).x(r0);
    }

    private /* synthetic */ Unit lambda$setLinkSpan$3(String r3) {
        com.yy.appbase.service.c0 r0 = getServiceManager();
        if (r0 == null) goto L6;
        ((com.yy.appbase.service.h0) r0.U(com.yy.appbase.service.h0.class)).sw(r3, "");
    L6:
        if (getEventCallback() == null) goto L9;
        getEventCallback().t(getData());
    L9:
        return Unit.a;
    }

    private static /* synthetic */ void lambda$showGpRateMsg$4() {
        com.yy.framework.core.v.r().a(com.yy.hiyo.mixmodule.base.b.w);
    }

    private static /* synthetic */ void lambda$showGpRateMsg$5() {
        com.yy.framework.core.v.r().a(com.yy.hiyo.mixmodule.base.b.v);
    }

    private /* synthetic */ void lambda$showGpRateMsg$6(Spannable r2) {
        setContentText(r2);
        this.tvTxtMsg.setMovementMethod(LinkMovementMethod.getInstance());
        com.yy.framework.core.v.r().a(com.yy.hiyo.mixmodule.base.b.x);
    }

    private /* synthetic */ void lambda$showGpRateMsg$7(final Spannable r2) {
        com.yy.base.taskexecutor.u.W(new k1(this, r2));
    }

    public static /* synthetic */ void s() {
        lambda$showGpRateMsg$5();
    }

    private void setContentText(CharSequence r3) {
        if (getData().a.getJumpType() <= 0) goto L7;
        getData().a.setJumpType(-1);
        this.tvTxtMsg.u(r3, true);
        if (getEventCallback() == null) goto L9;
        getEventCallback().S(getData());
        return;
    L9:
        return;
    L7:
        this.tvTxtMsg.u(r3, false);
    }

    private void setLinkSpan(SpannableStringBuilder r11, Map<String, Integer> r12) {
        Iterator<Map.Entry<String, Integer>> r13 = r12.entrySet().iterator();
    L4:
        if (r13.hasNext() == false) goto L21;
        Map.Entry<String, Integer> r0 = r13.next();
        final String r1 = r0.getKey();
        int r2 = r0.getValue().intValue();
        int r3 = r11.toString().indexOf(r1, 0);
        if (r3 == (-1)) goto L4;
        int r4 = r1.length() + r3;
        int r5 = R.drawable.icon_link_unknown;
        int r6 = Color.parseColor("#FF9702");
        final String r7 = com.yy.base.utils.x0.k(R.string.tips_link_url_unknown);
        w5.a r8 = w5.b;
        String r9 = r8.a(r1, r2);
        if (TextUtils.isEmpty(r9) == true) goto L28;
        if (r2 != LinkLevel.LinkLevel_Safe.getValue()) goto L14;
        r5 = R.drawable.icon_link_safe;
        r6 = Color.parseColor("#00A8FF");
        r7 = com.yy.base.utils.x0.k(R.string.tips_link_url_safe);
    L18:
        if (r8.b() == false) goto L20;
        SpannableStringBuilder r10 = ChainSpan.L().e().q(r5, com.yy.weight.span.d.a(com.yy.base.utils.w0.d(12.0f), com.yy.base.utils.w0.d(12.0f)), com.yy.weight.span.c.f().h(com.yy.base.utils.w0.d(4.0f))).k(new g1(this, r7)).g().l();
        r11.insert(r3, r10);
        r3 = r3 + r10.length();
        r4 = r4 + r10.length();
    L20:
        r11.setSpan(new ChainSpan.ClickSpan(true, r6, new h1(this, r1)), r3, r4, 34);
        goto L4
    L14:
        if (r2 != LinkLevel.LinkLevel_Unsafe.getValue()) goto L16;
        r5 = R.drawable.icon_link_danger;
        r6 = Color.parseColor("#FF5E79");
        r7 = com.yy.base.utils.x0.k(R.string.tips_link_url_danger);
    L16:
        r1 = r9;
        goto L18
    L28:
        return;
    }

    private void showGpRateMsg(com.yy.im.model.a r5) {
        ChainSpan.L().append(r5.a.getContent()).c().e().append(com.yy.base.utils.x0.k(R.string.btn_rate_dialog_encourage_text)).f(true, com.yy.base.utils.x0.b(R.color.color_2bb1ff), new d1()).g().c().e().append(com.yy.base.utils.x0.k(R.string.btn_rate_dialog_complain_text)).f(true, com.yy.base.utils.x0.b(R.color.color_2bb1ff), new e1()).g().y(new f1(this)).build();
    }

    public static /* synthetic */ void t(ChatReceivedMessageHolder r0, View r1) {
        r0.lambda$new$0(r1);
    }

    public static /* synthetic */ void u(ChatReceivedMessageHolder r0, Spannable r1) {
        r0.lambda$showGpRateMsg$7(r1);
    }

    private void updateLike(int r5) {
        int r0 = R.drawable.profile_icon_unlike;
        if (r5 != 2) goto L7;
        this.likeImg.setClickable(false);
        this.likeImg.setImageResource(R.drawable.profile_icon_like_clicked);
        this.unLikeImg.setImageResource(R.drawable.profile_icon_unlike);
        this.unLikeImg.setClickable(false);
    L5:
        this.unLikeImg.setVisibility(0);
        this.likeImg.setVisibility(0);
        return;
    L7:
        if (r5 != 3) goto L11;
        this.unLikeImg.setClickable(false);
        this.likeImg.setClickable(false);
        this.likeImg.setImageResource(R.drawable.profile_icon_like);
        YYImageView r6 = this.unLikeImg;
        r0 = R.drawable.profile_icon_unlike_clicked;
    L9:
        r6.setImageResource(r0);
        goto L5
    L11:
        if (r5 != 1) goto L13;
        this.unLikeImg.setClickable(true);
        this.likeImg.setClickable(true);
        this.likeImg.setImageResource(R.drawable.profile_icon_like);
        r6 = this.unLikeImg;
        goto L9
    L13:
        this.unLikeImg.setVisibility(8);
        this.likeImg.setVisibility(8);
    }

    public static /* synthetic */ Unit v(ChatReceivedMessageHolder r0, String r1) {
        return r0.lambda$setLinkSpan$3(r1);
    }

    public static /* synthetic */ void w(ChatReceivedMessageHolder r0, String r1) {
        r0.lambda$setLinkSpan$2(r1);
    }

    public static /* synthetic */ void x(ChatReceivedMessageHolder r0, View r1) {
        r0.lambda$new$1(r1);
    }

    public static /* synthetic */ void y() {
        lambda$showGpRateMsg$4();
    }

    public static /* synthetic */ void z(ChatReceivedMessageHolder r0, String r1) {
        r0.lambda$initPostView$8(r1);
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
    public boolean onLongClick(View r5) {
        int r0 = r5.getId();
        if (r0 == R.id.content) goto L16;
        if (r0 == R.id.contentTv) goto L16;
        if (r0 == R.id.iv_image_msg) goto L10;
        return false;
    L10:
        if ((r5.getTag(R.id.chat_message_data) instanceof com.yy.im.model.a) == true) goto L12;
        return false;
    L12:
        if (getEventCallback() == null) goto L14;
        getEventCallback().m((com.yy.im.model.a) r5.getTag(R.id.chat_message_data), r5);
    L14:
        return true;
    L16:
        if ((r5.getTag(R.id.chat_message_data) instanceof com.yy.im.model.a) == true) goto L18;
        return false;
    L18:
        if (getEventCallback() == null) goto L20;
        getEventCallback().m((com.yy.im.model.a) r5.getTag(R.id.chat_message_data), r5);
    L20:
        return true;
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public void onOtherHeadFrameTypeUpdate(com.yy.base.event.kvo.b r4) {
        if (this.ivAvatar == null) goto L6;
        int r5 = (int) ((HeadFrameType) r4.t()).headFrameType;
        this.ivAvatar.setHeadFrame(((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).JD(r5));
        return;
    }

    @Override // com.yy.im.module.room.holder.BaseImageMessageHolder, com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r11) {
        super.setData(r11);
        int r2 = 8;
        this.unLikeImg.setVisibility(8);
        this.likeImg.setVisibility(8);
        this.voiceHolder.setVisibility(8);
        this.contentView.setTag(R.id.chat_message_data, null);
        this.ivImageMsg.setTag(R.id.chat_message_data, null);
        this.contentView.setOnLongClickListener(null);
        if (com.yy.hiyo.im.u.c(r11.a.getUid()) == false) goto L5;
        this.ivAvatar.getCircleImageView().setImageResource(com.yy.hiyo.im.u.b(r11.a.getUid()));
    L6:
        setFormatTimeInfo(this.tvTime, r11);
        if (r11.a.getContentType() == 1) goto L11;
        if (r11.a.getContentType() == 2) goto L11;
    L15:
        this.tvFraud.setVisibility(8);
    L16:
        this.ivAvatar.setTag(R.id.chat_message_data, r11);
        this.ivAvatar.setOnClickListener(this);
        this.ivLogo.setVisibility(8);
        com.yy.hiyo.im.view.c r1 = this.mIMPostView;
        if (r1 == null) goto L19;
        r1.setVisibility(8);
    L19:
        int r3 = r11.a.getContentType();
        if (r3 == 1) goto L43;
        if (r3 != 2) goto L23;
        this.tvTxtMsg.setVisibility(8);
        this.ivImageMsg.setVisibility(0);
        this.ivImgLoading.setVisibility(8);
        this.ivImageMsg.setOnLongClickListener(this);
        View r0 = this.ivLogo;
        if (r11.a.getReserveInt1() != 1) goto L39;
        r2 = 0;
    L39:
        r0.setVisibility(r2);
        this.ivImageMsg.setOnClickListener(new c(this, r11));
        showImage(this.ivImgLoading, this.ivImageMsg, r11);
        if (com.yy.base.utils.r.e(r11.a.getPostId()) == false) goto L75;
    L76:
        HeadFrameType r4 = getOtherHeadFrameType();
        if (r4 == null) goto L80;
        com.yy.base.event.kvo.a.a(r4, this, "onOtherHeadFrameTypeUpdate");
    L80:
        if (r11.a.getStrategyType() <= 0) goto L83;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "no_action_strategy_msg_show"));
    L83:
        if (r11.a.getNewGuideStrategyType() <= 0) goto L90;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "new_guide_strategy_msg_show").p("strategy_source", String.valueOf(r11.a.getNewGuideStrategyType())).p("act_uid", String.valueOf(r11.a.getUid())));
        return;
    L90:
        return;
    L75:
        initPostView(r11.a);
        goto L76
    L23:
        if (r3 != 11) goto L25;
        this.contentView.setTag(R.id.chat_message_data, r11);
        this.tvTxtMsg.setVisibility(0);
        this.ivImageMsg.setVisibility(8);
        this.ivImgLoading.setVisibility(8);
        this.contentView.setOnLongClickListener(this);
        if ((r11.a.getExtObj() instanceof com.yy.hiyo.wallet.base.revenue.gift.bean.d) == false) goto L35;
        com.yy.hiyo.wallet.base.revenue.gift.bean.d r5 = (com.yy.hiyo.wallet.base.revenue.gift.bean.d) r11.a.getExtObj();
        if (r5.p() != null) goto L33;
        String r6 = "";
    L34:
        bindGiftMsg(r6, r5.h().c());
        goto L76
    L33:
        r6 = r5.p().getStaticIcon();
        goto L34
    L35:
        bindGiftMsg(r11.a.getReserve1(), com.yy.base.utils.p1.V(r11.a.getReserve2()));
        goto L76
    L25:
        if (r3 != 23) goto L76;
        this.tvTxtMsg.setVisibility(0);
        this.ivImageMsg.setVisibility(8);
        this.ivImgLoading.setVisibility(8);
        this.tvTxtMsg.showLoading();
        goto L76
    L43:
        if (r11.a.getMsgType() != 101) goto L49;
        if (TextUtils.isEmpty(r11.a.getContent()) == true) goto L73;
        CharSequence r7 = com.yy.im.module.room.data.b.e(com.yy.base.utils.p1.N(r11.a.getContent()));
    L47:
        setContentText(r7);
    L73:
        this.tvTxtMsg.setVisibility(0);
        this.ivImageMsg.setVisibility(8);
        this.ivImgLoading.setVisibility(8);
        this.tvTxtMsg.s(R.id.chat_message_data, r11);
        this.tvTxtMsg.setLongClickListener(this);
        if (com.yy.base.utils.r.e(r11.a.getPostId()) == true) goto L76;
    L49:
        if (r11.a.getMsgType() != 14) goto L54;
        if (TextUtils.isEmpty(r11.a.getReserve1()) == true) goto L73;
        r7 = com.yy.im.module.room.data.b.f(com.yy.base.utils.p1.N(r11.a.getReserve1()));
        goto L47
    L54:
        if (r11.a.getMsgType() != 66) goto L87;
        showGpRateMsg(r11);
        goto L73
    L87:
        SpannableStringBuilder r8 = new SpannableStringBuilder(EmojiManager.INSTANCE.getExpressionString(r11.a.getContent()));     // Catch: Exception -> L70
        if (com.yy.hiyo.im.u.c(r11.a.getUid()) == true) goto L59;
    L65:
        Map<String, Integer> r9 = r11.a.getLinkMap();     // Catch: Exception -> L70
        if (r9 == null) goto L68;
        setLinkSpan(r8, r9);     // Catch: Exception -> L70
    L68:
        setContentText(r8);     // Catch: Exception -> L70
        this.tvTxtMsg.setAutoLinkMask(0);     // Catch: Exception -> L70
        this.tvTxtMsg.setMovementMethod(LinkMovementMethod.getInstance());     // Catch: Exception -> L70
        goto L73
    L59:
        if (com.yy.base.utils.r.g(r11.a.getLinkMap()) == false) goto L65;
        Matcher r10 = com.yy.appbase.util.q.a.a(r8);     // Catch: Exception -> L70
        HashMap r12 = new HashMap();     // Catch: Exception -> L70
    L62:
        if (r10.find() == false) goto L64;
        String r13 = r10.group();     // Catch: Exception -> L70
        r12.put(r13, Integer.valueOf(LinkLevel.LinkLevel_Safe.getValue()));     // Catch: Exception -> L70
        com.yy.base.logger.m.l("ChatReceivedMessageHolder", "url = " + r13, new Object[0]);     // Catch: Exception -> L70
        goto L62
    L64:
        r11.a.setLinkMap(r12);     // Catch: Exception -> L70
    L70:
        e = move-exception;
        com.yy.base.logger.m.e("ChatReceivedMessageHolder", e);
        if (com.yy.base.utils.g.e() == false) goto L73;
        throw e;
    L11:
        if (r11.a.getMsgType() != 0) goto L15;
        if (TextUtils.isEmpty(r11.a.getReserve2()) == true) goto L15;
        this.tvFraud.setText(r11.a.getReserve2());
        this.tvFraud.setVisibility(0);
        goto L16
    L5:
        showAvatar(this.ivAvatar.getCircleImageView(), getUserInfo(r11.a.getUid()));
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
