package com.yy.hiyo.ktvtool.model.player;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hago.media.MEBizCode;
import com.yy.hago.media.MEKtvLyrics;
import com.yy.hago.media.MediaEntity;
import com.yy.hago.media.MediaEntitySend;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomData;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.ktvtool.base.common.KTVBaseModel;
import com.yy.hiyo.voice.base.MediaConstant$AudioStatus;
import com.yy.mediaservice.rtc.api.AudioPlayerEvent;
import com.yy.mediaservice.w0;
import com.yy.mediaservice.x;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class KTVPlayer extends KTVBaseModel implements com.yy.hiyo.ktvtool.base.inter.player.a, com.yy.mediaservice.rtc.api.a, com.yy.mediaservice.rtc.callback.b {
    private w0 cdnPlayerListener;
    private ConcurrentSkipListMap<Long, Long> mAudiencePositionMap;
    private Runnable mCurrDelayPlayTask;
    private long mCurrentAudienceTime;
    private volatile com.yy.hiyo.channel.cbase.module.ktv.bean.a mCurrentKTVAudioPosition;
    private long mCurrentSingerTime;
    private com.yy.hiyo.ktvtool.model.player.a mKTVChannelListener;
    private long mLastSendUserAppMsgTime;
    private com.yy.hiyo.ktvtool.base.callback.c mPlayerCallback;
    private com.yy.hiyo.channel.cbase.module.ktv.room.a<com.yy.hiyo.channel.cbase.module.ktv.bean.b> mTerminateSongNotify;
    private Map<Long, Integer> mTimestampMap;
    private com.yy.hiyo.ktvtool.base.callback.b mUICallback;
    private Map<Long, Integer> mediaExtraCache;
    private j queueExecutor;

    class a extends w0 {
        final /* synthetic */ KTVPlayer a;

        /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.model.player.KTVPlayer$a$a, reason: collision with other inner class name */
        class RunnableC2002a implements Runnable {
            final /* synthetic */ MediaEntity a;
            final /* synthetic */ a b;

            RunnableC2002a(a r1, MediaEntity r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                MEKtvLyrics r0 = MEKtvLyrics.ADAPTER.decode(this.a.info);     // Catch: IOException -> L4
                KTVPlayer.access$100(this.b.a).put(r0.uid, Integer.valueOf(r0.pts.intValue()));     // Catch: IOException -> L4
                this.b.a.onRecvUserAppMsgData(r0.lyrics.toByteArray(), r0.uid.toString());     // Catch: IOException -> L4
                KTVPlayer r1 = this.b.a;     // Catch: IOException -> L4
                r1.onAudioPlayTimestamp(KTVPlayer.access$100(r1));     // Catch: IOException -> L4
                KTVPlayer.access$100(this.b.a).clear();     // Catch: IOException -> L4
                return;
            L4:
                e = move-exception;
                e.printStackTrace();
            }
        }

        a(KTVPlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.w0, com.yy.mediaservice.b0
        public void Xd(@Nullable String r4, @NonNull MediaEntity r5) {
            super.Xd(r4, r5);
            if (r5.bizCode.intValue() == MEBizCode.KKtvLyrics.getValue()) goto L6;
            return;
        L6:
            if (KTVPlayer.access$000(this.a) == null) goto L9;
            KTVPlayer.access$000(this.a).execute(new RunnableC2002a(this, r5), 0);
            return;
        }
    }

    class b implements com.yy.hiyo.channel.cbase.module.ktv.a<KTVMusicInfo> {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.ktvtool.base.callback.c b;
        final /* synthetic */ long c;
        final /* synthetic */ long d;
        final /* synthetic */ KTVPlayer e;

        b(KTVPlayer r1, String r2, com.yy.hiyo.ktvtool.base.callback.c r3, long r4, long r6) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
        }

        public static /* synthetic */ void a(b r0, String r1, com.yy.hiyo.ktvtool.base.callback.c r2, String r3) {
            r0.b(r1, r2, r3);
        }

        private /* synthetic */ void b(String r8, com.yy.hiyo.ktvtool.base.callback.c r9, String r10) {
            String r0 = this.e.getKtvManager().a().getCurrentKTVRoomData().getCurrentSongInfo().getResourceId();
            int r3 = 2;
            if (r.k(r8, r0) == true) goto L7;
            com.yy.base.featurelog.d.a("FTKTVPlayer", "return resourceId %s != %s", new Object[]{r8, r0});
            return;
        L7:
            if (KTVPlayer.access$500(this.e) != null) goto L9;
        L11:
            r3 = 1;
        L12:
            this.e.getKtvManager().getContext().a().getChannel().D3().p7(r3, null);
            if (r9 == null) goto L16;
            r9.f();
        L16:
            if (d1.e("key_ktv_voice_progress" + com.yy.appbase.account.b.n()) == false) goto L20;
            int r11 = d1.k("key_ktv_voice_progress" + com.yy.appbase.account.b.n());
            com.yy.mediaservice.room.a r12 = ((x) ServiceManagerProxy.d().U(x.class)).SE(this.e.getKtvManager().getContext().a().getChannel().e(), false);
            if (r12 == null) goto L20;
            r12.setMicVolume(r11);
        L20:
            com.yy.mediaservice.rtc.api.d r13 = KTVPlayer.access$600(this.e);
            if (r13 == null) goto L23;
            r13.e(this.e);
            r13.b(r10);
            r13.c();
            r13.publish(true);
        L23:
            this.e.getKtvManager().a().getCurrentKTVRoomData().getCurrentSongInfo().setStatus(1);
            KTVPlayer.access$302(this.e, null);
            return;
        L9:
            if (KTVPlayer.access$500(this.e).a() == false) goto L11;
            goto L11
        }

        public void c(KTVMusicInfo r6) {
            final String r7 = this.e.getKtvManager().c().getLocalInstrumentalFilePath(r6);
            com.yy.base.featurelog.d.b("FTKTVPlayer", "query music success file path: %s", new Object[]{r7});
            if (p1.G(r7) == true) goto L5;
            return;
        L5:
            if (KTVPlayer.access$200(this.e) == false) goto L15;
            this.e.stop();
            if (KTVPlayer.access$300(this.e) == null) goto L9;
            u.Y(KTVPlayer.access$300(this.e));
        L9:
            final String r0 = this.a;
            final com.yy.hiyo.ktvtool.base.callback.c r1 = this.b;
            Runnable r2 = new g(this, r0, r1, r7);
            long r3 = System.currentTimeMillis() - this.c;
            if (r3 >= this.d) goto L12;
            KTVPlayer.access$302(this.e, r2);
            u.X(KTVPlayer.access$300(this.e), this.d - r3);
            return;
        L12:
            r2.run();
            return;
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.a
        public void onFail(int r3, String r4) {
            com.yy.base.featurelog.d.a("FTKTVPlayer", "query music error: %s", new Object[]{r4});
            if (KTVPlayer.access$400(this.e) == null) goto L6;
            KTVPlayer.access$400(this.e).g();
        L6:
            if (this.e.getKtvManager().a().getCurrentKTVRoomData() != null) goto L8;
            return;
        L8:
            if (this.e.getKtvManager().a().getCurrentKTVRoomData().getCurrentSongInfo() == null) goto L12;
            this.e.getKtvManager().a().terminateSong(this.e.getKtvManager().a().getCurrentKTVRoomData().getCurrentSongInfo().getSongId(), 1, null);
            return;
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.a
        public /* bridge */ /* synthetic */ void onSuccess(KTVMusicInfo r1) {
            c(r1);
        }
    }

    class c implements Runnable {
        final /* synthetic */ byte[] a;
        final /* synthetic */ KTVPlayer b;

        c(KTVPlayer r1, byte[] r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (KTVPlayer.access$700(this.b) == null) goto L6;
            KTVPlayer.access$700(this.b).onAudioPlaySpectrumData(this.a);
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ int b;
        final /* synthetic */ KTVPlayer c;

        d(KTVPlayer r1, long r2, int r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (KTVPlayer.access$700(this.c) == null) goto L6;
            KTVPlayer.access$700(this.c).i((int) this.a, this.b);
            return;
        }
    }

    static /* synthetic */ class e {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[AudioPlayerEvent.values().length];
            a = r0;
            r0[AudioPlayerEvent.END.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[AudioPlayerEvent.OPEN.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[AudioPlayerEvent.UNKNOWN.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[AudioPlayerEvent.PLAY.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public KTVPlayer(com.yy.hiyo.ktvtool.base.common.d r3, com.yy.hiyo.ktvtool.model.player.a r4) {
        super(r3);
        this.mTimestampMap = new ConcurrentSkipListMap();
        this.mAudiencePositionMap = new ConcurrentSkipListMap();
        this.mLastSendUserAppMsgTime = 0;
        this.mCurrentKTVAudioPosition = null;
        this.mCurrentSingerTime = 0;
        this.mCurrentAudienceTime = 0;
        this.mTerminateSongNotify = new com.yy.hiyo.ktvtool.model.player.d(this);
        this.mediaExtraCache = new ConcurrentHashMap();
        this.queueExecutor = null;
        this.cdnPlayerListener = new a(this);
        this.mCurrDelayPlayTask = null;
        this.mKTVChannelListener = r4;
    }

    static /* synthetic */ j access$000(KTVPlayer r0) {
        return r0.queueExecutor;
    }

    static /* synthetic */ Map access$100(KTVPlayer r0) {
        return r0.mediaExtraCache;
    }

    static /* synthetic */ boolean access$200(KTVPlayer r0) {
        return r0.checkServiceAvailable();
    }

    static /* synthetic */ Runnable access$300(KTVPlayer r0) {
        return r0.mCurrDelayPlayTask;
    }

    static /* synthetic */ Runnable access$302(KTVPlayer r0, Runnable r1) {
        r0.mCurrDelayPlayTask = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.base.callback.c access$400(KTVPlayer r0) {
        return r0.mPlayerCallback;
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.model.player.a access$500(KTVPlayer r0) {
        return r0.mKTVChannelListener;
    }

    static /* synthetic */ com.yy.mediaservice.rtc.api.d access$600(KTVPlayer r0) {
        return r0.getAudioPlayer();
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.base.callback.b access$700(KTVPlayer r0) {
        return r0.mUICallback;
    }

    public static /* synthetic */ void b(KTVPlayer r0, int r1, int r2) {
        r0.lambda$handleLyricsLocation$4(r1, r2);
    }

    public static /* synthetic */ void c(KTVPlayer r0, com.yy.hiyo.channel.cbase.module.ktv.bean.b r1) {
        r0.lambda$new$0(r1);
    }

    public static /* synthetic */ void e(KTVPlayer r0, com.yy.hiyo.channel.cbase.module.ktv.bean.a r1, long r2) {
        r0.lambda$reportAudioPosition$2(r1, r2);
    }

    public static /* synthetic */ void f(KTVPlayer r0, int r1) {
        r0.lambda$handleLyricsLocation$3(r1);
    }

    public static /* synthetic */ void g(KTVPlayer r0, byte[] r1) {
        r0.lambda$onRecvUserAppMsgData$1(r1);
    }

    private com.yy.mediaservice.rtc.api.d getAudioPlayer() {
        String r0 = getKtvManager().getContext().a().getChannel().e();
        com.yy.mediaservice.room.a r1 = ((x) ServiceManagerProxy.d().U(x.class)).SE(r0, false);
        if (r1 != null) goto L5;
        return null;
    L5:
        return r1.A();
    }

    private void handleLyricsLocation(long r10, final int r12) {
        if (r.g(this.mTimestampMap) == false) goto L6;
        com.yy.base.featurelog.d.b("FTKTVPlayer", "mTimestampMap size == 0", new Object[0]);
        u.W(new com.yy.hiyo.ktvtool.model.player.b(this, r12));
        return;
    L6:
        if (r10 != 0) goto L9;
        com.yy.base.featurelog.d.b("FTKTVPlayer", "singerPlayerTimeStamp == 0L", new Object[0]);
        return;
    L9:
        Iterator<Long> r0 = this.mTimestampMap.keySet().iterator();
    L11:
        if (r0.hasNext() == false) goto L16;
        long r3 = r0.next().longValue();
        if (r3 == r10) goto L14;
        this.mAudiencePositionMap.put(Long.valueOf(Math.abs(r3 - r10)), Long.valueOf(r3));
        goto L11
    L14:
        final int r11 = this.mTimestampMap.get(Long.valueOf(r3)).intValue();
    L18:
        if (r.g(this.mAudiencePositionMap) == true) goto L22;
        Map.Entry<Long, Long> r13 = this.mAudiencePositionMap.firstEntry();
        if (r13 == null) goto L22;
        r11 = this.mTimestampMap.get(r13.getValue()).intValue();
    L22:
        long r4 = System.currentTimeMillis();
        if ((r4 - this.mCurrentAudienceTime) <= 3000) goto L25;
        com.yy.base.featurelog.d.b("FTKTVPlayer", "audience receive mOriginSinger report lyric time: %s,music total time: %s", new Object[]{Integer.valueOf(r11), Integer.valueOf(r12)});
        this.mCurrentSingerTime = r4;
    L25:
        u.W(new com.yy.hiyo.ktvtool.model.player.c(this, r11, r12));
        this.mAudiencePositionMap.clear();
        return;
    L16:
        r11 = 0;
        goto L18
    }

    private void handlePlayerAudio(int r15) {
        if (checkServiceAvailable() == true) goto L5;
        return;
    L5:
        long r0 = 0;
        com.yy.mediaservice.rtc.api.d r2 = getAudioPlayer();
        if (r2 == null) goto L8;
        r0 = r2.g();
        int r9 = (int) r2.d();
    L9:
        KTVRoomData r3 = getKtvManager().a().getCurrentKTVRoomData();
        if (r3 != null) goto L12;
        return;
    L12:
        KTVRoomSongInfo r4 = r3.getCurrentSongInfo();
        if (r4 != null) goto L16;
        return;
    L16:
        if (r4.getStatus() == 1) goto L18;
        return;
    L18:
        long r6 = r4.getUid();
        String r5 = r4.getSongId();
        if (com.yy.appbase.account.b.n() != r6) goto L25;
        u.W(new d(this, r0, r9));
        long r7 = System.currentTimeMillis();
        if ((r7 - this.mCurrentSingerTime) <= 3000) goto L23;
        com.yy.base.featurelog.d.b("FTKTVPlayer", "mOriginSinger report player timestamp: %s,current time: %s,music total time: %s", new Object[]{Integer.valueOf(r15), Long.valueOf(r0), Integer.valueOf(r9)});
        this.mCurrentSingerTime = r7;
    L23:
        reportAudioPosition(r5, r15, (int) r0, r9);
        return;
    L25:
        return;
    L8:
        r9 = 0;
        goto L9
    }

    private /* synthetic */ void lambda$handleLyricsLocation$3(int r3) {
        com.yy.hiyo.ktvtool.base.callback.b r0 = this.mUICallback;
        if (r0 == null) goto L6;
        r0.i(0, r3);
        return;
    }

    private /* synthetic */ void lambda$handleLyricsLocation$4(int r2, int r3) {
        com.yy.hiyo.ktvtool.base.callback.b r0 = this.mUICallback;
        if (r0 == null) goto L6;
        r0.i(r2, r3);
        return;
    }

    private /* synthetic */ void lambda$new$0(com.yy.hiyo.channel.cbase.module.ktv.bean.b r1) {
        getKtvManager().e().stop();
    }

    private /* synthetic */ void lambda$onRecvUserAppMsgData$1(byte[] r3) {
        com.yy.appbase.media.a r4 = (com.yy.appbase.media.a) com.yy.base.utils.json.a.l(ByteString.of(r3, 0, r3.length).string(Charset.forName("utf-8")), com.yy.appbase.media.a.class);     // Catch: Exception -> L11
        if (r4 != null) goto L6;
        return;
    L6:
        if (r4.b() != 1) goto L17;
        this.mCurrentKTVAudioPosition = (com.yy.hiyo.channel.cbase.module.ktv.bean.a) com.yy.base.utils.json.a.l(r4.a(), com.yy.hiyo.channel.cbase.module.ktv.bean.a.class);     // Catch: Exception -> L11
        if (this.mCurrentKTVAudioPosition == null) goto L18;
        this.mTimestampMap.put(Long.valueOf(this.mCurrentKTVAudioPosition.b()), Integer.valueOf(this.mCurrentKTVAudioPosition.c()));     // Catch: Exception -> L11
        return;
    L18:
        return;
    L17:
        return;
    L11:
        e = move-exception;
        e.printStackTrace();
    }

    private /* synthetic */ void lambda$reportAudioPosition$2(com.yy.hiyo.channel.cbase.module.ktv.bean.a r8, long r9) {
        String r10 = com.yy.base.utils.json.a.o(r8);
        com.yy.appbase.media.a r0 = new com.yy.appbase.media.a();
        r0.d(1);
        r0.c(r10);
        byte[] r2 = com.yy.base.utils.json.a.o(r0).getBytes(Charset.forName("utf-8"));
        String r11 = getKtvManager().getContext().a().getChannel().e();
        com.yy.mediaservice.room.a r12 = ((x) ServiceManagerProxy.d().U(x.class)).SE(r11, false);
        if (r12 != null) goto L5;
        return;
    L5:
        if (getKtvManager().getContext().a().Nd().isVideoMode() == false) goto L7;
        MediaEntity r13 = wrapKtvExtraInfo(r2, com.yy.appbase.account.b.n(), r9);
        ArrayList r14 = new ArrayList();
        r14.add(r13);
        MediaEntitySend r15 = new MediaEntitySend.Builder().sendInfo(r14).build();
        byte[] r16 = MediaEntitySend.ADAPTER.encode(r15);
        r12.sendMediaExtraInfo(ByteBuffer.wrap(r16), r16.length);
        return;
    L7:
        r12.sendUserAppMsgData(r2);
    }

    private void reportAudioPosition(String r2, final long r3, int r5, int r6) {
        final com.yy.hiyo.channel.cbase.module.ktv.bean.a r4 = new com.yy.hiyo.channel.cbase.module.ktv.bean.a.b().h(r2).e(r3).g(r5).i(r6).f();
        u.q(new com.yy.hiyo.ktvtool.model.player.e(this, r4, r3));
        this.mLastSendUserAppMsgTime = System.currentTimeMillis();
    }

    private MediaEntity wrapKtvExtraInfo(byte[] r3, long r4, long r6) {
        MediaEntity.Builder r5 = new MediaEntity.Builder();
        r5.bizCode = MEBizCode.KKtvLyrics.getValue();
        MEKtvLyrics r7 = new MEKtvLyrics.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n())).pts(Long.valueOf(r6)).lyrics(ByteString.of(r3)).build();
        r5.info = ByteString.of(MEKtvLyrics.ADAPTER.encode(r7));
        return r5.build();
    }

    public void adjustVolume(int r4) {
        com.yy.base.featurelog.d.b("FTKTVPlayer", "adjust volume: %d", new Object[]{Integer.valueOf(r4)});
        if (checkServiceAvailable() == false) goto L8;
        com.yy.mediaservice.rtc.api.d r0 = getAudioPlayer();
        if (r0 == null) goto L9;
        r0.f(r4);
        return;
    L9:
        return;
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCapture3AData(@Nullable byte[] r1, int r2, int r3, int r4, boolean r5) {
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCapturePcmData(@org.jetbrains.annotations.Nullable byte[] r1, int r2, int r3, int r4) {
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCaptureStatusChange(@NonNull MediaConstant$AudioStatus r1) {
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCaptureTimestamp(int r6) {
        if ((System.currentTimeMillis() - this.mLastSendUserAppMsgTime) >= 500) goto L5;
        return;
    L5:
        handlePlayerAudio(r6);
    }

    public void onAudioFilePlayEnd() {
        com.yy.base.featurelog.d.b("FTKTVPlayer", "onAudioFilePlayEnd", new Object[0]);
        com.yy.hiyo.ktvtool.base.callback.c r1 = this.mPlayerCallback;
        if (r1 == null) goto L6;
        r1.a();
    L6:
        if (getKtvManager().a().getCurrentKTVRoomData() != null) goto L8;
    L10:
        this.mTimestampMap.clear();
        this.mCurrentKTVAudioPosition = null;
        this.mLastSendUserAppMsgTime = 0;
        return;
    L8:
        if (getKtvManager().a().getCurrentKTVRoomData().getCurrentSongInfo() == null) goto L10;
        String r2 = getKtvManager().a().getCurrentKTVRoomData().getCurrentSongInfo().getSongId();
        getKtvManager().a().terminateSong(r2, 0, null);
        goto L10
    }

    public void onAudioFilePlayFail(int r4) {
        com.yy.base.featurelog.d.b("FTKTVPlayer", "onAudioFilePlayFail", new Object[0]);
        com.yy.hiyo.ktvtool.base.callback.c r5 = this.mPlayerCallback;
        if (r5 == null) goto L6;
        r5.g();
    L6:
        if (getKtvManager().a().getCurrentKTVRoomData() != null) goto L8;
    L10:
        this.mTimestampMap.clear();
        this.mCurrentKTVAudioPosition = null;
        this.mLastSendUserAppMsgTime = 0;
        return;
    L8:
        if (getKtvManager().a().getCurrentKTVRoomData().getCurrentSongInfo() == null) goto L10;
        String r6 = getKtvManager().a().getCurrentKTVRoomData().getCurrentSongInfo().getSongId();
        getKtvManager().a().terminateSong(r6, 1, null);
        goto L10
    }

    public void onAudioFilePlaySuccess() {
        com.yy.base.featurelog.d.b("FTKTVPlayer", "onAudioFilePlaySuccess", new Object[0]);
        com.yy.hiyo.ktvtool.base.callback.c r0 = this.mPlayerCallback;
        if (r0 == null) goto L6;
        r0.d();
    L6:
        if (getKtvManager().a().getCurrentKTVRoomData() != null) goto L8;
    L10:
        int r1 = d1.l("key_ktv_music_progress" + com.yy.appbase.account.b.n(), 50);
        com.yy.mediaservice.rtc.api.d r2 = getAudioPlayer();
        if (r2 == null) goto L14;
        r2.f(r1);
        return;
    L14:
        return;
    L8:
        if (getKtvManager().a().getCurrentKTVRoomData().getCurrentSongInfo() == null) goto L10;
        getKtvManager().a().startSong(getKtvManager().a().getCurrentKTVRoomData().getCurrentSongInfo().getSongId(), null);
        goto L10
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioPlayData(@org.jetbrains.annotations.Nullable byte[] r1, long r2, long r4, @org.jetbrains.annotations.Nullable String r6, long r7) {
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioPlaySpectrumData(@org.jetbrains.annotations.Nullable byte[] r3) {
        KTVRoomData r0 = getKtvManager().a().getCurrentKTVRoomData();
        if (r0 != null) goto L5;
        return;
    L5:
        KTVRoomSongInfo r1 = r0.getCurrentSongInfo();
        if (r1 != null) goto L9;
        return;
    L9:
        if (r1.getStatus() == 1) goto L11;
        return;
    L11:
        u.W(new c(this, r3));
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioPlayTimestamp(@NotNull Map<Long, Integer> r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.size() == 0) goto L38;
        KTVRoomData r0 = getKtvManager().a().getCurrentKTVRoomData();
        if (r0 != null) goto L9;
        return;
    L9:
        KTVRoomSongInfo r1 = r0.getCurrentSongInfo();
        if (r1 != null) goto L13;
        return;
    L13:
        if (this.mCurrentKTVAudioPosition != null) goto L16;
        return;
    L16:
        if (p1.k(r1.getSongId(), this.mCurrentKTVAudioPosition.d()) == true) goto L18;
        return;
    L18:
        Iterator<Map.Entry<Long, Integer>> r9 = r8.entrySet().iterator();
    L20:
        if (r9.hasNext() == false) goto L39;
        Map.Entry<Long, Integer> r2 = r9.next();
        if (r2 == null) goto L20;
        if (r1.getUid() != r2.getKey().longValue()) goto L20;
        if (this.mCurrentKTVAudioPosition == null) goto L20;
        handleLyricsLocation(r2.getValue().intValue(), this.mCurrentKTVAudioPosition.e());
        return;
    L39:
        return;
    }

    @Override // com.yy.mediaservice.rtc.api.a
    public void onAudioStateChange(@NotNull AudioPlayerEvent r2, int r3) {
        int r4 = e.a[r2.ordinal()];
        if (r4 != 1) goto L5;
        onAudioFilePlayEnd();
        return;
    L5:
        if (r4 != 2) goto L7;
    L13:
        if (r3 != 0) goto L15;
        onAudioFilePlaySuccess();
        return;
    L15:
        onAudioFilePlayFail(r3);
        return;
    L7:
        if (r4 == 3) goto L13;
        if (r4 != 4) goto L21;
        if (r3 != 0) goto L15;
        return;
    }

    @Override // com.yy.hiyo.ktvtool.base.common.KTVBaseModel, com.yy.hiyo.ktvtool.base.common.e
    public void onCreate(com.yy.hiyo.ktvtool.base.common.f r3) {
        super.onCreate(r3);
        com.yy.base.featurelog.d.b("FTKTVPlayer", "KTVPlayer onCreate", new Object[0]);
        getKtvManager().a().registerTerminateSongNotify(this.mTerminateSongNotify);
        this.queueExecutor = u.l(true);
        if (getKtvManager().getContext() == null) goto L11;
        com.yy.mediaservice.room.a r4 = getKtvManager().getContext().a().getChannel().D3().N8();
        if (r4 == null) goto L7;
        r4.c0(this);
    L7:
        com.yy.mediaservice.d r5 = getKtvManager().getContext().a().getChannel().D3().t();
        if (r5 == null) goto L12;
        r5.a(this.cdnPlayerListener);
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.ktvtool.base.common.KTVBaseModel, com.yy.hiyo.ktvtool.base.common.e
    public void onDestroy() {
        super.onDestroy();
        this.queueExecutor = null;
        com.yy.base.featurelog.d.b("FTKTVPlayer", "KTVPlayer onDestroy", new Object[0]);
        getKtvManager().a().unRegisterTerminateSongNotify(this.mTerminateSongNotify);
        if (getKtvManager().getContext() != null) goto L5;
    L14:
        stop();
        return;
    L5:
        if (getKtvManager().getContext().b() != null) goto L7;
    L11:
        com.yy.mediaservice.room.a r0 = getKtvManager().getContext().a().getChannel().D3().N8();
        if (r0 == null) goto L14;
        r0.T(this);
        goto L14
    L7:
        if (getKtvManager().getContext().b().getRoomId() == null) goto L11;
        com.yy.mediaservice.d r1 = getKtvManager().getContext().a().getChannel().D3().t();
        if (r1 == null) goto L11;
        r1.b(this.cdnPlayerListener);
        goto L11
    }

    @Override // com.yy.hiyo.ktvtool.base.common.KTVBaseModel
    public void onNetChanged(int r2) {
        if (r2 != 2) goto L15;
        KTVRoomData r3 = getKtvManager().a().getCurrentKTVRoomData();
        if (r3 != null) goto L7;
        return;
    L7:
        KTVRoomSongInfo r4 = r3.getCurrentSongInfo();
        if (r4 != null) goto L10;
        return;
    L10:
        if (r4.isSinger() == true) goto L12;
        return;
    L12:
        if (r4.getStatus() != 1) goto L18;
        pause();
        return;
    L18:
        return;
    }

    public void onNetworkQuality(@org.jetbrains.annotations.Nullable String r1, int r2, int r3) {
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onRecvMediaExtraInfo(@Nullable String r2, @Nullable MediaEntity r3) {
        if (r3 == null) goto L5;
        this.cdnPlayerListener.Xd(r2, r3);
        return;
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onRecvUserAppMsgData(@Nullable final byte[] r4, @Nullable String r5) {
        KTVRoomData r6 = getKtvManager().a().getCurrentKTVRoomData();
        if (r6 != null) goto L5;
        return;
    L5:
        KTVRoomSongInfo r7 = r6.getCurrentSongInfo();
        if (r7 != null) goto L9;
        return;
    L9:
        if (r7.isSinger() == false) goto L11;
        return;
    L11:
        if (r4 != null) goto L13;
    L17:
        com.yy.base.featurelog.d.b("FTKTVPlayer", "onReceiveUserAppMsgData data.length == 0.", new Object[0]);
        return;
    L13:
        if (r4.length == 0) goto L17;
        this.queueExecutor.execute(new f(this, r4), 0);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onSpeakingChanged(@NotNull Map<Long, Integer> r1) {
    }

    @Override // com.yy.mediaservice.rtc.api.a
    public void onVolumeChanged(long r1, long r3, long r5) {
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.player.a
    public void pause() {
        com.yy.base.featurelog.d.b("FTKTVPlayer", "KTVPlayer pause", new Object[0]);
        if (checkServiceAvailable() == false) goto L9;
        com.yy.mediaservice.rtc.api.d r0 = getAudioPlayer();
        if (r0 == null) goto L7;
        r0.pause();
    L7:
        getKtvManager().a().getCurrentKTVRoomData().getCurrentSongInfo().setStatus(2);
        return;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.player.a
    public void play(@NonNull String r3, @Nullable com.yy.hiyo.ktvtool.base.callback.c r4) {
        play(r3, r4, 0);
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.player.a
    public void play(@NonNull String r11, @Nullable com.yy.hiyo.ktvtool.base.callback.c r12, long r13) {
        com.yy.base.featurelog.d.b("FTKTVPlayer", "play song resource id: %s", new Object[]{r11});
        this.mPlayerCallback = r12;
        if (p1.E(r11) == false) goto L8;
        com.yy.hiyo.ktvtool.base.callback.c r14 = this.mPlayerCallback;
        if (r14 == null) goto L10;
        r14.g();
        return;
    L10:
        return;
    L8:
        getKtvManager().d().queryMusic(r11, new b(this, r11, r12, System.currentTimeMillis(), r13));
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.player.a
    public void registerKTVPanelUICallback(com.yy.hiyo.ktvtool.base.callback.b r1) {
        this.mUICallback = r1;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.player.a
    public void resume() {
        com.yy.base.featurelog.d.b("FTKTVPlayer", "KTVPlayer resume", new Object[0]);
        if (checkServiceAvailable() == false) goto L15;
        KTVRoomData r0 = getKtvManager().a().getCurrentKTVRoomData();
        if (r0 == null) goto L13;
        KTVRoomSongInfo r1 = r0.getCurrentSongInfo();
        if (r1 == null) goto L13;
        if (r1.isSinger() == false) goto L13;
        com.yy.mediaservice.rtc.api.d r2 = getAudioPlayer();
        if (r2 == null) goto L13;
        r2.resume();
    L13:
        getKtvManager().a().getCurrentKTVRoomData().getCurrentSongInfo().setStatus(1);
        return;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.player.a
    public void stop() {
        com.yy.base.featurelog.d.b("FTKTVPlayer", "KTVPlayer stop", new Object[0]);
        if (checkServiceAvailable() == false) goto L11;
        String r1 = getKtvManager().getContext().a().getChannel().e();
        com.yy.mediaservice.room.a r0 = ((x) ServiceManagerProxy.d().U(x.class)).SE(r1, false);
        if (r0 == null) goto L7;
        r0.setMicVolume(100);
    L7:
        com.yy.mediaservice.rtc.api.d r2 = getAudioPlayer();
        if (r2 == null) goto L12;
        r2.stop();
        return;
    L12:
        return;
    }
}
