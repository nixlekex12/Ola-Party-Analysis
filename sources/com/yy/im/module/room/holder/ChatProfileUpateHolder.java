package com.yy.im.module.room.holder;

import android.os.Message;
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
import com.yy.hiyo.im.base.data.ListDataState;
import com.yy.im.chatim.IMContext;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class ChatProfileUpateHolder extends ChatBaseHolder {
    private YYTextView mContent;
    private int mType;

    class a implements View.OnClickListener {
        final /* synthetic */ com.yy.hiyo.mvp.base.h a;
        final /* synthetic */ ChatProfileUpateHolder b;

        a(ChatProfileUpateHolder r1, com.yy.hiyo.mvp.base.h r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r8) {
            if ((this.a instanceof IMContext) == false) goto L6;
            long r0 = System.currentTimeMillis();
            com.yy.base.utils.d1.x("avatar_edit_close_time_" + com.yy.appbase.account.b.n(), r0);
            long r3 = com.yy.base.utils.d1.n("avatar_edit_close_count_" + com.yy.appbase.account.b.n(), 0) + 1;
            com.yy.base.utils.d1.x("avatar_edit_close_count_" + com.yy.appbase.account.b.n(), r3);
            com.yy.base.logger.m.l("ChatProfileUpateHolder", "close current: " + r0 + ", closeCount: " + r3, new Object[0]);
            ArrayList r9 = new ArrayList();
            r9.add(this.b.getData());
            ((IMContext) this.a).A().wf(r9);
            ((IMContext) this.a).A().Df(new com.yy.hiyo.im.base.data.e(r9, ListDataState.DEL));
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "profile_complete_close").p("profile_complete_type", String.valueOf(ChatProfileUpateHolder.access$000(this.b))));
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ ChatProfileUpateHolder a;

        b(ChatProfileUpateHolder r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            if (com.yy.hiyo.login.base.utils.a.a(34) == false) goto L5;
            return;
        L5:
            long r0 = System.currentTimeMillis();
            com.yy.base.utils.d1.x("avatar_edit_click_" + com.yy.appbase.account.b.n(), r0);
            com.yy.base.logger.m.l("ChatProfileUpateHolder", "edit current: " + r0, new Object[0]);
            int r6 = ChatProfileUpateHolder.access$000(this.a);
            if (r6 != 2) goto L8;
        L10:
            Message r7 = Message.obtain();
            r7.what = com.yy.appbase.a.v;
            r7.arg1 = 10;
            r7.arg2 = -1;
            com.yy.framework.core.v.r().v(r7);
        L11:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "profile_complete_click").p("profile_complete_type", String.valueOf(ChatProfileUpateHolder.access$000(this.a))));
            return;
        L8:
            if (r6 == 3) goto L10;
            com.yy.framework.core.v.r().a(com.yy.hiyo.user.base.e.f);
            goto L11
        }
    }

    class c extends BaseItemBinder<com.yy.im.model.a, ChatProfileUpateHolder> {
        final /* synthetic */ com.yy.hiyo.mvp.base.h b;

        c(com.yy.hiyo.mvp.base.h r1) {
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
        protected ChatProfileUpateHolder q(@NonNull LayoutInflater r4, @NonNull ViewGroup r5) {
            return new ChatProfileUpateHolder(r4.inflate(R.layout.item_im_user_profile_update_card, r5, false), this.b);
        }
    }

    public ChatProfileUpateHolder(View r4, com.yy.hiyo.mvp.base.h r5) {
        super(r4, r5);
        View r0 = r4.findViewById(R.id.iiupuc_close);
        YYTextView r1 = (YYTextView) r4.findViewById(R.id.iiupuc_edit);
        this.mContent = (YYTextView) r4.findViewById(R.id.iiupuc_content);
        r0.setOnClickListener(new a(this, r5));
        r1.setOnClickListener(new b(this));
    }

    static /* synthetic */ int access$000(ChatProfileUpateHolder r0) {
        return r0.mType;
    }

    public static BaseItemBinder<com.yy.im.model.a, ChatProfileUpateHolder> getBinder(com.yy.hiyo.mvp.base.h r1) {
        return new c(r1);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(com.yy.im.model.a r5) {
        super.setData(r5);
        String r6 = r5.a.getTag();
        com.yy.base.logger.m.l("ChatProfileUpateHolder", "setData type: " + r6, new Object[0]);
        int r0 = R.string.user_avatar_guide_tips_one;
        if (r6 != null) goto L7;
        this.mType = 0;
    L5:
        YYTextView r7 = this.mContent;
    L6:
        r7.setText(r0);
        return;
    L7:
        int r8 = com.yy.base.utils.p1.V(r6);
        this.mType = r8;
        if (r8 != 2) goto L10;
        r7 = this.mContent;
        r0 = R.string.user_avatar_guide_tips_two;
        goto L6
    L10:
        if (r8 != 3) goto L5;
        r7 = this.mContent;
        r0 = R.string.user_avatar_guide_tips_three;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
