package com.yy.hiyo.channel.service.data;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import biz.UserInfo;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelDynamicInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelTag;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.bean.FamilyGateInfo;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.n;
import com.yy.hiyo.channel.base.bean.p;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.base.service.z;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;

/* JADX INFO: loaded from: classes7.dex */
public class f {
    private ChannelDetailInfo a;
    private boolean b;
    private long c;
    private com.yy.hiyo.channel.service.request.a d;
    private List<WeakReference<y.b>> e;
    private final d f;
    private com.yy.hiyo.channel.service.data.a g;
    private final l h;
    private y.b i;
    private final String j;

    class a implements y.f {
        final /* synthetic */ y.f a;
        final /* synthetic */ f b;

        a(f r1, y.f r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.f
        public void a(String r2, int r3, String r4, Exception r5) {
            y.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r3, r4, r5);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.y.f
        public void b(String r7, p r8, List<Integer> r9, List<Integer> r10, ThemeItemBean r11) {
            y.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r7, r8, r9, r10, r11);
            return;
        }
    }

    class b implements y.b {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void Hc(String r1, long r2) {
            z.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void aa(String r1, String r2) {
            z.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void e4(String r1, List r2) {
            z.c(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public /* synthetic */ void g5(String r1, ChannelDetailInfo r2) {
            z.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.y.b
        public void g9(String r9, p r10, List<Integer> r11, List<Integer> r12, ThemeItemBean r13) {
            if (f.e(this.a) != null) goto L5;
            return;
        L5:
            if (f.e(this.a).size() == 0) goto L27;
            Iterator r0 = f.e(this.a).iterator();
        L9:
            if (r0.hasNext() == false) goto L28;
            WeakReference r1 = (WeakReference) r0.next();
            if (r1 == null) goto L9;
            if (r1.get() == null) goto L9;
            y.b r2 = (y.b) r1.get();
            if (r2 == null) goto L9;
            r2.g9(r9, r10, r11, r12, r13);
            goto L9
        L28:
            return;
        }
    }

    class c implements com.yy.hiyo.channel.base.a.b {
        final /* synthetic */ String a;
        final /* synthetic */ long b;
        final /* synthetic */ y.c c;
        final /* synthetic */ f d;

        c(f r1, String r2, long r3, y.c r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        @Override // com.yy.hiyo.channel.base.a.b
        public void a(String r2, int r3, String r4, Exception r5) {
            ChannelDetailInfo r6 = this.d.o(this.a);
            if (r6 == null) goto L7;
            y.c r0 = this.c;
            if (r0 == null) goto L7;
            r0.b(this.a, r6);
        L11:
            if (ChannelDefine.a == true) goto L14;
            com.yy.base.logger.m.d("FTRoomGroupDataService", this.a + ",getChannelDetailInfo errorCode:%d,errorTips:%s", new Object[]{Integer.valueOf(r3), r4});
            return;
        L14:
            return;
        L7:
            y.c r7 = this.c;
            if (r7 == null) goto L11;
            r7.a(this.a, r3, r4, r5);
            goto L11
        }

        @Override // com.yy.hiyo.channel.base.a.b
        public void b(ChannelInfo r7, int r8) {
            if (f.f(this.d) == null) goto L13;
            if (r7 == null) goto L21;
            if (r7.isValidData() == false) goto L21;
            com.yy.base.logger.m.l("FTRoomGroupDataService", "getGroupDetailInfo curJoinData not null  " + this.a + " " + this.d.hashCode() + r7, new Object[0]);
            if (r7.theme == null) goto L10;
        L12:
            f.f(this.d).baseInfo = r7;
            goto L21
        L10:
            if (f.f(this.d).baseInfo == null) goto L12;
            r7.theme = f.f(this.d).baseInfo.theme;
        L21:
            if (0 != f.f(this.d).baseInfo.showUid) goto L23;
            f.f(this.d).baseInfo.showUid = this.b;
        L23:
            ChannelDetailInfo r9 = this.d.o(this.a);
            if (r9 == null) goto L26;
            r9.dynamicInfo.topOnlines = r8;
            com.yy.hiyo.channel.service.entered.a.a.b(this.a, r9);
        L26:
            if (r9 != null) goto L28;
        L32:
            y.c r10 = this.c;
            if (r10 == null) goto L36;
            r10.a(this.a, -1, "", new RuntimeException("No cid info, may be channel has deleted!"));
        L36:
            if (ChannelDefine.a == true) goto L39;
            com.yy.base.logger.m.l("FTRoomGroupDataService", this.a + ",getChannelDetailInfo:%s", new Object[]{r9});
            return;
        L39:
            return;
        L28:
            if (r9.baseInfo == null) goto L32;
            y.c r11 = this.c;
            if (r11 == null) goto L32;
            r11.b(this.a, r9);
            goto L36
        L13:
            com.yy.base.logger.m.l("FTRoomGroupDataService", "getGroupDetailInfo " + this.a + " " + this.d.hashCode() + " " + r7, new Object[0]);
            if (u.O() == true) goto L19;
            IllegalStateException r0 = new IllegalStateException();
            if (com.yy.base.utils.g.e() == true) goto L18;
            com.yy.base.logger.m.c("FTRoomGroupDataService", "getGroupDetailInfo is not in main thread ", r0, new Object[0]);
            goto L19
        L18:
            throw r0;
        L19:
            f.g(this.d, new ChannelDetailInfo());
            f.f(this.d).baseInfo = r7;
            f.f(this.d).dynamicInfo = new ChannelDynamicInfo();
            goto L21
        }
    }

    public interface d {
        com.yy.hiyo.channel.base.service.j getParent();
    }

    f(String r3, l r4, d r5) {
        this.c = -1;
        this.j = r3;
        this.h = r4;
        this.f = r5;
        this.d = new com.yy.hiyo.channel.service.request.a();
    }

    private void G(ChannelDetailInfo r3) {
        ChannelTag r4 = r3.baseInfo.tag;
        ChannelTagItem r0 = r4.getFirstTag();
        if (r0.getTagId().isEmpty() == false) goto L5;
        return;
    L5:
        if (r0.getName().isEmpty() == false) goto L9;
        r4.inflate(new com.yy.hiyo.channel.service.data.c(this));
        return;
    }

    public static /* synthetic */ Unit a(f r0, String r1, ChannelTag r2) {
        return r0.t(r1, r2);
    }

    public static /* synthetic */ Unit b(f r0, String r1, ChannelTag r2) {
        return r0.s(r1, r2);
    }

    public static /* synthetic */ void c(f r0) {
        r0.q();
    }

    public static /* synthetic */ Unit d(f r0, ChannelTag r1) {
        return r0.r(r1);
    }

    static /* synthetic */ List e(f r0) {
        return r0.e;
    }

    static /* synthetic */ ChannelDetailInfo f(f r0) {
        return r0.a;
    }

    static /* synthetic */ ChannelDetailInfo g(f r0, ChannelDetailInfo r1) {
        r0.a = r1;
        return r1;
    }

    private com.yy.hiyo.channel.service.data.a k() {
        if (this.g != null) goto L6;
        this.g = new com.yy.hiyo.channel.service.data.a(this.j, this.d, this.h);
    L6:
        return this.g;
    }

    private /* synthetic */ void q() {
        com.yy.hiyo.channel.service.data.a r0 = this.g;
        if (r0 == null) goto L6;
        r0.k();
        return;
    }

    private /* synthetic */ Unit r(ChannelTag r1) {
        ChannelDetailInfo r2 = this.a;
        if (r2 == null) goto L11;
        ChannelInfo r3 = r2.baseInfo;
        if (r3 == null) goto L12;
        String r4 = r3.gid;
        if (r4 == null) goto L13;
        x(r4);
        return null;
    L13:
        return null;
    L12:
        return null;
    L11:
        return null;
    }

    private /* synthetic */ Unit s(String r1, ChannelTag r2) {
        x(r1);
        return null;
    }

    private /* synthetic */ Unit t(String r1, ChannelTag r2) {
        x(r1);
        return null;
    }

    private void u(String r4) {
        List<WeakReference<y.b>> r0 = this.e;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() == 0) goto L27;
        Iterator<WeakReference<y.b>> r1 = this.e.iterator();
    L9:
        if (r1.hasNext() == false) goto L28;
        WeakReference<y.b> r2 = r1.next();
        if (r2 == null) goto L9;
        if (r2.get() == null) goto L9;
        y.b r3 = r2.get();
        if (r3 == null) goto L9;
        r3.g5(r4, o(r4));
        goto L9
    L28:
        return;
    }

    private void v(String r3, long r4) {
        List<WeakReference<y.b>> r0 = this.e;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() == 0) goto L23;
        Iterator<WeakReference<y.b>> r1 = this.e.iterator();
    L9:
        if (r1.hasNext() == false) goto L24;
        WeakReference<y.b> r2 = r1.next();
        if (r2 == null) goto L9;
        y.b r5 = r2.get();
        if (r5 == null) goto L9;
        r5.Hc(r3, r4);
        goto L9
    L24:
        return;
    }

    private void w(String r3, List<UserInfo> r4) {
        List<WeakReference<y.b>> r0 = this.e;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() == 0) goto L23;
        Iterator<WeakReference<y.b>> r1 = this.e.iterator();
    L9:
        if (r1.hasNext() == false) goto L24;
        WeakReference<y.b> r2 = r1.next();
        if (r2 == null) goto L9;
        y.b r5 = r2.get();
        if (r5 == null) goto L9;
        r5.e4(r3, r4);
        goto L9
    L24:
        return;
    }

    private void x(String r1) {
        u(r1);
    }

    void A(String r1) {
    }

    void B(String r4) {
        if (r.f(this.e) == false) goto L5;
        return;
    L5:
        Iterator<WeakReference<y.b>> r0 = this.e.iterator();
    L7:
        if (r0.hasNext() == false) goto L11;
        y.b r1 = r0.next().get();
        if (r1 == null) goto L7;
        r1.aa(this.j, r4);
        goto L7
    }

    void C() {
        com.yy.hiyo.channel.service.data.a r0 = this.g;
        if (r0 == null) goto L6;
        r0.l();
        return;
    }

    void D(String r2, long r3) {
        com.yy.hiyo.channel.service.data.a r0 = this.g;
        if (r0 == null) goto L6;
        r0.m(r2, r3);
        return;
    }

    public void E(boolean r2) {
        if (r2 == true) goto L7;
        com.yy.hiyo.channel.service.data.a r0 = this.g;
        if (r0 == null) goto L8;
        r0.n(r2);
        return;
    L8:
        return;
    }

    public void F(y.b r4) {
        if (r4 == null) goto L23;
        List<WeakReference<y.b>> r0 = this.e;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.size() <= 0) goto L25;
        k().o(r4);
        Iterator<WeakReference<y.b>> r1 = this.e.iterator();
    L10:
        if (r1.hasNext() == false) goto L26;
        WeakReference<y.b> r2 = r1.next();
        if (r2 == null) goto L10;
        if (r2.get() != r4) goto L10;
        this.e.remove(r2);
        return;
    L26:
        return;
    L25:
        return;
    }

    void H(String r3, int r4, int r5) {
        ChannelDetailInfo r0 = o(r3);
        if (r0 == null) goto L14;
        ChannelInfo r1 = r0.baseInfo;
        if (r1.firstType == r4) goto L7;
    L9:
        r1.firstType = r4;
        r1.secondType = r5;
        if (ChannelDefine.a == true) goto L12;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, update category firstType:%d secondType:%d", new Object[]{r3, Integer.valueOf(r4), Integer.valueOf(r5)});
    L12:
        x(r3);
        return;
    L7:
        if (r1.secondType != r5) goto L9;
        return;
    }

    void I(String r3, String r4) {
        ChannelDetailInfo r0 = o(r3);
        if (r0 != null) goto L5;
        return;
    L5:
        if (p1.k(r4, r0.baseInfo.avatar) == true) goto L13;
        r0.baseInfo.avatar = r4;
        if (ChannelDefine.a == true) goto L10;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, updateAvatar:%s", new Object[]{r3, r4});
    L10:
        x(r3);
        return;
    }

    void J(String r1, int r2, long r3) {
        ChannelDetailInfo r4 = o(r1);
        if (r4 == null) goto L11;
        ChannelInfo r5 = r4.baseInfo;
        if (r2 == r5.guestSpeakLimitBitmask) goto L13;
        r5.guestSpeakLimitBitmask = r2;
        x(r1);
        if (ChannelDefine.a == true) goto L12;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, guestSpeakLimitBitmask:%d", new Object[]{r1, Integer.valueOf(r2)});
        return;
    L12:
        return;
    L13:
        return;
    }

    public void K(String r3, boolean r4) {
        if (this.a.baseInfo.gid.equals(r3) == false) goto L6;
        com.yy.base.logger.m.l("ChannelModel", "updateChannelNickSwitch gid:%s, switch:%s", new Object[]{r3, Boolean.valueOf(r4)});
        this.a.baseInfo.isShowChannelNick = r4;
        return;
    }

    void L(String r2, int r3, int r4) {
        ChannelInfo r0 = o(r2).baseInfo;
        r0.postSyncRole = r3;
        r0.postSyncContent = r4;
        x(r2);
        if (ChannelDefine.a == true) goto L6;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, role:%s", new Object[]{r2, Integer.valueOf(r3)});
        return;
    }

    void M(String r2, int r3, int r4, int r5) {
        ChannelInfo r0 = o(r2).baseInfo;
        r0.postSyncRole = r3;
        r0.postSyncContent = r4;
        r0.postOperRole = r5;
        x(r2);
        if (ChannelDefine.a == true) goto L6;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, role:%s, topPerm:%s", new Object[]{r2, Integer.valueOf(r3), Integer.valueOf(r5)});
        return;
    }

    void N(String r2, int r3) {
        ChannelDetailInfo r0 = o(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.baseInfo.channelShowPermit = r3;
        x(r2);
        if (ChannelDefine.a == true) goto L9;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, updateChannelShowPermit:%d", new Object[]{Integer.valueOf(r3)});
        return;
    }

    public void O(String r3, boolean r4) {
        if (this.a.baseInfo.gid.equals(r3) == false) goto L6;
        com.yy.base.logger.m.l("ChannelModel", "updateChannelTitleSwitch gid:%s, switch:%s", new Object[]{r3, Boolean.valueOf(r4)});
        this.a.baseInfo.isShowChannelTitle = r4;
        return;
    }

    void P(String r3, int r4, String r5) {
        ChannelDetailInfo r0 = o(r3);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.baseInfo.version = r4;
        x(r3);
        if (ChannelDefine.a == true) goto L9;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, updateChannelVersion:%s, topCid:%s", new Object[]{r3, Integer.valueOf(r4), r5});
        return;
    }

    void Q(String r1, int r2, long r3) {
        ChannelDetailInfo r4 = o(r1);
        if (r4 == null) goto L11;
        ChannelInfo r5 = r4.baseInfo;
        if (r2 == r5.voiceEnterMode) goto L13;
        r5.voiceEnterMode = r2;
        x(r1);
        if (ChannelDefine.a == true) goto L12;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, voiceEnterMode:%d", new Object[]{r1, Integer.valueOf(r2)});
        return;
    L12:
        return;
    L13:
        return;
    }

    void R(String r8, FamilyGateInfo r9) {
        ChannelDetailInfo r0 = o(r8);
        if (r0 != null) goto L6;
        return;
    L6:
        if (r9.getDuration() == (-1)) goto L9;
        r0.baseInfo.joinActiveTime = r9.getDuration();
    L9:
        if (r9.getWealth() == (-1)) goto L12;
        r0.baseInfo.joinPayLevel = r9.getWealth();
    L12:
        if (r9.getActiveDay() == (-1)) goto L15;
        r0.baseInfo.joinActiveDays = r9.getActiveDay();
    L15:
        if (r9.getActiveMic() == (-1)) goto L18;
        r0.baseInfo.joinActiveMic = r9.getActiveMic();
    L18:
        if (r9.isOpen() == null) goto L20;
        r0.baseInfo.joinConditionOr = Boolean.valueOf(!r9.isOpen().booleanValue());
    L20:
        x(r8);
    }

    void S(String r3, long r4) {
        ChannelDetailInfo r0 = o(r3);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.baseInfo.showUid = r4;
        if (ChannelDefine.a == true) goto L9;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, updateGroupPartyShowUid: %s", new Object[]{r3, Long.valueOf(r4)});
        return;
    }

    void T(String r3, String r4) {
        ChannelDetailInfo r0 = o(r3);
        if (r0 != null) goto L5;
        return;
    L5:
        if (p1.k(r4, r0.baseInfo.intro) == true) goto L13;
        r0.baseInfo.intro = r4;
        x(r3);
        if (ChannelDefine.a == true) goto L12;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, announcement:%s", new Object[]{r3, r4});
        return;
    L12:
        return;
    }

    void U(String r1, String r2, String r3, int r4, long r5) {
        ChannelDetailInfo r6 = o(r1);
        if (r6 != null) goto L5;
        return;
    L5:
        if (p1.k(r2, r6.baseInfo.password) == true) goto L7;
    L9:
        ChannelInfo r7 = r6.baseInfo;
        r7.password = r2;
        r7.enterMode = r4;
        x(r1);
        com.yy.base.env.l.Z(r1, r4);
        if (ChannelDefine.a == true) goto L14;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, password:%s, speakMode:%d", new Object[]{r1, r2, Integer.valueOf(r4)});
        return;
    L14:
        return;
    L7:
        if (r4 != r6.baseInfo.enterMode) goto L9;
    }

    void V(String r1, String r2, long r3) {
        ChannelDetailInfo r4 = o(r1);
        if (r4 != null) goto L5;
        return;
    L5:
        if (p1.k(r2, r4.baseInfo.name) == true) goto L13;
        r4.baseInfo.name = r2;
        if (ChannelDefine.a == true) goto L10;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, updateName:%s", new Object[]{r1, r2});
    L10:
        x(r1);
        return;
    }

    void W(String r3, boolean r4) {
        ChannelDetailInfo r0 = o(r3);
        if (r0 == null) goto L11;
        ChannelInfo r1 = r0.baseInfo;
        if (r4 == r1.noShowInPublic) goto L13;
        r1.noShowInPublic = r4;
        x(r3);
        if (ChannelDefine.a == true) goto L12;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, updateNoShowInPublic:%d", new Object[]{r3, Boolean.valueOf(r4)});
        return;
    L12:
        return;
    L13:
        return;
    }

    void X(String r5, long r6) {
        ChannelDetailInfo r0 = o(r5);
        if (r0 == null) goto L11;
        ChannelDynamicInfo r1 = r0.dynamicInfo;
        if (r1.onlines == r6) goto L13;
        r1.onlines = r6;
        v(r5, r6);
        if (ChannelDefine.a == true) goto L12;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, onlineNum:%d", new Object[]{r5, Integer.valueOf((int) r6)});
        return;
    L12:
        return;
    L13:
        return;
    }

    void Y(String r3, List<UserInfo> r4) {
        ChannelDetailInfo r0 = o(r3);
        if (r0 == null) goto L5;
        r0.dynamicInfo.list.clear();
        r0.dynamicInfo.list.addAll(r4);
    L5:
        w(r3, r4);
    }

    void Z(String r4, boolean r5) {
        ChannelDetailInfo r0 = o(r4);
        if (r5 == false) goto L5;
        int r6 = 5;
    L6:
        if (r0 == null) goto L14;
        ChannelInfo r1 = r0.baseInfo;
        if (r6 == r1.channelShowPermit) goto L16;
        r1.channelShowPermit = r6;
        x(r4);
        if (ChannelDefine.a == true) goto L15;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, updateOpenPartyPermission:%d", new Object[]{r4, Integer.valueOf(r6)});
        return;
    L15:
        return;
    L16:
        return;
    L14:
        return;
    L5:
        r6 = 1;
        goto L6
    }

    void a0(String r3, int r4) {
        ChannelDetailInfo r0 = o(r3);
        if (r0 == null) goto L11;
        ChannelInfo r1 = r0.baseInfo;
        if (r1.openVoiceChatMode == r4) goto L13;
        r1.openVoiceChatMode = r4;
        x(r3);
        if (ChannelDefine.a == true) goto L12;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, updateOpenVoiceChatMode:%d", new Object[]{r3, Integer.valueOf(r4)});
        return;
    L12:
        return;
    L13:
        return;
    }

    public void b0(String r3, boolean r4) {
        ChannelDetailInfo r0 = o(r3);
        if (r0 == null) goto L9;
        ChannelInfo r1 = r0.baseInfo;
        if (r4 == r1.sendPicSwitch) goto L10;
        r1.sendPicSwitch = r4;
        x(r3);
        return;
    L10:
        return;
    }

    void c0(String r3, boolean r4) {
        ChannelDetailInfo r0 = o(r3);
        if (r0 == null) goto L11;
        ChannelInfo r1 = r0.baseInfo;
        if (r1.isPrivate == r4) goto L13;
        r1.isPrivate = r4;
        x(r3);
        if (ChannelDefine.a == true) goto L12;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, updatePrivacyMode:%d", new Object[]{r3, Integer.valueOf(r4 ? 1 : 0)});
        return;
    L12:
        return;
    L13:
        return;
    }

    void d0(String r3, int r4) {
        ChannelDetailInfo r0 = o(r3);
        if (r0 == null) goto L11;
        ChannelInfo r1 = r0.baseInfo;
        if (r1.joinMode == r4) goto L13;
        r1.joinMode = r4;
        x(r3);
        if (ChannelDefine.a == true) goto L12;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, updateRoleJoinMode:%d", new Object[]{r3, Integer.valueOf(r4)});
        return;
    L12:
        return;
    L13:
        return;
    }

    void e0(String r3, String r4) {
        ChannelDetailInfo r0 = o(r3);
        if (r0 != null) goto L5;
        return;
    L5:
        if (p1.k(r4, r0.baseInfo.roomAvatar) == true) goto L13;
        r0.baseInfo.roomAvatar = r4;
        if (ChannelDefine.a == true) goto L10;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, updateRoomAvatar:%s", new Object[]{r3, r4});
    L10:
        x(r3);
        return;
    }

    void f0(String r1, int r2, long r3) {
        ChannelDetailInfo r4 = o(r1);
        if (r4 == null) goto L11;
        ChannelInfo r5 = r4.baseInfo;
        if (r2 == r5.speakMode) goto L13;
        r5.speakMode = r2;
        x(r1);
        if (ChannelDefine.a == true) goto L12;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, speakMode:%d", new Object[]{r1, Integer.valueOf(r2)});
        return;
    L12:
        return;
    L13:
        return;
    }

    void g0(final String r7, ArrayList<String> r8) {
        ChannelDetailInfo r0 = o(r7);
        if (r0 != null) goto L5;
        return;
    L5:
        ChannelInfo r1 = r0.baseInfo;
        if (r1.tag != null) goto L9;
        r1.tag = new ChannelTag();
    L9:
        if (r0.baseInfo.tag.getTags() != null) goto L12;
        r0.baseInfo.tag.setTags(new ArrayList(1));
    L12:
        if (r.f(r8) == false) goto L14;
        String r2 = "";
    L15:
        ChannelTag r4 = r0.baseInfo.tag;
        com.yy.hiyo.channel.module.main.enter.h.j(r7, r2);
        if (r.e(r4.getFirstTag().getTagId()) == true) goto L21;
        if (r4.getFirstTag().getTagId().equals(r2) == true) goto L21;
        r0.baseInfo.tag.update(new ChannelTagItem(r2), true, new com.yy.hiyo.channel.service.data.d(this, r7));
    L24:
        if (ChannelDefine.a == true) goto L27;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, updateTag:%s", new Object[]{r7, r8.toString()});
        return;
    L27:
        return;
    L21:
        if (r.e(r4.getFirstTag().getName()) == false) goto L24;
        r0.baseInfo.tag.inflate(new e(this, r7));
        goto L24
    L14:
        r2 = r8.get(0);
        goto L15
    }

    public void h(y.b r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        List<WeakReference<y.b>> r0 = this.e;
        if (r0 != null) goto L7;
        this.e = new CopyOnWriteArrayList();
    L15:
        this.e.add(new WeakReference(r3));
        k().f(r3);
        return;
    L7:
        Iterator<WeakReference<y.b>> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L15;
        WeakReference<y.b> r2 = r1.next();
        if (r2 == null) goto L9;
        if (r2.get() != r3) goto L9;
    }

    void h0(String r1, String r2, long r3) {
        ChannelDetailInfo r4 = o(r1);
        if (r4 != null) goto L5;
        return;
    L5:
        if (p1.k(r2, r4.baseInfo.announcement) == true) goto L13;
        r4.baseInfo.announcement = r2;
        x(r1);
        if (ChannelDefine.a == true) goto L12;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, announcement:%s", new Object[]{r1, r2});
        return;
    L12:
        return;
    }

    public void i(String r1, long r2, boolean r4) {
    }

    boolean i0() {
        return this.b;
    }

    void j(String r4) {
        o(r4).baseInfo.chatBg = null;
        if (ChannelDefine.a == true) goto L5;
        com.yy.base.logger.m.l("FTRoomGroupDataService", "cid:%s, clearGroupChatBg", new Object[]{r4});
    L5:
        x(r4);
    }

    public ChannelDetailInfo l(String r7, n r8, y.c r9) {
        return m(r7, r8, r9, false, true);
    }

    public ChannelDetailInfo m(String r11, n r12, y.c r13, boolean r14, boolean r15) {
        ChannelDetailInfo r16 = o(r11);
        long r2 = 0;
        if (this.c <= 0) goto L9;
        if (r16 == null) goto L9;
        if (r15 == true) goto L9;
        if (r13 == null) goto L8;
        r13.b(r11, r16);
    L8:
        return r16;
    L9:
        if (r16 == null) goto L12;
        r2 = r16.baseInfo.showUid;
    L12:
        long r7 = r2;
        if (r13 != null) goto L15;
        if (r16 == null) goto L15;
    L16:
        if (r16 != null) goto L21;
        r16 = new ChannelDetailInfo();
        ChannelInfo r17 = new ChannelInfo();
        r16.baseInfo = r17;
        r17.gid = r11;
        r16.dynamicInfo = new ChannelDynamicInfo();
        if (com.yy.base.env.l.E() == false) goto L21;
        if (r15 == true) goto L21;
        com.yy.base.logger.m.e("FTRoomGroupDataService", new RuntimeException("检查调用时机是否合理 " + hashCode() + " " + r11));
    L21:
        return r16;
    L15:
        this.d.B(r11, r12, new c(this, r11, r7, r13));
        goto L16
    }

    public ChannelDetailInfo n(String r7, y.c r8, boolean r9) {
        return m(r7, null, r8, r9, false);
    }

    @Nullable
    ChannelDetailInfo o(String r4) {
        ChannelDetailInfo r0 = this.a;
        if (r0 != null) goto L5;
    L8:
        com.yy.hiyo.channel.service.data.a r1 = this.g;
        if (r1 == null) goto L20;
        ArrayList<ChannelDetailInfo> r2 = r1.h();
        if (r2 == null) goto L20;
        if (r2.size() <= 0) goto L20;
        Iterator<ChannelDetailInfo> r3 = r2.iterator();
    L16:
        if (r3.hasNext() == false) goto L20;
        ChannelDetailInfo r5 = r3.next();
        if (p1.k(r5.baseInfo.gid, r4) == false) goto L16;
        return r5;
    L20:
        com.yy.base.logger.m.l("FTRoomGroupDataService", "getGroupInfo " + hashCode() + " " + r4 + " " + this.a, new Object[0]);
        return null;
    L5:
        if (p1.k(r0.baseInfo.gid, r4) == false) goto L8;
        return this.a;
    }

    void p(y.f r5, boolean r6) {
        d r7 = this.f;
        if (r7 != null) goto L5;
    L9:
        com.yy.base.logger.m.l("FTRoomGroupDataService", this.j + ",getTopAndSubGroupInfos!", new Object[0]);
        k().g(r5);
        return;
    L5:
        if (r7.getParent() == null) goto L9;
        com.yy.base.logger.m.l("FTRoomGroupDataService", this.j + ",getTopAndSubGroupInfos by parent:%s", new Object[]{this.f.getParent().e()});
        this.f.getParent().x().q8(new a(this, r5));
        if (this.i != null) goto L11;
        this.i = new b(this);
        this.f.getParent().x().c5(this.i);
        return;
    }

    public void y(boolean r5, ChannelDetailInfo r6, x r7) {
        com.yy.base.logger.m.l("FTRoomGroupDataService", "onJoined " + hashCode() + " " + r6.toString(), new Object[0]);
        if (u.O() == true) goto L8;
        IllegalStateException r8 = new IllegalStateException();
        if (com.yy.base.utils.g.e() == true) goto L7;
        com.yy.base.logger.m.c("FTRoomGroupDataService", "onJoined is not in main thread ", r8, new Object[0]);
        goto L8
    L7:
        throw r8;
    L8:
        ChannelDetailInfo r9 = this.a;
        this.a = r6;
        this.b = r7.h;
        this.c = SystemClock.uptimeMillis();
        if (r9 == null) goto L11;
        x(this.a.baseInfo.gid);
        ChannelDetailInfo r10 = this.a;
        v(r10.baseInfo.gid, r10.dynamicInfo.onlines);
    L11:
        G(r6);
        if (r9 == null) goto L21;
        ChannelInfo r11 = r9.baseInfo;
        if (r11 == null) goto L22;
        ChannelInfo r12 = r6.baseInfo;
        if (r12 != null) goto L18;
        return;
    L18:
        if (r12.roleCount != 0) goto L24;
        r12.roleCount = r11.roleCount;
        r12.roleLimit = r11.roleLimit;
        return;
    L24:
        return;
    L22:
        return;
    }

    void z() {
        u.X(new com.yy.hiyo.channel.service.data.b(this), 1000);
    }
}
