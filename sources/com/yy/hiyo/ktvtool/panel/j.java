package com.yy.hiyo.ktvtool.panel;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommonPostItemInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.channel.base.bean.KTVPlayerInfo;
import com.yy.hiyo.channel.base.service.r0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.model.bean.RoomInfo;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomData;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.ktv.IKTVPluginPresenter;
import com.yy.hiyo.ktvtool.base.bean.KTVPopularityData;
import com.yy.hiyo.ktvtool.live.KtvPlayPresenter;
import com.yy.hiyo.ktvtool.model.record.RecordCompleteDialog;
import com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView;
import com.yy.hiyo.ktvtool.panel.view.KTVSingerSingingPanelView;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import net.ihago.bbs.srv.mgr.ECode;
import net.ihago.ktv.api.biz.SwitchAVModeReq;
import net.ihago.ktv.srv.popularity.PopLevelAwardConfig;
import net.ihago.ktv.srv.popularity.PopLevelInfo;
import net.ihago.ktv.srv.popularity.RoomPopStageInfo;
import net.ihago.ktv.srv.popularity.ToneQuality;
import net.ihago.money.api.interact.GuideNotify;
import net.ihago.money.api.interact.GuideNotifyUri;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class j extends com.yy.hiyo.ktvtool.base.common.g implements com.yy.hiyo.ktvtool.panel.c, com.yy.hiyo.ktvtool.base.callback.b, com.yy.hiyo.ktvtool.base.callback.c, com.yy.hiyo.ktvtool.base.inter.record.a.InterfaceC1983a {
    private RecordCompleteDialog A;
    private KTVMusicInfo B;
    private final com.yy.appbase.safelivedata.a<com.yy.hiyo.ktvtool.base.bean.b> C;
    private g0 D;
    private com.yy.hiyo.wallet.base.revenue.gift.e.a E;
    private q F;
    private final com.yy.hiyo.channel.cbase.module.ktv.room.a<GuideNotify> G;
    private final com.yy.hiyo.camera.base.ablum_select.listener.a H;
    com.yy.hiyo.ktvtool.base.callback.g I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final androidx.lifecycle.u<com.yy.hiyo.ktvtool.base.bean.b> f985J;
    private final com.yy.base.event.kvo.helper.a K;
    private final KTVAudioSettingPanelView.b L;
    private com.yy.hiyo.ktvtool.base.callback.a M;
    private final com.yy.framework.core.ui.e0 c;
    private YYFrameLayout d;
    private b0 f;
    private com.yy.hiyo.channel.cbase.module.ktv.live.c g;
    private com.yy.hiyo.channel.cbase.module.ktv.live.e h;
    private com.yy.hiyo.ktvtool.base.callback.f i;
    private com.yy.hiyo.ktvtool.beauty.b j;
    private com.yy.hiyo.channel.cbase.module.radio.beauty.j k;
    private com.yy.hiyo.channel.cbase.module.radio.beauty.e l;
    private KTVAudioSettingPanelView m;
    private com.yy.hiyo.ktvtool.panel.view.quality.c n;
    private boolean o;
    private String p;
    private String q;
    private boolean r;
    private String s;
    private KTVRoomSongInfo t;
    private List<String> u;
    private int v;
    private int w;
    private int x;
    private String y;
    private final com.yy.hiyo.channel.cbase.module.ktv.room.a<com.yy.hiyo.channel.cbase.module.ktv.bean.b> z;

    class a implements com.yy.hiyo.channel.cbase.module.ktv.a<KTVMusicInfo> {
        final /* synthetic */ KTVRoomSongInfo a;
        final /* synthetic */ j b;

        a(j r1, KTVRoomSongInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(KTVMusicInfo r4) {
            String r5 = this.b.k().b().c().getLocalLyricFilePath(r4);
            if (p1.G(r5) == true) goto L5;
        L7:
            j r6 = this.b;
            j.G(r6, r6.t1(), this.a, this.b.s1());
            return;
        L5:
            if (j.t0(this.b) == null) goto L7;
            j.t0(this.b).Sd(r5);
            goto L7
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.a
        public void onFail(int r2, String r3) {
            com.yy.base.featurelog.d.a("FTKTVPlayer", "load lyric failed: %s", new Object[]{r3});
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.a
        public /* bridge */ /* synthetic */ void onSuccess(KTVMusicInfo r1) {
            a(r1);
        }
    }

    class b implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ j a;

        b(j r1) {
            this.a = r1;
        }

        public static /* synthetic */ Unit c(b r0) {
            return r0.e();
        }

        public static /* synthetic */ Unit d(b r0) {
            return r0.f();
        }

        private /* synthetic */ Unit e() {
            j.N(this.a);
            return null;
        }

        private /* synthetic */ Unit f() {
            if (j.t0(this.a) == null) goto L7;
            j.t0(this.a).getKtvLiveView().B0();
            return null;
        L7:
            return null;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NonNull String[] r2) {
            ToastUtils.l(com.yy.base.g.b, R.string.camear_authority_forbid);
            com.yy.hiyo.ktvtool.report.a.f0();
            if (j.R(this.a) == null) goto L5;
            j.R(this.a).Z1();
        L5:
            j.T(this.a);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r4) {
            if (j.K(this.a) == null) goto L9;
            if (j.K(this.a).isDestroy() == false) goto L9;
            com.yy.base.logger.m.d("KTVPanelPresenter", "openVideoScheme onPermissionGranted but context is destroy", new Object[0]);
            return;
        L9:
            if (com.yy.hiyo.channel.cbase.utils.preference.a.a() == true) goto L12;
            com.yy.hiyo.ktvtool.report.a.g0();
            com.yy.hiyo.ktvtool.report.a.h0();
            com.yy.hiyo.channel.cbase.utils.preference.a.d(true);
        L12:
            if (com.yy.base.utils.network.g.Q(com.yy.base.g.b) == false) goto L14;
        L24:
            j.N(this.a);
            return;
        L14:
            if (com.yy.hiyo.channel.cbase.utils.preference.a.b == true) goto L24;
            if (j.P(this.a) != null) goto L19;
        L22:
            com.yy.base.logger.m.d("KTVPanelPresenter", "openVideoScheme onPermissionGranted but container is null", new Object[0]);
            return;
        L19:
            if (j.P(this.a).getContext() == null) goto L22;
            com.yy.hiyo.channel.cbase.module.common.e.a.c(j.P(this.a).getContext(), new com.yy.hiyo.ktvtool.panel.k(this), new com.yy.hiyo.ktvtool.panel.l(this));
        }
    }

    class c implements com.yy.hiyo.ktvtool.base.callback.e<KTVMusicInfo> {
        final /* synthetic */ KTVRoomSongInfo a;
        final /* synthetic */ String b;
        final /* synthetic */ j c;

        class a implements RecordCompleteDialog.a {
            final /* synthetic */ KTVMusicInfo a;
            final /* synthetic */ c b;

            a(c r1, KTVMusicInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.hiyo.ktvtool.model.record.RecordCompleteDialog.a
            public void a(String r5) {
                j.Z(this.b.c, 0);
                if (com.yy.base.utils.network.g.N(j.B0(this.b.c)) == true) goto L6;
                ToastUtils.l(j.B0(this.b.c), R.string.network_error);
                return;
            L6:
                j.u(this.b.c).dismiss();
                c r0 = this.b;
                j.g0(r0.c, r5, r0.b, this.a, r0.a);
                com.yy.hiyo.ktvtool.report.a.k();
            }

            @Override // com.yy.hiyo.ktvtool.model.record.RecordCompleteDialog.a
            public void b() {
                if (j.U(this.b.c) == null) goto L6;
                j.U(this.b.c).G3();
                com.yy.hiyo.ktvtool.report.a.j();
                return;
            }

            @Override // com.yy.hiyo.ktvtool.model.record.RecordCompleteDialog.a
            public void c() {
                if (com.yy.base.utils.network.g.N(j.B0(this.b.c)) == true) goto L6;
                ToastUtils.l(j.B0(this.b.c), R.string.network_error);
                return;
            L6:
                j.u(this.b.c).dismiss();
                if (j.U(this.b.c) == null) goto L9;
                j.U(this.b.c).Vd(false);
            L9:
                com.yy.hiyo.ktvtool.model.record.c r0 = com.yy.hiyo.ktvtool.model.record.c.a;
                c r1 = this.b;
                r0.f(r1.b, this.a, j.X(r1.c));
                com.yy.hiyo.ktvtool.report.a.i();
            }

            @Override // com.yy.hiyo.ktvtool.model.record.RecordCompleteDialog.a
            public void d() {
                j.u(this.b.c).dismiss();
                if (j.U(this.b.c) == null) goto L5;
                j.U(this.b.c).G3();
            L5:
                Message r0 = Message.obtain();
                r0.what = com.yy.hiyo.channel.b.d;
                KTVPlayerInfo r1 = new KTVPlayerInfo();
                r1.setSongId(this.b.a.getSongId());
                r1.setLyricUrl(this.a.getLyricUrl());
                r1.setSinger(this.b.a.getNick());
                r1.setSongCover(this.b.a.getCoverImageUrl());
                r1.setSongUrl(this.b.b);
                r1.setSongName(this.b.a.getSongName());
                Bundle r2 = new Bundle();
                r2.putSerializable("KTVPlayerInfo", r1);
                r2.putSerializable("RecordCompleteDialog", j.u(this.b.c));
                r0.setData(r2);
                r0.arg1 = 1;
                com.yy.framework.core.v.r().v(r0);
            }
        }

        c(j r1, KTVRoomSongInfo r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.e
        public /* bridge */ /* synthetic */ void a(KTVMusicInfo r1, boolean r2) {
            b(r1, r2);
        }

        public void b(KTVMusicInfo r4, boolean r5) {
            if (r4 != null) goto L7;
            com.yy.base.logger.m.d("KTVPanelPresenter", "KTVMusicInfo = null", new Object[0]);
            return;
        L7:
            if (j.P(this.c) != null) goto L9;
        L13:
            com.yy.base.logger.m.l("KTVPanelPresenter", "showRecordComplete container null", new Object[0]);
            return;
        L9:
            if (j.P(this.c).getContext() == null) goto L13;
            KtvSectionInfo r6 = new KtvSectionInfo();
            r6.setMSongName(this.a.getSongName());
            r6.setMAudioUrl(this.b);
            r6.setMCoverUrl(this.a.getCoverImageUrl());
            r6.setMOriginSinger(this.a.getOriginalSinger());
            r6.setMLyricUrl(r4.getLyricUrl());
            r6.setMSingerAvatar(this.a.getAvatar());
            j.z(this.c, r4);
            j.v(this.c, new RecordCompleteDialog(j.P(this.c).getContext()));
            j.u(this.c).initKtvView(r6);
            j.u(this.c).setRecordCompleteListener(new a(this, r4));
            j.u(this.c).show();
            com.yy.hiyo.ktvtool.report.a.l();
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.e
        public void onFail(String r1) {
        }
    }

    class d implements com.yy.appbase.common.b<String, Integer> {
        final /* synthetic */ String a;
        final /* synthetic */ KTVMusicInfo b;
        final /* synthetic */ KTVRoomSongInfo c;
        final /* synthetic */ String d;
        final /* synthetic */ j e;

        class a implements com.yy.appbase.common.b<BasePostInfo, Integer> {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.common.b
            public /* bridge */ /* synthetic */ void a(Integer r1) {
                b(r1);
            }

            public void b(Integer r5) {
                com.yy.base.logger.m.l("KTVPanelPresenter", "publishKtvPost onError: " + r5, new Object[0]);
                if (r5.intValue() != ECode.E_CODE_SENSITIVE.getValue()) goto L6;
            L4:
                ToastUtils.l(com.yy.base.g.b, R.string.publish_failed);
                return;
            L6:
                if (r5.intValue() != ECode.E_CODE_SYNC_TO_CHANNEL_NO_PERMISSION.getValue()) goto L8;
                ToastUtils.l(com.yy.base.g.b, R.string.tips_no_permission_share_post_to_channel);
                return;
            L8:
                j.c0(this.a.e);
                if (j.Y(this.a.e) > 3) goto L4;
                d r6 = this.a;
                j.g0(r6.e, r6.a, r6.d, r6.b, r6.c);
            }

            public void c(BasePostInfo r4) {
                if (r4 == null) goto L5;
                com.yy.base.logger.m.l("KTVPanelPresenter", "postinfo: " + r4, new Object[0]);
                j.h0(this.a.e, r4);
                ToastUtils.l(com.yy.base.g.b, R.string.btn_ktv_record_complete_publish_bbs_succ);
                return;
            }

            @Override // com.yy.appbase.common.b
            public /* bridge */ /* synthetic */ void onSuccess(BasePostInfo r1) {
                c(r1);
            }
        }

        d(j r1, String r2, KTVMusicInfo r3, KTVRoomSongInfo r4, String r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.common.b
        public /* bridge */ /* synthetic */ void a(Integer r1) {
            b(r1);
        }

        public void b(Integer r5) {
            com.yy.base.logger.m.l("KTVPanelPresenter", "publishFile onError: " + r5, new Object[0]);
            j.c0(this.e);
            if (j.Y(this.e) <= 3) goto L5;
            ToastUtils.l(com.yy.base.g.b, R.string.publish_failed);
            return;
        L5:
            j.g0(this.e, this.a, this.d, this.b, this.c);
        }

        public void c(String r9) {
            ArrayList<String> r6 = new ArrayList();
            com.yy.hiyo.ktvtool.model.record.c.a.i(r9, this.a, this.b.getLyricUrl(), this.c, this.b.getSongId(), r6, new a(this));
        }

        @Override // com.yy.appbase.common.b
        public /* bridge */ /* synthetic */ void onSuccess(String r1) {
            c(r1);
        }
    }

    class e implements com.yy.hiyo.ktvtool.model.record.l.a {
        final /* synthetic */ j a;

        e(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.model.record.l.a
        public void a(boolean r3) {
            if (r3 == false) goto L5;
            ToastUtils.l(com.yy.base.g.b, R.string.ktv_save_drafted);
            com.yy.base.logger.m.l("KTVPanelPresenter", "audio file already saved", new Object[0]);
            return;
        L5:
            ToastUtils.l(com.yy.base.g.b, R.string.saving);
            j.Z(this.a, 0);
            j.j0(this.a);
        }
    }

    class f implements com.yy.hiyo.ktvtool.base.callback.e<KTVMusicInfo> {
        final /* synthetic */ j a;

        class a implements com.yy.hiyo.ktvtool.model.record.l.b {
            final /* synthetic */ KTVMusicInfo a;
            final /* synthetic */ f b;

            /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.panel.j$f$a$a, reason: collision with other inner class name */
            class C2005a implements com.yy.appbase.common.b<String, String> {
                final /* synthetic */ a a;

                C2005a(a r1) {
                    this.a = r1;
                }

                @Override // com.yy.appbase.common.b
                public /* bridge */ /* synthetic */ void a(String r1) {
                    b(r1);
                }

                public void b(String r3) {
                    com.yy.base.logger.m.l("KTVPanelPresenter", "saveKtvWorks error: " + r3, new Object[0]);
                    ToastUtils.l(com.yy.base.g.b, R.string.tip_save_notice_failed);
                }

                public void c(String r4) {
                    com.yy.base.logger.m.l("KTVPanelPresenter", "saveKtvWorks success", new Object[0]);
                    ToastUtils.l(com.yy.base.g.b, R.string.toast_save_success);
                    j.p0(this.a.b.a).remove(r4);
                    com.yy.hiyo.ktvtool.model.record.l.a.j(r4);
                }

                @Override // com.yy.appbase.common.b
                public /* bridge */ /* synthetic */ void onSuccess(String r1) {
                    c(r1);
                }
            }

            a(f r1, KTVMusicInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            public static /* synthetic */ void a(a r0, String r1, String r2, KTVMusicInfo r3) {
                r0.b(r1, r2, r3);
            }

            private /* synthetic */ void b(String r10, String r11, KTVMusicInfo r12) {
                String r1 = w1.N(new File(r10), 1000).toLowerCase();     // Catch: Exception -> L5
            L7:
                String r3 = r1;
                com.yy.base.logger.m.l("KTVPanelPresenter", "saveKtvWorks: " + r3, new Object[0]);
                com.yy.hiyo.ktvtool.model.record.l.a.u(r3, r10, r11, r12.getLyricUrl(), j.m0(this.b.a), new C2005a(this));
                return;
            L5:
                e = move-exception;
                com.yy.base.logger.m.e("KTVPanelPresenter", e);
                r1 = "";
                goto L7
            }

            @Override // com.yy.hiyo.ktvtool.model.record.l.b
            public void onError(@NotNull int r3) {
                com.yy.base.logger.m.l("KTVPanelPresenter", "singerSaveAudio onError: " + r3, new Object[0]);
                j.c0(this.b.a);
                if (j.Y(this.b.a) <= 2) goto L5;
                ToastUtils.l(com.yy.base.g.b, R.string.tip_save_notice_failed);
                return;
            L5:
                j.j0(this.b.a);
            }

            @Override // com.yy.hiyo.ktvtool.model.record.l.b
            public void onSuccess(@NotNull final String r3, @NotNull final String r4) {
                final KTVMusicInfo r0 = this.a;
                com.yy.base.taskexecutor.u.q(new com.yy.hiyo.ktvtool.panel.m(this, r4, r3, r0));
            }
        }

        f(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.e
        public /* bridge */ /* synthetic */ void a(KTVMusicInfo r1, boolean r2) {
            b(r1, r2);
        }

        public void b(KTVMusicInfo r3, boolean r4) {
            if (r3 != null) goto L5;
            com.yy.base.logger.m.d("KTVPanelPresenter", "singerSaveAudio KTVMusicInfo = null", new Object[0]);
            return;
        L5:
            com.yy.hiyo.ktvtool.model.record.l.a.y(j.l0(this.a), new a(this, r3));
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.e
        public void onFail(String r3) {
            com.yy.base.logger.m.d("KTVPanelPresenter", "singerSaveAudio get KTVMusicInfo error", new Object[0]);
        }
    }

    static /* synthetic */ class g {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ToneQuality.values().length];
            a = r0;
            r0[ToneQuality.TONE_QUALITY_NORMAL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[ToneQuality.TONE_QUALITY_HQ.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[ToneQuality.TONE_QUALITY_SQ.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    class h implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> {
        final /* synthetic */ j a;

        h(j r1) {
            this.a = r1;
        }

        public void a(List<GiftItemInfo> r2) {
            j r3 = this.a;
            r3.V0(j.t0(r3));
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, String r2) {
        }
    }

    class i implements com.yy.hiyo.camera.base.ablum_select.listener.a {
        final /* synthetic */ j a;

        class a implements com.yy.appbase.common.b<BasePostInfo, Integer> {
            final /* synthetic */ i a;

            a(i r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.common.b
            public /* bridge */ /* synthetic */ void a(Integer r1) {
                b(r1);
            }

            public void b(Integer r1) {
            }

            public void c(BasePostInfo r3) {
                j r0 = this.a.a;
                j.Q(r0, r3, j.w(r0));
            }

            @Override // com.yy.appbase.common.b
            public /* bridge */ /* synthetic */ void onSuccess(BasePostInfo r1) {
                c(r1);
            }
        }

        i(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
        public void E7(@NotNull com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r4) {
            com.yy.base.logger.m.l("KTVPanelPresenter", "recordFinish and " + r4, new Object[0]);
            if (j.u(this.a) != null) goto L5;
        L10:
            ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.camera.base.a.class)).Zq();
            com.yy.hiyo.ktvtool.model.record.l.a.w(r4, j.w(this.a), new a(this));
            return;
        L5:
            if (j.u(this.a).isShowing() == false) goto L10;
            j.u(this.a).dismiss();     // Catch: Exception -> L8
            j.v(this.a, null);     // Catch: Exception -> L8
        L8:
            e = move-exception;
            e.getMessage();
            goto L10
        }

        @Override // com.yy.appbase.service.callback.m
        public void L5(String r1) {
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
        public void V5() {
            ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.camera.base.a.class)).Zq();
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
        public void W9(@NotNull com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r1) {
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
        public void d8(int r1) {
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
        public void i9(@NotNull List<com.yy.base.image.compress.a> r1) {
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void j8() {
            com.yy.appbase.service.callback.l.b(this);
        }

        @Override // com.yy.appbase.service.callback.m
        public void onBackPress() {
            ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.camera.base.a.class)).Zq();
            com.yy.base.logger.m.l("KTVPanelPresenter", "onBackPress====", new Object[0]);
            this.a.C2();
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
        public void p4(@NotNull List<String> r1) {
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.panel.j$j, reason: collision with other inner class name */
    class C2006j implements com.yy.hiyo.ktvtool.base.callback.g {
        final /* synthetic */ j a;

        C2006j(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.g
        public void a(KTVMusicInfo r5, String r6, long r7, long r9) {
            if (r5 != null) goto L6;
            com.yy.base.logger.m.l("KTVProgress", "songInfo null", new Object[0]);
            return;
        L6:
            com.yy.base.logger.m.l("KTVProgress", "currentSongId:%s, songId:%s, type:%s", new Object[]{j.o0(this.a), r5.getSongId(), r6});
            if (j.o0(this.a).equals(r5.getSongId()) == true) goto L9;
            return;
        L9:
            if ("Instrumental".equals(r6) == true) goto L11;
            return;
        L11:
            if (j.t0(this.a) == null) goto L16;
            j.t0(this.a).ge(r7, r9);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.g
        public void b(KTVMusicInfo r2, String r3) {
            Object[] r4 = new Object[1];
            if (r2 != null) goto L5;
            String r5 = "unKnown";
        L6:
            r4[0] = r5;
            com.yy.base.featurelog.d.b("FTKTVPanel", "start download music and lyric resource id: %s", r4);
            return;
        L5:
            r5 = r2.getSongId();
            goto L6
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.g
        public void c(KTVMusicInfo r11, String r12, String r13) {
            if (r11 != null) goto L4;
            return;
        L4:
            KTVRoomData r0 = this.a.k().b().a().getCurrentKTVRoomData();
            if (r0 != null) goto L7;
            return;
        L7:
            KTVRoomSongInfo r1 = r0.getCurrentSongInfo();
            if (r1 != null) goto L11;
            return;
        L11:
            if (j.o0(this.a).equals(r11.getSongId()) == false) goto L21;
            if (r12.equals("Instrumental") == false) goto L21;
            if (r1.getUid() != com.yy.appbase.account.b.n()) goto L21;
            com.yy.base.featurelog.d.b("FTKTVPanel", "download music success,start play uid: %s", new Object[]{Long.valueOf(r1.getUid())});
            if (this.a.k().b().c().checkInstrumentalVaild(r11) != 2) goto L19;
            j r2 = this.a;
            j.s0(r2, j.o0(r2));
            goto L21
        L19:
            this.a.J1(r11.getSongId());
        L21:
            if (p1.G(r1.getResourceId()) == true) goto L23;
            return;
        L23:
            if (r1.getResourceId().equals(r11.getSongId()) == true) goto L25;
            return;
        L25:
            if (r12.equals("lyric") == false) goto L35;
            int r14 = r1.getStatus();
            if (r14 == 1) goto L30;
            if (r14 == 2) goto L30;
            return;
        L30:
            if (j.t0(this.a) == null) goto L37;
            com.yy.base.featurelog.d.b("FTKTVPanel", "download mOriginSinger lyric success,start load lyric uid: %s", new Object[]{Long.valueOf(r1.getUid())});
            j.t0(this.a).Sd(r13);
            return;
        L37:
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.g
        public void d(KTVMusicInfo r8, String r9, String r10) {
            Object[] r0 = new Object[3];
            if (r8 != null) goto L5;
            String r1 = "unKnown";
        L6:
            r0[0] = r1;
            r0[1] = r9;
            r0[2] = r10;
            com.yy.base.featurelog.d.a("FTKTVPanel", "download song id: %s,download %s error: %s", r0);
            if ("Instrumental".equals(r9) == false) goto L24;
            if (r8 != null) goto L10;
            return;
        L10:
            KTVRoomData r11 = this.a.k().b().a().getCurrentKTVRoomData();
            if (r11 != null) goto L13;
            return;
        L13:
            KTVRoomSongInfo r12 = r11.getCurrentSongInfo();
            if (r12 != null) goto L17;
            return;
        L17:
            if (j.o0(this.a).equals(r8.getSongId()) == true) goto L19;
            return;
        L19:
            if (r12.getUid() != com.yy.appbase.account.b.n()) goto L26;
            String r13 = r12.getSongId();
            com.yy.base.featurelog.d.a("FTKTVPanel", "my song download failed,terminate song: %s", new Object[]{r13});
            if (p1.G(r13) == false) goto L27;
            this.a.k().b().a().terminateSong(r13, 1, null);
            return;
        L27:
            return;
        L26:
            return;
        L24:
            return;
        L5:
            r1 = r8.getSongId();
            goto L6
        }
    }

    class k implements androidx.lifecycle.u<com.yy.hiyo.ktvtool.base.bean.b> {
        final /* synthetic */ j a;

        k(j r1) {
            this.a = r1;
        }

        public void a(com.yy.hiyo.ktvtool.base.bean.b r2) {
            if (j.t0(this.a) == null) goto L6;
            j.t0(this.a).ze(r2);
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(com.yy.hiyo.ktvtool.base.bean.b r1) {
            a(r1);
        }
    }

    class l implements com.yy.base.callback.a<Integer> {
        final /* synthetic */ j a;

        l(j r1) {
            this.a = r1;
        }

        public void a(Integer r4) {
            j.v0(this.a, r4.intValue());
            if (r4.intValue() < 2) goto L5;
            return;
        L5:
            if (j.w0(this.a) != null) goto L9;
            j.y0(this.a, new com.yy.hiyo.channel.cbase.module.radio.beauty.e(r4.intValue(), null));
            return;
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Integer r1) {
            a(r1);
        }
    }

    class m implements com.yy.hiyo.wallet.base.revenue.gift.e.a {
        final /* synthetic */ j a;

        m(j r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(m r0, PackageGiftInfo r1) {
            r0.b(r1);
        }

        private /* synthetic */ void b(PackageGiftInfo r2) {
            if (j.t0(this.a) == null) goto L6;
            j.t0(this.a).Ae(r2);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.e.a
        public void Qd() {
            if (j.t0(this.a) == null) goto L6;
            j.t0(this.a).Ud();
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.e.a
        public void be() {
            if (j.t0(this.a) == null) goto L6;
            this.a.V0(new com.yy.hiyo.ktvtool.panel.n(this));
            return;
        }
    }

    class n extends com.yy.appbase.callback.a<Boolean> {
        final /* synthetic */ j a;

        n(j r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, @Nullable Object[] r2) {
            a((Boolean) r1, r2);
        }

        public void a(Boolean r1, @Nullable Object... r2) {
            j.w0(this.a).b0();
        }
    }

    class o implements KTVAudioSettingPanelView.b {
        final /* synthetic */ j a;

        class a implements com.yy.hiyo.ktvtool.panel.view.quality.c.a {
            final /* synthetic */ o a;

            a(o r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.ktvtool.panel.view.quality.c.a
            public void a(@NotNull com.yy.appbase.data.g r4) {
                com.yy.hiyo.channel.cbase.e r0 = com.yy.hiyo.channel.cbase.e.b;
                r0.putInt("key_ktv_show_select_quality_config", r4.b.level.ordinal());
                r0.putString("key_ktv_show_select_quality_string", r4.b.text);
                j.E(this.a.a, r4.b.level);
                j.C(this.a.a).dismiss();
                j.C(this.a.a).v(r4);
                if (j.A(this.a.a) == null) goto L6;
                j.A(this.a.a).Q3(r4.b.text);
            L6:
                if (com.yy.base.g.f == false) goto L8;
                ToastUtils.q(com.yy.base.g.b, "设置音质" + r4.b.text, 0);
            L8:
                com.yy.hiyo.ktvtool.base.report.b.a.c(this.a.a.getRoomId());
            }
        }

        o(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void a(View r4) {
            com.yy.base.logger.m.l("KTVPanelPresenter", "clickPauseBtn", new Object[0]);
            if (this.a.d0() == false) goto L7;
            this.a.Va();
            if (j.A(this.a) == null) goto L11;
            j.A(this.a).P3(false);
        L11:
            if (this.a.t1() == false) goto L13;
            com.yy.hiyo.ktvtool.report.a.H();
        L13:
            com.yy.hiyo.ktvtool.report.a.O(this.a.d7(), this.a.t1(), this.a.O8());
            return;
        L7:
            this.a.J5();
            if (j.A(this.a) == null) goto L11;
            j.A(this.a).P3(true);
            goto L11
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void b(View r3) {
            com.yy.base.logger.m.l("KTVPanelPresenter", "clickSkipBtn", new Object[0]);
            this.a.o6();
            if (j.A(this.a) == null) goto L5;
            j.A(this.a).t7();
        L5:
            com.yy.hiyo.ktvtool.report.a.o("3");
            com.yy.hiyo.ktvtool.report.a.P(this.a.d7(), this.a.t1(), this.a.O8());
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void c(boolean r4) {
            com.yy.base.logger.m.l("KTVPanelPresenter", "onStartTrackingTouch touchVoice:" + r4, new Object[0]);
            if (r4 == false) goto L6;
            this.a.Q1();
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void clickBack() {
            com.yy.base.logger.m.l("KTVPanelPresenter", "clickBack", new Object[0]);
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void d(int r4) {
            com.yy.base.logger.m.l("KTVPanelPresenter", "effectItemSelect id:" + r4, new Object[0]);
            if (this.a.t1() == false) goto L5;
            j.A0(this.a, r4);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.q0(r4);
            return;
        L5:
            ToastUtils.l(j.B0(this.a), R.string.title_ktv_audio_no_permission);
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void e() {
            j.y(this.a, 0);
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void f(boolean r1) {
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void g() {
            com.yy.base.logger.m.l("KTVPanelPresenter", "showQualityListPanel", new Object[0]);
            com.yy.hiyo.ktvtool.base.bean.d r0 = this.a.T0();
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.a() != null) goto L7;
            return;
        L7:
            if (r0.a().tone_quality_list.size() < 2) goto L13;
            j.D(this.a, new com.yy.hiyo.ktvtool.panel.view.quality.c(j.B0(this.a), this.a.T0()));
            j.C(this.a).show();
            com.yy.hiyo.ktvtool.base.report.b.a.b(this.a.getRoomId());
            j.C(this.a).z(new a(this));
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void h() {
            com.yy.hiyo.ktvtool.base.report.b.a.l(this.a.getRoomId());
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView.b
        public void i() {
            com.yy.base.logger.m.l("KTVPanelPresenter", "closed", new Object[0]);
            if (j.A(this.a) == null) goto L6;
            j.A(this.a).t7();
            return;
        }
    }

    class p implements com.yy.hiyo.ktvtool.base.callback.e<KTVMusicInfo> {
        final /* synthetic */ KTVRoomSongInfo a;
        final /* synthetic */ j b;

        p(j r1, KTVRoomSongInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.e
        public /* bridge */ /* synthetic */ void a(KTVMusicInfo r1, boolean r2) {
            b(r1, r2);
        }

        public void b(KTVMusicInfo r3, boolean r4) {
            if (this.b.k().b() == null) goto L11;
            String r5 = this.b.k().b().c().getLocalLyricFilePath(r3);
            com.yy.base.featurelog.d.b("FTKTVPanel", "onStart load lyric path: %s", new Object[]{r5});
            if (j.t0(this.b) != null) goto L7;
            return;
        L7:
            if (p1.G(r5) == false) goto L9;
            j.t0(this.b).Sd(r5);
        L9:
            j r6 = this.b;
            j.G(r6, r6.t1(), this.a, this.b.s1());
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.e
        public void onFail(String r3) {
            com.yy.base.featurelog.d.a("FTKTVPanel", "load lyric failed: %s", new Object[]{r3});
        }
    }

    private class q extends BroadcastReceiver {
        final /* synthetic */ j a;

        private q(j r1) {
            this.a = r1;
        }

        /* synthetic */ q(j r1, h r2) {
            this(r1);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r4, Intent r5) {
            if (r5.hasExtra("state") == true) goto L5;
            return;
        L5:
            if (r5.getIntExtra("state", 0) != 0) goto L10;
            com.yy.base.featurelog.d.b("FTKTVPlayer", "耳机拔出", new Object[0]);
            this.a.k().b().a().setHeadset(false);
            if (j.t0(this.a) == null) goto L17;
            j.t0(this.a).qd(false);
            return;
        L17:
            return;
        L10:
            if (r5.getIntExtra("state", 0) != 1) goto L19;
            com.yy.base.featurelog.d.b("FTKTVPlayer", "耳机插入", new Object[0]);
            this.a.k().b().a().setHeadset(true);
            if (j.t0(this.a) == null) goto L14;
            j.t0(this.a).qd(true);
        L14:
            com.yy.hiyo.ktvtool.report.a.y(this.a.k().g().getRoomInfo().isRoomOwner(com.yy.appbase.account.b.n()), this.a.k().b().a().getCurrentKTVRoomData().getCurrentSongInfo().isSinger(), j.K(this.a).getChannel().T2().Fa(com.yy.appbase.account.b.n()));
            return;
        }
    }

    public class r implements com.yy.hiyo.ktvtool.base.inter.operator.b {
        final /* synthetic */ j a;

        public r(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.base.inter.operator.b
        public void b() {
            j.J(this.a);
        }

        @Override // com.yy.hiyo.ktvtool.base.inter.operator.b
        public void o(com.yy.hiyo.ktvtool.base.callback.a r2) {
            if (r2 == null) goto L5;
            j.I(this.a, r2);
            return;
        }
    }

    private class s implements com.yy.hiyo.channel.base.service.intercepter.b {
        private final String a;
        final /* synthetic */ j b;

        s(j r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.intercepter.b
        public boolean a(@NotNull String r3) {
            KTVRoomSongInfo r0 = this.b.Kb();
            if (p1.k(this.a, r3) == true) goto L5;
            return false;
        L5:
            if (this.b.k().b().a().hasWhiteRoomConfig() == false) goto L15;
            if (r0 != null) goto L8;
            return false;
        L8:
            if (r0.isSinger() == true) goto L10;
            return false;
        L10:
            if (j.q0(this.b) == null) goto L18;
            j.q0(this.b).e(r0);
            return true;
        L18:
            return false;
        L15:
            return false;
        }
    }

    public j(YYFrameLayout r4, com.yy.hiyo.ktvtool.base.common.b r5, com.yy.framework.core.ui.e0 r6) {
        super(r5);
        this.p = "";
        this.q = "";
        this.w = -1;
        com.yy.hiyo.channel.cbase.module.ktv.room.a<com.yy.hiyo.channel.cbase.module.ktv.bean.b> r0 = new com.yy.hiyo.ktvtool.panel.g(this);
        this.z = r0;
        this.C = com.yy.appbase.safelivedata.a.m.a(new com.yy.hiyo.ktvtool.base.bean.b());
        com.yy.hiyo.channel.cbase.module.ktv.room.a<GuideNotify> r1 = new com.yy.hiyo.ktvtool.panel.h(this);
        this.G = r1;
        this.H = new i(this);
        this.I = new C2006j(this);
        this.f985J = new k(this);
        this.K = new com.yy.base.event.kvo.helper.a(this);
        this.L = new o(this);
        this.d = r4;
        this.c = r6;
        k().b().e().registerKTVPanelUICallback(this);
        X1();
        k().b().a().registerTerminateSongNotify(r0);
        k().b().a().registerKtvGiftNotify(r1);
        k().b().b().setKtvRecordListener(this);
        c2();
        this.x = d1.l("key_ktv_effect_select_id" + com.yy.appbase.account.b.n(), 0);
        com.yy.base.logger.m.l("KTVPanelPresenter", "init updateAudioEffectSelect mCurrentEffectId:" + this.x, new Object[0]);
        O2(this.x);
        a2();
        this.D = new g0(r5.b().a(), X0());
    }

    static /* synthetic */ KTVAudioSettingPanelView A(j r0) {
        return r0.m;
    }

    static /* synthetic */ void A0(j r0, int r1) {
        r0.O2(r1);
    }

    private void A2(PackageGiftInfo r4, Long r5) {
        b0 r0 = this.f;
        if (r0 == null) goto L6;
        r0.we(r4, r5.longValue());
        return;
    }

    static /* synthetic */ Context B0(j r0) {
        return r0.getContext();
    }

    private void B2(@NotNull String r4, @NotNull KTVRoomSongInfo r5) {
        k().b().d().getMusicInfo(r5.getResourceId(), new c(this, r5, r4));
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.panel.view.quality.c C(j r0) {
        return r0.n;
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.panel.view.quality.c D(j r0, com.yy.hiyo.ktvtool.panel.view.quality.c r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ void E(j r0, ToneQuality r1) {
        r0.q2(r1);
    }

    private void E2(boolean r2, KTVRoomSongInfo r3, boolean r4) {
        b0 r0 = this.f;
        if (r0 == null) goto L6;
        r0.se(r2, r3, r4);
        return;
    }

    private void F0() {
        k1();
        this.g.E1(true, true);
        ((com.yy.mediaservice.d0) ServiceManagerProxy.getService(com.yy.mediaservice.d0.class)).Kn(true);
    }

    private void F2() {
        com.yy.base.logger.m.l("KTVPanelPresenter", "audioPath: " + this.s, new Object[0]);
        if (TextUtils.isEmpty(this.s) == false) goto L5;
        return;
    L5:
        if (this.t != null) goto L7;
        return;
    L7:
        if (this.u != null) goto L9;
        this.u = new ArrayList();
    L9:
        this.u.add(this.s);
        k().b().d().getMusicInfo(this.t.getResourceId(), new f(this));
    }

    static /* synthetic */ void G(j r0, boolean r1, KTVRoomSongInfo r2, boolean r3) {
        r0.E2(r1, r2, r3);
    }

    private void H0() {
        this.C.k(this.f985J);
    }

    private void H2() {
        if (t1() == false) goto L11;
        K2();
        k1();
        com.yy.hiyo.channel.cbase.module.ktv.live.c r0 = this.g;
        if (r0 == null) goto L7;
        r0.start();
    L7:
        this.r = this.g.a();
        m1();
        com.yy.hiyo.channel.cbase.module.ktv.live.e r1 = this.h;
        if (r1 == null) goto L12;
        r1.start();
        return;
    L12:
        return;
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.base.callback.a I(j r0, com.yy.hiyo.ktvtool.base.callback.a r1) {
        r0.M = r1;
        return r1;
    }

    private void I2(String r2) {
        g0 r0 = this.D;
        if (r0 == null) goto L5;
        r0.n();
    L5:
        k().b().e().play(r2, this);
    }

    static /* synthetic */ void J(j r0) {
        r0.N0();
    }

    private void J2() {
        if (t1() == true) goto L8;
        m1();
        com.yy.hiyo.channel.cbase.module.ktv.live.e r0 = this.h;
        if (r0 == null) goto L9;
        r0.start();
        return;
    L9:
        return;
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.context.c K(j r0) {
        return r0.X0();
    }

    private void K0(int r2, int r3) {
        if (r3 != 1) goto L8;
        b0 r4 = this.f;
        if (r4 == null) goto L13;
        r4.be(k().b().a().getCurrentKTVRoomData().getCurrentSongInfo().getStatus(), false);
        return;
    L13:
        return;
    L8:
        if (r3 != 2) goto L15;
        b0 r5 = this.f;
        if (r5 == null) goto L16;
        r5.be(k().b().a().getCurrentKTVRoomData().getCurrentSongInfo().getStatus(), true);
        return;
    L16:
        return;
    }

    private void K2() {
        com.yy.hiyo.channel.cbase.module.ktv.live.e r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.a() == false) goto L9;
        this.h.d();
        return;
    }

    private void M2() {
        if (this.F != null) goto L5;
        return;
    L5:
        if (getContext() == null) goto L7;
        getContext().unregisterReceiver(this.F);
    L7:
        this.F = null;
    }

    static /* synthetic */ void N(j r0) {
        r0.F0();
    }

    private void N0() {
        YYFrameLayout r0 = this.d;
        if (r0 == null) goto L6;
        r0.removeAllViews();
        return;
    }

    private void N1(final boolean r2) {
        P2(new com.yy.hiyo.ktvtool.panel.f(r2));
        U1(!r2);
        if (q1() == false) goto L6;
        cancelRecord();
        this.f.getSingerSingingPanelView().C3(false);
        ToastUtils.l(com.yy.base.g.b, R.string.tips_ktv_cancel_record);
        return;
    }

    private void O2(int r3) {
        if (ServiceManagerProxy.getService(r0.class) == null) goto L5;
        ((r0) ServiceManagerProxy.getService(r0.class)).Sw(r3);
    L5:
        u2(r3);
    }

    static /* synthetic */ YYFrameLayout P(j r0) {
        return r0.d;
    }

    static /* synthetic */ void Q(j r0, BasePostInfo r1, KTVMusicInfo r2) {
        r0.m2(r1, r2);
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.module.ktv.live.c R(j r0) {
        return r0.g;
    }

    static /* synthetic */ void T(j r0) {
        r0.e2();
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.base.callback.f U(j r0) {
        return r0.i;
    }

    static /* synthetic */ com.yy.hiyo.camera.base.ablum_select.listener.a X(j r0) {
        return r0.H;
    }

    private com.yy.hiyo.channel.cbase.context.c X0() {
        if (k() != null) goto L5;
        return null;
    L5:
        if (k().b() != null) goto L7;
        return null;
    L7:
        if (k().b().getContext() != null) goto L9;
        return null;
    L9:
        if (k().b().getContext().a() != null) goto L11;
        return null;
    L11:
        return k().b().getContext().a();
    }

    private void X1() {
        k().b().c().registerKTVDonwloadListener(this.I);
    }

    static /* synthetic */ int Y(j r0) {
        return r0.v;
    }

    private void Y1() {
        if (this.F == null) goto L5;
        return;
    L5:
        this.F = new q(this, null);
        IntentFilter r0 = new IntentFilter();
        r0.addAction("android.intent.action.HEADSET_PLUG");
        if (getContext() == null) goto L9;
        getContext().registerReceiver(this.F, r0);
        return;
    }

    static /* synthetic */ int Z(j r0, int r1) {
        r0.v = r1;
        return r1;
    }

    private void a2() {
        if (X0() == null) goto L6;
        X0().getChannel().D3().sf(new s(this, X0().getChannel().e()));
        return;
    }

    private void b1(com.yy.hiyo.channel.cbase.module.ktv.bean.b r3) {
        if (r3.b() == 0) goto L5;
        return;
    L5:
        if (this.f == null) goto L9;
        KTVRoomSongInfo r4 = r3.a();
        this.f.ee(t1(), r4);
        return;
    }

    static /* synthetic */ int c0(j r2) {
        int r0 = r2.v;
        r2.v = r0 + 1;
        return r0;
    }

    private void c2() {
        com.yy.hiyo.channel.cbase.context.c r0 = X0();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isDestroy() == true) goto L9;
        ((com.yy.hiyo.channel.cbase.module.radio.config.c) r0.getPresenter(com.yy.hiyo.channel.cbase.module.radio.config.c.class)).af(new l(this));
        return;
    }

    private void d1(long r4) {
        if (t1() == false) goto L8;
        com.yy.hiyo.channel.cbase.module.ktv.live.c r0 = this.g;
        if (r0 == null) goto L8;
        r0.h2(false);
        cancelRecord();
        return;
    L8:
        if (r4 != com.yy.appbase.account.b.n()) goto L14;
        com.yy.hiyo.channel.cbase.module.ktv.live.e r5 = this.h;
        if (r5 == null) goto L15;
        r5.d();
        return;
    L15:
        return;
    }

    private void e1() {
        com.yy.base.featurelog.d.b("FTKTVPlayer", "handleWhenSongStop isSinger:%b", new Object[]{Boolean.valueOf(t1())});
        com.yy.hiyo.channel.cbase.module.ktv.live.c r0 = this.g;
        if (r0 == null) goto L6;
        r0.h2(false);
        return;
    }

    private void e2() {
        this.r = false;
        com.yy.hiyo.channel.cbase.utils.preference.a.e(false);
        com.yy.hiyo.channel.cbase.module.common.e.a.b(SwitchAVModeReq.AVMode.AVMode_Audio);
    }

    private void f2() {
        this.s = null;
        this.t = null;
    }

    static /* synthetic */ void g0(j r0, String r1, String r2, KTVMusicInfo r3, KTVRoomSongInfo r4) {
        r0.v2(r1, r2, r3, r4);
    }

    private Context getContext() {
        if (X0() != null) goto L5;
        return null;
    L5:
        return X0().getContext();
    }

    static /* synthetic */ void h0(j r0, BasePostInfo r1) {
        r0.n2(r1);
    }

    static /* synthetic */ void j0(j r0) {
        r0.F2();
    }

    private void k1() {
        if (this.g == null) goto L5;
        return;
    L5:
        if (this.f == null) goto L9;
        String r4 = k().g().getRoomInfo().getRoomId();
        com.yy.hiyo.ktvtool.live.a r0 = new com.yy.hiyo.ktvtool.live.a(this, d7(), r4, O8(), t1());
        this.g = r0;
        r0.oc(this.f.getKtvLiveView());
        return;
    }

    public static /* synthetic */ Unit l(j r0, Boolean r1) {
        return r0.y1(r1);
    }

    static /* synthetic */ String l0(j r0) {
        return r0.s;
    }

    public static /* synthetic */ void m(boolean r0, com.yy.hiyo.ktvtool.base.bean.b r1) {
        v1(r0, r1);
    }

    static /* synthetic */ KTVRoomSongInfo m0(j r0) {
        return r0.t;
    }

    private void m1() {
        if (this.h == null) goto L5;
        return;
    L5:
        if (this.f == null) goto L9;
        KtvPlayPresenter r3 = new KtvPlayPresenter(k().g().getRoomInfo().getOwnerId(), ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).tm(k().g().getRoomId()));
        this.h = r3;
        r3.Q2(this.f.getKtvPlayView());
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void m2(BasePostInfo r5, KTVMusicInfo r6) {
        if (r6 == null) goto L41;
        if (r5 != 0) goto L6;
        return;
    L6:
        if ((r5 instanceof com.yy.hiyo.bbs.base.bean.sectioninfo.l) == true) goto L8;
        return;
    L8:
        if (((com.yy.hiyo.bbs.base.bean.sectioninfo.l) r5).getVideoSectionInfo() != null) goto L10;
        return;
    L10:
        com.yy.hiyo.ktvtool.base.common.b r7 = k();
        if (r7 != null) goto L13;
        return;
    L13:
        com.yy.hiyo.ktvtool.base.common.d r8 = r7.b();
        if (r8 != null) goto L16;
        return;
    L16:
        com.yy.hiyo.ktvtool.base.common.f r9 = r8.getContext();
        if (r9 != null) goto L19;
        return;
    L19:
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r10 = r9.a();
        if (r10 != null) goto L22;
        return;
    L22:
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r0 = ((IPublicScreenModulePresenter) r10.getPresenter(IPublicScreenModulePresenter.class)).pf();
        com.yy.hiyo.channel.cbase.publicscreen.c r1 = (com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class);
        if (r0 != null) goto L25;
        return;
    L25:
        com.yy.hiyo.channel.base.service.e0 r11 = r10.getChannel();
        if (r11 == null) goto L43;
        if (r1 == null) goto L45;
        com.yy.hiyo.channel.base.service.d1 r2 = r11.t3();
        if (r2 != null) goto L33;
        return;
    L33:
        if (r5.getPostId() != null) goto L36;
        return;
    L36:
        if (r5.getPostId() != null) goto L38;
        String r12 = "";
    L39:
        r0.w6(r1.i8().W(r11.e(), r2.d4(), this.B.getSongName(), r12));
        return;
    L38:
        r12 = r5.getPostId();
        goto L39
    L45:
        return;
    L43:
        return;
    }

    private void n2(BasePostInfo r6) {
        if ((r6 instanceof CommonPostItemInfo) == false) goto L38;
        CommonPostItemInfo r7 = (CommonPostItemInfo) r6;
        com.yy.hiyo.ktvtool.base.common.b r0 = k();
        if (r0 != null) goto L7;
        return;
    L7:
        com.yy.hiyo.ktvtool.base.common.d r1 = r0.b();
        if (r1 != null) goto L10;
        return;
    L10:
        com.yy.hiyo.ktvtool.base.common.f r2 = r1.getContext();
        if (r2 != null) goto L13;
        return;
    L13:
        com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3 = r2.a();
        if (r3 != null) goto L16;
        return;
    L16:
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r4 = ((IPublicScreenModulePresenter) r3.getPresenter(IPublicScreenModulePresenter.class)).pf();
        com.yy.hiyo.channel.cbase.publicscreen.c r5 = (com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class);
        if (r4 == null) goto L39;
        if (r5 == null) goto L40;
        com.yy.hiyo.channel.base.service.e0 r8 = r3.getChannel();
        if (r8 != null) goto L23;
        return;
    L23:
        com.yy.hiyo.channel.base.service.d1 r9 = r8.t3();
        if (r9 != null) goto L27;
        return;
    L27:
        if (r7.getKtvSection() != null) goto L30;
        return;
    L30:
        if (r7.getPostId() != null) goto L33;
        return;
    L33:
        if (r7.getPostId() != null) goto L35;
        String r10 = "";
    L36:
        r4.w6(r5.i8().W(r8.e(), r9.d4(), r7.getKtvSection().getMSongName(), r10));
        return;
    L35:
        r10 = r7.getPostId();
        goto L36
    L40:
        return;
    L39:
        return;
    }

    public static /* synthetic */ void o(j r0, com.yy.hiyo.ktvtool.base.bean.d r1) {
        r0.x1(r1);
    }

    static /* synthetic */ String o0(j r0) {
        return r0.p;
    }

    public static /* synthetic */ void p(j r0, GuideNotify r1) {
        r0.u1(r1);
    }

    static /* synthetic */ List p0(j r0) {
        return r0.u;
    }

    static /* synthetic */ g0 q0(j r0) {
        return r0.D;
    }

    private void q2(ToneQuality r5) {
        int r6 = g.a[r5.ordinal()];
        int r1 = 2;
        if (r6 == 1) goto L10;
        if (r6 != 2) goto L6;
        int r7 = com.yy.hiyo.voice.base.b.a.a();
    L11:
        String r0 = getRoomId();
        if (r0 == null) goto L20;
        com.yy.mediaservice.room.a r2 = ((com.yy.mediaservice.x) ServiceManagerProxy.d().U(com.yy.mediaservice.x.class)).SE(r0, false);
        if (r2 == null) goto L21;
        com.yy.appbase.unifyconfig.config.a r3 = UnifyConfig.INSTANCE.getConfigData(BssCode.PERFORMANCE_CONFIG);
        if (r3 == null) goto L18;
        r1 = r3.getIntValue("voice_commute_mode", 2);
    L18:
        r2.I(r7, r1);
        return;
    L21:
        return;
    L20:
        return;
    L6:
        if (r6 == 3) goto L8;
        r7 = SceneAudioConfig.Companion.a();
        goto L11
    L8:
        r7 = com.yy.hiyo.voice.base.b.a.b();
        goto L11
    L10:
        r7 = com.yy.hiyo.voice.base.b.a.c();
        goto L11
    }

    public static /* synthetic */ void r(j r0, com.yy.hiyo.channel.cbase.module.ktv.bean.b r1) {
        r0.b1(r1);
    }

    static /* synthetic */ void s0(j r0, String r1) {
        r0.I2(r1);
    }

    static /* synthetic */ b0 t0(j r0) {
        return r0.f;
    }

    static /* synthetic */ RecordCompleteDialog u(j r0) {
        return r0.A;
    }

    private /* synthetic */ void u1(GuideNotify r5) {
        com.yy.base.logger.m.l("KTVPanelPresenter", "notify.uri %s", new Object[]{r5.uri});
        int r1 = r5.uri.intValue();
        GuideNotifyUri r2 = GuideNotifyUri.UriGuideKtvTriggerNotify;
        if (r1 == r2.getValue()) goto L7;
        if (r5.uri.intValue() == GuideNotifyUri.UriGuideKtvGiftNotify.getValue()) goto L7;
        return;
    L7:
        if (ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class) == null) goto L18;
        Reward r3 = r5.free_gift;
        if (r3 == null) goto L19;
        int r4 = r3.reward_id.intValue();
        com.yy.hiyo.wallet.base.revenue.prop.e r0 = ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).qm(getRoomId());
        if (r0 != null) goto L13;
        return;
    L13:
        if (r5.uri.intValue() != r2.getValue()) goto L15;
        A2(r0.I().e(r4), r5.count_down_time);
        return;
    L15:
        r0.v(new h(this));
        return;
    L19:
        return;
    }

    private void u2(int r5) {
        com.yy.base.logger.m.l("KTVPanelPresenter", "setSoundEffect effectId:" + r5, new Object[0]);
        if (r5 >= 0) goto L5;
        return;
    L5:
        String r0 = getRoomId();
        if (r0 == null) goto L10;
        com.yy.mediaservice.room.a r1 = ((com.yy.mediaservice.x) ServiceManagerProxy.d().U(com.yy.mediaservice.x.class)).SE(r0, false);
        if (r1 == null) goto L10;
        r1.setSoundEffect(r5);
    L10:
        if (r5 != 0) goto L19;
        com.yy.hiyo.channel.cbase.context.c r6 = X0();
        if (r6 != null) goto L14;
        return;
    L14:
        if (r6.getChannel() != null) goto L16;
        return;
    L16:
        if (r6.getChannel().f3() == null) goto L22;
        r6.getChannel().f3().c6();
        return;
    L22:
        return;
    }

    static /* synthetic */ RecordCompleteDialog v(j r0, RecordCompleteDialog r1) {
        r0.A = r1;
        return r1;
    }

    static /* synthetic */ int v0(j r0, int r1) {
        r0.w = r1;
        return r1;
    }

    private static /* synthetic */ void v1(boolean r0, com.yy.hiyo.ktvtool.base.bean.b r1) {
        r1.e().e(!r0);
    }

    private void v2(String r9, String r10, KTVMusicInfo r11, KTVRoomSongInfo r12) {
        com.yy.hiyo.ktvtool.model.record.c.a.g(r10, new d(this, r9, r11, r12, r10));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033151").p("function_id", "send_post_but_click").p("post_pg_source", "12"));
        com.yy.hiyo.bbs.base.a.a.t("12", "");
    }

    static /* synthetic */ KTVMusicInfo w(j r0) {
        return r0.B;
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.module.radio.beauty.e w0(j r0) {
        return r0.l;
    }

    private /* synthetic */ void x1(com.yy.hiyo.ktvtool.base.bean.d r3) {
        this.m.M3(r3, t1());
    }

    private void x2(boolean r2, boolean r3, boolean r4, KTVRoomSongInfo r5) {
        b0 r0 = this.f;
        if (r0 == null) goto L6;
        r0.fe(r2, r3, r4, r5);
        return;
    }

    static /* synthetic */ void y(j r0, int r1) {
        r0.u2(r1);
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.module.radio.beauty.e y0(j r0, com.yy.hiyo.channel.cbase.module.radio.beauty.e r1) {
        r0.l = r1;
        return r1;
    }

    private /* synthetic */ Unit y1(Boolean r2) {
        if (this.f.getSingerSingingPanelView() == null) goto L7;
        if (this.f.getSingerSingingPanelView().getMIsShowing() == false) goto L7;
    L8:
        N1(!r2.booleanValue());
    L10:
        return Unit.a;
    L7:
        if (this.f.getSingerVideoPanelView().isShown() == false) goto L10;
        goto L8
    }

    static /* synthetic */ KTVMusicInfo z(j r0, KTVMusicInfo r1) {
        r0.B = r1;
        return r1;
    }

    public void A1(boolean r2) {
        com.yy.hiyo.ktvtool.base.callback.a r0 = this.M;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    public void A7() {
        if (k().h().a() == null) goto L6;
        k().h().a().r(0);
        k().h().a().G();
        return;
    }

    public void B1(KTVRoomSongInfo r5) {
        com.yy.base.featurelog.d.b("FTKTVPanel", "onClear", new Object[0]);
        KTVRoomData r1 = k().b().a().getCurrentKTVRoomData();
        if (p1.E(r5.getSongId()) == false) goto L10;
        b0 r6 = this.f;
        if (r6 == null) goto L7;
        r6.ie(O8(), r1.hasCloseKTVPolicy());
    L7:
        g0 r7 = this.D;
        if (r7 == null) goto L12;
        r7.l();
        return;
    L12:
        return;
    L10:
        x2(t1(), r1.hasSkipSongPolicy(), false, r5);
    }

    public void C1(@Nullable KTVRoomSongInfo r2) {
        if (this.D == null) goto L10;
        if (r2 != null) goto L6;
    L8:
        this.D.d();
        return;
    L6:
        if (p1.E(r2.getSongId()) == true) goto L8;
        this.D.e(r2);
        return;
    }

    void C2() {
        if (TextUtils.isEmpty(this.s) == true) goto L7;
        KTVRoomSongInfo r0 = this.t;
        if (r0 == null) goto L7;
        B2(this.s, r0);
        return;
    L7:
        StringBuilder r1 = new StringBuilder();
        r1.append(" mCurrentAudioPath is  ");
        r1.append(this.s);
        if (this.t != null) goto L10;
        boolean r2 = true;
    L11:
        r1.append(r2);
        com.yy.base.logger.m.l("KTVPanelPresenter", r1.toString(), new Object[0]);
        return;
    L10:
        r2 = false;
        goto L11
    }

    public void D2(long r5) {
        com.yy.hiyo.channel.cbase.context.c r1 = X0();
        if (r1 != null) goto L5;
        return;
    L5:
        if (n1(Long.valueOf(r5)) == true) goto L12;
        g0 r2 = this.D;
        if (r2 != null) goto L9;
    L11:
        ((ProfileCardPresenter) r1.getPresenter(ProfileCardPresenter.class)).Af(r5, OpenProfileFrom.FROM_OTHER);
    L14:
        if (r1.getChannel() != null) goto L16;
        return;
    L16:
        if (r1.getChannel().t3() == null) goto L21;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "ktv_profile_click").p("room_id", getRoomId()).p("user_role", r1.getChannel().t3().H1(com.yy.appbase.account.b.n()) + ""));
        return;
    L21:
        return;
    L9:
        if (r2.g(r5) == false) goto L11;
    L12:
        ((ProfileCardPresenter) r1.getPresenter(ProfileCardPresenter.class)).Bf(r5, true, OpenProfileFrom.FROM_SEAT);
        goto L14
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.j
    public void D3() {
        Y1();
    }

    @Override // com.yy.hiyo.ktvtool.base.common.g, com.yy.hiyo.channel.cbase.module.ktv.base.j
    public void D6() {
        super.D6();
        g0 r1 = this.D;
        if (r1 == null) goto L5;
        r1.h();
        this.D = null;
    L5:
        this.K.a();
        O0();
        b0 r2 = this.f;
        if (r2 == null) goto L8;
        r2.destroy();
        this.f = null;
    L8:
        YYFrameLayout r3 = this.d;
        if (r3 == null) goto L11;
        r3.removeAllViews();
    L11:
        this.d = null;
        com.yy.hiyo.channel.cbase.module.ktv.live.c r4 = this.g;
        if (r4 == null) goto L14;
        r4.destroy();
    L14:
        com.yy.hiyo.channel.cbase.module.ktv.live.e r5 = this.h;
        if (r5 == null) goto L17;
        r5.destroy();
    L17:
        com.yy.hiyo.channel.cbase.module.radio.beauty.e r6 = this.l;
        if (r6 == null) goto L20;
        r6.n1();
        this.l = null;
    L20:
        this.C.o(this.f985J);
        if (ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class) == null) goto L27;
        com.yy.hiyo.wallet.base.revenue.prop.e r0 = ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).qm(getRoomId());
        if (r0 == null) goto L27;
        if (this.E == null) goto L27;
        r0.I().b(this.E);
    L27:
        com.yy.hiyo.channel.cbase.e r7 = com.yy.hiyo.channel.cbase.e.b;
        r7.putInt("key_ktv_show_select_quality_config", 0);
        r7.putString("key_ktv_show_select_quality_string", null);
        M2();
    }

    public void G1() {
        g0 r0 = this.D;
        if (r0 == null) goto L6;
        r0.k();
        return;
    }

    public void H1(KTVRoomSongInfo r3) {
        com.yy.base.featurelog.d.b("FTKTVPanel", "onLoading", new Object[0]);
        if (this.f == null) goto L6;
        KTVRoomData r4 = k().b().a().getCurrentKTVRoomData();
        this.f.he(r4.hasCloseKTVPolicy());
        return;
    }

    public boolean I0() {
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Test) goto L5;
        return true;
    L5:
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.PERFORMANCE_CONFIG);
        if (r0 != null) goto L8;
    L10:
        return false;
    L8:
        if (r0.getBoolValue("ktv_composer_and_writer_show", false) == false) goto L10;
        return true;
    }

    public void I1(boolean r4, KTVRoomSongInfo r5) {
        com.yy.base.featurelog.d.b("FTKTVPanel", "onPause", new Object[0]);
        k().b().e().pause();
        b0 r0 = this.f;
        if (r0 == null) goto L5;
        r0.q4(true);
        E2(t1(), r5, s1());
    L5:
        if (r4 == false) goto L8;
        J2();
        return;
    }

    @Override // com.yy.hiyo.ktvtool.panel.c
    public void J0() {
        this.o = k().g().getRoomInfo().isOwnerOrMaster(com.yy.appbase.account.b.n());
        b0 r0 = new b0(this.d.getContext(), getRoomId());
        this.f = r0;
        r0.setPresenter2(this);
        this.f.De(this.y);
        this.d.removeAllViews();
        this.d.addView(this.f.getKtvPanelView());
        k().b().a().fetchKTVRoomOrderedSongList(null);
        this.K.d(k().b().a().getCurrentKTVRoomData().getCurrentSongInfo());
        this.K.d(k().b().a().getCurrentKTVRoomData());
        this.K.d(((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().W2(getRoomId()));
        H0();
    }

    public void J1(String r4) {
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_can_not_play_song), 0);
        if (k().b().a().getCurrentKTVRoomData() != null) goto L5;
        return;
    L5:
        if (k().b().a().getCurrentKTVRoomData().getCurrentSongInfo() == null) goto L11;
        String r0 = k().b().a().getCurrentKTVRoomData().getCurrentSongInfo().getResourceId();
        if (r0.equals(r4) == false) goto L12;
        k().b().a().terminateSong(r0, 1, null);
        return;
    L12:
        return;
    }

    public void J5() {
        com.yy.base.featurelog.d.b("FTKTVPanel", "clicked pause song", new Object[0]);
        if (t1() == false) goto L5;
        k().b().e().pause();
    L5:
        b0 r1 = this.f;
        if (r1 == null) goto L8;
        r1.q4(true);
    L8:
        KTVRoomData r2 = k().b().a().getCurrentKTVRoomData();
        if (r2 != null) goto L11;
        return;
    L11:
        KTVRoomSongInfo r3 = r2.getCurrentSongInfo();
        if (r3 != null) goto L14;
        return;
    L14:
        String r4 = r3.getSongId();
        com.yy.base.featurelog.d.b("FTKTVPanel", "clicked pause song id: %s", new Object[]{r4});
        if (p1.G(r4) == false) goto L18;
        k().b().a().pauseSong(r4, null);
        return;
    }

    public void K1(KTVRoomSongInfo r5) {
        com.yy.base.featurelog.d.b("FTKTVPanel", "onPrepare", new Object[0]);
        if (p1.E(r5.getSongId()) == false) goto L8;
        if (this.f == null) goto L14;
        KTVRoomData r6 = k().b().a().getCurrentKTVRoomData();
        this.f.ie(O8(), r6.hasCloseKTVPolicy());
        return;
    L14:
        return;
    L8:
        if (this.f == null) goto L10;
        KTVRoomData r1 = k().b().a().getCurrentKTVRoomData();
        x2(t1(), r1.hasSkipSongPolicy(), false, r5);
    L10:
        g0 r0 = this.D;
        if (r0 == null) goto L16;
        r0.o(r5);
        return;
    }

    public KTVRoomSongInfo Kb() {
        KTVRoomData r0 = k().b().a().getCurrentKTVRoomData();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getCurrentSongInfo();
    }

    public void L0() {
        if (X0() != null) goto L5;
        return;
    L5:
        if (X0().isDestroy() == true) goto L10;
        ((IKTVPluginPresenter) X0().getPresenter(IKTVPluginPresenter.class)).tf();
        return;
    }

    public void L1(KTVRoomSongInfo r5) {
        com.yy.base.featurelog.d.b("FTKTVPanel", "onResume", new Object[0]);
        k().b().e().resume();
        b0 r1 = this.f;
        if (r1 == null) goto L11;
        r1.q4(false);
        if (this.f.pd() == false) goto L7;
        E2(t1(), r5, s1());
        return;
    L7:
        String r0 = r5.getResourceId();
        if (p1.G(r0) == false) goto L13;
        k().b().d().queryMusic(r0, new a(this, r5));
        return;
    L13:
        return;
    }

    public void M1(boolean r2) {
        com.yy.hiyo.ktvtool.base.callback.a r0 = this.M;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    void O0() {
        k().b().c().unRegisterKTVDonwloadListener(this.I);
        k().b().e().registerKTVPanelUICallback(null);
        k().b().a().unRegisterTerminateSongNotify(this.z);
        k().b().a().unRegisterKtvGiftNotify(this.G);
        if (X0() == null) goto L6;
        X0().getChannel().D3().sf(null);
        return;
    }

    public void O1(KTVRoomSongInfo r4) {
        com.yy.base.featurelog.d.b("FTKTVPanel", "onStart", new Object[0]);
        g0 r0 = this.D;
        if (r0 == null) goto L5;
        r0.e(r4);
    L5:
        String r1 = r4.getResourceId();
        if (p1.G(r1) == false) goto L8;
        k().b().d().getMusicInfo(r1, new p(this, r4));
    L8:
        J2();
    }

    public boolean O8() {
        if (X0() != null) goto L7;
        return false;
    L7:
        return X0().getChannel().T2().Fa(com.yy.appbase.account.b.n());
    }

    public void P1(boolean r3) {
        int r0 = this.w;
        if (r0 != (-1)) goto L7;
        c2();
    L5:
        N1(r3);
        return;
    L7:
        if (r0 >= 2) goto L5;
        V1(true);
        if (r3 == true) goto L12;
        r3 = false;
        goto L5
    }

    public void P2(com.yy.hiyo.ktvtool.panel.a r2) {
        r2.a(this.C.f());
        com.yy.appbase.safelivedata.a<com.yy.hiyo.ktvtool.base.bean.b> r3 = this.C;
        r3.n(r3.f());
    }

    public void Q1() {
        com.yy.hiyo.ktvtool.report.a.i0(getRoomId());
    }

    public r R0() {
        return new r(this);
    }

    public void R1(boolean r7) {
        if (this.m != null) goto L5;
        KTVAudioSettingPanelView r0 = new KTVAudioSettingPanelView(getContext(), this.c);
        this.m = r0;
        r0.setBackgroundResource(R.drawable.shape_272735);
    L5:
        this.m.setOnSettingPanelListener(this.L);
        com.yy.hiyo.ktvtool.base.bean.d r1 = T0();
        if (r1 == null) goto L8;
    L10:
        this.m.M3(r1, t1());
        this.m.H3(r7, t1(), d0());
        com.yy.hiyo.channel.cbase.channelhiido.a.a.s0();
        return;
    L8:
        if (Kb() == null) goto L10;
        ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().c(getRoomId(), Kb().getUid(), new com.yy.hiyo.ktvtool.panel.e(this));
        goto L10
    }

    public void R2(@Nullable Point r2) {
        g0 r0 = this.D;
        if (r0 == null) goto L6;
        r0.q(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.base.j
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.module.ktv.base.c Rc() {
        return R0();
    }

    public com.yy.hiyo.ktvtool.base.bean.b S0() {
        return this.C.f();
    }

    public com.yy.hiyo.ktvtool.base.bean.d T0() {
        KTVRoomSongInfo r0 = Kb();
        if (r0 != null) goto L5;
        return null;
    L5:
        return ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().a(getRoomId(), r0.getUid());
    }

    public void T1() {
        KTVRoomSongInfo r0 = Kb();
        if (r0 == null) goto L5;
        long r1 = r0.getUid();
    L6:
        ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class)).Fo(r1);
        return;
    L5:
        r1 = 0;
        goto L6
    }

    @Nullable
    public com.yy.hiyo.ktvtool.base.bean.e U0() {
        KTVRoomSongInfo r0 = Kb();
        if (r0 != null) goto L5;
        return null;
    L5:
        if (TextUtils.isEmpty(r0.getSongId()) == false) goto L7;
        return null;
    L7:
        return ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().f(getRoomId(), r0.getUid(), r0.getSongId());
    }

    public void U1(boolean r3) {
        this.r = r3;
        com.yy.hiyo.channel.cbase.module.common.e r0 = com.yy.hiyo.channel.cbase.module.common.e.a;
        if (r3 == false) goto L5;
        SwitchAVModeReq.AVMode r1 = SwitchAVModeReq.AVMode.AVMode_Video;
    L6:
        r0.b(r1);
        if (r3 == true) goto L9;
        com.yy.hiyo.channel.cbase.module.ktv.live.c r4 = this.g;
        if (r4 == null) goto L14;
        r4.nd(true);
    L14:
        com.yy.hiyo.ktvtool.report.a.c0(d7(), t1(), O8());
    L15:
        com.yy.hiyo.channel.cbase.utils.preference.a.e(this.r);
        b2(2);
        return;
    L9:
        if ((this.d.getContext() instanceof Activity) == false) goto L15;
        com.yy.appbase.permission.helper.e.D((Activity) this.d.getContext(), new b(this));
        goto L15
    L5:
        r1 = SwitchAVModeReq.AVMode.AVMode_Audio;
        goto L6
    }

    public void V0(com.yy.base.callback.a<PackageGiftInfo> r3) {
        if (ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class) != null) goto L5;
    L9:
        ((com.yy.hiyo.channel.gift.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.gift.b.class)).TC(r3);
        return;
    L5:
        if (this.E != null) goto L9;
        com.yy.hiyo.wallet.base.revenue.prop.e r0 = ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).qm(getRoomId());
        if (r0 == null) goto L9;
        this.E = new m(this);
        r0.I().c(this.E);
        goto L9
    }

    public void V1(boolean r4) {
        if (this.j != null) goto L6;
        com.yy.hiyo.ktvtool.beauty.b r0 = new com.yy.hiyo.ktvtool.beauty.b(getContext(), this.c);
        this.j = r0;
        r0.setOnCheckedChangeListener(new com.yy.hiyo.ktvtool.panel.i(this));
    L6:
        if (this.k != null) goto L9;
        this.k = new com.yy.hiyo.channel.cbase.module.radio.beauty.j();
    L9:
        if (this.l != null) goto L11;
        this.l = new com.yy.hiyo.channel.cbase.module.radio.beauty.e(this.w, new n(this));
    L11:
        this.k.d(this.j);
        this.l.o1(this.j);
        this.j.Q3(r4);
    }

    public void Va() {
        com.yy.base.featurelog.d.b("FTKTVPanel", "clicked resume song", new Object[0]);
        if (t1() == false) goto L5;
        k().b().e().resume();
    L5:
        b0 r1 = this.f;
        if (r1 == null) goto L8;
        r1.q4(false);
    L8:
        KTVRoomData r2 = k().b().a().getCurrentKTVRoomData();
        if (r2 != null) goto L11;
        return;
    L11:
        KTVRoomSongInfo r3 = r2.getCurrentSongInfo();
        if (r3 != null) goto L14;
        return;
    L14:
        String r4 = r3.getSongId();
        com.yy.base.featurelog.d.b("FTKTVPanel", "clicked resume song id: %s", new Object[]{r4});
        if (p1.G(r4) == false) goto L18;
        k().b().a().startSong(r4, null);
        return;
    }

    public void W1() {
        com.yy.base.featurelog.d.b("FTKTVPanel", "clicked sing and play song", new Object[0]);
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        com.yy.base.featurelog.d.b("FTKTVPanel", "network unavailable", new Object[0]);
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        return;
    L6:
        KTVRoomData r1 = k().b().a().getCurrentKTVRoomData();
        if (r1 != null) goto L10;
        com.yy.base.featurelog.d.a("FTKTVPlayer", "play song currentKTVRoomData is null.", new Object[0]);
        return;
    L10:
        KTVRoomSongInfo r3 = r1.getCurrentSongInfo();
        if (r3 != null) goto L14;
        com.yy.base.featurelog.d.a("FTKTVPlayer", "play song currentSongInfo is null.", new Object[0]);
        return;
    L14:
        String r4 = r3.getResourceId();
        if (p1.E(r4) == false) goto L18;
        com.yy.base.featurelog.d.a("FTKTVPlayer", "play song resourceId is null.", new Object[0]);
        return;
    L18:
        this.p = r4;
        x2(t1(), r1.hasSkipSongPolicy(), true, r3);
        if (t1() == true) goto L21;
    L25:
        H2();
        b2(1);
        I2(r4);
        return;
    L21:
        if (com.yy.hiyo.channel.cbase.utils.preference.a.c() == false) goto L25;
        if (k().b().b().getNeedRecordSong() == false) goto L25;
        com.yy.hiyo.channel.cbase.utils.preference.a.e(false);
        goto L25
    }

    @Override // com.yy.hiyo.ktvtool.panel.c
    public void W6(com.yy.hiyo.ktvtool.base.callback.f r1) {
        this.i = r1;
    }

    public Drawable Z0() {
        if (k().b() != null) goto L5;
        return null;
    L5:
        if (k().b().getContext() == null) goto L12;
        com.yy.hiyo.channel.cbase.context.c r0 = X0();
        if (r0 != null) goto L9;
        return null;
    L9:
        return ((ThemePresenter) r0.getPresenter(ThemePresenter.class)).kf();
    L12:
        return null;
    }

    @Override // com.yy.hiyo.ktvtool.base.callback.c
    public void a() {
        com.yy.hiyo.ktvtool.report.a.o("5");
        if (this.g == null) goto L8;
        if (t1() == false) goto L8;
        this.g.h2(false);
    L8:
        if (this.h != null) goto L10;
    L12:
        k().b().b().stopRecord();
        return;
    L10:
        if (t1() == true) goto L12;
        this.h.d();
        goto L12
    }

    public com.yy.hiyo.ktvtool.panel.d a1() {
        return this.f;
    }

    public void b() {
        com.yy.hiyo.ktvtool.base.callback.a r0 = this.M;
        if (r0 == null) goto L5;
        r0.b();
    L5:
        N0();
    }

    @Override // com.yy.hiyo.ktvtool.panel.c
    public void b0() {
        com.yy.hiyo.channel.cbase.module.radio.beauty.e r0 = this.l;
        if (r0 == null) goto L6;
        r0.b0();
        return;
    }

    public void b2(int r3) {
        String r0 = com.yy.hiyo.ktvtool.report.a.a;
        if (this.r == true) goto L6;
        r0 = com.yy.hiyo.ktvtool.report.a.b;
    L6:
        if (r3 != 1) goto L9;
        com.yy.hiyo.ktvtool.report.a.C(this.p, r0);
        return;
    L9:
        if (r3 == 2) goto L11;
        return;
    L11:
        if (this.q.equals(this.p) == true) goto L16;
        com.yy.hiyo.ktvtool.report.a.A(this.p, r0);
        this.q = this.p;
        return;
    }

    public void cancelRecord() {
        k().b().b().cancelRecord();
    }

    @Override // com.yy.hiyo.ktvtool.base.callback.c
    public void d() {
        com.yy.hiyo.ktvtool.panel.utils.a.a(this.p, 2);
        com.yy.hiyo.ktvtool.base.inter.record.a r0 = k().b().b();
        if (r0.hasRecordPermission() == true) goto L5;
    L11:
        b0 r1 = this.f;
        if (r1 != null) goto L14;
        return;
    L14:
        if (r1.getSingerSingingPanelView() == null) goto L21;
        KTVSingerSingingPanelView r2 = this.f.getSingerSingingPanelView();
        boolean r3 = false;
    L16:
        r2.C3(r3);
        return;
    L21:
        return;
    L5:
        if (r0.getNeedRecordSong() == false) goto L11;
        f2();
        r0.startRecord();
        b0 r4 = this.f;
        if (r4 != null) goto L9;
        return;
    L9:
        if (r4.getSingerSingingPanelView() == null) goto L19;
        r2 = this.f.getSingerSingingPanelView();
        r3 = true;
        goto L16
    }

    public boolean d0() {
        if (k().b().a().getCurrentKTVRoomData().getCurrentSongInfo().getStatus() != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean d7() {
        RoomInfo r0 = k().g().getRoomInfo();
        if (r0.isGroupParty() == false) goto L12;
        if (0 == r0.getShowUid()) goto L12;
        if (com.yy.appbase.account.b.n() != r0.getShowUid()) goto L9;
        return true;
    L9:
        return false;
    L12:
        return s1();
    }

    @Override // com.yy.hiyo.ktvtool.base.inter.record.a.InterfaceC1983a
    public void e(@NotNull String r2, @NonNull KTVRoomSongInfo r3) {
        YYFrameLayout r0 = this.d;
        if (r0 != null) goto L5;
    L9:
        com.yy.base.logger.m.l("KTVPanelPresenter", "recordComplete container null", new Object[0]);
        return;
    L5:
        if (r0.getContext() == null) goto L9;
        this.s = r2;
        this.t = r3;
        B2(r2, r3);
    }

    @Override // com.yy.hiyo.ktvtool.base.callback.c
    public void f() {
        com.yy.hiyo.ktvtool.panel.utils.a.a(this.p, 0);
    }

    public boolean f1() {
        return k().b().b().hasRecordPermission();
    }

    @Override // com.yy.hiyo.ktvtool.base.callback.c
    public void g() {
        com.yy.base.featurelog.d.a("FTKTVPanel", "play song resource id: %s failed.", new Object[]{this.p});
        com.yy.hiyo.ktvtool.panel.utils.a.a(this.p, 1);
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_can_not_play_song), 0);
    }

    public String getRoomId() {
        return k().g().getRoomId();
    }

    @Override // com.yy.hiyo.ktvtool.panel.c
    public List<View> getScrollViews() {
        return a1().getScrollViews();
    }

    @Override // com.yy.hiyo.ktvtool.panel.c
    @Nullable
    public View getSongLibView() {
        b0 r0 = this.f;
        if (r0 != null) goto L6;
        return null;
    L6:
        if (r0.getSongLibView().getVisibility() == 0) goto L8;
        return null;
    L8:
        return this.f.getSongLibView();
    }

    public boolean h1() {
        return k().b().b().getNeedRecordSong();
    }

    @Override // com.yy.hiyo.ktvtool.base.callback.b
    public void i(int r2, int r3) {
        b0 r0 = this.f;
        if (r0 == null) goto L6;
        r0.Be(r2, r3);
        return;
    }

    void i1(boolean r3) {
        KTVAudioSettingPanelView r0 = this.m;
        if (r0 == null) goto L6;
        r0.C3(r3, o3());
        return;
    }

    void i2() {
        String r0 = this.s;
        if (r0 != null) goto L6;
        com.yy.base.logger.m.d("KTVPanelPresenter", "saveBtnClick mCurrentAudioPath is null ", new Object[0]);
        return;
    L6:
        List<String> r3 = this.u;
        if (r3 != null) goto L9;
    L12:
        com.yy.hiyo.ktvtool.model.record.l.a.h(this.s, new e(this));
        return;
    L9:
        if (r3.contains(r0) == false) goto L12;
        ToastUtils.l(com.yy.base.g.b, R.string.saving);
        com.yy.base.logger.m.l("KTVPanelPresenter", "current audio file saving", new Object[0]);
    }

    @Override // com.yy.hiyo.ktvtool.panel.c
    public void i5(String r2, com.yy.hiyo.ktvtool.panel.b r3) {
        b0 r0 = this.f;
        if (r0 == null) goto L6;
        r0.i5(r2, r3);
        return;
    }

    public void i7() {
        k().h().b().N();
    }

    public void j1() {
        com.yy.hiyo.ktvtool.beauty.b r0 = this.j;
        if (r0 == null) goto L6;
        r0.K3();
        return;
    }

    public void j2(KTVRoomSongInfo r7, GiftItemInfo r8) {
        if (k().b() != null) goto L5;
        return;
    L5:
        if (k().b().getContext() == null) goto L16;
        com.yy.hiyo.channel.cbase.context.c r0 = X0();
        if (r0 == null) goto L17;
        if (r7 != null) goto L10;
        r7 = Kb();
    L10:
        if (r7 != null) goto L12;
        return;
    L12:
        if (r7.getUid() == 0) goto L19;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r1 = new com.yy.hiyo.wallet.base.revenue.gift.param.b();
        r1.n(((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r7.getUid(), null));
        ArrayList r9 = new ArrayList();
        r9.add(r1);
        com.yy.hiyo.wallet.base.revenue.prop.bean.e r2 = new com.yy.hiyo.wallet.base.revenue.prop.bean.e(r9, r8, 17, 1);
        ((IRevenueToolsModulePresenter) r0.getPresenter(IRevenueToolsModulePresenter.class)).Df(r2);
        RoomTrack.INSTANCE.onKtvQuickGiftClick(r8.getPropsId());
        return;
    L19:
        return;
    L17:
        return;
    }

    public void l2(GiftItemInfo r2) {
        j2(null, r2);
    }

    public boolean n1(Long r4) {
        return X0().getChannel().T2().Fa(r4.longValue());
    }

    public boolean o3() {
        if (k().b().a().getCurrentKTVRoomData().getCurrentSongInfo().getStatus() == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public void o6() {
        com.yy.base.featurelog.d.b("FTKTVPanel", "click skip song", new Object[0]);
        KTVRoomData r1 = k().b().a().getCurrentKTVRoomData();
        if (r1 != null) goto L5;
        return;
    L5:
        KTVRoomSongInfo r2 = r1.getCurrentSongInfo();
        String r3 = r2.getSongId();
        com.yy.base.featurelog.d.b("FTKTVPlayer", "skipSong song id: %s", new Object[]{r3});
        if (p1.G(r3) == false) goto L8;
        k().b().a().terminateSong(r3, 1, null);
    L8:
        d1(r2.getUid());
    }

    @Override // com.yy.hiyo.ktvtool.base.callback.b
    public void onAudioPlaySpectrumData(byte[] r1) {
    }

    @KvoMethodAnnotation(name = "kvo_levelDown", sourceClass = KTVPopularityData.class, thread = 1)
    public void onDemotionNotify(com.yy.base.event.kvo.b r6) {
        if ((r6.o() instanceof Integer) == true) goto L5;
        return;
    L5:
        if (((Integer) r6.o()).intValue() > 0) goto L7;
        return;
    L7:
        if (getContext() != null) goto L9;
        return;
    L9:
        if (this.c == null) goto L19;
        KTVPopularityData r7 = ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().W2(getRoomId());
        if (r7.getNotifyLevelInfo() != null) goto L13;
        return;
    L13:
        if (r7.getNotifyLevelInfo().uid.longValue() != com.yy.appbase.account.b.n()) goto L21;
        com.yy.hiyo.ktvtool.level.popularity.demotion.c r0 = new com.yy.hiyo.ktvtool.level.popularity.demotion.c(getContext(), this.c, getRoomId());
        r0.g0(r7.getLastLevelInfo().get(Long.valueOf(com.yy.appbase.account.b.n())), r7.getLevelInfo().get(Long.valueOf(com.yy.appbase.account.b.n())));
        this.c.xc(r0, true);
        return;
    L21:
        return;
    }

    @KvoMethodAnnotation(name = "mPolicy", sourceClass = KTVRoomData.class, thread = 1)
    public void onPolicyChanged(com.yy.base.event.kvo.b r2) {
        K0(KTVRoomData.getSelectSongPolicy(((Integer) r2.p()).intValue()), KTVRoomData.getSelectSongPolicy(((Integer) r2.o()).intValue()));
    }

    @KvoMethodAnnotation(name = "kvo_popLevelInfo", sourceClass = KTVPopularityData.class, thread = 1)
    public void onRoomLevelInfoChanged(com.yy.base.event.kvo.b r6) {
        if ((r6.o() instanceof PopLevelInfo) == false) goto L16;
        PopLevelInfo r7 = (PopLevelInfo) r6.o();
        KTVRoomSongInfo r0 = Kb();
        if (r0 != null) goto L7;
        return;
    L7:
        if (r7.uid.longValue() != r0.getUid()) goto L18;
        PopLevelAwardConfig r8 = ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().h(r7.level.intValue());
        if (r8 == null) goto L11;
        String r9 = r8.record_url;
    L12:
        this.y = r9;
        b0 r10 = this.f;
        if (r10 == null) goto L19;
        r10.De(this.y);
        return;
    L19:
        return;
    L11:
        r9 = null;
        goto L12
    L18:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_roomPopStageInfo", sourceClass = KTVPopularityData.class, thread = 1)
    public void onRoomStageInfoChanged(com.yy.base.event.kvo.b r6) {
        if ((r6.o() instanceof RoomPopStageInfo) == false) goto L14;
        RoomPopStageInfo r7 = (RoomPopStageInfo) r6.o();
        KTVRoomSongInfo r0 = Kb();
        if (r0 != null) goto L7;
        return;
    L7:
        if (r7.uid.longValue() == r0.getUid()) goto L9;
        return;
    L9:
        if (TextUtils.isEmpty(r0.getSongId()) == true) goto L17;
        b0 r8 = this.f;
        if (r8 == null) goto L18;
        r8.Ee(((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().f(getRoomId(), r0.getUid(), r0.getSongId()));
        return;
    L18:
        return;
    L17:
        return;
    }

    @KvoMethodAnnotation(name = "status", sourceClass = KTVRoomSongInfo.class)
    public void onSongStatusChanged(com.yy.base.event.kvo.b r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        int r0 = ((Integer) r10.p()).intValue();
        int r1 = ((Integer) r10.o()).intValue();
        boolean r5 = false;
        com.yy.base.featurelog.d.b("FTKTVPanel", "old value: %s,new value: %s", new Object[]{Integer.valueOf(r0), Integer.valueOf(r1)});
        if (r1 != (-2)) goto L7;
        this.p = "";
        H1((KTVRoomSongInfo) r10.t());
    L26:
        if (r1 == 3) goto L28;
        if (r1 == (-1)) goto L28;
        return;
    L28:
        this.p = "";
        e1();
        return;
    L7:
        if (r1 != (-1)) goto L9;
        B1((KTVRoomSongInfo) r10.t());
        goto L26
    L9:
        if (r1 != 0) goto L11;
        K1((KTVRoomSongInfo) r10.t());
        goto L26
    L11:
        if (r0 == (-2)) goto L15;
        if (r0 == (-1)) goto L15;
        if (r0 == 0) goto L15;
        if (r0 == 3) goto L15;
    L17:
        if (r0 == 2) goto L19;
        if (r0 == 1) goto L19;
    L21:
        if (r1 != 2) goto L26;
        if (r0 == (-2)) goto L24;
        if (r0 == (-1)) goto L24;
    L25:
        I1(r5, (KTVRoomSongInfo) r10.t());
    L24:
        r5 = true;
    L19:
        if (r1 != 1) goto L21;
        L1((KTVRoomSongInfo) r10.t());
    L15:
        if (r1 != 1) goto L17;
        O1((KTVRoomSongInfo) r10.t());
        goto L26
    }

    public boolean p1() {
        if (TextUtils.isEmpty(this.s) == false) goto L5;
    L7:
        return false;
    L5:
        if (this.t == null) goto L7;
        return true;
    }

    public boolean q1() {
        return k().b().b().isRecording();
    }

    public void r2(boolean r2) {
        k().b().b().setNeedRecordSong(r2);
    }

    public boolean s1() {
        return this.o;
    }

    public boolean t1() {
        return k().b().a().getCurrentKTVRoomData().getCurrentSongInfo().isSinger();
    }
}
