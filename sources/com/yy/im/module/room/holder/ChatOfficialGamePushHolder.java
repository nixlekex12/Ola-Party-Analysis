package com.yy.im.module.room.holder;

import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.DontProguardClass;
import com.yy.im.module.room.data.OfficialGamePushInfo;
import java.util.Collections;
import org.json.JSONException;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ChatOfficialGamePushHolder extends ChatBaseHolder {
    private RecycleImageView mContentImg;
    private YYTextView mContentText;
    private OfficialGamePushInfo mGamePushInfo;
    private com.yy.im.model.a mItemData;
    private RecycleImageView mTitleIcon;
    private YYTextView mTitleText;

    class a extends BaseItemBinder<com.yy.im.model.a, ChatOfficialGamePushHolder> {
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
        protected ChatOfficialGamePushHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatOfficialGamePushHolder(r4.inflate(R.layout.im_item_official_game_push, r5, false), this.b);
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ ChatOfficialGamePushHolder a;

        b(ChatOfficialGamePushHolder r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            if (ChatOfficialGamePushHolder.access$000(this.a) != null) goto L5;
            return;
        L5:
            if (this.a.getEventCallback() == null) goto L9;
            this.a.getEventCallback().E(ChatOfficialGamePushHolder.access$000(this.a), this.a.getAdapterPosition(), (OfficialGamePushInfo) ChatOfficialGamePushHolder.access$000(this.a).a.getExtObj());
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ ChatOfficialGamePushHolder a;

        c(ChatOfficialGamePushHolder r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            ChatOfficialGamePushHolder.access$100(this.a, r2);
        }
    }

    class d implements com.yy.im.module.room.callback.a<androidx.core.util.d<String, Boolean>> {
        final /* synthetic */ ChatOfficialGamePushHolder a;

        d(ChatOfficialGamePushHolder r1) {
            this.a = r1;
        }

        public void a(androidx.core.util.d<String, Boolean> r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            if (r4.b == null) goto L12;
            ChatOfficialGamePushHolder.access$200(this.a).edit().putBoolean("game_push_notify" + r4.a, r4.b.booleanValue()).apply();
            if (r4.b.booleanValue() == false) goto L8;
            int r5 = R.string.short_tips_opened_notification;
        L9:
            com.yy.appbase.ui.toast.h.g(com.yy.base.utils.x0.k(r5), 0);
            return;
        L8:
            r5 = R.string.short_tips_hided_notification;
            goto L9
        }

        @Override // com.yy.im.module.room.callback.a
        public /* bridge */ /* synthetic */ void onResponse(androidx.core.util.d<String, Boolean> r1) {
            a(r1);
        }
    }

    class e implements com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a {
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h a;
        final /* synthetic */ boolean b;
        final /* synthetic */ ChatOfficialGamePushHolder c;

        e(ChatOfficialGamePushHolder r1, com.yy.framework.core.ui.dialog.frame.h r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a
        public void onClick() {
            this.a.a();
            ChatOfficialGamePushHolder r0 = this.c;
            ChatOfficialGamePushHolder.access$300(r0, ((OfficialGamePushInfo) ChatOfficialGamePushHolder.access$000(r0).a.getExtObj()).gid, this.b, ChatOfficialGamePushHolder.access$000(this.c));
        }
    }

    class f implements Runnable {
        final /* synthetic */ ImMessageDBBean a;
        final /* synthetic */ ChatOfficialGamePushHolder b;

        f(ChatOfficialGamePushHolder r1, ImMessageDBBean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = com.yy.base.utils.json.a.f(this.a.getReserve3()).optString("gameId");     // Catch: JSONException -> L4
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028013").p("function_id", "9").p("gid", r0).p("act_uid", String.valueOf(this.a.getUid())));     // Catch: JSONException -> L4
            return;
        L4:
            e = move-exception;
            com.yy.base.logger.m.e("ChatOfficialGamePushHol", e);
        }
    }

    public ChatOfficialGamePushHolder(View r1, com.yy.hiyo.mvp.base.h r2) {
        super(r1, r2);
        initViews();
    }

    static /* synthetic */ com.yy.im.model.a access$000(ChatOfficialGamePushHolder r0) {
        return r0.mItemData;
    }

    static /* synthetic */ void access$100(ChatOfficialGamePushHolder r0, View r1) {
        r0.showPopup(r1);
    }

    static /* synthetic */ SharedPreferences access$200(ChatOfficialGamePushHolder r0) {
        return r0.getPreference();
    }

    static /* synthetic */ void access$300(ChatOfficialGamePushHolder r0, String r1, boolean r2, com.yy.im.model.a r3) {
        r0.onToggleGamePush(r1, r2, r3);
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatOfficialGamePushHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new a(r1);
    }

    private SharedPreferences getPreference() {
        return com.yy.base.utils.g1.a.e(getContext(), "chat_office_game", 0);
    }

    private void onToggleGamePush(String r3, boolean r4, com.yy.im.model.a r5) {
        if (getEventCallback() != null) goto L5;
        return;
    L5:
        if (this.mItemData == null) goto L9;
        getEventCallback().C(r3, r4, new d(this), r5);
        return;
    }

    private void reportShowEvent(ImMessageDBBean r2) {
        com.yy.base.taskexecutor.u.q(new f(this, r2));
    }

    private void showBottomPopup(boolean r4, String r5) {
        com.yy.framework.core.ui.dialog.frame.h r0 = new com.yy.framework.core.ui.dialog.frame.h(getContext());
        r0.v(Collections.singletonList(new com.yy.framework.core.ui.dialog.popmenu.a(r5, new e(this, r0, r4))), true, true);
    }

    private void showPopup(View r3) {
        boolean r4 = getPreference().getBoolean("game_push_notify" + this.mGamePushInfo.gid, true);
        if (com.yy.base.utils.p1.k(this.mGamePushInfo.gid, "in_happay_wish") == true) goto L7;
        if (r4 == false) goto L6;
        int r0 = R.string.short_tips_im_hide_game_notify;
    L10:
        showBottomPopup(r4, com.yy.base.utils.x0.k(r0));
        return;
    L6:
        r0 = R.string.short_tips_im_show_game_notify;
        goto L10
    L7:
        if (r4 == false) goto L9;
        r0 = R.string.short_tips_im_hide_morning_notify;
        goto L10
    L9:
        r0 = R.string.short_tips_im_show_morning_notify;
        goto L10
    }

    public void initViews() {
        this.mTitleIcon = (RecycleImageView) this.itemView.findViewById(R.id.title_icon);
        this.mTitleText = (YYTextView) this.itemView.findViewById(R.id.title_text);
        this.mContentImg = (RecycleImageView) this.itemView.findViewById(R.id.content_img);
        this.mContentText = (YYTextView) this.itemView.findViewById(R.id.tv_content);
        b r0 = new b(this);
        this.mContentImg.setOnClickListener(r0);
        this.mContentText.setOnClickListener(r0);
        this.itemView.findViewById(R.id.tv_more).setOnClickListener(r0);
        this.itemView.findViewById(R.id.title_more).setOnClickListener(new c(this));
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r2) {
        super.setData(r2);
        if ((r2.a.getExtObj() instanceof OfficialGamePushInfo) == false) goto L6;
        reportShowEvent(r2.a);
        this.mItemData = r2;
        OfficialGamePushInfo r3 = (OfficialGamePushInfo) r2.a.getExtObj();
        this.mGamePushInfo = r3;
        com.yy.base.imageloader.g.Q(this.mTitleIcon, r3.contentImageUrl);
        this.mTitleText.setText(this.mGamePushInfo.title);
        com.yy.base.imageloader.g.Q(this.mContentImg, this.mGamePushInfo.contentImageUrl);
        this.mContentText.setText(this.mGamePushInfo.content);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
