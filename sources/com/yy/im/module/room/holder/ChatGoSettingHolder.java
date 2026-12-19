package com.yy.im.module.room.holder;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ChatGoSettingHolder extends l<com.yy.im.model.a> implements View.OnClickListener {
    private YYTextView tvContent;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatGoSettingHolder> {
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
        protected ChatGoSettingHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatGoSettingHolder(r4.inflate(R.layout.layout_item_im_go_setting, r5, false), this.b);
        }
    }

    public ChatGoSettingHolder(@NotNull View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.tvContent = (YYTextView) r1;
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatGoSettingHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if ((r3.getTag(R.id.chat_message_data) instanceof com.yy.im.model.a) == true) goto L5;
        return;
    L5:
        if (getEventCallback() == null) goto L7;
        getEventCallback().q();
    L7:
        com.yy.base.logger.m.l("ChatGoSettingHolder", "click", new Object[0]);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r11) {
        super.setData(r11);
        String r0 = com.yy.base.utils.x0.k(R.string.summary_match_gender_click);
        String r1 = com.yy.base.utils.x0.k(R.string.summary_match_gender);
        String r2 = " " + r1 + " " + r0;
        SpannableString r3 = new SpannableString(r2);
        int r4 = r2.length() - r0.length();
        int r5 = r2.length();
        Drawable r6 = com.yy.base.utils.x0.e(R.drawable.ico_gender);
        r6.setBounds(0, 0, com.yy.base.utils.w0.d(20.0f), com.yy.base.utils.w0.d(20.0f));
        r3.setSpan(new com.yy.weight.d(r6, 2, 0.0f, com.yy.base.utils.w0.d(3.0f)), 0, 1, 33);
        r3.setSpan(new ForegroundColorSpan(Color.parseColor("#666666")), 1, r1.length() + 1, 33);
        r3.setSpan(new ForegroundColorSpan(Color.parseColor("#42a4ff")), r4, r5, 33);
        r3.setSpan(new UnderlineSpan(), r4, r5, 33);
        this.tvContent.setText(r3);
        this.tvContent.setTag(R.id.chat_message_data, r11);
        this.tvContent.setOnClickListener(this);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
