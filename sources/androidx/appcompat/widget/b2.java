package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
class b2 extends androidx.cursoradapter.widget.c implements View.OnClickListener {
    private final SearchView m;
    private final SearchableInfo n;
    private final Context o;
    private final WeakHashMap<String, Drawable.ConstantState> p;
    private final int q;
    private boolean r;
    private int s;
    private ColorStateList t;
    private int u;
    private int v;
    private int w;
    private int x;
    private int y;
    private int z;

    private static final class a {
        public final TextView a;
        public final TextView b;
        public final ImageView c;
        public final ImageView d;
        public final ImageView e;

        public a(View r2) {
            this.a = (TextView) r2.findViewById(R.id.text1);
            this.b = (TextView) r2.findViewById(R.id.text2);
            this.c = (ImageView) r2.findViewById(R.id.icon1);
            this.d = (ImageView) r2.findViewById(R.id.icon2);
            this.e = (ImageView) r2.findViewById(com.live.party.R.id.edit_query);
        }
    }

    public b2(Context r4, SearchView r5, SearchableInfo r6, WeakHashMap<String, Drawable.ConstantState> r7) {
        super(r4, r5.getSuggestionRowLayout(), null, true);
        this.r = false;
        this.s = 1;
        this.u = -1;
        this.v = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.z = -1;
        this.m = r5;
        this.n = r6;
        this.q = r5.getSuggestionCommitIconResId();
        this.o = r4;
        this.p = r7;
    }

    private void A(Cursor r2) {
        if (r2 == null) goto L4;
        Bundle r3 = r2.getExtras();
    L5:
        if (r3 == null) goto L8;
        r3.getBoolean("in_progress");
        return;
    L8:
        return;
    L4:
        r3 = null;
        goto L5
    }

    private Drawable j(String r2) {
        Drawable.ConstantState r3 = this.p.get(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.newDrawable();
    }

    private CharSequence k(CharSequence r9) {
        if (this.t != null) goto L5;
        TypedValue r0 = new TypedValue();
        this.o.getTheme().resolveAttribute(com.live.party.R.attr.textColorSearchUrl, r0, true);
        this.t = this.o.getResources().getColorStateList(r0.resourceId);
    L5:
        SpannableString r1 = new SpannableString(r9);
        r1.setSpan(new TextAppearanceSpan(null, 0, 0, this.t, null), 0, r9.length(), 33);
        return r1;
    }

    private Drawable l(ComponentName r7) {
        PackageManager r1 = this.o.getPackageManager();
        ActivityInfo r2 = r1.getActivityInfo(r7, TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L13
        int r4 = r2.getIconResource();
        if (r4 != 0) goto L7;
        return null;
    L7:
        Drawable r3 = r1.getDrawable(r7.getPackageName(), r4, r2.applicationInfo);
        if (r3 != null) goto L12;
        String r8 = "Invalid icon resource " + r4 + " for " + r7.flattenToShortString();
    L10:
        Log.w("SuggestionsAdapter", r8);
        return null;
    L12:
        return r3;
    L13:
        e = move-exception;
        r8 = e.toString();
        goto L10
    }

    private Drawable m(ComponentName r4) {
        String r0 = r4.flattenToShortString();
        Drawable.ConstantState r2 = null;
        if (this.p.containsKey(r0) == false) goto L9;
        Drawable.ConstantState r5 = this.p.get(r0);
        if (r5 != null) goto L8;
        return null;
    L8:
        return r5.newDrawable(this.o.getResources());
    L9:
        Drawable r6 = l(r4);
        if (r6 == null) goto L13;
        r2 = r6.getConstantState();
    L13:
        this.p.put(r0, r2);
        return r6;
    }

    public static String n(Cursor r0, String r1) {
        return v(r0, r0.getColumnIndex(r1));
    }

    private Drawable o() {
        Drawable r0 = m(this.n.getSearchActivity());
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.o.getPackageManager().getDefaultActivityIcon();
    }

    private Drawable p(Uri r7) {
    L25:
        e = move-exception;
        Log.w("SuggestionsAdapter", "Icon not found: " + r7 + ", " + e.getMessage());
        return null;
    L4:
        if ("android.resource".equals(r7.getScheme()) == true) goto L28;
        InputStream r3 = this.o.getContentResolver().openInputStream(r7);     // Catch: FileNotFoundException -> L25
        if (r3 == null) goto L24;
        Drawable r4 = Drawable.createFromStream(r3, null);     // Catch: Throwable -> L17
    L35:
        r3.close();     // Catch: IOException -> L14
    L16:
        return r4;
    L14:
        e = move-exception;
        Log.e("SuggestionsAdapter", "Error closing icon stream for " + r7, e);     // Catch: FileNotFoundException -> L25
    L17:
        th = move-exception;
        r3.close();     // Catch: IOException -> L20
    L22:
        throw th;     // Catch: FileNotFoundException -> L25
    L20:
        e = move-exception;
        Log.e("SuggestionsAdapter", "Error closing icon stream for " + r7, e);     // Catch: FileNotFoundException -> L25
        goto L22
    L24:
        throw new FileNotFoundException("Failed to open " + r7);     // Catch: FileNotFoundException -> L25
    L28:
        return q(r7);
    L8:
        throw new FileNotFoundException("Resource does not exist: " + r7);     // Catch: FileNotFoundException -> L25
    }

    private Drawable r(String r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        if (r5.isEmpty() == false) goto L7;
        return null;
    L7:
        if ("0".equals(r5) == true) goto L25;
        int r1 = Integer.parseInt(r5);     // Catch: Resources.NotFoundException -> L14 NumberFormatException -> L16
        String r2 = "android.resource://" + this.o.getPackageName() + "/" + r1;     // Catch: Resources.NotFoundException -> L14 NumberFormatException -> L16
        Drawable r3 = j(r2);     // Catch: Resources.NotFoundException -> L14 NumberFormatException -> L16
        if (r3 == null) goto L12;
        return r3;
    L12:
        Drawable r4 = ContextCompat.getDrawable(this.o, r1);     // Catch: Resources.NotFoundException -> L14 NumberFormatException -> L16
        z(r2, r4);     // Catch: Resources.NotFoundException -> L14 NumberFormatException -> L16
        return r4;
    L14:
        Log.w("SuggestionsAdapter", "Icon resource not found: " + r5);
        return null;
    L16:
        Drawable r0 = j(r5);
        if (r0 == null) goto L19;
        return r0;
    L19:
        Drawable r6 = p(Uri.parse(r5));
        z(r5, r6);
        return r6;
    L25:
        return null;
    }

    private Drawable s(Cursor r3) {
        int r0 = this.x;
        if (r0 != (-1)) goto L6;
        return null;
    L6:
        Drawable r4 = r(r3.getString(r0));
        if (r4 == null) goto L10;
        return r4;
    L10:
        return o();
    }

    private Drawable t(Cursor r3) {
        int r0 = this.y;
        if (r0 != (-1)) goto L7;
        return null;
    L7:
        return r(r3.getString(r0));
    }

    private static String v(Cursor r2, int r3) {
        if (r3 != (-1)) goto L10;
        return null;
    L10:
        return r2.getString(r3);
    L7:
        e = move-exception;
        Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e);
        return null;
    }

    private void x(ImageView r1, Drawable r2, int r3) {
        r1.setImageDrawable(r2);
        if (r2 != null) goto L5;
        r1.setVisibility(r3);
        return;
    L5:
        r1.setVisibility(0);
        r2.setVisible(false, false);
        r2.setVisible(true, false);
    }

    private void y(TextView r1, CharSequence r2) {
        r1.setText(r2);
        if (TextUtils.isEmpty(r2) == false) goto L5;
        int r3 = 8;
    L6:
        r1.setVisibility(r3);
        return;
    L5:
        r3 = 0;
        goto L6
    }

    private void z(String r2, Drawable r3) {
        if (r3 == null) goto L5;
        this.p.put(r2, r3.getConstantState());
        return;
    }

    @Override // androidx.cursoradapter.widget.a, androidx.cursoradapter.widget.b.a
    public void a(Cursor r3) {
        if (this.r == false) goto L15;
        Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
        if (r3 == null) goto L17;
        r3.close();
        return;
    L17:
        return;
    L15:
        super.a(r3);     // Catch: Exception -> L12
        if (r3 == null) goto L18;
        this.u = r3.getColumnIndex("suggest_text_1");     // Catch: Exception -> L12
        this.v = r3.getColumnIndex("suggest_text_2");     // Catch: Exception -> L12
        this.w = r3.getColumnIndex("suggest_text_2_url");     // Catch: Exception -> L12
        this.x = r3.getColumnIndex("suggest_icon_1");     // Catch: Exception -> L12
        this.y = r3.getColumnIndex("suggest_icon_2");     // Catch: Exception -> L12
        this.z = r3.getColumnIndex("suggest_flags");     // Catch: Exception -> L12
        return;
    L18:
        return;
    L12:
        e = move-exception;
        Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e);
    }

    @Override // androidx.cursoradapter.widget.b.a
    public Cursor c(CharSequence r4) {
        if (r4 != null) goto L4;
        String r5 = "";
    L6:
        if (this.m.getVisibility() == 0) goto L8;
    L16:
        return null;
    L8:
        if (this.m.getWindowVisibility() != 0) goto L16;
        Cursor r6 = u(this.n, r5, 50);     // Catch: RuntimeException -> L14
        if (r6 == null) goto L16;
        r6.getCount();     // Catch: RuntimeException -> L14
        return r6;
    L14:
        e = move-exception;
        Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e);
        goto L16
    L4:
        r5 = r4.toString();
        goto L6
    }

    @Override // androidx.cursoradapter.widget.a, androidx.cursoradapter.widget.b.a
    public CharSequence convertToString(Cursor r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        String r1 = n(r3, "suggest_intent_query");
        if (r1 == null) goto L9;
        return r1;
    L9:
        if (this.n.shouldRewriteQueryFromData() == false) goto L14;
        String r2 = n(r3, "suggest_intent_data");
        if (r2 == null) goto L14;
        return r2;
    L14:
        if (this.n.shouldRewriteQueryFromText() == false) goto L18;
        String r4 = n(r3, "suggest_text_1");
        if (r4 == null) goto L18;
        return r4;
    L18:
        return null;
    }

    @Override // androidx.cursoradapter.widget.a
    public void d(View r7, Context r8, Cursor r9) {
        a r10 = (a) r7.getTag();
        int r11 = this.z;
        if (r11 == (-1)) goto L5;
        int r12 = r9.getInt(r11);
    L7:
        if (r10.a == null) goto L10;
        String r1 = v(r9, this.u);
        y(r10.a, r1);
    L10:
        if (r10.b == null) goto L24;
        String r2 = v(r9, this.w);
        if (r2 == null) goto L14;
        CharSequence r3 = k(r2);
    L16:
        if (TextUtils.isEmpty(r3) == false) goto L20;
        TextView r4 = r10.a;
        if (r4 == null) goto L23;
        r4.setSingleLine(false);
        r10.a.setMaxLines(2);
    L23:
        y(r10.b, r3);
        goto L24
    L20:
        TextView r5 = r10.a;
        if (r5 == null) goto L23;
        r5.setSingleLine(true);
        r10.a.setMaxLines(1);
        goto L23
    L14:
        r3 = v(r9, this.v);
    L24:
        ImageView r6 = r10.c;
        if (r6 == null) goto L27;
        x(r6, s(r9), 4);
    L27:
        ImageView r13 = r10.d;
        if (r13 == null) goto L30;
        x(r13, t(r9), 8);
    L30:
        int r14 = this.s;
        if (r14 == 2) goto L37;
        if (r14 == 1) goto L34;
    L36:
        r10.e.setVisibility(8);
        return;
    L34:
        if ((r12 & 1) == 0) goto L36;
    L37:
        r10.e.setVisibility(0);
        r10.e.setTag(r10.a.getText());
        r10.e.setOnClickListener(this);
        return;
    L5:
        r12 = 0;
        goto L7
    }

    @Override // androidx.cursoradapter.widget.c, androidx.cursoradapter.widget.a
    public View g(Context r1, Cursor r2, ViewGroup r3) {
        View r4 = super.g(r1, r2, r3);
        r4.setTag(new a(r4));
        ((ImageView) r4.findViewById(com.live.party.R.id.edit_query)).setImageResource(this.q);
        return r4;
    }

    @Override // androidx.cursoradapter.widget.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int r2, View r3, ViewGroup r4) {
        return super.getDropDownView(r2, r3, r4);
    L4:
        e = move-exception;
        Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
        View r5 = f(this.o, b(), r4);
        if (r5 == null) goto L8;
        ((a) r5.getTag()).a.setText(e.toString());
    L8:
        return r5;
    }

    @Override // androidx.cursoradapter.widget.a, android.widget.Adapter
    public View getView(int r2, View r3, ViewGroup r4) {
        return super.getView(r2, r3, r4);
    L4:
        e = move-exception;
        Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
        View r5 = g(this.o, b(), r4);
        if (r5 == null) goto L8;
        ((a) r5.getTag()).a.setText(e.toString());
    L8:
        return r5;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        A(b());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        A(b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        Object r3 = r2.getTag();
        if ((r3 instanceof CharSequence) == false) goto L6;
        this.m.u((CharSequence) r3);
        return;
    }

    Drawable q(Uri r8) throws FileNotFoundException {
        String r0 = r8.getAuthority();
        if (TextUtils.isEmpty(r0) == true) goto L28;
        Resources r1 = this.o.getPackageManager().getResourcesForApplication(r0);     // Catch: PackageManager.NameNotFoundException -> L25
        List<String> r2 = r8.getPathSegments();
        if (r2 == null) goto L24;
        int r3 = r2.size();
        if (r3 != 1) goto L14;
        int r4 = Integer.parseInt(r2.get(0));     // Catch: NumberFormatException -> L11
    L16:
        if (r4 == 0) goto L20;
        return r1.getDrawable(r4);
    L20:
        throw new FileNotFoundException("No resource found for: " + r8);
    L12:
        throw new FileNotFoundException("Single path segment is not a resource ID: " + r8);
    L14:
        if (r3 != 2) goto L22;
        r4 = r1.getIdentifier(r2.get(1), r2.get(0), r0);
        goto L16
    L22:
        throw new FileNotFoundException("More than two path segments: " + r8);
    L24:
        throw new FileNotFoundException("No path: " + r8);
    L26:
        throw new FileNotFoundException("No package found for authority: " + r8);
    L28:
        throw new FileNotFoundException("No authority: " + r8);
    }

    Cursor u(SearchableInfo r10, String r11, int r12) {
        String[] r0 = null;
        if (r10 != null) goto L5;
        return null;
    L5:
        String r1 = r10.getSuggestAuthority();
        if (r1 != null) goto L8;
        return null;
    L8:
        Uri.Builder r2 = new Uri.Builder().scheme(RemoteMessageConst.Notification.CONTENT).authority(r1).query("").fragment("");
        String r3 = r10.getSuggestPath();
        if (r3 == null) goto L11;
        r2.appendEncodedPath(r3);
    L11:
        r2.appendPath("search_suggest_query");
        String r6 = r10.getSuggestSelection();
        if (r6 == null) goto L14;
        r0 = new String[]{r11};
    L15:
        String[] r7 = r0;
        if (r12 <= 0) goto L19;
        r2.appendQueryParameter("limit", String.valueOf(r12));
    L19:
        return this.o.getContentResolver().query(r2.build(), null, r6, r7, null);
    L14:
        r2.appendPath(r11);
        goto L15
    }

    public void w(int r1) {
        this.s = r1;
    }
}
