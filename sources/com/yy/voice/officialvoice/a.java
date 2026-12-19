package com.yy.voice.officialvoice;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.framework.core.v;
import com.yy.hiyo.record.base.AudioPlayInfo;
import com.yy.hiyo.record.base.AudioRecordInfo;
import com.yy.hiyo.record.base.AudioUploadInfo;
import com.yy.hiyo.voice.base.offlinevoice.VoiceChatInfo;
import com.yy.hiyo.voice.base.offlinevoice.VoicePlayState;
import com.yy.hiyo.voice.base.offlinevoice.VoiceScene;
import com.yy.mediaservice.x;
import com.yy.voice.officialvoice.record.l;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class a implements com.yy.hiyo.voice.base.offlinevoice.e, com.yy.voice.officialvoice.record.a, com.yy.voice.officialvoice.record.b {
    private final String a;
    private com.yy.voice.officialvoice.record.g b;
    private AudioRecordInfo c;
    private AudioPlayInfo d;
    private VoiceChatInfo e;
    private Context f;
    private com.yy.hiyo.voice.base.offlinevoice.b g;
    private final com.yy.hiyo.voice.base.offlinevoice.a h;
    private final Map<String, com.yy.hiyo.voice.base.offlinevoice.d> i;
    private final com.yy.base.taskexecutor.j j;
    private final com.yy.base.event.kvo.helper.a k;

    /* JADX INFO: renamed from: com.yy.voice.officialvoice.a$a, reason: collision with other inner class name */
    class C2716a implements com.yy.hiyo.voice.base.offlinevoice.c {
        final /* synthetic */ AudioRecordInfo a;
        final /* synthetic */ a b;

        C2716a(a r1, AudioRecordInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.voice.base.offlinevoice.c
        public void a() {
            m.d("VoiceChatHandler", "send msg fail", new Object[0]);
        }

        @Override // com.yy.hiyo.voice.base.offlinevoice.c
        public void onSuccess() {
            m.l("VoiceChatHandler", "send msg success", new Object[0]);
            if (a.w(this.b) == null) goto L6;
            a.w(this.b).u1(this.a.getTotalTime());
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            VoiceChatInfo r0 = a.s(this.a);
            a.t(this.a, null);
            AudioPlayInfo r1 = a.u(this.a);
            a.v(this.a, null);
            if (r0 == null) goto L11;
            if (r1 != null) goto L6;
            return;
        L6:
            if (TextUtils.equals(r0.getUrl(), r1.getRecordUrl()) == false) goto L8;
        L9:
            ((com.yy.hiyo.record.base.b) ServiceManagerProxy.d().U(com.yy.hiyo.record.base.b.class)).XM(r1);
            a.r(this.a).b(AudioPlayInfo.class.getName());
            r0.setValue("state", VoicePlayState.STOP);
            r0.setProgress(0);
            r0.setProgressRate(0.0f);
            return;
        L8:
            if (TextUtils.equals(r0.getUrl(), r1.getRecordId()) == true) goto L9;
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.m(this.a) == null) goto L6;
            Rect r0 = this.a.getRecordIconRect();
            int r1 = r0.bottom - r0.top;
            a.m(this.a).setBarHeight(r1);
            return;
        }
    }

    class d implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ a a;

        d(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NonNull String[] r1) {
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r1) {
        }
    }

    class e implements Runnable {
        final /* synthetic */ a a;

        e(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.o(this.a, ((com.yy.hiyo.record.base.b) ServiceManagerProxy.d().U(com.yy.hiyo.record.base.b.class)).zG("voicechat", a.p(this.a), 60000));
            if (a.n(this.a) == null) goto L6;
            com.yy.base.event.kvo.helper.a r0 = a.r(this.a);
            a r1 = this.a;
            r0.e(a.q(r1, a.n(r1)), a.n(this.a));
            return;
        L6:
            if (a.m(this.a) == null) goto L8;
            a.m(this.a).Ec();
        L8:
            m.d("VoiceChatHandler", "startRecord recordingInfo is null", new Object[0]);
        }
    }

    class f implements Runnable {
        final /* synthetic */ AudioRecordInfo a;
        final /* synthetic */ a b;

        f(a r1, AudioRecordInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.yy.hiyo.record.base.b) ServiceManagerProxy.d().U(com.yy.hiyo.record.base.b.class)).QH(this.a);
        }
    }

    class g implements Runnable {
        final /* synthetic */ AudioRecordInfo a;
        final /* synthetic */ a b;

        g(a r1, AudioRecordInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.yy.hiyo.record.base.b) ServiceManagerProxy.d().U(com.yy.hiyo.record.base.b.class)).VN(this.a, true);
        }
    }

    class h implements Runnable {
        final /* synthetic */ VoiceChatInfo a;
        final /* synthetic */ String b;
        final /* synthetic */ a c;

        h(a r1, VoiceChatInfo r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.t(this.c, this.a);
            a.s(this.c).setValue("state", VoicePlayState.LOADING);
            a.v(this.c, ((com.yy.hiyo.record.base.b) ServiceManagerProxy.d().U(com.yy.hiyo.record.base.b.class)).e0(this.b));
            a.u(this.c).progressInterval = 50;
            a.r(this.c).d(a.u(this.c));
        }
    }

    class i implements Runnable {
        final /* synthetic */ a a;

        i(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.w(this.a).onStart();
        }
    }

    class j implements Runnable {
        final /* synthetic */ VoiceChatInfo a;
        final /* synthetic */ a b;

        /* JADX INFO: renamed from: com.yy.voice.officialvoice.a$j$a, reason: collision with other inner class name */
        class RunnableC2717a implements Runnable {
            final /* synthetic */ j a;

            RunnableC2717a(j r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.w(this.a.b).onPause();
            }
        }

        j(a r1, VoiceChatInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AudioPlayInfo r0 = a.u(this.b);
            VoiceChatInfo r1 = a.s(this.b);
            if (r0 == null) goto L11;
            if (r1 != null) goto L6;
            return;
        L6:
            if (TextUtils.equals(r1.getUrl(), this.a.getUrl()) == false) goto L13;
            ((com.yy.hiyo.record.base.b) ServiceManagerProxy.d().U(com.yy.hiyo.record.base.b.class)).oh(r0);
            r1.setValue("state", VoicePlayState.PAUSE);
            if (a.w(this.b) == null) goto L14;
            u.W(new RunnableC2717a(this));
            return;
        L14:
            return;
        L13:
            return;
        }
    }

    class k implements Runnable {
        final /* synthetic */ VoiceChatInfo a;
        final /* synthetic */ a b;

        /* JADX INFO: renamed from: com.yy.voice.officialvoice.a$k$a, reason: collision with other inner class name */
        class RunnableC2718a implements Runnable {
            final /* synthetic */ k a;

            RunnableC2718a(k r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.w(this.a.b).onStart();
            }
        }

        k(a r1, VoiceChatInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AudioPlayInfo r0 = a.u(this.b);
            VoiceChatInfo r1 = a.s(this.b);
            if (r0 == null) goto L11;
            if (r1 != null) goto L6;
            return;
        L6:
            if (TextUtils.equals(r1.getUrl(), this.a.getUrl()) == false) goto L13;
            ((com.yy.hiyo.record.base.b) ServiceManagerProxy.d().U(com.yy.hiyo.record.base.b.class)).Er(r0);
            r1.setValue("state", VoicePlayState.PLAYING);
            if (a.w(this.b) == null) goto L14;
            u.W(new RunnableC2718a(this));
            return;
        L14:
            return;
        L13:
            return;
        }
    }

    public a(String r4, com.yy.hiyo.voice.base.offlinevoice.a r5) {
        this.i = new HashMap();
        this.j = u.k();
        this.k = new com.yy.base.event.kvo.helper.a(this);
        m.l("VoiceChatHandler", "new VoiceChatHandler roomId: %s", new Object[]{r4});
        this.a = r4;
        this.h = r5;
    }

    private void A(@NotNull VoiceChatInfo r5) {
        this.j.execute(new j(this, r5), 0);
    }

    private void B(@NotNull VoiceChatInfo r5) {
        this.j.execute(new k(this, r5), 0);
    }

    private void C(VoiceChatInfo r6) {
        VoiceChatInfo r0 = this.e;
        String r1 = r6.getUrl();
        if (r0 == null) goto L7;
        if (r0 == r6) goto L7;
        D();
    L7:
        if (TextUtils.isEmpty(r1) == true) goto L12;
        this.j.execute(new h(this, r6, r1), 0);
        if (this.g == null) goto L13;
        u.W(new i(this));
        return;
    L13:
        return;
    }

    private void D() {
        this.j.execute(new b(this), 0);
    }

    private void E(AudioRecordInfo r4) {
        m.l("VoiceChatHandler", "unbindRecord info: %s, recordingInfo: %s", new Object[]{r4, this.c});
        if (r4 == null) goto L8;
        this.k.b(z(r4));
        if (this.c != r4) goto L9;
        this.c = null;
        return;
    L9:
        return;
    }

    static /* synthetic */ com.yy.voice.officialvoice.record.g m(a r0) {
        return r0.b;
    }

    static /* synthetic */ AudioRecordInfo n(a r0) {
        return r0.c;
    }

    static /* synthetic */ AudioRecordInfo o(a r0, AudioRecordInfo r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ String p(a r0) {
        return r0.a;
    }

    static /* synthetic */ String q(a r0, Object r1) {
        return r0.z(r1);
    }

    static /* synthetic */ com.yy.base.event.kvo.helper.a r(a r0) {
        return r0.k;
    }

    static /* synthetic */ VoiceChatInfo s(a r0) {
        return r0.e;
    }

    static /* synthetic */ VoiceChatInfo t(a r0, VoiceChatInfo r1) {
        r0.e = r1;
        return r1;
    }

    static /* synthetic */ AudioPlayInfo u(a r0) {
        return r0.d;
    }

    static /* synthetic */ AudioPlayInfo v(a r0, AudioPlayInfo r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.voice.base.offlinevoice.b w(a r0) {
        return r0.g;
    }

    private void x(String r2, AudioUploadInfo r3) {
        if (TextUtils.isEmpty(r2) == true) goto L7;
        if (r3 == null) goto L8;
        this.k.e(z(r3), r3);
        return;
    L8:
        return;
    }

    private void y(boolean r2) {
        com.yy.hiyo.voice.base.offlinevoice.b r0 = this.g;
        if (r0 == null) goto L5;
        r0.onFinish();
    L5:
        if (r2 == false) goto L10;
        com.yy.voice.officialvoice.record.g r3 = this.b;
        if (r3 == null) goto L11;
        r3.Ec();
        return;
    L11:
        return;
    }

    private String z(Object r3) {
        return r3.getClass().getName() + r3.hashCode();
    }

    @Override // com.yy.voice.officialvoice.record.a
    public void E2() {
        AudioRecordInfo r0 = this.c;
        if (r0 == null) goto L6;
        this.j.execute(new g(this, r0), 0);
        return;
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.e
    @NonNull
    public View a(@NonNull Context r2) {
        return new com.yy.voice.officialvoice.record.j(r2, this);
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.e
    public void b(boolean r2, boolean r3, @NotNull String r4) {
        com.yy.voice.officialvoice.record.g r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.Jc(r3, r4);
        if (r2 == false) goto L8;
        com.yy.voice.officialvoice.record.g r5 = this.b;
        int r6 = 0;
    L9:
        r5.setVisibility(r6);
        return;
    L8:
        r5 = this.b;
        r6 = 8;
        goto L9
    }

    @Override // com.yy.voice.officialvoice.record.a
    public void c(boolean r6) {
        AudioRecordInfo r0 = this.c;
        if (r0 == null) goto L5;
        this.j.execute(new f(this, r0), 0);
        y(r6);
        E(r0);
    L5:
        com.yy.hiyo.voice.base.offlinevoice.b r7 = this.g;
        if (r7 == null) goto L9;
        r7.Ha();
        return;
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.e
    @NotNull
    public View d(Context r2, VoiceScene r3) {
        if (this.b != null) goto L6;
        this.f = r2;
        com.yy.voice.officialvoice.record.g r4 = new com.yy.voice.officialvoice.record.g(this.f, r3);
        this.b = r4;
        r4.setViewCallback(this);
    L6:
        if ((this.b.getParent() instanceof ViewGroup) == false) goto L8;
        ((ViewGroup) this.b.getParent()).removeView(this.b);
    L8:
        this.b.post(new c(this));
        return this.b;
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.e
    public void destroy() {
        m.l("VoiceChatHandler", "destroy roomId: %s", new Object[]{this.a});
        c(true);
        D();
        this.b = null;
    }

    @Override // com.yy.voice.officialvoice.record.a
    public boolean e() {
        return false;
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.e
    public void f(@NotNull String r2) {
        VoiceChatInfo r0 = this.e;
        if (r0 != null) goto L5;
        return;
    L5:
        if (p1.k(r0.getUrl(), r2) == false) goto L9;
        D();
        return;
    }

    @Override // com.yy.voice.officialvoice.record.a
    public boolean g() {
        com.yy.mediaservice.room.a r0 = ((x) ServiceManagerProxy.d().U(x.class)).Ji();
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.R(1);
    }

    @Override // com.yy.voice.officialvoice.record.a
    @NotNull
    public Rect getRecordIconRect() {
        return this.h.getRecordIconRect();
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.e
    public void h(@NotNull com.yy.hiyo.voice.base.offlinevoice.b r1) {
        this.g = r1;
    }

    @Override // com.yy.voice.officialvoice.record.b
    public void i(@NotNull VoiceChatInfo r3) {
        if (g() == false) goto L7;
        ToastUtils.m(com.yy.base.g.b, R.string.short_tips_can_not_play, 0);
        return;
    L7:
        if (this.e != r3) goto L22;
        AudioPlayInfo r0 = this.d;
        if (r0 != null) goto L11;
    L16:
        AudioPlayInfo r1 = this.d;
        if (r1 == null) goto L22;
        if (r1.getState() != AudioPlayInfo.State.PAUSE) goto L22;
        B(r3);
        return;
    L11:
        if (r0.getState() != AudioPlayInfo.State.START) goto L13;
    L14:
        A(r3);
        return;
    L13:
        if (this.d.getState() != AudioPlayInfo.State.RESUME) goto L16;
    L22:
        C(r3);
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.e
    @NotNull
    public View j(Context r2, boolean r3) {
        return new l(r2, r3, this);
    }

    @Override // com.yy.voice.officialvoice.record.a
    public boolean k() {
        Object r0 = v.r().i(com.yy.appbase.a.d.k);
        if ((r0 instanceof Boolean) == false) goto L9;
        if (((Boolean) r0).booleanValue() == false) goto L9;
        ToastUtils.m(com.yy.base.g.b, R.string.tips_playing_music_can_not_record, 0);
        return false;
    L9:
        if (this.h.k7() == true) goto L11;
        return false;
    L11:
        if (g() == true) goto L15;
        return true;
    L15:
        return false;
    }

    @Override // com.yy.voice.officialvoice.record.b
    @Nullable
    public VoiceChatInfo l() {
        return this.e;
    }

    @KvoMethodAnnotation(name = CrashHianalyticsData.TIME, sourceClass = AudioPlayInfo.class, thread = 1)
    public void onAudioPlayProgress(com.yy.base.event.kvo.b r8) {
        AudioPlayInfo r9 = (AudioPlayInfo) r8.t();
        AudioPlayInfo.State r0 = r9.getState();
        if (r0 != AudioPlayInfo.State.START) goto L5;
    L6:
        VoiceChatInfo r1 = this.e;
        if (r1 == null) goto L14;
        r1.setValue("progress", Long.valueOf(r9.getTime()));
        float r2 = 0.0f;
        if (r9.getTotalTime() <= 0) goto L11;
        r2 = Math.round((r9.getTime() / r9.getTotalTime()) * 100.0f) / 100.0f;
    L11:
        r1.setValue("progress_rate", Float.valueOf(r2));
        return;
    L14:
        return;
    L5:
        if (r0 == AudioPlayInfo.State.RESUME) goto L6;
    }

    @KvoMethodAnnotation(name = "state", sourceClass = AudioPlayInfo.class, thread = 1)
    public void onAudioPlayStateChanged(com.yy.base.event.kvo.b r5) {
        AudioPlayInfo.State r0 = (AudioPlayInfo.State) r5.o();
        m.l("VoiceChatHandler", "onAudioPlayStateChanged oldState: %s, newState: %s", new Object[]{r5.p(), r0});
        AudioPlayInfo r6 = (AudioPlayInfo) r5.t();
        if (r0 != AudioPlayInfo.State.ERROR) goto L10;
        VoiceChatInfo r7 = this.e;
        if (r7 == null) goto L8;
    L6:
        VoicePlayState r1 = VoicePlayState.ERROR;
    L7:
        r7.setValue("state", r1);
    L8:
        D();
        return;
    L10:
        if (r0 != AudioPlayInfo.State.START) goto L16;
        VoiceChatInfo r8 = this.e;
        if (r8 == null) goto L31;
        VoicePlayState r2 = VoicePlayState.PLAYING;
    L14:
        r8.setValue("state", r2);
        return;
    L31:
        return;
    L16:
        if (r0 != AudioPlayInfo.State.PAUSE) goto L21;
        r8 = this.e;
        if (r8 == null) goto L33;
        r2 = VoicePlayState.PAUSE;
        goto L14
    L33:
        return;
    L21:
        if (r0 != AudioPlayInfo.State.COMPLETE) goto L26;
        r7 = this.e;
        if (r7 == null) goto L8;
        r1 = VoicePlayState.COMPLETE;
        goto L7
    L26:
        if (r0 != AudioPlayInfo.State.DOWNLOAD_FAILED) goto L34;
        r7 = this.e;
        if (r7 == null) goto L8;
    }

    @KvoMethodAnnotation(name = "state", sourceClass = AudioRecordInfo.class, thread = 1)
    void onAudioRecordStateChanged(com.yy.base.event.kvo.b r8) {
        AudioRecordInfo.State r0 = (AudioRecordInfo.State) r8.o();
        AudioRecordInfo r1 = (AudioRecordInfo) r8.t();
        boolean r4 = false;
        m.l("VoiceChatHandler", "onAudioRecordStateChanged info: %d, oldState: %s, newState: %s", new Object[]{Integer.valueOf(r1.hashCode()), r8.p(), r0});
        if (r0 != AudioRecordInfo.State.COMPLETE) goto L14;
        com.yy.hiyo.voice.base.offlinevoice.b r9 = this.g;
        if (r9 == null) goto L8;
        r9.m4(r1.getTotalTime());
    L8:
        if (r1 != this.c) goto L10;
        r4 = true;
    L10:
        y(r4);
        com.yy.hiyo.voice.base.offlinevoice.d r10 = this.h.Kc(r1.getLocalId(), r1.getTotalTime(), new C2716a(this, r1));
        if (r10 == null) goto L25;
        r10.prepare();
        this.i.put(r1.getLocalId(), r10);
        return;
    L25:
        return;
    L14:
        if (r0 != AudioRecordInfo.State.ERROR) goto L20;
        if (r1 != this.c) goto L18;
        r4 = true;
    L18:
        y(r4);
    L21:
        E(r1);
        return;
    L20:
        if (r0 == AudioRecordInfo.State.UPLOAD_SUCCESS) goto L21;
        if (r0 == AudioRecordInfo.State.UPLOAD_FAILED) goto L21;
    }

    @KvoMethodAnnotation(name = "uploadInfo", sourceClass = AudioRecordInfo.class, thread = 2)
    public void onAudioRecordUpload(com.yy.base.event.kvo.b r2) {
        if (r2.i() == false) goto L5;
        return;
    L5:
        AudioUploadInfo r3 = (AudioUploadInfo) r2.o();
        if (r3 == null) goto L9;
        x(r3.getLocalId(), r3);
        return;
    }

    @KvoMethodAnnotation(name = "state", sourceClass = AudioUploadInfo.class, thread = 2)
    public void onAudioUploadStateChanged(com.yy.base.event.kvo.b r6) {
        if (r6.i() == false) goto L5;
        return;
    L5:
        AudioUploadInfo r0 = (AudioUploadInfo) r6.t();
        AudioUploadInfo.State r1 = (AudioUploadInfo.State) r6.o();
        m.l("VoiceChatHandler", "onAudioUploadStateChanged info: %d, oldState: %s, newState: %s", new Object[]{Integer.valueOf(r0.hashCode()), r6.p(), r1});
        if (r1 != AudioUploadInfo.State.CANCEL) goto L8;
    L15:
        com.yy.hiyo.voice.base.offlinevoice.d r7 = this.i.remove(r0.getLocalId());
        if (r7 == null) goto L18;
        r7.a();
    L18:
        this.k.b(z(r0));
        return;
    L8:
        if (r1 == AudioUploadInfo.State.FAILED) goto L15;
        if (r1 != AudioUploadInfo.State.COMPLETE) goto L20;
        com.yy.hiyo.voice.base.offlinevoice.d r8 = this.i.remove(r0.getLocalId());
        if (r8 == null) goto L18;
        r8.finish(r0.getUrl());
        goto L18
    }

    @KvoMethodAnnotation(name = CrashHianalyticsData.TIME, sourceClass = AudioRecordInfo.class, thread = 1)
    void onRecordTimeChange(com.yy.base.event.kvo.b r6) {
        com.yy.voice.officialvoice.record.g r0 = this.b;
        if (r0 == null) goto L6;
        r0.Oc(((AudioRecordInfo) r6.t()).getTime() / 1000);
        return;
    }

    @Override // com.yy.voice.officialvoice.record.a
    public void q0() {
        com.yy.hiyo.voice.base.offlinevoice.a r0 = this.h;
        if (r0 == null) goto L6;
        r0.q0();
        return;
    }

    @Override // com.yy.voice.officialvoice.record.a
    public boolean startRecord() {
        c(false);
        D();
        int r1 = ((com.yy.hiyo.record.base.b) ServiceManagerProxy.d().U(com.yy.hiyo.record.base.b.class)).BI();
        m.l("VoiceChatHandler", "startRecord support: %d", new Object[]{Integer.valueOf(r1)});
        if (r1 != 2) goto L7;
        com.yy.appbase.permission.helper.e.J((Activity) this.f, new d(this));
        return false;
    L7:
        if (r1 != 3) goto L9;
        return false;
    L9:
        com.yy.hiyo.voice.base.offlinevoice.b r0 = this.g;
        if (r0 == null) goto L12;
        r0.onStart();
    L12:
        this.j.execute(new e(this), 0);
        return true;
    }

    @Override // com.yy.hiyo.voice.base.offlinevoice.e
    public void stop() {
        if (this.e == null) goto L6;
        D();
        return;
    }
}
