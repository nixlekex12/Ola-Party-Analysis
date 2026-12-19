package com.yy.hiyo.channel.component.profile.entranceshow;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.squareup.wire.AndroidMessage;
import com.yy.base.utils.w1;
import com.yy.hiyo.channel.base.alphaplayer.AlphaVideoPlayer;
import com.yy.hiyo.channel.component.profile.entranceshow.data.EntranceShowConfigBean;
import common.Header;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.ihago.money.api.inshow.GetInshowConfsReq;
import net.ihago.money.api.inshow.GetInshowConfsRes;
import net.ihago.money.api.inshow.InshowNotify;
import net.ihago.money.api.inshow.InshowStartNotify;
import net.ihago.money.api.inshow.Uri;

/* JADX INFO: loaded from: classes6.dex */
public final enum EntranceShowManager extends Enum<EntranceShowManager> {
    private static final /* synthetic */ EntranceShowManager[] $VALUES = null;
    public static final EntranceShowManager INSTANCE = null;
    private final Map<String, List<com.yy.hiyo.channel.component.profile.entranceshow.data.a>> cacheShowNotifyList;
    private final SparseArray<EntranceShowConfigBean> entranceShowMap;
    private boolean hasReadConfig;
    private final Map<String, com.yy.hiyo.channel.component.profile.entranceshow.listener.a> mEntranceShowAddListener;
    private final com.yy.hiyo.proto.callback.f<InshowNotify> mEntranceShowNotify;
    private int retryCount;
    private String version;

    class a extends com.yy.hiyo.proto.callback.k<GetInshowConfsRes> {
        final /* synthetic */ GetInshowConfsRes g;
        final /* synthetic */ String h;
        final /* synthetic */ EntranceShowManager i;

        a(EntranceShowManager r1, String r2, GetInshowConfsRes r3, String r4) {
            this.i = r1;
            this.g = r3;
            this.h = r4;
            super(r2);
        }

        private /* synthetic */ void A(GetInshowConfsRes r3) {
            EntranceShowManager r0 = this.i;
            EntranceShowManager.access$502(r0, EntranceShowManager.access$500(r0));
            EntranceShowManager.access$600(this.i, EntranceShowConfigBean.i(r3.inshow_confs));
            EntranceShowManager.access$700(this.i, r3);
            EntranceShowManager.access$100(this.i);
        }

        private /* synthetic */ void B(GetInshowConfsRes r4) {
            EntranceShowManager.access$502(this.i, r4.version);
            com.yy.base.logger.m.l("FTEntranceShow_EntranceShowManager", "requestEntrance, use cache version: %s", new Object[]{r4.version});
            EntranceShowManager.access$600(this.i, EntranceShowConfigBean.i(r4.inshow_confs));
            EntranceShowManager.access$100(this.i);
        }

        private /* synthetic */ void C(String r3) {
            EntranceShowManager.access$300(this.i);
            if (EntranceShowManager.access$200(this.i) >= 5) goto L6;
            EntranceShowManager.access$208(this.i);
            EntranceShowManager.access$400(this.i, r3);
            return;
        }

        private void E() {
            GetInshowConfsRes r0 = this.g;
            if (r0 == null) goto L8;
            if (com.yy.base.utils.r.f(r0.inshow_confs) == true) goto L8;
            final GetInshowConfsRes r1 = this.g;
            Runnable r2 = new i(this, r1);
        L11:
            com.yy.base.thread.c.e(3, r2);
            return;
        L8:
            if (com.yy.base.utils.r.d(EntranceShowManager.access$000(this.i)) == true) goto L10;
            com.yy.base.logger.m.l("FTEntranceShow_EntranceShowManager", "requestEntrance, use memory", new Object[0]);
            EntranceShowManager.access$100(this.i);
            return;
        L10:
            com.yy.base.logger.m.d("FTEntranceShow_EntranceShowManager", "requestEntrance, cache empty, retry %d", new Object[]{Integer.valueOf(EntranceShowManager.access$200(this.i))});
            final String r3 = this.h;
            r2 = new j(this, r3);
            goto L11
        }

        public static /* synthetic */ void x(a r0, GetInshowConfsRes r1) {
            r0.B(r1);
        }

        public static /* synthetic */ void y(a r0, String r1) {
            r0.C(r1);
        }

        public static /* synthetic */ void z(a r0, GetInshowConfsRes r1) {
            r0.A(r1);
        }

        public void D(@NonNull final GetInshowConfsRes r5, long r6, String r8) {
            super.w(r5, r6, r8);
            com.yy.base.logger.m.l("FTEntranceShow_EntranceShowManager", "onResponse code=%d, msg=%s", new Object[]{Long.valueOf(r6), r8});
            if (q(r6) == true) goto L5;
        L7:
            E();
            return;
        L5:
            if (com.yy.base.utils.r.f(r5.inshow_confs) == true) goto L7;
            com.yy.base.thread.c.e(2, new k(this, r5));
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            D((GetInshowConfsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r1, int r2) {
            super.u(r1, r2);
            E();
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            D((GetInshowConfsRes) r1, r2, r4);
        }
    }

    class b implements com.yy.hiyo.proto.callback.f<InshowNotify> {
        final /* synthetic */ EntranceShowManager a;

        b(EntranceShowManager r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull InshowNotify r6) {
            if (r6.getUriValue() != Uri.UriInshow.getValue()) goto L8;
            Header r0 = r6.header;
            String r1 = r0.roomid;
            InshowStartNotify r7 = r6.start_notify;
            com.yy.base.featurelog.d.b("FTEntranceShow_EntranceShowManager", "entranceShowNotify %s, %s", new Object[]{r1, com.yy.hiyo.proto.t.h(r0)});
            if (r7 == null) goto L11;
            this.a.addEntranceShowNotify(r1, com.yy.hiyo.channel.component.profile.entranceshow.data.a.c(r7));
            return;
        L11:
            return;
        L8:
            if (r6.getUriValue() != Uri.Uri3DInshow.getValue()) goto L13;
            String r2 = r6.header.roomid;
            InshowStartNotify r8 = r6.start_notify;
            com.yy.base.featurelog.d.b("FTEntranceShow_EntranceShowManager", "onReceive 3d show", new Object[0]);
            this.a.addEntranceShowNotify(r2, com.yy.hiyo.channel.component.profile.entranceshow.data.a.d(r8));
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "net.ihago.money.api.inshow";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((InshowNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        EntranceShowManager r0 = new EntranceShowManager("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new EntranceShowManager[]{r0};
    }

    private EntranceShowManager(String r1, int r2) {
        super(r1, r2);
        this.entranceShowMap = new SparseArray();
        this.cacheShowNotifyList = new HashMap();
        this.version = "";
        this.hasReadConfig = false;
        this.retryCount = 0;
        this.mEntranceShowNotify = new b(this);
        AlphaVideoPlayer.M();
        this.mEntranceShowAddListener = new HashMap();
    }

    public static /* synthetic */ void a(EntranceShowManager r0, String r1) {
        r0.lambda$requestEntranceShowConfig$0(r1);
    }

    static /* synthetic */ SparseArray access$000(EntranceShowManager r0) {
        return r0.entranceShowMap;
    }

    static /* synthetic */ void access$100(EntranceShowManager r0) {
        r0.checkNotifyCacheOnUi();
    }

    static /* synthetic */ int access$200(EntranceShowManager r0) {
        return r0.retryCount;
    }

    static /* synthetic */ int access$208(EntranceShowManager r2) {
        int r0 = r2.retryCount;
        r2.retryCount = r0 + 1;
        return r0;
    }

    static /* synthetic */ void access$300(EntranceShowManager r0) {
        r0.deleteConfigSync();
    }

    static /* synthetic */ void access$400(EntranceShowManager r0, String r1) {
        r0.requestEntranceShowConfigAsync(r1);
    }

    static /* synthetic */ String access$500(EntranceShowManager r0) {
        return r0.version;
    }

    static /* synthetic */ String access$502(EntranceShowManager r0, String r1) {
        r0.version = r1;
        return r1;
    }

    static /* synthetic */ void access$600(EntranceShowManager r0, List r1) {
        r0.putEntranceShowConfigDatas(r1);
    }

    static /* synthetic */ void access$700(EntranceShowManager r0, GetInshowConfsRes r1) {
        r0.saveConfigAsync(r1);
    }

    private void addCache(String r3, com.yy.hiyo.channel.component.profile.entranceshow.data.a r4) {
        List<com.yy.hiyo.channel.component.profile.entranceshow.data.a> r0 = this.cacheShowNotifyList.get(r3);
        if (r0 != null) goto L5;
        r0 = new ArrayList();
        this.cacheShowNotifyList.put(r3, r0);
    L5:
        r0.add(r4);
    }

    public static /* synthetic */ void b(EntranceShowManager r0, GetInshowConfsRes r1) {
        r0.lambda$saveConfigAsync$3(r1);
    }

    public static /* synthetic */ void c(EntranceShowManager r0) {
        r0.lambda$checkNotifyCacheOnUi$2();
    }

    private void checkNotifyCacheOnUi() {
        if (com.yy.base.utils.r.g(this.mEntranceShowAddListener) == false) goto L5;
        return;
    L5:
        if (com.yy.base.utils.r.g(this.cacheShowNotifyList) == false) goto L7;
        return;
    L7:
        if (com.yy.base.utils.r.d(this.entranceShowMap) == true) goto L13;
        com.yy.base.taskexecutor.u.W(new e(this));
        return;
    }

    public static /* synthetic */ void d(EntranceShowManager r0, String r1, com.yy.hiyo.channel.component.profile.entranceshow.data.a r2) {
        r0.lambda$addEntranceShowNotify$1(r1, r2);
    }

    private void deleteConfigSync() {
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowManager", "deleteConfigSync", new Object[0]);
        w1.D(getConfigDir() + File.separator + "entrance_show.data");     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.c("FTEntranceShow_EntranceShowManager", "deleteConfigSync error", e, new Object[0]);
    }

    private String getConfigDir() {
        return com.yy.base.utils.filestorage.b.l().b("entrance_show").getAbsolutePath();
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("FTEntranceShow_EntranceShowManager", e);
        return "";
    }

    private /* synthetic */ void lambda$addEntranceShowNotify$1(String r1, com.yy.hiyo.channel.component.profile.entranceshow.data.a r2) {
        addCache(r1, r2);
        checkNotifyCacheOnUi();
    }

    private /* synthetic */ void lambda$checkNotifyCacheOnUi$2() {
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowManager", "checkNotifyCacheOnUi listener.size %d, notify.size %d,", new Object[]{Integer.valueOf(this.mEntranceShowAddListener.size()), Integer.valueOf(this.cacheShowNotifyList.size())});
        Iterator<Map.Entry<String, List<com.yy.hiyo.channel.component.profile.entranceshow.data.a>>> r0 = this.cacheShowNotifyList.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L14;
        Map.Entry<String, List<com.yy.hiyo.channel.component.profile.entranceshow.data.a>> r1 = r0.next();
        String r2 = r1.getKey();
        List<com.yy.hiyo.channel.component.profile.entranceshow.data.a> r3 = r1.getValue();
        com.yy.hiyo.channel.component.profile.entranceshow.listener.a r4 = this.mEntranceShowAddListener.get(r2);
        if (r4 == null) goto L4;
        if (r3 == null) goto L4;
        if (r3.size() <= 0) goto L4;
        Iterator<com.yy.hiyo.channel.component.profile.entranceshow.data.a> r5 = r3.iterator();
    L12:
        if (r5.hasNext() == false) goto L4;
        r4.a(r5.next());
        goto L12
    L14:
        this.cacheShowNotifyList.clear();
    }

    private /* synthetic */ void lambda$requestEntranceShowConfig$0(String r1) {
        requestEntranceShowConfigAsync(r1);
    }

    private /* synthetic */ void lambda$saveConfigAsync$3(GetInshowConfsRes r6) {
        String r1 = getConfigDir();
        if (com.yy.base.utils.r.e(r1) == false) goto L11;
    L9:
        deleteConfigSync();
        return;
    L11:
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowManager", "saveConfigAsync", new Object[0]);     // Catch: Exception -> L7
        w1.F0(r6.encode(), r1, "entrance_show.data");     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.c("FTEntranceShow_EntranceShowManager", "saveConfigAsync error", e, new Object[0]);
        goto L9
    }

    private void putEntranceShowConfigDatas(List<EntranceShowConfigBean> r4) {
        if (r4 == null) goto L7;
        Iterator<EntranceShowConfigBean> r5 = r4.iterator();
    L5:
        if (r5.hasNext() == false) goto L9;
        EntranceShowConfigBean r0 = r5.next();
        this.entranceShowMap.put(r0.b(), r0);
        goto L5
    L9:
        return;
    }

    @Nullable
    private GetInshowConfsRes readConfigSync() {
        String r0 = getConfigDir();
        if (com.yy.base.utils.r.e(r0) == true) goto L14;
        byte[] r1 = w1.q0(r0 + File.separator + "entrance_show.data");     // Catch: Exception -> L8
        if (r1 == null) goto L15;
        return GetInshowConfsRes.ADAPTER.decode(r1);
    L15:
        return null;
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("FTEntranceShow_EntranceShowManager", e);
        deleteConfigSync();
        return null;
    L14:
        return null;
    }

    private void requestEntranceShowConfigAsync(String r6) {
        String r1 = "";
        if (this.hasReadConfig == true) goto L11;
        this.hasReadConfig = true;
        GetInshowConfsRes r0 = readConfigSync();
        if (r0 == null) goto L9;
        String r3 = r0.version;
        if (r3 == null) goto L9;
    L10:
        this.version = r3;
    L12:
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowManager", "requestEntranceShowConfig roomId=%s, version %s", new Object[]{r6, this.version});
        GetInshowConfsReq.Builder r4 = new GetInshowConfsReq.Builder();
        String r5 = this.version;
        if (r5 == null) goto L15;
        r1 = r5;
    L15:
        com.yy.hiyo.proto.r.o().N(r6, r4.version(r1).build(), new a(this, "FTEntranceShow_EntranceShowManager", r0, r6));
        return;
    L9:
        r3 = "";
        goto L10
    L11:
        r0 = null;
        goto L12
    }

    private void saveConfigAsync(final GetInshowConfsRes r2) {
        com.yy.base.thread.c.e(3, new h(this, r2));
    }

    public static EntranceShowManager valueOf(String r1) {
        return (EntranceShowManager) Enum.valueOf(EntranceShowManager.class, r1);
    }

    public static EntranceShowManager[] values() {
        return (EntranceShowManager[]) $VALUES.clone();
    }

    public void addEntranceShowNotify(final String r2, final com.yy.hiyo.channel.component.profile.entranceshow.data.a r3) {
        com.yy.base.taskexecutor.u.W(new f(this, r2, r3));
    }

    public String getEnShowBgUrl(int r2) {
        EntranceShowConfigBean r3 = this.entranceShowMap.get(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.e();
    }

    public EntranceShowConfigBean getEntranceShowConfigById(int r2) {
        return this.entranceShowMap.get(r2);
    }

    public EntranceShowConfigBean.ShowType getShowType(int r2) {
        EntranceShowConfigBean r3 = this.entranceShowMap.get(r2);
        if (r3 != null) goto L7;
        return EntranceShowConfigBean.ShowType.ShowTypeNone;
    L7:
        return r3.d();
    }

    public void registerNotify() {
        com.yy.hiyo.proto.r.o().B(this.mEntranceShowNotify);
    }

    public void requestEntranceShowConfig(final String r2) {
        com.yy.base.thread.c.e(3, new g(this, r2));
    }

    public void setEntranceShowAddListener(String r4, com.yy.hiyo.channel.component.profile.entranceshow.listener.a r5) {
        Object[] r0 = new Object[2];
        boolean r1 = false;
        r0[0] = r4;
        if (r5 != null) goto L5;
        r1 = true;
    L5:
        r0[1] = Boolean.valueOf(r1);
        com.yy.base.logger.m.l("FTEntranceShow_EntranceShowManager", "setEntranceShowAddListener roomId: %s, %b", r0);
        if (r5 != null) goto L8;
        this.mEntranceShowAddListener.remove(r4);
        return;
    L8:
        this.mEntranceShowAddListener.put(r4, r5);
        checkNotifyCacheOnUi();
    }
}
