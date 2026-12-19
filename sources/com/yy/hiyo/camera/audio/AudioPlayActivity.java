package com.yy.hiyo.camera.audio;

import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.core.content.ContextCompat;
import com.huawei.hms.android.HwBuildEx;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.wake.AppWakeStat;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.hiyo.camera.AssistActivityController;
import com.yy.hiyo.camera.album.SimpleActivity;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.pk.video.business.nation.PkNationPresenter;
import com.yy.weight.YYPlaceHolderView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class AudioPlayActivity extends SimpleActivity {

    @NotNull
    public static final a C = null;
    private YYPlaceHolderView A;

    @NotNull
    private final c B;
    private com.yy.hiyo.camera.databinding.a s;

    @NotNull
    private final String t;

    @Nullable
    private Uri u;

    @Nullable
    private String v;
    private int w;

    @NotNull
    private List<Music> x;
    private ObjectAnimator y;

    @Nullable
    private o z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.growth.m {
        final /* synthetic */ AudioPlayActivity a;

        b(AudioPlayActivity r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.growth.m
        public void u(@Nullable Object r2) {
            if ((r2 instanceof Integer) == true) goto L5;
            return;
        L5:
            if (Intrinsics.c(r2, Integer.valueOf(com.yy.appbase.growth.l.R)) == false) goto L11;
            o r3 = AudioPlayActivity.W(this.a);
            if (r3 == null) goto L12;
            r3.m();
            return;
        L12:
            return;
        }
    }

    public static final class c implements p {
        final /* synthetic */ AudioPlayActivity a;

        c(AudioPlayActivity r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.camera.audio.p
        public void a() {
            com.yy.hiyo.camera.databinding.a r0 = AudioPlayActivity.V(this.a);
            if (r0 != null) goto L5;
            Intrinsics.x("binding");
            r0 = null;
        L5:
            r0.k.setImageDrawable(x0.e(R.drawable.icon_audio_play));
            AudioPlayActivity.Z(this.a, false);
        }

        @Override // com.yy.hiyo.camera.audio.p
        public void b(int r7, int r8) {
            String r0 = AudioPlayActivity.X(this.a);
            StringBuilder r1 = new StringBuilder();
            r1.append("onAudioFilePlayProgress:");
            com.yy.hiyo.camera.databinding.a r2 = AudioPlayActivity.V(this.a);
            com.yy.hiyo.camera.databinding.a r3 = null;
            if (r2 != null) goto L5;
            Intrinsics.x("binding");
            r2 = null;
        L5:
            r1.append(r2.m);
            Log.d(r0, r1.toString());
            com.yy.hiyo.camera.databinding.a r4 = AudioPlayActivity.V(this.a);
            if (r4 != null) goto L8;
            Intrinsics.x("binding");
            r4 = null;
        L8:
            r4.s.setText(s1.g(r7, "min:sec"));
            com.yy.hiyo.camera.databinding.a r5 = AudioPlayActivity.V(this.a);
            if (r5 != null) goto L11;
            Intrinsics.x("binding");
        L12:
            Drawable r6 = r3.m.getDrawable();
            Intrinsics.f(r6, "null cannot be cast to non-null type android.graphics.drawable.ClipDrawable");
            ((ClipDrawable) r6).setLevel((int) (((r7 * 1.0f) / r8) * HwBuildEx.VersionCodes.CUR_DEVELOPMENT));
            return;
        L11:
            r3 = r5;
            goto L12
        }

        @Override // com.yy.hiyo.camera.audio.p
        public void onError() {
            com.yy.hiyo.camera.databinding.a r4 = null;
            ContextKt.i0(this.a, R.string.tips_play_music_error, 0, 2, null);
            o r0 = AudioPlayActivity.W(this.a);
            if (r0 == null) goto L5;
            r0.r();
        L5:
            com.yy.hiyo.camera.databinding.a r1 = AudioPlayActivity.V(this.a);
            if (r1 != null) goto L8;
            Intrinsics.x("binding");
        L9:
            r4.k.setImageDrawable(x0.e(R.drawable.icon_audio_play));
            return;
        L8:
            r4 = r1;
            goto L9
        }

        @Override // com.yy.hiyo.camera.audio.p
        public void onPause() {
            com.yy.hiyo.camera.databinding.a r0 = AudioPlayActivity.V(this.a);
            if (r0 != null) goto L5;
            Intrinsics.x("binding");
            r0 = null;
        L5:
            r0.k.setImageDrawable(x0.e(R.drawable.icon_audio_play));
            AudioPlayActivity.Z(this.a, false);
        }

        @Override // com.yy.hiyo.camera.audio.p
        public void onPrepared() {
        }

        @Override // com.yy.hiyo.camera.audio.p
        public void onStart() {
            com.yy.hiyo.camera.databinding.a r0 = AudioPlayActivity.V(this.a);
            if (r0 != null) goto L5;
            Intrinsics.x("binding");
            r0 = null;
        L5:
            r0.k.setImageDrawable(x0.e(R.drawable.icon_audio_pause));
            AudioPlayActivity.Z(this.a, true);
        }
    }

    public static final class d implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ AudioPlayActivity a;

        d(AudioPlayActivity r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r5) {
            Intrinsics.checkNotNullParameter(r5, "permission");
            ContextKt.i0(this.a, R.string.tips_no_storage_permission, 0, 2, null);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            AudioPlayActivity.Y(this.a);
        }
    }

    static {
        C = new a(null);
    }

    public AudioPlayActivity() {
        this.t = "AudioPlayActivity";
        this.x = new ArrayList();
        this.B = new c(this);
    }

    public static /* synthetic */ void M(AudioPlayActivity r0, View r1) {
        e0(r0, r1);
    }

    public static /* synthetic */ void N(AudioPlayActivity r0, View r1) {
        h0(r0, r1);
    }

    public static /* synthetic */ void O(Bitmap r0, AudioPlayActivity r1) {
        s0(r0, r1);
    }

    public static /* synthetic */ void P(AudioPlayActivity r0, Bitmap r1) {
        t0(r0, r1);
    }

    public static /* synthetic */ void Q(AudioPlayActivity r0) {
        l0(r0);
    }

    public static /* synthetic */ void R(AudioPlayActivity r0, Music r1) {
        k0(r0, r1);
    }

    public static /* synthetic */ void S(AudioPlayActivity r0) {
        m0(r0);
    }

    public static /* synthetic */ void T(AudioPlayActivity r0, View r1) {
        f0(r0, r1);
    }

    public static /* synthetic */ void U(AudioPlayActivity r0, View r1) {
        g0(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.camera.databinding.a V(AudioPlayActivity r0) {
        return r0.s;
    }

    public static final /* synthetic */ o W(AudioPlayActivity r0) {
        return r0.z;
    }

    public static final /* synthetic */ String X(AudioPlayActivity r0) {
        return r0.t;
    }

    public static final /* synthetic */ void Y(AudioPlayActivity r0) {
        r0.i0();
    }

    public static final /* synthetic */ void Z(AudioPlayActivity r0, boolean r1) {
        r0.p0(r1);
    }

    private final void a0(int r4) {
        if (this.z != null) goto L6;
        c0();
    L6:
        if ((!this.x.isEmpty()) == true) goto L8;
        ContextKt.i0(this, R.string.tips_play_music_error, 0, 2, null);
        return;
    L8:
        if (this.w < this.x.size()) goto L11;
        this.w = 0;
        Object r5 = r.h0(this.x);
    L10:
        Music r6 = (Music) r5;
        String r0 = r6.getPath();
        this.v = r0;
        if (CommonExtensionsKt.k(r0) == false) goto L23;
        o r1 = this.z;
        if (r1 == null) goto L20;
        String r2 = this.v;
        Intrinsics.e(r2);
        r1.n(r2);
    L20:
        r0(r6);
        return;
    L23:
        return;
    L11:
        int r7 = this.w;
        if (r7 >= 0) goto L14;
        this.w = this.x.size() - 1;
        r5 = r.t0(this.x);
        goto L10
    L14:
        r5 = this.x.get(r7);
        goto L10
    }

    private final void b0() {
        int r0 = com.yy.appbase.growth.l.N;
        b r1 = new b(this);
        AssistActivityController r2 = AssistActivityController.a;
        com.yy.hiyo.camera.databinding.a r4 = this.s;
        if (r4 != null) goto L5;
        Intrinsics.x("binding");
        r4 = null;
    L5:
        r2.d(r0, new com.yy.appbase.growth.f(r4.o, r1));
    }

    private final void c0() {
        Uri r0 = this.u;
        if (r0 == null) goto L10;
        if (r0 == null) goto L6;
        String r1 = r0.getPath();
    L8:
        if (p1.G(r1) == false) goto L10;
        Uri r2 = this.u;
        Intrinsics.f(r2, "null cannot be cast to non-null type android.net.Uri");
        this.z = new o(this, r2, this.B);
        return;
    L6:
        r1 = null;
    L10:
        ContextKt.i0(this, R.string.tips_read_file_error, 0, 2, null);
    }

    private final void d0() {
        View r0 = findViewById(R.id.pvBottomOther);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.pvBottomOther)");
        this.A = (YYPlaceHolderView) r0;
        com.yy.hiyo.camera.databinding.a r1 = this.s;
        com.yy.hiyo.camera.databinding.a r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("binding");
        r1 = null;
    L5:
        r1.k.setOnClickListener(new com.yy.hiyo.camera.audio.a(this));
        com.yy.hiyo.camera.databinding.a r3 = this.s;
        if (r3 != null) goto L8;
        Intrinsics.x("binding");
        r3 = null;
    L8:
        r3.l.setOnClickListener(new com.yy.hiyo.camera.audio.b(this));
        com.yy.hiyo.camera.databinding.a r4 = this.s;
        if (r4 != null) goto L11;
        Intrinsics.x("binding");
        r4 = null;
    L11:
        r4.j.setOnClickListener(new com.yy.hiyo.camera.audio.c(this));
        com.yy.hiyo.camera.databinding.a r5 = this.s;
        if (r5 != null) goto L14;
        Intrinsics.x("binding");
    L15:
        r2.h.setOnClickListener(new com.yy.hiyo.camera.audio.d(this));
        b0();
        return;
    L14:
        r2 = r5;
        goto L15
    }

    private static final void e0(AudioPlayActivity r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        o r3 = r1.z;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.f() <= 0) goto L12;
        boolean r4 = r3.g();
        o r5 = r1.z;
        if (r4 == false) goto L10;
        if (r5 == null) goto L15;
        r5.m();
        return;
    L15:
        return;
    L10:
        if (r5 == null) goto L17;
        r5.q();
        return;
    L17:
        return;
    L12:
        r1.a0(r1.w);
    }

    private static final void f0(AudioPlayActivity r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        int r3 = r1.w;
        r1.w = r3 - 1;
        r1.a0(r3);
    }

    private static final void g0(AudioPlayActivity r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        int r3 = r1.w;
        r1.w = r3 + 1;
        r1.a0(r3);
    }

    private static final void h0(AudioPlayActivity r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.finish();
    }

    private final void i0() {
        Uri r0 = getIntent().getData();
        this.u = r0;
        if (r0 != null) goto L6;
        ContextKt.i0(this, R.string.tips_play_music_error, 0, 2, null);
        return;
    L6:
        u.q(new e(this));
        u.r(new f(this), 1000);
    }

    private static final void j0(final AudioPlayActivity r5) {
        Uri r0 = r5.u;
        Intrinsics.e(r0);
        String r1 = ContextKt.s(r5, r0);
        String r2 = com.yy.hiyo.camera.audio.util.c.b(r5, r5.u);
        com.yy.hiyo.camera.audio.util.a r3 = com.yy.hiyo.camera.audio.util.a.a;
        Intrinsics.checkNotNullExpressionValue(r2, "filePath");
        String r4 = r3.b(r2);
        String r6 = r3.c(r2);
        final Music r7 = new Music();
        r7.setPath(r2);
        r7.setTitle(r1);
        r7.setArtist(r4);
        r7.setDuration(p1.X(r6));
        r5.x.add(r7);
        r5.w = 0;
        u.W(new h(r5, r7));
    }

    private static final void k0(AudioPlayActivity r1, Music r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$music");
        r1.r0(r2);
    }

    private static final void l0(AudioPlayActivity r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.c0();     // Catch: Exception -> L5
        j0(r1);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e(r1.t, e);
    }

    private static final void m0(AudioPlayActivity r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        List<Music> r0 = r3.x;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L11;
        String r2 = new File(r3.x.get(0).getPath()).getParent();
        List<Music> r4 = r3.x;
        List<Music> r5 = com.yy.hiyo.camera.audio.util.b.a(r3, r2);
        Intrinsics.checkNotNullExpressionValue(r5, "getMusicPath(this, dir)");
        r4.addAll(r5);
        return;
    L11:
        List<Music> r6 = r3.x;
        List<Music> r7 = com.yy.hiyo.camera.audio.util.b.b(r3);
        Intrinsics.checkNotNullExpressionValue(r7, "scanMusic(this)");
        r6.addAll(r7);
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    private final void o0() {
        if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) goto L5;
        i0();
        return;
    L5:
        if (androidx.core.app.b.j(this, "android.permission.WRITE_EXTERNAL_STORAGE") == false) goto L7;
        com.yy.appbase.permission.helper.e.M(this, new d(this));
        return;
    L7:
        androidx.core.app.b.g(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 101);
    }

    private final void p0(boolean r5) {
        ObjectAnimator r1 = null;
        if (this.y != null) goto L9;
        com.yy.hiyo.camera.databinding.a r0 = this.s;
        if (r0 != null) goto L7;
        Intrinsics.x("binding");
        r0 = null;
    L7:
        ObjectAnimator r2 = com.yy.base.ani.g.b(r0.i, "rotation", new float[]{0.0f, 360.0f});
        r2.setDuration(PkNationPresenter.MAX_OVER_TIME);
        r2.setRepeatCount(-1);
        r2.setRepeatMode(1);
        r2.setInterpolator(new LinearInterpolator());
        Intrinsics.checkNotNullExpressionValue(r2, "ofFloat(binding.ivCover,…erpolator()\n            }");
        this.y = r2;
    L9:
        if (r5 == false) goto L25;
        ObjectAnimator r6 = this.y;
        if (r6 != null) goto L14;
        Intrinsics.x("mCoverRotateAnimator");
        r6 = null;
    L14:
        if (r6.isPaused() == false) goto L20;
        ObjectAnimator r7 = this.y;
        if (r7 != null) goto L18;
        Intrinsics.x("mCoverRotateAnimator");
    L19:
        r1.resume();
        return;
    L18:
        r1 = r7;
        goto L19
    L20:
        ObjectAnimator r8 = this.y;
        if (r8 != null) goto L23;
        Intrinsics.x("mCoverRotateAnimator");
    L24:
        r1.start();
        return;
    L23:
        r1 = r8;
        goto L24
    L25:
        ObjectAnimator r9 = this.y;
        if (r9 != null) goto L28;
        Intrinsics.x("mCoverRotateAnimator");
    L29:
        r1.pause();
        return;
    L28:
        r1 = r9;
        goto L29
    }

    private final void q0() {
        com.yy.hiyo.camera.audio.util.d.a(this);
    }

    private final void r0(Music r7) {
        com.yy.hiyo.camera.audio.util.a r0 = com.yy.hiyo.camera.audio.util.a.a;
        String r1 = r7.getPath();
        Intrinsics.checkNotNullExpressionValue(r1, "music.path");
        final Bitmap r2 = r0.a(r1);
        boolean r3 = false;
        com.yy.hiyo.camera.databinding.a r4 = null;
        if (r2 == null) goto L8;
        com.yy.hiyo.camera.databinding.a r5 = this.s;
        if (r5 != null) goto L7;
        Intrinsics.x("binding");
        r5 = null;
    L7:
        r5.i.setImageBitmap(r2);
        u.q(new g(r2, this));
    L15:
        com.yy.hiyo.camera.databinding.a r6 = this.s;
        if (r6 != null) goto L18;
        Intrinsics.x("binding");
        r6 = null;
    L18:
        r6.q.setText(r7.getArtist());
        com.yy.hiyo.camera.databinding.a r8 = this.s;
        if (r8 != null) goto L21;
        Intrinsics.x("binding");
        r8 = null;
    L21:
        CharSequence r9 = r8.q.getText();
        Intrinsics.checkNotNullExpressionValue(r9, "binding.tvAuthor.text");
        if (r9.length() != 0) goto L24;
        r3 = true;
    L24:
        if (r3 == false) goto L29;
        com.yy.hiyo.camera.databinding.a r10 = this.s;
        if (r10 != null) goto L28;
        Intrinsics.x("binding");
        r10 = null;
    L28:
        r10.q.setText(x0.k(R.string.title_unkonwn_singer));
    L29:
        com.yy.hiyo.camera.databinding.a r11 = this.s;
        if (r11 != null) goto L32;
        Intrinsics.x("binding");
        r11 = null;
    L32:
        r11.r.setText(s1.g(r7.getDuration(), "min:sec"));
        com.yy.hiyo.camera.databinding.a r12 = this.s;
        if (r12 != null) goto L35;
        Intrinsics.x("binding");
    L36:
        r4.p.setText(r7.getTitle());
        return;
    L35:
        r4 = r12;
        goto L36
    L8:
        com.yy.hiyo.camera.databinding.a r13 = this.s;
        if (r13 != null) goto L11;
        Intrinsics.x("binding");
        r13 = null;
    L11:
        r13.i.setImageDrawable(x0.e(R.drawable.icon_default_audio_cover));
        com.yy.hiyo.camera.databinding.a r14 = this.s;
        if (r14 != null) goto L14;
        Intrinsics.x("binding");
        r14 = null;
    L14:
        r14.c.setImageResource(0);
        goto L15
    }

    private static final void s0(Bitmap r2, final AudioPlayActivity r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        final Bitmap r4 = com.yy.base.utils.blur.a.a(r2, 50, false);
        u.W(new i(r3, r4));
    }

    private static final void t0(AudioPlayActivity r1, Bitmap r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.camera.databinding.a r3 = r1.s;
        if (r3 != null) goto L5;
        Intrinsics.x("binding");
        r3 = null;
    L5:
        r3.c.setImageBitmap(r2);
    }

    @Override // com.yy.hiyo.camera.album.SimpleActivity, com.yy.hiyo.camera.album.activities.BaseSimpleActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle r2) {
        super.onCreate(r2);
        com.yy.hiyo.camera.databinding.a r3 = com.yy.hiyo.camera.databinding.a.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(layoutInflater)");
        this.s = r3;
        if (r3 != null) goto L5;
        Intrinsics.x("binding");
        r3 = null;
    L5:
        setContentView(r3.b());
        q0();
        d0();
        o0();
        com.yy.hiyo.camera.base.c.a.b();
        AppWakeStat.a.H("music_player");
    }

    @Override // com.yy.hiyo.camera.album.SimpleActivity, com.yy.hiyo.camera.album.activities.BaseSimpleActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        o r0 = this.z;
        if (r0 == null) goto L5;
        r0.r();
    L5:
        super.onDestroy();
        AssistActivityController.f(AssistActivityController.a, com.yy.appbase.growth.l.Q, null, 2, null);
    }

    @Override // com.yy.hiyo.camera.album.activities.BaseSimpleActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int r2, @NotNull String[] r3, @NotNull int[] r4) {
        Intrinsics.checkNotNullParameter(r3, "permissions");
        Intrinsics.checkNotNullParameter(r4, "grantResults");
        super.onRequestPermissionsResult(r2, r3, r4);
        if (r2 == 101) goto L5;
        return;
    L5:
        if (r4.length != 0) goto L7;
        boolean r5 = true;
    L9:
        if ((!r5) == true) goto L11;
    L13:
        String r6 = x0.k(R.string.tips_no_storage_permission);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.tips_no_storage_permission)");
        ContextKt.j0(this, r6, 0, 2, null);
        return;
    L11:
        if (r4[0] != 0) goto L13;
        i0();
        goto L13
    L7:
        r5 = false;
        goto L9
    }
}
