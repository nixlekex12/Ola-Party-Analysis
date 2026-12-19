package com.yy.hiyo.channel.base.bean;

import android.text.Spanned;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import biz.ChannelCarouselType;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.live.party.R;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class MyJoinChannelItem {
    private static final ArrayList<MyJoinChannelItem> sCachedItemsToGetLastMsgTips = null;
    private static String sDefaultLastShowTips;
    private static final com.yy.base.taskexecutor.g sGetLastMsgTipsExecutor = null;
    public int carouselType;
    public String channelAvatar;
    public ChannelJoinStateWithLocalUid channelJoinedStateWithLocalUid;
    public int channelShowPermit;
    public String cid;
    public String cvid;
    public int firstType;
    public boolean hide;
    public String indieGameId;
    public String indieGameName;
    private boolean isLastTipHtml;
    public boolean isPrivate;
    private String lastMsgContent;
    private int lastMsgType;
    public long lastReadMsgTime;

    @Expose
    private transient CharSequence lastShowMsgTips;

    @SerializedName("lastMsgTips")
    private String lastStorageMsgTips;
    public long lastestUnReadMsgTs;
    private final Object lock;

    @Nullable
    public ChannelPluginData mPluginData;
    public ChannelUser myRoleData;
    public String name;
    public long ownerUid;
    public int permissionRole;
    public CInterregion region;
    public long roleCount;
    public long roleLimit;
    public int roomShowType;
    public int roomType;
    public SameCityInfo sameCityInfo;
    public int secondType;
    public String source;
    public TagBean tag;
    public long time;
    public boolean transClient;
    public long unreadMsgNum;
    public int version;
    public Set<Long> videoAnchors;

    public static final enum ChannelJoinStateWithLocalUid extends Enum<ChannelJoinStateWithLocalUid> {
        private static final /* synthetic */ ChannelJoinStateWithLocalUid[] $VALUES = null;
        public static final ChannelJoinStateWithLocalUid INVALID = null;
        public static final ChannelJoinStateWithLocalUid LOCAL_UID_HAS_JOIN = null;
        public static final ChannelJoinStateWithLocalUid LOCAL_UID_NOT_JOIN = null;

        static {
            ChannelJoinStateWithLocalUid r0 = new ChannelJoinStateWithLocalUid("INVALID", 0);
            INVALID = r0;
            ChannelJoinStateWithLocalUid r1 = new ChannelJoinStateWithLocalUid("LOCAL_UID_HAS_JOIN", 1);
            LOCAL_UID_HAS_JOIN = r1;
            ChannelJoinStateWithLocalUid r3 = new ChannelJoinStateWithLocalUid("LOCAL_UID_NOT_JOIN", 2);
            LOCAL_UID_NOT_JOIN = r3;
            $VALUES = new ChannelJoinStateWithLocalUid[]{r0, r1, r3};
        }

        private ChannelJoinStateWithLocalUid(String r1, int r2) {
            super(r1, r2);
        }

        public static ChannelJoinStateWithLocalUid valueOf(String r1) {
            return (ChannelJoinStateWithLocalUid) Enum.valueOf(ChannelJoinStateWithLocalUid.class, r1);
        }

        public static ChannelJoinStateWithLocalUid[] values() {
            return (ChannelJoinStateWithLocalUid[]) $VALUES.clone();
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList r0 = MyJoinChannelItem.access$000();
            monitor-enter(r0);
            Iterator r1 = MyJoinChannelItem.access$000().iterator();     // Catch: Throwable -> L13
        L6:
            if (r1.hasNext() == false) goto L10;
            MyJoinChannelItem r2 = (MyJoinChannelItem) r1.next();     // Catch: Throwable -> L13
            if (r2 == null) goto L6;
            r2.formatLastShowMsgTipsSync();     // Catch: Throwable -> L13
            goto L6
        L10:
            MyJoinChannelItem.access$000().clear();     // Catch: Throwable -> L13
            monitor-exit(r0);     // Catch: Throwable -> L13
            return;
        L13:
            th = move-exception;
            throw th;
        }
    }

    class b implements Runnable {
        final /* synthetic */ CharSequence a;
        final /* synthetic */ MyJoinChannelItem b;

        b(MyJoinChannelItem r1, CharSequence r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            MyJoinChannelItem.access$102(this.b, true);
            String r0 = com.yy.base.utils.p1.c0((Spanned) this.a).replaceAll("<br>", "").replaceAll("</br>", "").replaceAll("\\n\\r", "");
            MyJoinChannelItem.access$202(this.b, com.yy.base.utils.b.g(r0));
            if (com.yy.base.utils.p1.G(MyJoinChannelItem.access$200(this.b)) == false) goto L6;
            MyJoinChannelItem.formatLastShowMsgTipsAsync(this.b);
        L6:
            if (com.yy.base.utils.g.e() == false) goto L9;
            com.yy.base.logger.m.l("MyJoinChannelItem", "formatStorageMsgTips:%s,   %s", new Object[]{r0, MyJoinChannelItem.access$200(this.b)});
            return;
        }
    }

    static {
        sCachedItemsToGetLastMsgTips = new ArrayList();
        sGetLastMsgTipsExecutor = com.yy.base.taskexecutor.u.h(200, false);
        sDefaultLastShowTips = "";
    }

    public MyJoinChannelItem() {
        this.lock = new Object();
        this.cid = "";
        this.name = "";
        this.permissionRole = 1;
        this.channelAvatar = "";
        this.isLastTipHtml = false;
        this.isPrivate = false;
        this.cvid = "";
        this.source = "";
        this.roomShowType = 0;
        this.channelShowPermit = 0;
        this.carouselType = ChannelCarouselType.CCT_NONE.getValue();
        this.videoAnchors = new HashSet();
        this.hide = false;
        this.transClient = false;
        this.channelJoinedStateWithLocalUid = ChannelJoinStateWithLocalUid.INVALID;
    }

    static /* synthetic */ ArrayList access$000() {
        return sCachedItemsToGetLastMsgTips;
    }

    static /* synthetic */ boolean access$102(MyJoinChannelItem r0, boolean r1) {
        r0.isLastTipHtml = r1;
        return r1;
    }

    static /* synthetic */ String access$200(MyJoinChannelItem r0) {
        return r0.lastStorageMsgTips;
    }

    static /* synthetic */ String access$202(MyJoinChannelItem r0, String r1) {
        r0.lastStorageMsgTips = r1;
        return r1;
    }

    static void formatLastShowMsgTipsAsync(MyJoinChannelItem r4) {
        ArrayList<MyJoinChannelItem> r0 = sCachedItemsToGetLastMsgTips;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (com.yy.base.g.f == true) goto L7;
    L9:
        r0.remove(r4);     // Catch: Throwable -> L13
        r0.add(r4);     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        sGetLastMsgTipsExecutor.execute(new a());
        return;
    L7:
        if (r0.size() <= 0) goto L9;
        com.yy.base.logger.m.l("MyJoinChannelItem", "命中聚合: formatLastShowMsgTips!", new Object[0]);     // Catch: Throwable -> L13
        goto L9
    }

    private String getDefaultLastShowTips(boolean r2) {
        if (this.version == 0) goto L9;
        if (r2 == true) goto L9;
        return "";
    L9:
        if (com.yy.base.utils.p1.E(sDefaultLastShowTips) == false) goto L13;
        String r3 = com.yy.base.utils.x0.k(R.string.tips_new_unread_channel_msg);
        sDefaultLastShowTips = r3;
        return r3;
    L13:
        return sDefaultLastShowTips;
    }

    void formatLastShowMsgTipsSync() {
        if (TextUtils.isEmpty(this.lastStorageMsgTips) == false) goto L5;
        return;
    L5:
        Object r0 = this.lock;
        monitor-enter(r0);
    L20:
        th = move-exception;
        throw th;
    L8:
        if (com.yy.base.utils.b.i(this.lastStorageMsgTips) == false) goto L11;
        this.lastStorageMsgTips = com.yy.base.utils.b.h(this.lastStorageMsgTips);     // Catch: Throwable -> L20
    L11:
        if (this.isLastTipHtml == false) goto L13;
    L17:
        CharSequence r1 = com.yy.base.utils.p1.q(this.lastStorageMsgTips);     // Catch: Throwable -> L20
    L16:
        this.lastShowMsgTips = r1;     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L13:
        if (this.lastStorageMsgTips.startsWith("<p dir") == true) goto L17;
        r1 = this.lastStorageMsgTips;     // Catch: Throwable -> L20
        goto L16
    }

    public String getLastMsgContent() {
        return this.lastMsgContent;
    }

    public CharSequence getLastMsgTips() {
        if (this.lastShowMsgTips != null) goto L9;
        if (TextUtils.isEmpty(this.lastStorageMsgTips) == true) goto L7;
        formatLastShowMsgTipsSync();
        goto L9
    L7:
        this.lastShowMsgTips = getDefaultLastShowTips(false);
    L9:
        return this.lastShowMsgTips;
    }

    public int getLastMsgType() {
        return this.lastMsgType;
    }

    public String getLastStorageMsgTips() {
        return this.lastStorageMsgTips;
    }

    public boolean isCrawler() {
        return "crawler".equals(this.source);
    }

    public boolean isFamily() {
        return "hago.family".equals(this.source);
    }

    public boolean isGroupParty() {
        if (this.roomShowType != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isVideoAnchor(long r2) {
        return this.videoAnchors.contains(Long.valueOf(r2));
    }

    public void setLastMsgTips(CharSequence r3, boolean r4) {
        setLastMsgTips(r3, r4, 0, "");
    }

    public void setLastMsgTips(CharSequence r2, boolean r3, int r4, String r5) {
        this.lastMsgType = r4;
        this.lastMsgContent = r5;
        if (r2 != null) goto L5;
        com.yy.base.logger.m.d("MyJoinChannelItem", "setLastMsgTips cid: %s, name: %s", new Object[]{this.cid, this.name});
        r2 = getDefaultLastShowTips(r3);
    L5:
        this.isLastTipHtml = false;
        this.lastShowMsgTips = r2;
        if ((r2 instanceof String) == false) goto L11;
        String r6 = (String) r2;
        this.lastStorageMsgTips = r6;
        if (com.yy.base.utils.p1.G(r6) == false) goto L15;
        formatLastShowMsgTipsAsync(this);
        return;
    L15:
        return;
    L11:
        if ((r2 instanceof Spanned) == false) goto L14;
        com.yy.base.taskexecutor.u.q(new b(this, r2));
        return;
    L14:
        if (com.yy.base.g.f == true) goto L17;
        return;
    L17:
        throw new IllegalArgumentException("lastMsgTips is illegal " + r2.getClass());
    }

    public String toString() {
        if (ChannelDefine.a == false) goto L6;
        return "";
    L6:
        StringBuilder r0 = new StringBuilder();
        r0.append("MyJoinChannelItem{cid='");
        r0.append(this.cid);
        r0.append('\'');
        r0.append(", name='");
        r0.append(this.name);
        r0.append('\'');
        r0.append(", ownerUid='");
        r0.append(this.ownerUid);
        r0.append('\'');
        r0.append(", roomType='");
        r0.append(this.roomType);
        r0.append('\'');
        r0.append(", time='");
        r0.append(this.time);
        r0.append('\'');
        r0.append(", unreadMsgNum='");
        r0.append(this.unreadMsgNum);
        r0.append('\'');
        r0.append(", lastReadMsgTime='");
        r0.append(this.lastReadMsgTime);
        r0.append('\'');
        r0.append(", lastestUnReadMsgTs='");
        r0.append(this.lastestUnReadMsgTs);
        r0.append('\'');
        r0.append(", msgReceiveMode='");
        ChannelUser r2 = this.myRoleData;
        if (r2 == null) goto L9;
        int r3 = r2.msgReceiveMode;
    L10:
        r0.append(r3);
        r0.append('\'');
        r0.append(", roleType='");
        ChannelUser r4 = this.myRoleData;
        if (r4 == null) goto L13;
        int r5 = r4.roleType;
    L14:
        r0.append(r5);
        r0.append('\'');
        r0.append(", pluginData='");
        r0.append(this.mPluginData);
        r0.append('\'');
        r0.append(", version='");
        r0.append(this.version);
        r0.append('\'');
        r0.append(", source='");
        r0.append(this.source);
        r0.append('\'');
        r0.append('}');
        return r0.toString();
    L13:
        r5 = -1;
        goto L14
    L9:
        r3 = 1;
        goto L10
    }
}
