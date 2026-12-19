package com.yy.appbase.ui.country;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SectionIndexer;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.weight.e;
import com.yy.weight.indexablelist.IndexableListView;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class CountrySelectWindow extends DefaultWindow {
    private TextView a;
    private TextView b;
    private IndexableListView c;
    private List<CountryHelper.CountryInfo> d;
    private com.yy.appbase.ui.country.b f;

    class a implements AdapterView.OnItemClickListener {
        final /* synthetic */ c a;
        final /* synthetic */ CountrySelectWindow b;

        a(CountrySelectWindow r1, c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> r1, View r2, int r3, long r4) {
            CountryHelper.CountryInfo r5 = (CountryHelper.CountryInfo) this.a.getItem(r3);
            if (r5.isIndex == false) goto L5;
            return;
        L5:
            if (CountrySelectWindow.uc(this.b) == null) goto L9;
            CountrySelectWindow.uc(this.b).c1(r5);
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ CountrySelectWindow a;

        b(CountrySelectWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (CountrySelectWindow.uc(this.a) == null) goto L6;
            CountrySelectWindow.uc(this.a).pL(this.a);
            return;
        }
    }

    private class c extends BaseAdapter implements SectionIndexer {
        private List<CountryHelper.CountryInfo> a;
        final /* synthetic */ CountrySelectWindow b;

        class a implements View.OnClickListener {
            final /* synthetic */ CountryHelper.CountryInfo a;
            final /* synthetic */ c b;

            a(c r1, CountryHelper.CountryInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View r2) {
                CountryHelper.CountryInfo r3 = this.a;
                if (r3 != null) goto L5;
                return;
            L5:
                if (r3.isIndex == false) goto L7;
                return;
            L7:
                if (CountrySelectWindow.uc(this.b.b) == null) goto L12;
                CountrySelectWindow.uc(this.b.b).c1(this.a);
                return;
            }
        }

        private class b extends YYFrameLayout {
            private TextView a;
            final /* synthetic */ c b;

            public b(c r4, Context r5) {
                this.b = r4;
                super(r5);
                int r6 = x0.d(R.dimen.country_select_index_height);
                int r7 = x0.d(R.dimen.country_select_item_left_margin);
                int r0 = x0.d(R.dimen.country_select_index_textsize);
                this.a = new YYTextView(getContext());
                FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-2, -2);
                r1.gravity = 8388627;
                r1.leftMargin = r7;
                e.e(r1);
                this.a.setLayoutParams(r1);
                this.a.setTextSize(0, r0);
                this.a.setTextColor(x0.b(R.color.login_country_select_index));
                addView(this.a);
                setLayoutParams(new AbsListView.LayoutParams(-1, r6));
                setBackgroundColor(x0.b(R.color.login_country_index_bg));
            }

            public void gc(CountryHelper.CountryInfo r2) {
                if (r2 == null) goto L5;
                this.a.setText(r2.englishName);
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.appbase.ui.country.CountrySelectWindow$c$c, reason: collision with other inner class name */
        private class C0771c extends YYFrameLayout {
            private TextView a;
            private TextView b;
            private View c;
            final /* synthetic */ c d;

            public C0771c(c r10, Context r11) {
                this.d = r10;
                super(r11);
                int r12 = x0.d(R.dimen.country_select_line_height);
                int r13 = x0.d(R.dimen.country_select_item_height);
                int r0 = x0.d(R.dimen.country_select_item_code_textsize);
                int r1 = x0.d(R.dimen.country_select_item_textsize);
                int r2 = x0.d(R.dimen.country_select_item_left_margin);
                int r3 = x0.d(R.dimen.country_select_line_left_margin);
                int r4 = x0.d(R.dimen.country_select_item_right_margin);
                int r5 = x0.d(R.dimen.country_select_line_right_margin);
                this.a = new YYTextView(getContext());
                this.b = new YYTextView(getContext());
                this.c = new YYView(getContext());
                FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(-2, -2);
                r6.gravity = 8388627;
                r6.leftMargin = r2;
                e.e(r6);
                this.a.setLayoutParams(r6);
                FrameLayout.LayoutParams r7 = new FrameLayout.LayoutParams(-2, -2);
                r7.gravity = 8388629;
                r7.rightMargin = r4;
                e.e(r7);
                this.b.setLayoutParams(r7);
                FrameLayout.LayoutParams r8 = new FrameLayout.LayoutParams(-1, r12);
                r8.gravity = 80;
                r8.leftMargin = r3;
                r8.rightMargin = r5;
                e.e(r8);
                this.c.setLayoutParams(r8);
                this.a.setTextSize(0, r1);
                this.b.setTextSize(0, r0);
                this.a.setTextColor(x0.b(R.color.login_country_select_title));
                this.b.setTextColor(x0.b(R.color.login_country_select_code));
                addView(this.a);
                addView(this.b);
                addView(this.c);
                setLayoutParams(new AbsListView.LayoutParams(-1, r13));
                this.c.setBackgroundColor(x0.b(R.color.login_country_select_line));
                StateListDrawable r14 = new StateListDrawable();
                r14.addState(new int[]{android.R.attr.state_pressed}, new ColorDrawable(x0.b(R.color.login_country_select_item_press)));
                r14.addState(new int[0], new ColorDrawable(0));
                setBackgroundDrawable(r14);
            }

            public void gc(boolean r2) {
                View r0 = this.c;
                if (r2 == false) goto L5;
                int r3 = 0;
            L6:
                r0.setVisibility(r3);
                return;
            L5:
                r3 = 4;
                goto L6
            }

            public void hc(CountryHelper.CountryInfo r4) {
                if (r4 == null) goto L5;
                this.a.setText(r4.englishName);
                this.b.setText("+" + r4.numberCode);
                return;
            }
        }

        public c(CountrySelectWindow r1, Context r2, List<CountryHelper.CountryInfo> r3) {
            this.b = r1;
            this.a = r3;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<CountryHelper.CountryInfo> r0 = this.a;
            if (r0 != null) goto L6;
            return 0;
        L6:
            return r0.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int r2) {
            List<CountryHelper.CountryInfo> r0 = this.a;
            if (r0 != null) goto L6;
            return null;
        L6:
            return r0.get(r2);
        }

        @Override // android.widget.Adapter
        public long getItemId(int r3) {
            return r3;
        }

        @Override // android.widget.SectionIndexer
        public int getPositionForSection(int r5) {
            char r6 = ((String) getSections()[r5]).charAt(0);
            int r1 = 0;
        L4:
            if (r1 >= this.a.size()) goto L11;
            CountryHelper.CountryInfo r2 = this.a.get(r1);
            if (r2.isIndex == false) goto L10;
            if (CountryHelper.f(r6, r2.englishName.charAt(0)) == false) goto L10;
            return r1;
        L10:
            r1 = r1 + 1;
            goto L4
        L11:
            return 0;
        }

        @Override // android.widget.SectionIndexer
        public int getSectionForPosition(int r1) {
            return 0;
        }

        @Override // android.widget.SectionIndexer
        public Object[] getSections() {
            String[] r1 = new String[26];
            int r2 = 0;
        L3:
            if (r2 >= 26) goto L5;
            r1[r2] = String.valueOf("ABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(r2));
            r2 = r2 + 1;
            goto L3
        L5:
            return r1;
        }

        @Override // android.widget.Adapter
        public View getView(int r5, View r6, ViewGroup r7) {
            CountryHelper.CountryInfo r0 = this.a.get(r5);
            if (r0.isIndex == false) goto L11;
            if (r6 != null) goto L6;
        L7:
            r6 = new b(this, r7.getContext());
        L9:
            if ((r6 instanceof b) == false) goto L27;
            ((b) r6).gc(r0);
        L27:
            return r6;
        L6:
            if ((r6 instanceof b) == true) goto L9;
        L11:
            CountryHelper.CountryInfo r1 = null;
            if (r5 >= (this.a.size() - 1)) goto L14;
            r1 = this.a.get(r5 + 1);
        L14:
            if (r6 != null) goto L16;
        L17:
            r6 = new C0771c(this, r7.getContext());
        L19:
            if ((r6 instanceof C0771c) == false) goto L26;
            C0771c r8 = (C0771c) r6;
            r8.hc(r0);
            if (r1 != null) goto L23;
        L25:
            r8.gc(true);
            goto L26
        L23:
            if (r1.isIndex == false) goto L25;
            r8.gc(false);
        L26:
            r6.setOnClickListener(new a(this, r0));
            goto L27
        L16:
            if ((r6 instanceof C0771c) == true) goto L19;
            goto L17
        }
    }

    public CountrySelectWindow(Context r2, com.yy.appbase.ui.country.b r3) {
        super(r2, r3, "CountrySelect");
        this.f = r3;
        xc();
        Ac();
        setBackgroundColor(x0.b(R.color.common_window_white_bg));
    }

    private void Ac() {
        this.d = CountryHelper.c();
        c r0 = new c(this, getContext(), this.d);
        this.c.setAdapter(r0);
        this.c.setDivider(null);
        this.c.setOnItemClickListener(new a(this, r0));
        this.c.setFastScrollEnabled(true);
        this.b.setOnClickListener(new b(this));
    }

    static /* synthetic */ com.yy.appbase.ui.country.b uc(CountrySelectWindow r0) {
        return r0.f;
    }

    private void wc(TextView r2, String r3, float r4) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (Locale.getDefault() != null) goto L7;
        return;
    L7:
        if (r3.equals(Locale.getDefault().getLanguage()) == false) goto L11;
        r2.setTextSize(r4);
        return;
    }

    private void xc() {
        int r0 = x0.d(R.dimen.commom_titlebar_height);
        int r1 = x0.d(R.dimen.country_select_title_textsize);
        int r2 = x0.d(R.dimen.country_select_cancel_textsize);
        int r3 = x0.d(R.dimen.country_select_line_left_margin);
        YYLinearLayout r4 = new YYLinearLayout(getContext());
        YYLinearLayout r5 = new YYLinearLayout(getContext());
        r5.setOrientation(0);
        this.a = new YYTextView(getContext());
        this.b = new YYTextView(getContext());
        this.c = new IndexableListView(getContext());
        r4.setOrientation(1);
        r5.setLayoutParams(new LinearLayout.LayoutParams(-1, r0));
        FrameLayout.LayoutParams r8 = new FrameLayout.LayoutParams(-2, r0);
        r8.leftMargin = r3;
        e.e(r8);
        this.b.setLayoutParams(r8);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(-1, -2);
        r6.gravity = 17;
        this.a.setLayoutParams(r6);
        this.c.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        r5.addView(this.b);
        r5.addView(this.a, new LinearLayout.LayoutParams(-1, -1));
        r4.addView(r5);
        r4.addView(this.c);
        getBaseLayer().addView(r4, new ViewGroup.LayoutParams(-1, -1));
        this.b.setGravity(16);
        this.b.setTextSize(0, r2);
        this.b.setTextColor(x0.b(R.color.login_country_select_title));
        this.b.setText(x0.k(R.string.login_country_select_cancle));
        e.d(this.a, w0.d(16.0f), 0, 0, 0);
        this.a.setGravity(16);
        TextViewCompat.h(this.a, 8, 19, 1, 2);
        this.a.setTextSize(0, r1);
        this.a.setTextColor(x0.b(R.color.login_country_select_title));
        this.a.setText(x0.k(R.string.login_country_select_title));
        this.a.setTextAlignment(5);
        wc(this.a, "ru", 16.0f);
    }
}
