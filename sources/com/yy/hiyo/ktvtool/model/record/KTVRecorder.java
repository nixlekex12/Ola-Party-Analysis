package com.yy.hiyo.ktvtool.model.record;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomData;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.ktvtool.base.common.KTVBaseModel;
import com.yy.mediaservice.x;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class KTVRecorder extends KTVBaseModel implements com.yy.hiyo.ktvtool.base.inter.record.a {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private String mAudioPath;

    @Nullable
    private KTVRoomSongInfo mCurrentSongInfo;
    private boolean mIsRecording;

    @Nullable
    private com.yy.hiyo.ktvtool.base.inter.record.a.InterfaceC1983a mKtvRecordListener;
    private boolean mNeedRecord;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public KTVRecorder(@NotNull com.yy.hiyo.ktvtool.model.c r2) {
        Intrinsics.checkNotNullParameter(r2, "ktvManager");
        super(r2);
        this.mNeedRecord = true;
        this.mAudioPath = "";
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.record.a
    public void cancelRecord() {
        com.yy.base.logger.m.l("KTVRecorder", "cancelRecord " + this.mNeedRecord, new Object[0]);
        if (this.mNeedRecord == false) goto L11;
        x r0 = (x) ServiceManagerProxy.getService(x.class);
        if (r0 == null) goto L9;
        com.yy.mediaservice.room.a r1 = r0.Ji();
        if (r1 == null) goto L9;
        r1.V();
    L9:
        destroy();
        return;
    }

    public void destroy() {
        com.yy.base.logger.m.l("KTVRecorder", "destroy", new Object[0]);
        this.mAudioPath = "";
        this.mCurrentSongInfo = null;
        this.mIsRecording = false;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.record.a
    public boolean getNeedRecordSong() {
        if (this.mNeedRecord == true) goto L5;
    L7:
        return false;
    L5:
        if (hasRecordPermission() == false) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.record.a
    public boolean hasRecordPermission() {
        return true;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.record.a
    public boolean isRecording() {
        return this.mIsRecording;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.record.a
    public void setKtvRecordListener(@Nullable com.yy.hiyo.ktvtool.base.inter.record.a.InterfaceC1983a r1) {
        this.mKtvRecordListener = r1;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.record.a
    public void setNeedRecordSong(boolean r4) {
        com.yy.base.logger.m.l("KTVRecorder", "setCurrentRecordSong " + r4, new Object[0]);
        this.mNeedRecord = r4;
        KTVRoomSongInfo r0 = null;
        if (r4 == false) goto L11;
        com.yy.hiyo.ktvtool.base.common.d r5 = getKtvManager();
        if (r5 == null) goto L11;
        com.yy.hiyo.channel.cbase.module.ktv.room.b r6 = r5.a();
        if (r6 == null) goto L11;
        KTVRoomData r7 = r6.getCurrentKTVRoomData();
        if (r7 == null) goto L11;
        r0 = r7.getCurrentSongInfo();
    L11:
        this.mCurrentSongInfo = r0;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.record.a
    public void startRecord() {
        com.yy.base.logger.m.l("KTVRecorder", "startRecord " + this.mNeedRecord, new Object[0]);
        this.mAudioPath = "";
        if (this.mNeedRecord == false) goto L11;
        this.mAudioPath = com.yy.base.utils.filestorage.b.l().u() + File.separator + "audio_" + System.currentTimeMillis() + ".aac";
        x r1 = (x) ServiceManagerProxy.getService(x.class);
        if (r1 == null) goto L9;
        com.yy.mediaservice.room.a r2 = r1.Ji();
        if (r2 == null) goto L9;
        r2.Q(this.mAudioPath, ((com.yy.hiyo.voice.base.channelvoice.a) ServiceManagerProxy.getService(com.yy.hiyo.voice.base.channelvoice.a.class)).qj(), ((com.yy.hiyo.voice.base.channelvoice.a) ServiceManagerProxy.getService(com.yy.hiyo.voice.base.channelvoice.a.class)).nK());
    L9:
        this.mIsRecording = true;
        return;
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.record.a
    public void stopRecord() {
        com.yy.base.logger.m.l("KTVRecorder", "stopRecord " + this.mNeedRecord, new Object[0]);
        if (this.mNeedRecord == false) goto L18;
        x r0 = (x) ServiceManagerProxy.getService(x.class);
        if (r0 == null) goto L10;
        com.yy.mediaservice.room.a r1 = r0.Ji();
        if (r1 == null) goto L10;
        r1.V();
    L10:
        if (p1.G(this.mAudioPath) == false) goto L16;
        KTVRoomSongInfo r2 = this.mCurrentSongInfo;
        if (r2 == null) goto L16;
        com.yy.hiyo.ktvtool.base.inter.record.a.InterfaceC1983a r3 = this.mKtvRecordListener;
        if (r3 == null) goto L16;
        String r4 = this.mAudioPath;
        Intrinsics.e(r2);
        KTVRoomSongInfo r5 = KTVRoomSongInfo.clone(r2);
        Intrinsics.checkNotNullExpressionValue(r5, "clone(mCurrentSongInfo!!)");
        r3.e(r4, r5);
    L16:
        destroy();
        return;
    }
}
