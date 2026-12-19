package com.yy.im.module.room.holder;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.TextAppearanceSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.DontProguardClass;
import com.yy.weight.span.ChainSpan;
import kotlin.Unit;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ChatLocalSystemMessageHolder extends ChatBaseHolder implements View.OnLongClickListener {
    private View root;
    private YYTextView tvContent;
    private YYTextView tvTime;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatLocalSystemMessageHolder> {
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
        protected ChatLocalSystemMessageHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatLocalSystemMessageHolder(r4.inflate(R.layout.layout_item_im_chat_local_system, r5, false), this.b);
        }
    }

    class b extends ClickableSpan {
        final /* synthetic */ ChatLocalSystemMessageHolder a;

        b(ChatLocalSystemMessageHolder r1) {
            this.a = r1;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View r1) {
            if (this.a.getEventCallback() == null) goto L6;
            this.a.getEventCallback().a();
            return;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint r2) {
            super.updateDrawState(r2);
            r2.setUnderlineText(false);
            r2.setColor(com.yy.base.utils.i.e("#ff7800"));
        }
    }

    public ChatLocalSystemMessageHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.tvContent = (YYTextView) r1.findViewById(R.id.tv_content);
        this.tvTime = (YYTextView) r1.findViewById(R.id.tv_time);
        this.root = r1.findViewById(R.id.rootView);
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatLocalSystemMessageHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    private /* synthetic */ Unit lambda$setData$0(Spannable r5) {
        String r0 = com.yy.base.utils.x0.k(R.string.tips_ai_free_count);
        SpannableStringBuilder r1 = new SpannableStringBuilder(r0);
        int r2 = com.yy.base.utils.p1.B(r0, "#", 0);
        r1.replace(r2, r2 + 1, r5);
        this.tvContent.setText(r1);
        return null;
    }

    public static /* synthetic */ Unit s(ChatLocalSystemMessageHolder r0, Spannable r1) {
        return r0.lambda$setData$0(r1);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View r3) {
        if ((r3.getTag(R.id.chat_message_data) instanceof com.yy.im.model.a) == true) goto L5;
        return false;
    L5:
        if (getEventCallback() == null) goto L11;
        getEventCallback().m((com.yy.im.model.a) r3.getTag(R.id.chat_message_data), r3);
        return true;
    L11:
        return true;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r8) {
        super.setData(r8);
        if (r8.a.getContentType() == 26) goto L5;
    L7:
        YYTextView r0 = this.tvContent;
        CharSequence r1 = r8.a.getContent();
    L8:
        r0.setText(r1);
        setFormatTimeInfo(this.tvTime, r8);
        this.tvContent.setTag(R.id.chat_message_data, r8);
        this.tvContent.setOnLongClickListener(this);
        if (r8.a.getContentType() != 13) goto L13;
        this.tvContent.setBackgroundResource(R.drawable.bg_fff2f5_15dp);
        YYTextView r2 = this.tvContent;
        int r3 = com.yy.base.utils.x0.b(R.color.color_944353);
    L11:
        r2.setTextColor(r3);
    L27:
        if (r8.a.isPostLiked() == false) goto L29;
        this.root.setVisibility(8);
        View r9 = this.root;
        ViewGroup.LayoutParams r4 = new ViewGroup.LayoutParams(-1, 1);
    L30:
        r9.setLayoutParams(r4);
        return;
    L29:
        this.root.setVisibility(0);
        r9 = this.root;
        r4 = new ViewGroup.LayoutParams(-1, -2);
        goto L30
    L13:
        if (r8.a.getContentType() != 21) goto L20;
        this.tvContent.setBackgroundResource(R.drawable.bg_0d000000_bg);
        this.tvContent.setTextColor(com.yy.base.utils.x0.b(R.color.color_666666));
        String r5 = com.yy.base.utils.x0.k(R.string.tips_limit_jump_txt);
        SpannableStringBuilder r6 = new SpannableStringBuilder(com.yy.base.utils.x0.l(R.string.tips_limit_txt, new Object[]{r5}));
        b r7 = new b(this);
        int r10 = r6.toString().indexOf(r5);
        if (r10 >= 0) goto L18;
        this.tvContent.setText(r6);
        return;
    L18:
        r6.setSpan(r7, r10, r5.length() + r10, 17);
        this.tvContent.setText(r6);
        this.tvContent.setMovementMethod(LinkMovementMethod.getInstance());
        goto L27
    L20:
        if (r8.a.getContentType() != 22) goto L23;
        this.tvContent.setBackgroundResource(R.drawable.bg_fbefba_bg);
        r2 = this.tvContent;
        r3 = com.yy.base.utils.i.e("#945a01");
        goto L11
    L23:
        if (r8.a.getContentType() != 24) goto L25;
        this.tvContent.setBackgroundResource(R.drawable.bg_system_message);
        this.tvContent.setTextColor(com.yy.base.utils.x0.b(R.color.live_common_color_3));
        TextAppearanceSpan r11 = com.yy.weight.span.f.d().e(11).c(com.yy.base.utils.i.e("#FF7800")).b();
        ChainSpan.L().w(r8.a.getContent(), new Object[]{r11}).h(new s0(this));
        goto L27
    L25:
        this.tvContent.setBackgroundResource(R.drawable.bg_system_message);
        r2 = this.tvContent;
        r3 = com.yy.base.utils.x0.b(R.color.live_common_color_3);
        goto L11
    L5:
        if ((r8.c() instanceof CharSequence) == false) goto L7;
        r0 = this.tvContent;
        r1 = (CharSequence) r8.c();
        goto L8
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
