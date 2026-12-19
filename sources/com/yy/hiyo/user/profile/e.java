package com.yy.hiyo.user.profile;

import android.view.View;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.hiyo.user.profile.bbs.NewProfileBbsPresenter;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface e extends com.yy.framework.core.ui.g0 {
    void AE();

    void Az();

    void BM();

    void Bo(List<com.yy.framework.core.ui.dialog.popmenu.a> r1);

    boolean En();

    void Eu();

    void O0();

    void OF();

    void Uj();

    void Uq(boolean r1, int r2, View r3);

    void VA();

    ProfileMusicPresenterVM Vi();

    void Zw(String r1);

    void d2(com.yy.hiyo.user.profile.bean.b r1);

    boolean dr();

    void gE();

    long getUid();

    int kD();

    void lf(View r1, List<String> r2, int r3, int r4);

    void mz();

    void onBack();

    void p();

    void pF(RelationInfo r1);

    void q8();

    void si();

    NewProfileBbsPresenter sr();

    void wj();

    List<GameHistoryBean> yd(List<GameHistoryBean> r1);
}
