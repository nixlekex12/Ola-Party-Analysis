package com.yy.hiyo.channel.module.follow.list.reminderlist;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.appbase.data.n;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.i1;
import com.yy.hiyo.channel.module.roomrecordpage.k;
import com.yy.hiyo.channel.service.media.l;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.channel.srv.edge.NoticeChannelInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class ReminderListPresenter extends BasePresenter<h> implements d {
    private t<n<i1>> a;
    private t<Integer> b;
    private c c;
    private e d;

    class a implements com.yy.hiyo.channel.follow.a<n<i1>> {
        final /* synthetic */ ReminderListPresenter a;

        a(ReminderListPresenter r1) {
            this.a = r1;
        }

        public void a(@NotNull n<i1> r4) {
            ReminderListPresenter.Xe(this.a).u();
            ReminderListPresenter.Ye(this.a).q(r4);
            ReminderListPresenter.Ze(this.a).q(Integer.valueOf(r4.c()));
            com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "关注提醒列表刷新成功, %s", new Object[]{r4});
            List<i1> r5 = r4.a();
            if (r.f(r5) == true) goto L21;
            ArrayList r0 = new ArrayList();
            Iterator<i1> r6 = r5.iterator();
        L6:
            if (r6.hasNext() == false) goto L12;
            NoticeChannelInfo r1 = r6.next().a();
            if (r1 == null) goto L6;
            if (p1.G(r1.channel_id) == false) goto L6;
            r0.add(r1.channel_id);
            goto L6
        L12:
            l.b(r0);
            return;
        }

        @Override // com.yy.hiyo.channel.follow.a
        public void onFail(int r3, String r4) {
            ReminderListPresenter.Xe(this.a).u();
            ReminderListPresenter.Ye(this.a).q(null);
            com.yy.base.featurelog.d.a("FTVoiceRoomFollow", "关注提醒列表刷新失败, code = %d, msg = %s", new Object[]{Integer.valueOf(r3), r4});
        }

        @Override // com.yy.hiyo.channel.follow.a
        public /* bridge */ /* synthetic */ void onSuccess(@NotNull n<i1> r1) {
            a(r1);
        }
    }

    class b implements com.yy.hiyo.channel.follow.a<n<i1>> {
        final /* synthetic */ ReminderListPresenter a;

        b(ReminderListPresenter r1) {
            this.a = r1;
        }

        public void a(@NotNull n<i1> r3) {
            ReminderListPresenter.Xe(this.a).u();
            ReminderListPresenter.Ye(this.a).q(r3);
            com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "关注提醒列表加载下一页成功, %s", new Object[]{r3});
        }

        @Override // com.yy.hiyo.channel.follow.a
        public void onFail(int r3, String r4) {
            ReminderListPresenter.Xe(this.a).u();
            ReminderListPresenter.Ye(this.a).q(null);
            com.yy.base.featurelog.d.a("FTVoiceRoomFollow", "关注提醒列表加载下一页失败, code = %d, msg = %s", new Object[]{Integer.valueOf(r3), r4});
        }

        @Override // com.yy.hiyo.channel.follow.a
        public /* bridge */ /* synthetic */ void onSuccess(@NotNull n<i1> r1) {
            a(r1);
        }
    }

    public ReminderListPresenter() {
        this.a = new t();
        this.b = new t();
        this.c = new com.yy.hiyo.channel.module.follow.list.reminderlist.b();
    }

    static /* synthetic */ e Xe(ReminderListPresenter r0) {
        return r0.d;
    }

    static /* synthetic */ t Ye(ReminderListPresenter r0) {
        return r0.a;
    }

    static /* synthetic */ t Ze(ReminderListPresenter r0) {
        return r0.b;
    }

    @Override // com.yy.hiyo.channel.module.follow.list.reminderlist.d
    public void Q3() {
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "关注提醒列表刷新", new Object[0]);
        this.c.a(new a(this));
    }

    @Override // com.yy.hiyo.channel.module.follow.list.reminderlist.d
    public void Td(e r1) {
        this.d = r1;
    }

    public void af(long r2, com.yy.appbase.common.e<Long> r4) {
        k.a.b(r2, r4);
    }

    public void bf(long r2) {
        k.a.c(r2);
    }

    public boolean cf(long r2) {
        return k.a.d(r2);
    }

    public void df(com.yy.appbase.common.e<List<Long>> r2) {
        k.a.e(r2);
    }

    @Override // com.yy.hiyo.channel.module.follow.list.reminderlist.d
    public LiveData<Integer> g7() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.module.follow.list.reminderlist.d
    public LiveData<n<i1>> s() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.module.follow.list.reminderlist.d
    public void zb() {
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "关注提醒列表加载下一页", new Object[0]);
        this.c.b(new b(this));
    }
}
