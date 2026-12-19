package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import com.live.party.R;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class AlertController {
    NestedScrollView A;
    private int B;
    private Drawable C;
    private ImageView D;
    private TextView E;
    private TextView F;
    private View G;
    ListAdapter H;
    int I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f801J;
    private int K;
    int L;
    int M;
    int N;
    int O;
    private boolean P;
    private int Q;
    Handler R;
    private final View.OnClickListener S;
    private final Context a;
    final androidx.appcompat.app.g b;
    private final Window c;
    private final int d;
    private CharSequence e;
    private CharSequence f;
    ListView g;
    private View h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private boolean n;
    Button o;
    private CharSequence p;
    Message q;
    private Drawable r;
    Button s;
    private CharSequence t;
    Message u;
    private Drawable v;
    Button w;
    private CharSequence x;
    Message y;
    private Drawable z;

    public static class RecycleListView extends ListView {
        private final int a;
        private final int b;

        public RecycleListView(Context r2, AttributeSet r3) {
            super(r2, r3);
            TypedArray r4 = r2.obtainStyledAttributes(r3, new int[]{R.attr.paddingBottomNoButtons, R.attr.paddingTopNoTitle});
            this.b = r4.getDimensionPixelOffset(0, -1);
            this.a = r4.getDimensionPixelOffset(1, -1);
        }

        public void a(boolean r3, boolean r4) {
            if (r4 == false) goto L4;
            if (r3 == false) goto L4;
            return;
        L4:
            int r0 = getPaddingLeft();
            if (r3 == false) goto L7;
            int r5 = getPaddingTop();
        L8:
            int r1 = getPaddingRight();
            if (r4 == false) goto L11;
            int r6 = getPaddingBottom();
        L12:
            setPadding(r0, r5, r1, r6);
            return;
        L11:
            r6 = this.b;
            goto L12
        L7:
            r5 = this.a;
            goto L8
        }
    }

    class a implements View.OnClickListener {
        final /* synthetic */ AlertController a;

        a(AlertController r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            AlertController r0 = this.a;
            if (r3 != r0.o) goto L8;
            Message r1 = r0.q;
            if (r1 == null) goto L8;
        L6:
            Message r4 = Message.obtain(r1);
        L18:
            if (r4 == null) goto L20;
            r4.sendToTarget();
        L20:
            AlertController r5 = this.a;
            r5.R.obtainMessage(1, r5.b).sendToTarget();
            return;
        L8:
            if (r3 != r0.s) goto L13;
            r1 = r0.u;
            if (r1 != null) goto L6;
        L13:
            if (r3 != r0.w) goto L17;
            Message r6 = r0.y;
            if (r6 == null) goto L17;
            r4 = Message.obtain(r6);
        L17:
            r4 = null;
            goto L18
        }
    }

    class b implements NestedScrollView.c {
        final /* synthetic */ View a;
        final /* synthetic */ View b;
        final /* synthetic */ AlertController c;

        b(AlertController r1, View r2, View r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // androidx.core.widget.NestedScrollView.c
        public void a(NestedScrollView r1, int r2, int r3, int r4, int r5) {
            AlertController.g(r1, this.a, this.b);
        }
    }

    class c implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ View b;
        final /* synthetic */ AlertController c;

        c(AlertController r1, View r2, View r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.g(this.c.A, this.a, this.b);
        }
    }

    class d implements AbsListView.OnScrollListener {
        final /* synthetic */ View a;
        final /* synthetic */ View b;
        final /* synthetic */ AlertController c;

        d(AlertController r1, View r2, View r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView r1, int r2, int r3, int r4) {
            AlertController.g(r1, this.a, this.b);
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView r1, int r2) {
        }
    }

    class e implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ View b;
        final /* synthetic */ AlertController c;

        e(AlertController r1, View r2, View r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.g(this.c.g, this.a, this.b);
        }
    }

    public static class f {
        public int A;
        public int B;
        public int C;
        public int D;
        public boolean E;
        public boolean[] F;
        public boolean G;
        public boolean H;
        public int I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public DialogInterface.OnMultiChoiceClickListener f802J;
        public Cursor K;
        public String L;
        public String M;
        public boolean N;
        public AdapterView.OnItemSelectedListener O;
        public e P;
        public boolean Q;
        public final Context a;
        public final LayoutInflater b;
        public int c;
        public Drawable d;
        public int e;
        public CharSequence f;
        public View g;
        public CharSequence h;
        public CharSequence i;
        public Drawable j;
        public DialogInterface.OnClickListener k;
        public CharSequence l;
        public Drawable m;
        public DialogInterface.OnClickListener n;
        public CharSequence o;
        public Drawable p;
        public DialogInterface.OnClickListener q;
        public boolean r;
        public DialogInterface.OnCancelListener s;
        public DialogInterface.OnDismissListener t;
        public DialogInterface.OnKeyListener u;
        public CharSequence[] v;
        public ListAdapter w;
        public DialogInterface.OnClickListener x;
        public int y;
        public View z;

        class a extends ArrayAdapter<CharSequence> {
            final /* synthetic */ RecycleListView a;
            final /* synthetic */ f b;

            a(f r1, Context r2, int r3, int r4, CharSequence[] r5, RecycleListView r6) {
                this.b = r1;
                this.a = r6;
                super(r2, r3, r4, r5);
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int r2, View r3, ViewGroup r4) {
                View r5 = super.getView(r2, r3, r4);
                boolean[] r6 = this.b.F;
                if (r6 != null) goto L5;
            L7:
                return r5;
            L5:
                if (r6[r2] == false) goto L7;
                this.a.setItemChecked(r2, true);
                goto L7
            }
        }

        class b extends CursorAdapter {
            private final int a;
            private final int b;
            final /* synthetic */ RecycleListView c;
            final /* synthetic */ AlertController d;
            final /* synthetic */ f f;

            b(f r1, Context r2, Cursor r3, boolean r4, RecycleListView r5, AlertController r6) {
                this.f = r1;
                this.c = r5;
                this.d = r6;
                super(r2, r3, r4);
                Cursor r7 = getCursor();
                this.a = r7.getColumnIndexOrThrow(r1.L);
                this.b = r7.getColumnIndexOrThrow(r1.M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View r2, Context r3, Cursor r4) {
                ((CheckedTextView) r2.findViewById(android.R.id.text1)).setText(r4.getString(this.a));
                RecycleListView r5 = this.c;
                int r6 = r4.getPosition();
                boolean r0 = true;
                if (r4.getInt(this.b) == 1) goto L6;
                r0 = false;
            L6:
                r5.setItemChecked(r6, r0);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context r2, Cursor r3, ViewGroup r4) {
                return this.f.b.inflate(this.d.M, r4, false);
            }
        }

        class c implements AdapterView.OnItemClickListener {
            final /* synthetic */ AlertController a;
            final /* synthetic */ f b;

            c(f r1, AlertController r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> r1, View r2, int r3, long r4) {
                this.b.x.onClick(this.a.b, r3);
                if (this.b.H == true) goto L6;
                this.a.b.dismiss();
                return;
            }
        }

        class d implements AdapterView.OnItemClickListener {
            final /* synthetic */ RecycleListView a;
            final /* synthetic */ AlertController b;
            final /* synthetic */ f c;

            d(f r1, RecycleListView r2, AlertController r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> r1, View r2, int r3, long r4) {
                boolean[] r5 = this.c.F;
                if (r5 == null) goto L5;
                r5[r3] = this.a.isItemChecked(r3);
            L5:
                this.c.f802J.onClick(this.b.b, r3, this.a.isItemChecked(r3));
            }
        }

        public interface e {
            void a(ListView r1);
        }

        public f(Context r2) {
            this.I = -1;
            this.Q = true;
            this.a = r2;
            this.r = true;
            this.b = (LayoutInflater) r2.getSystemService("layout_inflater");
        }

        private void b(AlertController r11) {
            RecycleListView r0 = (RecycleListView) this.b.inflate(r11.L, null);
            if (this.G == false) goto L9;
            if (this.K != null) goto L7;
            ListAdapter r9 = new a(this, this.a, r11.M, android.R.id.text1, this.v, r0);
        L19:
            e r1 = this.P;
            if (r1 == null) goto L22;
            r1.a(r0);
        L22:
            r11.H = r9;
            r11.I = this.I;
            if (this.x == null) goto L27;
            AdapterView.OnItemClickListener r2 = new c(this, r11);
        L25:
            r0.setOnItemClickListener(r2);
        L29:
            AdapterView.OnItemSelectedListener r3 = this.O;
            if (r3 == null) goto L33;
            r0.setOnItemSelectedListener(r3);
        L33:
            if (this.H == false) goto L36;
            r0.setChoiceMode(1);
        L38:
            r11.g = r0;
            return;
        L36:
            if (this.G == false) goto L38;
            r0.setChoiceMode(2);
            goto L38
        L27:
            if (this.f802J == null) goto L29;
            r2 = new d(this, r0, r11);
            goto L25
        L7:
            r9 = new b(this, this.a, this.K, false, r0, r11);
            goto L19
        L9:
            if (this.H == false) goto L11;
            int r4 = r11.N;
        L12:
            int r5 = r4;
            if (this.K == null) goto L15;
            r9 = new SimpleCursorAdapter(this.a, r5, this.K, new String[]{this.L}, new int[]{android.R.id.text1});
            goto L19
        L15:
            r9 = this.w;
            if (r9 != null) goto L19;
            r9 = new h(this.a, r5, android.R.id.text1, this.v);
            goto L19
        L11:
            r4 = r11.O;
            goto L12
        }

        public void a(AlertController r14) {
            View r0 = this.g;
            if (r0 == null) goto L5;
            r14.m(r0);
        L17:
            CharSequence r1 = this.h;
            if (r1 == null) goto L20;
            r14.p(r1);
        L20:
            CharSequence r3 = this.i;
            if (r3 == null) goto L23;
        L24:
            r14.l(-1, r3, this.k, null, this.j);
        L25:
            CharSequence r9 = this.l;
            if (r9 == null) goto L28;
        L29:
            r14.l(-2, r9, this.n, null, this.m);
        L30:
            CharSequence r2 = this.o;
            if (r2 == null) goto L33;
        L34:
            r14.l(-3, r2, this.q, null, this.p);
        L36:
            if (this.v == null) goto L38;
        L41:
            b(r14);
        L42:
            View r4 = this.z;
            if (r4 != null) goto L45;
            int r5 = this.y;
            if (r5 == 0) goto L54;
            r14.s(r5);
            return;
        L54:
            return;
        L45:
            if (this.E == false) goto L47;
            r14.u(r4, this.A, this.B, this.C, this.D);
            return;
        L47:
            r14.t(r4);
            return;
        L38:
            if (this.K != null) goto L41;
            if (this.w == null) goto L42;
        L33:
            if (this.p == null) goto L36;
        L28:
            if (this.m == null) goto L30;
        L23:
            if (this.j == null) goto L25;
        L5:
            CharSequence r6 = this.f;
            if (r6 == null) goto L8;
            r14.r(r6);
        L8:
            Drawable r7 = this.d;
            if (r7 == null) goto L11;
            r14.o(r7);
        L11:
            int r8 = this.c;
            if (r8 == 0) goto L14;
            r14.n(r8);
        L14:
            int r10 = this.e;
            if (r10 == 0) goto L17;
            r14.n(r14.d(r10));
            goto L17
        }
    }

    private static final class g extends Handler {
        private WeakReference<DialogInterface> a;

        public g(DialogInterface r2) {
            this.a = new WeakReference(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            int r0 = r3.what;
            if (r0 != (-3)) goto L5;
        L12:
            ((DialogInterface.OnClickListener) r3.obj).onClick(this.a.get(), r3.what);
            return;
        L5:
            if (r0 == (-2)) goto L12;
            if (r0 == (-1)) goto L12;
            if (r0 != 1) goto L15;
            ((DialogInterface) r3.obj).dismiss();
            return;
        }
    }

    private static class h extends ArrayAdapter<CharSequence> {
        public h(Context r1, int r2, int r3, CharSequence[] r4) {
            super(r1, r2, r3, r4);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int r3) {
            return r3;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context r4, androidx.appcompat.app.g r5, Window r6) {
        this.I = -1;
        this.S = new a(this);
        this.a = r4;
        this.b = r5;
        this.c = r6;
        this.R = new g(r5);
        TypedArray r7 = r4.obtainStyledAttributes(null, new int[]{android.R.attr.layout, R.attr.buttonIconDimen, R.attr.buttonPanelSideLayout, R.attr.listItemLayout, R.attr.listLayout, R.attr.multiChoiceItemLayout, R.attr.showTitle, R.attr.singleChoiceItemLayout}, R.attr.alertDialogStyle, 0);
        this.f801J = r7.getResourceId(0, 0);
        this.K = r7.getResourceId(2, 0);
        this.L = r7.getResourceId(4, 0);
        this.M = r7.getResourceId(5, 0);
        this.N = r7.getResourceId(7, 0);
        this.O = r7.getResourceId(3, 0);
        this.P = r7.getBoolean(6, true);
        this.d = r7.getDimensionPixelSize(1, 0);
        r7.recycle();
        r5.supportRequestWindowFeature(1);
    }

    private static boolean A(Context r3) {
        TypedValue r0 = new TypedValue();
        r3.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, r0, true);
        if (r0.data != 0) goto L7;
        return false;
    L7:
        return true;
    }

    static boolean a(View r4) {
        if (r4.onCheckIsTextEditor() == false) goto L6;
        return true;
    L6:
        if ((r4 instanceof ViewGroup) == true) goto L8;
        return false;
    L8:
        ViewGroup r5 = (ViewGroup) r4;
        int r0 = r5.getChildCount();
    L9:
        if (r0 <= 0) goto L13;
        r0 = r0 - 1;
        if (a(r5.getChildAt(r0)) == false) goto L9;
        return true;
    L13:
        return false;
    }

    private void b(Button r3) {
        LinearLayout.LayoutParams r0 = (LinearLayout.LayoutParams) r3.getLayoutParams();
        r0.gravity = 1;
        r0.weight = 0.5f;
        r3.setLayoutParams(r0);
    }

    static void g(View r3, View r4, View r5) {
        int r0 = 0;
        if (r4 != null) goto L5;
    L9:
        if (r5 != null) goto L11;
        return;
    L11:
        if (r3.canScrollVertically(1) == true) goto L14;
        r0 = 4;
    L14:
        r5.setVisibility(r0);
        return;
    L5:
        if (r3.canScrollVertically(-1) == false) goto L7;
        int r2 = 0;
    L8:
        r4.setVisibility(r2);
        goto L9
    L7:
        r2 = 4;
        goto L8
    }

    @Nullable
    private ViewGroup j(@Nullable View r3, @Nullable View r4) {
        if (r3 == null) goto L4;
        if (r4 == null) goto L13;
        ViewParent r0 = r4.getParent();
        if ((r0 instanceof ViewGroup) == false) goto L13;
        ((ViewGroup) r0).removeView(r4);
    L13:
        if ((r3 instanceof ViewStub) == false) goto L16;
        r3 = ((ViewStub) r3).inflate();
    L16:
        return (ViewGroup) r3;
    L4:
        if ((r4 instanceof ViewStub) == false) goto L7;
        r4 = ((ViewStub) r4).inflate();
    L7:
        return (ViewGroup) r4;
    }

    private int k() {
        int r0 = this.K;
        if (r0 != 0) goto L7;
        return this.f801J;
    L7:
        if (this.Q != 1) goto L10;
        return r0;
    L10:
        return this.f801J;
    }

    private void q(ViewGroup r5, View r6, int r7, int r8) {
        View r0 = this.c.findViewById(R.id.scrollIndicatorUp);
        View r1 = this.c.findViewById(R.id.scrollIndicatorDown);
        if (Build.VERSION.SDK_INT < 23) goto L10;
        ViewCompat.X0(r6, r7, r8);
        if (r0 == null) goto L7;
        r5.removeView(r0);
    L7:
        if (r1 == null) goto L31;
    L8:
        r5.removeView(r1);
        return;
    L31:
        return;
    L10:
        if (r0 != null) goto L12;
    L14:
        if (r1 != null) goto L16;
    L18:
        if (r0 != null) goto L21;
        if (r1 != null) goto L21;
        return;
    L21:
        if (this.f == null) goto L24;
        this.A.setOnScrollChangeListener(new b(this, r0, r1));
        View r9 = this.A;
        Runnable r10 = new c(this, r0, r1);
    L23:
        r9.post(r10);
        return;
    L24:
        ListView r11 = this.g;
        if (r11 == null) goto L27;
        r11.setOnScrollListener(new d(this, r0, r1));
        r9 = this.g;
        r10 = new e(this, r0, r1);
        goto L23
    L27:
        if (r0 == null) goto L29;
        r5.removeView(r0);
    L29:
        if (r1 != null) goto L8;
        return;
    L16:
        if ((r7 & 2) != 0) goto L18;
        r5.removeView(r1);
        r1 = null;
        goto L18
    L12:
        if ((r7 & 1) != 0) goto L14;
        r5.removeView(r0);
        r0 = null;
        goto L14
    }

    private void v(ViewGroup r8) {
        Button r0 = (Button) r8.findViewById(android.R.id.button1);
        this.o = r0;
        r0.setOnClickListener(this.S);
        boolean r1 = true;
        if (TextUtils.isEmpty(this.p) == true) goto L5;
    L7:
        this.o.setText(this.p);
        Drawable r2 = this.r;
        if (r2 == null) goto L10;
        int r5 = this.d;
        r2.setBounds(0, 0, r5, r5);
        this.o.setCompoundDrawables(this.r, null, null, null);
    L10:
        this.o.setVisibility(0);
        int r3 = 1;
    L11:
        Button r6 = (Button) r8.findViewById(android.R.id.button2);
        this.s = r6;
        r6.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.t) == true) goto L14;
    L16:
        this.s.setText(this.t);
        Drawable r7 = this.v;
        if (r7 == null) goto L19;
        int r9 = this.d;
        r7.setBounds(0, 0, r9, r9);
        this.s.setCompoundDrawables(this.v, null, null, null);
    L19:
        this.s.setVisibility(0);
        r3 = r3 | 2;
    L20:
        Button r10 = (Button) r8.findViewById(android.R.id.button3);
        this.w = r10;
        r10.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.x) == true) goto L23;
    L25:
        this.w.setText(this.x);
        Drawable r11 = this.z;
        if (r11 == null) goto L28;
        int r12 = this.d;
        r11.setBounds(0, 0, r12, r12);
        this.w.setCompoundDrawables(this.z, null, null, null);
    L28:
        this.w.setVisibility(0);
        r3 = r3 | 4;
    L30:
        if (A(this.a) == false) goto L40;
        if (r3 != 1) goto L35;
        Button r4 = this.o;
    L33:
        b(r4);
        goto L40
    L35:
        if (r3 != 2) goto L38;
        r4 = this.s;
        goto L33
    L38:
        if (r3 != 4) goto L40;
        r4 = this.w;
    L40:
        if (r3 != 0) goto L43;
        r1 = false;
    L43:
        if (r1 == true) goto L46;
        r8.setVisibility(8);
        return;
    L46:
        return;
    L23:
        if (this.z != null) goto L25;
        this.w.setVisibility(8);
        goto L30
    L14:
        if (this.v != null) goto L16;
        this.s.setVisibility(8);
        goto L20
    L5:
        if (this.r != null) goto L7;
        this.o.setVisibility(8);
        r3 = 0;
        goto L11
    }

    private void w(ViewGroup r5) {
        NestedScrollView r0 = (NestedScrollView) this.c.findViewById(R.id.scrollView);
        this.A = r0;
        r0.setFocusable(false);
        this.A.setNestedScrollingEnabled(false);
        TextView r1 = (TextView) r5.findViewById(android.R.id.message);
        this.F = r1;
        if (r1 != null) goto L5;
        return;
    L5:
        CharSequence r2 = this.f;
        if (r2 == null) goto L8;
        r1.setText(r2);
        return;
    L8:
        r1.setVisibility(8);
        this.A.removeView(this.F);
        if (this.g == null) goto L11;
        ViewGroup r6 = (ViewGroup) this.A.getParent();
        int r3 = r6.indexOfChild(this.A);
        r6.removeViewAt(r3);
        r6.addView(this.g, r3, new ViewGroup.LayoutParams(-1, -1));
        return;
    L11:
        r5.setVisibility(8);
    }

    private void x(ViewGroup r6) {
        View r0 = this.h;
        boolean r1 = false;
        if (r0 == null) goto L6;
    L9:
        if (r0 == null) goto L11;
        r1 = true;
    L11:
        if (r1 == true) goto L13;
    L14:
        this.c.setFlags(131072, 131072);
    L15:
        if (r1 == false) goto L22;
        FrameLayout r2 = (FrameLayout) this.c.findViewById(R.id.custom);
        r2.addView(r0, new ViewGroup.LayoutParams(-1, -1));
        if (this.n == false) goto L20;
        r2.setPadding(this.j, this.k, this.l, this.m);
    L20:
        if (this.g == null) goto L24;
        ((LinearLayout.LayoutParams) ((LinearLayoutCompat.LayoutParams) r6.getLayoutParams())).weight = 0.0f;
        return;
    L24:
        return;
    L22:
        r6.setVisibility(8);
        return;
    L13:
        if (a(r0) == true) goto L15;
    L6:
        if (this.i == 0) goto L8;
        r0 = LayoutInflater.from(this.a).inflate(this.i, r6, false);
        goto L9
    L8:
        r0 = null;
        goto L9
    }

    private void y(ViewGroup r6) {
        if (this.G == null) goto L6;
        r6.addView(this.G, 0, new ViewGroup.LayoutParams(-1, -2));
        View r7 = this.c.findViewById(R.id.title_template);
    L5:
        r7.setVisibility(8);
        return;
    L6:
        this.D = (ImageView) this.c.findViewById(android.R.id.icon);
        if ((!TextUtils.isEmpty(this.e)) == true) goto L9;
    L17:
        this.c.findViewById(R.id.title_template).setVisibility(8);
        this.D.setVisibility(8);
        r7 = r6;
        goto L5
    L9:
        if (this.P == false) goto L17;
        TextView r8 = (TextView) this.c.findViewById(R.id.alertTitle);
        this.E = r8;
        r8.setText(this.e);
        int r9 = this.B;
        if (r9 == 0) goto L13;
        this.D.setImageResource(r9);
        return;
    L13:
        Drawable r10 = this.C;
        if (r10 == null) goto L16;
        this.D.setImageDrawable(r10);
        return;
    L16:
        this.E.setPadding(this.D.getPaddingLeft(), this.D.getPaddingTop(), this.D.getPaddingRight(), this.D.getPaddingBottom());
        this.D.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void z() {
        View r0 = this.c.findViewById(R.id.parentPanel);
        View r2 = r0.findViewById(R.id.topPanel);
        View r4 = r0.findViewById(R.id.contentPanel);
        View r6 = r0.findViewById(R.id.buttonPanel);
        ViewGroup r1 = (ViewGroup) r0.findViewById(R.id.customPanel);
        x(r1);
        View r3 = r1.findViewById(R.id.topPanel);
        View r5 = r1.findViewById(R.id.contentPanel);
        View r7 = r1.findViewById(R.id.buttonPanel);
        ViewGroup r8 = j(r3, r2);
        ViewGroup r9 = j(r5, r4);
        ViewGroup r10 = j(r7, r6);
        w(r9);
        v(r10);
        y(r8);
        int r11 = 0;
        if (r1.getVisibility() == 8) goto L5;
        boolean r12 = true;
    L6:
        if (r8 != null) goto L8;
    L10:
        boolean r13 = 0;
    L11:
        if (r10 != null) goto L13;
    L15:
        boolean r14 = false;
    L16:
        if (r14 == true) goto L21;
        if (r9 == null) goto L21;
        View r15 = r9.findViewById(R.id.textSpacerNoButtons);
        if (r15 == null) goto L21;
        r15.setVisibility(0);
    L21:
        if (r13 == 0) goto L32;
        NestedScrollView r16 = this.A;
        if (r16 == null) goto L25;
        r16.setClipToPadding(true);
    L25:
        View r17 = null;
        if (this.f == null) goto L28;
    L29:
        r17 = r8.findViewById(R.id.titleDividerNoCustom);
    L30:
        if (r17 == null) goto L36;
        r17.setVisibility(0);
    L36:
        ListView r18 = this.g;
        if ((r18 instanceof RecycleListView) == false) goto L39;
        ((RecycleListView) r18).a(r13, r14);
    L39:
        if (r12 == true) goto L48;
        View r19 = this.g;
        if (r19 != null) goto L44;
        r19 = this.A;
    L44:
        if (r19 == null) goto L48;
        if (r14 == false) goto L47;
        r11 = 2;
    L47:
        q(r9, r19, r13 | r11, 3);
    L48:
        ListView r20 = this.g;
        if (r20 == null) goto L56;
        ListAdapter r21 = this.H;
        if (r21 == null) goto L57;
        r20.setAdapter(r21);
        int r22 = this.I;
        if (r22 <= (-1)) goto L58;
        r20.setItemChecked(r22, true);
        r20.setSelection(r22);
        return;
    L58:
        return;
    L57:
        return;
    L56:
        return;
    L28:
        if (this.g == null) goto L30;
    L32:
        if (r9 == null) goto L36;
        View r23 = r9.findViewById(R.id.textSpacerNoTitle);
        if (r23 == null) goto L36;
        r23.setVisibility(0);
        goto L36
    L13:
        if (r10.getVisibility() == 8) goto L15;
        r14 = true;
        goto L16
    L8:
        if (r8.getVisibility() == 8) goto L10;
        r13 = 1;
        goto L11
    L5:
        r12 = false;
        goto L6
    }

    public Button c(int r2) {
        if (r2 == (-3)) goto L15;
        if (r2 == (-2)) goto L13;
        if (r2 == (-1)) goto L11;
        return null;
    L11:
        return this.o;
    L13:
        return this.s;
    L15:
        return this.w;
    }

    public int d(int r4) {
        TypedValue r0 = new TypedValue();
        this.a.getTheme().resolveAttribute(r4, r0, true);
        return r0.resourceId;
    }

    public ListView e() {
        return this.g;
    }

    public void f() {
        int r0 = k();
        this.b.setContentView(r0);
        z();
    }

    public boolean h(int r1, KeyEvent r2) {
        NestedScrollView r3 = this.A;
        if (r3 != null) goto L5;
    L7:
        return false;
    L5:
        if (r3.m(r2) == false) goto L7;
        return true;
    }

    public boolean i(int r1, KeyEvent r2) {
        NestedScrollView r3 = this.A;
        if (r3 != null) goto L5;
    L7:
        return false;
    L5:
        if (r3.m(r2) == false) goto L7;
        return true;
    }

    public void l(int r1, CharSequence r2, DialogInterface.OnClickListener r3, Message r4, Drawable r5) {
        if (r4 != null) goto L6;
        if (r3 == null) goto L6;
        r4 = this.R.obtainMessage(r1, r3);
    L6:
        if (r1 != (-3)) goto L8;
        this.x = r2;
        this.y = r4;
        this.z = r5;
        return;
    L8:
        if (r1 != (-2)) goto L10;
        this.t = r2;
        this.u = r4;
        this.v = r5;
        return;
    L10:
        if (r1 != (-1)) goto L13;
        this.p = r2;
        this.q = r4;
        this.r = r5;
        return;
    L13:
        throw new IllegalArgumentException("Button does not exist");
    }

    public void m(View r1) {
        this.G = r1;
    }

    public void n(int r2) {
        this.C = null;
        this.B = r2;
        ImageView r0 = this.D;
        if (r0 == null) goto L8;
        if (r2 == 0) goto L6;
        r0.setVisibility(0);
        this.D.setImageResource(this.B);
        return;
    L6:
        r0.setVisibility(8);
        return;
    }

    public void o(Drawable r3) {
        this.C = r3;
        this.B = 0;
        ImageView r1 = this.D;
        if (r1 == null) goto L8;
        if (r3 == null) goto L6;
        r1.setVisibility(0);
        this.D.setImageDrawable(r3);
        return;
    L6:
        r1.setVisibility(8);
        return;
    }

    public void p(CharSequence r2) {
        this.f = r2;
        TextView r0 = this.F;
        if (r0 == null) goto L6;
        r0.setText(r2);
        return;
    }

    public void r(CharSequence r2) {
        this.e = r2;
        TextView r0 = this.E;
        if (r0 == null) goto L6;
        r0.setText(r2);
        return;
    }

    public void s(int r2) {
        this.h = null;
        this.i = r2;
        this.n = false;
    }

    public void t(View r1) {
        this.h = r1;
        this.i = 0;
        this.n = false;
    }

    public void u(View r1, int r2, int r3, int r4, int r5) {
        this.h = r1;
        this.i = 0;
        this.n = true;
        this.j = r2;
        this.k = r3;
        this.l = r4;
        this.m = r5;
    }
}
