package com.yy.hiyo.channel.base;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import biz.CInfo;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.utils.y0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelPermissionData;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.NoticeResp;
import com.yy.hiyo.channel.base.bean.s0;
import com.yy.hiyo.channel.base.service.h0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.webservice.event.JsEvent;
import common.Page;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import net.ihago.channel.srv.mgr.FamilyTheme;
import net.ihago.channel.srv.mgr.Notify;
import net.ihago.money.api.family.GetFamilyProfileRes;
import net.ihago.room.api.rrec.SongChannel;

/* JADX INFO: loaded from: classes6.dex */
public interface l extends com.hgrouter.service.b {

    public interface a<T> {
        void onResult(T r1);
    }

    public interface b {
        void a(String r1, BaseImMsg r2, boolean r3);
    }

    public interface c {
        void Ej();

        void WH(String r1, s0 r2);

        void j8(String r1, int r2);

        void x6();

        void zC(HashMap<String, s0> r1);
    }

    public interface d {
        void a(String r1, String r2, String r3);

        void b(long r1, String r3);
    }

    public interface e {
        void a(int r1, String r2, Exception r3);

        void b(MyChannelControlConfig r1);
    }

    public interface f {
        void a(int r1, Exception r2);

        void b(ArrayList<MyJoinChannelItem> r1);
    }

    public interface g {
        void onFail(int r1, String r2);

        void onSuccess(List<SongChannel> r1);
    }

    public interface h {
        void a(int r1, String r2, Exception r3);

        void b(HashMap<Long, String> r1);

        void c(HashMap<Long, String> r1, List<Integer> r2);
    }

    public static class i {
        public boolean a;
        public int b;

        public i(boolean r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        public static i a() {
            return new i(false, 0);
        }
    }

    public interface j<I, O> extends androidx.arch.core.util.a<I, O> {
        boolean a();
    }

    ArrayList<MyJoinChannelItem> Aa(long r1, i r3, f r4);

    void CF();

    void Cb(com.yy.hiyo.channel.base.callback.h r1);

    void DJ(com.yy.appbase.callback.b<MyJoinChannelItem> r1);

    void DK(HashSet<String> r1, com.yy.hiyo.channel.base.callback.c r2);

    void Dm(com.yy.hiyo.channel.module.recommend.base.bean.n r1, List<com.yy.appbase.recommend.bean.c> r2);

    void E3(String r1, int r2);

    void El(long r1, Page r3, com.yy.appbase.callback.b<com.yy.appbase.recommend.bean.j> r4);

    JsEvent[] F(com.yy.framework.core.m r1);

    MyChannelControlConfig FK();

    void Fh(@NonNull String r1, @Nullable com.yy.appbase.callback.b<Void> r2);

    void Fl(com.yy.hiyo.channel.base.callback.h r1);

    void H0(String r1, com.yy.appbase.callback.b<GetFamilyProfileRes> r2);

    LiveData<y0<ChannelPermissionData>> HI(boolean r1, boolean r2, boolean r3, String r4);

    @Nullable
    MyJoinChannelItem Hy();

    void Is(Long r1, List<com.yy.appbase.recommend.bean.c> r2);

    void J0(EnterParam r1, com.yy.hiyo.channel.base.service.j.c r2);

    void Jh(String r1, boolean r2, double r3, double r5, com.yy.appbase.callback.b<Boolean> r7);

    @Nullable
    GroupChatClassificationData Lg(int r1);

    void Lv(List<String> r1, com.yy.appbase.callback.b<List<com.yy.hiyo.channel.base.bean.plugins.d>> r2);

    void N3(boolean r1, boolean r2, List<Long> r3, h r4);

    void Pj(com.yy.hiyo.channel.base.bean.create.a r1, com.yy.hiyo.channel.base.service.j.a r2);

    void Pt(com.yy.hiyo.channel.base.lifecyle.a r1);

    void SJ(e r1);

    void Sy(int r1, g r2);

    @Nullable
    com.yy.hiyo.channel.base.service.j T0();

    void U8(com.yy.appbase.callback.b<List<GroupChatClassificationData>> r1);

    void Us(com.yy.appbase.callback.b<Boolean> r1);

    void Wu(b r1);

    void XL(String r1, String r2, long r3, d r5);

    @Nullable
    List<GroupChatClassificationData> Z5();

    void bw(com.yy.hiyo.channel.base.lifecyle.a r1);

    void c8(a<List<String>> r1);

    void dH(c r1);

    com.yy.hiyo.channel.base.callback.k dg();

    void e5(String r1);

    void gK(@NonNull String r1, @Nullable com.yy.appbase.callback.b<Void> r2);

    void hx(com.yy.appbase.callback.b<List<com.yy.appbase.recommend.bean.j>> r1);

    ArrayList<MyJoinChannelItem> jJ(long r1, f r3);

    void ji(HashSet<String> r1, com.yy.hiyo.channel.base.callback.l r2);

    void jp(boolean r1, Long r2, List<com.yy.appbase.recommend.bean.c> r3);

    boolean n1(com.yy.hiyo.channel.module.recommend.base.bean.n r1);

    com.yy.hiyo.channel.base.callback.forwardjoinnotify.b nA();

    ChannelDetailInfo nL(CInfo r1, int r2, List<String> r3);

    com.yy.hiyo.channel.base.callback.i oj();

    void op(ArrayList<Notify> r1, com.yy.appbase.callback.b<List<com.yy.hiyo.channel.base.bean.q>> r2);

    boolean ox();

    void pJ(long r1, long r3, long r5, com.yy.appbase.callback.b<NoticeResp> r7);

    void qp(e r1);

    ArrayList<MyJoinChannelItem> s7(f r1, boolean r2);

    LiveData<y0<Boolean>> sp(boolean r1);

    void tJ(com.yy.appbase.callback.b<List<FamilyTheme>> r1);

    com.yy.hiyo.channel.base.service.j tm(String r1);

    void uj(com.yy.hiyo.channel.module.recommend.base.bean.n r1, List<com.yy.appbase.recommend.bean.c> r2);

    void vj(com.yy.hiyo.channel.base.bean.i r1);

    void vw(int r1, com.yy.appbase.callback.b<GroupChatClassificationData> r2);

    void wD(com.yy.hiyo.channel.base.callback.f r1);

    void wI(h0 r1);

    ArrayList<MyJoinChannelItem> zu(f r1, boolean r2, @Nullable androidx.arch.core.util.a<MyJoinChannelItem, Boolean> r3);
}
