package com.yy.hiyo.share.base;

import android.content.DialogInterface;
import com.yy.socialplatformbase.data.ShareData;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface c extends com.hgrouter.service.b {
    com.yy.hiyo.share.base.dataprovider.d Ah(String r1);

    void Bl(int r1, n r2, h r3);

    Map<String, String> Bz(String r1);

    void FA();

    List<a> FN(f r1);

    boolean HF(int r1);

    String HM(String r1, String r2);

    void IC(int r1, ShareData r2, @Nullable g r3);

    void IJ(int r1, ShareData r2, g r3);

    boolean Iw();

    void LB(int r1, n r2, @Nullable g r3);

    void Md(String r1, b r2);

    void VE(int r1, n r2);

    String Vc(String r1);

    String WC();

    void eD(int r1, String r2, String r3, String r4, String r5);

    void fH(f r1, com.yy.socialplatformbase.callback.l r2, @Nullable g r3);

    void ib(f r1, p r2, DialogInterface.OnDismissListener r3);

    void iu(int r1, ShareData r2);

    void preload();

    List<a> r0(f r1);

    boolean sj(int r1);

    void t3(f r1, p r2);

    void tv(o r1, j r2, DialogInterface.OnDismissListener r3);

    void yN(e r1, DialogInterface.OnDismissListener r2);

    void zr(com.yy.hiyo.share.base.bean.c r1, ShareData r2, g r3);
}
