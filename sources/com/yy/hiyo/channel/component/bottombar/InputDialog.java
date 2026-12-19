package com.yy.hiyo.channel.component.bottombar;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.zc;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.q1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.bigface.base.data.BigFaceModuleData;
import com.yy.hiyo.bigface.base.data.bean.BigFaceTabInfoBean;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.base.widget.FansBadgeView;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.bottombar.fansbadge.FansBadgeContainer;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.databinding.q3;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.channel.x2;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.emotion.base.gif.GifEventHandler;
import com.yy.hiyo.emotion.base.gif.bean.Gif;
import com.yy.hiyo.emotion.base.gif.bean.GifSet;
import com.yy.weight.edit.FixEditTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.im.srv.emoji.FavorItem;
import net.ihago.room.api.bigemoji.ETabType;
import net.ihago.room.api.bigemoji.EmojiCase;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class InputDialog extends com.yy.framework.core.ui.dialog.frame.YYDialog.b implements View.OnClickListener, FixEditTextView.b, com.yy.hiyo.emotion.base.customemoji.i, com.yy.hiyo.emotion.base.hotemoji.c, com.yy.hiyo.channel.component.barrage.b.a {

    @NotNull
    public static final c d0 = null;
    private boolean A;
    private boolean B;
    private boolean C;

    @Nullable
    private com.yy.hiyo.emotion.base.container.page.c D;

    @Nullable
    private com.yy.hiyo.emotion.base.container.page.c E;

    @Nullable
    private com.yy.hiyo.emotion.base.container.page.c F;

    @Nullable
    private com.yy.hiyo.emotion.base.container.page.c G;

    @Nullable
    private com.yy.hiyo.emotion.base.container.page.c H;

    @Nullable
    private d I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NotNull
    private final com.yy.hiyo.channel.component.bottombar.quickanswer.ui.g f934J;

    @Nullable
    private androidx.lifecycle.u<List<String>> K;

    @Nullable
    private com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c L;

    @Nullable
    private YYFrameLayout M;

    @Nullable
    private ViewGroup N;

    @NotNull
    private final int[] O;

    @NotNull
    private final kotlin.j P;

    @NotNull
    private final kotlin.j Q;

    @NotNull
    private final kotlin.j R;
    private int S;

    @NotNull
    private String T;
    private boolean U;

    @Nullable
    private com.yy.hiyo.emotion.base.gif.widget.b V;

    @NotNull
    private final Function0<Unit> W;

    @NotNull
    private final com.yy.hiyo.emotion.base.gif.d X;

    @NotNull
    private final ViewTreeObserver.OnGlobalLayoutListener Y;
    private int Z;

    @NotNull
    private final Context a;

    @NotNull
    private List<com.yy.hiyo.channel.component.bottombar.v2.bigface.b> a0;

    @NotNull
    private final q3 b;

    @NotNull
    private final com.yy.hiyo.channel.base.callback.bigface.a b0;

    @NotNull
    private final kotlin.j c;
    private boolean c0;

    @Nullable
    private View d;

    @Nullable
    private b f;

    @Nullable
    private c0 g;

    @Nullable
    private com.yy.hiyo.emotion.base.c h;

    @Nullable
    private FixEditTextView i;

    @Nullable
    private String j;
    private boolean k;

    @Nullable
    private String l;
    private long m;

    @Nullable
    private BaseImMsg n;

    @Nullable
    private FansBadgeContainer o;

    @Nullable
    private YYImageView p;

    @Nullable
    private YYImageView q;

    @Nullable
    private View r;
    private boolean s;

    @Nullable
    private YYSvgaImageView t;
    private ViewGroup u;
    private YYTextView v;

    @Nullable
    private com.yy.appbase.util.n.a w;
    private boolean x;
    private boolean y;
    private boolean z;

    public interface a {
        void r8(int r1, @NotNull SeatItem r2);
    }

    public interface b {
        void G(@NotNull FavorItem r1);

        void N4(@Nullable GifSet r1);

        void Y1(@NotNull com.yy.hiyo.emotion.base.hotemoji.a r1);

        void Y7(@Nullable FaceDbBean r1);

        void b2(@NotNull String r1);

        void e2();

        void k();

        void o(boolean r1, @NotNull com.yy.appbase.service.q r2);

        void p0(@NotNull String r1);

        void w(@NotNull com.yy.appbase.service.p r1);
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface d {
        void a(int r1);
    }

    public static final class e implements com.yy.hiyo.channel.base.callback.bigface.a {
        final /* synthetic */ InputDialog a;

        e(InputDialog r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.bigface.a
        public boolean a(@NotNull FaceDbBean r6) {
            Intrinsics.checkNotNullParameter(r6, "faceBean");
            c0 r0 = InputDialog.g0(this.a);
            boolean r1 = true;
            if (r0 != null) goto L5;
        L7:
            boolean r2 = false;
        L8:
            if (r2 == false) goto L13;
            if (r6.getCases() == EmojiCase.EMOJI_CASE_VIDEO_ROOM.getValue()) goto L14;
        L15:
            boolean r3 = false;
        L17:
            if (r6.isAvailable() == true) goto L25;
            c0 r4 = InputDialog.g0(this.a);
            if (r4 != null) goto L21;
        L23:
            boolean r5 = false;
        L24:
            if (r5 == true) goto L25;
        L27:
            r1 = false;
        L28:
            c0 r7 = InputDialog.g0(this.a);
            String r8 = null;
            if (r7 == null) goto L31;
            String r9 = r7.z();
        L33:
            if (Intrinsics.c(r9, "radio") == true) goto L40;
            c0 r10 = InputDialog.g0(this.a);
            if (r10 == null) goto L38;
            r8 = r10.z();
        L38:
            if (Intrinsics.c(r8, "base") == true) goto L40;
        L42:
            return r1;
        L40:
            if (r6.getTabType() != ETabType.ETabInteract.getValue()) goto L42;
            return false;
        L31:
            r9 = null;
            goto L33
        L21:
            if (r4.qd() != true) goto L23;
            r5 = true;
        L25:
            if (r3 == false) goto L27;
        L14:
            r3 = true;
            goto L17
        L13:
            if (r6.getCases() == EmojiCase.EMOJI_CASE_VIDEO_ROOM.getValue()) goto L15;
        L5:
            if (r0.Le() != true) goto L7;
            r2 = true;
            goto L8
        }
    }

    public static final class f implements com.yy.hiyo.emotion.base.gif.d {
        final /* synthetic */ InputDialog a;

        f(InputDialog r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.emotion.base.gif.d
        public void a(boolean r2) {
            InputDialog.q0(this.a, r2);
        }

        @Override // com.yy.hiyo.emotion.base.gif.d
        public void b(@NotNull GifSet r6) {
            Intrinsics.checkNotNullParameter(r6, "gifSet");
            b r0 = InputDialog.c0(this.a);
            if (r0 == null) goto L5;
            r0.N4(r6);
        L5:
            RoomTrack r1 = RoomTrack.INSTANCE;
            c0 r2 = InputDialog.g0(this.a);
            String r3 = null;
            if (r2 == null) goto L8;
            String r4 = r2.e();
        L9:
            Gif r5 = r6.getGif();
            if (r5 == null) goto L12;
            String r7 = r5.getUrl();
        L13:
            r1.onFaceItemClick(r4, r7, "3");
            com.yy.hiyo.channel.cbase.channelhiido.a r8 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
            Gif r9 = r6.getGif();
            if (r9 == null) goto L16;
            r3 = r9.getUrl();
        L16:
            r8.U1(r3);
            return;
        L12:
            r7 = null;
            goto L13
        L8:
            r4 = null;
            goto L9
        }
    }

    public static final class g implements com.yy.hiyo.emotion.base.container.page.e {
        final /* synthetic */ InputDialog a;

        public static final class a implements com.yy.hiyo.channel.base.callback.bigface.d {
            final /* synthetic */ InputDialog a;

            a(InputDialog r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.callback.bigface.d
            public /* synthetic */ void a(String r1) {
                com.yy.hiyo.channel.base.callback.bigface.c.a(this, r1);
            }

            @Override // com.yy.hiyo.channel.base.callback.bigface.d
            public void b(@Nullable FaceDbBean r4) {
                b r0 = InputDialog.c0(this.a);
                if (r0 == null) goto L5;
                r0.Y7(r4);
            L5:
                if (r4 == null) goto L12;
                InputDialog r1 = this.a;
                RoomTrack r2 = RoomTrack.INSTANCE;
                c0 r3 = InputDialog.g0(r1);
                if (r3 == null) goto L9;
                String r5 = r3.e();
            L10:
                r2.onFaceItemClick(r5, r4.getFaceId(), "2");
                return;
            L9:
                r5 = null;
                goto L10
            }

            @Override // com.yy.hiyo.channel.base.callback.bigface.d
            public /* synthetic */ void c(Long r1) {
                com.yy.hiyo.channel.base.callback.bigface.c.b(this, r1);
            }
        }

        g(InputDialog r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.emotion.base.container.page.e
        @NotNull
        public View a(@NotNull ViewGroup r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "container");
            com.yy.hiyo.channel.component.bigface.h r5 = new com.yy.hiyo.channel.component.bigface.h(InputDialog.Z(this.a), new a(this.a));
            r5.setBigFaceFilter(this.a.D0());
            c0 r6 = InputDialog.g0(this.a);
            String r0 = null;
            if (r6 == null) goto L5;
            String r7 = r6.e();
        L6:
            r5.setChannelId(r7);
            c0 r8 = InputDialog.g0(this.a);
            if (r8 == null) goto L9;
            int r9 = r8.ge();
        L10:
            r5.setUserRole(r9);
            c0 r10 = InputDialog.g0(this.a);
            if (r10 == null) goto L13;
            r0 = r10.z();
        L13:
            r5.setGid(r0);
            return r5;
        L9:
            r9 = -1;
            goto L10
        L5:
            r7 = null;
            goto L6
        }
    }

    public static final class h implements TextWatcher {
        final /* synthetic */ InputDialog a;

        h(InputDialog r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r13) {
            if (r13 == null) goto L38;
            if (r13.length() <= 0) goto L7;
            boolean r4 = true;
        L8:
            if (r4 == true) goto L10;
            b r5 = InputDialog.c0(this.a);
            if (r5 == null) goto L35;
            r5.e2();
        L35:
            if (com.yy.base.utils.r.e(this.a.L0()) == true) goto L41;
            this.a.H1(true);
            InputDialog r2 = this.a;
            StringBuilder r6 = new StringBuilder();
        L40:
            r6.append('@');
            r6.append(this.a.L0());
            InputDialog.t0(r2, r6.toString());
        L42:
            InputDialog.P(this.a, false);
        L43:
            if (r13 != null) goto L45;
            return;
        L45:
            if (com.yy.base.utils.r.e(r13.toString()) == true) goto L49;
            InputDialog.h0(this.a).setData(null);
            return;
        L49:
            return;
        L41:
            this.a.H1(false);
            goto L42
        L10:
            if (com.yy.base.utils.r.e(InputDialog.e0(this.a)) == true) goto L18;
            String r7 = r13.toString();
            String r8 = InputDialog.e0(this.a);
            Intrinsics.e(r8);
            if (kotlin.text.h.U(r7, r8, false, 2, null) == false) goto L18;
            String r9 = r13.toString();
            String r10 = InputDialog.e0(this.a);
            Intrinsics.e(r10);
            if (kotlin.text.h.h0(r9, r10, 0, false, 6, null) != 0) goto L18;
            this.a.H1(true);
        L30:
            InputDialog.P(this.a, true);
        L18:
            if (kotlin.text.h.h0(r13.toString(), "@", 0, false, 6, null) != 0) goto L23;
            b r11 = InputDialog.c0(this.a);
            if (r11 == null) goto L23;
            r11.b2(r13.toString());
        L23:
            if (com.yy.base.utils.r.e(this.a.L0()) == true) goto L29;
            String r12 = r13.toString();
            String r14 = this.a.L0();
            Intrinsics.e(r14);
            if (kotlin.text.h.U(r12, r14, false, 2, null) == false) goto L29;
            if (kotlin.text.h.h0(r13.toString(), '@' + this.a.L0(), 0, false, 6, null) != 0) goto L29;
            this.a.H1(true);
            InputDialog.t0(this.a, '@' + this.a.L0());
        L29:
            InputDialog.t0(this.a, "");
            this.a.H1(false);
            goto L30
        L7:
            r4 = false;
            goto L8
        L38:
            if (com.yy.base.utils.r.e(this.a.L0()) == true) goto L41;
            this.a.H1(true);
            r2 = this.a;
            r6 = new StringBuilder();
            goto L40
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
            InputDialog.W(this.a).f(r1.toString());
        }
    }

    public static final class i implements com.yy.hiyo.emotion.base.d.f {
        final /* synthetic */ InputDialog a;

        i(InputDialog r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.emotion.base.d.f
        public void a(@NotNull com.yy.hiyo.emotion.base.emoji.a r4) {
            Intrinsics.checkNotNullParameter(r4, "emoji");
            RoomTrack r0 = RoomTrack.INSTANCE;
            c0 r1 = InputDialog.g0(this.a);
            if (r1 == null) goto L5;
            String r2 = r1.e();
        L6:
            r0.onFaceItemClick(r2, r4.a().toString(), "1");
            return;
        L5:
            r2 = null;
            goto L6
        }
    }

    public static final class j implements com.yy.hiyo.emotion.base.container.widget.a.InterfaceC1806a {
        final /* synthetic */ InputDialog a;

        j(InputDialog r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.emotion.base.container.widget.a.InterfaceC1806a
        public void u3(@NotNull com.yy.hiyo.emotion.base.container.page.c r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "pageEntity");
            if (Intrinsics.c(r5, InputDialog.b0(this.a)) == false) goto L6;
            com.yy.hiyo.channel.cbase.channelhiido.a.a.o4();
        L11:
            Iterator r7 = InputDialog.Y(this.a).iterator();
        L13:
            if (r7.hasNext() == false) goto L29;
            com.yy.hiyo.channel.component.bottombar.v2.bigface.b r1 = (com.yy.hiyo.channel.component.bottombar.v2.bigface.b) r7.next();
            if (Intrinsics.c(r1.b(), r5) == false) goto L13;
            com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("60089482").p("function_id", "bigface_pannel_show").p("tab_id", String.valueOf(r1.a().getTabId()));
            if (r1.a().getEmojiGoodsList().isEmpty() == false) goto L19;
            String r9 = "1";
        L20:
            com.yy.yylite.commonbase.hiido.a r10 = r8.p("pannel_type", r9);
            c0 r11 = InputDialog.g0(this.a);
            if (r11 == null) goto L23;
            String r12 = r11.e();
        L24:
            com.yy.yylite.commonbase.hiido.i.O(r10.p("room_id", r12));
            return;
        L23:
            r12 = null;
            goto L24
        L19:
            r9 = "2";
            goto L20
        L29:
            return;
        L6:
            if (Intrinsics.c(r5, InputDialog.d0(this.a)) == false) goto L9;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_hot_enter_click"));
            goto L11
        L9:
            if (Intrinsics.c(r5, InputDialog.V(this.a)) == false) goto L11;
            com.yy.hiyo.channel.cbase.channelhiido.a.a.V1();
            goto L11
        }
    }

    public static final class k implements FansBadgeContainer.c {
        final /* synthetic */ InputDialog a;

        k(InputDialog r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.fansbadge.FansBadgeContainer.c
        public void a(@NotNull FansBadgeBean r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            if (r3 == false) goto L8;
            c0 r4 = InputDialog.g0(this.a);
            if (r4 == null) goto L7;
            r4.x2(null);
        L7:
            InputDialog.S(this.a).d.s3(null);
        L12:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60041647").p("function_id", "medal_wear_pg_click"));
            return;
        L8:
            c0 r5 = InputDialog.g0(this.a);
            if (r5 == null) goto L11;
            r5.x2(r2);
        L11:
            InputDialog.S(this.a).d.s3(r2);
            goto L12
        }
    }

    public static final class l implements com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c {
        final /* synthetic */ InputDialog a;

        l(InputDialog r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c
        public void c() {
        }

        @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c
        public void n(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            if (InputDialog.i0(this.a) == null) goto L6;
            com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c r0 = InputDialog.i0(this.a);
            Intrinsics.e(r0);
            r0.n(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c
        public void p() {
            if (InputDialog.i0(this.a) == null) goto L6;
            com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c r0 = InputDialog.i0(this.a);
            Intrinsics.e(r0);
            r0.p();
            return;
        }
    }

    @SourceDebugExtension
    public static final class m implements com.yy.hiyo.emotion.base.container.widget.a.InterfaceC1806a {
        final /* synthetic */ Function1<com.yy.hiyo.emotion.base.container.page.c, Unit> a;
        final /* synthetic */ InputDialog b;

        /* JADX WARN: Multi-variable type inference failed */
        m(Function1<? super com.yy.hiyo.emotion.base.container.page.c, Unit> r1, InputDialog r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.emotion.base.container.widget.a.InterfaceC1806a
        public void u3(@NotNull com.yy.hiyo.emotion.base.container.page.c r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "pageEntity");
            this.a.invoke(r3);
            Iterator r5 = InputDialog.Y(this.b).iterator();
        L4:
            if (r5.hasNext() == false) goto L8;
            Object r0 = r5.next();
            if (Intrinsics.c(((com.yy.hiyo.channel.component.bottombar.v2.bigface.b) r0).b(), r3) == false) goto L4;
        L9:
            com.yy.hiyo.channel.component.bottombar.v2.bigface.b r1 = (com.yy.hiyo.channel.component.bottombar.v2.bigface.b) r0;
            if (r1 == null) goto L18;
            c0 r6 = InputDialog.g0(this.b);
            if (r6 == null) goto L19;
            r6.ca(r1);
            return;
        L19:
            return;
        L18:
            return;
        L8:
            r0 = null;
            goto L9
        }
    }

    @SourceDebugExtension
    public static final class n implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ InputDialog a;

        n(InputDialog r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            com.yy.base.logger.m.d("InputDialog", "onBarrageShow loadSvga error", new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r2) {
            YYSvgaImageView r3 = InputDialog.R(this.a);
            if (r3 == null) goto L5;
            r3.setPadding(0, 0, 0, 0);
        L5:
            YYSvgaImageView r4 = InputDialog.R(this.a);
            if (r4 == null) goto L9;
            r4.A();
            return;
        }
    }

    public static final class o implements com.yy.hiyo.emotion.base.gif.widget.b.InterfaceC1814b {
        o() {
        }

        @Override // com.yy.hiyo.emotion.base.gif.widget.b.InterfaceC1814b
        public void a() {
            com.yy.hiyo.channel.cbase.channelhiido.a.a.H1("2");
        }

        @Override // com.yy.hiyo.emotion.base.gif.widget.b.InterfaceC1814b
        public void b() {
            com.yy.hiyo.channel.cbase.channelhiido.a.a.I1("2");
        }

        @Override // com.yy.hiyo.emotion.base.gif.widget.b.InterfaceC1814b
        public void onShow() {
            com.yy.hiyo.channel.cbase.channelhiido.a.a.J1("2");
        }
    }

    public static final class p extends com.yy.appbase.util.n.a {
        final /* synthetic */ InputDialog k;

        p(InputDialog r1, View r2) {
            this.k = r1;
            super(r2);
        }

        public static /* synthetic */ void g(InputDialog r0) {
            j(r0);
        }

        public static /* synthetic */ void h(InputDialog r0) {
            i(r0);
        }

        private static final void i(InputDialog r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            InputDialog.u0(r1);
        }

        private static final void j(InputDialog r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            InputDialog.v0(r1);
        }

        @Override // com.yy.appbase.util.n.a
        public void d(boolean r3, int r4) {
            if (this.k.t1() == false) goto L5;
            return;
        L5:
            InputDialog.s0(this.k, false);
            InputDialog.r0(this.k, r3);
            if (r3 == false) goto L11;
            InputDialog.l0(this.k);
            InputDialog.m0(this.k);
            InputDialog.p0(this.k);
            d r5 = InputDialog.f0(this.k);
            if (r5 == null) goto L24;
            r5.a(r4);
            return;
        L24:
            return;
        L11:
            if (InputDialog.o0(this.k) == true) goto L18;
            if (InputDialog.n0(this.k) == true) goto L18;
            if (InputDialog.k0(this.k) == true) goto L18;
            this.k.dismiss();
        L18:
            if (InputDialog.o0(this.k) == false) goto L21;
            final InputDialog r6 = this.k;
            com.yy.base.taskexecutor.u.X(new t0(r6), 60);
        L21:
            if (InputDialog.k0(this.k) == false) goto L26;
            final InputDialog r7 = this.k;
            com.yy.base.taskexecutor.u.X(new u0(r7), 60);
            return;
        }
    }

    public static final class q implements com.yy.hiyo.emotion.base.container.page.e {
        final /* synthetic */ InputDialog a;
        final /* synthetic */ BigFaceTabInfoBean b;

        @SourceDebugExtension
        public static final class a implements com.yy.hiyo.channel.base.callback.bigface.d {
            private boolean a;
            final /* synthetic */ BigFaceTabInfoBean b;
            final /* synthetic */ InputDialog c;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bottombar.InputDialog$q$a$a, reason: collision with other inner class name */
            @SourceDebugExtension
            public static final class C1260a implements com.yy.socialplatformbase.callback.c {
                final /* synthetic */ InputDialog a;
                final /* synthetic */ a b;

                C1260a(InputDialog r1, a r2) {
                    this.a = r1;
                    this.b = r2;
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void a() {
                    com.yy.socialplatformbase.callback.b.i(this);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void b(com.yy.socialplatformbase.data.a r1) {
                    com.yy.socialplatformbase.callback.b.k(this, r1);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void c(long r1, long r3) {
                    com.yy.socialplatformbase.callback.b.d(this, r1, r3);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void d() {
                    com.yy.socialplatformbase.callback.b.e(this);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void e(long r1, long r3) {
                    com.yy.socialplatformbase.callback.b.f(this, r1, r3);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void f(long r1, long r3) {
                    com.yy.socialplatformbase.callback.b.h(this, r1, r3);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ Map g() {
                    return com.yy.socialplatformbase.callback.b.c(this);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public void h() {
                    com.yy.socialplatformbase.callback.b.n(this);
                    com.yy.base.logger.m.l("InputDialog", "loadAd onLoggingImpression", new Object[0]);
                    this.a.dismiss();
                    com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("60089482").p("function_id", "AD_bt_click");
                    c0 r2 = InputDialog.g0(this.a);
                    if (r2 == null) goto L5;
                    String r3 = r2.e();
                L6:
                    com.yy.yylite.commonbase.hiido.i.O(r1.p("room_id", r3).p("state_return", "1"));
                    this.b.e(false);
                    ((com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class)).YC(zc.c.b(), null);
                    return;
                L5:
                    r3 = null;
                    goto L6
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ String i() {
                    return com.yy.socialplatformbase.callback.b.b(this);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void j() {
                    com.yy.socialplatformbase.callback.b.o(this);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void k(com.yy.socialplatformbase.data.a r1) {
                    com.yy.socialplatformbase.callback.b.g(this, r1);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ int l() {
                    return com.yy.socialplatformbase.callback.b.a(this);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public void m() {
                    com.yy.socialplatformbase.callback.b.m(this);
                    com.yy.base.logger.m.l("InputDialog", "loadAd onInterstitialDisplayed", new Object[0]);
                }

                @Override // com.yy.socialplatformbase.callback.e
                public void n(@NotNull com.yy.socialplatformbase.data.a r3) {
                    Intrinsics.checkNotNullParameter(r3, "adEntity");
                    com.yy.base.logger.m.l("InputDialog", "loadAd onAdLoadSuccess", new Object[0]);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void onAdClicked() {
                    com.yy.socialplatformbase.callback.b.j(this);
                }

                @Override // com.yy.socialplatformbase.callback.e
                public void onError(int r3, @NotNull String r4) {
                    Intrinsics.checkNotNullParameter(r4, "error");
                    com.yy.base.logger.m.l("InputDialog", "loadAd load onError code " + r3 + " error " + r4, new Object[0]);
                    com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("60089482").p("function_id", "AD_bt_click");
                    c0 r0 = InputDialog.g0(this.a);
                    if (r0 == null) goto L5;
                    String r1 = r0.e();
                L6:
                    com.yy.yylite.commonbase.hiido.i.O(r5.p("room_id", r1).p("state_return", "0"));
                    this.b.e(false);
                    ToastUtils.n(this.a.getContext(), x0.k(R.string.tips_ad_operation_too_frequent));
                    return;
                L5:
                    r1 = null;
                    goto L6
                }

                @Override // com.yy.socialplatformbase.callback.c
                public void onInterstitialDismissed() {
                    com.yy.socialplatformbase.callback.b.l(this);
                    com.yy.base.logger.m.l("InputDialog", "loadAd onInterstitialDismissed", new Object[0]);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void onRewardedVideoClosed() {
                    com.yy.socialplatformbase.callback.b.p(this);
                }

                @Override // com.yy.socialplatformbase.callback.c
                public /* synthetic */ void onRewardedVideoCompleted() {
                    com.yy.socialplatformbase.callback.b.q(this);
                }
            }

            a(BigFaceTabInfoBean r1, InputDialog r2) {
                this.b = r1;
                this.c = r2;
            }

            @Override // com.yy.hiyo.channel.base.callback.bigface.d
            public void a(@Nullable String r3) {
                com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
                if (r0 == null) goto L7;
                com.yy.appbase.service.i0 r1 = (com.yy.appbase.service.i0) r0.U(com.yy.appbase.service.i0.class);
                if (r1 == null) goto L7;
                r1.nO(r3);
            L7:
                this.c.dismiss();
            }

            @Override // com.yy.hiyo.channel.base.callback.bigface.d
            public void b(@Nullable FaceDbBean r4) {
                b r0 = InputDialog.c0(this.c);
                if (r0 == null) goto L5;
                r0.Y7(r4);
            L5:
                if (r4 == null) goto L12;
                InputDialog r1 = this.c;
                RoomTrack r2 = RoomTrack.INSTANCE;
                c0 r3 = InputDialog.g0(r1);
                if (r3 == null) goto L9;
                String r5 = r3.e();
            L10:
                r2.onFaceItemClick(r5, r4.getFaceId(), "2");
                return;
            L9:
                r5 = null;
                goto L10
            }

            @Override // com.yy.hiyo.channel.base.callback.bigface.d
            public /* bridge */ /* synthetic */ void c(Long r3) {
                d(r3.longValue());
            }

            public void d(long r3) {
                String r4 = ((com.yy.hiyo.bigface.b) ServiceManagerProxy.c().U(com.yy.hiyo.bigface.b.class)).R8(r3).getJumpUrl();
                if (r4.length() != 0) goto L5;
                boolean r5 = true;
            L6:
                if (r5 == false) goto L12;
                if (this.b.getTabType() != ETabType.ETabAD.getValue()) goto L19;
                ToastUtils.q(this.c.getContext(), x0.k(R.string.tips_ad_viewed_limit), 0);
                return;
            L19:
                return;
            L12:
                if (this.b.getTabType() == ETabType.ETabAD.getValue()) goto L14;
                ((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).nO(r4);
                this.c.dismiss();
                return;
            L14:
                if (this.a == false) goto L16;
                return;
            L16:
                this.a = true;
                ((com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class)).cx(zc.c.b(), new C1260a(this.c, this));
                return;
            L5:
                r5 = false;
                goto L6
            }

            public final void e(boolean r1) {
                this.a = r1;
            }
        }

        q(InputDialog r1, BigFaceTabInfoBean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.emotion.base.container.page.e
        @NotNull
        public View a(@NotNull ViewGroup r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "container");
            com.yy.hiyo.channel.component.bigface.h r7 = new com.yy.hiyo.channel.component.bigface.h(InputDialog.Z(this.a), new a(this.b, this.a));
            r7.setBigFaceFilter(this.a.D0());
            c0 r8 = InputDialog.g0(this.a);
            String r0 = null;
            if (r8 == null) goto L5;
            String r9 = r8.e();
        L6:
            r7.setChannelId(r9);
            c0 r10 = InputDialog.g0(this.a);
            if (r10 == null) goto L9;
            int r11 = r10.ge();
        L10:
            r7.setUserRole(r11);
            c0 r12 = InputDialog.g0(this.a);
            if (r12 == null) goto L13;
            r0 = r12.z();
        L13:
            r7.setGid(r0);
            c0 r13 = InputDialog.g0(this.a);
            boolean r1 = false;
            if (r13 != null) goto L16;
        L18:
            if (r1 == false) goto L20;
            r7.setTabId(this.b.getTabId());
            r7.setTabType(this.b.getTabType());
            r7.setTabMode(true);
            r7.setShowNotAvailable(true);
        L20:
            return r7;
        L16:
            if (r13.qd() != true) goto L18;
            r1 = true;
            goto L18
        L9:
            r11 = -1;
            goto L10
        L5:
            r9 = null;
            goto L6
        }
    }

    static {
        d0 = new c(null);
    }

    public InputDialog(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        super(r3, R.style.cTransparentDialog);
        this.a = r3;
        q3 r4 = q3.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r4, "inflate(layoutInflater)");
        this.b = r4;
        this.c = kotlin.k.b(new InputDialog$mBarrageHandler$2(this));
        this.j = "";
        this.l = "";
        this.m = -1;
        this.s = true;
        this.A = true;
        this.f934J = new com.yy.hiyo.channel.component.bottombar.quickanswer.ui.g();
        this.O = new int[2];
        this.P = kotlin.k.b(new InputDialog$mBinder$2(this));
        this.Q = kotlin.k.b(InputDialog$lifecycleOwner$2.INSTANCE);
        this.R = kotlin.k.b(InputDialog$emojiDragGuide$2.INSTANCE);
        this.T = "";
        this.W = new InputDialog$dragGuideRunnable$1(this);
        this.X = new f(this);
        this.Y = new n0(this);
        this.Z = -1;
        this.a0 = new ArrayList();
        p1();
        this.b0 = new e(this);
    }

    private static final void A0(InputDialog r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        super.dismiss();
        YYSvgaImageView r0 = r1.t;
        if (r0 == null) goto L5;
        r0.I();
    L5:
        r1.G0().c();
        r1.E0().b();
        final Function0<Unit> r2 = r1.W;
        com.yy.base.taskexecutor.u.Z(new s0(r2));
    }

    public static /* synthetic */ void B(InputDialog r0, Function1 r1, Pair r2) {
        x1(r0, r1, r2);
    }

    private static final void B0(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    public static /* synthetic */ void C(Function0 r0) {
        e1(r0);
    }

    private final void C0(boolean r2) {
        YYImageView r0 = this.q;
        if (r0 == null) goto L7;
        r0.setEnabled(r2);
        return;
    }

    private final void C1(long r7) {
        com.yy.hiyo.emotion.base.c r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r7 > 0) goto L9;
        com.yy.hiyo.emotion.base.container.page.c r8 = this.F;
        if (r8 == null) goto L28;
    L8:
        r0.setCurrentPage(r8);
        return;
    L28:
        return;
    L9:
        Iterator<T> r1 = this.a0.iterator();
    L11:
        if (r1.hasNext() == false) goto L18;
        Object r2 = r1.next();
        if (((com.yy.hiyo.channel.component.bottombar.v2.bigface.b) r2).a().getTabId() != r7) goto L15;
        boolean r3 = true;
    L16:
        if (r3 == false) goto L11;
    L19:
        com.yy.hiyo.channel.component.bottombar.v2.bigface.b r4 = (com.yy.hiyo.channel.component.bottombar.v2.bigface.b) r2;
        if (r4 == null) goto L30;
        r8 = r4.b();
        goto L8
    L30:
        return;
    L15:
        r3 = false;
        goto L16
    L18:
        r2 = null;
        goto L19
    }

    public static /* synthetic */ void D(InputDialog r0, View r1) {
        r1(r0, r1);
    }

    public static /* synthetic */ void E(InputDialog r0) {
        v1(r0);
    }

    private final EmojiDragGuide E0() {
        return (EmojiDragGuide) this.R.getValue();
    }

    public static /* synthetic */ void F(InputDialog r0, LiveData r1, DialogInterface r2) {
        X1(r0, r1, r2);
    }

    private final com.yy.hiyo.mvp.base.x F0() {
        return (com.yy.hiyo.mvp.base.x) this.Q.getValue();
    }

    private final com.yy.hiyo.channel.component.barrage.b G0() {
        return (com.yy.hiyo.channel.component.barrage.b) this.c.getValue();
    }

    public static /* synthetic */ void H(InputDialog r0, View r1) {
        X0(r0, r1);
    }

    private final com.yy.base.event.kvo.helper.a H0() {
        return (com.yy.base.event.kvo.helper.a) this.P.getValue();
    }

    public static /* synthetic */ void I(InputDialog r0, List r1) {
        Y1(r0, r1);
    }

    public static /* synthetic */ void K(Function0 r0) {
        d1(r0);
    }

    public static /* synthetic */ void L(InputDialog r0) {
        Y0(r0);
    }

    public static /* synthetic */ void N(Function0 r0) {
        Q0(r0);
    }

    public static final /* synthetic */ void P(InputDialog r0, boolean r1) {
        r0.C0(r1);
    }

    private final void P0() {
        this.y = false;
        E0().b();
        final Function0<Unit> r0 = this.W;
        com.yy.base.taskexecutor.u.Z(new l0(r0));
        YYImageView r1 = this.p;
        if (r1 == null) goto L6;
        r1.setImageResource(R.drawable.icon_channel_emoji);
    L6:
        if (s1() == true) goto L8;
        return;
    L8:
        com.yy.hiyo.emotion.base.c r2 = this.h;
        if (r2 == null) goto L13;
        r2.setVisibility(8);
    L13:
        if (this.x == false) goto L15;
        return;
    L15:
        if (this.z == false) goto L17;
        return;
    L17:
        if (this.C == true) goto L22;
        dismiss();
        return;
    }

    private static final void Q0(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    public static final /* synthetic */ YYSvgaImageView R(InputDialog r0) {
        return r0.t;
    }

    private final void R0() {
        this.C = false;
        this.B = false;
        this.s = true;
        this.b.h.setRotation(-180.0f);
        FansBadgeContainer r0 = this.o;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
        return;
    }

    public static final /* synthetic */ q3 S(InputDialog r0) {
        return r0.b;
    }

    private final void S0() {
        com.yy.base.utils.a0.b(this.a, this.i);
    }

    public static final /* synthetic */ EmojiDragGuide T(InputDialog r0) {
        return r0.E0();
    }

    public static final /* synthetic */ com.yy.hiyo.emotion.base.c U(InputDialog r0) {
        return r0.h;
    }

    private final void U0(int r4) {
        c0 r0 = this.g;
        Boolean r1 = null;
        if (r0 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r0.Oa());
    L7:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L23;
        c0 r3 = this.g;
        boolean r5 = false;
        if (r3 != null) goto L11;
    L13:
        if (r5 == true) goto L18;
        if (r4 < 0) goto L16;
        this.Z = r4 + 1;
    L16:
        w0();
        c0 r6 = this.g;
        Intrinsics.e(r6);
        w1(r6);
        return;
    L18:
        if (this.F != null) goto L20;
        this.F = new com.yy.hiyo.emotion.base.container.page.c.a().b(R.drawable.icon_tab_face).d("icon_tab_face").e(new g(this)).a();
    L20:
        com.yy.hiyo.emotion.base.c r7 = this.h;
        if (r7 == null) goto L44;
        r7.lc(this.F);
        return;
    L44:
        return;
    L11:
        if (r3.qd() == true) goto L13;
        r5 = true;
        goto L13
    L23:
        c0 r8 = this.g;
        if (r8 == null) goto L27;
        r1 = Boolean.valueOf(r8.qd());
    L27:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L34;
        Iterator<T> r9 = this.a0.iterator();
    L30:
        if (r9.hasNext() == false) goto L47;
        com.yy.hiyo.channel.component.bottombar.v2.bigface.b r10 = (com.yy.hiyo.channel.component.bottombar.v2.bigface.b) r9.next();
        com.yy.hiyo.emotion.base.c r11 = this.h;
        if (r11 == null) goto L30;
        r11.wc(r10.b());
        goto L30
    L47:
        return;
    L34:
        com.yy.hiyo.emotion.base.c r12 = this.h;
        if (r12 == null) goto L46;
        r12.wc(this.F);
        return;
    L46:
        return;
    L5:
        r2 = null;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void U1(InputDialog r15, boolean r16, String r17, boolean r18, String r19, long r20, LiveData r22, boolean r23, long r24, BaseImMsg r26, int r27, Object r28) {
        if (r28 != null) goto L23;
        if ((r27 & 32) == 0) goto L7;
        LiveData r10 = null;
    L9:
        if ((r27 & 64) == 0) goto L11;
        boolean r11 = false;
    L13:
        if ((r27 & TJ.FLAG_FORCESSE3) == 0) goto L15;
        long r12 = -1;
    L17:
        if ((r27 & 256) == 0) goto L19;
        BaseImMsg r14 = null;
    L20:
        r15.S1(r16, r17, r18, r19, r20, r10, r11, r12, r14);
        return;
    L19:
        r14 = r26;
        goto L20
    L15:
        r12 = r24;
        goto L17
    L11:
        r11 = r23;
        goto L13
    L7:
        r10 = r22;
        goto L9
    L23:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showDialog");
    }

    public static final /* synthetic */ com.yy.hiyo.emotion.base.container.page.c V(InputDialog r0) {
        return r0.E;
    }

    private final void V0() {
        c0 r0 = this.g;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.ac());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == true) goto L9;
        com.yy.hiyo.emotion.base.container.page.c r2 = this.G;
        if (r2 == null) goto L22;
        com.yy.hiyo.emotion.base.c r3 = this.h;
        if (r3 == null) goto L23;
        r3.wc(r2);
        return;
    L23:
        return;
    L22:
        return;
    L9:
        if (this.G != null) goto L19;
        com.yy.hiyo.emotion.base.container.page.c r4 = com.yy.hiyo.emotion.base.d.a.c(this.a, this);
        this.G = r4;
        com.yy.hiyo.emotion.base.c r5 = this.h;
        if (r5 == null) goto L20;
        r5.lc(r4);
        return;
    L20:
        return;
    L19:
        return;
    L5:
        r1 = null;
        goto L7
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.barrage.b W(InputDialog r0) {
        return r0.G0();
    }

    private final void W0() {
        FixEditTextView r0 = this.i;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new h0(this));
    L5:
        FixEditTextView r1 = this.i;
        if (r1 == null) goto L8;
        Editable r2 = r1.getText();
    L10:
        if (com.yy.base.utils.r.e(r2) == false) goto L12;
        C0(false);
    L12:
        FixEditTextView r3 = this.i;
        if (r3 == null) goto L15;
        r3.addTextChangedListener(new h(this));
    L15:
        FixEditTextView r4 = this.i;
        if (r4 == null) goto L18;
        r4.setTextPasteCallback(new i0(this));
    L18:
        FixEditTextView r5 = this.i;
        if (r5 == null) goto L22;
        r5.setOnEditorActionListener(new j0(this));
        return;
    L22:
        return;
    L8:
        r2 = null;
        goto L10
    }

    public static final /* synthetic */ int X(InputDialog r0) {
        return r0.Z;
    }

    private static final void X0(InputDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.z = true;
        r0.P0();
    }

    private static final void X1(InputDialog r1, LiveData r2, DialogInterface r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        c0 r4 = r1.g;
        if (r4 == null) goto L5;
        r4.o8(a1.f().i());
    L5:
        c0 r5 = r1.g;
        if (r5 == null) goto L8;
        r5.f1(false);
    L8:
        ViewGroup r6 = r1.I0();
        if (r6 == null) goto L13;
        ViewTreeObserver r7 = r6.getViewTreeObserver();
        if (r7 == null) goto L13;
        r7.removeOnGlobalLayoutListener(r1.Y);
    L13:
        r1.S0();
        r1.P0();
        com.yy.appbase.util.n.a r8 = r1.w;
        if (r8 == null) goto L18;
        FixEditTextView r0 = r1.i;
        if (r0 == null) goto L18;
        com.yy.appbase.util.n.c(r0, r8);
    L18:
        b r9 = r1.f;
        if (r9 == null) goto L28;
        FixEditTextView r10 = r1.i;
        if (r10 == null) goto L26;
        Editable r11 = r10.getText();
        if (r11 == null) goto L26;
        String r12 = r11.toString();
        if (r12 == null) goto L26;
    L27:
        r9.p0(r12);
    L26:
        r12 = "";
    L28:
        if (r2 == null) goto L33;
        androidx.lifecycle.u<List<String>> r13 = r1.K;
        if (r13 == null) goto L34;
        Intrinsics.e(r13);
        r2.o(r13);
        r1.f934J.setData(null);
        return;
    L34:
        return;
    }

    public static final /* synthetic */ List Y(InputDialog r0) {
        return r0.a0;
    }

    private static final void Y0(InputDialog r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        FixEditTextView r0 = r4.i;
        Intrinsics.e(r0);
        int r1 = r0.getSelectionStart();
        FixEditTextView r5 = r4.i;
        Intrinsics.e(r5);
        Editable r6 = r5.getEditableText();
        ClipData r2 = q1.g(com.yy.base.g.b).getPrimaryClip();
        if (r2 == null) goto L5;
        ClipData.Item r3 = r2.getItemAt(0);
    L6:
        if (r3 != null) goto L8;
        return;
    L8:
        if (r2.getItemAt(0).getText() == null) goto L26;
        String r7 = r2.getItemAt(0).getText().toString();
        if (p1.E(r7) == false) goto L12;
        return;
    L12:
        EmojiManager r8 = EmojiManager.INSTANCE;
        SpannableString r9 = r8.getExpressionString(r8.replaceSelfEmojiForCode(r7));
        if (r1 >= 0) goto L15;
    L21:
        r6.append(r9);
        return;
    L15:
        if (r1 >= r6.length()) goto L21;
        r6.insert(r1, r9);     // Catch: Exception -> L19
        return;
    L19:
        e = move-exception;
        com.yy.base.logger.m.d("InputDialog", e.toString(), new Object[0]);
        goto L21
    L26:
        return;
    L5:
        r3 = null;
        goto L6
    }

    private static final void Y1(InputDialog r2, List r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.utils.r.f(r3) == false) goto L5;
    L4:
        r2.f934J.setData(null);
        return;
    L5:
        FixEditTextView r0 = r2.i;
        if (r0 == null) goto L12;
        Intrinsics.e(r0);
        if (r0.getText() == null) goto L12;
        FixEditTextView r1 = r2.i;
        Intrinsics.e(r1);
        if (com.yy.base.utils.r.e(r1.getText().toString()) == false) goto L4;
    L12:
        r2.f934J.setData(r3);
    }

    public static final /* synthetic */ Context Z(InputDialog r0) {
        return r0.a;
    }

    private static final boolean Z0(InputDialog r0, TextView r1, int r2, KeyEvent r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r2 != 6) goto L6;
        r0.S0();
        return true;
    L6:
        return false;
    }

    private final void Z1() {
        this.y = false;
        YYImageView r1 = this.p;
        if (r1 == null) goto L5;
        r1.setImageResource(R.drawable.icon_channel_emoji_pressed);
    L5:
        c1();
        com.yy.hiyo.emotion.base.c r2 = this.h;
        if (r2 == null) goto L9;
        r2.setVisibility(0);
    L9:
        F0().E0(Lifecycle.Event.ON_RESUME);
    }

    private final void a2() {
        this.C = true;
        this.B = false;
        this.s = false;
        this.b.h.setRotation(0.0f);
        c0 r1 = this.g;
        if (r1 == null) goto L13;
        List<FansBadgeBean> r2 = r1.b5();
        if (r2 == null) goto L13;
        FansBadgeContainer r3 = this.o;
        if (r3 == null) goto L10;
        r3.setVisibility(0);
    L10:
        FansBadgeContainer r0 = this.o;
        if (r0 == null) goto L13;
        r0.setFansBadgeList(r2);
    L13:
        y1();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60041647").p("function_id", "medal_wear_pg_show"));
    }

    public static final /* synthetic */ com.yy.hiyo.emotion.base.container.page.c b0(InputDialog r0) {
        return r0.G;
    }

    private final void b1() {
        FixEditTextView r0 = this.i;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.D != null) goto L11;
        com.yy.hiyo.emotion.base.d r1 = com.yy.hiyo.emotion.base.d.a;
        com.yy.hiyo.emotion.base.container.page.c r2 = r1.d(this.a, r1.g(r0, new i(this)));
        this.D = r2;
        com.yy.hiyo.emotion.base.c r3 = this.h;
        if (r3 == null) goto L12;
        r3.lc(r2);
        return;
    L12:
        return;
    }

    public static final /* synthetic */ b c0(InputDialog r0) {
        return r0.f;
    }

    private final void c1() {
        int r1 = -1;
        boolean r2 = false;
        if (this.h != null) goto L19;
        Context r3 = this.a;
        c0 r4 = this.g;
        if (r4 == null) goto L7;
        boolean r5 = r4.Na();
    L8:
        com.yy.hiyo.emotion.base.c r0 = new com.yy.hiyo.emotion.base.c(r3, r5);
        this.h = r0;
        r0.hc(new j(this));
        com.yy.hiyo.emotion.base.c r6 = this.h;
        if (r6 == null) goto L12;
        r6.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    L12:
        com.yy.hiyo.emotion.base.c r7 = this.h;
        if (r7 == null) goto L16;
        r7.setVisibility(8);
    L16:
        ViewGroup r8 = I0();
        if (r8 == null) goto L19;
        r8.addView(this.h);
        goto L19
    L7:
        r5 = false;
    L19:
        b1();
        com.yy.hiyo.emotion.base.c r9 = this.h;
        if (r9 == null) goto L22;
        r1 = r9.qc(this.D);
    L22:
        U0(r1);
        V0();
        l1();
        n1();
        com.yy.hiyo.emotion.base.c r10 = this.h;
        if (r10 == null) goto L26;
        r10.uc();
    L26:
        if (d1.g("key_emoji_drag_guide", false) == true) goto L35;
        c0 r11 = this.g;
        if (r11 != null) goto L30;
    L32:
        if (r2 == false) goto L36;
        final Function0<Unit> r12 = this.W;
        com.yy.base.taskexecutor.u.Z(new o0(r12));
        final Function0<Unit> r13 = this.W;
        com.yy.base.taskexecutor.u.X(new p0(r13), 2000);
        return;
    L36:
        return;
    L30:
        if (r11.Na() != true) goto L32;
        r2 = true;
        goto L32
    }

    private final void c2(final boolean r5) {
        FixEditTextView r0 = this.i;
        if (r0 == null) goto L6;
        r0.postDelayed(new q0(this, r5), 140);
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.emotion.base.container.page.c d0(InputDialog r0) {
        return r0.H;
    }

    private static final void d1(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    static /* synthetic */ void d2(InputDialog r0, boolean r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = true;
    L6:
        r0.c2(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showSoftKeyboard");
    }

    public static final /* synthetic */ String e0(InputDialog r0) {
        return r0.j;
    }

    private static final void e1(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void e2(InputDialog r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        FixEditTextView r0 = r3.i;
        if (r0 == null) goto L5;
        r0.requestFocus();
    L5:
        boolean r1 = com.yy.base.utils.a0.d(r3.a, r3.i);
        if (r1 == true) goto L9;
        if (r4 == false) goto L9;
        r3.c2(false);
        return;
    L9:
        com.yy.base.logger.m.l("InputDialog", "showSoftKeyboard fail isFailRetry " + r4 + " result " + r1, new Object[0]);
    }

    public static final /* synthetic */ d f0(InputDialog r0) {
        return r0.I;
    }

    public static final /* synthetic */ c0 g0(InputDialog r0) {
        return r0.g;
    }

    private final void g1() {
        c0 r0 = this.g;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == true) goto L10;
        return;
    L10:
        k1();
        this.b.f.setVisibility(0);
        FansBadgeView r2 = this.b.d;
        c0 r3 = this.g;
        if (r3 == null) goto L13;
        FansBadgeBean r4 = r3.A8();
    L14:
        r2.s3(r4);
        y1();
        this.b.h.setOnClickListener(this);
        return;
    L13:
        r4 = null;
        goto L14
    L5:
        if (r0.jb() != true) goto L7;
        goto L7
    }

    private final void g2(List<BigFaceTabInfoBean> r9) {
        Iterator<T> r0 = this.a0.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        com.yy.hiyo.channel.component.bottombar.v2.bigface.b r1 = (com.yy.hiyo.channel.component.bottombar.v2.bigface.b) r0.next();
        com.yy.hiyo.emotion.base.c r2 = this.h;
        if (r2 == null) goto L4;
        r2.wc(r1.b());
        goto L4
    L8:
        this.a0.clear();
        int r3 = this.Z;
        Iterator<T> r10 = r9.iterator();
    L10:
        if (r10.hasNext() == false) goto L35;
        BigFaceTabInfoBean r4 = (BigFaceTabInfoBean) r10.next();
        c0 r5 = this.g;
        boolean r6 = false;
        if (r5 != null) goto L14;
    L16:
        if (r6 == true) goto L10;
        com.yy.base.event.kvo.list.a<FaceDbBean> r7 = r4.getEmojiList();
        ArrayList r8 = new ArrayList();
        Iterator<FaceDbBean> r11 = r7.iterator();
    L20:
        if (r11.hasNext() == false) goto L25;
        FaceDbBean r12 = r11.next();
        FaceDbBean r13 = r12;
        com.yy.hiyo.channel.base.callback.bigface.a r14 = this.b0;
        Intrinsics.checkNotNullExpressionValue(r13, "it");
        if (r14.a(r13) == false) goto L20;
        r8.add(r12);
        goto L20
    L25:
        if (r4.isOffline() == false) goto L29;
        if (r4.getHasAvailable() == false) goto L10;
    L29:
        if (r8.isEmpty() == true) goto L10;
        com.yy.hiyo.emotion.base.container.page.c r15 = new com.yy.hiyo.emotion.base.container.page.c.a().c(r4.getIconUrl()).b(R.drawable.icon_tab_face).d(String.valueOf(r4.getTabId())).e(new q(this, r4)).a();
        com.yy.hiyo.emotion.base.c r16 = this.h;
        if (r16 == null) goto L34;
        r16.jc(r3, r15);
    L34:
        this.a0.add(new com.yy.hiyo.channel.component.bottombar.v2.bigface.b(r3, r4, r15));
        r3 = r3 + 1;
        goto L10
    L14:
        if (r5.bc(r4) != true) goto L16;
        r6 = true;
        goto L16
    L35:
        com.yy.hiyo.emotion.base.c r17 = this.h;
        if (r17 == null) goto L59;
        r17.uc();
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.bottombar.quickanswer.ui.g h0(InputDialog r0) {
        return r0.f934J;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c i0(InputDialog r0) {
        return r0.L;
    }

    public static final /* synthetic */ View j0(InputDialog r0) {
        return r0.d;
    }

    public static final /* synthetic */ boolean k0(InputDialog r0) {
        return r0.B;
    }

    private final void k1() {
        if (this.o != null) goto L16;
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        FansBadgeContainer r0 = new FansBadgeContainer(r2, null, 0, 6, null);
        this.o = r0;
        r0.setItemListener(new k(this));
        FansBadgeContainer r1 = this.o;
        if (r1 == null) goto L8;
        r1.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    L8:
        FansBadgeContainer r3 = this.o;
        if (r3 == null) goto L12;
        r3.setVisibility(8);
    L12:
        ViewGroup r4 = I0();
        if (r4 == null) goto L17;
        r4.addView(this.o);
        return;
    L17:
        return;
    }

    public static final /* synthetic */ void l0(InputDialog r0) {
        r0.P0();
    }

    private final void l1() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.EMOTICON_CONFIG);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.appbase.unifyconfig.config.EmoticonConfig");
        if (((com.yy.appbase.unifyconfig.config.q3) r0).a() == false) goto L16;
        c0 r1 = this.g;
        boolean r2 = false;
        if (r1 != null) goto L7;
    L9:
        if (r2 == false) goto L16;
        GifEventHandler r3 = new GifEventHandler();
        com.yy.hiyo.channel.cbase.channelhiido.a r4 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        r3.a(1, r4.J().p("function_id", "gif_lookup_back_click").p("picture_send_enter", "1"));
        r3.a(2, r4.J().p("function_id", "gif_lookup_clearup_click").p("picture_send_enter", "1"));
        r3.a(3, r4.J().p("function_id", "gif_lookup_click").p("picture_send_enter", "1"));
        if (this.E != null) goto L13;
        this.E = com.yy.hiyo.emotion.base.d.a.e(this.a, r3, this.X);
    L13:
        com.yy.hiyo.emotion.base.c r5 = this.h;
        if (r5 == null) goto L20;
        r5.lc(this.E);
        return;
    L20:
        return;
    L7:
        if (r1.I6() != true) goto L9;
        r2 = true;
    L16:
        com.yy.hiyo.emotion.base.c r6 = this.h;
        if (r6 == null) goto L22;
        r6.wc(this.E);
        return;
    }

    public static final /* synthetic */ void m0(InputDialog r0) {
        r0.R0();
    }

    public static final /* synthetic */ boolean n0(InputDialog r0) {
        return r0.s1();
    }

    private final void n1() {
        c0 r0 = this.g;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.Sd());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == true) goto L9;
        com.yy.hiyo.emotion.base.container.page.c r2 = this.H;
        if (r2 == null) goto L19;
        com.yy.hiyo.emotion.base.c r3 = this.h;
        if (r3 == null) goto L20;
        r3.wc(r2);
        return;
    L20:
        return;
    L19:
        return;
    L9:
        if (this.H != null) goto L17;
        com.yy.hiyo.emotion.base.d.a.k(new r0(this));
        return;
    L17:
        return;
    L5:
        r1 = null;
        goto L7
    }

    public static final /* synthetic */ boolean o0(InputDialog r0) {
        return r0.y;
    }

    private static final void o1(InputDialog r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        if ((!r2.isEmpty()) == false) goto L8;
        com.yy.hiyo.emotion.base.container.page.c r3 = com.yy.hiyo.emotion.base.d.a.f(r1.a, r1);
        r1.H = r3;
        com.yy.hiyo.emotion.base.c r0 = r1.h;
        if (r0 == null) goto L9;
        r0.pc(r3, r1.G);
        return;
    L9:
        return;
    }

    public static /* synthetic */ void p(InputDialog r0, List r1) {
        o1(r0, r1);
    }

    public static final /* synthetic */ void p0(InputDialog r0) {
        r0.y1();
    }

    private final void p1() {
        YYFrameLayout r0 = this.b.b();
        this.d = r0;
        Intrinsics.e(r0);
        setContentView(r0);
        F1(this.b.l);
        Window r1 = getWindow();
        Intrinsics.e(r1);
        r1.clearFlags(131072);
        Window r2 = getWindow();
        Intrinsics.e(r2);
        r2.setSoftInputMode(4);
        q3 r3 = this.b;
        this.i = r3.g;
        this.p = r3.j;
        this.q = r3.k;
        G1(r3.i);
        q3 r4 = this.b;
        this.t = r4.b;
        this.r = r4.o;
        YYLinearLayout r5 = r4.m.b();
        Intrinsics.checkNotNullExpressionValue(r5, "binding.layoutQuote.root");
        this.u = r5;
        ViewGroup r6 = null;
        if (r5 != null) goto L5;
        Intrinsics.x("quoteView");
        r5 = null;
    L5:
        View r7 = r5.findViewById(R.id.tv_quote);
        Intrinsics.checkNotNullExpressionValue(r7, "quoteView.findViewById(R.id.tv_quote)");
        this.v = (YYTextView) r7;
        ViewGroup r8 = this.u;
        if (r8 != null) goto L8;
        Intrinsics.x("quoteView");
    L9:
        r6.findViewById(R.id.btn_close).setOnClickListener(new g0(this));
        View r9 = this.r;
        Intrinsics.e(r9);
        r9.setOnClickListener(this);
        YYImageView r10 = this.p;
        Intrinsics.e(r10);
        r10.setOnClickListener(this);
        YYImageView r11 = this.q;
        Intrinsics.e(r11);
        r11.setOnClickListener(this);
        YYSvgaImageView r12 = this.t;
        if (r12 == null) goto L12;
        r12.setOnClickListener(this);
    L12:
        YYRecyclerView r13 = this.b.n;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.rvQuickMsg");
        r13.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        r13.setAdapter(this.f934J);
        this.f934J.w(new l(this));
        W0();
        return;
    L8:
        r6 = r8;
        goto L9
    }

    public static final /* synthetic */ void q0(InputDialog r0, boolean r1) {
        r0.U = r1;
    }

    public static /* synthetic */ void r(Function0 r0) {
        B0(r0);
    }

    public static final /* synthetic */ void r0(InputDialog r0, boolean r1) {
        r0.x = r1;
    }

    private static final void r1(InputDialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ViewGroup r3 = r1.u;
        if (r3 != null) goto L5;
        Intrinsics.x("quoteView");
        r3 = null;
    L5:
        com.yy.weight.extensions.k.E(r3);
        r1.O1(null);
        FixEditTextView r4 = r1.i;
        if (r4 == null) goto L9;
        r4.setText("");
        return;
    }

    public static /* synthetic */ boolean s(InputDialog r0, TextView r1, int r2, KeyEvent r3) {
        return Z0(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void s0(InputDialog r0, boolean r1) {
        r0.z = r1;
    }

    private final boolean s1() {
        com.yy.hiyo.emotion.base.c r0 = this.h;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        if (r0.getVisibility() != 0) goto L7;
        return true;
    L7:
        return false;
    }

    public static final /* synthetic */ void t0(InputDialog r0, String r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void u0(InputDialog r0) {
        r0.Z1();
    }

    public static /* synthetic */ void v(InputDialog r0, boolean r1) {
        e2(r0, r1);
    }

    public static final /* synthetic */ void v0(InputDialog r0) {
        r0.a2();
    }

    private static final void v1(InputDialog r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ViewGroup r0 = r2.I0();
        if (r0 == null) goto L5;
        r0.getLocationOnScreen(r2.O);
    L5:
        c0 r1 = r2.g;
        if (r1 == null) goto L9;
        r1.o8(r2.O[1]);
        return;
    }

    private final void w0() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        com.yy.hiyo.bigface.b r1 = (com.yy.hiyo.bigface.b) r0.U(com.yy.hiyo.bigface.b.class);
        if (r1 == null) goto L11;
        BigFaceModuleData r2 = r1.a();
        if (r2 == null) goto L12;
        H0().d(r2);
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void w1(c0 r5) {
        if (this.c0 == false) goto L5;
        return;
    L5:
        this.c0 = true;
        com.yy.base.logger.m.l("InputDialog", "observeNewBigFace " + this.c0, new Object[0]);
        final Function1<com.yy.hiyo.emotion.base.container.page.c, Unit> r0 = new InputDialog$observeNewBigFace$addRedDot$1(this);
        Function1<com.yy.hiyo.emotion.base.container.page.c, Unit> r1 = new InputDialog$observeNewBigFace$removeRedDot$1(this);
        com.yy.hiyo.emotion.base.c r2 = this.h;
        Intrinsics.e(r2);
        r2.hc(new m(r1, this));
        r5.l2().j(F0(), new f0(this, r0));
    }

    private final void x0() {
        S0();
        c0 r0 = this.g;
        if (r0 == null) goto L5;
        FansBadgeBean r1 = r0.A8();
    L6:
        if (r1 != null) goto L12;
        c0 r2 = this.g;
        if (r2 == null) goto L10;
        long r3 = r2.K();
        ((com.yy.hiyo.channel.anchorfansclub.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.anchorfansclub.b.class)).yq(r3);
    L10:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60041647").p("function_id", "speak_panel_entry_click"));
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void x1(InputDialog r9, Function1 r10, Pair r11) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        Intrinsics.checkNotNullParameter(r10, "$addRedDot");
        com.yy.base.logger.m.l("InputDialog", "hasNewBigFace " + r11, new Object[0]);
        if (com.yy.appbase.extension.a.a((Boolean) r11.getFirst()) == false) goto L20;
        Iterator r12 = ((Iterable) r11.getSecond()).iterator();
    L6:
        if (r12.hasNext() == false) goto L31;
        BigFaceTabInfoBean r0 = (BigFaceTabInfoBean) r12.next();
        Iterator<T> r2 = r9.a0.iterator();
    L9:
        if (r2.hasNext() == false) goto L16;
        Object r3 = r2.next();
        if (((com.yy.hiyo.channel.component.bottombar.v2.bigface.b) r3).a().getTabId() != r0.getTabId()) goto L13;
        boolean r4 = true;
    L14:
        if (r4 == false) goto L9;
    L17:
        com.yy.hiyo.channel.component.bottombar.v2.bigface.b r5 = (com.yy.hiyo.channel.component.bottombar.v2.bigface.b) r3;
        if (r5 == null) goto L6;
        r10.invoke(r5.b());
        goto L6
    L13:
        r4 = false;
        goto L14
    L16:
        r3 = null;
        goto L17
    L31:
        return;
    }

    private final void y0() {
        if (s1() == false) goto L5;
        d2(this, false, 1, null);
        this.y = false;
        return;
    L5:
        S0();
        this.y = true;
        z0(false);
        Z1();
    }

    private final void y1() {
        c0 r0 = this.g;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L10;
        return;
    L10:
        c0 r3 = this.g;
        if (r3 == null) goto L13;
        List<FansBadgeBean> r4 = r3.b5();
    L14:
        if (r4 != null) goto L16;
    L19:
        boolean r5 = true;
    L20:
        if (r5 == false) goto L32;
        c0 r6 = this.g;
        if (r6 != null) goto L24;
    L26:
        r1 = false;
    L28:
        if (r1 == false) goto L30;
        this.b.d.setOnClickListener(this);
        this.b.c.setText(x0.k(R.string.title_join_fans_club));
    L31:
        this.b.h.setVisibility(8);
    L33:
        this.b.h.setOnClickListener(this);
        return;
    L30:
        this.b.f.setVisibility(8);
        goto L31
    L24:
        if (r6.Zb() != true) goto L26;
    L32:
        this.b.d.setOnClickListener(null);
        this.b.c.setText(x0.k(R.string.title_current_fans_badge));
        this.b.h.setVisibility(0);
        goto L33
    L16:
        if (r4.isEmpty() == true) goto L19;
        r5 = false;
        goto L20
    L13:
        r4 = null;
        goto L14
    L5:
        if (r0.jb() != true) goto L7;
        r2 = true;
        goto L8
    }

    public static /* synthetic */ void z(InputDialog r0) {
        A0(r0);
    }

    private final void z0(boolean r1) {
        this.B = r1;
        if (r1 == true) goto L6;
        R0();
        return;
    L6:
        if (this.x == true) goto L9;
        a2();
    L9:
        if (s1() == false) goto L13;
        P0();
        return;
    }

    public final void B1() {
        FixEditTextView r0 = this.i;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        r0.setTextPasteCallback(null);
        com.yy.hiyo.emotion.base.gif.widget.b r1 = this.V;
        if (r1 == null) goto L7;
        r1.o();
    L7:
        this.V = null;
        this.i = null;
        this.L = null;
        this.f = null;
        this.g = null;
    L8:
        F0().E0(Lifecycle.Event.ON_DESTROY);
    }

    @NotNull
    public final com.yy.hiyo.channel.base.callback.bigface.a D0() {
        return this.b0;
    }

    public final void D1(int r2) {
        View r0 = this.r;
        if (r0 == null) goto L7;
        r0.setVisibility(r2);
        return;
    }

    public final void E1(boolean r2) {
        YYImageView r0 = this.p;
        if (r0 == null) goto L7;
        r0.setEnabled(r2);
        return;
    }

    public void F1(@Nullable ViewGroup r1) {
        this.N = r1;
    }

    @Override // com.yy.hiyo.emotion.base.customemoji.i
    public void G(@NotNull FavorItem r2) {
        Intrinsics.checkNotNullParameter(r2, "entity");
        b r0 = this.f;
        if (r0 == null) goto L6;
        r0.G(r2);
        return;
    }

    public void G1(@Nullable YYFrameLayout r1) {
        this.M = r1;
    }

    public void H1(boolean r1) {
        this.k = r1;
    }

    @Nullable
    public ViewGroup I0() {
        return this.N;
    }

    public void I1(@Nullable String r1) {
        this.l = r1;
    }

    @Nullable
    public YYFrameLayout J0() {
        return this.M;
    }

    public void J1(long r1) {
        this.m = r1;
    }

    public boolean K0() {
        return this.k;
    }

    public final void K1(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.f = r2;
    }

    @Nullable
    public String L0() {
        return this.l;
    }

    public final void L1(@NotNull c0 r5) {
        Intrinsics.checkNotNullParameter(r5, "presenter");
        this.g = r5;
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r6 = false;
    L8:
        if (r6 == false) goto L17;
        c0 r7 = this.g;
        if (r7 != null) goto L12;
    L14:
        r0 = false;
    L15:
        if (r0 == false) goto L17;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        com.yy.hiyo.emotion.base.gif.widget.b r8 = new com.yy.hiyo.emotion.base.gif.widget.b(r1, this.i, I0(), this.X);
        this.V = r8;
        Intrinsics.e(r8);
        r8.t(new o());
        return;
    L12:
        if (r7.F8() != true) goto L14;
    L17:
        com.yy.hiyo.emotion.base.gif.widget.b r9 = this.V;
        if (r9 == null) goto L22;
        r9.o();
        return;
    L22:
        return;
    L5:
        if (r5.La() != 1) goto L7;
        r6 = true;
        goto L8
    }

    public long M0() {
        return this.m;
    }

    public final void M1(@Nullable com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c r1) {
        this.L = r1;
    }

    @Nullable
    public BaseImMsg N0() {
        return this.n;
    }

    @NotNull
    public final String O0() {
        FixEditTextView r0 = this.i;
        if (r0 == null) goto L5;
        Editable r1 = r0.getText();
    L7:
        return String.valueOf(r1);
    L5:
        r1 = null;
        goto L7
    }

    public void O1(@Nullable BaseImMsg r1) {
        this.n = r1;
    }

    public final void P1(int r1) {
        this.S = r1;
    }

    public final void Q1(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.T = r2;
    }

    public final void R1(@NotNull SpannableString r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        FixEditTextView r0 = this.i;
        if (r0 == null) goto L5;
        r0.setText(r2);
    L5:
        FixEditTextView r1 = this.i;
        if (r1 == null) goto L9;
        r1.setSelection(r2.length());
        return;
    }

    @JvmOverloads
    public final void S1(boolean r4, @Nullable String r5, boolean r6, @Nullable String r7, long r8, @Nullable final LiveData<List<String>> r10, boolean r11, long r12, @Nullable BaseImMsg r14) {
        c0 r0 = this.g;
        boolean r1 = true;
        if (r0 == null) goto L5;
        r0.f1(true);
    L5:
        ViewGroup r2 = I0();
        if (r2 == null) goto L10;
        ViewTreeObserver r3 = r2.getViewTreeObserver();
        if (r3 == null) goto L10;
        r3.addOnGlobalLayoutListener(this.Y);
    L10:
        H1(r6);
        I1(r7);
        J1(r8);
        O1(r14);
        if ((this.a instanceof Activity) == false) goto L24;
        p r9 = new p(this, this.d);
        this.w = r9;
        Intrinsics.e(r9);
        r9.f(true);
        if (this.i == null) goto L24;
        if (TextUtils.isEmpty(r5) == true) goto L23;
        this.j = r5;
        if (r11 == false) goto L21;
        Intrinsics.e(r5);
        if (r5.length() <= 1) goto L21;
        SpannableString r13 = new SpannableString(r5);
        r13.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e("#ffc102")), 1, r5.length(), 17);
        FixEditTextView r15 = this.i;
        Intrinsics.e(r15);
        r15.setText(r13);
    L22:
        FixEditTextView r16 = this.i;
        Intrinsics.e(r16);
        Intrinsics.e(r5);
        r16.setSelection(r5.length());
    L21:
        FixEditTextView r17 = this.i;
        Intrinsics.e(r17);
        r17.setText(r5);
    L23:
        FixEditTextView r18 = this.i;
        Intrinsics.e(r18);
        r18.setDelKeyEventListener(this);
        FixEditTextView r19 = this.i;
        Intrinsics.e(r19);
        com.yy.appbase.util.n.d(r19, this.w);
    L24:
        setOnDismissListener(new e0(this, r10));
        if (r10 != null) goto L27;
    L30:
        if (r11 == false) goto L34;
        FixEditTextView r20 = this.i;
        if (r20 == null) goto L34;
        r20.append(com.yy.hiyo.channel.component.publicscreen.biz.a.a.c());
    L34:
        c0 r21 = this.g;
        if (r21 == null) goto L37;
        int r22 = r21.re();
    L38:
        FixEditTextView r23 = this.i;
        if (r23 == null) goto L42;
        r23.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(r22)});
    L42:
        show();
        YYImageView r24 = this.p;
        if (r24 == null) goto L50;
        c0 r25 = this.g;
        if (r25 == null) goto L48;
        boolean r26 = r25.V7();
    L49:
        r24.setEnabled(r26);
        goto L50
    L48:
        r26 = true;
    L50:
        ViewGroup r27 = null;
        YYTextView r28 = null;
        if (r4 == false) goto L64;
        Z1();
        if (r12 <= 0) goto L55;
        C1(r12);
    L65:
        c0 r29 = this.g;
        if (r29 != null) goto L68;
    L70:
        r1 = false;
    L71:
        if (r1 == false) goto L79;
        FixEditTextView r30 = this.i;
        if (r30 == null) goto L77;
        Editable r31 = r30.getText();
        if (r31 == null) goto L77;
        String r32 = r31.toString();
    L78:
        G0().j(r32);
    L77:
        r32 = null;
    L79:
        g1();
        ViewGroup r33 = this.u;
        if (r14 == null) goto L88;
        if (r33 != null) goto L83;
        Intrinsics.x("quoteView");
        r33 = null;
    L83:
        com.yy.weight.extensions.k.Y(r33);
        YYTextView r34 = this.v;
        if (r34 != null) goto L86;
        Intrinsics.x("quoteTv");
    L87:
        r28.setText(com.yy.hiyo.channel.cbase.publicscreen.d.a.a(r14));
        return;
    L86:
        r28 = r34;
        goto L87
    L88:
        if (r33 != null) goto L90;
        Intrinsics.x("quoteView");
    L91:
        com.yy.weight.extensions.k.E(r27);
        return;
    L90:
        r27 = r33;
        goto L91
    L68:
        if (r29.u6() != true) goto L70;
    L55:
        c0 r35 = this.g;
        int r36 = -1;
        if (r35 == null) goto L58;
        int r37 = r35.s1();
    L59:
        if (r37 <= 0) goto L65;
        c0 r38 = this.g;
        if (r38 == null) goto L63;
        r36 = r38.s1();
    L63:
        C1(r36);
        goto L65
    L58:
        r37 = -1;
        goto L59
    L64:
        d2(this, false, 1, null);
        goto L65
    L37:
        r22 = 500;
        goto L38
    L27:
        if (this.K != null) goto L29;
        this.K = new k0(this);
    L29:
        androidx.lifecycle.u<List<String>> r39 = this.K;
        Intrinsics.e(r39);
        r10.k(r39);
        goto L30
    }

    @Override // com.yy.hiyo.channel.component.barrage.b.a
    public void a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        c0 r0 = this.g;
        if (r0 == null) goto L6;
        r0.p7(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.barrage.b.a
    public void c() {
        dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        com.yy.base.taskexecutor.u.W(new m0(this));
    }

    @Override // com.yy.hiyo.channel.component.barrage.b.a
    public void e(boolean r6, @Nullable String r7, @NotNull String r8, int r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r8, "editHintContent");
        YYSvgaImageView r0 = this.t;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L12;
        YYSvgaImageView r2 = this.t;
        if (r2 == null) goto L12;
        com.yy.weight.extensions.k.Y(r2);
    L12:
        c0 r3 = this.g;
        if (r3 == null) goto L15;
        int r4 = r3.re();
    L16:
        FixEditTextView r5 = this.i;
        if (r5 == null) goto L24;
        InputFilter.LengthFilter[] r11 = new InputFilter.LengthFilter[1];
        if (r6 == true) goto L23;
        r9 = r4;
    L23:
        r11[0] = new InputFilter.LengthFilter(r9);
        r5.setFilters(r11);
    L24:
        FixEditTextView r12 = this.i;
        if (r12 == null) goto L27;
        r12.setText(EmojiManager.INSTANCE.getExpressionString(r7));
    L27:
        FixEditTextView r13 = this.i;
        if (r13 == null) goto L33;
        if (r7 == null) goto L31;
        int r14 = r7.length();
    L32:
        r13.setSelection(r14);
        goto L33
    L31:
        r14 = 0;
    L33:
        FixEditTextView r15 = this.i;
        if (r15 == null) goto L37;
        r15.setHint(r8);
    L37:
        int r16 = com.yy.base.utils.w0.d(5.0f);
        com.yy.base.logger.m.l("InputDialog", "onBarrageShow  " + r10, new Object[0]);
        if (r10 == false) goto L40;
        DyResLoader r17 = DyResLoader.a;
        YYSvgaImageView r18 = this.t;
        com.yy.hiyo.dyres.inner.d r19 = x2.l;
        Intrinsics.checkNotNullExpressionValue(r19, "icon_danmu");
        r17.k(r18, r19, new n(this));
    L46:
        YYSvgaImageView r20 = this.t;
        if (r20 == null) goto L50;
        r20.setPadding(r16, r16, r16, r16);
        return;
    L50:
        return;
    L40:
        YYSvgaImageView r21 = this.t;
        if (r21 == null) goto L46;
        if (r6 == false) goto L44;
        int r22 = R.drawable.icon_barrage_select;
    L45:
        r21.setImageResource(r22);
        goto L46
    L44:
        r22 = R.drawable.icon_barrage_nor;
        goto L45
    L15:
        r4 = 500;
        goto L16
    L5:
        if (r0.getVisibility() != 8) goto L7;
        r1 = true;
        goto L8
    }

    @Override // com.yy.weight.edit.FixEditTextView.b
    public void f(boolean r2) {
        FixEditTextView r3 = this.i;
        if (r3 == null) goto L10;
        Intrinsics.e(r3);
        if (TextUtils.isEmpty(r3.getText()) == true) goto L11;
        FixEditTextView r4 = this.i;
        Intrinsics.e(r4);
        String r5 = r4.getText().toString();
        String r0 = this.j;
        Intrinsics.e(r0);
        if (r5.equals(r0) == false) goto L12;
        FixEditTextView r6 = this.i;
        Intrinsics.e(r6);
        r6.setText("");
        H1(false);
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void f2(boolean r1) {
        if (r1 == false) goto L6;
        YYImageView r2 = this.p;
        if (r2 == null) goto L10;
        com.yy.weight.extensions.k.Z(r2);
        return;
    L10:
        return;
    L6:
        YYImageView r3 = this.p;
        if (r3 == null) goto L12;
        com.yy.weight.extensions.k.F(r3);
        return;
    }

    @Override // com.yy.hiyo.emotion.base.customemoji.i
    public void k() {
        dismiss();
        b r0 = this.f;
        if (r0 == null) goto L6;
        r0.k();
        return;
    }

    @Override // com.yy.hiyo.emotion.base.customemoji.i
    public void o(boolean r2, @NotNull com.yy.appbase.service.q r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        b r0 = this.f;
        if (r0 == null) goto L6;
        r0.o(r2, r3);
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View r21) {
        Intrinsics.checkNotNullParameter(r21, "v");
        if (r21.getId() != R.id.iv_emoji) goto L7;
        y0();
        com.yy.hiyo.emotion.base.gif.widget.b r1 = this.V;
        if (r1 == null) goto L111;
    L6:
        r1.dismiss();
        return;
    L111:
        return;
    L7:
        String r4 = null;
        Boolean r5 = null;
        r4 = null;
        boolean r6 = true;
        if (r21.getId() != R.id.iv_send_btn) goto L85;
        com.yy.hiyo.emotion.base.gif.widget.b r2 = this.V;
        if (r2 == null) goto L13;
        r2.dismiss();
    L13:
        if (com.yy.base.utils.network.g.N(this.a) == true) goto L16;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        return;
    L16:
        FixEditTextView r3 = this.i;
        if (r3 == null) goto L21;
        Editable r7 = r3.getText();
        if (r7 == null) goto L21;
        String r8 = r7.toString();
    L23:
        if (G0().i(r8) == false) goto L30;
        FixEditTextView r9 = this.i;
        if (r9 == null) goto L27;
        r9.setText("");
    L27:
        dismiss();
        return;
    L30:
        if (p1.E(r8) == true) goto L113;
        c0 r10 = this.g;
        if (r10 == null) goto L39;
        Intrinsics.e(r10);
        if (r10.Ob() <= 0) goto L39;
        c0 r11 = this.g;
        Intrinsics.e(r11);
        if (com.yy.appbase.util.v.c("inputSendMessage", r11.Ob()) == true) goto L39;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_im_send_duration), 0);
        return;
    L39:
        c0 r12 = this.g;
        if (r12 == null) goto L42;
        r12.oe(r8, K0(), L0(), M0(), N0());
    L42:
        c0 r14 = this.g;
        if (r14 == null) goto L49;
        int r15 = this.S;
        String r13 = this.T;
        if (r8 != null) goto L47;
        String r17 = "";
    L48:
        r14.y4(r15, r13, r17, M0());
        goto L49
    L47:
        r17 = r8;
    L49:
        FixEditTextView r16 = this.i;
        if (r16 == null) goto L53;
        r16.setText("");
    L53:
        if (this.A == false) goto L61;
        c0 r18 = this.g;
        if (r18 != null) goto L57;
    L59:
        boolean r19 = false;
    L60:
        if (r19 == true) goto L61;
    L68:
        dismiss();
    L69:
        c0 r20 = this.g;
        if (r20 != null) goto L72;
    L74:
        r6 = false;
    L75:
        if (r6 == false) goto L114;
        YYFrameLayout r22 = J0();
        if (r22 == null) goto L80;
        r22.setVisibility(8);
    L80:
        View r23 = this.r;
        if (r23 == null) goto L120;
        r23.setVisibility(0);
        return;
    L120:
        return;
    L114:
        return;
    L72:
        if (r20.La() != 1) goto L74;
    L57:
        if (r18.La() != 1) goto L59;
        r19 = true;
    L61:
        c0 r24 = this.g;
        if (r24 == null) goto L65;
        r5 = Boolean.valueOf(r24.J7());
    L65:
        if (com.yy.appbase.extension.a.a(r5) == true) goto L68;
        if (N0() == null) goto L69;
    L113:
        return;
    L21:
        r8 = null;
        goto L23
    L85:
        if (r21.getId() != R.id.view_else) goto L91;
        com.yy.hiyo.emotion.base.gif.widget.b r25 = this.V;
        if (r25 == null) goto L89;
        r25.dismiss();
    L89:
        dismiss();
        return;
    L91:
        if (r21.getId() != R.id.barrageSwitch) goto L99;
        FixEditTextView r26 = this.i;
        if (r26 == null) goto L97;
        Editable r27 = r26.getText();
        if (r27 == null) goto L97;
        r4 = r27.toString();
    L97:
        G0().h(r4);
        return;
    L99:
        if (r21.getId() != R.id.fansBadgeArrowIv) goto L108;
        if (this.s == false) goto L103;
        z0(true);
        S0();
    L104:
        r1 = this.V;
        if (r1 != null) goto L6;
        return;
    L103:
        z0(false);
        d2(this, false, 1, null);
        goto L104
    L108:
        if (Intrinsics.c(r21, this.b.d) == false) goto L119;
        x0();
        return;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        FixEditTextView r0 = this.i;
        if (r0 == null) goto L7;
        if (r0 == null) goto L8;
        r0.h();
        return;
    L8:
        return;
    }

    @Override // com.yy.hiyo.emotion.base.hotemoji.c
    public void q(@NotNull com.yy.hiyo.emotion.base.hotemoji.a r4) {
        Intrinsics.checkNotNullParameter(r4, "entity");
        b r0 = this.f;
        if (r0 == null) goto L5;
        r0.Y1(r4);
    L5:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_hot_emotion_click").p("message_sence", "2").p("emotion_url", r4.c));
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        super.show();
        Window r0 = getWindow();
        Intrinsics.e(r0);
        WindowManager.LayoutParams r1 = r0.getAttributes();
        r1.gravity = 80;
        r1.width = -1;
        r1.height = -2;
        Window r2 = getWindow();
        if (r2 == null) goto L7;
        View r3 = r2.getDecorView();
        if (r3 == null) goto L7;
        r3.setPadding(0, 0, 0, 0);
    L7:
        Window r4 = getWindow();
        if (r4 == null) goto L11;
        r4.setAttributes(r1);
    L11:
        ((com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class)).YC(zc.c.b(), null);
    }

    public final boolean t1() {
        return this.U;
    }

    @Override // com.yy.hiyo.channel.component.barrage.b.a
    @Nullable
    public com.yy.hiyo.channel.base.service.k u() {
        c0 r0 = this.g;
        if (r0 == null) goto L14;
        String r1 = r0.e();
        if (r1 == null) goto L15;
        com.yy.appbase.service.c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L16;
        com.yy.hiyo.channel.base.l r3 = (com.yy.hiyo.channel.base.l) r2.U(com.yy.hiyo.channel.base.l.class);
        if (r3 == null) goto L17;
        com.yy.hiyo.channel.base.service.j r4 = r3.tm(r1);
        if (r4 != null) goto L13;
        return null;
    L13:
        return r4.u();
    L17:
        return null;
    L16:
        return null;
    L15:
        return null;
    L14:
        return null;
    }

    @KvoMethodAnnotation(name = "bigface_tab_list", sourceClass = BigFaceModuleData.class)
    public void updateTabList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        List<BigFaceTabInfoBean> r3 = (List) r2.o();
        if (r3 == null) goto L6;
        g2(r3);
        return;
    }

    @Override // com.yy.hiyo.emotion.base.customemoji.i
    public void w(@NotNull com.yy.appbase.service.p r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        b r0 = this.f;
        if (r0 == null) goto L6;
        r0.w(r2);
        return;
    }
}
