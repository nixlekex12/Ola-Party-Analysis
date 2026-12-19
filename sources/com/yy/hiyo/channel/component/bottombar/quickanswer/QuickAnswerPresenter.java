package com.yy.hiyo.channel.component.bottombar.quickanswer;

import android.text.TextUtils;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.featurelog.d;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.component.bottombar.quickanswer.ui.e;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class QuickAnswerPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {
    private l h;

    class a implements QuickAnswerManager.f {
        final /* synthetic */ QuickAnswerPresenter a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bottombar.quickanswer.QuickAnswerPresenter$a$a, reason: collision with other inner class name */
        class C1265a implements e.c {
            final /* synthetic */ String a;
            final /* synthetic */ a b;

            C1265a(a r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.ui.e.c
            public void a(String r5) {
                if (QuickAnswerPresenter.kf(this.b.a) == null) goto L8;
                if (QuickAnswerPresenter.mf(this.b.a) == null) goto L8;
                this.b.a.ef().getPanelLayer().jc(QuickAnswerPresenter.kf(this.b.a), true);
            L8:
                if (TextUtils.isEmpty(r5) == false) goto L11;
                d.b("FTquickAnswer", "onClick msg null", new Object[0]);
                return;
            L11:
                IPublicScreenModulePresenter r0 = (IPublicScreenModulePresenter) this.b.a.getPresenter(IPublicScreenModulePresenter.class);
                if (r0 != null) goto L14;
            L20:
                d.b("FTquickAnswer", "onClick chatPresenter null", new Object[0]);
                return;
            L14:
                if (r0.pf() == null) goto L20;
                RoomTrack.INSTANCE.reportQuickClick(this.b.a.e(), this.a, r5);
                PureTextMsg r6 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().Q(this.b.a.e(), r5, this.b.a.getChannel().t3().d4());
                if (r6 == null) goto L22;
                r0.pf().w6(r6);
                return;
            }

            @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.ui.e.c
            public void b() {
                if (QuickAnswerPresenter.kf(this.b.a) != null) goto L5;
                return;
            L5:
                if (QuickAnswerPresenter.nf(this.b.a) == null) goto L9;
                this.b.a.ef().getPanelLayer().jc(QuickAnswerPresenter.kf(this.b.a), true);
                return;
            }
        }

        class b extends l.f {
            final /* synthetic */ a a;

            b(a r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
            public void o9(l r1) {
            }
        }

        a(QuickAnswerPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.QuickAnswerManager.f
        public void c(String r4, List<String> r5) {
            if (((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getDialogLinkManager() == null) goto L5;
            ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getDialogLinkManager().a();
        L5:
            if (r5 != null) goto L7;
        L16:
            d.b("FTquickAnswer", "onQuickAnswerClick result null", new Object[0]);
            ToastUtils.l(QuickAnswerPresenter.jf(this.a), R.string.tips_null_quick_answer);
            return;
        L7:
            if (r5.size() == 0) goto L16;
            if (QuickAnswerPresenter.kf(this.a) != null) goto L12;
            QuickAnswerPresenter.lf(this.a, new l(QuickAnswerPresenter.jf(this.a)));
        L12:
            e r0 = new e(QuickAnswerPresenter.jf(this.a), r5, new C1265a(this, r4));
            RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, -2);
            r6.addRule(12);
            QuickAnswerPresenter.kf(this.a).setShowAnim(QuickAnswerPresenter.kf(this.a).createBottomShowAnimation());
            QuickAnswerPresenter.kf(this.a).setHideAnim(QuickAnswerPresenter.kf(this.a).createBottomHideAnimation());
            QuickAnswerPresenter.kf(this.a).setContent(r0, r6);
            QuickAnswerPresenter.kf(this.a).setListener(new b(this));
            if (QuickAnswerPresenter.pf(this.a) == null) goto L18;
            RoomTrack.INSTANCE.reportQuickPanelShow(this.a.e(), r4);
            this.a.ef().getPanelLayer().xc(QuickAnswerPresenter.kf(this.a), true);
            return;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.QuickAnswerManager.f
        public void onFail(int r1, String r2) {
            if (((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getDialogLinkManager() == null) goto L6;
            ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getDialogLinkManager().a();
            return;
        }
    }

    public QuickAnswerPresenter() {
    }

    private FragmentActivity getContext() {
        return ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
    }

    static /* synthetic */ FragmentActivity jf(QuickAnswerPresenter r0) {
        return r0.getContext();
    }

    static /* synthetic */ l kf(QuickAnswerPresenter r0) {
        return r0.h;
    }

    static /* synthetic */ l lf(QuickAnswerPresenter r0, l r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ c mf(QuickAnswerPresenter r0) {
        return r0.bf();
    }

    static /* synthetic */ c nf(QuickAnswerPresenter r0) {
        return r0.bf();
    }

    static /* synthetic */ c pf(QuickAnswerPresenter r0) {
        return r0.bf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.h = null;
    }

    public void qf() {
        m0 r0 = new m0();
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager() == null) goto L6;
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager().x(r0);
    L6:
        if (ChannelDefine.g(getChannel().R2().yf().mode) == false) goto L8;
        String r1 = getChannel().R2().yf().getPluginId();
    L9:
        RoomTrack.INSTANCE.reportQuickEnterClick(e(), r1);
        QuickAnswerManager.INSTANCE.getQuickAnswer(getContext(), r1, new a(this));
        return;
    L8:
        r1 = "";
        goto L9
    }
}
