package com.yy.hiyo.im.session;

import android.view.View;
import com.yy.appbase.data.SubAccountDBBean;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface h {

    public interface a {
        void a(List<Object> r1);

        ChatSession b(String r1);

        void c(String r1);

        com.yy.hiyo.im.session.localpush.d d();

        List<ChatSession> e();

        void f(List<SubAccountDBBean> r1);

        void g(@NotNull ChatSession r1, boolean r2, boolean r3);

        void h(ChatSession r1);

        void i(ChatSession r1);

        com.yy.hiyo.im.session.interfaces.f j();

        void k(ChatSession r1);

        void l(ChatSession r1, boolean r2);

        void m(com.yy.hiyo.im.session.model.b r1, int r2);

        void n(ChatSession r1);

        void o(ChatSession r1);

        void p(ChatSession r1);

        void q(ChatSession r1);

        boolean r();

        void s(ChatSession r1);
    }

    void a();

    void b();

    com.yy.hiyo.im.session.bean.e c();

    void d(ChatSession r1);

    long f(ChatSession r1);

    boolean g(ChatSession r1);

    int h(ChatSession r1);

    com.yy.hiyo.im.session.bean.f i();

    void j(ChatSession r1, View r2, int r3, int r4);

    boolean k(ChatSession r1);

    void l(List<ChatSession> r1, List<ChatSession> r2);

    void m(ChatSession r1, View r2, int r3, int r4);

    void n(ChatSession r1, UserOnlineDBBean r2);

    void onHide();

    void onShow();
}
