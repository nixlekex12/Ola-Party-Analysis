package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import net.ihago.room.srv.follow.EPath;

/* JADX INFO: loaded from: classes5.dex */
public class j7 extends RecyclerView.a0 {
    private static String h = "TeamUpFriendViewHolder";
    private RoundImageView b;
    private RoundImageView c;
    private com.yy.base.event.kvo.helper.a d;
    private long f;
    private String g;

    class a implements com.yy.appbase.service.callback.t {
        final /* synthetic */ j7 a;

        a(j7 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r4, long r5) {
            com.yy.base.logger.m.d(j7.t(), "onError code:" + r5 + ", reason: " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r5) {
            com.yy.base.logger.m.l(j7.t(), "onUISuccess", new Object[0]);
            if (r5 != null) goto L5;
            return;
        L5:
            if (r5.isEmpty() == true) goto L9;
            com.yy.base.imageloader.g.Q(j7.u(this.a), r5.get(0).avatar + com.yy.base.utils.x1.s(75));
            return;
        }
    }

    static {
    }

    public j7(View r3) {
        super(r3);
        this.d = new com.yy.base.event.kvo.helper.a(this);
        this.f = 0;
        this.g = "";
        this.b = (RoundImageView) r3.findViewById(R.id.iv_user);
        this.c = (RoundImageView) r3.findViewById(R.id.bt_follow);
        r3.setOnClickListener(new i7(this));
    }

    private /* synthetic */ void lambda$new$0(View r7) {
        if (this.f == 0) goto L6;
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).Bd(this.f, EPath.PATH_VOICE.getValue(), null, null);
        w();
        return;
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    private void onFollowStatusChanged(com.yy.base.event.kvo.b r2) {
        RelationInfo r3 = (RelationInfo) r2.t();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isFollow() == false) goto L7;
        RoundImageView r4 = this.c;
        int r0 = R.drawable.icon_latent_friend_follow;
    L8:
        com.yy.base.imageloader.g.P(r4, r0);
        return;
    L7:
        r4 = this.c;
        r0 = R.drawable.icon_latent_friend_un_follow;
        goto L8
    }

    public static /* synthetic */ void s(j7 r0, View r1) {
        r0.lambda$new$0(r1);
    }

    static /* synthetic */ String t() {
        return h;
    }

    static /* synthetic */ RoundImageView u(j7 r0) {
        return r0.b;
    }

    private void w() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_click").p("follow_enter_type", "45").p("gid", this.g));
    }

    public void v(long r7, String r9) {
        if (ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class) == null) goto L7;
        RelationInfo r1 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(r7);
        if (r1 == null) goto L7;
        this.d.d(r1);
    L7:
        this.f = r7;
        this.g = r9;
        UserInfoKS r10 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r7);
        if (r10.ver <= 0) goto L10;
        com.yy.base.imageloader.g.Q(this.b, r10.avatar + com.yy.base.utils.x1.s(75));
        return;
    L10:
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).EB(r7, new a(this));
    }
}
