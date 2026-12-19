package tv.athena.live.player.vodplayer;

import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.transvod.player.DataSource;
import com.yy.transvod.player.VodPlayer;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class e implements tv.athena.live.player.c {
    public static final a d = null;
    private VodPlayerEventHandler a;
    private int b;
    private final VodPlayer c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public e(@Nullable VodPlayer r1) {
        this.c = r1;
    }

    @Override // tv.athena.live.player.c
    public void a(@NotNull String r10, boolean r11, boolean r12) {
        Intrinsics.g(r10, RemoteMessageConst.Notification.URL);
        tv.athena.live.utils.a.f("VodPlayerProxy", "setDataSource url = " + r10 + ",isSupportQuic =" + r11 + ",isDash =" + r12);
        if (r12 == false) goto L5;
        int r6 = 3;
    L7:
        if (r11 == true) goto L11;
        if (r12 == true) goto L11;
        int r5 = 0;
    L12:
        VodPlayer r13 = this.c;
        if (r13 == null) goto L15;
        r13.setDataSource(new DataSource(r10, r5, r6, 2, true));
    L15:
        VodPlayer r14 = this.c;
        if (r14 == null) goto L18;
        r14.setDisplayMode(2);
    L18:
        tv.athena.live.utils.a.f("VodPlayerProxy", "setDataSource [url : " + r10 + "],[isSupportQuic : " + r11 + ']');
        return;
    L11:
        r5 = 100;
        goto L12
    L5:
        r6 = 2;
        goto L7
    }

    @Override // tv.athena.live.player.c
    public void b(@Nullable tv.athena.live.player.a r2) {
        VodPlayerEventHandler r0 = this.a;
        if (r0 == null) goto L6;
        r0.s(r2);
        return;
    }

    @Override // tv.athena.live.player.c
    public void c() {
        tv.athena.live.utils.a.f("VodPlayerProxy", "releasePlayer start ---------------------");
        VodPlayerEventHandler r2 = this.a;
        if (r2 == null) goto L16;
        r2.p();
    L16:
        e();     // Catch: Exception -> L7
    L14:
        VodPlayer r3 = this.c;     // Catch: Exception -> L12
        if (r3 == null) goto L18;
        r3.release();     // Catch: Exception -> L12
        return;
    L18:
        return;
    L12:
        tv.athena.live.utils.a.c("VodPlayerProxy", "releasePlayer");
        return;
    L7:
        tv.athena.live.utils.a.c("VodPlayerProxy", "releasePlayer");
        goto L14
    }

    @Override // tv.athena.live.player.c
    public void d(int r1) {
        this.b = r1;
    }

    @Override // tv.athena.live.player.c
    public void e() {
        VodPlayer r0 = this.c;
        if (r0 == null) goto L6;
        r0.stop();
        return;
    }

    @Override // tv.athena.live.player.c
    @Nullable
    public Integer enableAudioDataIndication(@NotNull ViewGroup r1, boolean r2) {
        Intrinsics.g(r1, "viewGroup");
        return 0;
    }

    @Override // tv.athena.live.player.c
    @Nullable
    public Integer enableAudioPlaySpectrum(@NotNull ViewGroup r1, boolean r2) {
        Intrinsics.g(r1, "viewGroup");
        return 0;
    }

    @Override // tv.athena.live.player.c
    @Nullable
    public Integer enableRenderPcmDataCallBack(@NotNull ViewGroup r1, boolean r2, int r3, int r4) {
        Intrinsics.g(r1, "viewGroup");
        return 0;
    }

    @Override // tv.athena.live.player.c
    public void f(int r3) {
        tv.athena.live.utils.a.f("VodPlayerProxy", "setAudioStreamsVolume volume = " + r3);
        VodPlayer r0 = this.c;
        if (r0 == null) goto L6;
        r0.setVolume(r3);
        return;
    }

    @Override // tv.athena.live.player.c
    public void g(@NotNull tv.athena.live.player.bean.e r2, @NotNull tv.athena.live.player.bean.d r3) {
        Intrinsics.g(r2, "playerStatisticsInfo");
        Intrinsics.g(r3, "playerStatisticsExtraInfo");
        VodPlayerEventHandler r0 = this.a;
        if (r0 == null) goto L6;
        r0.r(r2, r3);
        return;
    }

    @Override // tv.athena.live.player.c
    public int h() {
        VodPlayer r0 = this.c;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.start();
    }

    @Override // tv.athena.live.player.c
    @NotNull
    public View i(int r2) {
        VodPlayer r3 = this.c;
        if (r3 == null) goto L5;
        Object r4 = r3.getPlayerView();
    L6:
        if (r4 == null) goto L10;
        return (View) r4;
    L10:
        throw new TypeCastException("null cannot be cast to non-null type android.view.View");
    L5:
        r4 = null;
        goto L6
    }

    @Override // tv.athena.live.player.c
    @Nullable
    public Boolean isHwDecodeEnabled() {
        int r0 = this.b;
        if (r0 != 0) goto L5;
        VodPlayer r1 = this.c;
        if (r1 != null) goto L15;
        return null;
    L15:
        return Boolean.valueOf(r1.isH264HwDecodeEnabled());
    L5:
        if (r0 != 1) goto L7;
        VodPlayer r2 = this.c;
        if (r2 != null) goto L11;
        return null;
    L11:
        return Boolean.valueOf(r2.isH265HwDecodeEnabled());
    L7:
        return Boolean.FALSE;
    }

    @Override // tv.athena.live.player.c
    public void j(@NotNull ViewGroup r2, @Nullable tv.athena.live.player.c r3) {
        Intrinsics.g(r2, "viewGroup");
        VodPlayerEventHandler r4 = this.a;
        if (r4 == null) goto L5;
        r4.t(r2);
    L5:
        VodPlayerEventHandler r5 = this.a;
        if (r5 == null) goto L8;
        r5.x(2);
    L8:
        tv.athena.live.utils.a.f("VodPlayerProxy", "setContainer " + r2);
    }

    @Override // tv.athena.live.player.c
    public int k(boolean r2) {
        VodPlayer r0 = this.c;
        if (r0 == null) goto L7;
        r0.setVideoExtrasInfoEnable(r2);
        return 0;
    L7:
        return 0;
    }

    public final void l(@NotNull VodPlayerEventHandler r2) {
        Intrinsics.g(r2, "handler");
        this.a = r2;
    }

    @Override // tv.athena.live.player.c
    public void leave(int r2) {
        VodPlayerEventHandler r0 = this.a;
        if (r0 == null) goto L6;
        r0.m(r2);
        return;
    }

    @Override // tv.athena.live.player.c
    @Nullable
    public Integer setAudioPlaySpectrumInfo(@NotNull ViewGroup r1, int r2, int r3) {
        Intrinsics.g(r1, "viewGroup");
        return 0;
    }

    @Override // tv.athena.live.player.c
    @Nullable
    public Integer setAudioVolumeIndication(@NotNull ViewGroup r1, int r2, int r3, int r4, int r5) {
        Intrinsics.g(r1, "viewGroup");
        return 0;
    }

    @Override // tv.athena.live.player.c
    public void setAvAlignEnable(boolean r3) {
        tv.athena.live.utils.a.f("VodPlayerProxy", "setAvAlignEnable " + r3 + ' ' + this.c);
        VodPlayer r0 = this.c;
        if (r0 == null) goto L6;
        r0.setAvAlignEnable(r3);
        return;
    }

    @Override // tv.athena.live.player.c
    public void setAvSyncStrategy(int r3) {
        tv.athena.live.utils.a.f("VodPlayerProxy", "setAvSyncStrategy " + r3 + ' ' + this.c);
        VodPlayer r0 = this.c;
        if (r0 == null) goto L6;
        r0.setAvSyncStrategy(r3);
        return;
    }

    @Override // tv.athena.live.player.c
    public void setDashLiveMode(int r3) {
        tv.athena.live.utils.a.f("VodPlayerProxy", "setDashLiveMode " + r3 + ' ' + this.c);
        VodPlayer r0 = this.c;
        if (r0 == null) goto L6;
        r0.setDashLiveMode(r3);
        return;
    }

    @Override // tv.athena.live.player.c
    public void setSceneId(long r2) {
        VodPlayerEventHandler r0 = this.a;
        if (r0 == null) goto L6;
        r0.y(r2);
        return;
    }

    @Override // tv.athena.live.player.c
    public void switchDefinition(int r3) {
        tv.athena.live.utils.a.f("VodPlayerProxy", "switchDefinition " + r3 + ' ' + this.c);
        VodPlayer r0 = this.c;
        if (r0 == null) goto L6;
        r0.setQuality(r3);
        return;
    }

    @Override // tv.athena.live.player.c
    public void unregister() {
        VodPlayerEventHandler r0 = this.a;
        if (r0 == null) goto L6;
        r0.B();
        return;
    }

    @Override // tv.athena.live.player.c
    public void updateCannelType(int r2, boolean r3) {
        VodPlayerEventHandler r0 = this.a;
        if (r0 == null) goto L6;
        r0.C(r2, r3);
        return;
    }
}
