package com.yy.game.gamemodule.teamgame.teammatch.ui.base;

import android.view.View;
import com.yy.hiyo.game.base.teamgame.IInviteCallback;
import com.yy.hiyo.game.base.teamgame.InviteItem;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.ui.base.a$a, reason: collision with other inner class name */
    public interface InterfaceC0956a {
        void a();

        void a3();

        void b();

        void d();

        void u2();
    }

    void E();

    void I();

    boolean P();

    View getChatBtn();

    void i();

    void q();

    void setBarrageBtnShow(boolean r1);

    void setCenterBtnShow(boolean r1);

    void setInviteCallback(IInviteCallback r1);

    void setInviteDatas(List<InviteItem> r1);

    void setInviteTotalGone(boolean r1);

    void setInviteViewShow(boolean r1);

    void setMatchGuideVisible(boolean r1);

    void setMatching(boolean r1);

    void setUiCallback(InterfaceC0956a r1);

    void setVisibility(int r1);

    void v();
}
