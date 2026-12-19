package com.yy.game.main.moudle.remotedebug.game;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.utils.s1;
import com.yy.base.utils.w1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a extends BaseExpandableListAdapter {
    private final List<String> a;
    private final Map<String, List<com.yy.game.main.moudle.remotedebug.game.c>> b;
    private e c;

    /* JADX INFO: renamed from: com.yy.game.main.moudle.remotedebug.game.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC0975a implements View.OnClickListener {
        final /* synthetic */ a a;

        ViewOnClickListenerC0975a(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            String r3 = (String) r2.getTag();
            if (a.a(this.a) == null) goto L6;
            a.a(this.a).v8(r3);
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            String r3 = (String) r2.getTag();
            if (a.a(this.a) == null) goto L6;
            a.a(this.a).F5(r3);
            return;
        }
    }

    private static class c {
        private TextView a;
        private TextView b;

        c(View r2) {
            this.a = (TextView) r2.findViewById(R.id.dir_path);
            this.b = (TextView) r2.findViewById(R.id.delete);
        }

        static /* synthetic */ TextView a(c r0) {
            return r0.b;
        }

        static /* synthetic */ TextView b(c r0) {
            return r0.a;
        }
    }

    private static class d {
        private TextView a;
        private TextView b;
        private TextView c;
        private TextView d;
        private TextView e;

        d(View r2) {
            this.a = (TextView) r2.findViewById(R.id.dir_path);
            this.b = (TextView) r2.findViewById(R.id.delete);
            this.c = (TextView) r2.findViewById(R.id.version);
            this.d = (TextView) r2.findViewById(R.id.time);
            this.e = (TextView) r2.findViewById(R.id.size);
        }

        static /* synthetic */ TextView a(d r0) {
            return r0.b;
        }

        static /* synthetic */ TextView b(d r0) {
            return r0.a;
        }

        static /* synthetic */ TextView c(d r0) {
            return r0.c;
        }

        static /* synthetic */ TextView d(d r0) {
            return r0.e;
        }

        static /* synthetic */ TextView e(d r0) {
            return r0.d;
        }
    }

    public a() {
        this.a = new ArrayList();
        this.b = new HashMap();
    }

    static /* synthetic */ e a(a r0) {
        return r0.c;
    }

    public com.yy.game.main.moudle.remotedebug.game.c b(int r3, int r4) {
        return this.b.get(this.a.get(r3)).get(r4);
    }

    public String c(int r2) {
        return this.a.get(r2);
    }

    public void d(List<String> r2, Map<String, List<com.yy.game.main.moudle.remotedebug.game.c>> r3) {
        this.a.clear();
        this.b.clear();
        if (r2 == null) goto L5;
        this.a.addAll(r2);
    L5:
        if (r3 == null) goto L7;
        this.b.putAll(r3);
    L7:
        notifyDataSetChanged();
    }

    public void e(e r1) {
        this.c = r1;
    }

    @Override // android.widget.ExpandableListAdapter
    public /* bridge */ /* synthetic */ Object getChild(int r1, int r2) {
        return b(r1, r2);
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int r1, int r2) {
        return r2;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int r5, int r6, boolean r7, View r8, ViewGroup r9) {
        if (r8 != null) goto L4;
        r8 = LayoutInflater.from(r9.getContext()).inflate(R.layout.layout_env_game_exlist_item, r9, false);
        d r10 = new d(r8);
        r8.setTag(r10);
        d.a(r10).setOnClickListener(new b(this));
    L5:
        com.yy.game.main.moudle.remotedebug.game.c r11 = this.b.get(this.a.get(r5)).get(r6);
        String r12 = r11.a;
        d.b(r10).setText(r12);
        d.c(r10).setText("version: " + r11.b);
        d.d(r10).setText("size: " + w1.S(r11.d));
        d.e(r10).setText(s1.n(r11.c));
        d.a(r10).setTag(this.a.get(r5) + r12);
        return r8;
    L4:
        r10 = (d) r8.getTag();
        goto L5
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int r3) {
        if (this.b.get(this.a.get(r3)) != null) goto L7;
        return 0;
    L7:
        return this.b.get(this.a.get(r3)).size();
    }

    @Override // android.widget.ExpandableListAdapter
    public /* bridge */ /* synthetic */ Object getGroup(int r1) {
        return c(r1);
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.a.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int r3) {
        return r3;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int r2, boolean r3, View r4, ViewGroup r5) {
        if (r4 != null) goto L4;
        r4 = LayoutInflater.from(r5.getContext()).inflate(R.layout.layout_env_game_exlist_group, r5, false);
        c r6 = new c(r4);
        r4.setTag(r6);
        c.a(r6).setOnClickListener(new ViewOnClickListenerC0975a(this));
    L5:
        String r7 = this.a.get(r2);
        c.b(r6).setText(r7);
        c.a(r6).setTag(r7);
        return r4;
    L4:
        r6 = (c) r4.getTag();
        goto L5
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int r1, int r2) {
        return true;
    }
}
