package com.yy.im.module.room;

import android.content.ClipData;
import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q3;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.q1;
import com.yy.base.utils.x0;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.emotion.base.gif.GifEventHandler;
import com.yy.hiyo.emotion.base.gif.bean.GifSet;
import com.yy.im.module.room.game.pkgame.BottomGameTab;
import com.yy.im.ui.widget.EmojiEmotionsView;
import com.yy.weight.edit.FixEditTextView;
import java.util.List;
import net.ihago.im.srv.emoji.FavorItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class InputLayout extends YYLinearLayout implements View.OnClickListener, com.yy.hiyo.emotion.base.g.c, com.yy.hiyo.emotion.base.g.b, View.OnTouchListener, com.yy.hiyo.emotion.base.customemoji.i, com.yy.hiyo.emotion.base.hotemoji.c {
    private com.yy.hiyo.emotion.base.container.page.c A;
    private com.yy.hiyo.emotion.base.container.page.c B;
    private com.yy.hiyo.emotion.base.container.page.c C;
    private com.yy.hiyo.emotion.base.container.page.c D;
    private boolean E;
    private View F;
    private View G;
    private boolean H;
    private com.yy.hiyo.emotion.base.g I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private com.yy.hiyo.emotion.base.container.page.a f1011J;
    private l K;
    private View L;
    private com.yy.hiyo.emotion.base.gif.widget.b M;
    private com.yy.im.module.room.game.a N;
    private int O;
    private int P;
    private com.yy.im.module.room.game.panel.c Q;
    private final com.yy.hiyo.emotion.base.gif.d R;
    private ImageView a;
    private FixEditTextView b;
    private ImageView c;
    private ImageView d;
    private RecycleImageView f;
    private YYImageView g;
    private Animation h;
    private Animation i;
    private Animation j;
    private Animation k;
    private int l;
    private boolean m;
    private boolean n;
    private boolean o;
    boolean p;
    boolean q;
    boolean r;
    private int s;
    private m t;
    private long u;
    private boolean v;
    private com.yy.hiyo.emotion.base.c w;
    private com.yy.hiyo.emotion.base.container.page.c x;
    private com.yy.hiyo.emotion.base.container.page.c y;
    private com.yy.hiyo.emotion.base.container.page.c z;

    class a implements Animation.AnimationListener {
        final /* synthetic */ boolean a;
        final /* synthetic */ InputLayout b;

        a(InputLayout r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            ImageView r3 = InputLayout.P(this.b);
            if (this.a == false) goto L5;
        L8:
            int r0 = 8;
        L9:
            r3.setVisibility(r0);
            return;
        L5:
            if (InputLayout.O(this.b) == false) goto L8;
            r0 = 0;
            goto L9
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    class b implements Animation.AnimationListener {
        final /* synthetic */ boolean a;
        final /* synthetic */ InputLayout b;

        b(InputLayout r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            ImageView r3 = InputLayout.V(this.b);
            if (this.a == false) goto L5;
            int r0 = 0;
        L6:
            r3.setVisibility(r0);
            return;
        L5:
            r0 = 8;
            goto L6
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    class c implements com.yy.hiyo.emotion.base.gif.d {
        final /* synthetic */ InputLayout a;

        c(InputLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.emotion.base.gif.d
        public void a(boolean r2) {
            InputLayout.B(this.a, r2);
        }

        @Override // com.yy.hiyo.emotion.base.gif.d
        public void b(@NotNull GifSet r2) {
            if (InputLayout.u(this.a) == null) goto L6;
            InputLayout.u(this.a).kc(r2);
            return;
        }
    }

    class d implements com.yy.hiyo.emotion.base.gif.widget.b.InterfaceC1814b {
        final /* synthetic */ InputLayout a;

        d(InputLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.emotion.base.gif.widget.b.InterfaceC1814b
        public void a() {
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("scene_type", "1").p("function_id", "face_connect_face_click"));
        }

        @Override // com.yy.hiyo.emotion.base.gif.widget.b.InterfaceC1814b
        public void b() {
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("scene_type", "1").p("function_id", "face_connect_slither"));
        }

        @Override // com.yy.hiyo.emotion.base.gif.widget.b.InterfaceC1814b
        public void onShow() {
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("scene_type", "1").p("function_id", "face_connect_show"));
        }
    }

    class e implements com.yy.base.callback.a<List<com.yy.hiyo.emotion.base.hotemoji.a>> {
        final /* synthetic */ InputLayout a;

        e(InputLayout r1) {
            this.a = r1;
        }

        public void a(List<com.yy.hiyo.emotion.base.hotemoji.a> r1) {
            if (r1.isEmpty() == true) goto L6;
            InputLayout.N(this.a);
            return;
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(List<com.yy.hiyo.emotion.base.hotemoji.a> r1) {
            a(r1);
        }
    }

    class f implements com.yy.hiyo.emotion.base.container.page.e {
        final /* synthetic */ View a;
        final /* synthetic */ InputLayout b;

        f(InputLayout r1, View r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.emotion.base.container.page.e
        @Nullable
        public View a(@NotNull ViewGroup r1, int r2) {
            return this.a;
        }
    }

    class g implements TextWatcher {
        final /* synthetic */ InputLayout a;

        g(InputLayout r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r4) {
            if (InputLayout.T(this.a) > 0) goto L8;
            if (r4.length() <= 0) goto L8;
            InputLayout.V(this.a).setEnabled(true);
            InputLayout.X(this.a, false);
            InputLayout.Y(this.a, false);
            InputLayout.b0(this.a, true);
            return;
        L8:
            if (InputLayout.T(this.a) > 0) goto L10;
            return;
        L10:
            if (r4.length() > 0) goto L15;
            InputLayout.b0(this.a, false);
            InputLayout.V(this.a).setEnabled(false);
            InputLayout.X(this.a, true);
            InputLayout.Y(this.a, true);
            return;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
            InputLayout.U(this.a, r1.length());
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }
    }

    class h implements View.OnFocusChangeListener {
        final /* synthetic */ InputLayout a;

        h(InputLayout r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View r1, boolean r2) {
            if (r2 == true) goto L4;
            return;
        L4:
            if (InputLayout.u(this.a) == null) goto L8;
            InputLayout.u(this.a).z5();
            return;
        }
    }

    class i implements FixEditTextView.c {
        final /* synthetic */ InputLayout a;

        i(InputLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.edit.FixEditTextView.c
        public void a() {
            int r0 = InputLayout.c0(this.a).getSelectionStart();
            Editable r1 = InputLayout.c0(this.a).getEditableText();
            ClipData r2 = q1.g(com.yy.base.g.b).getPrimaryClip();
            if (r2 != null) goto L5;
            return;
        L5:
            if (r2.getItemAt(0) != null) goto L7;
            return;
        L7:
            if (r2.getItemAt(0).getText() == null) goto L21;
            String r3 = r2.getItemAt(0).getText().toString();
            if (p1.E(r3) == false) goto L11;
            return;
        L11:
            EmojiManager r4 = EmojiManager.INSTANCE;
            SpannableString r5 = r4.getExpressionString(r4.replaceSelfEmojiForCode(r3));
            if (r0 >= 0) goto L14;
        L17:
            r1.append(r5);
            return;
        L14:
            if (r0 >= r1.length()) goto L17;
            r1.insert(r0, r5);
            return;
        }
    }

    class j implements com.yy.hiyo.emotion.base.d.f {
        final /* synthetic */ InputLayout a;

        j(InputLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.emotion.base.d.f
        public void a(@NotNull com.yy.hiyo.emotion.base.emoji.a r4) {
            if (r4 == null) goto L5;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "emoticon_click").p("picture_send_enter", "2").p("emoticon_big_type", "1").p("emoticon_type", r4.a()));
            return;
        }
    }

    class k implements com.yy.hiyo.emotion.base.container.widget.a.InterfaceC1806a {
        final /* synthetic */ InputLayout a;

        k(InputLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.emotion.base.container.widget.a.InterfaceC1806a
        public void u3(@NotNull com.yy.hiyo.emotion.base.container.page.c r3, int r4) {
            if (InputLayout.d0(this.a) == null) goto L9;
            if (r3 != InputLayout.d0(this.a)) goto L9;
            InputLayout r5 = this.a;
            int r0 = 0;
        L7:
            InputLayout.A(r5, r0);
        L44:
            if (InputLayout.K(this.a) == null) goto L46;
            InputLayout.K(this.a).Sb(r3);
        L46:
            InputLayout r6 = this.a;
            InputLayout.M(r6, InputLayout.L(r6, InputLayout.z(r6)));
            return;
        L9:
            if (InputLayout.C(this.a) == null) goto L14;
            if (r3 != InputLayout.C(this.a)) goto L14;
            r5 = this.a;
            r0 = 5;
        L14:
            if (InputLayout.D(this.a) == null) goto L19;
            if (r3 != InputLayout.D(this.a)) goto L19;
            com.yy.im.module.room.utils.f.a.f();
            r5 = this.a;
            r0 = 2;
        L19:
            if (InputLayout.E(this.a) == null) goto L29;
            if (r3 != InputLayout.E(this.a)) goto L29;
            if (InputLayout.u(this.a) != null) goto L25;
        L27:
            r5 = this.a;
            r0 = 7;
            goto L7
        L25:
            if (InputLayout.u(this.a).M9(this.a.getContext()) == null) goto L27;
            InputLayout.u(this.a).M9(this.a.getContext()).hc();
        L29:
            if (InputLayout.F(this.a) == null) goto L34;
            if (r3 != InputLayout.F(this.a)) goto L34;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_hot_enter_click"));
            r5 = this.a;
            r0 = 3;
        L34:
            if (InputLayout.H(this.a) == null) goto L39;
            if (r3 != InputLayout.H(this.a)) goto L39;
            r5 = this.a;
            r0 = 1;
        L39:
            if (InputLayout.J(this.a) == null) goto L44;
            if (r3 != InputLayout.J(this.a)) goto L44;
            r5 = this.a;
            r0 = 4;
            goto L7
        }
    }

    public interface l {
        boolean E9(int r1, MotionEvent r2);

        boolean cd(int r1);
    }

    public interface m {
        boolean B3();

        void G(@NotNull FavorItem r1);

        void H6();

        void K8();

        com.yy.im.module.room.sticker.view.e M9(Context r1);

        void S2(String r1);

        void dc(@NotNull com.yy.hiyo.emotion.base.hotemoji.a r1);

        void e1(com.yy.im.module.room.data.a r1);

        void e7();

        void j0();

        void k();

        void kc(GifSet r1);

        void l7(boolean r1);

        View me(Context r1);

        void o(boolean r1, com.yy.appbase.service.q r2);

        void v4();

        void w(com.yy.appbase.service.p r1);

        void z5();
    }

    public InputLayout(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.p = true;
        this.q = true;
        this.s = -1;
        this.v = true;
        this.H = true;
        this.R = new c(this);
        y0(r2);
    }

    public InputLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.p = true;
        this.q = true;
        this.s = -1;
        this.v = true;
        this.H = true;
        this.R = new c(this);
        y0(r1);
    }

    static /* synthetic */ int A(InputLayout r0, int r1) {
        r0.P = r1;
        return r1;
    }

    private void A0() {
        m r0 = this.t;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.B3() == true) goto L7;
        return;
    L7:
        if (this.y != null) goto L9;
        this.y = com.yy.hiyo.emotion.base.d.a.c(getContext(), this);
    L9:
        this.w.lc(this.y);
    }

    static /* synthetic */ boolean B(InputLayout r0, boolean r1) {
        r0.E = r1;
        return r1;
    }

    private void B0() {
        this.w.hc(new k(this));
        if (this.v == true) goto L5;
        U0(j0(0));
        this.w.setCurrentPage(this.x);
        return;
    L5:
        if (this.f.getVisibility() != 0) goto L11;
        com.yy.hiyo.emotion.base.container.page.c r0 = this.C;
        if (r0 == null) goto L9;
        this.w.setCurrentPage(r0);
    L9:
        this.f.setVisibility(8);
        return;
    L11:
        if (d1.g("show_interactive_emotion", false) == true) goto L13;
        this.w.setCurrentPage(this.B);
        d1.u("show_interactive_emotion", true);
        int r1 = j0(5);
    L14:
        U0(r1);
        return;
    L13:
        this.w.setCurrentPage(this.x);
        r1 = j0(0);
        goto L14
    }

    static /* synthetic */ com.yy.hiyo.emotion.base.container.page.c C(InputLayout r0) {
        return r0.B;
    }

    private void C0() {
        m r0 = this.t;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.B3() == false) goto L9;
        com.yy.hiyo.emotion.base.d.a.k(new e(this));
        return;
    }

    static /* synthetic */ com.yy.hiyo.emotion.base.container.page.c D(InputLayout r0) {
        return r0.y;
    }

    private void D0() {
        this.c.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.a.setOnClickListener(this);
        this.b.addTextChangedListener(new g(this));
        this.b.setOnFocusChangeListener(new h(this));
        this.b.setTextPasteCallback(new i(this));
        View r0 = this.F;
        if (r0 == null) goto L5;
        r0.setOnClickListener(this);
    L5:
        View r1 = this.G;
        if (r1 == null) goto L9;
        r1.setOnClickListener(this);
        return;
    }

    static /* synthetic */ com.yy.hiyo.emotion.base.container.page.c E(InputLayout r0) {
        return r0.C;
    }

    static /* synthetic */ com.yy.hiyo.emotion.base.container.page.c F(InputLayout r0) {
        return r0.z;
    }

    private void G0() {
        this.L = findViewById(R.id.content_view);
        this.a = (ImageView) findViewById(R.id.iv_face);
        this.c = (ImageView) findViewById(R.id.iv_photo);
        this.b = (FixEditTextView) findViewById(R.id.et_input);
        this.d = (ImageView) findViewById(R.id.iv_send);
        this.f = (RecycleImageView) findViewById(R.id.iv_red_point);
        this.g = (YYImageView) findViewById(R.id.record_icon);
        this.f.setVisibility(8);
        k1(!this.o);
        com.yy.hiyo.emotion.base.g r0 = new com.yy.hiyo.emotion.base.g(this);
        this.I = r0;
        r0.c(this);
        this.I.d(this.b, this);
        if (com.yy.base.utils.r.e(this.b.getText()) == false) goto L5;
        this.d.setEnabled(false);
    L5:
        com.yy.hiyo.emotion.base.gif.widget.b r1 = new com.yy.hiyo.emotion.base.gif.widget.b(getContext(), this.b, this.L, this.R);
        this.M = r1;
        r1.t(new d(this));
        this.F = findViewById(R.id.mGameIcon);
        if (com.yy.base.env.a.e() == false) goto L8;
        this.F.setVisibility(8);
    L8:
        this.G = findViewById(R.id.giftIcon);
    }

    static /* synthetic */ com.yy.hiyo.emotion.base.container.page.c H(InputLayout r0) {
        return r0.A;
    }

    private void H0() {
    }

    static /* synthetic */ com.yy.hiyo.emotion.base.container.page.c J(InputLayout r0) {
        return r0.D;
    }

    static /* synthetic */ com.yy.hiyo.emotion.base.container.page.a K(InputLayout r0) {
        return r0.f1011J;
    }

    static /* synthetic */ int L(InputLayout r0, int r1) {
        return r0.j0(r1);
    }

    static /* synthetic */ void M(InputLayout r0, int r1) {
        r0.U0(r1);
    }

    private boolean M0() {
        return false;
    }

    static /* synthetic */ void N(InputLayout r0) {
        r0.e0();
    }

    private boolean N0() {
        return this.p;
    }

    static /* synthetic */ boolean O(InputLayout r0) {
        return r0.N0();
    }

    static /* synthetic */ ImageView P(InputLayout r0) {
        return r0.c;
    }

    private boolean P0() {
        return this.q;
    }

    private /* synthetic */ void Q0(com.yy.im.module.room.data.a r2) {
        m r0 = this.t;
        if (r0 == null) goto L6;
        r0.e1(r2);
        return;
    }

    private /* synthetic */ View R0(ViewGroup r3, int r4) {
        EmojiEmotionsView r5 = new EmojiEmotionsView(getContext(), this.b, 1);
        r5.setEmojiEmotionCallback(new com.yy.im.module.room.l(this));
        return r5;
    }

    static /* synthetic */ int T(InputLayout r0) {
        return r0.l;
    }

    static /* synthetic */ int U(InputLayout r0, int r1) {
        r0.l = r1;
        return r1;
    }

    private void U0(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "emotion_act").p("emotion_tab_show", String.valueOf(r4)));
    }

    static /* synthetic */ ImageView V(InputLayout r0) {
        return r0.d;
    }

    private void W0() {
        com.yy.hiyo.emotion.base.d r0 = com.yy.hiyo.emotion.base.d.a;
        com.yy.hiyo.emotion.base.container.page.c r1 = r0.d(getContext(), r0.g(this.b, new j(this)));
        this.x = r1;
        this.w.lc(r1);
        z0();
        A0();
        C0();
        q3 r2 = (q3) UnifyConfig.INSTANCE.getConfigData(BssCode.EMOTICON_CONFIG);
        if (r2 != null) goto L5;
    L11:
        g0();
        H0();
        this.w.uc();
        B0();
        return;
    L5:
        if (r2.a() == false) goto L11;
        m r3 = this.t;
        if (r3 == null) goto L11;
        if (r3.B3() == false) goto L11;
        GifEventHandler r4 = new GifEventHandler();
        r4.a(1, com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gif_lookup_back_click").p("picture_send_enter", "2"));
        r4.a(2, com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gif_lookup_clearup_click").p("picture_send_enter", "2"));
        r4.a(3, com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gif_lookup_click").p("picture_send_enter", "2"));
        com.yy.hiyo.emotion.base.container.page.c r5 = r0.e(getContext(), r4, this.R);
        this.D = r5;
        this.w.lc(r5);
        goto L11
    }

    static /* synthetic */ void X(InputLayout r0, boolean r1) {
        r0.k1(r1);
    }

    static /* synthetic */ void Y(InputLayout r0, boolean r1) {
        r0.b1(r1);
    }

    static /* synthetic */ void b0(InputLayout r0, boolean r1) {
        r0.l1(r1);
    }

    private void b1(boolean r2) {
        View r3 = this.F;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.setVisibility(8);
    }

    static /* synthetic */ FixEditTextView c0(InputLayout r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.hiyo.emotion.base.container.page.c d0(InputLayout r0) {
        return r0.x;
    }

    private void e0() {
        if (this.z != null) goto L5;
        this.z = com.yy.hiyo.emotion.base.d.a.f(getContext(), this);
    L5:
        this.w.pc(this.z, this.y);
        if (this.P <= 3) goto L9;
        com.yy.hiyo.emotion.base.c r0 = this.w;
        r0.setCurrentPagePosition(r0.getCurrentPagePosition() + 1);
        return;
    }

    private void g0() {
        if (this.v == true) goto L5;
        return;
    L5:
        com.yy.hiyo.emotion.base.container.page.c r0 = new com.yy.hiyo.emotion.base.container.page.c.a().b(R.drawable.im_emoji_emotion_interactive_tag).e(new com.yy.im.module.room.k(this)).a();
        this.B = r0;
        this.w.lc(r0);
    }

    private int getLayout() {
        return R.layout.layout_im_room_bottom_new;
    }

    private void h0() {
        f0();
        m r0 = this.t;
        if (r0 == null) goto L6;
        r0.j0();
        return;
    }

    private void i1() {
        if (M0() == false) goto L12;
        ImageView r0 = this.c;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.getVisibility() != 0) goto L9;
        return;
    L9:
        if (N0() == false) goto L15;
        this.c.setVisibility(0);
        return;
    L15:
        return;
    }

    private int j0(int r3) {
        if (r3 != 0) goto L5;
        return 1;
    L5:
        if (r3 != 1) goto L7;
        return 2;
    L7:
        if (r3 != 2) goto L9;
        return 3;
    L9:
        if (r3 != 3) goto L11;
        return 4;
    L11:
        if (r3 == 4) goto L20;
        if (r3 != 5) goto L14;
        return 6;
    L14:
        if (r3 == 7) goto L17;
        return 0;
    L17:
        return 7;
    L20:
        return 5;
    }

    private void k0() {
        m r0 = this.t;
        if (r0 == null) goto L6;
        r0.K8();
    L6:
        if (this.O != 2) goto L8;
        r0();
        return;
    L8:
        d1(0);
    }

    private void k1(boolean r4) {
        this.n = r4;
        if (this.t != null) goto L6;
        return;
    L6:
        if (this.m == false) goto L13;
        if (r4 == false) goto L13;
        if (P0() == false) goto L13;
        this.d.setVisibility(8);
        this.g.setVisibility(0);
        m r5 = this.t;
        if (r5 == null) goto L15;
        r5.H6();
        return;
    L15:
        return;
    L13:
        this.d.setVisibility(0);
        this.g.setVisibility(8);
    }

    private void l1(boolean r5) {
        if (M0() == true) goto L5;
        return;
    L5:
        if (r5 == false) goto L14;
        if (this.h != null) goto L9;
        this.h = AnimationUtils.loadAnimation(getContext(), R.anim.im_img_btn_exit);
    L9:
        Animation r0 = this.h;
        if (this.k != null) goto L12;
        this.k = AnimationUtils.loadAnimation(getContext(), R.anim.im_send_btn_enter);
    L12:
        Animation r1 = this.k;
    L20:
        r0.setAnimationListener(new a(this, r5));
        r1.setAnimationListener(new b(this, r5));
        if (N0() == false) goto L23;
        this.c.setVisibility(0);
    L24:
        this.c.startAnimation(r0);
        this.d.setVisibility(0);
        this.d.startAnimation(r1);
        return;
    L23:
        this.c.setVisibility(8);
        goto L24
    L14:
        if (this.i != null) goto L16;
        this.i = AnimationUtils.loadAnimation(getContext(), R.anim.im_img_btn_enter);
    L16:
        r0 = this.i;
        if (this.j != null) goto L19;
        this.j = AnimationUtils.loadAnimation(getContext(), R.anim.im_send_btn_exit);
    L19:
        r1 = this.j;
        goto L20
    }

    public static /* synthetic */ View r(InputLayout r0, ViewGroup r1, int r2) {
        return r0.R0(r1, r2);
    }

    public static /* synthetic */ void s(InputLayout r0, com.yy.im.module.room.data.a r1) {
        r0.Q0(r1);
    }

    static /* synthetic */ m u(InputLayout r0) {
        return r0.t;
    }

    private void y0(Context r2) {
        View.inflate(r2, getLayout(), this);
        setOrientation(1);
        G0();
        D0();
    }

    static /* synthetic */ int z(InputLayout r0) {
        return r0.P;
    }

    private void z0() {
        m r0 = this.t;
        if (r0 == null) goto L11;
        View r1 = r0.me(getContext());
        if (r1 != null) goto L7;
        return;
    L7:
        if (this.A != null) goto L9;
        this.A = new com.yy.hiyo.emotion.base.container.page.c.a().b(R.drawable.icon_tab_face).e(new f(this, r1)).a();
    L9:
        this.w.lc(this.A);
        return;
    }

    @Override // com.yy.hiyo.emotion.base.customemoji.i
    public void G(@NotNull FavorItem r2) {
        m r0 = this.t;
        if (r0 == null) goto L6;
        r0.G(r2);
        return;
    }

    @Override // com.yy.hiyo.emotion.base.g.b
    public void Gc() {
        r0();
        v0();
        u0();
    }

    @Override // com.yy.hiyo.emotion.base.g.b
    public void H4(View r2) {
        if (M0() == true) goto L5;
        this.a.setBackgroundResource(R.drawable.im_bottom_emoji_icon);
    L5:
        this.O = 0;
        this.w.onWindowInvisible();
    }

    public boolean J0() {
        com.yy.im.module.room.game.panel.c r0 = this.Q;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        return true;
    }

    public boolean K0() {
        return this.E;
    }

    public void S0(boolean r1) {
        if (r1 == false) goto L5;
        s0();
        return;
    L5:
        if (this.b.getText().length() <= 0) goto L9;
        i1();
        return;
    }

    public void T0(int r3) {
        boolean r0 = true;
        if (r3 != 1) goto L5;
    L4:
        this.o = r0;
    L7:
        int r1 = this.s;
        if (r1 == (-1)) goto L10;
        if (r1 != r3) goto L10;
        return;
    L10:
        this.s = r3;
        k1(this.n);
        return;
    L5:
        if (r3 != 0) goto L7;
        r0 = false;
        goto L4
    }

    public void X0() {
        Gc();
        this.I.l();
    }

    public void Y0(boolean r2) {
        RecycleImageView r0 = this.f;
        if (r0 == null) goto L9;
        if (r2 == false) goto L6;
        int r3 = 0;
    L7:
        r0.setVisibility(r3);
        return;
    L6:
        r3 = 8;
        goto L7
    }

    public void Z0() {
        com.yy.hiyo.emotion.base.gif.widget.b r0 = this.M;
        if (r0 == null) goto L6;
        r0.k();
        return;
    }

    public void c1() {
        if (this.F != null) goto L5;
        return;
    L5:
        if (com.yy.base.env.a.e() == true) goto L9;
        this.H = true;
        this.F.setVisibility(0);
        return;
    }

    public void d1(int r1) {
    }

    public void e1(boolean r2) {
        if (r2 == false) goto L4;
        View r3 = this.G;
        int r0 = 0;
    L5:
        r3.setVisibility(r0);
        return;
    L4:
        r3 = this.G;
        r0 = 8;
        goto L5
    }

    public void f0() {
        v0();
        l0();
        r0();
    }

    @Override // com.yy.hiyo.emotion.base.g.b
    public void f3(View r2) {
        s0();
        if (M0() == true) goto L5;
        this.a.setBackgroundResource(R.drawable.input_face_active);
    L5:
        this.O = 1;
        this.w.onWindowRealVisible();
    }

    public void g1() {
        r5();
        this.I.m(true);
    }

    public String getContent() {
        FixEditTextView r0 = this.b;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getText().toString();
    }

    public int getCurrentPageType() {
        return this.P;
    }

    public com.yy.hiyo.emotion.base.g getEmoticonHandler() {
        return this.I;
    }

    public com.yy.im.module.room.game.pkgame.c getGameListTab() {
        com.yy.im.module.room.game.panel.c r0 = this.Q;
        if (r0 != null) goto L5;
        return null;
    L5:
        View r1 = r0.r(0);
        if ((r1 instanceof BottomGameTab) == true) goto L8;
        return null;
    L8:
        return (BottomGameTab) r1;
    }

    public Rect getRecordIconRect() {
        Rect r0 = new Rect();
        if (this.g.getVisibility() != 0) goto L5;
        this.g.getGlobalVisibleRect(r0);
    L5:
        return r0;
    }

    public int getViewState() {
        return this.O;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.emotion.base.customemoji.i
    public void k() {
        m r0 = this.t;
        if (r0 == null) goto L6;
        r0.k();
        return;
    }

    public void l0() {
        if (this.O != 1) goto L6;
        this.I.j();
        return;
    }

    @Override // com.yy.hiyo.emotion.base.g.c
    public void m() {
        com.yy.hiyo.emotion.base.c r0 = new com.yy.hiyo.emotion.base.c(getContext());
        this.w = r0;
        r0.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        addView(this.w);
        this.I.k(this.w);
        W0();
    }

    public void m0() {
        com.yy.hiyo.emotion.base.gif.widget.b r0 = this.M;
        if (r0 == null) goto L6;
        r0.o();
        return;
    }

    @Override // com.yy.hiyo.emotion.base.customemoji.i
    public void o(boolean r2, @NotNull com.yy.appbase.service.q r3) {
        m r0 = this.t;
        if (r0 == null) goto L6;
        r0.o(r2, r3);
        return;
    }

    public void o0() {
        View r0 = this.F;
        if (r0 == null) goto L6;
        this.H = false;
        r0.setVisibility(8);
        return;
    }

    public void o1(boolean r2) {
        if (r2 == false) goto L6;
        FixEditTextView r3 = this.b;
        if (r3 == null) goto L11;
        int r0 = R.string.im_input_mask_match_hint;
    L9:
        r3.setHint(x0.k(r0));
        return;
    L11:
        return;
    L6:
        r3 = this.b;
        if (r3 == null) goto L12;
        r0 = R.string.tips_input_hint;
        goto L9
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r7) {
        int r8 = r7.getId();
        l r0 = this.K;
        if (r0 == null) goto L8;
        if (r0.cd(r8) == false) goto L8;
        return;
    L8:
        if (r8 != R.id.iv_send) goto L14;
        m r9 = this.t;
        if (r9 == null) goto L37;
        r9.S2(this.b.getText().toString());
    L12:
        this.t.z5();
        return;
    L37:
        return;
    L14:
        if (r8 != R.id.iv_photo) goto L21;
        long r1 = System.currentTimeMillis();
        if ((r1 - this.u) <= 1000) goto L39;
        this.u = r1;
        m r10 = this.t;
        if (r10 == null) goto L40;
        r10.e7();
        goto L12
    L40:
        return;
    L39:
        return;
    L21:
        if (r8 != R.id.et_input) goto L26;
        m r11 = this.t;
        if (r11 == null) goto L41;
        r11.v4();
        goto L12
    L41:
        return;
    L26:
        if (r8 != R.id.iv_face) goto L31;
        com.yy.hiyo.emotion.base.g r12 = this.I;
        if (r12 == null) goto L42;
        r12.j();
        return;
    L42:
        return;
    L31:
        if (r8 != R.id.mGameIcon) goto L34;
        k0();
        return;
    L34:
        if (r8 != R.id.giftIcon) goto L45;
        h0();
        return;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r3, MotionEvent r4) {
        if (r3 != this.b) goto L10;
        l r0 = this.K;
        if (r0 != null) goto L7;
        return false;
    L7:
        if (r0.E9(r3.getId(), r4) == false) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    public void p1(boolean r1, boolean r2, boolean r3) {
        this.p = r1;
        this.r = r3;
        this.q = r2;
        if (r1 == true) goto L5;
        this.c.setVisibility(8);
    L5:
        if (r2 == true) goto L8;
        this.g.setVisibility(8);
        return;
    }

    @Override // com.yy.hiyo.emotion.base.hotemoji.c
    public void q(@NotNull com.yy.hiyo.emotion.base.hotemoji.a r4) {
        m r0 = this.t;
        if (r0 == null) goto L6;
        r0.dc(r4);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_hot_emotion_click").p("message_sence", "1").p("emotion_url", r4.c));
        return;
    }

    public void r0() {
        com.yy.im.module.room.game.panel.c r0 = this.Q;
        if (r0 == null) goto L5;
        r0.setVisibility(8);
        this.Q.s();
    L5:
        this.O = 0;
        m r1 = this.t;
        if (r1 == null) goto L9;
        r1.l7(false);
        return;
    }

    @Override // com.yy.hiyo.emotion.base.g.b
    public void r5() {
        r0();
        l0();
        u0();
        this.O = 3;
    }

    public void s0() {
        M0();
    }

    public void setGameOperationListener(com.yy.im.module.room.game.a r1) {
        this.N = r1;
    }

    public void setInputInterceptor(l r1) {
        this.K = r1;
    }

    public void setInputLayoutCallback(m r1) {
        this.t = r1;
        if (r1 == null) goto L6;
        k1(this.n);
        return;
    }

    public void setPageSelectListener(com.yy.hiyo.emotion.base.container.page.a r1) {
        this.f1011J = r1;
    }

    public void setRecordValid(boolean r1) {
        this.m = r1;
        k1(r1);
    }

    public void setText(CharSequence r2) {
        this.b.setText(r2);
        this.b.setSelection(r2.length());
    }

    public void u0() {
    }

    public void v0() {
        this.I.g();
    }

    @Override // com.yy.hiyo.emotion.base.customemoji.i
    public void w(@NotNull com.yy.appbase.service.p r2) {
        m r0 = this.t;
        if (r0 == null) goto L6;
        r0.w(r2);
        return;
    }

    public void w0() {
        this.v = false;
        com.yy.hiyo.emotion.base.c r0 = this.w;
        if (r0 == null) goto L6;
        r0.wc(this.B);
        this.w.uc();
        return;
    }
}
