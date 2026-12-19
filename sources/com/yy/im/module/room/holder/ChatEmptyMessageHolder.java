package com.yy.im.module.room.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.ui.adapter.BaseItemBinder;

/* JADX INFO: loaded from: classes9.dex */
public class ChatEmptyMessageHolder extends ChatBaseHolder {
    private View mView;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatEmptyMessageHolder> {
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
        protected ChatEmptyMessageHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatEmptyMessageHolder(r4.inflate(R.layout.layout_item_dress_empty_msg, r5, false), this.b);
        }
    }

    public ChatEmptyMessageHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        this.mView = r1;
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatEmptyMessageHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r4) {
        super.setData(r4);
        if (r4 == null) goto L18;
        ImMessageDBBean r5 = r4.a;
        if (r5 == null) goto L19;
        int r0 = 0;
        r0 = Integer.valueOf(r5.getContent()).intValue();     // Catch: Exception -> L10
    L12:
        if (r0 > 0) goto L14;
        r0 = com.yy.base.utils.w0.d(45.0f);
    L14:
        this.mView.setLayoutParams(new ViewGroup.LayoutParams(-1, r0));
        return;
    L10:
        e = move-exception;
        com.yy.base.logger.m.l("ChatEmptyMessageHolder", " Integer ex: %s", new Object[]{e});
        goto L12
    L19:
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
