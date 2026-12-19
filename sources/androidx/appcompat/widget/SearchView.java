package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.huawei.hms.actions.SearchIntents;
import com.live.party.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements androidx.appcompat.view.c {
    static final n c0 = null;
    private View.OnClickListener A;
    private boolean B;
    private boolean C;
    androidx.cursoradapter.widget.a D;
    private boolean E;
    private CharSequence F;
    private boolean G;
    private boolean H;
    private int I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f806J;
    private CharSequence K;
    private CharSequence L;
    private boolean M;
    private int N;
    SearchableInfo O;
    private Bundle P;
    private final Runnable Q;
    private Runnable R;
    private final WeakHashMap<String, Drawable.ConstantState> S;
    private final View.OnClickListener T;
    View.OnKeyListener U;
    private final TextView.OnEditorActionListener V;
    private final AdapterView.OnItemClickListener W;
    final SearchAutoComplete a;
    private final AdapterView.OnItemSelectedListener a0;
    private final View b;
    private TextWatcher b0;
    private final View c;
    private final View d;
    final ImageView f;
    final ImageView g;
    final ImageView h;
    final ImageView i;
    private final View j;
    private o k;
    private Rect l;
    private Rect m;
    private int[] n;
    private int[] o;
    private final ImageView p;
    private final Drawable q;
    private final int r;
    private final int s;
    private final Intent t;
    private final Intent u;
    private final CharSequence v;
    private l w;
    private k x;
    View.OnFocusChangeListener y;
    private m z;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        boolean isIconified;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            public SavedState a(Parcel r3) {
                return new SavedState(r3, null);
            }

            public SavedState b(Parcel r2, ClassLoader r3) {
                return new SavedState(r2, r3);
            }

            public SavedState[] c(int r1) {
                return new SavedState[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Object createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public /* bridge */ /* synthetic */ SavedState createFromParcel(Parcel r1, ClassLoader r2) {
                return b(r1, r2);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Object[] newArray(int r1) {
                return c(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        public SavedState(Parcel r1, ClassLoader r2) {
            super(r1, r2);
            this.isIconified = ((Boolean) r1.readValue(null)).booleanValue();
        }

        SavedState(Parcelable r1) {
            super(r1);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.isIconified + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            super.writeToParcel(r1, r2);
            r1.writeValue(Boolean.valueOf(this.isIconified));
        }
    }

    @RestrictTo
    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {
        private int a;
        private SearchView b;
        private boolean c;
        final Runnable d;

        class a implements Runnable {
            final /* synthetic */ SearchAutoComplete a;

            a(SearchAutoComplete r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.c();
            }
        }

        public SearchAutoComplete(Context r2, AttributeSet r3) {
            this(r2, r3, R.attr.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context r1, AttributeSet r2, int r3) {
            super(r1, r2, r3);
            this.d = new a(this);
            this.a = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration r0 = getResources().getConfiguration();
            int r1 = r0.screenWidthDp;
            int r2 = r0.screenHeightDp;
            if (r1 < 960) goto L11;
            if (r2 < 720) goto L11;
            if (r0.orientation != 2) goto L11;
            return 256;
        L11:
            if (r1 < 600) goto L13;
            return 192;
        L13:
            if (r1 >= 640) goto L15;
            return 160;
        L15:
            if (r2 >= 480) goto L22;
            return 160;
        L22:
            return 192;
        }

        void a() {
            if (Build.VERSION.SDK_INT < 29) goto L7;
            setInputMethodMode(1);
            if (enoughToFilter() == false) goto L9;
            showDropDown();
            return;
        L9:
            return;
        L7:
            SearchView.c0.c(this);
        }

        boolean b() {
            if (TextUtils.getTrimmedLength(getText()) != 0) goto L5;
            return true;
        L5:
            return false;
        }

        void c() {
            if (this.c == false) goto L6;
            ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
            this.c = false;
            return;
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            if (this.a > 0) goto L5;
        L8:
            return true;
        L5:
            if (super.enoughToFilter() == true) goto L8;
            return false;
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo r2) {
            InputConnection r3 = super.onCreateInputConnection(r2);
            if (this.c == false) goto L5;
            removeCallbacks(this.d);
            post(this.d);
        L5:
            return r3;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean r1, int r2, Rect r3) {
            super.onFocusChanged(r1, r2, r3);
            this.b.z();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int r3, KeyEvent r4) {
            if (r3 != 4) goto L24;
            if (r4.getAction() != 0) goto L13;
            if (r4.getRepeatCount() != 0) goto L13;
            KeyEvent.DispatcherState r5 = getKeyDispatcherState();
            if (r5 == null) goto L11;
            r5.startTracking(r4, this);
        L11:
            return true;
        L13:
            if (r4.getAction() != 1) goto L24;
            KeyEvent.DispatcherState r0 = getKeyDispatcherState();
            if (r0 == null) goto L18;
            r0.handleUpEvent(r4);
        L18:
            if (r4.isTracking() == false) goto L24;
            if (r4.isCanceled() == true) goto L24;
            this.b.clearFocus();
            setImeVisibility(false);
            return true;
        L24:
            return super.onKeyPreIme(r3, r4);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean r1) {
            super.onWindowFocusChanged(r1);
            if (r1 == true) goto L5;
            return;
        L5:
            if (this.b.hasFocus() == true) goto L7;
            return;
        L7:
            if (getVisibility() != 0) goto L14;
            this.c = true;
            if (SearchView.m(getContext()) == false) goto L15;
            a();
            return;
        L15:
            return;
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence r1) {
        }

        void setImeVisibility(boolean r3) {
            InputMethodManager r0 = (InputMethodManager) getContext().getSystemService("input_method");
            if (r3 == true) goto L7;
            this.c = false;
            removeCallbacks(this.d);
            r0.hideSoftInputFromWindow(getWindowToken(), 0);
            return;
        L7:
            if (r0.isActive(this) == false) goto L10;
            this.c = false;
            removeCallbacks(this.d);
            r0.showSoftInput(this, 0);
            return;
        L10:
            this.c = true;
        }

        void setSearchView(SearchView r1) {
            this.b = r1;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int r1) {
            super.setThreshold(r1);
            this.a = r1;
        }
    }

    class a implements TextWatcher {
        final /* synthetic */ SearchView a;

        a(SearchView r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r1) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
            this.a.y(r1);
        }
    }

    class b implements Runnable {
        final /* synthetic */ SearchView a;

        b(SearchView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.F();
        }
    }

    class c implements Runnable {
        final /* synthetic */ SearchView a;

        c(SearchView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.cursoradapter.widget.a r0 = this.a.D;
            if ((r0 instanceof b2) == false) goto L6;
            r0.a(null);
            return;
        }
    }

    class d implements View.OnFocusChangeListener {
        final /* synthetic */ SearchView a;

        d(SearchView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View r2, boolean r3) {
            SearchView r4 = this.a;
            View.OnFocusChangeListener r0 = r4.y;
            if (r0 == null) goto L6;
            r0.onFocusChange(r4, r3);
            return;
        }
    }

    class e implements View.OnLayoutChangeListener {
        final /* synthetic */ SearchView a;

        e(SearchView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            this.a.b();
        }
    }

    class f implements View.OnClickListener {
        final /* synthetic */ SearchView a;

        f(SearchView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            SearchView r0 = this.a;
            if (r3 != r0.f) goto L6;
            r0.v();
            return;
        L6:
            if (r3 != r0.h) goto L9;
            r0.r();
            return;
        L9:
            if (r3 != r0.g) goto L12;
            r0.w();
            return;
        L12:
            if (r3 != r0.i) goto L15;
            r0.A();
            return;
        L15:
            if (r3 != r0.a) goto L22;
            r0.h();
            return;
        }
    }

    class g implements View.OnKeyListener {
        final /* synthetic */ SearchView a;

        g(SearchView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View r4, int r5, KeyEvent r6) {
            SearchView r0 = this.a;
            if (r0.O != null) goto L6;
            return false;
        L6:
            if (r0.a.isPopupShowing() == false) goto L12;
            if (this.a.a.getListSelection() == (-1)) goto L12;
            return this.a.x(r4, r5, r6);
        L12:
            if (this.a.a.b() == false) goto L14;
        L21:
            return false;
        L14:
            if (r6.hasNoModifiers() == false) goto L21;
            if (r6.getAction() != 1) goto L21;
            if (r5 != 66) goto L21;
            r4.cancelLongPress();
            SearchView r7 = this.a;
            r7.p(0, null, r7.a.getText().toString());
            return true;
        }
    }

    class h implements TextView.OnEditorActionListener {
        final /* synthetic */ SearchView a;

        h(SearchView r1) {
            this.a = r1;
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView r1, int r2, KeyEvent r3) {
            this.a.w();
            return true;
        }
    }

    class i implements AdapterView.OnItemClickListener {
        final /* synthetic */ SearchView a;

        i(SearchView r1) {
            this.a = r1;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> r1, View r2, int r3, long r4) {
            this.a.s(r3, 0, null);
        }
    }

    class j implements AdapterView.OnItemSelectedListener {
        final /* synthetic */ SearchView a;

        j(SearchView r1) {
            this.a = r1;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> r1, View r2, int r3, long r4) {
            this.a.t(r3);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> r1) {
        }
    }

    public interface k {
        boolean onClose();
    }

    public interface l {
        boolean a(String r1);

        boolean b(String r1);
    }

    public interface m {
        boolean a(int r1);

        boolean b(int r1);
    }

    private static class n {
        private Method a;
        private Method b;
        private Method c;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        n() {
            d();
            Method r2 = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);     // Catch: NoSuchMethodException -> L7
            this.a = r2;     // Catch: NoSuchMethodException -> L7
            r2.setAccessible(true);     // Catch: NoSuchMethodException -> L7
        L14:
            Method r3 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);     // Catch: NoSuchMethodException -> L8
            this.b = r3;     // Catch: NoSuchMethodException -> L8
            r3.setAccessible(true);     // Catch: NoSuchMethodException -> L8
        L10:
            Method r0 = AutoCompleteTextView.class.getMethod("ensureImeVisible", new Class[]{Boolean.TYPE});     // Catch: NoSuchMethodException -> L9
            this.c = r0;     // Catch: NoSuchMethodException -> L9
            r0.setAccessible(true);     // Catch: NoSuchMethodException -> L9
            return;
        }

        private static void d() {
            if (Build.VERSION.SDK_INT >= 29) goto L6;
            return;
        L6:
            throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
        }

        void a(AutoCompleteTextView r3) {
            d();
            Method r0 = this.b;
            if (r0 != null) goto L8;
            return;
        L8:
            r0.invoke(r3, new Object[0]);     // Catch: Exception -> L7
            return;
        }

        void b(AutoCompleteTextView r3) {
            d();
            Method r0 = this.a;
            if (r0 != null) goto L8;
            return;
        L8:
            r0.invoke(r3, new Object[0]);     // Catch: Exception -> L7
            return;
        }

        void c(AutoCompleteTextView r5) {
            d();
            Method r0 = this.c;
            if (r0 != null) goto L8;
            return;
        L8:
            r0.invoke(r5, new Object[]{Boolean.TRUE});     // Catch: Exception -> L7
            return;
        }
    }

    private static class o extends TouchDelegate {
        private final View a;
        private final Rect b;
        private final Rect c;
        private final Rect d;
        private final int e;
        private boolean f;

        public o(Rect r2, Rect r3, View r4) {
            super(r2, r4);
            this.e = ViewConfiguration.get(r4.getContext()).getScaledTouchSlop();
            this.b = new Rect();
            this.d = new Rect();
            this.c = new Rect();
            a(r2, r3);
            this.a = r4;
        }

        public void a(Rect r3, Rect r4) {
            this.b.set(r3);
            this.d.set(r3);
            Rect r5 = this.d;
            int r0 = this.e;
            r5.inset(-r0, -r0);
            this.c.set(r4);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent r8) {
            int r0 = (int) r8.getX();
            int r1 = (int) r8.getY();
            int r2 = r8.getAction();
            boolean r4 = true;
            if (r2 == 0) goto L18;
            if (r2 == 1) goto L10;
            if (r2 == 2) goto L10;
            if (r2 != 3) goto L20;
            boolean r3 = this.f;
            this.f = false;
        L15:
            r4 = r3;
        L16:
            boolean r5 = true;
        L21:
            if (r4 == false) goto L29;
            if (r5 == true) goto L24;
        L26:
            Rect r6 = this.c;
            float r7 = r0 - r6.left;
            int r9 = r1 - r6.top;
        L27:
            r8.setLocation(r7, r9);
            return this.a.dispatchTouchEvent(r8);
        L24:
            if (this.c.contains(r0, r1) == true) goto L26;
            r7 = this.a.getWidth() / 2;
            r9 = this.a.getHeight() / 2;
            goto L27
        L29:
            return false;
        L20:
            r5 = true;
            r4 = false;
        L10:
            r3 = this.f;
            if (r3 == false) goto L15;
            if (this.d.contains(r0, r1) == true) goto L15;
            r4 = r3;
            r5 = false;
            goto L21
        L18:
            if (this.b.contains(r0, r1) == false) goto L20;
            this.f = true;
            goto L16
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 29) goto L5;
        n r0 = new n();
    L6:
        c0 = r0;
        return;
    L5:
        r0 = null;
        goto L6
    }

    public SearchView(@NonNull Context r2) {
        this(r2, null);
    }

    public SearchView(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, R.attr.searchViewStyle);
    }

    public SearchView(@NonNull Context r17, @Nullable AttributeSet r18, int r19) {
        super(r17, r18, r19);
        this.l = new Rect();
        this.m = new Rect();
        this.n = new int[2];
        this.o = new int[2];
        this.Q = new b(this);
        this.R = new c(this);
        this.S = new WeakHashMap();
        f r9 = new f(this);
        this.T = r9;
        this.U = new g(this);
        h r10 = new h(this);
        this.V = r10;
        i r11 = new i(this);
        this.W = r11;
        j r12 = new j(this);
        this.a0 = r12;
        this.b0 = new a(this);
        h2 r15 = h2.v(r17, r18, new int[]{android.R.attr.focusable, android.R.attr.maxWidth, android.R.attr.inputType, android.R.attr.imeOptions, R.attr.closeIcon, R.attr.commitIcon, R.attr.defaultQueryHint, R.attr.goIcon, R.attr.iconifiedByDefault, R.attr.layout, R.attr.queryBackground, R.attr.queryHint, R.attr.searchHintIcon, R.attr.searchIcon, R.attr.submitBackground, R.attr.suggestionRowLayout, R.attr.voiceIcon}, r19, 0);
        ViewCompat.v0(this, r17, new int[]{android.R.attr.focusable, android.R.attr.maxWidth, android.R.attr.inputType, android.R.attr.imeOptions, R.attr.closeIcon, R.attr.commitIcon, R.attr.defaultQueryHint, R.attr.goIcon, R.attr.iconifiedByDefault, R.attr.layout, R.attr.queryBackground, R.attr.queryHint, R.attr.searchHintIcon, R.attr.searchIcon, R.attr.submitBackground, R.attr.suggestionRowLayout, R.attr.voiceIcon}, r18, r15.r(), r19, 0);
        LayoutInflater.from(r17).inflate(r15.n(9, R.layout.abc_search_view), this, true);
        SearchAutoComplete r0 = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.a = r0;
        r0.setSearchView(this);
        this.b = findViewById(R.id.search_edit_frame);
        View r1 = findViewById(R.id.search_plate);
        this.c = r1;
        View r3 = findViewById(R.id.submit_area);
        this.d = r3;
        ImageView r4 = (ImageView) findViewById(R.id.search_button);
        this.f = r4;
        ImageView r5 = (ImageView) findViewById(R.id.search_go_btn);
        this.g = r5;
        ImageView r6 = (ImageView) findViewById(R.id.search_close_btn);
        this.h = r6;
        ImageView r14 = (ImageView) findViewById(R.id.search_voice_btn);
        this.i = r14;
        ImageView r8 = (ImageView) findViewById(R.id.search_mag_icon);
        this.p = r8;
        ViewCompat.C0(r1, r15.g(10));
        ViewCompat.C0(r3, r15.g(14));
        r4.setImageDrawable(r15.g(13));
        r5.setImageDrawable(r15.g(7));
        r6.setImageDrawable(r15.g(4));
        r14.setImageDrawable(r15.g(16));
        r8.setImageDrawable(r15.g(13));
        this.q = r15.g(12);
        l2.a(r4, getResources().getString(R.string.abc_searchview_description_search));
        this.r = r15.n(15, R.layout.abc_search_dropdown_item_icons_2line);
        this.s = r15.n(5, 0);
        r4.setOnClickListener(r9);
        r6.setOnClickListener(r9);
        r5.setOnClickListener(r9);
        r14.setOnClickListener(r9);
        r0.setOnClickListener(r9);
        r0.addTextChangedListener(this.b0);
        r0.setOnEditorActionListener(r10);
        r0.setOnItemClickListener(r11);
        r0.setOnItemSelectedListener(r12);
        r0.setOnKeyListener(this.U);
        r0.setOnFocusChangeListener(new d(this));
        setIconifiedByDefault(r15.a(8, true));
        int r7 = r15.f(1, -1);
        if (r7 == (-1)) goto L5;
        setMaxWidth(r7);
    L5:
        this.v = r15.p(6);
        this.F = r15.p(11);
        int r2 = r15.k(3, -1);
        if (r2 == (-1)) goto L8;
        setImeOptions(r2);
    L8:
        int r13 = r15.k(2, -1);
        if (r13 == (-1)) goto L11;
        setInputType(r13);
    L11:
        setFocusable(r15.a(0, true));
        r15.w();
        Intent r16 = new Intent("android.speech.action.WEB_SEARCH");
        this.t = r16;
        r16.addFlags(268435456);
        r16.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent r20 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.u = r20;
        r20.addFlags(268435456);
        View r21 = findViewById(r0.getDropDownAnchor());
        this.j = r21;
        if (r21 == null) goto L14;
        r21.addOnLayoutChangeListener(new e(this));
    L14:
        K(this.B);
        G();
    }

    private void B() {
        post(this.Q);
    }

    private void C(int r3) {
        Editable r0 = this.a.getText();
        Cursor r1 = this.D.b();
        if (r1 != null) goto L6;
        return;
    L6:
        if (r1.moveToPosition(r3) == false) goto L10;
        CharSequence r4 = this.D.convertToString(r1);
        if (r4 == null) goto L10;
        setQuery(r4);
        return;
    L10:
        setQuery(r0);
    }

    private void E() {
        boolean r1 = true;
        boolean r0 = !TextUtils.isEmpty(this.a.getText());
        int r2 = 0;
        if (r0 == false) goto L5;
    L10:
        ImageView r3 = this.h;
        if (r1 == true) goto L14;
        r2 = 8;
    L14:
        r3.setVisibility(r2);
        Drawable r4 = this.h.getDrawable();
        if (r4 == null) goto L21;
        if (r0 == false) goto L18;
        int[] r5 = ViewGroup.ENABLED_STATE_SET;
    L19:
        r4.setState(r5);
        return;
    L18:
        r5 = ViewGroup.EMPTY_STATE_SET;
        goto L19
    L21:
        return;
    L5:
        if (this.B == true) goto L7;
    L9:
        r1 = false;
        goto L10
    L7:
        if (this.M == true) goto L9;
        goto L9
    }

    private void G() {
        CharSequence r0 = getQueryHint();
        SearchAutoComplete r1 = this.a;
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        r1.setHint(j(r0));
    }

    private void H() {
        this.a.setThreshold(this.O.getSuggestThreshold());
        this.a.setImeOptions(this.O.getImeOptions());
        int r0 = this.O.getInputType();
        int r2 = 1;
        if ((r0 & 15) != 1) goto L7;
        r0 = r0 & (-65537);
        if (this.O.getSuggestAuthority() == null) goto L7;
        r0 = (r0 | 65536) | 524288;
    L7:
        this.a.setInputType(r0);
        androidx.cursoradapter.widget.a r1 = this.D;
        if (r1 == null) goto L11;
        r1.a(null);
    L11:
        if (this.O.getSuggestAuthority() == null) goto L17;
        b2 r3 = new b2(getContext(), this, this.O, this.S);
        this.D = r3;
        this.a.setAdapter(r3);
        b2 r4 = (b2) this.D;
        if (this.G == false) goto L15;
        r2 = 2;
    L15:
        r4.w(r2);
        return;
    }

    private void I() {
        if (n() == true) goto L5;
    L9:
        int r0 = 8;
    L10:
        this.d.setVisibility(r0);
        return;
    L5:
        if (this.g.getVisibility() != 0) goto L7;
    L8:
        r0 = 0;
        goto L10
    L7:
        if (this.i.getVisibility() != 0) goto L9;
        goto L8
    }

    private void J(boolean r2) {
        if (this.E == true) goto L5;
    L12:
        int r3 = 8;
    L13:
        this.g.setVisibility(r3);
        return;
    L5:
        if (n() == false) goto L12;
        if (hasFocus() == false) goto L12;
        if (r2 == false) goto L10;
    L11:
        r3 = 0;
        goto L13
    L10:
        if (this.f806J == true) goto L12;
        goto L11
    }

    private void K(boolean r6) {
        this.C = r6;
        int r0 = 0;
        if (r6 == false) goto L5;
        int r2 = 0;
    L6:
        boolean r3 = !TextUtils.isEmpty(this.a.getText());
        this.f.setVisibility(r2);
        J(r3);
        View r4 = this.b;
        if (r6 == false) goto L9;
        int r7 = 8;
    L10:
        r4.setVisibility(r7);
        if (this.p.getDrawable() != null) goto L13;
    L14:
        r0 = 8;
    L15:
        this.p.setVisibility(r0);
        E();
        L(!r3);
        I();
        return;
    L13:
        if (this.B == false) goto L15;
    L9:
        r7 = 0;
        goto L10
    L5:
        r2 = 8;
        goto L6
    }

    private void L(boolean r3) {
        int r1 = 8;
        if (this.f806J == true) goto L5;
    L8:
        this.i.setVisibility(r1);
        return;
    L5:
        if (l() == true) goto L8;
        if (r3 == false) goto L8;
        this.g.setVisibility(8);
        r1 = 0;
        goto L8
    }

    private Intent c(String r2, Uri r3, String r4, String r5, int r6, String r7) {
        Intent r0 = new Intent(r2);
        r0.addFlags(268435456);
        if (r3 == null) goto L5;
        r0.setData(r3);
    L5:
        r0.putExtra("user_query", this.L);
        if (r5 == null) goto L8;
        r0.putExtra(SearchIntents.EXTRA_QUERY, r5);
    L8:
        if (r4 == null) goto L10;
        r0.putExtra("intent_extra_data_key", r4);
    L10:
        Bundle r8 = this.P;
        if (r8 == null) goto L13;
        r0.putExtra("app_data", r8);
    L13:
        if (r6 == 0) goto L15;
        r0.putExtra("action_key", r6);
        r0.putExtra("action_msg", r7);
    L15:
        r0.setComponent(this.O.getSearchActivity());
        return r0;
    }

    private Intent d(Cursor r9, int r10, String r11) {
        String r1 = b2.n(r9, "suggest_intent_action");     // Catch: RuntimeException -> L20
        if (r1 != null) goto L6;
        r1 = this.O.getSuggestIntentAction();     // Catch: RuntimeException -> L20
    L6:
        if (r1 != null) goto L8;
        r1 = "android.intent.action.SEARCH";
    L8:
        String r2 = r1;
        String r3 = b2.n(r9, "suggest_intent_data");     // Catch: RuntimeException -> L20
        if (r3 != null) goto L11;
        r3 = this.O.getSuggestIntentData();     // Catch: RuntimeException -> L20
    L11:
        if (r3 == null) goto L15;
        String r4 = b2.n(r9, "suggest_intent_data_id");     // Catch: RuntimeException -> L20
        if (r4 == null) goto L15;
        r3 = r3 + "/" + Uri.encode(r4);     // Catch: RuntimeException -> L20
    L15:
        if (r3 != null) goto L17;
        Uri r5 = null;
    L18:
        return c(r2, r5, b2.n(r9, "suggest_intent_extra_data"), b2.n(r9, "suggest_intent_query"), r10, r11);
    L17:
        r5 = Uri.parse(r3);     // Catch: RuntimeException -> L20
    L20:
        e = move-exception;
        int r12 = r9.getPosition();     // Catch: RuntimeException -> L23
    L24:
        Log.w("SearchView", "Search suggestions cursor at row " + r12 + " returned exception.", e);
        return null;
    L23:
        r12 = -1;
        goto L24
    }

    private Intent e(Intent r10, SearchableInfo r11) {
        ComponentName r0 = r11.getSearchActivity();
        Intent r1 = new Intent("android.intent.action.SEARCH");
        r1.setComponent(r0);
        PendingIntent r2 = PendingIntent.getActivity(getContext(), 0, r1, 1107296256);
        Bundle r3 = new Bundle();
        Bundle r4 = this.P;
        if (r4 == null) goto L5;
        r3.putParcelable("app_data", r4);
    L5:
        Intent r5 = new Intent(r10);
        int r12 = 1;
        Resources r6 = getResources();
        if (r11.getVoiceLanguageModeId() == 0) goto L8;
        String r7 = r6.getString(r11.getVoiceLanguageModeId());
    L9:
        String r8 = null;
        if (r11.getVoicePromptTextId() == 0) goto L12;
        String r9 = r6.getString(r11.getVoicePromptTextId());
    L14:
        if (r11.getVoiceLanguageId() == 0) goto L16;
        String r13 = r6.getString(r11.getVoiceLanguageId());
    L18:
        if (r11.getVoiceMaxResults() == 0) goto L20;
        r12 = r11.getVoiceMaxResults();
    L20:
        r5.putExtra("android.speech.extra.LANGUAGE_MODEL", r7);
        r5.putExtra("android.speech.extra.PROMPT", r9);
        r5.putExtra("android.speech.extra.LANGUAGE", r13);
        r5.putExtra("android.speech.extra.MAX_RESULTS", r12);
        if (r0 == null) goto L24;
        r8 = r0.flattenToShortString();
    L24:
        r5.putExtra("calling_package", r8);
        r5.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", r2);
        r5.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", r3);
        return r5;
    L16:
        r13 = null;
        goto L18
    L12:
        r9 = null;
        goto L14
    L8:
        r7 = "free_form";
        goto L9
    }

    private Intent f(Intent r2, SearchableInfo r3) {
        Intent r0 = new Intent(r2);
        ComponentName r4 = r3.getSearchActivity();
        if (r4 != null) goto L5;
        String r5 = null;
    L6:
        r0.putExtra("calling_package", r5);
        return r0;
    L5:
        r5 = r4.flattenToShortString();
        goto L6
    }

    private void g() {
        this.a.dismissDropDown();
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void i(View r5, Rect r6) {
        r5.getLocationInWindow(this.n);
        getLocationInWindow(this.o);
        int[] r0 = this.n;
        int r2 = r0[1];
        int[] r3 = this.o;
        int r4 = r2 - r3[1];
        int r1 = r0[0] - r3[0];
        r6.set(r1, r4, r5.getWidth() + r1, r5.getHeight() + r4);
    }

    private CharSequence j(CharSequence r6) {
        if (this.B == true) goto L5;
    L9:
        return r6;
    L5:
        if (this.q == null) goto L9;
        int r0 = (int) (((double) this.a.getTextSize()) * 1.25d);
        this.q.setBounds(0, 0, r0, r0);
        SpannableStringBuilder r1 = new SpannableStringBuilder("   ");
        r1.setSpan(new ImageSpan(this.q), 1, 2, 33);
        r1.append(r6);
        return r1;
    }

    private boolean k() {
        SearchableInfo r0 = this.O;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.getVoiceSearchEnabled() == false) goto L18;
        Intent r1 = null;
        if (this.O.getVoiceSearchLaunchWebSearch() == false) goto L10;
        r1 = this.t;
    L12:
        if (r1 != null) goto L14;
        return false;
    L14:
        if (getContext().getPackageManager().resolveActivity(r1, 65536) == null) goto L20;
        return true;
    L20:
        return false;
    L10:
        if (this.O.getVoiceSearchLaunchRecognizer() == false) goto L12;
        r1 = this.u;
        goto L12
    L18:
        return false;
    }

    static boolean m(Context r1) {
        if (r1.getResources().getConfiguration().orientation != 2) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean n() {
        if (this.E == true) goto L7;
        if (this.f806J == true) goto L7;
    L9:
        return false;
    L7:
        if (l() == true) goto L9;
        return true;
    }

    private void o(Intent r4) {
        if (r4 != null) goto L9;
        return;
    L9:
        getContext().startActivity(r4);     // Catch: RuntimeException -> L6
        return;
    L6:
        e = move-exception;
        Log.e("SearchView", "Failed launch activity: " + r4, e);
    }

    private boolean q(int r2, int r3, String r4) {
        Cursor r0 = this.D.b();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.moveToPosition(r2) == false) goto L10;
        o(d(r0, r3, r4));
        return true;
    L10:
        return false;
    }

    private void setQuery(CharSequence r3) {
        this.a.setText(r3);
        SearchAutoComplete r0 = this.a;
        if (TextUtils.isEmpty(r3) == false) goto L5;
        int r4 = 0;
    L6:
        r0.setSelection(r4);
        return;
    L5:
        r4 = r3.length();
        goto L6
    }

    void A() {
        SearchableInfo r0 = this.O;
        if (r0 != null) goto L15;
        return;
    L15:
    L13:
        Log.w("SearchView", "Could not find voice search activity");
        return;
    L6:
        if (r0.getVoiceSearchLaunchWebSearch() == false) goto L10;
        Intent r1 = f(this.t, r0);     // Catch: ActivityNotFoundException -> L13
    L8:
        getContext().startActivity(r1);     // Catch: ActivityNotFoundException -> L13
        return;
    L10:
        if (r0.getVoiceSearchLaunchRecognizer() == false) goto L18;
        r1 = e(this.u, r0);     // Catch: ActivityNotFoundException -> L13
        goto L8
    }

    public void D(CharSequence r3, boolean r4) {
        this.a.setText(r3);
        if (r3 == null) goto L5;
        SearchAutoComplete r0 = this.a;
        r0.setSelection(r0.length());
        this.L = r3;
    L5:
        if (r4 == true) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r3) == true) goto L11;
        w();
        return;
    }

    void F() {
        if (this.a.hasFocus() == false) goto L5;
        int[] r0 = ViewGroup.FOCUSED_STATE_SET;
    L6:
        Drawable r1 = this.c.getBackground();
        if (r1 == null) goto L9;
        r1.setState(r0);
    L9:
        Drawable r2 = this.d.getBackground();
        if (r2 == null) goto L12;
        r2.setState(r0);
    L12:
        invalidate();
        return;
    L5:
        r0 = ViewGroup.EMPTY_STATE_SET;
        goto L6
    }

    void b() {
        if (this.j.getWidth() <= 1) goto L14;
        Resources r0 = getContext().getResources();
        int r1 = this.c.getPaddingLeft();
        Rect r2 = new Rect();
        boolean r3 = p2.b(this);
        if (this.B == false) goto L7;
        int r4 = r0.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) + r0.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left);
    L8:
        this.a.getDropDownBackground().getPadding(r2);
        int r5 = r2.left;
        if (r3 == false) goto L11;
        int r6 = -r5;
    L12:
        this.a.setDropDownHorizontalOffset(r6);
        int r7 = (((this.j.getWidth() + r2.left) + r2.right) + r4) - r1;
        this.a.setDropDownWidth(r7);
        return;
    L11:
        r6 = r1 - (r5 + r4);
        goto L12
    L7:
        r4 = 0;
        goto L8
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.H = true;
        super.clearFocus();
        this.a.clearFocus();
        this.a.setImeVisibility(false);
        this.H = false;
    }

    public int getImeOptions() {
        return this.a.getImeOptions();
    }

    public int getInputType() {
        return this.a.getInputType();
    }

    public int getMaxWidth() {
        return this.I;
    }

    public CharSequence getQuery() {
        return this.a.getText();
    }

    @Nullable
    public CharSequence getQueryHint() {
        CharSequence r0 = this.F;
        if (r0 != null) goto L13;
        SearchableInfo r1 = this.O;
        if (r1 == null) goto L11;
        if (r1.getHintId() == 0) goto L11;
        return getContext().getText(this.O.getHintId());
    L11:
        return this.v;
    L13:
        return r0;
    }

    int getSuggestionCommitIconResId() {
        return this.s;
    }

    int getSuggestionRowLayout() {
        return this.r;
    }

    public androidx.cursoradapter.widget.a getSuggestionsAdapter() {
        return this.D;
    }

    void h() {
        if (Build.VERSION.SDK_INT < 29) goto L5;
        this.a.refreshAutoCompleteResults();
        return;
    L5:
        n r0 = c0;
        r0.b(this.a);
        r0.a(this.a);
    }

    public boolean l() {
        return this.C;
    }

    @Override // androidx.appcompat.view.c
    public void onActionViewCollapsed() {
        D("", false);
        clearFocus();
        K(true);
        this.a.setImeOptions(this.N);
        this.M = false;
    }

    @Override // androidx.appcompat.view.c
    public void onActionViewExpanded() {
        if (this.M == false) goto L5;
        return;
    L5:
        this.M = true;
        int r0 = this.a.getImeOptions();
        this.N = r0;
        this.a.setImeOptions(r0 | 33554432);
        this.a.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.Q);
        post(this.R);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        super.onLayout(r2, r3, r4, r5, r6);
        if (r2 == false) goto L9;
        i(this.a, this.l);
        Rect r7 = this.m;
        Rect r8 = this.l;
        r7.set(r8.left, 0, r8.right, r6 - r4);
        o r9 = this.k;
        if (r9 != null) goto L7;
        o r10 = new o(this.m, this.l, this.a);
        this.k = r10;
        setTouchDelegate(r10);
        return;
    L7:
        r9.a(this.m, this.l);
        return;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int r4, int r5) {
        if (l() == false) goto L6;
        super.onMeasure(r4, r5);
        return;
    L6:
        int r0 = View.MeasureSpec.getMode(r4);
        int r6 = View.MeasureSpec.getSize(r4);
        if (r0 == Integer.MIN_VALUE) goto L18;
        if (r0 == 0) goto L14;
        if (r0 != 1073741824) goto L23;
        int r1 = this.I;
        if (r1 <= 0) goto L23;
    L22:
        r6 = Math.min(r1, r6);
    L23:
        int r2 = View.MeasureSpec.getMode(r5);
        int r7 = View.MeasureSpec.getSize(r5);
        if (r2 == Integer.MIN_VALUE) goto L28;
        if (r2 != 0) goto L29;
        r7 = getPreferredHeight();
    L29:
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(r6, 1073741824), View.MeasureSpec.makeMeasureSpec(r7, 1073741824));
        return;
    L28:
        r7 = Math.min(getPreferredHeight(), r7);
        goto L29
    L14:
        r6 = this.I;
        if (r6 > 0) goto L23;
        r6 = getPreferredWidth();
        goto L23
    L18:
        r1 = this.I;
        if (r1 > 0) goto L22;
        r1 = getPreferredWidth();
        goto L22
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r2) {
        if ((r2 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r2);
        return;
    L6:
        SavedState r3 = (SavedState) r2;
        super.onRestoreInstanceState(r3.getSuperState());
        K(r3.isIconified);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState r1 = new SavedState(super.onSaveInstanceState());
        r1.isIconified = l();
        return r1;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r1) {
        super.onWindowFocusChanged(r1);
        B();
    }

    void p(int r8, String r9, String r10) {
        Intent r11 = c("android.intent.action.SEARCH", null, null, r10, r8, r9);
        getContext().startActivity(r11);
    }

    void r() {
        if (TextUtils.isEmpty(this.a.getText()) == true) goto L5;
        this.a.setText("");
        this.a.requestFocus();
        this.a.setImeVisibility(true);
        return;
    L5:
        if (this.B == false) goto L13;
        k r0 = this.x;
        if (r0 != null) goto L9;
    L10:
        clearFocus();
        K(true);
        return;
    L9:
        if (r0.onClose() == false) goto L10;
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int r3, Rect r4) {
        if (this.H == false) goto L6;
        return false;
    L6:
        if (isFocusable() == true) goto L9;
        return false;
    L9:
        if (l() == true) goto L15;
        boolean r5 = this.a.requestFocus(r3, r4);
        if (r5 == false) goto L13;
        K(false);
    L13:
        return r5;
    L15:
        return super.requestFocus(r3, r4);
    }

    boolean s(int r1, int r2, String r3) {
        m r4 = this.z;
        if (r4 != null) goto L5;
    L8:
        q(r1, 0, null);
        this.a.setImeVisibility(false);
        g();
        return true;
    L5:
        if (r4.b(r1) == false) goto L8;
        return false;
    }

    @RestrictTo
    public void setAppSearchData(Bundle r1) {
        this.P = r1;
    }

    public void setIconified(boolean r1) {
        if (r1 == false) goto L4;
        r();
        return;
    L4:
        v();
    }

    public void setIconifiedByDefault(boolean r2) {
        if (this.B != r2) goto L5;
        return;
    L5:
        this.B = r2;
        K(r2);
        G();
    }

    public void setImeOptions(int r2) {
        this.a.setImeOptions(r2);
    }

    public void setInputType(int r2) {
        this.a.setInputType(r2);
    }

    public void setMaxWidth(int r1) {
        this.I = r1;
        requestLayout();
    }

    public void setOnCloseListener(k r1) {
        this.x = r1;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener r1) {
        this.y = r1;
    }

    public void setOnQueryTextListener(l r1) {
        this.w = r1;
    }

    public void setOnSearchClickListener(View.OnClickListener r1) {
        this.A = r1;
    }

    public void setOnSuggestionListener(m r1) {
        this.z = r1;
    }

    public void setQueryHint(@Nullable CharSequence r1) {
        this.F = r1;
        G();
    }

    public void setQueryRefinementEnabled(boolean r3) {
        this.G = r3;
        androidx.cursoradapter.widget.a r0 = this.D;
        if ((r0 instanceof b2) == false) goto L10;
        b2 r1 = (b2) r0;
        if (r3 == false) goto L7;
        int r4 = 2;
    L8:
        r1.w(r4);
        return;
    L7:
        r4 = 1;
        goto L8
    }

    public void setSearchableInfo(SearchableInfo r2) {
        this.O = r2;
        if (r2 == null) goto L5;
        H();
        G();
    L5:
        boolean r3 = k();
        this.f806J = r3;
        if (r3 == false) goto L8;
        this.a.setPrivateImeOptions("nm");
    L8:
        K(l());
    }

    public void setSubmitButtonEnabled(boolean r1) {
        this.E = r1;
        K(l());
    }

    public void setSuggestionsAdapter(androidx.cursoradapter.widget.a r2) {
        this.D = r2;
        this.a.setAdapter(r2);
    }

    boolean t(int r2) {
        m r0 = this.z;
        if (r0 != null) goto L5;
    L9:
        C(r2);
        return true;
    L5:
        if (r0.a(r2) == false) goto L9;
        return false;
    }

    void u(CharSequence r1) {
        setQuery(r1);
    }

    void v() {
        K(false);
        this.a.requestFocus();
        this.a.setImeVisibility(true);
        View.OnClickListener r0 = this.A;
        if (r0 == null) goto L6;
        r0.onClick(this);
        return;
    }

    void w() {
        Editable r0 = this.a.getText();
        if (r0 != null) goto L5;
        return;
    L5:
        if (TextUtils.getTrimmedLength(r0) <= 0) goto L16;
        l r1 = this.w;
        if (r1 == null) goto L11;
        if (r1.b(r0.toString()) == false) goto L11;
        return;
    L11:
        if (this.O == null) goto L13;
        p(0, null, r0.toString());
    L13:
        this.a.setImeVisibility(false);
        g();
        return;
    }

    boolean x(View r2, int r3, KeyEvent r4) {
        if (this.O != null) goto L6;
        return false;
    L6:
        if (this.D != null) goto L9;
        return false;
    L9:
        if (r4.getAction() == 0) goto L11;
    L35:
        return false;
    L11:
        if (r4.hasNoModifiers() == false) goto L35;
        if (r3 == 66) goto L34;
        if (r3 == 84) goto L34;
        if (r3 == 61) goto L34;
        if (r3 != 21) goto L22;
    L28:
        if (r3 != 21) goto L30;
        int r5 = 0;
    L31:
        this.a.setSelection(r5);
        this.a.setListSelection(0);
        this.a.clearListSelection();
        this.a.a();
        return true;
    L30:
        r5 = this.a.length();
        goto L31
    L22:
        if (r3 == 22) goto L28;
        if (r3 != 19) goto L35;
        this.a.getListSelection();
        return false;
    L34:
        return s(this.a.getListSelection(), 0, null);
    }

    void y(CharSequence r3) {
        Editable r0 = this.a.getText();
        this.L = r0;
        boolean r1 = !TextUtils.isEmpty(r0);
        J(r1);
        L(!r1);
        E();
        I();
        if (this.w != null) goto L5;
    L7:
        this.K = r3.toString();
        return;
    L5:
        if (TextUtils.equals(r3, this.K) == true) goto L7;
        this.w.a(r3.toString());
        goto L7
    }

    void z() {
        K(l());
        B();
        if (this.a.hasFocus() == false) goto L6;
        h();
        return;
    }
}
