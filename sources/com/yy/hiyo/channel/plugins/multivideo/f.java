package com.yy.hiyo.channel.plugins.multivideo;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yy.hiyo.channel.plugins.multivideo.view.EmptySeatView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements com.yy.hiyo.multivideo.b {

    @NotNull
    public static final b f = null;

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;

    @NotNull
    private final com.yy.hiyo.multivideo.a b;

    @Nullable
    private EmptySeatView c;

    @NotNull
    private c d;

    @Nullable
    private com.yy.hiyo.voice.base.channelvoice.b e;

    public static final class a implements com.yy.hiyo.voice.base.channelvoice.b {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.voice.base.channelvoice.b
        public void a(long r3) {
            Object r0 = com.yy.framework.core.v.r().i(com.yy.hiyo.channel.b.t);
            if ((r0 instanceof Boolean) == false) goto L5;
            Boolean r1 = (Boolean) r0;
        L7:
            if (Intrinsics.c(r1, Boolean.TRUE) == true) goto L10;
            f.e(this.a).b(r3);
            return;
        L10:
            return;
        L5:
            r1 = null;
            goto L7
        }

        @Override // com.yy.hiyo.voice.base.channelvoice.b
        public long getOwnerUid() {
            return f.e(this.a).getOwnerUid();
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements com.yy.hiyo.voice.base.channelvoice.g {
        final /* synthetic */ f a;

        public static final class a implements EmptySeatView.a {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.plugins.multivideo.view.EmptySeatView.a
            @NotNull
            public String a() {
                return f.e(this.a).a();
            }

            @Override // com.yy.hiyo.channel.plugins.multivideo.view.EmptySeatView.a
            public void b() {
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045525").p("function_id", "self_seat_click"));
                f.e(this.a).f();
            }

            @Override // com.yy.hiyo.channel.plugins.multivideo.view.EmptySeatView.a
            public void c() {
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045525").p("function_id", "invite_seat_click"));
                f.e(this.a).h();
            }
        }

        c(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.voice.base.channelvoice.g
        public void a(@NotNull List<com.yy.hiyo.voice.base.bean.i> r10) {
            Intrinsics.checkNotNullParameter(r10, "layoutInfo");
            boolean r1 = false;
            com.yy.base.logger.m.l("MultiVideoManager", "onVideoLayoutChange: " + r10, new Object[0]);
            if (f.d(this.a) != null) goto L12;
            f r0 = this.a;
            Context r3 = f.c(this.a).getContext();
            if (f.e(this.a).getOwnerUid() != com.yy.appbase.account.b.n()) goto L7;
            r1 = true;
        L7:
            f.f(r0, new EmptySeatView(r3, r1, f.e(this.a).N()));
            EmptySeatView r2 = f.d(this.a);
            Intrinsics.e(r2);
            r2.setOnEmptySeatViewListener(new a(this.a));
            if (f.e(this.a).i() == null) goto L12;
            ViewGroup r4 = f.e(this.a).i();
            if (r4 == null) goto L12;
            r4.addView(f.d(this.a));
        L12:
            EmptySeatView r5 = f.d(this.a);
            if (r5 == null) goto L16;
            r5.f4(r10, f.e(this.a).d());
            return;
        }
    }

    static {
        f = new b(null);
    }

    public f(@NotNull com.yy.hiyo.mvp.base.h r10, @NotNull com.yy.hiyo.multivideo.a r11) {
        Intrinsics.checkNotNullParameter(r10, "mContext");
        Intrinsics.checkNotNullParameter(r11, "mHandler");
        this.a = r10;
        this.b = r11;
        this.d = new c(this);
        this.e = new a(this);
        if (r11.c() == null) goto L5;
        MultiVideoWatchPresenter r3 = (MultiVideoWatchPresenter) r10.getPresenter(MultiVideoWatchPresenter.class);
        ViewGroup r1 = r11.c();
        Intrinsics.e(r1);
        r3.Gf((FrameLayout) r1, com.yy.base.memoryrecycle.b.l(r10.getContext().getResources(), com.yy.base.utils.i.e("#530DBF")), this.e, r11.g(), new com.yy.hiyo.voice.base.channelvoice.d(false, true, r11.e()));
    L5:
        ((MultiVideoWatchPresenter) r10.getPresenter(MultiVideoWatchPresenter.class)).Mf(this.d, true);
    }

    public static final /* synthetic */ com.yy.hiyo.mvp.base.h c(f r0) {
        return r0.a;
    }

    public static final /* synthetic */ EmptySeatView d(f r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.hiyo.multivideo.a e(f r0) {
        return r0.b;
    }

    public static final /* synthetic */ void f(f r0, EmptySeatView r1) {
        r0.c = r1;
    }

    @Override // com.yy.hiyo.multivideo.b
    public void a() {
        EmptySeatView r0 = this.c;
        if (r0 == null) goto L6;
        r0.c4();
        return;
    }

    @Override // com.yy.hiyo.multivideo.b
    public void b() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045525").p("function_id", "guide_invite_animation_show"));
        EmptySeatView r0 = this.c;
        if (r0 == null) goto L6;
        r0.Y3();
        return;
    }

    @Override // com.yy.hiyo.multivideo.b
    public void onDestroy() {
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.multivideo.d.a.b()));
        ((MultiVideoWatchPresenter) this.a.getPresenter(MultiVideoWatchPresenter.class)).Vf(this.d);
        EmptySeatView r0 = this.c;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        this.c = null;
        this.e = null;
    }
}
