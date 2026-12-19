package com.yy.hiyo.channel.plugins.micup.songrepo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class SongRepoWindow extends DefaultWindow implements b {

    @Nullable
    private final GameInfo a;

    @Nullable
    private String b;
    private final int c;

    @NotNull
    private final k d;
    private h f;
    private SimpleTitleBar g;

    public static final class a implements com.yy.hiyo.channel.plugins.micup.guide.b {
        final /* synthetic */ SongRepoWindow a;
        final /* synthetic */ com.yy.hiyo.channel.plugins.micup.guide.a b;

        a(SongRepoWindow r1, com.yy.hiyo.channel.plugins.micup.guide.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.micup.guide.b
        public void a() {
            this.a.getPanelLayer().jc(this.b, false);
        }
    }

    public SongRepoWindow(@NotNull Context r2, @Nullable GameInfo r3, @Nullable String r4, int r5, @NotNull k r6) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r6, "uiCallbacks");
        super(r2, r6, "SongRepoWindow");
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        wc();
    }

    private final boolean Ac() {
        boolean r1 = d1.g("key_micup_song_repo_select_guide", false);
        if (r1 == true) goto L6;
        d1.u("key_micup_song_repo_select_guide", true);
    L6:
        return !r1;
    }

    private final void Bc() {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        com.yy.hiyo.channel.plugins.micup.guide.a r0 = new com.yy.hiyo.channel.plugins.micup.guide.a(r1);
        r0.setCanHideOutside(false);
        r0.setUiCallbacks(new a(this, r0));
        getPanelLayer().xc(r0, false);
    }

    public static /* synthetic */ void uc(SongRepoWindow r0, View r1) {
        xc(r0, r1);
    }

    private final void wc() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_song_repo_window_channel, getBaseLayer(), true);
        View r0 = findViewById(R.id.titlebar);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.titlebar)");
        SimpleTitleBar r1 = (SimpleTitleBar) r0;
        this.g = r1;
        h r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("titlebar");
        r1 = null;
    L5:
        r1.C3(R.drawable.nav_back_white, new l(this));
        YYFrameLayout r3 = (YYFrameLayout) findViewById(R.id.fl_list_container);
        h r4 = new h(getContext());
        this.f = r4;
        r4.setSongRepoSelectListener(this);
        h r5 = this.f;
        if (r5 != null) goto L8;
        Intrinsics.x("songRepoListPage");
        r5 = null;
    L8:
        r3.addView(r5, -1, -1);
        FontUtils.d((TextView) findViewById(R.id.tv_micup_name), FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        h r6 = this.f;
        if (r6 != null) goto L11;
        Intrinsics.x("songRepoListPage");
    L12:
        r2.lc();
        return;
    L11:
        r2 = r6;
        goto L12
    }

    private static final void xc(SongRepoWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.i0(r0);
        com.yy.hiyo.channel.plugins.micup.j.g("");
    }

    @Override // com.yy.hiyo.channel.plugins.micup.songrepo.b
    public void Xa(@NotNull g r13) {
        Intrinsics.checkNotNullParameter(r13, "songRepo");
        Message r0 = Message.obtain();
        int r1 = this.c;
        boolean r2 = false;
        if (r1 != 5) goto L5;
    L10:
        boolean r3 = false;
    L11:
        GameInfo r4 = this.a;
        if (r4 == null) goto L14;
        EnterParam.b r5 = EnterParam.of(r4.gid, r4.getRoomTemplate(), this.a.getModulerVer());
    L25:
        EnterParam r6 = r5.Z(this.c).a0(new EntryInfo(FirstEntType.OTHER_ROOM_LIST, "9", null, 4, null)).e0(r3).o0("micup_song_id", Long.valueOf(r13.a())).V();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r6;
        v.r().v(r0);
        this.d.i0(this);
        com.yy.hiyo.channel.plugins.micup.j.i("", r13.a());
        return;
    L14:
        String r7 = this.b;
        if (r7 != null) goto L17;
    L18:
        r2 = true;
    L19:
        if (r2 == true) goto L24;
        String r8 = this.b;
        if (r8 != null) goto L23;
        r8 = "";
    L23:
        r5 = EnterParam.of(r8);
        goto L25
    L24:
        r5 = EnterParam.of(null, -1, null);
        goto L25
    L17:
        if (r7.length() != 0) goto L19;
    L5:
        if (r1 == 26) goto L10;
        if (r1 == 158) goto L10;
        r3 = true;
        goto L11
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public int getStatusBarColor() {
        return com.yy.base.utils.i.e("#4d36ff");
    }

    @Override // com.yy.framework.core.ui.AbstractWindow, com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        if (r3 != null) goto L4;
    L6:
        super.notify(r3);
        return;
    L4:
        if (r3.a != com.yy.hiyo.voice.base.bean.j.c) goto L6;
        this.d.i0(this);
        goto L6
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        z.i().p(com.yy.hiyo.voice.base.bean.j.c, this);
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        z.i().t(com.yy.hiyo.voice.base.bean.j.c, this);
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        if (Ac() == false) goto L6;
        Bc();
        return;
    }
}
