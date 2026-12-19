package com.yy.appbase.ui.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.utils.a1;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class q extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    public static class a {
        private int a;
        private int b;
        private int c;
        int d;
        private Context e;
        private DialogInterface.OnClickListener f;
        private DialogInterface.OnClickListener g;
        private ArrayList h;
        private ArrayList i;
        private ArrayList j;
        ListView k;
        ListView l;
        ListView m;
        boolean n;

        /* JADX INFO: renamed from: com.yy.appbase.ui.dialog.q$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0773a implements View.OnClickListener {
            final /* synthetic */ q a;
            final /* synthetic */ a b;

            ViewOnClickListenerC0773a(a r1, q r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View r3) {
                a.a(this.b).onClick(this.a, -1);
            }
        }

        class b implements View.OnClickListener {
            final /* synthetic */ q a;
            final /* synthetic */ a b;

            b(a r1, q r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View r3) {
                a.b(this.b).onClick(this.a, -2);
            }
        }

        private class c extends BaseAdapter {
            private ArrayList a;
            final /* synthetic */ a b;

            public c(a r1, ArrayList r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // android.widget.Adapter
            public int getCount() {
                return this.a.size();
            }

            @Override // android.widget.Adapter
            public Object getItem(int r1) {
                return null;
            }

            @Override // android.widget.Adapter
            public long getItemId(int r3) {
                return r3;
            }

            @Override // android.widget.Adapter
            public View getView(int r4, View r5, ViewGroup r6) {
                if (r5 != null) goto L4;
                d r7 = new d(this.b);
                View r8 = LayoutInflater.from(a.c(this.b)).inflate(R.layout.layout_picker_list_item, null);
                r7.a = (TextView) r8.findViewById(R.id.f849tv);
                r8.setTag(r7);
            L5:
                r7.a.setText(this.a.get(r4) + "");
                return r8;
            L4:
                r8 = r5;
                r7 = (d) r5.getTag();
                goto L5
            }
        }

        public class d {
            TextView a;
            final /* synthetic */ a b;

            public d(a r1) {
                this.b = r1;
            }
        }

        public a(Context r2) {
            this.n = true;
            this.e = r2;
        }

        static /* synthetic */ DialogInterface.OnClickListener a(a r0) {
            return r0.f;
        }

        static /* synthetic */ DialogInterface.OnClickListener b(a r0) {
            return r0.g;
        }

        static /* synthetic */ Context c(a r0) {
            return r0.e;
        }

        private void e(List r6, List r7, List r8) {
            int r0 = 0;
            int r1 = 0;
        L3:
            int r2 = this.d;
            String r4 = "";
            if (r1 >= (r2 + 2)) goto L11;
            if (r1 == 0) goto L10;
            if (r1 == (r2 + 1)) goto L10;
            r4 = String.valueOf((r1 + 1900) - 1);
        L10:
            r6.add(r1, r4);
            r1 = r1 + 1;
            goto L3
        L11:
            int r9 = 0;
        L13:
            if (r9 >= 14) goto L22;
            if (r9 != 0) goto L16;
        L19:
            String r3 = "";
        L20:
            r7.add(r9, r3);
            r9 = r9 + 1;
            goto L13
        L16:
            if (r9 == 13) goto L19;
            r3 = r9 + "";
        L22:
            if (r0 >= 33) goto L30;
            if (r0 != 0) goto L25;
        L28:
            String r10 = "";
        L29:
            r8.add(r0, r10);
            r0 = r0 + 1;
            goto L22
        L25:
            if (r0 == 32) goto L28;
            r10 = r0 + "";
            goto L29
        }

        private void g() {
            this.d = (Calendar.getInstance().get(1) - 1900) + 1;
            this.h = new ArrayList();
            this.i = new ArrayList();
            ArrayList r0 = new ArrayList();
            this.j = r0;
            e(this.h, this.i, r0);
            this.k.setAdapter(new c(this, this.h));
            this.k.setSelection(this.a - 1900);
            c r1 = new c(this, this.j);
            this.l.setAdapter(new c(this, this.i));
            this.l.setSelection(this.b);
            this.m.setAdapter(r1);
            this.m.setSelection(this.c - 1);
        }

        public q d() {
            LayoutInflater r0 = (LayoutInflater) this.e.getSystemService("layout_inflater");
            q r1 = new q(this.e, R.style.Theme_AppCompat_Dialog);
            Window r2 = r1.getWindow();
            r2.setGravity(17);
            WindowManager.LayoutParams r3 = r2.getAttributes();
            r3.width = a1.f().m();
            r2.setAttributes(r3);
            View r4 = r0.inflate(R.layout.time_picker_dialog, null);
            r1.addContentView(r4, new ViewGroup.LayoutParams(-1, -2));
            if (this.f == null) goto L5;
            r4.findViewById(R.id.sure).setOnClickListener(new ViewOnClickListenerC0773a(this, r1));
        L5:
            View r5 = r4.findViewById(R.id.cancel);
            if (this.g == null) goto L9;
            if (r5 == null) goto L9;
            r5.setOnClickListener(new b(this, r1));
        L9:
            if (r5 != null) goto L11;
        L15:
            this.k = (ListView) r4.findViewById(R.id.year_listView);
            this.l = (ListView) r4.findViewById(R.id.month_listView);
            this.m = (ListView) r4.findViewById(R.id.day_listView);
            g();
            r1.setContentView(r4);
            return r1;
        L11:
            if (this.n == false) goto L13;
            int r6 = 0;
        L14:
            r5.setVisibility(r6);
            goto L15
        L13:
            r6 = 8;
            goto L14
        }

        public String f() {
            int r0 = this.k.getFirstVisiblePosition() + 1900;
            int r1 = this.l.getFirstVisiblePosition() + 1;
            int r2 = this.m.getFirstVisiblePosition() + 1;
            if (r1 >= 10) goto L5;
            String r3 = "0" + String.valueOf(r1);
        L6:
            if (r2 >= 10) goto L8;
            String r4 = "0" + String.valueOf(r2);
        L10:
            return String.valueOf(r0) + "-" + r3 + "-" + r4;
        L8:
            r4 = String.valueOf(r2);
            goto L10
        L5:
            r3 = String.valueOf(r1);
            goto L6
        }

        public void h(String r2) {
            Date r0 = com.yy.base.utils.m.g(r2, "yyyy-MM-dd");
            if (r0 != null) goto L5;
            r0 = com.yy.base.utils.m.g(r2, "yyyy - MM - dd");
        L5:
            Calendar r3 = Calendar.getInstance();
            if (r3 == null) goto L9;
            r3.setTime(r0);
            this.a = r3.get(1);
            this.b = r3.get(2);
            this.c = r3.get(5);
            return;
        }

        public a i(DialogInterface.OnClickListener r1) {
            this.g = r1;
            return this;
        }

        public a j(boolean r1) {
            this.n = r1;
            return this;
        }

        public a k(DialogInterface.OnClickListener r1) {
            this.f = r1;
            return this;
        }
    }

    public q(Context r1, int r2) {
        super(r1, r2);
    }
}
