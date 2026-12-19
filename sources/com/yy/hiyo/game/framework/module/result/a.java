package com.yy.hiyo.game.framework.module.result;

import com.yy.appbase.account.b;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.GameResultBean;
import com.yy.hiyo.game.framework.bean.GameResultWebBean;
import com.yy.hiyo.game.service.bean.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    public static GameResultBean a(GameResultWebBean r8, j r9) {
        if (r8 != null) goto L4;
    L65:
        ArrayList r10 = new ArrayList();
        Collection<UserInfoKS> r0 = r9.getAllUsers();
        long r1 = b.n();
        long r3 = 0;
        Iterator<UserInfoKS> r2 = r0.iterator();
    L67:
        if (r2.hasNext() == false) goto L72;
        long r5 = r2.next().uid;
        if (r5 == r1) goto L71;
        r3 = r5;
    L71:
        r10.add(String.valueOf(r5));
        goto L67
    L72:
        Collections.sort(r10);
        ArrayList r4 = new ArrayList();
        r4.add(String.valueOf(r3));
        Collections.sort(r4);
        ArrayList r6 = new ArrayList();
        r6.add(String.valueOf(r1));
        Collections.sort(r6);
        GameResultBean.Builder r7 = GameResultBean.newBuilder();
        r7.gameID(r9.getGameInfo().getGid()).users(r10).winners(r4).losers(r6).resultTime(Long.valueOf(System.currentTimeMillis()));
        return r7.build();
    L4:
        if (r8.getResult() == null) goto L65;
        if (r8.getResult().getUsers() == null) goto L65;
        if (r8.getResult().getResulttype() == null) goto L65;
        if (r8.getResult().getResulttype().equals("not_draw") == false) goto L48;
        m.o();
        if (r8.getResult().getWinners() != null) goto L16;
        return null;
    L16:
        List<String> r11 = r8.getResult().getUsers();
        List<String> r12 = r8.getResult().getWinners();
        if (r11 != null) goto L19;
    L21:
        if (r12 != null) goto L23;
    L25:
        ArrayList r13 = new ArrayList();
        if (r11 != null) goto L28;
    L33:
        if (r12 == null) goto L38;
        if (r12.size() <= 0) goto L38;
        r13.removeAll(r12);
    L38:
        if (r13.size() <= 0) goto L40;
        Collections.sort(r13);
    L40:
        GameResultBean.Builder r14 = GameResultBean.newBuilder();
        r14.gameID(r8.getResult().getGameid()).users(r8.getResult().getUsers()).resultTime(Long.valueOf(System.currentTimeMillis())).winners(r8.getResult().getWinners()).losers(r13);
        if (r8.getExt() == null) goto L46;
        if (p1.G(r8.getExt().getReason()) == false) goto L46;
        r14.exitReason(r8.getExt().getReason());
    L46:
        return r14.build();
    L28:
        if (r11.size() <= 0) goto L33;
        Iterator<String> r15 = r11.iterator();
    L31:
        if (r15.hasNext() == false) goto L33;
        r13.add(r15.next());
        goto L31
    L23:
        if (r12.size() <= 0) goto L25;
        Collections.sort(r12);
        goto L25
    L19:
        if (r11.size() <= 0) goto L21;
        Collections.sort(r11);
        goto L21
    L48:
        if (p1.k(r8.getResult().getResulttype(), "notstart") == false) goto L60;
        Collection<UserInfoKS> r16 = r9.getAllUsers();
        ArrayList r17 = new ArrayList();
        Iterator<UserInfoKS> r18 = r16.iterator();
    L51:
        if (r18.hasNext() == false) goto L53;
        r17.add(String.valueOf(r18.next().uid));
        goto L51
    L53:
        Collections.sort(r17);
        GameResultBean.Builder r19 = GameResultBean.newBuilder();
        r19.gameID(r8.getResult().getGameid()).users(r17).resultTime(Long.valueOf(System.currentTimeMillis())).draw(true);
        if (r8.getExt() == null) goto L59;
        if (p1.G(r8.getExt().getReason()) == false) goto L59;
        r19.exitReason(r8.getExt().getReason());
    L59:
        return r19.build();
    L60:
        Collections.sort(r8.getResult().getUsers());
        GameResultBean.Builder r20 = GameResultBean.newBuilder();
        r20.gameID(r8.getResult().getGameid()).users(r8.getResult().getUsers()).resultTime(Long.valueOf(System.currentTimeMillis())).draw(true);
        List<String> r21 = r8.getResult().getScore();
        if (r21 == null) goto L64;
        r20.score(r21);
    L64:
        return r20.build();
    }
}
