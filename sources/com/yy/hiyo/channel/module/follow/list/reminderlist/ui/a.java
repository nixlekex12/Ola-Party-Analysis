package com.yy.hiyo.channel.module.follow.list.reminderlist.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.bean.i1;
import net.ihago.channel.srv.edge.NoticeChannelInfo;

/* JADX INFO: loaded from: classes7.dex */
public class a extends BaseItemBinder.ViewHolder<i1> {
    private RecycleImageView b;
    private YYTextView c;
    private YYTextView d;
    private YYTextView f;
    private YYTextView g;
    private YYFrameLayout h;
    private c i;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.follow.list.reminderlist.ui.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC1400a implements View.OnClickListener {
        final /* synthetic */ a a;

        ViewOnClickListenerC1400a(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (a.s(this.a) == null) goto L6;
            a.s(this.a).a(this.a.getData());
            return;
        }
    }

    class b extends BaseItemBinder<i1, a> {
        final /* synthetic */ c b;

        b(c r1) {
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
        protected a q(@NonNull LayoutInflater r3, @NonNull ViewGroup r4) {
            a r5 = new a(r3.inflate(R.layout.reminder_list_item_channel, r4, false));
            r5.v(this.b);
            return r5;
        }
    }

    public interface c {
        void a(i1 r1);
    }

    public a(View r2) {
        super(r2);
        this.b = (RecycleImageView) r2.findViewById(R.id.iv_avatar);
        this.c = (YYTextView) r2.findViewById(R.id.tv_nick);
        this.d = (YYTextView) r2.findViewById(R.id.tv_sitting);
        this.f = (YYTextView) r2.findViewById(R.id.tv_room_name);
        this.g = (YYTextView) r2.findViewById(R.id.tv_people_count);
        this.h = (YYFrameLayout) r2.findViewById(R.id.fl_friend_tag);
        r2.setOnClickListener(new ViewOnClickListenerC1400a(this));
    }

    static /* synthetic */ c s(a r0) {
        return r0.i;
    }

    public static BaseItemBinder t(c r1) {
        return new b(r1);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(i1 r1) {
        u(r1);
    }

    public void u(i1 r6) {
        super.setData(r6);
        NoticeChannelInfo r0 = r6.a();
        if (r0 == null) goto L12;
        this.f.setText(r0.channel_name);
        this.g.setText("" + r0.player_num);
        if (r0.on_seat.booleanValue() == false) goto L7;
        this.d.setVisibility(0);
    L9:
        if (r0.is_friends.booleanValue() == false) goto L11;
        this.h.setVisibility(0);
        goto L12
    L11:
        this.h.setVisibility(8);
        goto L12
    L7:
        this.d.setVisibility(8);
    L12:
        UserInfoKS r7 = r6.c();
        if (r7 == null) goto L16;
        this.c.setText(r7.nick);
        g.S(this.b, r7.avatar + x1.s(75), 0, com.yy.appbase.ui.utils.b.a(r7.sex));
        return;
    }

    public void v(c r1) {
        this.i = r1;
    }
}
