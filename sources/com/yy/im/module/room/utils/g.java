package com.yy.im.module.room.utils;

import android.text.TextUtils;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GamePlayInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class g {

    class a implements Comparator<GamePlayInfo> {
        a() {
        }

        public int a(GamePlayInfo r3, GamePlayInfo r4) {
            if (r3.getPlayCount() != r4.getPlayCount()) goto L7;
            return 0;
        L7:
            if (r3.getPlayCount() <= r4.getPlayCount()) goto L9;
            return -1;
        L9:
            return 1;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(GamePlayInfo r1, GamePlayInfo r2) {
            return a(r1, r2);
        }
    }

    public static List<GameInfo> a(List<GamePlayInfo> r7, List<GameInfo> r8) {
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        if (r7 != null) goto L5;
        r7 = new ArrayList();
    L5:
        int r3 = 0;
    L7:
        if (r3 >= r7.size()) goto L13;
        GamePlayInfo r4 = r7.get(r3);
        if (r4.getPlayCount() < 4) goto L11;
        r1.add(r4);
    L11:
        r3 = r3 + 1;
        goto L7
    L13:
        if (r1.isEmpty() == true) goto L15;
        Collections.sort(r1, new a());
    L15:
        if (r8 != null) goto L17;
        r8 = new ArrayList();
    L17:
        int r9 = 0;
    L19:
        if (r9 >= r1.size()) goto L39;
        GameInfo r5 = ((GamePlayInfo) r1.get(r9)).getGameInfo();
        if (r5 == null) goto L37;
        if (TextUtils.isEmpty(r5.getGid()) == true) goto L37;
        int r6 = 0;
    L27:
        if (r6 >= r8.size()) goto L37;
        GameInfo r10 = r8.get(r6);
        if (r10 == null) goto L36;
        if (TextUtils.isEmpty(r10.getGid()) == true) goto L36;
        if (r10.getGid().equals(r5.getGid()) == false) goto L36;
        r0.add(r5);
    L36:
        r6 = r6 + 1;
    L37:
        r9 = r9 + 1;
        goto L19
    L39:
        if (r0.size() >= 8) goto L58;
        int r11 = 0;
    L42:
        if (r11 >= r8.size()) goto L58;
        GameInfo r12 = r8.get(r11);
        int r13 = 0;
    L45:
        if (r13 >= r0.size()) goto L52;
        GameInfo r14 = (GameInfo) r0.get(r13);
        if (r14 == null) goto L51;
        if (r14.getGid().equals(r12.getGid()) == false) goto L51;
        boolean r15 = true;
    L53:
        if (r15 == true) goto L57;
        r0.add(r12);
        if (r0.size() >= 8) goto L58;
    L57:
        r11 = r11 + 1;
    L51:
        r13 = r13 + 1;
        goto L45
    L52:
        r15 = false;
    L58:
        return r0;
    }
}
