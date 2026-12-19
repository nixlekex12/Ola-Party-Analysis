package com.yy.hiyo.channel.module.follow.list.reminderlist.ui;

import androidx.annotation.Nullable;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.data.n;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.i1;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.channel.module.follow.list.reminderlist.ReminderListPresenter;
import com.yy.hiyo.channel.module.follow.list.reminderlist.d;
import com.yy.hiyo.channel.module.follow.list.reminderlist.e;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.relation.base.widget.BaseListEmptyView;
import com.yy.hiyo.relation.base.widget.BaseListWindow;

/* JADX INFO: loaded from: classes7.dex */
public class ReminderListWindow extends BaseListWindow implements e {
    private final d o;

    class a implements com.yy.hiyo.channel.module.follow.list.reminderlist.ui.a.c {
        final /* synthetic */ ReminderListWindow a;

        a(ReminderListWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.follow.list.reminderlist.ui.a.c
        public void a(i1 r5) {
            if (r5 != null) goto L4;
            return;
        L4:
            if (r5.a() == null) goto L9;
            EnterParam r0 = EnterParam.of(r5.a().channel_id).Z(11).o0("follow_uid", "" + r5.a().uid).V();
            r0.enterUid = r5.a().uid.longValue();
            r0.entryInfo = new EntryInfo(FirstEntType.FOLLOWING, "-1", "-1");
            r0.setExtra("pluginType", r5.a().plugin_type);
            r0.setExtra("live_cover_url", r5.a().avatar);
            ((t) ServiceManagerProxy.d().U(t.class)).zd(r0);
            com.yy.hiyo.channel.base.hiido.b.l();
            return;
        }
    }

    class b implements u<Integer> {
        final /* synthetic */ ReminderListWindow a;

        b(ReminderListWindow r1) {
            this.a = r1;
        }

        public void a(@Nullable Integer r2) {
            ReminderListWindow.Vc(this.a, r2.intValue());
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable Integer r1) {
            a(r1);
        }
    }

    class c implements u<n<i1>> {
        final /* synthetic */ ReminderListWindow a;

        c(ReminderListWindow r1) {
            this.a = r1;
        }

        public void a(@Nullable n<i1> r2) {
            ReminderListWindow.Yc(this.a, r2);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable n<i1> r1) {
            a(r1);
        }
    }

    public ReminderListWindow(h r2, g0 r3) {
        super(r2, r3, "ReminderListWindow");
        d r4 = (d) r2.getPresenter(ReminderListPresenter.class);
        this.o = r4;
        r4.Td(this);
        ad();
    }

    static /* synthetic */ void Vc(ReminderListWindow r0, int r1) {
        r0.setListCount(r1);
    }

    static /* synthetic */ void Yc(ReminderListWindow r0, n r1) {
        r0.setPageData(r1);
    }

    private void ad() {
        this.o.g7().j(getMvpContext().G2(), new b(this));
        this.o.s().j(getMvpContext().G2(), new c(this));
    }

    @Override // com.yy.hiyo.relation.base.widget.BaseListWindow
    protected void Jc() {
        this.o.Q3();
    }

    @Override // com.yy.hiyo.relation.base.widget.BaseListWindow
    protected void Kc(BaseListEmptyView r3) {
        r3.T(R.drawable.img_list_empty, "", "");
    }

    @Override // com.yy.hiyo.relation.base.widget.BaseListWindow
    protected void Mc() {
        this.o.zb();
    }

    @Override // com.yy.hiyo.relation.base.widget.BaseListWindow
    protected void Nc() {
        this.o.Q3();
    }

    @Override // com.yy.hiyo.relation.base.widget.BaseListWindow
    protected void Oc() {
        super.Oc();
        this.j.w(i1.class, com.yy.hiyo.channel.module.follow.list.reminderlist.ui.a.t(new a(this)));
    }

    @Override // com.yy.hiyo.relation.base.widget.BaseListWindow, com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
    }

    @Override // com.yy.hiyo.channel.module.follow.list.reminderlist.e
    public void u() {
        Ac();
    }
}
