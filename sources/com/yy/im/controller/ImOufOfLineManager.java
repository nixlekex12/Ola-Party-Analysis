package com.yy.im.controller;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.OutOfLineBean;
import com.yy.appbase.data.j;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.g1;
import com.yy.base.utils.r;
import com.yy.framework.core.d0;
import com.yy.framework.core.k;
import com.yy.hiyo.im.base.o;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final enum ImOufOfLineManager extends Enum<ImOufOfLineManager> {
    private static final /* synthetic */ ImOufOfLineManager[] $VALUES = null;
    public static final ImOufOfLineManager INSTANCE = null;
    private boolean isAddGoSettingMessage;
    private boolean isInRoom;
    private boolean isNeedWriteDate;
    private boolean isNeedWriteRepeatNumShow;
    private boolean isNeedWriteSensitiveNumShow;
    private boolean isReply;
    private boolean isShowGoSettingPrompt;
    private boolean isTodayFirstShow;
    private String keyId;
    private j<OutOfLineBean> mDbBox;
    private UserInfoKS mMyUserInfo;
    private HashMap<String, OutOfLineBean> mOutOfLineData;
    private com.yy.im.module.room.callback.a<OutOfLineBean> mOutOfLineListener;
    private UserInfoKS mTargetUserInfo;
    private boolean repeatNumShow;
    private int repeatShowTimes;
    private boolean sensitiveNumShow;
    private int sensitiveShowTimes;

    class a implements j.l<OutOfLineBean> {
        final /* synthetic */ ImOufOfLineManager a;

        a(ImOufOfLineManager r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(ArrayList<OutOfLineBean> r4) {
            Iterator<OutOfLineBean> r5 = r4.iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            OutOfLineBean r0 = r5.next();
            ImOufOfLineManager.access$000(this.a).put(r0.seq, r0);
            goto L4
        }
    }

    class b implements Runnable {
        final /* synthetic */ OutOfLineBean a;
        final /* synthetic */ ImOufOfLineManager b;

        b(ImOufOfLineManager r1, OutOfLineBean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImOufOfLineManager.access$100(this.b).onResponse(this.a);
        }
    }

    class c implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ ArrayList b;
        final /* synthetic */ com.yy.im.module.room.callback.a c;
        final /* synthetic */ k d;
        final /* synthetic */ ImOufOfLineManager f;

        class a extends Handler {
            final /* synthetic */ c a;

            a(c r1, Looper r2) {
                this.a = r1;
                super(r2);
            }

            @Override // android.os.Handler
            public void handleMessage(Message r2) {
                super.handleMessage(r2);
                Object r3 = r2.obj;
                if ((r3 instanceof Boolean) == false) goto L8;
                boolean r4 = ((Boolean) r3).booleanValue();
                com.yy.im.module.room.callback.a r0 = this.a.c;
                if (r0 == null) goto L9;
                r0.onResponse(Boolean.valueOf(r4));
                return;
            L9:
                return;
            }
        }

        c(ImOufOfLineManager r1, long r2, ArrayList r4, com.yy.im.module.room.callback.a r5, k r6) {
            this.f = r1;
            this.a = r2;
            this.b = r4;
            this.c = r5;
            this.d = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bundle r0 = new Bundle();
            r0.putLong("targetUid", this.a);
            r0.putStringArrayList("textList", this.b);
            Message r1 = Message.obtain();
            r1.setData(r0);
            r1.what = d0.a;
            r1.arg1 = 0;
            r1.replyTo = new Messenger(new a(this, Looper.getMainLooper()));
            this.d.sendMessage(r1);
        }
    }

    static {
        ImOufOfLineManager r0 = new ImOufOfLineManager("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new ImOufOfLineManager[]{r0};
    }

    private ImOufOfLineManager(String r1, int r2) {
        super(r1, r2);
        this.isTodayFirstShow = true;
        this.isShowGoSettingPrompt = true;
        this.repeatNumShow = true;
        this.sensitiveNumShow = true;
        this.isNeedWriteRepeatNumShow = true;
        this.isNeedWriteSensitiveNumShow = true;
        this.isNeedWriteDate = true;
        this.isAddGoSettingMessage = true;
    }

    static /* synthetic */ HashMap access$000(ImOufOfLineManager r0) {
        return r0.mOutOfLineData;
    }

    static /* synthetic */ com.yy.im.module.room.callback.a access$100(ImOufOfLineManager r0) {
        return r0.mOutOfLineListener;
    }

    private Relation getFollowStatus() {
        if (this.mTargetUserInfo == null) goto L5;
        com.yy.hiyo.relation.base.a r0 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r0 != null) goto L11;
        return Relation.NONE;
    L11:
        return r0.zE(this.mTargetUserInfo.uid).getRelation();
    L5:
        return Relation.NONE;
    }

    private SharedPreferences getPreference() {
        return g1.a.e(g.b, "im_out_of_line", 0);
    }

    private void updateActionAt(long r4) {
        getPreference().edit().putInt("CLICK_AT" + r4 + "_" + com.yy.appbase.account.b.n(), Calendar.getInstance().get(6)).apply();
    }

    public static ImOufOfLineManager valueOf(String r1) {
        return (ImOufOfLineManager) Enum.valueOf(ImOufOfLineManager.class, r1);
    }

    public static ImOufOfLineManager[] values() {
        return (ImOufOfLineManager[]) $VALUES.clone();
    }

    public boolean getIsAddGoSettingMessage() {
        return this.isAddGoSettingMessage;
    }

    @Nullable
    public OutOfLineBean getOutOfLine(String r2) {
        HashMap<String, OutOfLineBean> r0 = this.mOutOfLineData;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get(r2);
    }

    public void hideAll() {
        HashMap<String, OutOfLineBean> r0 = this.mOutOfLineData;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L16;
        Set<String> r1 = this.mOutOfLineData.keySet();
        ArrayList r2 = new ArrayList(this.mOutOfLineData.size());
        Iterator<String> r3 = r1.iterator();
    L8:
        if (r3.hasNext() == false) goto L10;
        String r4 = r3.next();
        r2.add(this.mOutOfLineData.get(r4).seq);
        goto L8
    L10:
        j<OutOfLineBean> r5 = this.mDbBox;
        if (r5 == null) goto L17;
        r5.x(r2);
        return;
    L17:
        return;
    }

    public void initIsTodayDate() {
        if (this.mMyUserInfo != null) goto L5;
    L18:
        m.d("ImOufOfLineManager", "initIsTodayDate fail, mMyUserInfo or mTargetUserInfo is null", new Object[0]);
        return;
    L5:
        if (this.mTargetUserInfo == null) goto L18;
        this.repeatNumShow = true;
        this.sensitiveNumShow = true;
        this.isNeedWriteRepeatNumShow = true;
        this.isNeedWriteSensitiveNumShow = true;
        this.isNeedWriteDate = true;
        this.isTodayFirstShow = true;
        this.isShowGoSettingPrompt = true;
        this.keyId = this.mMyUserInfo.uid + "and" + this.mTargetUserInfo.uid;
        StringBuilder r3 = new StringBuilder();
        r3.append(this.keyId);
        r3.append("date");
        String r4 = d1.o(r3.toString());
        if (TextUtils.isEmpty(r4) == false) goto L10;
    L12:
        this.isTodayFirstShow = true;
        d1.u(this.keyId + "repeatNumShow", true);
        d1.u(this.keyId + "sensitiveNumShow", true);
    L13:
        this.repeatNumShow = d1.g(this.keyId + "repeatNumShow", true);
        this.sensitiveNumShow = d1.g(this.keyId + "sensitiveNumShow", true);
        if (d1.e(com.yy.appbase.account.b.n() + "match_gender") == false) goto L16;
        this.isShowGoSettingPrompt = false;
    L16:
        m.l("ImOufOfLineManager", "initIsTodayDate keyId= %s, repeatNumShow = %s, sensitiveNumShow = %s, isShowGoSettingPrompt = %s, isTodayFirstShow = %s", new Object[]{this.keyId, Boolean.valueOf(this.repeatNumShow), Boolean.valueOf(this.sensitiveNumShow), Boolean.valueOf(this.isShowGoSettingPrompt), Boolean.valueOf(this.isTodayFirstShow)});
        return;
    L10:
        if (com.yy.base.utils.m.s(Calendar.getInstance(), com.yy.base.utils.m.u(r4, "yyyy-MM-dd").getTime()) == false) goto L12;
        this.isTodayFirstShow = false;
        goto L13
    }

    public boolean isClickedToday(long r4) {
        int r5 = getPreference().getInt("CLICK_AT" + r4 + "_" + com.yy.appbase.account.b.n(), -1);
        int r0 = Calendar.getInstance().get(6);
        if (r5 == (-1)) goto L6;
        if (r0 != r5) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isFriend(long r1) {
        if (getFollowStatus() != Relation.FRIEND) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isOutOfLine(@Nonnull ImMessageDBBean r5, long r6) {
        if (m.o() == true) goto L6;
        m.o();
    L6:
        if (this.mOutOfLineData != null) goto L8;
        return false;
    L8:
        if (r5.getMsgId() == 0) goto L22;
        String r7 = String.valueOf(r5.getMsgId());
        HashMap<String, OutOfLineBean> r8 = this.mOutOfLineData;
        if (r8 == null) goto L13;
        OutOfLineBean r9 = r8.get(r7);
    L15:
        if (r.e(r7) == true) goto L20;
        if (r9 == null) goto L21;
        return true;
    L21:
        return false;
    L20:
        return false;
    L13:
        r9 = null;
        goto L15
    L22:
        return false;
    }

    public boolean isRepeatSensitiveShow(ImMessageDBBean r7) {
        if (this.mMyUserInfo != null) goto L5;
    L36:
        return false;
    L5:
        if (this.mTargetUserInfo == null) goto L36;
        if (r7 == null) goto L36;
        if (getFollowStatus() == Relation.NONE) goto L36;
        if (this.isShowGoSettingPrompt == false) goto L36;
        if (getFollowStatus() == Relation.FRIEND) goto L36;
        if (com.yy.base.utils.m.s(Calendar.getInstance(), r7.getSendTime()) == false) goto L36;
        UserInfoKS r0 = this.mMyUserInfo;
        if (r0.sex != UserInfoKS.FEMALE) goto L36;
        if (r0 == null) goto L36;
        if (r7.getUid() == this.mMyUserInfo.uid) goto L36;
        int r8 = this.repeatShowTimes;
        if (r8 >= 5) goto L36;
        if (this.repeatNumShow == false) goto L36;
        if (this.isReply == true) goto L36;
        int r9 = r8 + 1;
        this.repeatShowTimes = r9;
        if (r9 != 5) goto L36;
        if (this.isNeedWriteDate == false) goto L33;
        d1.y(this.keyId + "date", com.yy.base.utils.m.j());
        this.isNeedWriteDate = false;
    L33:
        if (this.isNeedWriteRepeatNumShow == false) goto L35;
        d1.u(this.keyId + "repeatNumShow", false);
        this.isNeedWriteRepeatNumShow = false;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "tips_show").p("act_uid", String.valueOf(this.mTargetUserInfo.uid)));
    L35:
        return true;
    }

    public boolean isSensitiveShow(ImMessageDBBean r5) {
        if (r5 == null) goto L8;
        if (com.yy.base.utils.m.s(Calendar.getInstance(), r5.getSendTime()) == true) goto L8;
        return false;
    L8:
        if (this.mMyUserInfo != null) goto L10;
    L34:
        m.d("ImOufOfLineManager", "isSensitiveShow fail, mMyUserInfo or mTargetUserInfo or relationship is null", new Object[0]);
        return false;
    L10:
        if (this.mTargetUserInfo == null) goto L34;
        if (getFollowStatus() == Relation.NONE) goto L34;
        if (this.isShowGoSettingPrompt == true) goto L17;
    L33:
        return false;
    L17:
        if (getFollowStatus() == Relation.FRIEND) goto L33;
        if (this.mMyUserInfo.sex != UserInfoKS.FEMALE) goto L33;
        int r6 = this.sensitiveShowTimes;
        if (r6 >= 3) goto L33;
        if (this.sensitiveNumShow == false) goto L33;
        int r7 = r6 + 1;
        this.sensitiveShowTimes = r7;
        if (r7 != 3) goto L33;
        if (this.isNeedWriteDate == false) goto L30;
        d1.y(this.keyId + "date", com.yy.base.utils.m.j());
        this.isNeedWriteDate = false;
    L30:
        if (this.isNeedWriteSensitiveNumShow == false) goto L32;
        d1.u(this.keyId + "sensitiveNumShow", false);
        this.isNeedWriteSensitiveNumShow = false;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "tips_show").p("act_uid", String.valueOf(this.mTargetUserInfo.uid)));
    L32:
        return true;
    }

    public boolean isShowOutOfLineUi(@Nonnull ImMessageDBBean r5, long r6) {
        if (isClickedToday(r6) == false) goto L5;
        return false;
    L5:
        if (this.mOutOfLineData != null) goto L7;
        return false;
    L7:
        if (r5.getMsgId() == 0) goto L28;
        String r7 = String.valueOf(r5.getMsgId());
        HashMap<String, OutOfLineBean> r8 = this.mOutOfLineData;
        if (r8 == null) goto L12;
        OutOfLineBean r9 = r8.get(r7);
    L14:
        if (r.e(r7) == true) goto L24;
        if (r9 != null) goto L17;
        return false;
    L17:
        if (r9.isShowInUi == true) goto L19;
        return false;
    L19:
        if (r9.isNeverShow == true) goto L27;
        return true;
    L27:
        return false;
    L24:
        return false;
    L12:
        r9 = null;
        goto L14
    L28:
        return false;
    }

    public void onBlock(long r1, @Nullable com.yy.im.module.room.callback.a<Boolean> r3) {
        updateActionAt(r1);
    }

    public void onNoMoreNoticeToday(long r1) {
        updateActionAt(r1);
    }

    public void onReceiveOutOfLine(o r8) {
        m.l("ImOufOfLineManager", "onReceiveOutOfLine %s, isInRoom %b", new Object[]{r8, Boolean.valueOf(this.isInRoom)});
        OutOfLineBean r0 = (OutOfLineBean) com.yy.base.utils.json.a.j(r8.t().optString("ofl"), OutOfLineBean.class);     // Catch: Exception -> L19
        if (r0 == null) goto L6;
        long r4 = r0.uid;     // Catch: Exception -> L19
    L7:
        boolean r5 = isClickedToday(r4);     // Catch: Exception -> L19
        m.l("ImOufOfLineManager", "onReceiveOutOfLine %b", new Object[]{Boolean.valueOf(r5)});     // Catch: Exception -> L19
        if (r0 != null) goto L10;
        return;
    L10:
        if (r.e(r0.seq) == true) goto L25;
        if (r5 == true) goto L26;
        r0.isShowInUi = this.isInRoom;     // Catch: Exception -> L19
        r0.outOfLineSeq = r8.m();     // Catch: Exception -> L19
        this.mOutOfLineData.put(r0.seq, r0);     // Catch: Exception -> L19
        j<OutOfLineBean> r9 = this.mDbBox;     // Catch: Exception -> L19
        if (r9 == null) goto L16;
        r9.u(r0);     // Catch: Exception -> L19
    L16:
        if (this.mOutOfLineListener == null) goto L27;
        u.W(new b(this, r0));     // Catch: Exception -> L19
        return;
    L27:
        return;
    L26:
        return;
    L25:
        return;
    L6:
        r4 = 0;
    L19:
        e = move-exception;
        m.e("ImOufOfLineManager", e);
    }

    public void onReportOutOfLine(@Nonnull k r16, long r17, List<com.yy.hiyo.im.base.data.c> r19, int r20, com.yy.im.module.room.callback.a<Boolean> r21) {
        updateActionAt(r17);
        ArrayList r4 = new ArrayList();
        int r1 = r20 - 1;
        int r6 = 0;
    L3:
        if (r1 < 0) goto L10;
        if (r6 >= 30) goto L10;
        ImMessageDBBean r9 = r19.get(r1).a();
        if (r9.getUid() != r17) goto L9;
        r6 = r6 + 1;
        com.yy.hiyo.report.base.i r10 = new com.yy.hiyo.report.base.i();
        r10.b(r9.getUuid());
        r10.a(r9.getContent());
        r10.c(r9.getSendTime() / 1000);
        r4.add(com.yy.base.utils.json.a.o(r10));
    L9:
        r1 = r1 - 1;
    L10:
        m.l("ImOufOfLineManager", "onReportOutOfLine content %s", new Object[]{r4});
        u.q(new c(this, r17, r4, r21, r16));
    }

    public void onRoomEnter() {
        this.isInRoom = true;
    }

    public void onRoomExit() {
        this.isInRoom = false;
        this.mOutOfLineListener = null;
    }

    public void resetAllTimes() {
        this.repeatShowTimes = 0;
        this.sensitiveShowTimes = 0;
        this.isReply = false;
    }

    public void resetRepeatTimes(ImMessageDBBean r5) {
        if (this.mMyUserInfo != null) goto L5;
        return;
    L5:
        if (r5.getUid() != this.mMyUserInfo.uid) goto L9;
        this.repeatShowTimes = 0;
        this.isReply = true;
        return;
    }

    public void setDbBox(j<OutOfLineBean> r2) {
        this.mDbBox = r2;
        this.mOutOfLineData = new HashMap(1);
        j<OutOfLineBean> r3 = this.mDbBox;
        if (r3 == null) goto L6;
        r3.F(new a(this));
        return;
    }

    public void setIsAddGoSettingMessage(boolean r1) {
        this.isAddGoSettingMessage = r1;
    }

    public void setOutOfLineListener(com.yy.im.module.room.callback.a<OutOfLineBean> r1) {
        this.mOutOfLineListener = r1;
    }

    public void updateDb(@Nonnull OutOfLineBean r3) {
        j<OutOfLineBean> r0 = this.mDbBox;
        if (r0 == null) goto L6;
        r0.U(r3, false);
        return;
    }

    public void updateUserInfo(UserInfoKS r1, UserInfoKS r2) {
        this.mMyUserInfo = r1;
        this.mTargetUserInfo = r2;
    }
}
