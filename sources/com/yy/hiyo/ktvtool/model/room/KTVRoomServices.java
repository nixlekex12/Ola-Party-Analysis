package com.yy.hiyo.ktvtool.model.room;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.f1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomData;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.ktvtool.base.common.KTVBaseModel;
import com.yy.mediaservice.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import net.ihago.ktv.api.biz.AddSongNotify;
import net.ihago.ktv.api.biz.BizPush;
import net.ihago.ktv.api.biz.DelSongNotify;
import net.ihago.ktv.api.biz.DragSortNotify;
import net.ihago.ktv.api.biz.GetConfigRes;
import net.ihago.ktv.api.biz.GetRoomKaraokeInfoRsp;
import net.ihago.ktv.api.biz.KaraokeAddSongRsp;
import net.ihago.ktv.api.biz.KaraokeDelSongRsp;
import net.ihago.ktv.api.biz.KaraokePauseSongRsp;
import net.ihago.ktv.api.biz.KaraokeSongInfo;
import net.ihago.ktv.api.biz.KaraokeSongSetTopRsp;
import net.ihago.ktv.api.biz.KaraokeStartSingRsp;
import net.ihago.ktv.api.biz.KaraokeTerminateSongRsp;
import net.ihago.ktv.api.biz.PauseSongNotify;
import net.ihago.ktv.api.biz.ReportAudioPositionRsp;
import net.ihago.ktv.api.biz.SongSetTopNotify;
import net.ihago.ktv.api.biz.StartSingNotify;
import net.ihago.ktv.api.biz.TerminateSongNotify;
import net.ihago.ktv.api.biz.Uri;
import net.ihago.money.api.interact.GuideNotify;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class KTVRoomServices extends KTVBaseModel implements com.yy.hiyo.channel.cbase.module.ktv.room.b, j1, d1.m {
    private boolean hasHeadset;
    private boolean hasRetryedTerminateSong;

    @KvoFieldAnnotation(name = "kvo_hasWhiteRoomConfig")
    private boolean hasWhiteRoomConfig;
    private final CopyOnWriteArraySet<com.yy.hiyo.channel.cbase.module.ktv.room.a<KTVRoomSongInfo>> mAddSongNotifySet;
    private final com.yy.base.event.kvo.helper.a mBinder;
    private int mCurrentVersion;
    private final CopyOnWriteArraySet<com.yy.hiyo.channel.cbase.module.ktv.room.a<List<com.yy.hiyo.channel.cbase.module.ktv.bean.b>>> mDelSongNotifySet;
    private com.yy.hiyo.proto.callback.f<BizPush> mKTVNotify;
    private KTVRoomData mKTVRoomData;

    @KvoFieldAnnotation(name = "mKTVRoomSongInfoList")
    private List<KTVRoomSongInfo> mKTVRoomSongInfoList;
    private com.yy.hiyo.proto.callback.f<GuideNotify> mKtvGiftNotify;
    private final CopyOnWriteArraySet<com.yy.hiyo.channel.cbase.module.ktv.room.a<GuideNotify>> mKtvGiftNotifySet;
    private Set<String> mMyResouceIds;
    private CopyOnWriteArrayList<KTVRoomSongInfo> mMySongList;
    private String mRoomId;
    private final CopyOnWriteArraySet<com.yy.hiyo.channel.cbase.module.ktv.room.a<com.yy.hiyo.channel.cbase.module.ktv.bean.b>> mSetTopSongNotifySet;
    private final CopyOnWriteArraySet<com.yy.hiyo.channel.cbase.module.ktv.room.a<com.yy.hiyo.channel.cbase.module.ktv.bean.b>> mTerminateSongNotifySet;

    class a implements com.yy.hiyo.proto.callback.f<GuideNotify> {
        final /* synthetic */ KTVRoomServices a;

        a(KTVRoomServices r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull GuideNotify r3) {
            if (r3 == null) goto L7;
            Iterator r0 = KTVRoomServices.access$1100(this.a).iterator();
        L5:
            if (r0.hasNext() == false) goto L9;
            ((com.yy.hiyo.channel.cbase.module.ktv.room.a) r0.next()).h0(r3);
            goto L5
        L9:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "net.ihago.money.api.interact";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((GuideNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class b implements com.yy.hiyo.ktvtool.base.callback.d<GetConfigRes> {
        final /* synthetic */ KTVRoomServices a;

        b(KTVRoomServices r1) {
            this.a = r1;
        }

        public void a(@NonNull @NotNull GetConfigRes r3) {
            this.a.setValue("kvo_hasWhiteRoomConfig", r3.is_queue_white_room);
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r3, String r4) {
            com.yy.base.featurelog.d.a("FTKTVRoomService", "checkSongQueueConfig onError code: %d,error: %s", new Object[]{Integer.valueOf(r3), r4});
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull @NotNull GetConfigRes r1) {
            a(r1);
        }
    }

    static /* synthetic */ class c {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Uri.values().length];
            a = r0;
            r0[Uri.kUriNotUse.ordinal()] = 1;     // Catch: NoSuchFieldError -> L14
        L26:
            a[Uri.kUriAddSongNotify.ordinal()] = 2;     // Catch: NoSuchFieldError -> L15
        L32:
            a[Uri.kUriSongSetTopNotify.ordinal()] = 3;     // Catch: NoSuchFieldError -> L16
        L42:
            a[Uri.kUriDelSongNotify.ordinal()] = 4;     // Catch: NoSuchFieldError -> L17
        L28:
            a[Uri.kUriStartSingNotify.ordinal()] = 5;     // Catch: NoSuchFieldError -> L18
        L34:
            a[Uri.kUriPauseNotify.ordinal()] = 6;     // Catch: NoSuchFieldError -> L19
        L36:
            a[Uri.kUriTerminateSongNotify.ordinal()] = 7;     // Catch: NoSuchFieldError -> L20
        L38:
            a[Uri.kUriDragSortNotify.ordinal()] = 8;     // Catch: NoSuchFieldError -> L21
        L24:
            a[Uri.kUriAudioPositionNotify.ordinal()] = 9;     // Catch: NoSuchFieldError -> L22
        L30:
            a[Uri.KUriBroadcastTransmissionNotify.ordinal()] = 10;     // Catch: NoSuchFieldError -> L23
            return;
        }
    }

    class d implements com.yy.hiyo.ktvtool.base.callback.d<ReportAudioPositionRsp> {
        final /* synthetic */ KTVRoomServices a;

        d(KTVRoomServices r1) {
            this.a = r1;
        }

        public void a(@NonNull ReportAudioPositionRsp r3) {
            com.yy.base.featurelog.d.b("FTKTVRoomService", "reportAudioPosition onSelected", new Object[0]);
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r3, String r4) {
            com.yy.base.featurelog.d.b("FTKTVRoomService", "reportAudioPosition onError code: %d,error: %s", new Object[]{Integer.valueOf(r3), r4});
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull ReportAudioPositionRsp r1) {
            a(r1);
        }
    }

    class e implements com.yy.hiyo.ktvtool.base.callback.d<GetRoomKaraokeInfoRsp> {
        final /* synthetic */ com.yy.hiyo.channel.cbase.module.ktv.a a;
        final /* synthetic */ KTVRoomServices b;

        e(KTVRoomServices r1, com.yy.hiyo.channel.cbase.module.ktv.a r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@NonNull GetRoomKaraokeInfoRsp r4) {
            com.yy.base.featurelog.d.b("FTKTVRoomService", "fetchKTVRoomOrderedSongList onSelected,total song list size: %d", new Object[]{r4.total_songs_count});
            com.yy.hiyo.channel.cbase.module.ktv.bean.c r5 = com.yy.hiyo.channel.cbase.module.ktv.bean.c.a(r4);
            KTVRoomServices.access$002(this.b, r5.c());
            KTVRoomServices.access$100(this.b, r5.b());
            com.yy.hiyo.channel.cbase.module.ktv.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.onSuccess(r5);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r4, String r5) {
            com.yy.base.featurelog.d.a("FTKTVRoomService", "fetchKTVRoomOrderedSongList onError code: %d,error: %s", new Object[]{Integer.valueOf(r4), r5});
            com.yy.hiyo.channel.cbase.module.ktv.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFail(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull GetRoomKaraokeInfoRsp r1) {
            a(r1);
        }
    }

    class f implements com.yy.hiyo.ktvtool.base.callback.d<KaraokeAddSongRsp> {
        final /* synthetic */ com.yy.hiyo.channel.cbase.module.ktv.a a;
        final /* synthetic */ KTVRoomServices b;

        f(KTVRoomServices r1, com.yy.hiyo.channel.cbase.module.ktv.a r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@NonNull KaraokeAddSongRsp r3) {
            com.yy.base.featurelog.d.b("FTKTVRoomService", "addSong onSelected", new Object[0]);
            com.yy.hiyo.channel.cbase.module.ktv.a r4 = this.a;
            if (r4 == null) goto L6;
            r4.onSuccess(Boolean.TRUE);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r4, String r5) {
            com.yy.base.featurelog.d.a("FTKTVRoomService", "addSong onError code: %d,error: %s", new Object[]{Integer.valueOf(r4), r5});
            com.yy.hiyo.channel.cbase.module.ktv.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFail(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull KaraokeAddSongRsp r1) {
            a(r1);
        }
    }

    class g implements com.yy.hiyo.ktvtool.base.callback.d<KaraokeSongSetTopRsp> {
        final /* synthetic */ com.yy.hiyo.channel.cbase.module.ktv.a a;
        final /* synthetic */ KTVRoomServices b;

        g(KTVRoomServices r1, com.yy.hiyo.channel.cbase.module.ktv.a r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@NonNull KaraokeSongSetTopRsp r3) {
            com.yy.base.featurelog.d.b("FTKTVRoomService", "set song top onSelected", new Object[0]);
            com.yy.hiyo.channel.cbase.module.ktv.a r4 = this.a;
            if (r4 == null) goto L6;
            r4.onSuccess(Boolean.TRUE);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r4, String r5) {
            com.yy.base.featurelog.d.a("FTKTVRoomService", "setSongTop onError: %s", new Object[]{r5});
            com.yy.hiyo.channel.cbase.module.ktv.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFail(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull KaraokeSongSetTopRsp r1) {
            a(r1);
        }
    }

    class h implements com.yy.hiyo.ktvtool.base.callback.d<KaraokeStartSingRsp> {
        final /* synthetic */ com.yy.hiyo.channel.cbase.module.ktv.a a;
        final /* synthetic */ KTVRoomServices b;

        h(KTVRoomServices r1, com.yy.hiyo.channel.cbase.module.ktv.a r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@NonNull KaraokeStartSingRsp r8) {
            com.yy.base.featurelog.d.b("FTKTVRoomService", "start song onSelected", new Object[0]);
            if (ServiceManagerProxy.d() != null) goto L5;
        L73:
            com.yy.hiyo.channel.cbase.module.ktv.a r9 = this.a;
            if (r9 == null) goto L78;
            r9.onSuccess(Boolean.TRUE);
            return;
        L78:
            return;
        L5:
            if (ServiceManagerProxy.d().U(x.class) == null) goto L73;
            com.yy.mediaservice.room.a r0 = ((x) ServiceManagerProxy.d().U(x.class)).SE(KTVRoomServices.access$200(this.b), false);
            if (r0 == null) goto L73;
            if (r8.sound_parameters.size() == 0) goto L38;
            r0.setEnableReverb(true);
            com.yy.hiyo.voice.base.bean.f r2 = new com.yy.hiyo.voice.base.bean.f();
            Map<String, Float> r4 = r8.sound_parameters;
            if (r4.containsKey("reverber-ance") == false) goto L14;
            r2.c = r4.get("reverber-ance").floatValue();
        L14:
            if (r4.containsKey("room-size") == false) goto L17;
            r2.a = r4.get("room-size").floatValue();
        L17:
            if (r4.containsKey("tonelow") == false) goto L20;
            r2.e = r4.get("tonelow").floatValue();
        L20:
            if (r4.containsKey("drygain") == false) goto L23;
            r2.h = r4.get("drygain").floatValue();
        L23:
            if (r4.containsKey("hfdamp-ing") == false) goto L26;
            r2.d = r4.get("hfdamp-ing").floatValue();
        L26:
            if (r4.containsKey("tonehigh") == false) goto L29;
            r2.f = r4.get("tonehigh").floatValue();
        L29:
            if (r4.containsKey("wetgain") == false) goto L32;
            r2.g = r4.get("wetgain").floatValue();
        L32:
            if (r4.containsKey("predelay") == false) goto L35;
            r2.b = r4.get("predelay").floatValue();
        L35:
            if (r4.containsKey("stere-owidth") == false) goto L37;
            r2.i = r4.get("stere-owidth").floatValue();
        L37:
            r0.l(r2);
        L40:
            if (r8.equalizer.size() == 0) goto L46;
            r0.setEnableEqualizer(true);
            int[] r3 = new int[r8.equalizer.size()];
            int r5 = 0;
        L43:
            if (r5 >= r8.equalizer.size()) goto L45;
            r3[r5] = r8.equalizer.get(r5).intValue();
            r5 = r5 + 1;
            goto L43
        L45:
            r0.setEqGains(r3);
        L48:
            if (r8.compressor.size() == 0) goto L68;
            r0.setEnableCompressor(true);
            com.yy.hiyo.voice.base.bean.a r6 = new com.yy.hiyo.voice.base.bean.a();
            Map<String, Integer> r7 = r8.compressor;
            if (r7.containsKey("threshold") == false) goto L53;
            r6.a = r7.get("threshold").intValue();
        L53:
            if (r7.containsKey("makeupGain") == false) goto L56;
            r6.b = r7.get("makeupGain").intValue();
        L56:
            if (r7.containsKey("ratio") == false) goto L59;
            r6.c = r7.get("ratio").intValue();
        L59:
            if (r7.containsKey("knee") == false) goto L62;
            r6.d = r7.get("knee").intValue();
        L62:
            if (r7.containsKey("releaseTime") == false) goto L65;
            r6.e = r7.get("releaseTime").intValue();
        L65:
            if (r7.containsKey("attackTime") == false) goto L67;
            r6.f = r7.get("attackTime").intValue();
        L67:
            r0.e(r6);
        L70:
            if (r8.limiter.size() != 9) goto L72;
            r0.setEnableLimiter(true);
            com.yy.hiyo.voice.base.bean.b r10 = new com.yy.hiyo.voice.base.bean.b();
            List<Float> r11 = r8.limiter;
            r10.a = r11.get(0).floatValue();
            r10.b = r11.get(1).floatValue();
            r10.c = r11.get(2).floatValue();
            r10.d = r11.get(3).floatValue();
            r10.e = r11.get(4).floatValue();
            r10.f = r11.get(5).floatValue();
            r10.g = r11.get(6).floatValue();
            r10.h = r11.get(7).floatValue();
            r10.i = r11.get(8).floatValue();
            r0.o(r10);
            goto L73
        L72:
            r0.setEnableLimiter(false);
            goto L73
        L68:
            r0.setEnableCompressor(false);
            goto L70
        L46:
            r0.setEnableEqualizer(false);
            goto L48
        L38:
            r0.setEnableReverb(false);
            goto L40
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r4, String r5) {
            com.yy.base.featurelog.d.a("FTKTVRoomService", "start song onError: %s", new Object[]{r5});
            com.yy.hiyo.channel.cbase.module.ktv.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFail(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull KaraokeStartSingRsp r1) {
            a(r1);
        }
    }

    class i implements com.yy.hiyo.ktvtool.base.callback.d<KaraokePauseSongRsp> {
        final /* synthetic */ com.yy.hiyo.channel.cbase.module.ktv.a a;
        final /* synthetic */ KTVRoomServices b;

        i(KTVRoomServices r1, com.yy.hiyo.channel.cbase.module.ktv.a r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@NonNull KaraokePauseSongRsp r3) {
            com.yy.base.featurelog.d.b("FTKTVRoomService", "pause song onSelected", new Object[0]);
            com.yy.hiyo.channel.cbase.module.ktv.a r4 = this.a;
            if (r4 == null) goto L6;
            r4.onSuccess(Boolean.TRUE);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r4, String r5) {
            com.yy.base.featurelog.d.a("FTKTVRoomService", "pauseSong onError: %s", new Object[]{r5});
            com.yy.hiyo.channel.cbase.module.ktv.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFail(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull KaraokePauseSongRsp r1) {
            a(r1);
        }
    }

    class j implements com.yy.hiyo.ktvtool.base.callback.d<KaraokeDelSongRsp> {
        final /* synthetic */ com.yy.hiyo.channel.cbase.module.ktv.a a;
        final /* synthetic */ KTVRoomServices b;

        j(KTVRoomServices r1, com.yy.hiyo.channel.cbase.module.ktv.a r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@NonNull KaraokeDelSongRsp r3) {
            com.yy.base.featurelog.d.b("FTKTVRoomService", "delete song onSelected", new Object[0]);
            com.yy.hiyo.channel.cbase.module.ktv.a r4 = this.a;
            if (r4 == null) goto L6;
            r4.onSuccess(Boolean.TRUE);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r4, String r5) {
            com.yy.base.featurelog.d.a("FTKTVRoomService", "deleteSong onError: %s", new Object[]{r5});
            com.yy.hiyo.channel.cbase.module.ktv.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFail(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull KaraokeDelSongRsp r1) {
            a(r1);
        }
    }

    class k implements com.yy.hiyo.ktvtool.base.callback.d<KaraokeTerminateSongRsp> {
        final /* synthetic */ com.yy.hiyo.channel.cbase.module.ktv.a a;
        final /* synthetic */ String b;
        final /* synthetic */ KTVRoomServices c;

        k(KTVRoomServices r1, com.yy.hiyo.channel.cbase.module.ktv.a r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ void a(k r0, String r1) {
            r0.b(r1);
        }

        private /* synthetic */ void b(String r4) {
            if (this.c.getCurrentKTVRoomData() != null) goto L5;
            return;
        L5:
            if (this.c.getCurrentKTVRoomData().getCurrentSongInfo() != null) goto L7;
            return;
        L7:
            if (r4.equals(this.c.getCurrentKTVRoomData().getCurrentSongInfo().getSongId()) == false) goto L12;
            this.c.terminateSong(r4, 1, null);
            KTVRoomServices.access$302(this.c, true);
            return;
        }

        public void c(@NonNull KaraokeTerminateSongRsp r3) {
            com.yy.base.featurelog.d.b("FTKTVRoomService", "terminate song onSelected", new Object[0]);
            com.yy.hiyo.channel.cbase.module.ktv.a r4 = this.a;
            if (r4 == null) goto L6;
            r4.onSuccess(Boolean.TRUE);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r4, String r5) {
            com.yy.base.featurelog.d.a("FTKTVRoomService", "terminateSong onError: %s", new Object[]{r5});
            com.yy.hiyo.channel.cbase.module.ktv.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFail(r4, r5);
        L6:
            if (KTVRoomServices.access$300(this.c) == true) goto L9;
            final String r6 = this.b;
            u.X(new com.yy.hiyo.ktvtool.model.room.a(this, r6), 1000);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(@NonNull KaraokeTerminateSongRsp r1) {
            c(r1);
        }
    }

    class l implements com.yy.hiyo.proto.callback.f<BizPush> {
        final /* synthetic */ KTVRoomServices a;

        l(KTVRoomServices r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull BizPush r6) {
            com.yy.base.featurelog.d.b("FTKTVRoomService", "received ktv notify value: %d", new Object[]{Integer.valueOf(r6.getUriValue())});
            KTVRoomServices.access$302(this.a, false);
            switch(c.a[r6.uri.ordinal()]) {
                case 2: goto L11;
                case 3: goto L10;
                case 4: goto L9;
                case 5: goto L8;
                case 6: goto L7;
                case 7: goto L6;
                case 8: goto L5;
                default: goto L19;
            };
        L5:
            KTVRoomServices.access$1000(this.a, r6.drag_sort_notify);
            return;
        L6:
            KTVRoomServices.access$900(this.a, r6.terminate_song_notify);
            return;
        L7:
            KTVRoomServices.access$800(this.a, r6.pause_song_notify);
            return;
        L8:
            KTVRoomServices.access$700(this.a, r6.start_sing_notify);
            return;
        L9:
            KTVRoomServices.access$600(this.a, r6.del_song_notify);
            return;
        L10:
            KTVRoomServices.access$500(this.a, r6.song_set_top_notify);
            return;
        L11:
            m.l("KTVAddSong", "receive add song notify current time: %s", new Object[]{Long.valueOf(System.currentTimeMillis())});
            KTVRoomServices.access$400(this.a, r6.add_song_notify);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "net.ihago.ktv.api.biz";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((BizPush) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public KTVRoomServices(com.yy.hiyo.ktvtool.base.common.d r1) {
        super(r1);
        this.mKTVRoomSongInfoList = new ArrayList();
        this.mKTVRoomData = new KTVRoomData();
        this.mMyResouceIds = new CopyOnWriteArraySet();
        this.mMySongList = new CopyOnWriteArrayList();
        this.mAddSongNotifySet = new CopyOnWriteArraySet();
        this.mDelSongNotifySet = new CopyOnWriteArraySet();
        this.mTerminateSongNotifySet = new CopyOnWriteArraySet();
        this.mSetTopSongNotifySet = new CopyOnWriteArraySet();
        this.mKtvGiftNotifySet = new CopyOnWriteArraySet();
        this.mRoomId = "";
        this.hasRetryedTerminateSong = false;
        this.hasHeadset = false;
        this.hasWhiteRoomConfig = false;
        this.mBinder = new com.yy.base.event.kvo.helper.a(this);
        this.mKTVNotify = new l(this);
        this.mKtvGiftNotify = new a(this);
    }

    static /* synthetic */ int access$002(KTVRoomServices r0, int r1) {
        r0.mCurrentVersion = r1;
        return r1;
    }

    static /* synthetic */ void access$100(KTVRoomServices r0, List r1) {
        r0.setKTVRoomSongInfoListInner(r1);
    }

    static /* synthetic */ void access$1000(KTVRoomServices r0, DragSortNotify r1) {
        r0.handleDragSortNotify(r1);
    }

    static /* synthetic */ CopyOnWriteArraySet access$1100(KTVRoomServices r0) {
        return r0.mKtvGiftNotifySet;
    }

    static /* synthetic */ boolean access$1200(KTVRoomServices r0) {
        return r0.hasWhiteRoomConfig;
    }

    static /* synthetic */ String access$200(KTVRoomServices r0) {
        return r0.mRoomId;
    }

    static /* synthetic */ boolean access$300(KTVRoomServices r0) {
        return r0.hasRetryedTerminateSong;
    }

    static /* synthetic */ boolean access$302(KTVRoomServices r0, boolean r1) {
        r0.hasRetryedTerminateSong = r1;
        return r1;
    }

    static /* synthetic */ void access$400(KTVRoomServices r0, AddSongNotify r1) {
        r0.handleAddNotify(r1);
    }

    static /* synthetic */ void access$500(KTVRoomServices r0, SongSetTopNotify r1) {
        r0.handleSetTopNotify(r1);
    }

    static /* synthetic */ void access$600(KTVRoomServices r0, DelSongNotify r1) {
        r0.handleDelNotify(r1);
    }

    static /* synthetic */ void access$700(KTVRoomServices r0, StartSingNotify r1) {
        r0.handleStartNotify(r1);
    }

    static /* synthetic */ void access$800(KTVRoomServices r0, PauseSongNotify r1) {
        r0.handlePauseNotify(r1);
    }

    static /* synthetic */ void access$900(KTVRoomServices r0, TerminateSongNotify r1) {
        r0.handleTerminateNotify(r1);
    }

    private void checkQueueWhiteRoomConfig() {
        com.yy.hiyo.ktvtool.service.c.n().b(this.mRoomId, new b(this));
    }

    private void handleAddNotify(@NonNull AddSongNotify r6) {
        com.yy.base.featurelog.d.b("FTKTVRoomService", "add song notify version: %d", new Object[]{r6.version});
        KaraokeSongInfo r1 = r6.song;
        Object[] r0 = new Object[1];
        if (r1 != null) goto L5;
        String r4 = "unKnown";
    L6:
        r0[0] = r4;
        com.yy.base.featurelog.d.b("FTKTVRoomService", "add song notify song id: %s", r0);
        if (r1 == null) goto L9;
        KTVRoomSongInfo r2 = KTVRoomSongInfo.convertTo(r1);
    L11:
        if (shouldFetch(r6.version.intValue()) == false) goto L13;
        fetchKTVRoomOrderedSongList(null);
    L15:
        if (r2 == null) goto L20;
        Iterator<com.yy.hiyo.channel.cbase.module.ktv.room.a<KTVRoomSongInfo>> r3 = this.mAddSongNotifySet.iterator();
    L18:
        if (r3.hasNext() == false) goto L20;
        r3.next().h0(r2);
    L20:
        this.mCurrentVersion = r6.version.intValue();
        return;
    L13:
        if (r2 == null) goto L15;
        ArrayList r5 = new ArrayList(this.mKTVRoomSongInfoList);
        r5.add(r2);
        setKTVRoomSongInfoListInner(r5);
        goto L15
    L9:
        r2 = null;
        goto L11
    L5:
        r4 = r1.id;
        goto L6
    }

    private void handleDelNotify(@NonNull DelSongNotify r13) {
        com.yy.base.featurelog.d.b("FTKTVRoomService", "delete song notify version: %d", new Object[]{r13.version});
        ArrayList r0 = new ArrayList(r13.song);
        ArrayList r1 = new ArrayList(r0.size());
        if (shouldFetch(r13.version.intValue()) == false) goto L6;
        fetchKTVRoomOrderedSongList(null);
    L23:
        Iterator<com.yy.hiyo.channel.cbase.module.ktv.room.a<List<com.yy.hiyo.channel.cbase.module.ktv.bean.b>>> r2 = this.mDelSongNotifySet.iterator();
    L25:
        if (r2.hasNext() == false) goto L27;
        r2.next().h0(r1);
        goto L25
    L27:
        this.mCurrentVersion = r13.version.intValue();
        return;
    L6:
        if (r.f(r0) == true) goto L23;
        List<KTVRoomSongInfo> r3 = new ArrayList(this.mKTVRoomSongInfoList);
        int r4 = this.mKTVRoomSongInfoList.size();
        int r5 = 0;
    L8:
        if (r5 >= r4) goto L22;
        KTVRoomSongInfo r6 = this.mKTVRoomSongInfoList.get(r5);
        if (r6 == null) goto L21;
        int r7 = r0.size();
        int r8 = 0;
    L13:
        if (r8 >= r7) goto L21;
        KaraokeSongInfo r9 = (KaraokeSongInfo) r0.get(r8);
        if (r9 == null) goto L20;
        if (p1.k(r6.getSongId(), r9.id) == false) goto L20;
        r1.add(new com.yy.hiyo.channel.cbase.module.ktv.bean.b.a().e(r6).g(r13.opt_uid.longValue()).f(r13.del_flag.intValue()).d());
        r3.remove(r6);
    L20:
        r8 = r8 + 1;
    L21:
        r5 = r5 + 1;
        goto L8
    L22:
        setKTVRoomSongInfoListInner(r3);
        goto L23
    }

    private void handleDragSortNotify(@NonNull DragSortNotify r5) {
        if (com.yy.hiyo.proto.r.u(r5.room_info.common_ret.err_code.intValue()) == false) goto L5;
        com.yy.base.featurelog.d.b("FTKTVRoomService", "handleDragSortNotify onSelected,total song list size: %d", new Object[]{r5.room_info.total_songs_count});
        com.yy.hiyo.channel.cbase.module.ktv.bean.c r6 = com.yy.hiyo.channel.cbase.module.ktv.bean.c.a(r5.room_info);
        this.mCurrentVersion = r6.c();
        setKTVRoomSongInfoListInner(r6.b());
        return;
    L5:
        com.yy.base.featurelog.d.b("FTKTVRoomService", "handleDragSortNotify error, reload song list", new Object[0]);
        fetchKTVRoomOrderedSongList(null);
    }

    private void handleNotify(KaraokeSongInfo r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        KTVRoomSongInfo r7 = KTVRoomSongInfo.convertTo(r6);
        ArrayList r0 = new ArrayList(this.mKTVRoomSongInfoList);
        int r1 = 0;
        int r2 = this.mKTVRoomSongInfoList.size();
    L5:
        if (r1 >= r2) goto L12;
        KTVRoomSongInfo r3 = this.mKTVRoomSongInfoList.get(r1);
        if (r3 == null) goto L11;
        if (p1.k(r3.getSongId(), r7.getSongId()) == false) goto L11;
        r0.remove(r1);
        r0.add(r1, r7);
    L11:
        r1 = r1 + 1;
    L12:
        setKTVRoomSongInfoListInner(r0);
    }

    private void handlePauseNotify(@NonNull PauseSongNotify r6) {
        com.yy.base.featurelog.d.b("FTKTVRoomService", "pause song notify version: %d", new Object[]{r6.version});
        if (shouldFetch(r6.version.intValue()) == false) goto L5;
        fetchKTVRoomOrderedSongList(null);
    L10:
        this.mCurrentVersion = r6.version.intValue();
        return;
    L5:
        KaraokeSongInfo r1 = r6.song;
        Object[] r0 = new Object[1];
        if (r1 != null) goto L8;
        String r4 = "unKnown";
    L9:
        r0[0] = r4;
        com.yy.base.featurelog.d.b("FTKTVRoomService", "pause song notify song id: %s", r0);
        handleNotify(r1);
        goto L10
    L8:
        r4 = r1.id;
        goto L9
    }

    private void handleRemoveSong(List<KTVRoomSongInfo> r11) {
        Object[] r1 = new Object[1];
        if (r11 != null) goto L5;
        int r3 = 0;
    L6:
        r1[0] = Integer.valueOf(r3);
        com.yy.base.featurelog.d.b("FTKTVRoomService", "handleRemoveSong, newList size =  %s", r1);
        if (r11 != null) goto L9;
        return;
    L9:
        Iterator<KTVRoomSongInfo> r2 = this.mKTVRoomSongInfoList.iterator();
    L11:
        if (r2.hasNext() == false) goto L27;
        KTVRoomSongInfo r4 = r2.next();
        if (r4 == null) goto L11;
        Iterator<KTVRoomSongInfo> r5 = r11.iterator();
    L16:
        if (r5.hasNext() == false) goto L22;
        KTVRoomSongInfo r6 = r5.next();
        if (r6 == null) goto L16;
        if (p1.k(r4.getSongId(), r6.getSongId()) == false) goto L16;
        boolean r7 = true;
    L23:
        if (r7 == true) goto L11;
        if (r4.getUid() != com.yy.appbase.account.b.n()) goto L11;
        com.yy.base.featurelog.d.b("FTKTVRoomService", "handleRemoveSong, songInfo =  %s", new Object[]{r4.toString()});
        getKtvManager().d().setMusicRequestStatus(r4.getResourceId(), false);
        goto L11
    L22:
        r7 = false;
        goto L23
    L27:
        return;
    L5:
        r3 = r11.size();
        goto L6
    }

    private void handleSetTopNotify(@NonNull SongSetTopNotify r7) {
        com.yy.base.featurelog.d.b("FTKTVRoomService", "set song top notify version: %d", new Object[]{r7.version});
        com.yy.hiyo.channel.cbase.module.ktv.bean.b r4 = null;
        if (shouldFetch(r7.version.intValue()) == false) goto L5;
        fetchKTVRoomOrderedSongList(null);
    L12:
        if (r4 == null) goto L19;
        Iterator<com.yy.hiyo.channel.cbase.module.ktv.room.a<com.yy.hiyo.channel.cbase.module.ktv.bean.b>> r0 = this.mSetTopSongNotifySet.iterator();
    L15:
        if (r0.hasNext() == false) goto L19;
        com.yy.hiyo.channel.cbase.module.ktv.room.a<com.yy.hiyo.channel.cbase.module.ktv.bean.b> r1 = r0.next();
        if (r1 == null) goto L15;
        r1.h0(r4);
    L19:
        this.mCurrentVersion = r7.version.intValue();
        return;
    L5:
        KaraokeSongInfo r2 = r7.song;
        Object[] r3 = new Object[1];
        if (r2 != null) goto L8;
        String r5 = "unKnown";
    L9:
        r3[0] = r5;
        com.yy.base.featurelog.d.b("FTKTVRoomService", "set top song notify song id: %s", r3);
        if (r2 == null) goto L12;
        KTVRoomSongInfo r6 = KTVRoomSongInfo.convertTo(r2);
        moveToTop(r6);
        r4 = new com.yy.hiyo.channel.cbase.module.ktv.bean.b.a().e(r6).g(r7.opt_uid.longValue()).d();
        goto L12
    L8:
        r5 = r2.id;
        goto L9
    }

    private void handleStartNotify(StartSingNotify r6) {
        com.yy.base.featurelog.d.b("FTKTVRoomService", "start song notify version: %d", new Object[]{r6.version});
        if (shouldFetch(r6.version.intValue()) == false) goto L5;
        fetchKTVRoomOrderedSongList(null);
    L10:
        this.mCurrentVersion = r6.version.intValue();
        return;
    L5:
        KaraokeSongInfo r1 = r6.song;
        Object[] r0 = new Object[1];
        if (r1 != null) goto L8;
        String r4 = "unKnown";
    L9:
        r0[0] = r4;
        com.yy.base.featurelog.d.b("FTKTVRoomService", "start song notify song id: %s", r0);
        handleNotify(r1);
        goto L10
    L8:
        r4 = r1.id;
        goto L9
    }

    private void handleTerminateNotify(@NonNull TerminateSongNotify r7) {
        int r2 = 0;
        com.yy.base.featurelog.d.b("FTKTVRoomService", "terminate song notify version: %d, flag:%s, optUid:%s", new Object[]{r7.version, r7.flag, r7.opt_uid});
        KaraokeSongInfo r0 = r7.terminate_song;
        Object[] r3 = new Object[1];
        if (r0 != null) goto L5;
        String r4 = "unKnown";
    L6:
        r3[0] = r4;
        com.yy.base.featurelog.d.b("FTKTVRoomService", "terminate song notify song id: %s", r3);
        KaraokeSongInfo r1 = r7.next_song;
        KTVRoomSongInfo r5 = KTVRoomSongInfo.convertTo(r0);
        KTVRoomSongInfo.convertTo(r1);
        if (shouldFetch(r7.version.intValue()) == false) goto L9;
        fetchKTVRoomOrderedSongList(null);
    L18:
        com.yy.hiyo.channel.cbase.module.ktv.bean.b r6 = new com.yy.hiyo.channel.cbase.module.ktv.bean.b.a().e(r5).g(r7.opt_uid.longValue()).f(r7.flag.intValue()).d();
        Iterator<com.yy.hiyo.channel.cbase.module.ktv.room.a<com.yy.hiyo.channel.cbase.module.ktv.bean.b>> r8 = this.mTerminateSongNotifySet.iterator();
    L20:
        if (r8.hasNext() == false) goto L22;
        r8.next().h0(r6);
        goto L20
    L22:
        this.mCurrentVersion = r7.version.intValue();
        return;
    L9:
        ArrayList r9 = new ArrayList(this.mKTVRoomSongInfoList);
        int r10 = this.mKTVRoomSongInfoList.size();
    L10:
        if (r2 >= r10) goto L17;
        KTVRoomSongInfo r11 = this.mKTVRoomSongInfoList.get(r2);
        if (r11 == null) goto L16;
        if (p1.k(r11.getSongId(), r5.getSongId()) == false) goto L16;
        r9.remove(r2);
    L16:
        r2 = r2 + 1;
    L17:
        setKTVRoomSongInfoListInner(r9);
        goto L18
    L5:
        r4 = r0.id;
        goto L6
    }

    private void moveToTop(KTVRoomSongInfo r6) {
        ArrayList r0 = new ArrayList(this.mKTVRoomSongInfoList.size());
        Iterator<KTVRoomSongInfo> r1 = this.mKTVRoomSongInfoList.iterator();
    L4:
        if (r1.hasNext() == false) goto L11;
        KTVRoomSongInfo r2 = r1.next();
        if (r2 == null) goto L4;
        if (p1.k(r2.getSongId(), r6.getSongId()) == true) goto L4;
        r0.add(r2);
        goto L4
    L11:
        if (r.f(r0) == false) goto L13;
    L15:
        setKTVRoomSongInfoListInner(r0);
        return;
    L13:
        if (r0.get(0) == null) goto L15;
        r0.add(1, r6);
        goto L15
    }

    private boolean needSyncStatus(KTVRoomSongInfo r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        KTVRoomSongInfo r1 = this.mKTVRoomData.getCurrentSongInfo();
        if (r1 != null) goto L9;
        return false;
    L9:
        if (r5.isSinger() == true) goto L11;
    L21:
        return false;
    L11:
        if (p1.k(r1.getSongId(), r5.getSongId()) == false) goto L21;
        if (r1.getStatus() == r5.getStatus()) goto L21;
        if (r1.getStatus() != 1) goto L18;
        startSong(r1.getSongId(), null);
    L20:
        return true;
    L18:
        if (r1.getStatus() != 2) goto L20;
        pauseSong(r1.getSongId(), null);
        goto L20
    }

    private void registerKTVNotify() {
        com.yy.hiyo.proto.r.o().B(this.mKTVNotify);
    }

    private void setKTVRoomData(KTVRoomSongInfo r4, String r5) {
        KTVRoomSongInfo r0 = this.mKTVRoomData.getCurrentSongInfo();
        if (r4 != null) goto L5;
        String r1 = "";
    L7:
        if (p1.k(r0.getSongId(), r1) == false) goto L9;
    L11:
        this.mKTVRoomData.setKTVRoomData(r4, r5);
        return;
    L9:
        if (p1.G(r0.getSongId()) == false) goto L11;
        r0.setStatus(3);
        goto L11
    L5:
        r1 = r4.getSongId();
        goto L7
    }

    private void setKTVRoomSongInfoList(List<KTVRoomSongInfo> r2) {
        if (r.f(r2) == true) goto L5;
        this.mKTVRoomSongInfoList = new ArrayList(r2);
        KTVRoomSongInfo r3 = r2.get(0);
    L6:
        setKTVRoomData(r3, this.mRoomId);
        updateMySongList();
        notifyKvoEvent("mKTVRoomSongInfoList");
        return;
    L5:
        this.mKTVRoomSongInfoList = new ArrayList();
        r3 = null;
        goto L6
    }

    private void setKTVRoomSongInfoListInner(List<KTVRoomSongInfo> r1) {
        handleRemoveSong(r1);
        setKTVRoomSongInfoList(r1);
    }

    private boolean shouldFetch(int r2) {
        if ((r2 - this.mCurrentVersion) != 1) goto L7;
        return false;
    L7:
        return true;
    }

    private void unRegisterKTVNotify() {
        com.yy.hiyo.proto.r.o().S(this.mKTVNotify);
    }

    private void updateMySongList() {
        this.mMyResouceIds.clear();
        this.mMySongList.clear();
        Iterator<KTVRoomSongInfo> r0 = this.mKTVRoomSongInfoList.iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        KTVRoomSongInfo r1 = r0.next();
        if (r1 == null) goto L4;
        if (r1.getUid() != com.yy.appbase.account.b.n()) goto L4;
        if (this.mMyResouceIds.contains(r1.getResourceId()) == true) goto L4;
        this.mMySongList.add(r1);
        this.mMyResouceIds.add(r1.getResourceId());
        goto L4
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public void addSong(@NonNull String r4, @Nullable com.yy.hiyo.channel.cbase.module.ktv.a<Boolean> r5) {
        com.yy.hiyo.ktvtool.service.c.n().o(this.mRoomId, r4, new f(this, r5));
    }

    public void bindData() {
        this.mBinder.a();
        this.mBinder.d(this.mKTVRoomData.getCurrentSongInfo());
        getContext().a().getChannel().T2().o2(this);
        getContext().a().getChannel().t3().Na(this);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public boolean canAddSong() {
        if (this.mKTVRoomSongInfoList.size() < 50) goto L5;
    L9:
        com.yy.base.featurelog.d.b("FTKTVList", "reach limit, cannot request song", new Object[0]);
        return false;
    L5:
        if (this.mMySongList.size() >= 25) goto L9;
        com.yy.base.featurelog.d.b("FTKTVList", "not reach limit, can request song", new Object[0]);
        return true;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public void deleteSong(@NonNull String r4, @Nullable com.yy.hiyo.channel.cbase.module.ktv.a<Boolean> r5) {
        com.yy.hiyo.ktvtool.service.c.n().p(this.mRoomId, r4, new j(this, r5));
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public void downStage() {
        if (this.mRoomId.isEmpty() == false) goto L10;
        com.yy.hiyo.ktvtool.base.common.f r0 = this.mContext;
        if (r0 == null) goto L10;
        if (r0.b() == null) goto L10;
        this.mRoomId = this.mContext.b().getRoomId();
    L10:
        if (this.mRoomId.isEmpty() == false) goto L12;
        return;
    L12:
        com.yy.hiyo.ktvtool.service.c.n().d(this.mRoomId);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public void fetchKTVRoomOrderedSongList(@Nullable com.yy.hiyo.channel.cbase.module.ktv.a<com.yy.hiyo.channel.cbase.module.ktv.bean.c> r4) {
        fetchKTVRoomOrderedSongList(this.mRoomId, 0, -1, r4);
    }

    public void fetchKTVRoomOrderedSongList(@NonNull String r3, int r4, int r5, @Nullable com.yy.hiyo.channel.cbase.module.ktv.a<com.yy.hiyo.channel.cbase.module.ktv.bean.c> r6) {
        com.yy.hiyo.ktvtool.service.c.n().e(r3, r4, r5, new e(this, r6));
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public KTVRoomData getCurrentKTVRoomData() {
        return this.mKTVRoomData;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public List<KTVRoomSongInfo> getKTVRoomSongInfoList() {
        return this.mKTVRoomSongInfoList;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public /* bridge */ /* synthetic */ List getMySongList() {
        return getMySongList();
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public CopyOnWriteArrayList<KTVRoomSongInfo> getMySongList() {
        return this.mMySongList;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public boolean hasHeadset() {
        return this.hasHeadset;
    }

    public boolean hasWhiteRoomConfig() {
        return this.hasWhiteRoomConfig;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public boolean isMySong(String r6) {
        Iterator<KTVRoomSongInfo> r0 = this.mMySongList.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        KTVRoomSongInfo r1 = r0.next();
        if (r1 == null) goto L4;
        if (p1.k(r1.getResourceId(), r6) == false) goto L4;
        com.yy.base.featurelog.d.b("FTKTVList", "is my request song : %s", new Object[]{r6});
        return true;
    L11:
        com.yy.base.featurelog.d.b("FTKTVList", "is not my request song : %s", new Object[]{r6});
        return false;
    }

    @Override // com.yy.hiyo.ktvtool.base.common.KTVBaseModel, com.yy.hiyo.ktvtool.base.common.e
    public void onCreate(com.yy.hiyo.ktvtool.base.common.f r4) {
        super.onCreate(r4);
        com.yy.base.featurelog.d.b("FTKTVRoomService", "KTVRoomServices onCreate", new Object[0]);
        this.mRoomId = r4.b().getRoomId();
        registerKTVNotify();
        com.yy.hiyo.proto.r.o().B(this.mKtvGiftNotify);
        fetchKTVRoomOrderedSongList(null);
        bindData();
        com.yy.hiyo.ktvtool.report.a.k0(this.mRoomId);
        com.yy.hiyo.ktvtool.report.a.j0(r4.a().getChannel().R2().yf().getPluginId());
        checkQueueWhiteRoomConfig();
    }

    @KvoMethodAnnotation(name = "uid", sourceClass = KTVRoomSongInfo.class)
    public void onCurrentSingerChanged(com.yy.base.event.kvo.b r8) {
        h1 r0 = getContext().a().getChannel().T2();
        boolean r1 = r0.Fa(com.yy.appbase.account.b.n());
        if (r1 == true) goto L5;
        r1 = r0.g6().isInOtherSeat(com.yy.appbase.account.b.n());
    L5:
        this.mKTVRoomData.isInSeat(r1);
        int r2 = 2;
        if (((KTVRoomSongInfo) r8.t()).isSinger() == false) goto L9;
        this.mKTVRoomData.setSelectSongPolicy(2);
        this.mKTVRoomData.getRoleInfo().setSelectSongPolicy(1);
        this.mKTVRoomData.getRoleInfo().setPauseSongPolicy(1);
        this.mKTVRoomData.getRoleInfo().setCutSongPolicy(1);
    L20:
        int r9 = getContext().a().getChannel().t3().H1(com.yy.appbase.account.b.n());
        this.mKTVRoomData.isOwnerOrMaster(r9, getContext().a().getChannel().t3().N());
        return;
    L9:
        if (getContext().b().isKTVPlayManager(com.yy.appbase.account.b.n()) == true) goto L11;
    L13:
        boolean r10 = false;
    L14:
        if (r10 == false) goto L16;
        this.mKTVRoomData.getRoleInfo().setPauseSongPolicy(1);
        this.mKTVRoomData.getRoleInfo().setCutSongPolicy(1);
    L17:
        if (r1 == true) goto L19;
        r2 = 1;
    L19:
        this.mKTVRoomData.setSelectSongPolicy(r2);
        goto L20
    L16:
        this.mKTVRoomData.getRoleInfo().setPauseSongPolicy(0);
        this.mKTVRoomData.getRoleInfo().setCutSongPolicy(0);
        goto L17
    L11:
        if (r0.Fa(com.yy.appbase.account.b.n()) == false) goto L13;
        r10 = true;
        goto L14
    }

    @Override // com.yy.hiyo.ktvtool.base.common.KTVBaseModel, com.yy.hiyo.ktvtool.base.common.e
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.featurelog.d.b("FTKTVRoomService", "KTVRoomServices onDestroy", new Object[0]);
        this.mRoomId = "";
        this.hasRetryedTerminateSong = false;
        this.mCurrentVersion = 0;
        this.mMyResouceIds.clear();
        this.mMySongList.clear();
        unRegisterKTVNotify();
        com.yy.hiyo.proto.r.o().S(this.mKtvGiftNotify);
        this.mBinder.a();
        getContext().a().getChannel().T2().Q6(this);
        com.yy.hiyo.ktvtool.report.a.b();
        com.yy.hiyo.ktvtool.report.a.a();
    }

    public /* bridge */ /* synthetic */ void onMemberListChanged(String r1, ArrayList r2) {
        f1.a(this, r1, r2);
    }

    public /* bridge */ /* synthetic */ void onMyRoleChanged(String r1, int r2) {
        f1.b(this, r1, r2);
    }

    @Override // com.yy.hiyo.ktvtool.base.common.KTVBaseModel
    public void onNetChanged(int r2) {
        if (r2 != 1) goto L5;
    L6:
        fetchKTVRoomOrderedSongList(null);
        checkQueueWhiteRoomConfig();
        return;
    L5:
        if (r2 == 3) goto L6;
    }

    @Override // com.yy.hiyo.channel.base.service.d1.m
    public void onRoleChanged(String r3, long r4, int r6) {
        if (p1.k(this.mRoomId, r3) == true) goto L5;
        return;
    L5:
        if (r4 != com.yy.appbase.account.b.n()) goto L10;
        this.mKTVRoomData.isOwnerOrMaster(r6, getContext().a().getChannel().t3().N());
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(List<m1> r6) {
        h1 r7 = getContext().a().getChannel().T2();
        boolean r0 = r7.Fa(com.yy.appbase.account.b.n());
        if (r0 == true) goto L5;
        r0 = r7.g6().isInOtherSeat(com.yy.appbase.account.b.n());
    L5:
        this.mKTVRoomData.isInSeat(r0);
        if (r0 == false) goto L11;
        this.mKTVRoomData.setSelectSongPolicy(2);
        boolean r1 = this.mKTVRoomData.getCurrentSongInfo().isSinger();
        boolean r2 = getContext().b().isKTVPlayManager(com.yy.appbase.account.b.n());
        if (r1 == true) goto L10;
        if (r2 == true) goto L10;
    L12:
        this.mKTVRoomData.enablePauseOrCutSong(false);
        return;
    L10:
        this.mKTVRoomData.enablePauseOrCutSong(true);
        return;
    L11:
        this.mKTVRoomData.setSelectSongPolicy(1);
        goto L12
    }

    public /* bridge */ /* synthetic */ void onSpeakBanned(long r1, boolean r3) {
        f1.d(this, r1, r3);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public void pauseSong(@NonNull String r4, @Nullable com.yy.hiyo.channel.cbase.module.ktv.a<Boolean> r5) {
        com.yy.hiyo.ktvtool.service.c.n().q(this.mRoomId, r4, new i(this, r5));
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public void registerAddSongNotify(com.yy.hiyo.channel.cbase.module.ktv.room.a<KTVRoomSongInfo> r2) {
        this.mAddSongNotifySet.add(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public void registerDelSongNotify(com.yy.hiyo.channel.cbase.module.ktv.room.a<List<com.yy.hiyo.channel.cbase.module.ktv.bean.b>> r2) {
        this.mDelSongNotifySet.add(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public void registerKtvGiftNotify(com.yy.hiyo.channel.cbase.module.ktv.room.a<GuideNotify> r2) {
        this.mKtvGiftNotifySet.add(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public void registerSetTopSongNotify(com.yy.hiyo.channel.cbase.module.ktv.room.a<com.yy.hiyo.channel.cbase.module.ktv.bean.b> r2) {
        this.mSetTopSongNotifySet.add(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public void registerTerminateSongNotify(com.yy.hiyo.channel.cbase.module.ktv.room.a<com.yy.hiyo.channel.cbase.module.ktv.bean.b> r2) {
        this.mTerminateSongNotifySet.add(r2);
    }

    public void reportAudioPosition(@NonNull com.yy.hiyo.channel.cbase.module.ktv.bean.a r3, @Nullable com.yy.hiyo.channel.cbase.module.ktv.a<com.yy.hiyo.channel.cbase.module.ktv.bean.a> r4) {
        com.yy.hiyo.ktvtool.service.c.n().v(this.mRoomId, r3, new d(this));
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public void setHeadset(boolean r1) {
        this.hasHeadset = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public void setSongTop(@NonNull String r4, @Nullable com.yy.hiyo.channel.cbase.module.ktv.a<Boolean> r5) {
        com.yy.hiyo.ktvtool.service.c.n().r(this.mRoomId, r4, new g(this, r5));
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public void startSong(@NonNull String r4, @Nullable com.yy.hiyo.channel.cbase.module.ktv.a<Boolean> r5) {
        com.yy.hiyo.ktvtool.service.c.n().s(this.mRoomId, r4, new h(this, r5));
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public void terminateSong(@NonNull String r4, int r5, @Nullable com.yy.hiyo.channel.cbase.module.ktv.a<Boolean> r6) {
        if (this.mRoomId.isEmpty() == false) goto L9;
        com.yy.hiyo.ktvtool.base.common.f r0 = this.mContext;
        if (r0 == null) goto L9;
        if (r0.b() == null) goto L9;
        this.mRoomId = this.mContext.b().getRoomId();
    L9:
        com.yy.base.featurelog.d.b("FTKTVRoomService", "terminateSong roomId:%s,songId:%s,flag:%d", new Object[]{this.mRoomId, r4, Integer.valueOf(r5)});
        com.yy.hiyo.ktvtool.service.c.n().t(this.mRoomId, r4, r5, new k(this, r6, r4));
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public void unRegisterAddSongNotify(com.yy.hiyo.channel.cbase.module.ktv.room.a<KTVRoomSongInfo> r2) {
        this.mAddSongNotifySet.remove(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public void unRegisterDelSongNotify(com.yy.hiyo.channel.cbase.module.ktv.room.a<List<com.yy.hiyo.channel.cbase.module.ktv.bean.b>> r2) {
        this.mDelSongNotifySet.remove(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public void unRegisterKtvGiftNotify(com.yy.hiyo.channel.cbase.module.ktv.room.a<GuideNotify> r2) {
        this.mKtvGiftNotifySet.remove(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public void unRegisterSetTopSongNotify(com.yy.hiyo.channel.cbase.module.ktv.room.a<com.yy.hiyo.channel.cbase.module.ktv.bean.b> r2) {
        this.mSetTopSongNotifySet.remove(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.room.b
    public void unRegisterTerminateSongNotify(com.yy.hiyo.channel.cbase.module.ktv.room.a<com.yy.hiyo.channel.cbase.module.ktv.bean.b> r2) {
        this.mTerminateSongNotifySet.remove(r2);
    }
}
