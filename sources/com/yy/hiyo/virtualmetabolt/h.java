package com.yy.hiyo.virtualmetabolt;

import com.metabolt.MTBAvatarRole;
import com.metabolt.MTBFaceEmotion;
import com.metabolt.MTBMusicBeatInfo;
import com.metabolt.MTBServiceConfig;
import com.metabolt.MTBServiceEventHandler;
import com.metabolt.MTBTrackEngine;
import com.metabolt.impl.MetaBoltServiceImpl;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.unifyconfig.config.jc;
import com.yy.hiyo.virtualmetaboltbase.QualityLevel;
import com.yy.hiyo.virtualmetaboltbase.TraceMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class h extends MTBServiceEventHandler implements com.yy.hiyo.virtualmetaboltbase.c, MTBTrackEngine.TrackFaceEmotionHandler, MTBTrackEngine.TrackMusicBeatHandler {

    @NotNull
    public static final a i = null;

    @NotNull
    private String a;

    @Nullable
    private com.metabolt.MetaBoltService b;
    private boolean c;

    @NotNull
    private Map<Long, MTBAvatarRole> d;

    @Nullable
    private com.yy.hiyo.virtualmetaboltbase.a e;

    @Nullable
    private com.yy.hiyo.virtualmetaboltbase.f f;
    private int g;

    @NotNull
    private final List<com.yy.appbase.common.c> h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public h() {
        this.a = "";
        this.d = new LinkedHashMap();
        this.g = -1;
        this.h = new ArrayList();
    }

    private static final void B(TraceMode r4, h r5) {
        Intrinsics.checkNotNullParameter(r4, "$mode");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        int r1 = 0;
        com.yy.base.logger.m.l("MetaBoltManager", "startTrace:mode:" + r4, new Object[0]);
        if (r4 == TraceMode.TRACE_MODE_AUDIO) goto L7;
        r1 = 1;
    L7:
        if (r5.c == true) goto L16;
        com.metabolt.MetaBoltService r6 = r5.b;
        if (r6 == null) goto L11;
        MTBTrackEngine r7 = r6.getTrackEngine();
    L12:
        r5.c = true;
        if (r7 == null) goto L17;
        r7.startTrackFaceEmotion(r1, r5);
        return;
    L17:
        return;
    L11:
        r7 = null;
        goto L12
    }

    private static final void C(String r3, h r4) {
        Intrinsics.checkNotNullParameter(r3, "$path");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.base.logger.m.l("MetaBoltManager", "startMusicSyncTrack path:" + r3, new Object[0]);
        com.metabolt.MetaBoltService r0 = r4.b;
        if (r0 == null) goto L8;
        MTBTrackEngine r1 = r0.getTrackEngine();
        if (r1 == null) goto L9;
        r1.startTrackMusicBeat(r3, r4);
        return;
    L9:
        return;
    }

    private static final void D(h r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.base.logger.m.l("MetaBoltManager", "stopTrace", new Object[0]);
        if (r4.w() == true) goto L6;
        return;
    L6:
        if (r4.c == false) goto L14;
        com.metabolt.MetaBoltService r1 = r4.b;
        if (r1 == null) goto L12;
        MTBTrackEngine r2 = r1.getTrackEngine();
        if (r2 == null) goto L12;
        r2.stopTrackFaceEmotion();
    L12:
        r4.c = false;
        return;
    }

    private static final void E(h r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l("MetaBoltManager", "stopMusicSyncTrack", new Object[0]);
        com.metabolt.MetaBoltService r4 = r3.b;
        if (r4 == null) goto L8;
        MTBTrackEngine r5 = r4.getTrackEngine();
        if (r5 == null) goto L9;
        r5.stopTrackMusicBeat();
        return;
    L9:
        return;
    }

    private static final void F(h r7, List r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$uidList");
        LinkedHashMap r0 = new LinkedHashMap();
        r0.putAll(r7.d);
        LinkedHashMap r1 = new LinkedHashMap();
        Iterator r2 = r0.entrySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Map.Entry r3 = (Map.Entry) r2.next();
        if (r8.contains(r3.getKey()) == false) goto L4;
        r1.put(r3.getKey(), r3.getValue());
        goto L4
    L8:
        ArrayList r4 = new ArrayList();
        Iterator r9 = r8.iterator();
    L10:
        if (r9.hasNext() == false) goto L14;
        Object r5 = r9.next();
        if ((!r0.containsKey(Long.valueOf(((Number) r5).longValue()))) == false) goto L10;
        r4.add(r5);
        goto L10
    L14:
        LinkedHashMap r10 = new LinkedHashMap();
        Iterator r6 = r4.iterator();
    L16:
        if (r6.hasNext() == false) goto L22;
        long r11 = ((Number) r6.next()).longValue();
        com.metabolt.MetaBoltService r12 = r7.b;
        MTBAvatarRole r13 = null;
        if (r12 == null) goto L20;
        r13 = r12.createAvatarRole(null, String.valueOf(r11));
    L20:
        if (r13 == null) goto L16;
        r10.put(Long.valueOf(r11), r13);
        goto L16
    L22:
        LinkedHashMap r14 = new LinkedHashMap();
        r14.putAll(r1);
        r14.putAll(r10);
        Map<Long, MTBAvatarRole> r15 = r7.d;
        LinkedHashMap r16 = new LinkedHashMap();
        Iterator<Map.Entry<Long, MTBAvatarRole>> r17 = r15.entrySet().iterator();
    L24:
        if (r17.hasNext() == false) goto L28;
        Map.Entry<Long, MTBAvatarRole> r18 = r17.next();
        if ((!r14.containsKey(r18.getKey())) == false) goto L24;
        r16.put(r18.getKey(), r18.getValue());
        goto L24
    L28:
        r7.d.clear();
        r7.d.putAll(r14);
        if (jc.b.a() == false) goto L36;
        Iterator r19 = r16.entrySet().iterator();
    L32:
        if (r19.hasNext() == false) goto L62;
        Map.Entry r20 = (Map.Entry) r19.next();
        com.metabolt.MetaBoltService r21 = r7.b;
        if (r21 == null) goto L32;
        r21.destroyAvatarRole((MTBAvatarRole) r20.getValue());
        goto L32
    L62:
        return;
    }

    public static /* synthetic */ void n(h r0) {
        y(r0);
    }

    public static /* synthetic */ void o(h r0, List r1) {
        F(r0, r1);
    }

    public static /* synthetic */ void p(h r0, QualityLevel r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void q(h r0) {
        D(r0);
    }

    public static /* synthetic */ void r(String r0, h r1) {
        C(r0, r1);
    }

    public static /* synthetic */ void s(TraceMode r0, h r1) {
        B(r0, r1);
    }

    public static /* synthetic */ void t(h r0) {
        E(r0);
    }

    private final String v() {
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Product) goto L5;
        return "1164671593";
    L5:
        return "1365812526";
    }

    private static final void y(h r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.w() == true) goto L5;
        return;
    L5:
        if ((!r3.h.isEmpty()) == false) goto L7;
        com.yy.base.logger.m.l("MetaBoltManager", "initFinish", new Object[0]);
    L7:
        Iterator<T> r0 = r3.h.iterator();
    L9:
        if (r0.hasNext() == false) goto L11;
        ((com.yy.appbase.common.c) r0.next()).onFinish();
        goto L9
    L11:
        r3.h.clear();
    }

    private static final void z(h r1, QualityLevel r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$level");
        com.metabolt.MetaBoltService r3 = r1.b;
        if (r3 == null) goto L6;
        r3.setQualityLevel(r2.getValue());
        return;
    }

    public void A(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "sessionId");
        com.yy.base.logger.m.l("MetaBoltManager", "setSessionId:" + r4, new Object[0]);
        this.a = r4;
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.c
    public synchronized void a(@NotNull final List<Long> r2) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "uidList");     // Catch: Throwable -> L6
        t.c(new e(this, r2));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.c
    public void applyAudioPCMData(@Nullable byte[] r7, int r8, int r9, int r10, boolean r11) {
        if (w() == true) goto L5;
        return;
    L5:
        if (this.c == false) goto L13;
        com.metabolt.MetaBoltService r12 = this.b;
        if (r12 == null) goto L14;
        MTBTrackEngine r0 = r12.getTrackEngine();
        if (r0 == null) goto L15;
        r0.applyAudioPCMData(r7, r10, r9, 16, r11);
        return;
    L15:
        return;
    L14:
        return;
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.c
    public void b(int r2, int r3) {
        com.metabolt.MetaBoltService r0 = this.b;
        if (r0 == null) goto L8;
        MTBTrackEngine r1 = r0.getTrackEngine();
        if (r1 == null) goto L9;
        r1.updateMusicPlayProgress(r2, r3);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.c
    public void c(@Nullable com.yy.hiyo.virtualmetaboltbase.a r1) {
        this.e = r1;
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.c
    public void d(@NotNull final QualityLevel r2) {
        Intrinsics.checkNotNullParameter(r2, "level");
        t.c(new c(this, r2));
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.c
    public void e(@NotNull final TraceMode r2) {
        Intrinsics.checkNotNullParameter(r2, "mode");
        t.c(new g(r2, this));
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.c
    public void f(@NotNull final String r2) {
        Intrinsics.checkNotNullParameter(r2, "path");
        t.c(new b(r2, this));
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.c
    public void g(@Nullable byte[] r3, long r4) {
        if (this.d.containsKey(Long.valueOf(r4)) == false) goto L8;
        MTBFaceEmotion r0 = new MTBFaceEmotion();
        r0.unserializeFromBin(r3);
        MTBAvatarRole r5 = this.d.get(Long.valueOf(r4));
        if (r5 == null) goto L9;
        r5.setFaceEmotion(r0);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.c
    @NotNull
    public String getSessionId() {
        return this.a;
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.c
    public void h(@Nullable com.yy.hiyo.virtualmetaboltbase.f r4) {
        com.yy.base.logger.m.l("MetaBoltManager", "setMusicSyncCallback", new Object[0]);
        this.f = r4;
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.c
    public void i() {
        t.c(new d(this));
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.c
    public void j(@Nullable byte[] r3, long r4) {
        if (this.d.containsKey(Long.valueOf(r4)) == false) goto L8;
        MTBMusicBeatInfo r0 = new MTBMusicBeatInfo();
        r0.unserializeFromBin(r3);
        MTBAvatarRole r5 = this.d.get(Long.valueOf(r4));
        if (r5 == null) goto L9;
        r5.setMusicBeat(r0);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.c
    public void k(@Nullable com.yy.appbase.common.c r2) {
        if (w() == false) goto L6;
        if (r2 == null) goto L9;
        r2.onFinish();
        return;
    L9:
        return;
    L6:
        if (r2 == null) goto L11;
        this.h.add(r2);
        return;
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.c
    public void l() {
        t.c(new com.yy.hiyo.virtualmetabolt.a(this));
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.c
    public boolean m() {
        if (this.g != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.metabolt.MTBServiceEventHandler
    public void onError(int r2, @Nullable String r3, @Nullable Map<String, String> r4) {
        super.onError(r2, r3, r4);
        com.yy.base.logger.m.d("MetaBoltManager", "MTBServiceEventHandler onError:" + r2 + ' ' + r3, new Object[0]);
    }

    @Override // com.metabolt.MTBServiceEventHandler
    public void onMetaBoltServiceStateChanged(int r3) {
        super.onMetaBoltServiceStateChanged(r3);
        com.yy.base.logger.m.l("MetaBoltManager", "onMetaBoltServiceStateChanged state:" + r3, new Object[0]);
        com.yy.base.taskexecutor.u.W(new f(this));
    }

    @Override // com.metabolt.MTBTrackEngine.TrackMusicBeatHandler
    public int onRecvTrackBetaInfo(@Nullable MTBMusicBeatInfo r4) {
        if (r4 == null) goto L13;
        com.yy.hiyo.virtualmetaboltbase.bean.b r0 = new com.yy.hiyo.virtualmetaboltbase.bean.b();
        r4.unserializeFromBin(r4.serializeToBin());
        r0.b(r4.mBeatInfoBase64Str);
        r0.c(r4.mSerializeBin);
        com.yy.hiyo.virtualmetaboltbase.f r1 = this.f;
        if (r1 == null) goto L7;
        r1.a(r0);
    L7:
        if (this.d.containsKey(Long.valueOf(com.yy.appbase.account.b.n())) == false) goto L14;
        MTBAvatarRole r2 = this.d.get(Long.valueOf(com.yy.appbase.account.b.n()));
        if (r2 == null) goto L15;
        r2.setMusicBeat(r4);
        return 0;
    L15:
        return 0;
    L14:
        return 0;
    L13:
        return 0;
    }

    @Override // com.metabolt.MTBTrackEngine.TrackFaceEmotionHandler
    public int onRecvTrackEmotionInfo(@Nullable MTBFaceEmotion r6) {
        com.yy.hiyo.virtualmetaboltbase.bean.a r0 = new com.yy.hiyo.virtualmetaboltbase.bean.a();
        byte[] r1 = null;
        if (r6 == null) goto L5;
        byte[] r2 = r6.mBs53Data;
    L6:
        r0.b(r2);
        if (r6 == null) goto L9;
        float[] r3 = r6.mHeadPose;
    L10:
        r0.c(r3);
        if (r6 == null) goto L13;
        Byte r4 = Byte.valueOf(r6.mVersion);
    L14:
        r0.e(r4);
        if (r6 == null) goto L17;
        r1 = r6.serializeToBin();
    L17:
        r0.d(r1);
        com.yy.hiyo.virtualmetaboltbase.a r5 = this.e;
        if (r5 == null) goto L20;
        r5.b(r0);
    L20:
        com.yy.hiyo.virtualmetaboltbase.a r7 = this.e;
        if (r7 != null) goto L23;
    L25:
        boolean r8 = false;
    L26:
        if (r8 == true) goto L28;
    L32:
        return 0;
    L28:
        if (this.d.containsKey(Long.valueOf(com.yy.appbase.account.b.n())) == false) goto L32;
        MTBAvatarRole r9 = this.d.get(Long.valueOf(com.yy.appbase.account.b.n()));
        if (r9 == null) goto L32;
        r9.setFaceEmotion(r6);
        goto L32
    L23:
        if (r7.a(r0) == true) goto L25;
        r8 = true;
        goto L26
    L13:
        r4 = null;
        goto L14
    L9:
        r3 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.virtualmetaboltbase.c
    public void release() {
        this.e = null;
        this.f = null;
        this.h.clear();
    }

    public final void u() {
        if (m() == true) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("MetaBoltManager", "destroyManager sessionId:" + this.a, new Object[0]);
        com.metabolt.MetaBoltService r0 = this.b;
        if (r0 == null) goto L8;
        Integer r1 = Integer.valueOf(r0.unInit());
    L9:
        if (r1 != null) goto L12;
    L13:
        com.yy.base.logger.m.d("MetaBoltManager", "unInit metaBolt failed: res: " + r1, new Object[0]);
    L15:
        if (jc.b.a() == false) goto L22;
        LinkedHashMap r2 = new LinkedHashMap();
        r2.putAll(this.d);
        Iterator r3 = r2.entrySet().iterator();
    L18:
        if (r3.hasNext() == false) goto L22;
        Map.Entry r4 = (Map.Entry) r3.next();
        com.metabolt.MetaBoltService r5 = this.b;
        if (r5 == null) goto L18;
        r5.destroyAvatarRole((MTBAvatarRole) r4.getValue());
    L22:
        com.metabolt.MetaBoltService r6 = this.b;
        if (r6 == null) goto L25;
        r6.removeMetaBoltObserver(this);
    L25:
        this.b = null;
        this.d.clear();
        release();
        return;
    L12:
        if (r1.intValue() == 0) goto L15;
    L8:
        r1 = null;
        goto L9
    }

    public boolean w() {
        com.metabolt.MetaBoltService r0 = this.b;
        if (r0 == null) goto L11;
        if (r0 != null) goto L6;
    L8:
        boolean r1 = false;
    L9:
        if (r1 == false) goto L11;
        return true;
    L6:
        if (r0.getMetaBoltServiceState() != 3) goto L8;
        r1 = true;
    L11:
        return false;
    }

    public final int x(@NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r6, "path");
        Intrinsics.checkNotNullParameter(r7, "mToken");
        com.yy.base.logger.m.l("MetaBoltManager", "initManager path:" + r6, new Object[0]);
        if (m() == true) goto L24;
        com.yy.base.logger.m.l("MetaBoltManager", "real initManager path:" + r6, new Object[0]);
        MTBServiceConfig r0 = new MTBServiceConfig();
        r0.context = com.yy.base.g.b;
        r0.appId = v();
        r0.accessToken = r7;
        r0.AIModelPath = r6;
        MetaBoltServiceImpl r8 = new MetaBoltServiceImpl();
        this.b = r8;
        r8.addMetaBoltObserver(this);
        com.metabolt.MetaBoltService r9 = this.b;
        if (r9 == null) goto L7;
        Integer r10 = Integer.valueOf(r9.initWithConfig(r0));
    L9:
        if (r10 == null) goto L11;
        int r2 = r10.intValue();
    L12:
        this.g = r2;
        com.yy.base.logger.m.l("MetaBoltManager", "initManager initWithConfig res:" + r10, new Object[0]);
        if (r10 != null) goto L16;
    L17:
        com.metabolt.MetaBoltService r1 = this.b;
        if (r1 == null) goto L20;
        r1.removeMetaBoltObserver(this);
    L20:
        this.b = null;
        if (r10 != null) goto L23;
        return -1;
    L23:
        return r10.intValue();
    L16:
        if (r10.intValue() == 0) goto L24;
    L11:
        r2 = -1;
        goto L12
    L7:
        r10 = null;
    L24:
        return 0;
    }
}
